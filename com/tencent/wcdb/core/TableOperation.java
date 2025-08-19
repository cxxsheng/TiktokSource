package com.tencent.wcdb.core;

import com.tencent.wcdb.base.Value;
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
public class TableOperation {
    public Database database;
    public String tableName;

    public Database getDatabase() {
        return this.database;
    }

    public String getTableName() {
        return this.tableName;
    }

    public void updateValue(int i, Column column) {
        updateRow(new Value[]{new Value(i)}, new Column[]{column});
    }

    public void updateValue(int i, Column column, Expression expression) {
        updateRow(new Value[]{new Value(i)}, new Column[]{column}, expression);
    }

    public void updateValue(int i, Column column, Expression expression, OrderingTerm orderingTerm, int i2, int i3) throws Throwable {
        updateRow(new Value[]{new Value(i)}, new Column[]{column}, expression, orderingTerm, i2, i3);
    }

    public void updateValue(int i, Column column, OrderingTerm orderingTerm, int i2) throws Throwable {
        updateRow(new Value[]{new Value(i)}, new Column[]{column}, orderingTerm, i2);
    }

    public void updateValue(long j, Column column) {
        updateRow(new Value[]{new Value(j)}, new Column[]{column});
    }

    public void updateValue(long j, Column column, Expression expression) {
        updateRow(new Value[]{new Value(j)}, new Column[]{column}, expression);
    }

