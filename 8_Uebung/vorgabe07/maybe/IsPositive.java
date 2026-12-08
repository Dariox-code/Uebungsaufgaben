class IsPositive implements Int2BooleanFunction{
    public boolean run(int x) {
        if (x > 0) {
            return true;
        } else {
            return false;
        }
    }
}
