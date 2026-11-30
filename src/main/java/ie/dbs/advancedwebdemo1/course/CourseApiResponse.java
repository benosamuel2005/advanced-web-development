
package ie.dbs.advancedwebdemo1.course;

public class CourseApiResponse {

    private Long id;
    private String name;
    private int capacity;
    private Long trainerId;
    private String trainerName;

    public CourseApiResponse() {
    }

    public CourseApiResponse(Long id, String name, int capacity,
                             Long trainerId, String trainerName) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.trainerId = trainerId;
        this.trainerName = trainerName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public Long getTrainerId() {
        return trainerId;
    }

    public void setTrainerId(Long trainerId) {
        this.trainerId = trainerId;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }
}
