from pprint import pprint 
from lab7_generator import generate

size = int(input('Enter matrix size: '))

symb = input('Enter symbol: ')
if len(symb) > 1 or symb == '' or symb == ' ':
    raise 

pprint(generate(size, symb))
