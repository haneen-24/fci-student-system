package sample.repository;

import sample.model.Course;

public class FileCourseRepository extends FileRepository<Course> {

    public FileCourseRepository() {
        super("data/courses.txt");
    }

    @Override
    protected String toLine(Course c) {
        return c.getCode() + "," + c.getName() + "," + c.getCreditHours() + "," + c.getCapacity();
    }

    @Override
    protected Course fromLine(String line) {
        String[] p = line.split(",");
        int capacity = p.length > 3
                ? Integer.parseInt(p[3].trim())
                : 30;
        return new Course(p[0].trim(), p[1].trim(),
                Integer.parseInt(p[2].trim()), capacity);
    }

    @Override
    protected boolean sameKey(Course a, Course b) {
        return a.getCode().equalsIgnoreCase(b.getCode());
    }
}
