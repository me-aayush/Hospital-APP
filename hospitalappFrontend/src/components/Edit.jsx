import React, { useEffect, useState } from "react";
import { Typography, TextField, Button, Paper, Box } from "@mui/material";
import { useLocation, useNavigate } from "react-router-dom";
import axios from "axios";

const initial = {
  id: "",
  specialization: "",
  maxPatients: 0,
  currentAppointments: 0,
};

const Edit = () => {
  const location = useLocation();
  const navigate = useNavigate();
  const [form, setForm] = useState(initial);
  const [currId] = useState(location.state.id);

  useEffect(() => {
    const fetchDoctor = async (id) => {
      const response = await axios.get(`http://hospital-app-production-c2e2.up.railway.app/doctor/${id}`);
      console.log(response.data);
      setForm(response.data);
    };
    fetchDoctor(currId);
  }, [currId]);

  const handleSubmit = (e) => {
    e.preventDefault();
    axios
      .put("http://localhost:8080/doctor", form)
      .then((resp) => {
        console.log(resp.data);
      })
      .catch((error) => {
        console.log(error);
      });
    navigate("/");
  };

  const handleSpecializationChange = (e) => {
    setForm({ ...form, specialization: e.target.value });
  };

  const specializationList = [
    { name: "Cardiology" },
    { name: "Neurology" },
    { name: "Orthopedics" },
    { name: "Pediatrics" },
    { name: "Dermatology" },
  ];

  return (
    <Paper sx={{ padding: "1%" }} elevation={0}>
      <Typography sx={{ margin: "3% auto" }} align="center" variant="h5">
        Edit Doctor
      </Typography>
      <form autoComplete="off" noValidate onSubmit={handleSubmit}>
        <Box
          sx={{
            display: "flex",
            justifyContent: "center",
            flexDirection: "column",
          }}
        >
          <TextField
            min="0"
            type="number"
            sx={{ width: "50%", margin: "2% auto" }}
            onChange={(e) => setForm({ ...form, id: e.target.value })}
            label="Doctor ID"
            variant="outlined"
            value={form.id}
          />
          <TextField
            min="0"
            type="number"
            sx={{ width: "50%", margin: "2% auto" }}
            required
            onChange={(e) => setForm({ ...form, maxPatients: e.target.value })}
            label="Max Patients"
            variant="outlined"
            value={form.maxPatients}
          />
          <TextField
            min="0"
            type="number"
            sx={{ width: "50%", margin: "2% auto" }}
            required
            onChange={(e) =>
              setForm({ ...form, currentAppointments: e.target.value })
            }
            label="Current Appointments"
            variant="outlined"
            value={form.currentAppointments}
          />
          <Box sx={{ margin: "1% auto" }}>
            <h3>Please select specialization</h3>
            <ul>
              {specializationList.map(({ name }, index) => {
                return (
                  <li key={index}>
                    <div>
                      <div>
                        <input
                          type="radio"
                          id={`specialization-${index}`}
                          name="specialization"
                          value={name}
                          checked={form.specialization === name}
                          onChange={handleSpecializationChange}
                        />
                        <label htmlFor={`specialization-${index}`}>
                          {name}
                        </label>
                      </div>
                    </div>
                  </li>
                );
              })}
            </ul>
            {form.specialization && (
              <Typography variant="body2" sx={{ color: "#585858" }}>
                Selected: <strong>{form.specialization}</strong>
              </Typography>
            )}
          </Box>
          <Button
            sx={{ width: "50%", margin: "2% auto" }}
            variant="contained"
            type="submit"
          >
            Submit
          </Button>
        </Box>
      </form>
    </Paper>
  );
};

export default Edit;