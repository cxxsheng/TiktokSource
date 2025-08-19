package com.tencent.wcdb.chaincall;

import com.tencent.wcdb.core.Handle;
import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.core.Transaction;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.StatementInsert;
import java.util.Collection;
import java.util.Collections;

/* loaded from: classes37.dex */
public class Insert<T> extends ChainCall<StatementInsert> {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public Field<T>[] fields;
    public boolean hasConflictAction;
    public long lastInsertRowId;
    public Collection<T> values;

    public long getLastInsertRowId() {
        return this.lastInsertRowId;
    }

    public Insert<T> orIgnore() {
        this.hasConflictAction = true;
        ((StatementInsert) this.statement).orIgnore();
        return this;
    }

    public Insert<T> orReplace() {
        this.hasConflictAction = true;
        ((StatementInsert) this.statement).orReplace();
        return this;
    }

    public Insert<T> execute() {
        if (this.values.size() == 0) {
            return this;
        }
        try {
            if (this.values.size() > 1) {
                this.handle.runTransaction(new Transaction() { // from class: com.tencent.wcdb.chaincall.Insert.1
                    @Override // com.tencent.wcdb.core.Transaction
                    public boolean insideTransaction(Handle handle) {
                        Insert.this.realExecute();
                        return true;
                    }
                });
            } else {
                realExecute();
            }
            return this;
        } finally {
            invalidateHandle();
        }
    }

    public void realExecute() {
        boolean z;
        TableBinding binding = Field.getBinding(this.fields);
        PreparedStatement preparedStatementPreparedWithMainStatement = this.handle.preparedWithMainStatement(this.statement);
        this.lastInsertRowId = 0L;
        try {
            for (T t2 : this.values) {
                preparedStatementPreparedWithMainStatement.reset();
                int i = 1;
                if (!this.hasConflictAction && binding.isAutoIncrement(t2)) {
                    z = true;
                } else {
                    z = false;
                }
                for (Field<T> field : this.fields) {
                    if (z && field.isAutoIncrement()) {
                        preparedStatementPreparedWithMainStatement.bindNull(i);
                    } else {
                        binding.bindField(t2, field, i, preparedStatementPreparedWithMainStatement);
                    }
                    i++;
                }
                preparedStatementPreparedWithMainStatement.step();
                if (z) {
                    binding.setLastInsertRowId(t2, this.handle.getLastInsertedRowId());
                }
            }
            if (this.values.size() > 0) {
                this.lastInsertRowId = this.handle.getLastInsertedRowId();
            }
            updateChanges();
        } finally {
            preparedStatementPreparedWithMainStatement.finalizeStatement();
        }
    }

    public Insert<T> values(Collection<T> collection) {
        this.values = collection;
        return this;
    }

    public Insert<T> intoTable(String str) {
        ((StatementInsert) this.statement).insertInto(str);
        return this;
    }

    public Insert<T> value(T t2) {
        this.values = Collections.singleton(t2);
        return this;
    }

    public final Insert<T> onFields(Field<T>... fieldArr) {
        this.fields = fieldArr;
        StatementInsert statementInsert = (StatementInsert) this.statement;
        statementInsert.columns(fieldArr);
        statementInsert.valuesWithBindParameters(fieldArr.length);
        return this;
    }

    public Insert(Handle handle, boolean z, boolean z2) {
        super(handle, z, z2);
        this.statement = new StatementInsert();
    }
}
