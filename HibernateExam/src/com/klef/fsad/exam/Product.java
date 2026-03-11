package com.klef.fsad.exam;

import java.util.Date;

@Entity
@Table(name = "service")
public class Service {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "service_id")
    private int id;

    @Column(name = "service_name", nullable = false, length = 100)
    private String name;

    @Column(name = "service_date")
    @Temporal(TemporalType.DATE)
    private Date date;

    @Column(name = "service_status", length = 50)
    private String status;

    @Column(name = "service_description", length = 255)
    private String description;

    @Column(name = "service_cost")
    private double cost;

    // Default Constructor
    public Service() {}

    // Parameterized Constructor
    public Service(String name, Date date, String status, String description, double cost) {
        this.name = name;
        this.date = date;
        this.status = status;
        this.description = description;
        this.cost = cost;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }

    @Override
    public String toString() {
        return "Service [id=" + id + ", name=" + name + ", date=" + date +
               ", status=" + status + ", description=" + description + ", cost=" + cost + "]";
    }
}
