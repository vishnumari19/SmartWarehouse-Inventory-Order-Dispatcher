const API_BASE_URL = "http://localhost:8080";

const INVENTORY_URL = `${API_BASE_URL}/api/inventory`;
const ORDERS_URL = `${API_BASE_URL}/api/orders`;

// Load Inventory and Orders
async function fetchDashboardData() {
    try {

        // Fetch Inventory
        const inventoryResponse = await fetch(INVENTORY_URL);

        if (!inventoryResponse.ok) {
            throw new Error("Failed to fetch inventory");
        }

        const inventory = await inventoryResponse.json();

        const inventoryBody = document.getElementById("inventory-table-body");
        const itemSelect = document.getElementById("form-item-id");

        if (inventoryBody) {
            inventoryBody.innerHTML = "";
        }

        if (itemSelect) {
            itemSelect.innerHTML = "";
        }

        inventory.forEach(item => {

            if (inventoryBody) {
                inventoryBody.innerHTML += `
                    <tr>
                        <td>${item.id}</td>
                        <td>${item.name}</td>
                        <td>${item.stockQuantity}</td>
                        <td>${item.restockThreshold}</td>
                    </tr>
                `;
            }

            if (itemSelect) {
                itemSelect.innerHTML += `
                    <option value="${item.id}">
                        ${item.name} (${item.stockQuantity} Left)
                    </option>
                `;
            }
        });

        // Fetch Orders
        const orderResponse = await fetch(ORDERS_URL);

        if (!orderResponse.ok) {
            throw new Error("Failed to fetch orders");
        }

        const orders = await orderResponse.json();

        const ordersBody = document.getElementById("orders-table-body");

        if (ordersBody) {
            ordersBody.innerHTML = "";
        }

        orders.forEach(order => {

            const statusClass =
                order.status === "BACKORDERED"
                    ? "backordered"
                    : "fulfilled";

            if (ordersBody) {
                ordersBody.innerHTML += `
                    <tr class="${statusClass}">
                        <td>${order.id}</td>
                        <td>${order.itemId}</td>
                        <td>${order.quantity}</td>
                        <td>${order.customerType}</td>
                        <td>${order.status}</td>
                    </tr>
                `;
            }
        });

    } catch (error) {
        console.error("Dashboard Error:", error);
    }
}

// Submit New Order
document.addEventListener("DOMContentLoaded", () => {

    const orderForm = document.getElementById("order-form");

    if (orderForm) {

        orderForm.addEventListener("submit", async (e) => {

            e.preventDefault();

            const orderPayload = {
                itemId: document.getElementById("form-item-id").value,
                quantity: parseInt(
                    document.getElementById("form-quantity").value
                ),
                customerType: document.getElementById("form-customer-type").value
            };

            try {

                const response = await fetch(ORDERS_URL, {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify(orderPayload)
                });

                if (response.ok) {

                    alert("Order placed successfully!");

                    document.getElementById("form-quantity").value = "";

                    fetchDashboardData();

                } else {

                    const errorMessage = await response.text();

                    alert(
                        "Order failed: " +
                        (errorMessage || "Unknown error")
                    );
                }

            } catch (error) {

                console.error("Order Submission Error:", error);

                alert(
                    "Unable to connect to the backend server."
                );
            }
        });
    }

    // Initial Load
    fetchDashboardData();

    // Auto Refresh Every 3 Seconds
    setInterval(fetchDashboardData, 3000);
});