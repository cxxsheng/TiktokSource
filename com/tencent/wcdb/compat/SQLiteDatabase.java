package com.tencent.wcdb.compat;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteClosable;
import android.database.sqlite.SQLiteQueryBuilder;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Handle;
import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.winq.StatementInsert;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes37.dex */
public final class SQLiteDatabase extends SQLiteClosable {
    public static final String[] CONFLICT_VALUES = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final Database.CipherVersion[] kCipherVersionMapping = Database.CipherVersion.values();
    public static final DatabaseErrorHandler sDefaultErrorHandler = new DatabaseErrorHandler() { // from class: com.tencent.wcdb.compat.SQLiteDatabase.3
        @Override // com.tencent.wcdb.compat.DatabaseErrorHandler
        public void onCorruption(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.getInnerDB().removeFiles();
        }
    };
    public final Database mDB;
    public final ThreadLocal<Transaction> mTransactionStack = new ThreadLocal<>();

    public static final class Transaction {
        public boolean childFailed;
        public SQLiteTransactionListener listener;
        public boolean markedSuccessful;
        public Transaction parent;

        public Transaction() {
        }
    }

    public Database getInnerDB() {
        return this.mDB;
    }

    public static int releaseMemory() {
        Database.purgeAll();
        return 0;
    }

    public void beginTransaction() {
        beginTransactionWithListener(null);
    }

    public void beginTransactionNonExclusive() {
        beginTransactionWithListener(null);
    }

    public String getPath() {
        return this.mDB.getPath();
    }

    public boolean inTransaction() {
        return this.mDB.isInTransaction();
    }

    public boolean isOpen() {
        return this.mDB.isOpened();
    }

    @Override // android.database.sqlite.SQLiteClosable
    public void onAllReferencesReleased() {
        Database database = this.mDB;
        if (database != null) {
            database.close();
        }
    }

    public long getPageSize() {
        return this.mDB.getValueFromSQL("PRAGMA page_size").getLong();
    }

    public int getVersion() {
        return this.mDB.getValueFromSQL("PRAGMA user_version").getInt();
    }

    public long getMaximumSize() {
        return this.mDB.getValueFromSQL("PRAGMA max_page_count").getLong() * getPageSize();
    }

    public void setTransactionSuccessful() {
        Transaction transaction = this.mTransactionStack.get();
        throwIfNoTransaction(transaction);
        throwIfTransactionMarkedSuccessful(transaction);
        transaction.markedSuccessful = true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SQLiteDatabase: ");
        sb.append(getPath());
        return StringBuilderCache.release(sb);
    }

    public void endTransaction() {
        boolean z;
        Transaction transaction = this.mTransactionStack.get();
        throwIfNoTransaction(transaction);
        boolean z2 = false;
        if (transaction.markedSuccessful && !transaction.childFailed) {
            z = true;
        } else {
            z = false;
        }
        SQLiteTransactionListener sQLiteTransactionListener = transaction.listener;
        if (sQLiteTransactionListener != null) {
            try {
                if (z) {
                    sQLiteTransactionListener.onCommit();
                } else {
                    sQLiteTransactionListener.onRollback();
                }
                e = null;
                z2 = z;
            } catch (RuntimeException e) {
                e = e;
            }
        } else {
            e = null;
            z2 = z;
        }
        Transaction transaction2 = transaction.parent;
        this.mTransactionStack.set(transaction2);
        if (transaction2 != null) {
            if (!z2) {
                transaction2.childFailed = true;
            }
        } else if (z2) {
            this.mDB.commitTransaction();
        } else {
            this.mDB.rollbackTransaction();
        }
        if (e == null) {
        } else {
            throw e;
        }
    }

    public void beginTransactionWithListenerNonExclusive(SQLiteTransactionListener sQLiteTransactionListener) {
        beginTransactionWithListener(sQLiteTransactionListener);
    }

    public static SQLiteDatabase wrap(Database database) {
        return new SQLiteDatabase(database);
    }

    public SQLiteDatabase(Database database) {
        this.mDB = database;
    }

    public static SQLiteDatabase openDatabase(String str) {
        return openDatabase(str, null, null, null);
    }

