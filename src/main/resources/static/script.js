const baseUrl = "http://localhost:8080/api/vehicles";

async function getVehiclesByYear() {
  const year = document.getElementById("yearInput").value;
  const response = await fetch(`${baseUrl}/year/${year}`);
  const data = await response.json();
  document.getElementById("vehiclesOutput").textContent = JSON.stringify(data, null, 2);
}

async function getVehicleType() {
  const id = document.getElementById("serviceIdInput").value;
  const response = await fetch(`${baseUrl}/type/${id}`);
  const data = await response.text();
  document.getElementById("vehicleTypeOutput").textContent = data;
}

async function deleteVehiclesByYear() {
  const year = document.getElementById("deleteYearInput").value;
  const response = await fetch(`${baseUrl}/year/${year}`, { method: "DELETE" });
  const message = await response.text();
  document.getElementById("deleteOutput").textContent = message;
}
