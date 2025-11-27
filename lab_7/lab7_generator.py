def generate(n, fill2 ,fill='#'):
    """
    Створює зубчастий масив для малюнка з ромбом усередині квадрата.
    n — розмір сторони квадрата (має бути парним для симетрії).
    fill — символ-заповнювач сірої зони.
    """
    arr = []

    for i in range(n):
        row = []
        for j in range(n):
            # умова для ромба (всередині — пробіли)
            if abs(i - n//2) + abs(j - n//2) < n//2:
                row.append(' ')
            else:
                row.append(fill)
        row[n-1] = fill2
        arr.append(row)

    return arr
