package com.tencent.wcdb.compat;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import com.bytedance.memoryx.StringBuilderCache;
import com.tencent.wcdb.core.Database;

/* loaded from: classes37.dex */
public abstract class SQLiteOpenHelper {
    public SQLiteCipherSpec mCipher;
    public final Context mContext;
    public SQLiteDatabase mDatabase;
    public final DatabaseErrorHandler mErrorHandler;
    public boolean mIsInitializing;
    public final String mName;
    public final int mNewVersion;
    public byte[] mPassword;

    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
    }

    public abstract void onCreate(SQLiteDatabase sQLiteDatabase);

    public void onOpen(SQLiteDatabase sQLiteDatabase) {
    }

    public abstract void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2);

    public String getDatabaseName() {
        return this.mName;
    }

    public SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase databaseLocked;
        synchronized (SQLiteOpenHelper.class) {
            databaseLocked = getDatabaseLocked();
        }
        return databaseLocked;
    }

    public synchronized void close() {
        if (!this.mIsInitializing) {
            SQLiteDatabase sQLiteDatabase = this.mDatabase;
            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                this.mDatabase.close();
            }
            this.mDatabase = null;
        } else {
            throw new IllegalStateException("Closed during initialization");
        }
    }

    private SQLiteDatabase getDatabaseLocked() {
        SQLiteDatabase sQLiteDatabase = this.mDatabase;
        if (sQLiteDatabase != null) {
            return sQLiteDatabase;
        }
        SQLiteDatabase sQLiteDatabaseOpenDatabase = null;
        try {
            this.mIsInitializing = true;
            String str = this.mName;
            if (str == null) {
                sQLiteDatabaseOpenDatabase = SQLiteDatabase.wrap(new Database("null"));
            } else {
                sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(this.mContext.getDatabasePath(str).getPath(), this.mPassword, this.mCipher, this.mErrorHandler);
            }
            sQLiteDatabaseOpenDatabase.getInnerDB().addTokenizer("mmicu");
            getDatabaseLockedLast(sQLiteDatabaseOpenDatabase);
            this.mIsInitializing = false;
            if (sQLiteDatabaseOpenDatabase != this.mDatabase) {
                sQLiteDatabaseOpenDatabase.close();
            }
            return sQLiteDatabaseOpenDatabase;
        } catch (Throwable th) {
            this.mIsInitializing = false;
            if (sQLiteDatabaseOpenDatabase != null && sQLiteDatabaseOpenDatabase != this.mDatabase) {
                sQLiteDatabaseOpenDatabase.close();
            }
            throw th;
        }
    }

    private SQLiteDatabase getDatabaseLockedLast(SQLiteDatabase sQLiteDatabase) {
        onConfigure(sQLiteDatabase);
        int version = sQLiteDatabase.getVersion();
        if (version != this.mNewVersion) {
            sQLiteDatabase.beginTransaction();
            try {
                if (version == 0) {
                    onCreate(sQLiteDatabase);
                } else {
                    int i = this.mNewVersion;
                    if (version > i) {
                        onDowngrade(sQLiteDatabase, version, i);
                    } else {
                        onUpgrade(sQLiteDatabase, version, i);
                    }
                }
                sQLiteDatabase.setVersion(this.mNewVersion);
                sQLiteDatabase.setTransactionSuccessful();
            } finally {
                sQLiteDatabase.endTransaction();
            }
        }
        onOpen(sQLiteDatabase);
        this.mDatabase = sQLiteDatabase;
        return sQLiteDatabase;
    }

    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can't downgrade database from version ");
        sb.append(i);
        sb.append(" to ");
        sb.append(i2);
        throw new SQLiteException(StringBuilderCache.release(sb));
    }

    public SQLiteOpenHelper(Context context, String str, byte[] bArr, int i, DatabaseErrorHandler databaseErrorHandler) {
        this(context, str, bArr, null, i, databaseErrorHandler);
    }

    public SQLiteOpenHelper(Context context, String str, byte[] bArr, SQLiteCipherSpec sQLiteCipherSpec, int i, DatabaseErrorHandler databaseErrorHandler) {
        SQLiteCipherSpec sQLiteCipherSpec2;
        if (i >= 1) {
            this.mContext = context;
            this.mName = str;
            this.mNewVersion = i;
            this.mErrorHandler = databaseErrorHandler;
            this.mPassword = bArr;
            if (sQLiteCipherSpec == null) {
                sQLiteCipherSpec2 = null;
            } else {
                sQLiteCipherSpec2 = new SQLiteCipherSpec(sQLiteCipherSpec);
            }
            this.mCipher = sQLiteCipherSpec2;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Version must be >= 1, was ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
