class Laces:

    color: str
    length: float 
    
    def __init__(self, color, length) -> None:
        self.color = color
        self.length = length

class Color:

    upperColor: str    
    bottomColor: str    

    def __init__(self, upperColor, bottomColor) -> None:
        self.upperColor = upperColor
        self.bottomColor = bottomColor

class Shoes(Color, Laces):
    
    name: 'str'
    
    def __init__(self, name) -> None:
        Color.__init__(self, upperColor='Black', bottomColor='Yellow')
        Laces.__init__(self, color= 'Green', length=10)
        self.name = name 

    def __str__(self) -> str:
        return f'Shoes colors are {self.upperColor} and {self.bottomColor} \n Shoes laces are {self.color} and that length {self.length}' 


