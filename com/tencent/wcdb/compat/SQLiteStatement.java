package com.tencent.wcdb.compat;

import android.database.sqlite.SQLiteClosable;
import android.database.sqlite.SQLiteDoneException;
import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import com.bytedance.memoryx.StringBuilderCache;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.base.WCDBInterruptException;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Handle;
import com.tencent.wcdb.core.PreparedStatement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes37.dex */
public final class SQLiteStatement extends SQLiteClosable {
    public final ArrayList<Object> mBindArgs;
    public final Database mDB;
    public final String mSql;

    @Override // android.database.sqlite.SQLiteClosable
    public void onAllReferencesReleased() {
        clearBindings();
    }

    public void clearBindings() {
        this.mBindArgs.clear();
    }

    public void execute() {
        execute(null);
    }

    public long executeInsert() {
        return executeInsert(null);
    }

    public int executeUpdateDelete() {
        return executeUpdateDelete(null);
    }

    public long simpleQueryForLong() {
        return simpleQueryForLong(null);
    }

    public String simpleQueryForString() {
        return simpleQueryForString(null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SQLiteProgram: ");
        sb.append(this.mSql);
        return StringBuilderCache.release(sb);
    }

    public void bindNull(int i) {
        bind(i, null);
    }

    public void execute(CancellationSignal cancellationSignal) {
        Handle handle = null;
        try {
            handle = this.mDB.getHandle(true);
            execute(handle, cancellationSignal);
        } finally {
            if (handle != null) {
                handle.invalidate();
            }
        }
    }

    public long executeInsert(CancellationSignal cancellationSignal) {
        Handle handle = null;
        try {
            handle = this.mDB.getHandle(true);
            execute(handle, cancellationSignal);
            long lastInsertedRowId = handle.getLastInsertedRowId();
            handle.invalidate();
            return lastInsertedRowId;
        } catch (Throwable th) {
            if (handle != null) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public int executeUpdateDelete(CancellationSignal cancellationSignal) {
        Handle handle = null;
        try {
            handle = this.mDB.getHandle(true);
            execute(handle, cancellationSignal);
            int changes = handle.getChanges();
            handle.invalidate();
            return changes;
        } catch (Throwable th) {
            if (handle != null) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public long simpleQueryForLong(CancellationSignal cancellationSignal) {
        Handle handle = null;
        try {
            handle = this.mDB.getHandle(false);
            return executeForValue(handle, cancellationSignal).getLong();
        } finally {
            if (handle != null) {
                handle.invalidate();
            }
        }
    }

    public String simpleQueryForString(CancellationSignal cancellationSignal) {
        Handle handle = null;
        try {
            handle = this.mDB.getHandle(false);
            return executeForValue(handle, cancellationSignal).getText();
        } finally {
            if (handle != null) {
                handle.invalidate();
            }
        }
    }

    public void bindAllArgs(Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        if (this.mBindArgs.size() < length) {
            this.mBindArgs.ensureCapacity(length);
            do {
                this.mBindArgs.add(null);
            } while (this.mBindArgs.size() < length);
        }
        for (int i = 0; i < length; i++) {
            this.mBindArgs.set(i, objArr[i]);
        }
    }

    public void bindDouble(int i, double d) {
        bind(i, Double.valueOf(d));
    }

    public void bindLong(int i, long j) {
        bind(i, Long.valueOf(j));
    }

    private void bind(int i, Object obj) {
        if (i >= 1) {
            if (this.mBindArgs.size() < i) {
                this.mBindArgs.ensureCapacity(i);
                do {
                    this.mBindArgs.add(null);
                } while (this.mBindArgs.size() < i);
            }
            this.mBindArgs.set(i - 1, obj);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot bind argument at index ");
        sb.append(i);
        sb.append(" because the index is out of range.");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public void bindBlob(int i, byte[] bArr) {
        if (bArr != null) {
            bind(i, bArr);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the bind value at index ");
        sb.append(i);
        sb.append(" is null");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public void bindString(int i, String str) {
        if (str != null) {
            bind(i, str);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the bind value at index ");
        sb.append(i);
        sb.append(" is null");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    private void execute(Handle handle, CancellationSignal cancellationSignal) {
        DatabaseUtils.bindCancellationSignal(handle, cancellationSignal);
        PreparedStatement preparedStatementPreparedWithMainStatement = null;
        try {
            try {
                preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(this.mSql);
                Iterator<Object> it = this.mBindArgs.iterator();
                int i = 1;
                while (it.hasNext()) {
                    preparedStatementPreparedWithMainStatement.bindValue(new Value(it.next()), i);
                    i++;
                }
                do {
                    preparedStatementPreparedWithMainStatement.step();
                } while (!preparedStatementPreparedWithMainStatement.isDone());
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            } catch (WCDBInterruptException e) {
                throw ((OperationCanceledException) new OperationCanceledException().initCause(e));
            }
        } catch (Throwable th) {
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            throw th;
        }
    }

    private Value executeForValue(Handle handle, CancellationSignal cancellationSignal) {
        DatabaseUtils.bindCancellationSignal(handle, cancellationSignal);
        PreparedStatement preparedStatement = null;
        try {
            PreparedStatement preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(this.mSql);
            Iterator<Object> it = this.mBindArgs.iterator();
            int i = 1;
            while (it.hasNext()) {
                preparedStatementPreparedWithMainStatement.bindValue(new Value(it.next()), i);
                i++;
            }
            preparedStatementPreparedWithMainStatement.step();
            if (!preparedStatementPreparedWithMainStatement.isDone()) {
                Value value = preparedStatementPreparedWithMainStatement.getValue(0);
                preparedStatementPreparedWithMainStatement.finalizeStatement();
                return value;
            }
            throw new SQLiteDoneException();
        } catch (Throwable th) {
            if (0 != 0) {
                preparedStatement.finalizeStatement();
            }
            throw th;
        }
    }

    public SQLiteStatement(Database database, String str, Object[] objArr) {
        ArrayList<Object> arrayList = new ArrayList<>();
        this.mBindArgs = arrayList;
        this.mDB = database;
        this.mSql = str;
        if (objArr != null) {
            arrayList.addAll(Arrays.asList(objArr));
        }
    }
}
