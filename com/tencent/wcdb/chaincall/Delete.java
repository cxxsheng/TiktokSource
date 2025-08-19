package com.tencent.wcdb.chaincall;

import com.tencent.wcdb.core.Handle;
import com.tencent.wcdb.winq.Expression;
import com.tencent.wcdb.winq.ExpressionConvertible;
import com.tencent.wcdb.winq.OrderingTerm;
import com.tencent.wcdb.winq.StatementDelete;

/* loaded from: classes37.dex */
public class Delete extends ChainCall<StatementDelete> {
    public Delete execute() {
        try {
            this.handle.execute(this.statement);
            try {
                updateChanges();
                return this;
            } finally {
            }
        } catch (Throwable th) {
            try {
                updateChanges();
                throw th;
            } finally {
            }
        }
    }

    public Delete fromTable(String str) {
        ((StatementDelete) this.statement).deleteFrom(str);
        return this;
    }

    public Delete limit(ExpressionConvertible expressionConvertible) {
        ((StatementDelete) this.statement).limit(expressionConvertible);
        return this;
    }

    public Delete offset(ExpressionConvertible expressionConvertible) {
        ((StatementDelete) this.statement).offset(expressionConvertible);
        return this;
    }

    public Delete orderBy(OrderingTerm... orderingTermArr) {
        ((StatementDelete) this.statement).orderBy(orderingTermArr);
        return this;
    }

    public Delete where(Expression expression) {
        ((StatementDelete) this.statement).where(expression);
        return this;
    }

    public Delete limit(long j) {
        ((StatementDelete) this.statement).limit(j);
        return this;
    }

    public Delete offset(long j) {
        ((StatementDelete) this.statement).offset(j);
        return this;
    }

    public Delete(Handle handle, boolean z, boolean z2) {
        super(handle, z, z2);
        this.statement = new StatementDelete();
    }
}