    public void updateValue(long j, Column column, Expression expression, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(j)}, new Column[]{column}, expression, orderingTerm, i);
    }

    public void updateValue(long j, Column column, Expression expression, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(j)}, new Column[]{column}, expression, orderingTerm, i, i2);
    }

    public void updateValue(long j, Column column, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(j)}, new Column[]{column}, orderingTerm, i);
    }

    public void updateValue(long j, Column column, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(j)}, new Column[]{column}, orderingTerm, i, i2);
    }

    public void updateValue(float f, Column column) {
        updateRow(new Value[]{new Value(f)}, new Column[]{column});
    }

    public void updateValue(float f, Column column, Expression expression) {
        updateRow(new Value[]{new Value(f)}, new Column[]{column}, expression);
    }

    public void updateValue(float f, Column column, Expression expression, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(f)}, new Column[]{column}, expression, orderingTerm, i);
    }

    public void updateValue(float f, Column column, Expression expression, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(f)}, new Column[]{column}, expression, orderingTerm, i, i2);
    }

    public void updateValue(float f, Column column, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(f)}, new Column[]{column}, orderingTerm, i);
    }

    public void updateValue(double d, Column column) {
        updateRow(new Value[]{new Value(d)}, new Column[]{column});
    }

    public void updateValue(double d, Column column, Expression expression) {
        updateRow(new Value[]{new Value(d)}, new Column[]{column}, expression);
    }

    public void updateValue(double d, Column column, Expression expression, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(d)}, new Column[]{column}, expression, orderingTerm, i);
    }

    public void updateValue(double d, Column column, Expression expression, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(d)}, new Column[]{column}, expression, orderingTerm, i, i2);
    }

    public void updateValue(double d, Column column, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(d)}, new Column[]{column}, orderingTerm, i);
    }

    public void updateValue(double d, Column column, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(d)}, new Column[]{column}, orderingTerm, i, i2);
    }

    public void updateValue(String str, Column column) {
        updateRow(new Value[]{new Value(str)}, new Column[]{column});
    }

    public void updateValue(String str, Column column, Expression expression) {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, expression);
    }

    public void updateValue(String str, Column column, Expression expression, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, expression, orderingTerm, i, i2);
    }

    public void updateValue(String str, Column column, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, orderingTerm, i);
    }

    public void updateValue(byte[] bArr, Column column) {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column});
    }

    public void updateValue(byte[] bArr, Column column, Expression expression) {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, expression);
    }

    public void updateValue(byte[] bArr, Column column, Expression expression, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, expression, orderingTerm, i, i2);
    }

    public void updateValue(byte[] bArr, Column column, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, orderingTerm, i);
    }

    public void updateValue(Value value, Column column) {
        updateRow(new Value[]{value}, new Column[]{column});
    }

    public void updateValue(Value value, Column column, Expression expression) {
        updateRow(new Value[]{value}, new Column[]{column}, expression);
    }

    public void updateValue(Value value, Column column, Expression expression, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{value}, new Column[]{column}, expression, orderingTerm, i);
    }

    public void updateValue(Value value, Column column, Expression expression, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{value}, new Column[]{column}, expression, orderingTerm, i, i2);
    }

    public void updateValue(Value value, Column column, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{value}, new Column[]{column}, orderingTerm, i, i2);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(this.tableName);
        return getAllRowsFromStatement(statementSelect);
    }

    public void deleteValue() {
        StatementDelete statementDelete = new StatementDelete();
        statementDelete.deleteFrom(this.tableName);
        deleteValue(statementDelete);
    }

    public void deleteValue(Expression expression) {
        StatementDelete statementDelete = new StatementDelete();
        statementDelete.deleteFrom(this.tableName);
        statementDelete.where(expression);
        deleteValue(statementDelete);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        return getValueFromStatement(statementSelect);
    }

    public List<Value[]> getAllRowsFromStatement(Statement statement) {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<Value[]> multiRows = preparedStatementPreparedWithMainStatement.getMultiRows();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                handle.invalidate();
                return multiRows;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                handle.invalidate();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<byte[]> getOneColumnBLOBFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<byte[]> oneColumnBLOB = preparedStatementPreparedWithMainStatement.getOneColumnBLOB();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                handle.invalidate();
                return oneColumnBLOB;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                handle.invalidate();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<Double> getOneColumnDoubleFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<Double> oneColumnDouble = preparedStatementPreparedWithMainStatement.getOneColumnDouble();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                handle.invalidate();
                return oneColumnDouble;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                handle.invalidate();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<Float> getOneColumnFloatFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<Float> oneColumnFloat = preparedStatementPreparedWithMainStatement.getOneColumnFloat();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                handle.invalidate();
                return oneColumnFloat;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                handle.invalidate();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<Value> getOneColumnFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<Value> oneColumn = preparedStatementPreparedWithMainStatement.getOneColumn();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                handle.invalidate();
                return oneColumn;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                handle.invalidate();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<Integer> getOneColumnIntFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<Integer> oneColumnInt = preparedStatementPreparedWithMainStatement.getOneColumnInt();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                handle.invalidate();
                return oneColumnInt;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                handle.invalidate();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<Long> getOneColumnLongFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<Long> oneColumnLong = preparedStatementPreparedWithMainStatement.getOneColumnLong();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                handle.invalidate();
                return oneColumnLong;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                handle.invalidate();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public List<String> getOneColumnStringFromStatement(Statement statement) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(false);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                List<String> oneColumnString = preparedStatementPreparedWithMainStatement.getOneColumnString();
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                handle.invalidate();
                return oneColumnString;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                handle.invalidate();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPreparedWithMainStatement = null;
        }
    }

    public Value[] getOneRowFromStatement(Statement statement) throws Throwable {
        Handle handle = this.database.getHandle(false);
        Value[] oneRow = null;
        try {
            PreparedStatement preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                preparedStatementPreparedWithMainStatement.step();
                if (!preparedStatementPreparedWithMainStatement.isDone()) {
                    oneRow = preparedStatementPreparedWithMainStatement.getOneRow();
                }
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                handle.invalidate();
                return oneRow;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                handle.invalidate();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Value getValueFromStatement(Statement statement) throws Throwable {
        Handle handle = this.database.getHandle(false);
        Value value = null;
        try {
            PreparedStatement preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statement);
            try {
                preparedStatementPreparedWithMainStatement.step();
                if (!preparedStatementPreparedWithMainStatement.isDone()) {
                    value = preparedStatementPreparedWithMainStatement.getValue(0);
                }
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                handle.invalidate();
                return value;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPreparedWithMainStatement != null) {
                    preparedStatementPreparedWithMainStatement.finalizeStatement();
                }
                handle.invalidate();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void deleteValue(StatementDelete statementDelete) {
        Handle handle = this.database.getHandle(true);
        try {
            handle.execute(statementDelete);
        } finally {
            handle.invalidate();
        }
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(this.tableName);
        return getOneRowFromStatement(statementSelect);
    }

    public void insertOrIgnoreRow(Value[] valueArr, Column[] columnArr) {
        insertOrIgnoreRows(Collections.singleton(valueArr), columnArr);
    }

    public void insertOrIgnoreRows(Collection<Value[]> collection, Column[] columnArr) {
        insertRows(collection, columnArr, ConflictAction.Ignore);
    }

    public void insertOrReplaceRow(Value[] valueArr, Column[] columnArr) {
        insertOrReplaceRows(Collections.singleton(valueArr), columnArr);
    }

    public void insertOrReplaceRows(Collection<Value[]> collection, Column[] columnArr) {
        insertRows(collection, columnArr, ConflictAction.Replace);
    }

    public void insertRow(Value[] valueArr, Column[] columnArr) {
        insertRows(Collections.singleton(valueArr), columnArr);
    }

    public void insertRows(Collection<Value[]> collection, Column[] columnArr) {
        insertRows(collection, columnArr, ConflictAction.None);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        return getAllRowsFromStatement(statementSelect);
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        return getOneRowFromStatement(statementSelect);
    }

    private void updateRow(Value[] valueArr, StatementUpdate statementUpdate) throws Throwable {
        PreparedStatement preparedStatementPreparedWithMainStatement;
        Handle handle = this.database.getHandle(true);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statementUpdate);
        } catch (Throwable th) {
            th = th;
        }
        try {
            preparedStatementPreparedWithMainStatement.bindRow(valueArr);
            preparedStatementPreparedWithMainStatement.step();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            handle.invalidate();
        } catch (Throwable th2) {
            th = th2;
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            handle.invalidate();
            throw th;
        }
    }

    public void updateRow(Value[] valueArr, Column[] columnArr) {
        StatementUpdate statementUpdate = new StatementUpdate();
        statementUpdate.update(this.tableName);
        statementUpdate.setColumnsToBindParameters(columnArr);
        updateRow(valueArr, statementUpdate);
    }

    public void deleteValue(OrderingTerm orderingTerm, int i) {
        StatementDelete statementDelete = new StatementDelete();
        statementDelete.deleteFrom(this.tableName);
        statementDelete.orderBy(orderingTerm);
        statementDelete.limit(i);
        deleteValue(statementDelete);
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        return getOneRowFromStatement(statementSelect);
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        return getValueFromStatement(statementSelect);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        return getValueFromStatement(statementSelect);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, Expression expression) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        return getAllRowsFromStatement(statementSelect);
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, Expression expression) {
        StatementUpdate statementUpdate = new StatementUpdate();
        statementUpdate.update(this.tableName);
        statementUpdate.setColumnsToBindParameters(columnArr);
        statementUpdate.where(expression);
        updateRow(valueArr, statementUpdate);
    }

    public void deleteValue(Expression expression, OrderingTerm orderingTerm, int i) {
        StatementDelete statementDelete = new StatementDelete();
        statementDelete.deleteFrom(this.tableName);
        statementDelete.where(expression);
        statementDelete.orderBy(orderingTerm);
        statementDelete.limit(i);
        deleteValue(statementDelete);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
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

    private void insertRows(final Collection<Value[]> collection, Column[] columnArr, ConflictAction conflictAction) {
        final StatementInsert statementInsert = new StatementInsert();
        statementInsert.insertInto(this.tableName);
        statementInsert.columns(columnArr);
        statementInsert.valuesWithBindParameters(columnArr.length);
        if (conflictAction == ConflictAction.Replace) {
            statementInsert.orReplace();
        } else if (conflictAction == ConflictAction.Ignore) {
            statementInsert.orIgnore();
        }
        Handle handle = this.database.getHandle(true);
        try {
            if (collection.size() > 1) {
                handle.runTransaction(new Transaction() { // from class: com.tencent.wcdb.core.TableOperation.1
                    @Override // com.tencent.wcdb.core.Transaction
                    public boolean insideTransaction(Handle handle2) {
                        TableOperation.this.insertRows(collection, statementInsert, handle2);
                        return true;
                    }
                });
            } else {
                insertRows(collection, statementInsert, handle);
            }
        } finally {
            handle.invalidate();
        }
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(1L);
        statementSelect.offset(i);
        return getOneRowFromStatement(statementSelect);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getAllRowsFromStatement(statementSelect);
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getOneRowFromStatement(statementSelect);
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(1L);
        statementSelect.offset(i);
        return getValueFromStatement(statementSelect);
    }

    public void deleteValue(OrderingTerm orderingTerm, int i, int i2) {
        StatementDelete statementDelete = new StatementDelete();
        statementDelete.deleteFrom(this.tableName);
        statementDelete.orderBy(orderingTerm);
        statementDelete.limit(i);
        statementDelete.offset(i2);
        deleteValue(statementDelete);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, Expression expression, OrderingTerm orderingTerm) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        return getAllRowsFromStatement(statementSelect);
    }

    public void updateValue(Value value, Column column, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{value}, new Column[]{column}, orderingTerm, i);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getAllRowsFromStatement(statementSelect);
    }

    public Value[] getOneRow(ResultColumnConvertible[] resultColumnConvertibleArr, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(1L);
        statementSelect.offset(i);
        return getOneRowFromStatement(statementSelect);
    }

    public void deleteValue(Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementDelete statementDelete = new StatementDelete();
        statementDelete.deleteFrom(this.tableName);
        statementDelete.where(expression);
        statementDelete.orderBy(orderingTerm);
        statementDelete.limit(i);
        statementDelete.offset(i2);
        deleteValue(statementDelete);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public Value getValue(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(1L);
        statementSelect.offset(i);
        return getValueFromStatement(statementSelect);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, OrderingTerm orderingTerm, int i) throws Throwable {
        StatementUpdate statementUpdate = new StatementUpdate();
        statementUpdate.update(this.tableName);
        statementUpdate.setColumnsToBindParameters(columnArr);
        statementUpdate.orderBy(orderingTerm);
        statementUpdate.limit(i);
        updateRow(valueArr, statementUpdate);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(this.tableName);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getAllRowsFromStatement(statementSelect);
    }

    public void updateValue(String str, Column column, Expression expression, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, expression, orderingTerm, i);
    }

    public void updateValue(byte[] bArr, Column column, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, orderingTerm, i, i2);
    }

    public List<Value[]> getAllRows(ResultColumnConvertible[] resultColumnConvertibleArr, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertibleArr);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getAllRowsFromStatement(statementSelect);
    }

    public void updateValue(String str, Column column, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(str)}, new Column[]{column}, orderingTerm, i, i2);
    }

    public void updateValue(int i, Column column, OrderingTerm orderingTerm, int i2, int i3) throws Throwable {
        updateRow(new Value[]{new Value(i)}, new Column[]{column}, orderingTerm, i2, i3);
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        StatementUpdate statementUpdate = new StatementUpdate();
        statementUpdate.update(this.tableName);
        statementUpdate.setColumnsToBindParameters(columnArr);
        statementUpdate.orderBy(orderingTerm);
        statementUpdate.limit(i);
        statementUpdate.offset(i2);
        updateRow(valueArr, statementUpdate);
    }

    public void updateValue(float f, Column column, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        updateRow(new Value[]{new Value(f)}, new Column[]{column}, orderingTerm, i, i2);
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, Expression expression, OrderingTerm orderingTerm, int i) throws Throwable {
        StatementUpdate statementUpdate = new StatementUpdate();
        statementUpdate.update(this.tableName);
        statementUpdate.setColumnsToBindParameters(columnArr);
        statementUpdate.where(expression);
        statementUpdate.orderBy(orderingTerm);
        statementUpdate.limit(i);
        updateRow(valueArr, statementUpdate);
    }

    public void updateValue(byte[] bArr, Column column, Expression expression, OrderingTerm orderingTerm, int i) throws Throwable {
        updateRow(new Value[]{new Value(bArr)}, new Column[]{column}, expression, orderingTerm, i);
    }

    public List<Value> getOneColumn(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnFromStatement(statementSelect);
    }

    public List<byte[]> getOneColumnBLOB(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnBLOBFromStatement(statementSelect);
    }

    public List<Double> getOneColumnDouble(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnDoubleFromStatement(statementSelect);
    }

    public List<Float> getOneColumnFloat(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnFloatFromStatement(statementSelect);
    }

    public List<Integer> getOneColumnInt(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnIntFromStatement(statementSelect);
    }

    public List<Long> getOneColumnLong(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnLongFromStatement(statementSelect);
    }

    public List<String> getOneColumnString(ResultColumnConvertible resultColumnConvertible, Expression expression, OrderingTerm orderingTerm, int i, int i2) {
        StatementSelect statementSelect = new StatementSelect();
        statementSelect.select(resultColumnConvertible);
        statementSelect.from(this.tableName);
        statementSelect.where(expression);
        statementSelect.orderBy(orderingTerm);
        statementSelect.limit(i);
        statementSelect.offset(i2);
        return getOneColumnStringFromStatement(statementSelect);
    }

    public void updateValue(int i, Column column, Expression expression, OrderingTerm orderingTerm, int i2) throws Throwable {
        updateRow(new Value[]{new Value(i)}, new Column[]{column}, expression, orderingTerm, i2);
    }

    public void updateRow(Value[] valueArr, Column[] columnArr, Expression expression, OrderingTerm orderingTerm, int i, int i2) throws Throwable {
        StatementUpdate statementUpdate = new StatementUpdate();
        statementUpdate.update(this.tableName);
        statementUpdate.setColumnsToBindParameters(columnArr);
        statementUpdate.where(expression);
        statementUpdate.orderBy(orderingTerm);
        statementUpdate.limit(i);
        statementUpdate.offset(i2);
        updateRow(valueArr, statementUpdate);
    }
}
