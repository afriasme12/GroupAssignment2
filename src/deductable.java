public interface deductable {
    //**Determine is deductible has been met**
    //**Takes no parameters and returns a boolean**
    boolean deductibleMet();

    //**Determine if total out of pocket amount has been met**
    //**Takes no parameters and returns a boolean**
    boolean totalOutOfPocketMet();
}