    public static void throwIfNoTransaction(Transaction transaction) {
        if (transaction != null) {
        } else {
            throw new IllegalStateException("Cannot perform this operation because there is no current transaction.");
        }
    }

    public static void throwIfTransactionMarkedSuccessful(Transaction transaction) {
        if (transaction != null && transaction.markedSuccessful) {
            throw new IllegalStateException("Cannot perform this operation because the transaction has already been marked successful.  The only thing you can do now is call endTransaction().");
        }
    }

    public SQLiteStatement compileStatement(String str) {
        return new SQLiteStatement(this.mDB, str, null);
    }

    public void execSQL(String str) {
        execSQL(str, null);
    }

    public void setPageSize(long j) {
        Database database = this.mDB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRAGMA page_size = ");
        sb.append(j);
        database.execute(StringBuilderCache.release(sb));
    }

    public void setVersion(int i) {
        Database database = this.mDB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRAGMA user_version = ");
        sb.append(i);
        database.execute(StringBuilderCache.release(sb));
    }

    public void beginTransactionWithListener(SQLiteTransactionListener sQLiteTransactionListener) {
        Transaction transaction = this.mTransactionStack.get();
        throwIfTransactionMarkedSuccessful(transaction);
        if (transaction == null) {
            this.mDB.beginTransaction();
        }
        if (sQLiteTransactionListener != null) {
            try {
                sQLiteTransactionListener.onBegin();
            } catch (RuntimeException e) {
                if (transaction == null) {
                    this.mDB.rollbackTransaction();
                }
                throw e;
            }
        }
        Transaction transaction2 = new Transaction();
        transaction2.listener = sQLiteTransactionListener;
        transaction2.parent = transaction;
        this.mTransactionStack.set(transaction2);
    }

    public long setMaximumSize(long j) {
        long pageSize = getPageSize();
        long j2 = j / pageSize;
        if (j % pageSize != 0) {
            j2++;
        }
        Database database = this.mDB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRAGMA max_page_count = ");
        sb.append(j2);
        return database.getValueFromSQL(StringBuilderCache.release(sb)).getLong() * pageSize;
    }

    public void execSQL(String str, Object[] objArr) {
        execSQL(str, objArr, null);
    }

    public Cursor rawQuery(String str, Object[] objArr) {
        return rawQuery(str, objArr, null);
    }

    public static SQLiteDatabase openDatabase(String str, DatabaseErrorHandler databaseErrorHandler) {
        return openDatabase(str, null, null, databaseErrorHandler);
    }

    public static SQLiteDatabase openDatabase(String str, byte[] bArr, SQLiteCipherSpec sQLiteCipherSpec) {
        return openDatabase(str, bArr, sQLiteCipherSpec, null);
    }

    public long insertOrThrow(String str, String str2, ContentValues contentValues) {
        return insertWithOnConflict(str, str2, contentValues, 0);
    }

    public long replaceOrThrow(String str, String str2, ContentValues contentValues) {
        return insertWithOnConflict(str, str2, contentValues, 5);
    }

    public long insert(String str, String str2, ContentValues contentValues) {
        try {
            return insertWithOnConflict(str, str2, contentValues, 0);
        } catch (WCDBException unused) {
            return -1L;
        }
    }

    public long replace(String str, String str2, ContentValues contentValues) {
        try {
            return insertWithOnConflict(str, str2, contentValues, 5);
        } catch (SQLException unused) {
            return -1L;
        }
    }

