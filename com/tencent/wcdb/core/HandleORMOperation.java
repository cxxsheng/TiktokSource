package com.tencent.wcdb.core;

import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.chaincall.Delete;
import com.tencent.wcdb.chaincall.Insert;
import com.tencent.wcdb.chaincall.Select;
import com.tencent.wcdb.chaincall.Update;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.Expression;
import com.tencent.wcdb.winq.OrderingTerm;
import com.tencent.wcdb.winq.StatementDropIndex;
import com.tencent.wcdb.winq.StatementDropTable;
import java.util.Collection;
import java.util.List;

/* loaded from: classes37.dex */
public abstract class HandleORMOperation extends HandleOperation {
    public abstract Database getDatabase();

    public <T> void updateObject(T t2, Field<T>[] fieldArr, String str) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.table(str);
        updatePrepareUpdate.set(fieldArr);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.execute();
    }

    public <T> void updateObject(T t2, Field<T>[] fieldArr, String str, Expression expression) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.table(str);
        updatePrepareUpdate.set(fieldArr);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.where(expression);
        updatePrepareUpdate.execute();
    }

    public <T> void updateObject(T t2, Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.table(str);
        updatePrepareUpdate.set(fieldArr);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.where(expression);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.execute();
    }

    public <T> void updateObject(T t2, Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j, long j2) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.table(str);
        updatePrepareUpdate.set(fieldArr);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.where(expression);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.offset(j2);
        updatePrepareUpdate.execute();
    }

    public <T> void updateObject(T t2, Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.table(str);
        updatePrepareUpdate.set(fieldArr);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.execute();
    }

    public <T> T getFirstObject(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(1L);
        selectPrepareSelect.offset(j);
        return selectPrepareSelect.firstObject();
    }

    public <T, R extends T> R getFirstObject(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(1L);
        selectPrepareSelect.offset(j);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public <T> T getFirstObject(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(1L);
        selectPrepareSelect.offset(j);
        return selectPrepareSelect.firstObject();
    }

    public <T, R extends T> R getFirstObject(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(1L);
        selectPrepareSelect.offset(j);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        return selectPrepareSelect.allObjects();
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        return selectPrepareSelect.allObjects(cls);
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j, long j2) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        selectPrepareSelect.offset(j2);
        return selectPrepareSelect.allObjects();
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, long j, long j2, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        selectPrepareSelect.offset(j2);
        return selectPrepareSelect.allObjects(cls);
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        return selectPrepareSelect.allObjects();
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        return selectPrepareSelect.allObjects(cls);
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j, long j2) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        selectPrepareSelect.offset(j2);
        return selectPrepareSelect.allObjects();
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j, long j2, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        selectPrepareSelect.offset(j2);
        return selectPrepareSelect.allObjects(cls);
    }

    public Delete prepareDelete() {
        return new Delete(getHandle(true), false, autoInvalidateHandle());
    }

    public <T> Insert<T> prepareInsert() {
        return new Insert<>(getHandle(true), false, autoInvalidateHandle());
    }

    public <T> Select<T> prepareSelect() {
        return new Select<>(getHandle(false), false, autoInvalidateHandle());
    }

    public <T> Update<T> prepareUpdate() {
        return new Update<>(getHandle(true), false, autoInvalidateHandle());
    }

    public void dropIndex(String str) {
        StatementDropIndex statementDropIndex = new StatementDropIndex();
        statementDropIndex.dropIndex(str);
        statementDropIndex.ifExist();
        execute(statementDropIndex);
    }

    public void dropTable(String str) {
        StatementDropTable statementDropTable = new StatementDropTable();
        statementDropTable.dropTable(str);
        statementDropTable.ifExist();
        execute(statementDropTable);
    }

    public void deleteObjects(String str) {
        Delete deletePrepareDelete = prepareDelete();
        deletePrepareDelete.fromTable(str);
        deletePrepareDelete.execute();
    }

    public boolean tableExist(String str) {
        WCDBException wCDBExceptionCreateException;
        Handle handle = getHandle(false);
        int iTableExist = Handle.tableExist(handle.cppObj, str);
        if (iTableExist > 1) {
            wCDBExceptionCreateException = handle.createException();
        } else {
            wCDBExceptionCreateException = null;
        }
        if (autoInvalidateHandle()) {
            handle.invalidate();
        }
        if (wCDBExceptionCreateException == null) {
            if (iTableExist != 1) {
                return false;
            }
            return true;
        }
        throw wCDBExceptionCreateException;
    }

    public void deleteObjects(String str, Expression expression) {
        Delete deletePrepareDelete = prepareDelete();
        deletePrepareDelete.fromTable(str);
        deletePrepareDelete.where(expression);
        deletePrepareDelete.execute();
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        return selectPrepareSelect.allObjects();
    }

    public <T> T getFirstObject(Field<T>[] fieldArr, String str) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        return selectPrepareSelect.firstObject();
    }

    public <T> Table<T> getTable(String str, TableBinding<T> tableBinding) {
        return new Table<>(str, tableBinding, getDatabase());
    }

    public <T> void createTable(String str, TableBinding<T> tableBinding) {
        boolean zAutoInvalidateHandle;
        Handle handle = getHandle(true);
        try {
            if (tableBinding.baseBinding().createTable(str, handle)) {
                if (!zAutoInvalidateHandle || handle == null) {
                    return;
                } else {
                    return;
                }
            }
            throw handle.createException();
        } finally {
            if (autoInvalidateHandle() && handle != null) {
                handle.invalidate();
            }
        }
    }

    public <T> void createVirtualTable(String str, TableBinding<T> tableBinding) {
        boolean zAutoInvalidateHandle;
        Handle handle = getHandle(true);
        try {
            if (tableBinding.baseBinding().createVirtualTable(str, handle)) {
                if (!zAutoInvalidateHandle || handle == null) {
                    return;
                } else {
                    return;
                }
            }
            throw handle.createException();
        } finally {
            if (autoInvalidateHandle() && handle != null) {
                handle.invalidate();
            }
        }
    }

    public <T> void insertObject(T t2, Field<T>[] fieldArr, String str) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.intoTable(str);
        insertPrepareInsert.value(t2);
        insertPrepareInsert.onFields(fieldArr);
        insertPrepareInsert.execute();
    }

    public <T> void insertObjects(Collection<T> collection, Field<T>[] fieldArr, String str) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.intoTable(str);
        insertPrepareInsert.values(collection);
        insertPrepareInsert.onFields(fieldArr);
        insertPrepareInsert.execute();
    }

    public <T> void insertOrIgnoreObject(T t2, Field<T>[] fieldArr, String str) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.orIgnore();
        insertPrepareInsert.intoTable(str);
        insertPrepareInsert.value(t2);
        insertPrepareInsert.onFields(fieldArr);
        insertPrepareInsert.execute();
    }

    public <T> void insertOrIgnoreObjects(Collection<T> collection, Field<T>[] fieldArr, String str) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.orIgnore();
        insertPrepareInsert.intoTable(str);
        insertPrepareInsert.values(collection);
        insertPrepareInsert.onFields(fieldArr);
        insertPrepareInsert.execute();
    }

    public <T> void insertOrReplaceObject(T t2, Field<T>[] fieldArr, String str) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.orReplace();
        insertPrepareInsert.intoTable(str);
        insertPrepareInsert.value(t2);
        insertPrepareInsert.onFields(fieldArr);
        insertPrepareInsert.execute();
    }

    public <T> void insertOrReplaceObjects(Collection<T> collection, Field<T>[] fieldArr, String str) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.orReplace();
        insertPrepareInsert.intoTable(str);
        insertPrepareInsert.values(collection);
        insertPrepareInsert.onFields(fieldArr);
        insertPrepareInsert.execute();
    }

    public <T> void updateObject(T t2, Field<T> field, String str) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.table(str);
        updatePrepareUpdate.set(field);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.execute();
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        return selectPrepareSelect.allObjects(cls);
    }

    public <T, R extends T> R getFirstObject(Field<T>[] fieldArr, String str, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str, Expression expression) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.where(expression);
        return selectPrepareSelect.allObjects();
    }

    public <T> T getFirstObject(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.firstObject();
    }

    public void deleteObjects(String str, OrderingTerm orderingTerm, long j) {
        Delete deletePrepareDelete = prepareDelete();
        deletePrepareDelete.fromTable(str);
        deletePrepareDelete.orderBy(orderingTerm);
        deletePrepareDelete.limit(j);
        deletePrepareDelete.execute();
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.allObjects();
    }

    public <T> T getFirstObject(Field<T>[] fieldArr, String str, Expression expression) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.where(expression);
        return selectPrepareSelect.firstObject();
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.allObjects(cls);
    }

    public <T, R extends T> R getFirstObject(Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.orderBy(orderingTerm);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, Expression expression, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.where(expression);
        return selectPrepareSelect.allObjects(cls);
    }

    public <T, R extends T> R getFirstObject(Field<T>[] fieldArr, String str, Expression expression, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.where(expression);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public void deleteObjects(String str, Expression expression, OrderingTerm orderingTerm, long j) {
        Delete deletePrepareDelete = prepareDelete();
        deletePrepareDelete.fromTable(str);
        deletePrepareDelete.where(expression);
        deletePrepareDelete.orderBy(orderingTerm);
        deletePrepareDelete.limit(j);
        deletePrepareDelete.execute();
    }

    public void deleteObjects(String str, OrderingTerm orderingTerm, long j, long j2) {
        Delete deletePrepareDelete = prepareDelete();
        deletePrepareDelete.fromTable(str);
        deletePrepareDelete.orderBy(orderingTerm);
        deletePrepareDelete.limit(j);
        deletePrepareDelete.offset(j2);
        deletePrepareDelete.execute();
    }

    public <T> List<T> getAllObjects(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.allObjects();
    }

    public <T> T getFirstObject(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.firstObject();
    }

    public <T> void updateObject(T t2, Field<T> field, String str, Expression expression) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.table(str);
        updatePrepareUpdate.set(field);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.where(expression);
        updatePrepareUpdate.execute();
    }

    public void deleteObjects(String str, Expression expression, OrderingTerm orderingTerm, long j, long j2) {
        Delete deletePrepareDelete = prepareDelete();
        deletePrepareDelete.fromTable(str);
        deletePrepareDelete.where(expression);
        deletePrepareDelete.orderBy(orderingTerm);
        deletePrepareDelete.limit(j);
        deletePrepareDelete.offset(j2);
        deletePrepareDelete.execute();
    }

    public <T> void updateObject(T t2, Field<T> field, String str, OrderingTerm orderingTerm, long j) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.table(str);
        updatePrepareUpdate.set(field);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.execute();
    }

    public <T, R extends T> List<R> getAllObjects(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.allObjects(cls);
    }

    public <T, R extends T> R getFirstObject(Field<T>[] fieldArr, String str, Expression expression, OrderingTerm orderingTerm, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.from(str);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public <T> void updateObject(T t2, Field<T> field, String str, OrderingTerm orderingTerm, long j, long j2) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.table(str);
        updatePrepareUpdate.set(field);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.offset(j2);
        updatePrepareUpdate.execute();
    }

    public <T> void updateObject(T t2, Field<T> field, String str, Expression expression, OrderingTerm orderingTerm, long j) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.table(str);
        updatePrepareUpdate.set(field);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.where(expression);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.execute();
    }

    public <T> void updateObject(T t2, Field<T>[] fieldArr, String str, OrderingTerm orderingTerm, long j, long j2) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.table(str);
        updatePrepareUpdate.set(fieldArr);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.offset(j2);
        updatePrepareUpdate.execute();
    }

    public <T> void updateObject(T t2, Field<T> field, String str, Expression expression, OrderingTerm orderingTerm, long j, long j2) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.table(str);
        updatePrepareUpdate.set(field);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.where(expression);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.offset(j2);
        updatePrepareUpdate.execute();
    }
}
