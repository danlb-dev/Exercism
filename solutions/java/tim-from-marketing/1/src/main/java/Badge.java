class Badge {
    public String print(Integer id, String name, String department) {
        String idSection = id != null ? String.format("[%s] - ", id) : "";
        String depSection = department != null ? department.toUpperCase() : "OWNER";
        String pMessage = idSection + name + " - " + depSection;
        return pMessage;
    }
}