package com.tencent.wcdb.core;

import com.tencent.wcdb.chaincall.Delete;
import com.tencent.wcdb.chaincall.Insert;
import com.tencent.wcdb.chaincall.Select;
import com.tencent.wcdb.chaincall.Update;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.Expression;
import com.tencent.wcdb.winq.OrderingTerm;
import java.util.Collection;
import java.util.List;

/* loaded from: classes37.dex */
public class TableORMOperation<T> extends TableOperation {
    public TableBinding<T> binding;

    public TableBinding<T> getBinding() {
        return this.binding;
    }

    public void updateObject(T t2, Expression expression) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(this.binding.allBindingFields());
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.where(expression);
        updatePrepareUpdate.execute();
    }

    public void updateObject(T t2, Expression expression, OrderingTerm orderingTerm, long j) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(this.binding.allBindingFields());
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.where(expression);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.execute();
    }

    public void updateObject(T t2, Expression expression, OrderingTerm orderingTerm, long j, long j2) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(this.binding.allBindingFields());
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.where(expression);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.offset(j2);
        updatePrepareUpdate.execute();
    }

    public void updateObject(T t2, OrderingTerm orderingTerm, long j) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(this.binding.allBindingFields());
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.execute();
    }

    public void updateObject(T t2, OrderingTerm orderingTerm, long j, long j2) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(this.binding.allBindingFields());
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.offset(j2);
        updatePrepareUpdate.execute();
    }

    public void updateObject(T t2, Field<T>[] fieldArr, Expression expression) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(fieldArr);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.where(expression);
        updatePrepareUpdate.execute();
    }

    public void updateObject(T t2, Field<T>[] fieldArr, Expression expression, OrderingTerm orderingTerm, long j) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(fieldArr);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.where(expression);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.execute();
    }

    public void updateObject(T t2, Field<T>[] fieldArr, Expression expression, OrderingTerm orderingTerm, long j, long j2) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(fieldArr);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.where(expression);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.offset(j2);
        updatePrepareUpdate.execute();
    }

    public void updateObject(T t2, Field<T>[] fieldArr, OrderingTerm orderingTerm, long j) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(fieldArr);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.execute();
    }

    public void updateObject(T t2, Field<T>[] fieldArr, OrderingTerm orderingTerm, long j, long j2) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(fieldArr);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.offset(j2);
        updatePrepareUpdate.execute();
    }

    public T getFirstObject() {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        return selectPrepareSelect.firstObject();
    }

    public <R extends T> R getFirstObject(Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public T getFirstObject(Expression expression) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.where(expression);
        return selectPrepareSelect.firstObject();
    }

    public <R extends T> R getFirstObject(Expression expression, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.where(expression);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public T getFirstObject(Expression expression, OrderingTerm orderingTerm) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.firstObject();
    }

    public <R extends T> R getFirstObject(Expression expression, OrderingTerm orderingTerm, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public T getFirstObject(Expression expression, OrderingTerm orderingTerm, long j) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(1L);
        selectPrepareSelect.offset(j);
        return selectPrepareSelect.firstObject();
    }

    public <R extends T> R getFirstObject(Expression expression, OrderingTerm orderingTerm, long j, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(1L);
        selectPrepareSelect.offset(j);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public T getFirstObject(OrderingTerm orderingTerm) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.firstObject();
    }

    public <R extends T> R getFirstObject(OrderingTerm orderingTerm, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.orderBy(orderingTerm);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public T getFirstObject(OrderingTerm orderingTerm, long j) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(1L);
        selectPrepareSelect.offset(j);
        return selectPrepareSelect.firstObject();
    }

    public <R extends T> R getFirstObject(OrderingTerm orderingTerm, long j, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(1L);
        selectPrepareSelect.offset(j);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public T getFirstObject(Field<T>[] fieldArr, Expression expression, OrderingTerm orderingTerm, long j) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(1L);
        selectPrepareSelect.offset(j);
        return selectPrepareSelect.firstObject();
    }

    public <R extends T> R getFirstObject(Field<T>[] fieldArr, Expression expression, OrderingTerm orderingTerm, long j, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(1L);
        selectPrepareSelect.offset(j);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public T getFirstObject(Field<T>[] fieldArr, OrderingTerm orderingTerm, long j) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(1L);
        selectPrepareSelect.offset(j);
        return selectPrepareSelect.firstObject();
    }

    public <R extends T> R getFirstObject(Field<T>[] fieldArr, OrderingTerm orderingTerm, long j, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(1L);
        selectPrepareSelect.offset(j);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public List<T> getAllObjects() {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        return selectPrepareSelect.allObjects();
    }

    public <R extends T> List<R> getAllObjects(Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        return selectPrepareSelect.allObjects(cls);
    }

    public List<T> getAllObjects(Expression expression) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.where(expression);
        return selectPrepareSelect.allObjects();
    }

    public <R extends T> List<R> getAllObjects(Expression expression, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.where(expression);
        return selectPrepareSelect.allObjects(cls);
    }

    public List<T> getAllObjects(Expression expression, OrderingTerm orderingTerm) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.allObjects();
    }

    public <R extends T> List<R> getAllObjects(Expression expression, OrderingTerm orderingTerm, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.allObjects(cls);
    }

    public List<T> getAllObjects(Expression expression, OrderingTerm orderingTerm, long j) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        return selectPrepareSelect.allObjects();
    }

    public <R extends T> List<R> getAllObjects(Expression expression, OrderingTerm orderingTerm, long j, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        return selectPrepareSelect.allObjects(cls);
    }

    public List<T> getAllObjects(Expression expression, OrderingTerm orderingTerm, long j, long j2) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        selectPrepareSelect.offset(j2);
        return selectPrepareSelect.allObjects();
    }

    public <R extends T> List<R> getAllObjects(Expression expression, OrderingTerm orderingTerm, long j, long j2, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        selectPrepareSelect.offset(j2);
        return selectPrepareSelect.allObjects(cls);
    }

    public List<T> getAllObjects(OrderingTerm orderingTerm) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.allObjects();
    }

    public <R extends T> List<R> getAllObjects(OrderingTerm orderingTerm, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.allObjects(cls);
    }

    public List<T> getAllObjects(OrderingTerm orderingTerm, long j) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        return selectPrepareSelect.allObjects();
    }

    public <R extends T> List<R> getAllObjects(OrderingTerm orderingTerm, long j, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        return selectPrepareSelect.allObjects(cls);
    }

    public List<T> getAllObjects(OrderingTerm orderingTerm, long j, long j2) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        selectPrepareSelect.offset(j2);
        return selectPrepareSelect.allObjects();
    }

    public <R extends T> List<R> getAllObjects(OrderingTerm orderingTerm, long j, long j2, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(this.binding.allBindingFields());
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        selectPrepareSelect.offset(j2);
        return selectPrepareSelect.allObjects(cls);
    }

    public List<T> getAllObjects(Field<T>[] fieldArr) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        return selectPrepareSelect.allObjects();
    }

    public <R extends T> List<R> getAllObjects(Field<T>[] fieldArr, Expression expression, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.where(expression);
        return selectPrepareSelect.allObjects(cls);
    }

    public List<T> getAllObjects(Field<T>[] fieldArr, Expression expression, OrderingTerm orderingTerm) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.allObjects();
    }

    public <R extends T> List<R> getAllObjects(Field<T>[] fieldArr, Expression expression, OrderingTerm orderingTerm, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.allObjects(cls);
    }

    public List<T> getAllObjects(Field<T>[] fieldArr, Expression expression, OrderingTerm orderingTerm, long j) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        return selectPrepareSelect.allObjects();
    }

    public <R extends T> List<R> getAllObjects(Field<T>[] fieldArr, Expression expression, OrderingTerm orderingTerm, long j, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        return selectPrepareSelect.allObjects(cls);
    }

    public List<T> getAllObjects(Field<T>[] fieldArr, Expression expression, OrderingTerm orderingTerm, long j, long j2) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        selectPrepareSelect.offset(j2);
        return selectPrepareSelect.allObjects();
    }

    public <R extends T> List<R> getAllObjects(Field<T>[] fieldArr, Expression expression, OrderingTerm orderingTerm, long j, long j2, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        selectPrepareSelect.offset(j2);
        return selectPrepareSelect.allObjects(cls);
    }

    public void deleteObjects() {
        prepareDelete().execute();
    }

    public Delete prepareDelete() {
        Delete delete = new Delete(this.database.getHandle(true), false, true);
        delete.fromTable(this.tableName);
        return delete;
    }

    public Insert<T> prepareInsert() {
        Insert<T> insert = new Insert<>(this.database.getHandle(true), false, true);
        insert.intoTable(this.tableName);
        return insert;
    }

    public Select<T> prepareSelect() {
        Select<T> select = new Select<>(this.database.getHandle(false), false, true);
        select.from(this.tableName);
        return select;
    }

    public Update<T> prepareUpdate() {
        Update<T> update = new Update<>(this.database.getHandle(true), false, true);
        update.table(this.tableName);
        return update;
    }

    public void deleteObjects(Expression expression) {
        Delete deletePrepareDelete = prepareDelete();
        deletePrepareDelete.where(expression);
        deletePrepareDelete.execute();
    }

    public void insertObject(T t2) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.value(t2);
        insertPrepareInsert.onFields(this.binding.allBindingFields());
        insertPrepareInsert.execute();
    }

    public void insertObjects(Collection<T> collection) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.values(collection);
        insertPrepareInsert.onFields(this.binding.allBindingFields());
        insertPrepareInsert.execute();
    }

    public void insertOrIgnoreObject(T t2) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.orIgnore();
        insertPrepareInsert.value(t2);
        insertPrepareInsert.onFields(this.binding.allBindingFields());
        insertPrepareInsert.execute();
    }

    public void insertOrIgnoreObjects(Collection<T> collection) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.orIgnore();
        insertPrepareInsert.values(collection);
        insertPrepareInsert.onFields(this.binding.allBindingFields());
        insertPrepareInsert.execute();
    }

    public void insertOrReplaceObject(T t2) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.orReplace();
        insertPrepareInsert.value(t2);
        insertPrepareInsert.onFields(this.binding.allBindingFields());
        insertPrepareInsert.execute();
    }

    public void insertOrReplaceObjects(Collection<T> collection) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.orReplace();
        insertPrepareInsert.values(collection);
        insertPrepareInsert.onFields(this.binding.allBindingFields());
        insertPrepareInsert.execute();
    }

    public T getFirstObject(Field<T>[] fieldArr) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        return selectPrepareSelect.firstObject();
    }

    public void updateObject(T t2) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(this.binding.allBindingFields());
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.execute();
    }

    public List<T> getAllObjects(Field<T>[] fieldArr, OrderingTerm orderingTerm) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.allObjects();
    }

    public T getFirstObject(Field<T>[] fieldArr, OrderingTerm orderingTerm) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.firstObject();
    }

    public void insertObject(T t2, Field<T>[] fieldArr) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.value(t2);
        insertPrepareInsert.onFields(fieldArr);
        insertPrepareInsert.execute();
    }

    public void insertObjects(Collection<T> collection, Field<T>[] fieldArr) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.values(collection);
        insertPrepareInsert.onFields(fieldArr);
        insertPrepareInsert.execute();
    }

    public void updateObject(T t2, Field<T>[] fieldArr) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(fieldArr);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.execute();
    }

    public void deleteObjects(OrderingTerm orderingTerm, long j) {
        Delete deletePrepareDelete = prepareDelete();
        deletePrepareDelete.orderBy(orderingTerm);
        deletePrepareDelete.limit(j);
        deletePrepareDelete.execute();
    }

    public T getFirstObject(Field<T>[] fieldArr, Expression expression) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.where(expression);
        return selectPrepareSelect.firstObject();
    }

    public void insertOrIgnoreObject(T t2, Field<T>[] fieldArr) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.orIgnore();
        insertPrepareInsert.value(t2);
        insertPrepareInsert.onFields(fieldArr);
        insertPrepareInsert.execute();
    }

    public void insertOrIgnoreObjects(Collection<T> collection, Field<T>[] fieldArr) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.orIgnore();
        insertPrepareInsert.values(collection);
        insertPrepareInsert.onFields(fieldArr);
        insertPrepareInsert.execute();
    }

    public void insertOrReplaceObject(T t2, Field<T>[] fieldArr) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.orReplace();
        insertPrepareInsert.value(t2);
        insertPrepareInsert.onFields(fieldArr);
        insertPrepareInsert.execute();
    }

    public void insertOrReplaceObjects(Collection<T> collection, Field<T>[] fieldArr) {
        Insert<T> insertPrepareInsert = prepareInsert();
        insertPrepareInsert.orReplace();
        insertPrepareInsert.values(collection);
        insertPrepareInsert.onFields(fieldArr);
        insertPrepareInsert.execute();
    }

    public <R extends T> R getFirstObject(Field<T>[] fieldArr, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public List<T> getAllObjects(Field<T>[] fieldArr, Expression expression) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.where(expression);
        return selectPrepareSelect.allObjects();
    }

    public void updateObject(T t2, Field<T> field) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(field);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.execute();
    }

    public <R extends T> List<R> getAllObjects(Field<T>[] fieldArr, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        return selectPrepareSelect.allObjects(cls);
    }

    public List<T> getAllObjects(Field<T>[] fieldArr, OrderingTerm orderingTerm, long j) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        return selectPrepareSelect.allObjects();
    }

    public void deleteObjects(OrderingTerm orderingTerm, long j, long j2) {
        Delete deletePrepareDelete = prepareDelete();
        deletePrepareDelete.orderBy(orderingTerm);
        deletePrepareDelete.limit(j);
        deletePrepareDelete.offset(j2);
        deletePrepareDelete.execute();
    }

    public <R extends T> R getFirstObject(Field<T>[] fieldArr, OrderingTerm orderingTerm, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.orderBy(orderingTerm);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public void deleteObjects(Expression expression, OrderingTerm orderingTerm, long j) {
        Delete deletePrepareDelete = prepareDelete();
        deletePrepareDelete.where(expression);
        deletePrepareDelete.orderBy(orderingTerm);
        deletePrepareDelete.limit(j);
        deletePrepareDelete.execute();
    }

    public <R extends T> List<R> getAllObjects(Field<T>[] fieldArr, OrderingTerm orderingTerm, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.allObjects(cls);
    }

    public <R extends T> R getFirstObject(Field<T>[] fieldArr, Expression expression, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.where(expression);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public void updateObject(T t2, Field<T> field, Expression expression) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(field);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.where(expression);
        updatePrepareUpdate.execute();
    }

    public T getFirstObject(Field<T>[] fieldArr, Expression expression, OrderingTerm orderingTerm) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        return selectPrepareSelect.firstObject();
    }

    public void updateObject(T t2, Field<T> field, OrderingTerm orderingTerm, long j) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(field);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.execute();
    }

    public <R extends T> List<R> getAllObjects(Field<T>[] fieldArr, OrderingTerm orderingTerm, long j, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        return selectPrepareSelect.allObjects(cls);
    }

    public void deleteObjects(Expression expression, OrderingTerm orderingTerm, long j, long j2) {
        Delete deletePrepareDelete = prepareDelete();
        deletePrepareDelete.where(expression);
        deletePrepareDelete.orderBy(orderingTerm);
        deletePrepareDelete.limit(j);
        deletePrepareDelete.offset(j2);
        deletePrepareDelete.execute();
    }

    public List<T> getAllObjects(Field<T>[] fieldArr, OrderingTerm orderingTerm, long j, long j2) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        selectPrepareSelect.offset(j2);
        return selectPrepareSelect.allObjects();
    }

    public <R extends T> R getFirstObject(Field<T>[] fieldArr, Expression expression, OrderingTerm orderingTerm, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.where(expression);
        selectPrepareSelect.orderBy(orderingTerm);
        return (R) selectPrepareSelect.firstObject(cls);
    }

    public void updateObject(T t2, Field<T> field, OrderingTerm orderingTerm, long j, long j2) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(field);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.offset(j2);
        updatePrepareUpdate.execute();
    }

    public void updateObject(T t2, Field<T> field, Expression expression, OrderingTerm orderingTerm, long j) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(field);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.where(expression);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.execute();
    }

    public <R extends T> List<R> getAllObjects(Field<T>[] fieldArr, OrderingTerm orderingTerm, long j, long j2, Class<R> cls) {
        Select<T> selectPrepareSelect = prepareSelect();
        selectPrepareSelect.select(fieldArr);
        selectPrepareSelect.orderBy(orderingTerm);
        selectPrepareSelect.limit(j);
        selectPrepareSelect.offset(j2);
        return selectPrepareSelect.allObjects(cls);
    }

    public void updateObject(T t2, Field<T> field, Expression expression, OrderingTerm orderingTerm, long j, long j2) {
        Update<T> updatePrepareUpdate = prepareUpdate();
        updatePrepareUpdate.set(field);
        updatePrepareUpdate.toObject(t2);
        updatePrepareUpdate.where(expression);
        updatePrepareUpdate.orderBy(orderingTerm);
        updatePrepareUpdate.limit(j);
        updatePrepareUpdate.offset(j2);
        updatePrepareUpdate.execute();
    }
}
