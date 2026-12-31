package sealedInterfaces;

// child interface of Showable and Parent of Copyable
public sealed interface Displayable extends Showable permits Copyable {
    
}
