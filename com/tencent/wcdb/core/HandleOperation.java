package com.tencent.wcdb.core;

import com.tencent.wcdb.base.CppObject;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.winq.Column;
import com.tencent.wcdb.winq.ConflictAction;
import com.tencent.wcdb.winq.Expression;
import com.tencent.wcdb.winq.OrderingTerm;
import com.tencent.wcdb.winq.ResultColumnConvertible;
import com.tencent.wcdb.winq.Statement;
import com.tencent.wcdb.winq.StatementDelete;
import com.tencent.wcdb.winq.StatementInsert;
import com.tencent.wcdb.winq.StatementSelect;
import com.tencent.wcdb.winq.StatementUpdate;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes37.dex */
public abstract class HandleOperation extends CppObject {
    public abstract boolean autoInvalidateHandle();

    public abstract Handle getHandle(boolean z);

    public void updateValue(int i, Column column, String str) throws Throwable {
        updateRow(new Value[]{new Value(i)}, new Column[]{column}, str);
    }

    public void updateValue(int i, Column column, String str, Expression expression) throws Throwable {
        updateRow(new Value[]{new Value(i)}, new Column[]{column}, str, expression);
    }

    public void updateValue(int i, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i2) throws Throwable {
        updateRow(new Value[]{new Value(i)}, new Column[]{column}, str, expression, orderingTerm, i2);
    }

    public void updateValue(int i, Column column, String str, OrderingTerm orderingTerm, int i2, int i3) throws Throwable {
        updateRow(new Value[]{new Value(i)}, new Column[]{column}, str, orderingTerm, i2, i3);
    }

    public void updateValue(long j, Column column, String str) throws Throwable {
        updateRow(new Value[]{new Value(j)}, new Column[]{column}, str);
    }

    public void updateValue(double d, Column column, String str, Expression expression) throws Throwable {
        updateRow(new Value[]{new Value(d)}, new Column[]{column}, str, expression);
    }

