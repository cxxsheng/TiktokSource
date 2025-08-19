package com.tencent.wcdb.chaincall;

import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.core.Handle;
import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.winq.Expression;
import com.tencent.wcdb.winq.ExpressionConvertible;
import com.tencent.wcdb.winq.OrderingTerm;
import com.tencent.wcdb.winq.StatementUpdate;

/* loaded from: classes37.dex */
public class Update<T> extends ChainCall<StatementUpdate> {
    public Field<T>[] fields;
    public T object;
    public Value[] row;

    public Update<T> toValue(byte[] bArr) {
        toRow(new Value(bArr));
        return this;
    }

    public Update<T> execute() {
        Field.getBinding(this.fields);
        PreparedStatement preparedStatementPreparedWithMainStatement = null;
        try {
            preparedStatementPreparedWithMainStatement = this.handle.preparedWithMainStatement(this.statement);
            T t2 = this.object;
            if (t2 != null) {
                preparedStatementPreparedWithMainStatement.bindObject((PreparedStatement) t2, (Field<PreparedStatement>[]) this.fields);
            } else {
                Value[] valueArr = this.row;
                if (valueArr != null) {
                    preparedStatementPreparedWithMainStatement.bindRow(valueArr);
                }
            }
            preparedStatementPreparedWithMainStatement.step();
            updateChanges();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            invalidateHandle();
            return this;
        } catch (Throwable th) {
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            invalidateHandle();
            throw th;
        }
    }

    public Update<T> toObject(T t2) {
        this.object = t2;
        return this;
    }

    public Update<T> toRow(Value... valueArr) {
        this.row = valueArr;
        return this;
    }

    public Update<T> limit(ExpressionConvertible expressionConvertible) {
        ((StatementUpdate) this.statement).limit(expressionConvertible);
        return this;
    }

    public Update<T> offset(ExpressionConvertible expressionConvertible) {
        ((StatementUpdate) this.statement).offset(expressionConvertible);
        return this;
    }

    public Update<T> orderBy(OrderingTerm... orderingTermArr) {
        ((StatementUpdate) this.statement).orderBy(orderingTermArr);
        return this;
    }

    public Update<T> table(String str) {
        ((StatementUpdate) this.statement).update(str);
        return this;
    }

    public Update<T> where(Expression expression) {
        ((StatementUpdate) this.statement).where(expression);
        return this;
    }

    public Update<T> limit(int i) {
        ((StatementUpdate) this.statement).limit(i);
        return this;
    }

    public Update<T> offset(int i) {
        ((StatementUpdate) this.statement).offset(i);
        return this;
    }

    public Update<T> orderBy(OrderingTerm orderingTerm) {
        ((StatementUpdate) this.statement).orderBy(orderingTerm);
        return this;
    }

    public final Update<T> set(Field<T>... fieldArr) {
        this.fields = fieldArr;
        ((StatementUpdate) this.statement).setColumnsToBindParameters(fieldArr);
        return this;
    }

    public Update<T> toValue(Value value) {
        toRow(value);
        return this;
    }

    public Update<T> limit(short s) {
        ((StatementUpdate) this.statement).limit(s);
        return this;
    }

    public Update<T> offset(short s) {
        ((StatementUpdate) this.statement).offset(s);
        return this;
    }

    public Update<T> toValue(double d) {
        toRow(new Value(d));
        return this;
    }

    public Update<T> limit(long j) {
        ((StatementUpdate) this.statement).limit(j);
        return this;
    }

    public Update<T> offset(long j) {
        ((StatementUpdate) this.statement).offset(j);
        return this;
    }

    public Update<T> toValue(long j) {
        toRow(new Value(j));
        return this;
    }

    public Update<T> toValue(float f) {
        toRow(new Value(f));
        return this;
    }

    public Update<T> toValue(String str) {
        toRow(new Value(str));
        return this;
    }

    public Update<T> toValue(int i) {
        toRow(new Value(i));
        return this;
    }

    public Update<T> toValue(short s) {
        toRow(new Value((int) s));
        return this;
    }

    public Update<T> toValue(byte b) {
        toRow(new Value(b));
        return this;
    }

    public Update(Handle handle, boolean z, boolean z2) {
        super(handle, z, z2);
        this.statement = new StatementUpdate();
    }
}
