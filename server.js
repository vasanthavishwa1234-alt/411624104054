const express = require("express");
const mongoose = require("mongoose");
const studentRoutes = require("./routes/studentRoutes");

const app = express();

app.use(express.json());
mongoose.connect(
  "mongodb+srv://username:password@cluster0.b94ggmx.mongodb.net/studentDB",
  { family: 4 }
)
.then(() => console.log("MongoDB Connected"))
.catch(err => console.log(err));

app.use("/api/students", studentRoutes);

app.get("/", (req, res) => {
  res.send("Student REST API is running...");
});

app.listen(3000, () => {
  console.log("Server running on port 3000");
});