    public void updateValue(double d, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(d)}, new Column[]{column}, str, expression, orderingTerm, i);
    }

    public void updateValue(double d, Column column, String str, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(d)}, new Column[]{column}, str, orderingTerm, i);
    }

    public void updateValue(double d, Column column, String str, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(d)}, new Column[]{column}, str, orderingTerm, i, i2);
    }

    public void updateValue(String str, Column column, String str2) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, str2);
    }

    public void updateValue(String str, Column column, String str2, Expression expression) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, str2, expression);
    }

    public void updateValue(String str, Column column, String str2, Expression expression, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, str2, expression, orderingTerm, i);
    }

    public void updateValue(String str, Column column, String str2, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, str2, orderingTerm, i, i2);
    }

    public void updateValue(byte[] bArr, Column column, String str) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, str);
    }

    public void updateValue(byte[] bArr, Column column, String str, Expression expression) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, str, expression);
    }

    public void updateValue(byte[] bArr, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, str, expression, orderingTerm, i);
    }

    public void updateValue(byte[] bArr, Column column, String str, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, str, orderingTerm, i, i2);
    }

    public void updateValue(Value value, Column column, String str) throws Throwable {
        if (value == null) {
            value = new Value();
        }
        updateRow(new Value[]{value}, new Column[]{column}, str);
    }

    public void updateValue(Value value, Column column, String str, Expression expression) throws Throwable {
        if (value == null) {
            value = new Value();
        }
        updateRow(new Value[]{value}, new Column[]{column}, str, expression);
    }

    public void updateValue(Value value, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i) throws Throwable {
        if (value == null) {
            value = new Value();
        }
        updateRow(new Value[]{value}, new Column[]{column}, str, expression, orderingTerm, i);
    }

    public void updateValue(Value value, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{value}, new Column[]{column}, str, expression, orderingTerm, i, i2);
    }

    public void updateValue(Value value, Column column, String str, OrderingTerm orderingTerm, int i) throws Throwable {
        if (value == null) {
            value = new Value();
        }
        updateRow(new Value[]{value}, new Column[]{column}, str, orderingTerm, i);
    }

    public void updateValue(Value value, Column column, String str, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{value}, new Column[]{column}, str, orderingTerm, i, i2);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(str);
        return getAllRowsFromStatement(statementSelect);
    }

    public void beginTransaction() {
        WCDBException wCDBExceptionCreateException;
        Handle handle = getHandle(true);
        try {
            if (!Handle.beginTransaction(handle.getCppHandle())) {
                wCDBExceptionCreateException = handle.createException();
            } else {
                wCDBExceptionCreateException = null;
            }
            if (wCDBExceptionCreateException == null) {
            } else {
                throw wCDBExceptionCreateException;
            }
        } finally {
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
        }
    }

    public void commitTransaction() {
        WCDBException wCDBExceptionCreateException;
        Handle handle = getHandle(true);
        try {
            if (!Handle.commitTransaction(handle.getCppHandle())) {
                wCDBExceptionCreateException = handle.createException();
            } else {
                wCDBExceptionCreateException = null;
            }
            if (wCDBExceptionCreateException == null) {
            } else {
                throw wCDBExceptionCreateException;
            }
        } finally {
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
        }
    }

    public boolean isInTransaction() {
        Handle handle = getHandle(false);
        try {
            boolean zIsInTransaction = Handle.isInTransaction(handle.getCppHandle());
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
            return zIsInTransaction;
        } catch (Throwable th) {
            if (handle != null && autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public void rollbackTransaction() {
        Handle handle = getHandle(true);
        try {
            Handle.rollbackTransaction(handle.getCppHandle());
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
        } catch (Throwable th) {
            if (handle != null && autoInvalidateHandle()) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public void deleteValue(String str) {
        StatementDelete statementDelete = new StatementDelete();
        statementDelete.deleteFrom(str);
        deleteValue(statementDelete);
    }

    public void execute(Statement statement) {
        WCDBException wCDBExceptionCreateException;
        Handle handle = getHandle(statement.isWriteStatement());
        try {
            if (!Handle.execute(handle.getCppHandle(), CppObject.get((CppObject) statement))) {
                wCDBExceptionCreateException = handle.createException();
            } else {
                wCDBExceptionCreateException = null;
            }
            if (wCDBExceptionCreateException == null) {
            } else {
                throw wCDBExceptionCreateException;
            }
        } finally {
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
        }
    }

    public List<Value[]> getAllRowsFromSQL(String str) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(str);
            try {
                List<Value[]> multiRows = preparedStatementPreparedWithMainStatement.getMultiRows();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                return multiRows;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<Value[]> getAllRowsFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<Value[]> multiRows = preparedStatementPreparedWithMainStatement.getMultiRows();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                return multiRows;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<byte[]> getOneColumnBLOBFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<byte[]> oneColumnBLOB = preparedStatementPreparedWithMainStatement.getOneColumnBLOB();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                return oneColumnBLOB;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<Double> getOneColumnDoubleFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<Double> oneColumnDouble = preparedStatementPreparedWithMainStatement.getOneColumnDouble();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                return oneColumnDouble;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<Float> getOneColumnFloatFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<Float> oneColumnFloat = preparedStatementPreparedWithMainStatement.getOneColumnFloat();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                return oneColumnFloat;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<Value> getOneColumnFromSQL(String str) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(str);
            try {
                List<Value> oneColumn = preparedStatementPreparedWithMainStatement.getOneColumn();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                return oneColumn;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<Value> getOneColumnFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<Value> oneColumn = preparedStatementPreparedWithMainStatement.getOneColumn();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                return oneColumn;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<Integer> getOneColumnIntFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<Integer> oneColumnInt = preparedStatementPreparedWithMainStatement.getOneColumnInt();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                return oneColumnInt;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<Long> getOneColumnLongFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<Long> oneColumnLong = preparedStatementPreparedWithMainStatement.getOneColumnLong();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                return oneColumnLong;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<String> getOneColumnStringFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<String> oneColumnString = preparedStatementPreparedWithMainStatement.getOneColumnString();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                return oneColumnString;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public Value[] getOneRowFromSQL(String str) throws Throwable {
        Handle handle = getHandle(false);
        Value[] oneRow = null;
        try {
            PreparedStatement preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(str);
            try {
                preparedStatementPreparedWithMainStatement.step();
                if (!preparedStatementPreparedWithMainStatement.isDone()) {
                    oneRow = preparedStatementPreparedWithMainStatement.getOneRow();
                }
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                return oneRow;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Value[] getOneRowFromStatement(Statement statement) throws Throwable {
        Handle handle = getHandle(false);
        Value[] oneRow = null;
        try {
            PreparedStatement preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                preparedStatementPreparedWithMainStatement.step();
                if (!preparedStatementPreparedWithMainStatement.isDone()) {
                    oneRow = preparedStatementPreparedWithMainStatement.getOneRow();
                }
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                return oneRow;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Value getValueFromSQL(String str) throws Throwable {
        Handle handle = getHandle(false);
        Value value = null;
        try {
            PreparedStatement preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(str);
            try {
                preparedStatementPreparedWithMainStatement.step();
                if (!preparedStatementPreparedWithMainStatement.isDone()) {
                    value = preparedStatementPreparedWithMainStatement.getValue(0);
                }
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                return value;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Value getValueFromStatement(Statement statement) throws Throwable {
        Handle handle = getHandle(false);
        Value value = null;
        try {
            PreparedStatement preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                preparedStatementPreparedWithMainStatement.step();
                if (!preparedStatementPreparedWithMainStatement.isDone()) {
                    value = preparedStatementPreparedWithMainStatement.getValue(0);
                }
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                return value;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void runPausableTransaction(PausableTransaction pausableTransaction) {
        WCDBException wCDBExceptionCreateException;
        Handle handle = getHandle(true);
        try {
            if (!handle.runPausableTransaction(handle.getCppHandle(), pausableTransaction)) {
                wCDBExceptionCreateException = handle.createException();
            } else {
                wCDBExceptionCreateException = null;
            }
            if (wCDBExceptionCreateException == null) {
            } else {
                throw wCDBExceptionCreateException;
            }
        } finally {
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
        }
    }

    public void runTransaction(Transaction transaction) {
        WCDBException wCDBExceptionCreateException;
        Handle handle = getHandle(true);
        try {
            if (!handle.runTransaction(handle.getCppHandle(), transaction)) {
                wCDBExceptionCreateException = handle.createException();
            } else {
                wCDBExceptionCreateException = null;
            }
            if (wCDBExceptionCreateException == null) {
            } else {
                throw wCDBExceptionCreateException;
            }
        } finally {
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
        }
    }

    public void execute(String str) {
        WCDBException wCDBExceptionCreateException;
        Handle handle = getHandle(false);
        try {
            if (!Handle.executeSQL(handle.getCppHandle(), str)) {
                wCDBExceptionCreateException = handle.createException();
            } else {
                wCDBExceptionCreateException = null;
            }
            if (wCDBExceptionCreateException == null) {
            } else {
                throw wCDBExceptionCreateException;
            }
        } finally {
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
        }
    }

    private void deleteValue(StatementDelete statementDelete) {
        Handle handle = getHandle(true);
        try {
            handle.execute(statementDelete);
        } finally {
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
        }
    }

    private void updateRow(Value[] valueArr, StatementUpdate statementUpdate) throws Throwable {
        Handle handle = getHandle(true);
        try {
            PreparedStatement preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statementUpdate);
            try {
                preparedStatementPreparedWithMainStatement.bindRow(valueArr);
                preparedStatementPreparedWithMainStatement.step();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                if (autoInvalidateHandle()) {
                    handle.invalidate();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void deleteValue(String str, Expression expression) {
        StatementDelete statementDelete = new StatementDelete();
        statementDelete.deleteFrom(str);
        statementDelete.where(expression);
        deleteValue(statementDelete);
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, String str) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(str);
        return getOneRowFromStatement(statementSelect);
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, String str) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        return getValueFromStatement(statementSelect);
    }

    public void insertOrIgnoreRow(Value[] valueArr, Column[] columnArr, String str) {
        insertOrIgnoreRows(Collections.singleton(valueArr), columnArr, str);
    }

    public void insertOrIgnoreRows(Collection<Value[]> collection, Column[] columnArr, String str) {
        insertRows(collection, columnArr, str, ConflictAction.Ignore);
    }

    public void insertOrReplaceRow(Value[] valueArr, Column[] columnArr, String str) {
        insertOrReplaceRows(Collections.singleton(valueArr), columnArr, str);
    }

    public void insertOrReplaceRows(Collection<Value[]> collection, Column[] columnArr, String str) {
        insertRows(collection, columnArr, str, ConflictAction.Replace);
    }

    public void insertRow(Value[] valueArr, Column[] columnArr, String str) {
        insertRows(Collections.singleton(valueArr), columnArr, str);
    }

    public void insertRows(Collection<Value[]> collection, Column[] columnArr, String str) {
        insertRows(collection, columnArr, str, ConflictAction.None);
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, String str) throws Throwable {
        StatementUpdate statementUpdate = new StatementUpdate();
        statementUpdate.update(str);
        statementUpdate.setColumnsToBindParameters(columnArr);
        updateRow(valueArr, statementUpdate);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        return getAllRowsFromStatement(statementSelect);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, String str, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        return getOneRowFromStatement(statementSelect);
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, String str, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        return getValueFromStatement(statementSelect);
    }

    public void insertRows(Collection<Value[]> collection, StatementInsert statementInsert, Handle handle) {
        PreparedStatement preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statementInsert);
        try {
            for (Value[] valueArr : collection) {
                preparedStatementPreparedWithMainStatement.reset();
                preparedStatementPreparedWithMainStatement.bindRow(valueArr);
                preparedStatementPreparedWithMainStatement.step();
            }
        } finally {
            preparedStatementPreparedWithMainStatement.finalizeStatement();
        }
    }

    public void deleteValue(String str, OrderingTerm orderingTerm, int i) {
        StatementDelete statementDelete = new StatementDelete();
        statementDelete.deleteFrom(str);
        statementDelete.orderBy(orderingTerm);
        statementDelete.limit(i);
        deleteValue(statementDelete);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, String str, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(str);
        statementSelect.where(expression);
        return getOneRowFromStatement(statementSelect);
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        return getValueFromStatement(statementSelect);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(str);
        statementSelect.where(expression);
        return getAllRowsFromStatement(statementSelect);
    }

    public void deleteValue(String str, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementDelete statementDelete = new StatementDelete();
        statementDelete.deleteFrom(str);
        statementDelete.where(expression);
        statementDelete.orderBy(orderingTerm);
        statementDelete.limit(i);
        deleteValue(statementDelete);
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, String str, Expression expression) throws Throwable {
        StatementUpdate statementUpdate = new StatementUpdate();
        statementUpdate.update(str);
        statementUpdate.setColumnsToBindParameters(columnArr);
        statementUpdate.where(expression);
        updateRow(valueArr, statementUpdate);
    }

    private void insertRows(final Collection<Value[]> collection, Column[] columnArr, String str, ConflictAction conflictAction) {
        final StatementInsert statementInsert = new StatementInsert();
        statementInsert.insertInto(str);
        statementInsert.columns(columnArr);
        statementInsert.valuesWithBindParameters(columnArr.length);
        if (conflictAction == ConflictAction.Replace) {
            statementInsert.orReplace();
        } else if (conflictAction == ConflictAction.Ignore) {
            statementInsert.orIgnore();
        }
        Handle handle = getHandle(true);
        try {
            if (collection.size() > 1) {
                handle.runTransaction(new Transaction() { // from class: com.tencent.wcdb.core.HandleOperation.1
                    @Override // com.tencent.wcdb.core.Transaction
                    public boolean insideTransaction(Handle handle2) {
                        HandleOperation.this.insertRows(collection, statementInsert, handle2);
                        return true;
                    }
                });
            } else {
                insertRows(collection, statementInsert, handle);
            }
        } finally {
            if (autoInvalidateHandle()) {
                handle.invalidate();
            }
        }
    }

    public void deleteValue(String str, OrderingTerm orderingTerm, int i, int i2) {
        StatementDelete statementDelete = new StatementDelete();
        statementDelete.deleteFrom(str);
        statementDelete.orderBy(orderingTerm);
        statementDelete.limit(i);
        statementDelete.offset(i2);
        deleteValue(statementDelete);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, String str, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(1L);
        statementSelect.offset(i);
        return getOneRowFromStatement(statementSelect);
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(1L);
        statementSelect.offset(i);
        return getValueFromStatement(statementSelect);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getAllRowsFromStatement(statementSelect);
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, String str, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneRowFromStatement(statementSelect);
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getValueFromStatement(statementSelect);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getAllRowsFromStatement(statementSelect);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public void deleteValue(String str, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementDelete statementDelete = new StatementDelete();
        statementDelete.deleteFrom(str);
        statementDelete.where(expression);
        statementDelete.orderBy(orderingTerm);
        statementDelete.limit(i);
        statementDelete.offset(i2);
        deleteValue(statementDelete);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getAllRowsFromStatement(statementSelect);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, String str, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(1L);
        statementSelect.offset(i);
        return getOneRowFromStatement(statementSelect);
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(1L);
        statementSelect.offset(i);
        return getValueFromStatement(statementSelect);
    }

    public void updateValue(int i, Column column, String str, OrderingTerm orderingTerm, int i2) throws Throwable {
        updateRow(new Value[]{new Value(i)}, new Column[]{column}, str, orderingTerm, i2);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(str);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getAllRowsFromStatement(statementSelect);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, String str, OrderingTerm orderingTerm, int i) throws Throwable {
        StatementUpdate statementUpdate = new StatementUpdate();
        statementUpdate.update(str);
        statementUpdate.setColumnsToBindParameters(columnArr);
        statementUpdate.orderBy(orderingTerm);
        statementUpdate.limit(i);
        updateRow(valueArr, statementUpdate);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public void updateValue(String str, Column column, String str2, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, str2, orderingTerm, i);
    }

    public void updateValue(byte[] bArr, Column column, String str, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, str, orderingTerm, i);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, String str, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getAllRowsFromStatement(statementSelect);
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, String str, Expression expression, OrderingTerm orderingTerm, int i) throws Throwable {
        StatementUpdate statementUpdate = new StatementUpdate();
        statementUpdate.update(str);
        statementUpdate.setColumnsToBindParameters(columnArr);
        statementUpdate.where(expression);
        statementUpdate.orderBy(orderingTerm);
        statementUpdate.limit(i);
        updateRow(valueArr, statementUpdate);
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, String str, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        StatementUpdate statementUpdate = new StatementUpdate();
        statementUpdate.update(str);
        statementUpdate.setColumnsToBindParameters(columnArr);
        statementUpdate.orderBy(orderingTerm);
        statementUpdate.limit(i);
        statementUpdate.offset(i2);
        updateRow(valueArr, statementUpdate);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, String str, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(str);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public void updateValue(int i, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i2, int i3) throws Throwable {
        updateRow(new Value[]{new Value(i)}, new Column[]{column}, str, expression, orderingTerm, i2, i3);
    }

    public void updateValue(String str, Column column, String str2, Expression expression, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, str2, expression, orderingTerm, i, i2);
    }

    public void updateValue(byte[] bArr, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, str, expression, orderingTerm, i, i2);
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, String str, Expression expression, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        StatementUpdate statementUpdate = new StatementUpdate();
        statementUpdate.update(str);
        statementUpdate.setColumnsToBindParameters(columnArr);
        statementUpdate.where(expression);
        statementUpdate.orderBy(orderingTerm);
        statementUpdate.limit(i);
        statementUpdate.offset(i2);
        updateRow(valueArr, statementUpdate);
    }

    public void updateValue(double d, Column column, String str, Expression expression, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(d)}, new Column[]{column}, str, expression, orderingTerm, i, i2);
    }
}
