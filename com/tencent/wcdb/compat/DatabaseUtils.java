package com.tencent.wcdb.compat;

import android.os.CancellationSignal;
import com.tencent.wcdb.core.Handle;

/* loaded from: classes37.dex */
public final class DatabaseUtils {
    public static void bindCancellationSignal(Handle handle, CancellationSignal cancellationSignal) {
        if (cancellationSignal == null) {
            return;
        }
        final Handle.CancellationSignal cancellationSignal2 = new Handle.CancellationSignal();
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: com.tencent.wcdb.compat.DatabaseUtils.1
            @Override // android.os.CancellationSignal.OnCancelListener
            public void onCancel() {
                cancellationSignal2.cancel();
            }
        });
        if (cancellationSignal.isCanceled()) {
            cancellationSignal2.cancel();
        }
        handle.attachCancellationSignal(cancellationSignal2);
    }

    public static long longForQuery(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr) {
        SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement(str);
        try {
            sQLiteStatementCompileStatement.bindAllArgs(objArr);
            long jSimpleQueryForLong = sQLiteStatementCompileStatement.simpleQueryForLong();
            sQLiteStatementCompileStatement.close();
            return jSimpleQueryForLong;
        } catch (Throwable th) {
            if (sQLiteStatementCompileStatement != null) {
                try {
                    sQLiteStatementCompileStatement.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static String stringForQuery(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr) {
        SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement(str);
        try {
            sQLiteStatementCompileStatement.bindAllArgs(objArr);
            String strSimpleQueryForString = sQLiteStatementCompileStatement.simpleQueryForString();
            sQLiteStatementCompileStatement.close();
            return strSimpleQueryForString;
        } catch (Throwable th) {
            if (sQLiteStatementCompileStatement != null) {
                try {
                    sQLiteStatementCompileStatement.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }
}
