package com.tencent.wcdb.compat.room;

import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.tencent.wcdb.compat.SQLiteCipherSpec;

/* loaded from: classes30.dex */
public class WCDBOpenHelperFactory implements SupportSQLiteOpenHelper.Factory {
    public boolean mAsyncCheckpoint;
    public SQLiteCipherSpec mCipherSpec;
    public byte[] mPassphrase;
    public boolean mWALMode;

    public WCDBOpenHelperFactory asyncCheckpointEnabled(boolean z) {
        this.mAsyncCheckpoint = z;
        return this;
    }

    public WCDBOpenHelperFactory cipherSpec(SQLiteCipherSpec sQLiteCipherSpec) {
        this.mCipherSpec = sQLiteCipherSpec;
        return this;
    }

    public WCDBOpenHelperFactory passphrase(byte[] bArr) {
        this.mPassphrase = bArr;
        return this;
    }

    public WCDBOpenHelperFactory writeAheadLoggingEnabled(boolean z) {
        this.mWALMode = z;
        return this;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Factory
    public SupportSQLiteOpenHelper create(SupportSQLiteOpenHelper.Configuration configuration) {
        WCDBOpenHelper wCDBOpenHelper = new WCDBOpenHelper(configuration.context, configuration.name, this.mPassphrase, this.mCipherSpec, configuration.callback);
        wCDBOpenHelper.setWriteAheadLoggingEnabled(this.mWALMode);
        wCDBOpenHelper.setAsyncCheckpointEnabled(this.mAsyncCheckpoint);
        return wCDBOpenHelper;
    }
}