    public void execSQL(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        SQLiteStatement sQLiteStatement = new SQLiteStatement(this.mDB, str, objArr);
        try {
            sQLiteStatement.execute(cancellationSignal);
            sQLiteStatement.close();
        } catch (Throwable th) {
            try {
                sQLiteStatement.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public int delete(String str, String str2, String[] strArr) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DELETE FROM ");
        sb.append(str);
        if (!TextUtils.isEmpty(str2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(str2);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb);
        PreparedStatement preparedStatementPreparedWithMainStatement = null;
        Handle handle = this.mDB.getHandle(true);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(strRelease2);
            if (strArr != null) {
                int i = 0;
                while (i < strArr.length) {
                    String str3 = strArr[i];
                    i++;
                    preparedStatementPreparedWithMainStatement.bindText(str3, i);
                }
            }
            do {
                preparedStatementPreparedWithMainStatement.step();
            } while (!preparedStatementPreparedWithMainStatement.isDone());
            int changes = handle.getChanges();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            handle.invalidate();
            return changes;
        } catch (Throwable th) {
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (handle != null) {
                handle.invalidate();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.database.Cursor rawQuery(java.lang.String r8, java.lang.Object[] r9, android.os.CancellationSignal r10) throws java.lang.Throwable {
        /*
            r7 = this;
            r3 = 0
            com.tencent.wcdb.core.Database r0 = r7.mDB     // Catch: java.lang.Throwable -> L49 com.tencent.wcdb.base.WCDBInterruptException -> L4b
            r6 = 0
            com.tencent.wcdb.core.Handle r4 = r0.getHandle(r6)     // Catch: java.lang.Throwable -> L49 com.tencent.wcdb.base.WCDBInterruptException -> L4b
            com.tencent.wcdb.compat.DatabaseUtils.bindCancellationSignal(r4, r10)     // Catch: java.lang.Throwable -> L43 com.tencent.wcdb.base.WCDBInterruptException -> L45
            com.tencent.wcdb.core.PreparedStatement r3 = r4.preparedWithMainStatement(r8)     // Catch: java.lang.Throwable -> L43 com.tencent.wcdb.base.WCDBInterruptException -> L45
            if (r9 == 0) goto L22
            int r5 = r9.length     // Catch: java.lang.Throwable -> L43 com.tencent.wcdb.base.WCDBInterruptException -> L45
            r2 = 0
        L13:
            if (r2 >= r5) goto L22
            com.tencent.wcdb.base.Value r1 = new com.tencent.wcdb.base.Value     // Catch: java.lang.Throwable -> L43 com.tencent.wcdb.base.WCDBInterruptException -> L45
            r0 = r9[r2]     // Catch: java.lang.Throwable -> L43 com.tencent.wcdb.base.WCDBInterruptException -> L45
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L43 com.tencent.wcdb.base.WCDBInterruptException -> L45
            int r2 = r2 + 1
            r3.bindValue(r1, r2)     // Catch: java.lang.Throwable -> L43 com.tencent.wcdb.base.WCDBInterruptException -> L45
            goto L13
        L22:
            int r1 = r3.getColumnCount()     // Catch: java.lang.Throwable -> L43 com.tencent.wcdb.base.WCDBInterruptException -> L45
            java.lang.String[] r2 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L43 com.tencent.wcdb.base.WCDBInterruptException -> L45
        L28:
            if (r6 >= r1) goto L33
            java.lang.String r0 = r3.getColumnName(r6)     // Catch: java.lang.Throwable -> L43 com.tencent.wcdb.base.WCDBInterruptException -> L45
            r2[r6] = r0     // Catch: java.lang.Throwable -> L43 com.tencent.wcdb.base.WCDBInterruptException -> L45
            int r6 = r6 + 1
            goto L28
        L33:
            java.util.List r1 = r3.getMultiRows()     // Catch: java.lang.Throwable -> L43 com.tencent.wcdb.base.WCDBInterruptException -> L45
            com.tencent.wcdb.compat.ValueCursor r0 = new com.tencent.wcdb.compat.ValueCursor     // Catch: java.lang.Throwable -> L43 com.tencent.wcdb.base.WCDBInterruptException -> L45
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L43 com.tencent.wcdb.base.WCDBInterruptException -> L45
            r3.finalizeStatement()
            r4.invalidate()
            return r0
        L43:
            r0 = move-exception
            goto L5c
        L45:
            r1 = move-exception
            r2 = r3
            r3 = r4
            goto L4d
        L49:
            r0 = move-exception
            throw r0
        L4b:
            r1 = move-exception
            r2 = r3
        L4d:
            android.os.OperationCanceledException r0 = new android.os.OperationCanceledException     // Catch: java.lang.Throwable -> L59
            r0.<init>()     // Catch: java.lang.Throwable -> L59
            java.lang.Throwable r0 = r0.initCause(r1)     // Catch: java.lang.Throwable -> L59
            android.os.OperationCanceledException r0 = (android.os.OperationCanceledException) r0     // Catch: java.lang.Throwable -> L59
            throw r0     // Catch: java.lang.Throwable -> L59
        L59:
            r0 = move-exception
            r4 = r3
            r3 = r2
        L5c:
            if (r3 == 0) goto L61
            r3.finalizeStatement()
        L61:
            if (r4 == 0) goto L66
            r4.invalidate()
        L66:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.wcdb.compat.SQLiteDatabase.rawQuery(java.lang.String, java.lang.Object[], android.os.CancellationSignal):android.database.Cursor");
    }

    public int update(String str, ContentValues contentValues, String str2, String[] strArr) {
        return updateWithOnConflict(str, contentValues, str2, strArr, 0);
    }

    public static SQLiteDatabase openDatabase(String str, byte[] bArr, final SQLiteCipherSpec sQLiteCipherSpec, DatabaseErrorHandler databaseErrorHandler) {
        Database database = new Database(str);
        if (bArr != null) {
            if (sQLiteCipherSpec == null) {
                database.setCipherKey(bArr);
            } else {
                int i = sQLiteCipherSpec.cipherVersion;
                if (i >= 0) {
                    database.setCipherKey(bArr, sQLiteCipherSpec.pageSize, kCipherVersionMapping[i]);
                } else {
                    database.setCipherKey(bArr, sQLiteCipherSpec.pageSize);
                    database.setConfig("com.Tencent.WCDB.Config.CipherSpecCompat", new Database.Config() { // from class: com.tencent.wcdb.compat.SQLiteDatabase.1
                        @Override // com.tencent.wcdb.core.Database.Config
                        public void onInvocation(Handle handle) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("PRAGMA cipher_use_hmac = ");
                            sb.append(sQLiteCipherSpec.hmacEnabled);
                            handle.execute(StringBuilderCache.release(sb));
                            if (sQLiteCipherSpec.kdfIteration != 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("PRAGMA kdf_iter = ");
                                sb2.append(sQLiteCipherSpec.kdfIteration);
                                handle.execute(StringBuilderCache.release(sb2));
                            }
                            if (sQLiteCipherSpec.hmacAlgorithm != -1) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("PRAGMA cipher_hmac_algorithm = ");
                                sb3.append(SQLiteCipherSpec.HMAC_ALGO_MAPPING[sQLiteCipherSpec.hmacAlgorithm]);
                                handle.execute(StringBuilderCache.release(sb3));
                            }
                            if (sQLiteCipherSpec.kdfAlgorithm != -1) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("PRAGMA cipher_kdf_algorithm = ");
                                sb4.append(SQLiteCipherSpec.PBKDF2_ALGO_MAPPING[sQLiteCipherSpec.kdfAlgorithm]);
                                handle.execute(StringBuilderCache.release(sb4));
                            }
                        }
                    }, Database.ConfigPriority.highest);
                }
            }
        }
        SQLiteDatabase sQLiteDatabase = new SQLiteDatabase(database);
        Database.CorruptionNotification corruptionNotification = new Database.CorruptionNotification(sQLiteDatabase) { // from class: com.tencent.wcdb.compat.SQLiteDatabase.2
            public final DatabaseErrorHandler mHandler;
            public final /* synthetic */ SQLiteDatabase val$dbObj;

            @Override // com.tencent.wcdb.core.Database.CorruptionNotification
            public void onCorrupted(Database database2) {
                this.mHandler.onCorruption(this.val$dbObj);
            }

            {
                this.val$dbObj = sQLiteDatabase;
                this.mHandler = this.val$errorHandler == null ? SQLiteDatabase.sDefaultErrorHandler : this.val$errorHandler;
            }
        };
        database.setNotificationWhenCorrupted(corruptionNotification);
        if (!database.canOpen()) {
            corruptionNotification.onCorrupted(database);
            database.getHandle().invalidate();
        }
        return sQLiteDatabase;
    }

    public long insertWithOnConflict(String str, String str2, ContentValues contentValues, int i) {
        int size;
        String[] strArr;
        Object[] objArr;
        int i2 = 0;
        if (contentValues != null && contentValues.size() > 0) {
            size = contentValues.size();
        } else {
            size = 0;
        }
        PreparedStatement preparedStatementPreparedWithMainStatement = null;
        if (size > 0) {
            objArr = new Object[size];
            strArr = new String[size];
            int i3 = 0;
            for (String str3 : contentValues.keySet()) {
                strArr[i3] = str3;
                objArr[i3] = contentValues.get(str3);
                i3++;
            }
        } else {
            strArr = new String[]{str2};
            objArr = new Object[]{null};
        }
        StatementInsert statementInsert = new StatementInsert();
        statementInsert.insertInto(str);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            statementInsert.orReplace();
                        }
                    } else {
                        statementInsert.orIgnore();
                    }
                } else {
                    statementInsert.orFail();
                }
            } else {
                statementInsert.orAbort();
            }
        } else {
            statementInsert.orRollback();
        }
        statementInsert.columns(strArr);
        statementInsert.valuesWithBindParameters(objArr.length);
        Handle handle = this.mDB.getHandle(true);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(statementInsert);
            while (i2 < objArr.length) {
                Value value = new Value(objArr[i2]);
                i2++;
                preparedStatementPreparedWithMainStatement.bindValue(value, i2);
            }
            do {
                preparedStatementPreparedWithMainStatement.step();
            } while (!preparedStatementPreparedWithMainStatement.isDone());
            long lastInsertedRowId = handle.getLastInsertedRowId();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            handle.invalidate();
            return lastInsertedRowId;
        } catch (Throwable th) {
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (handle != null) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public int updateWithOnConflict(String str, ContentValues contentValues, String str2, String[] strArr, int i) {
        int length;
        String str3;
        StringBuilder sb = new StringBuilder(120);
        sb.append("UPDATE ");
        sb.append(CONFLICT_VALUES[i]);
        sb.append(str);
        sb.append(" SET ");
        int size = contentValues.size();
        if (strArr == null) {
            length = size;
        } else {
            length = strArr.length + size;
        }
        Object[] objArr = new Object[length];
        int i2 = 0;
        int i3 = 0;
        for (String str4 : contentValues.keySet()) {
            if (i3 > 0) {
                str3 = Constants.ACCEPT_TIME_SEPARATOR_SP;
            } else {
                str3 = "";
            }
            sb.append(str3);
            sb.append(str4);
            objArr[i3] = contentValues.get(str4);
            sb.append("=?");
            i3++;
        }
        if (strArr != null) {
            for (int i4 = size; i4 < length; i4++) {
                objArr[i4] = strArr[i4 - size];
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(" WHERE ");
            sb.append(str2);
        }
        PreparedStatement preparedStatementPreparedWithMainStatement = null;
        Handle handle = this.mDB.getHandle(true);
        try {
            preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(sb.toString());
            while (i2 < length) {
                Value value = new Value(objArr[i2]);
                i2++;
                preparedStatementPreparedWithMainStatement.bindValue(value, i2);
            }
            do {
                preparedStatementPreparedWithMainStatement.step();
            } while (!preparedStatementPreparedWithMainStatement.isDone());
            int changes = handle.getChanges();
            preparedStatementPreparedWithMainStatement.finalizeStatement();
            handle.invalidate();
            return changes;
        } catch (Throwable th) {
            if (preparedStatementPreparedWithMainStatement != null) {
                preparedStatementPreparedWithMainStatement.finalizeStatement();
            }
            if (handle != null) {
                handle.invalidate();
            }
            throw th;
        }
    }

    public Cursor query(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        return query(false, str, strArr, str2, strArr2, str3, str4, str5, null);
    }

    public Cursor query(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        return query(false, str, strArr, str2, strArr2, str3, str4, str5, str6);
    }

    public Cursor query(boolean z, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        return query(z, str, strArr, str2, strArr2, str3, str4, str5, str6, null);
    }

    public Cursor query(boolean z, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, CancellationSignal cancellationSignal) {
        return rawQuery(SQLiteQueryBuilder.buildQueryString(z, str, strArr, str2, str3, str4, str5, str6), strArr2, cancellationSignal);
    }
}
