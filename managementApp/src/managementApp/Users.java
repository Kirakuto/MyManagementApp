package managementApp;

import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author Izan
 */
public class Users implements Serializable, Comparable {

    private String name;
    private String id;
    private String direction;
    private String description;

    public Users(String name, String id, String direccion, String descripcion) {
        this.name = name;
        this.id = id;
        this.direction = direccion;
        this.description = descripcion;
    }

    @Override
    public int compareTo(Object obj) {
        Users con = (Users) obj;
        return this.id.compareTo(con.getId());
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 83 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Users other = (Users) obj;
        return Objects.equals(this.id, other.id);
    }

    public String gatName() {
        return name;
    }

    public void setName(String nombre) {
        this.name = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String dni) {
        this.id = id;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return name + "," + id + "," + direction + "," + description;
    }
}
