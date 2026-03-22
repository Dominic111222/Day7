package Thread;
@Test
void testReserveWhenBookTitleIsNull() {
    Library lib = new Library();

    assertThrows(IllegalArgumentException.class, () -> {
        lib.addBook(null);
    });
}

@Test
void testReserveWhenBookTitleIsBlank() {
    Library lib = new Library();

    assertThrows(IllegalArgumentException.class, () -> {
        lib.addBook("");
    });
}

@Test
void testReserveWhenBookTitleContainsOnlyWhiteSpaces() {
    Library lib = new Library();

    assertThrows(IllegalArgumentException.class, () -> {
        lib.addBook("   ");
    });
}

@Test
void BorrowBookSuccessfully() {
    Library lib = new Library();
    lib.addBook("Java");

    lib.borrowBook("Java");
    assertEquals(STATUS.BOOKED, lib.getBooks().get(0).getStatus());
}

@Test
void AlreadyBorrowedBook() {
    Library lib = new Library();
    lib.addBook("Java");

    lib.borrowBook("Java")
    lib.borrowBook("Java");
    
    assertEquals(STATUS.BOOKED, lib.getBooks().get(0).getStatus());
}
