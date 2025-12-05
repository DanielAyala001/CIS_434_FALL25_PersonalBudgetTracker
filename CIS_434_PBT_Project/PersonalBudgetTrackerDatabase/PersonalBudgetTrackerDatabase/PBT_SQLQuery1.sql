Use master;
IF DB_ID('PBT_DB') IS NULL
CREATE DATABASE PBT_DB;
GO

USE PBT_DB;
GO

IF OBJECT_ID('transactions', 'U') IS NOT NULL
    DROP TABLE transactions;
	GO

CREATE TABLE transactions (
    transactionID INT IDENTITY(1,1) PRIMARY KEY,
    date DATE NOT NULL,
    category VARCHAR(50),
	type VARCHAR(10) CHECK (type IN ('income','expense')),
    amount DECIMAL(10,2) NOT NULL
);














Insert into transactions values('2020-02-15', 'dining', 'expense', 35);
Insert into transactions values('2020-02-13', 'salary', 'income', 100);
SELECT * FROM PBT_DB.dbo.transactions;
GO