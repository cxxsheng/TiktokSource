package com.bytedance.im.core.internal.db.wcdb;

import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.tencent.wcdb.compat.SQLiteStatement;

/* loaded from: classes37.dex */
public final class SQLiteStatementWCDB2Impl implements ISQLiteStatement {
    public final ISQLiteDatabase LIZ;
    public final SQLiteStatement LIZIZ;

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement
    public final void clearBindings() {
        this.LIZIZ.clearBindings();
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement
    public final void close() {
        this.LIZIZ.close();
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement
    public final long executeInsert() {
        return this.LIZIZ.executeInsert();
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement
    public final int executeUpdateDelete() {
        return this.LIZIZ.executeUpdateDelete();
    }

    public SQLiteStatementWCDB2Impl(ISQLiteDatabase iSQLiteDatabase, SQLiteStatement sQLiteStatement) {
        this.LIZ = iSQLiteDatabase;
        this.LIZIZ = sQLiteStatement;
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement
    public final void bindBlob(int i, byte[] bArr) {
        this.LIZIZ.bindBlob(i, bArr);
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement
    public final void bindLong(int i, long j) {
        this.LIZIZ.bindLong(i, j);
    }

    @Override // com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement
    public final void bindString(int i, String str) {
        this.LIZIZ.bindString(i, str);
    }
}
