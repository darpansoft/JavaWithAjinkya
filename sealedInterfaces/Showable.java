package sealedInterfaces;
// parrent Interface of Printable and Displayable
public sealed interface Showable permits Printable,Displayable{
    
}
