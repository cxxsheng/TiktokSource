package com.tencent.wcdb.core;

import com.tencent.wcdb.base.CppObject;
import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.winq.Statement;

/* loaded from: classes37.dex */
public class Handle extends HandleORMOperation implements AutoCloseable {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public final Database database;
    public PreparedStatement mainStatement;
    public boolean writeHint;

    public static native void attachCancellationSignal(long j, long j2);

    public static native boolean beginTransaction(long j);

    public static native void cancelSignal(long j);

    public static native boolean commitTransaction(long j);

    public static native long createCancellationSignal();

    public static native void detachCancellationSignal(long j);

    public static native boolean execute(long j, long j2);

    public static native boolean executeSQL(long j, String str);

    public static native void finalizeAllStatements(long j);

    public static native int getChanges(long j);

    public static native long getError(long j);

    public static native long getLastInsertedRowId(long j);

    public static native long getMainStatement(long j);

    public static native long getOrCreatePreparedStatement(long j, long j2);

    public static native long getOrCreatePreparedStatementWithSQL(long j, String str);

    public static native int getTotalChanges(long j);

    public static native boolean isInTransaction(long j);

    public static native void rollbackTransaction(long j);

    public static native int tableExist(long j, String str);

    @Override // com.tencent.wcdb.core.HandleOperation
    public boolean autoInvalidateHandle() {
        return false;
    }

    @Override // com.tencent.wcdb.core.HandleOperation
    public Handle getHandle(boolean z) {
        return this;
    }

    public native boolean runPausableTransaction(long j, PausableTransaction pausableTransaction);

    public native boolean runTransaction(long j, Transaction transaction);

    @Override // java.lang.AutoCloseable
    public void close() {
        invalidate();
    }

    @Override // com.tencent.wcdb.core.HandleORMOperation
    public Database getDatabase() {
        return this.database;
    }

    public static class CancellationSignal extends CppObject {
        public void cancel() {
            Handle.cancelSignal(this.cppObj);
        }

        public CancellationSignal() {
            this.cppObj = Handle.createCancellationSignal();
        }
    }

    public WCDBException createException() {
        return WCDBException.createException(getError(this.cppObj));
    }

    public void detachCancellationSignal() {
        long j = this.cppObj;
        if (j != 0) {
            detachCancellationSignal(j);
        }
    }

    public void finalizeAllStatements() {
        long j = this.cppObj;
        if (j != 0) {
            finalizeAllStatements(j);
        }
    }

    public int getChanges() {
        return getChanges(getCppHandle());
    }

    public long getLastInsertedRowId() {
        return getLastInsertedRowId(getCppHandle());
    }

    public int getTotalChanges() {
        return getTotalChanges(getCppHandle());
    }

    public void invalidate() {
        this.mainStatement = null;
        long j = this.cppObj;
        if (j != 0) {
            this.cppObj = 0L;
            CppObject.releaseCPPObject(j);
            this.writeHint = false;
        }
    }

    public long getCppHandle() {
        if (this.cppObj == 0) {
            long handle = Database.getHandle(CppObject.get((CppObject) this.database), this.writeHint);
            this.cppObj = handle;
            if (handle == 0) {
                throw this.database.createException();
            }
        }
        return this.cppObj;
    }

    public void attachCancellationSignal(CancellationSignal cancellationSignal) {
        attachCancellationSignal(getCppHandle(), CppObject.get((CppObject) cancellationSignal));
    }

    public PreparedStatement getOrCreatePreparedStatement(String str) {
        long orCreatePreparedStatementWithSQL = getOrCreatePreparedStatementWithSQL(getCppHandle(), str);
        if (orCreatePreparedStatementWithSQL != 0) {
            return new PreparedStatement(orCreatePreparedStatementWithSQL);
        }
        throw createException();
    }

    public PreparedStatement preparedWithMainStatement(String str) {
        if (this.mainStatement == null) {
            PreparedStatement preparedStatement = new PreparedStatement(getMainStatement(getCppHandle()));
            this.mainStatement = preparedStatement;
            preparedStatement.autoFinalize = true;
        }
        this.mainStatement.prepare(str);
        return this.mainStatement;
    }

    public PreparedStatement getOrCreatePreparedStatement(Statement statement) {
        long orCreatePreparedStatement = getOrCreatePreparedStatement(getCppHandle(), CppObject.get((CppObject) statement));
        if (orCreatePreparedStatement != 0) {
            return new PreparedStatement(orCreatePreparedStatement);
        }
        throw createException();
    }

    public PreparedStatement preparedWithMainStatement(Statement statement) {
        if (this.mainStatement == null) {
            PreparedStatement preparedStatement = new PreparedStatement(getMainStatement(getCppHandle()));
            this.mainStatement = preparedStatement;
            preparedStatement.autoFinalize = true;
        }
        this.mainStatement.prepare(statement);
        return this.mainStatement;
    }

    public Handle(Database database, boolean z) {
        this.database = database;
        this.writeHint = z;
    }

    public Handle(long j, Database database) {
        this.cppObj = j;
        this.database = database;
    }

    private boolean onTransaction(long j, Transaction transaction) {
        try {
            return transaction.insideTransaction(new Handle(j, this.database));
        } catch (WCDBException unused) {
            return false;
        }
    }

    private int onPausableTransaction(long j, PausableTransaction pausableTransaction, boolean z) {
        try {
            return pausableTransaction.insideTransaction(new Handle(j, this.database), z) ? 1 : 0;
        } catch (WCDBException unused) {
            return 2;
        }
    }
}
