package com.tencent.wcdb.chaincall;

import com.tencent.wcdb.core.Handle;
import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.winq.Expression;
import com.tencent.wcdb.winq.ExpressionConvertible;
import com.tencent.wcdb.winq.OrderingTerm;
import com.tencent.wcdb.winq.ResultColumnConvertible;
import com.tencent.wcdb.winq.StatementSelect;
import java.util.List;

/* loaded from: classes37.dex */
public class Select<T> extends ChainCall<StatementSelect> {
    public Field<T>[] fields;

    private PreparedStatement prepareStatement() {
        return this.handle.preparedWithMainStatement(this.statement);
    }

    public List<T> allObjects() {
        return (List<T>) allObjects(Field.getBindClass(this.fields));
    }

    public T firstObject() {
        return (T) firstObject(Field.getBindClass(this.fields));
    }

    public Select<T> limit(ExpressionConvertible expressionConvertible) {
        ((StatementSelect) this.statement).limit(expressionConvertible);
        return this;
    }

    public Select<T> offset(ExpressionConvertible expressionConvertible) {
        ((StatementSelect) this.statement).offset(expressionConvertible);
        return this;
    }

    public Select<T> orderBy(OrderingTerm... orderingTermArr) {
        ((StatementSelect) this.statement).orderBy(orderingTermArr);
        return this;
    }

    public Select<T> where(Expression expression) {
        ((StatementSelect) this.statement).where(expression);
        return this;
    }

    public Select<T> from(String str) {
        ((StatementSelect) this.statement).from(str);
        return this;
    }

    public Select<T> limit(long j) {
        ((StatementSelect) this.statement).limit(j);
        return this;
    }

    public Select<T> offset(long j) {
        ((StatementSelect) this.statement).offset(j);
        return this;
    }

    public Select<T> orderBy(OrderingTerm orderingTerm) {
        ((StatementSelect) this.statement).orderBy(orderingTerm);
        return this;
    }

    public final Select<T> select(Field<T>... fieldArr) {
        this.fields = fieldArr;
        ((StatementSelect) this.statement).select((ResultColumnConvertible[]) fieldArr);
        return this;
    }

    public <R extends T> List<R> allObjects(Class<R> cls) throws Throwable {
        PreparedStatement preparedStatementPrepareStatement;
        try {
            preparedStatementPrepareStatement = prepareStatement();
            try {
                List<R> allObjects = preparedStatementPrepareStatement.getAllObjects(this.fields, cls);
                preparedStatementPrepareStatement.finalizeStatement();
                invalidateHandle();
                return allObjects;
            } catch (Throwable th) {
                th = th;
                if (preparedStatementPrepareStatement != null) {
                    preparedStatementPrepareStatement.finalizeStatement();
                }
                invalidateHandle();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            preparedStatementPrepareStatement = null;
        }
    }

    public <R extends T> R firstObject(Class<R> cls) throws Throwable {
        PreparedStatement preparedStatement = (R) null;
        try {
            PreparedStatement preparedStatementPrepareStatement = prepareStatement();
            try {
                preparedStatementPrepareStatement.step();
                Object obj = preparedStatement;
                if (!preparedStatementPrepareStatement.isDone()) {
                    obj = (R) preparedStatementPrepareStatement.getOneObject(this.fields, cls);
                }
                preparedStatementPrepareStatement.finalizeStatement();
                invalidateHandle();
                return (R) obj;
            } catch (Throwable th) {
                th = th;
                preparedStatement = (R) preparedStatementPrepareStatement;
                if (preparedStatement != null) {
                    preparedStatement.finalizeStatement();
                }
                invalidateHandle();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Select(Handle handle, boolean z, boolean z2) {
        super(handle, z, z2);
        this.statement = new StatementSelect();
    }
}
