package com.bytedance.im.core.internal.db.splitdb.proxy;

import android.content.ContentValues;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BaseSingleDBProxy extends BaseIMDBProxy {
    public abstract ISQLiteDatabase LLJLLL(boolean z);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSingleDBProxy(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final ISQLiteStatement compileStatement(String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        return h3(LLJLLL(true), sql);
    }

    public final ISQLiteDatabase t3(String transactionTag) {
        Intrinsics.checkNotNullParameter(transactionTag, "transactionTag");
        return g3(LLJLLL(true), transactionTag);
    }

    public static boolean v3(BaseSingleDBProxy baseSingleDBProxy, String sql) {
        baseSingleDBProxy.getClass();
        Intrinsics.checkNotNullParameter(sql, "sql");
        return baseSingleDBProxy.k3(baseSingleDBProxy.LLJLLL(true), sql, null);
    }

    public final <T> T u3(String tag, Function0<? extends T> runnable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ISQLiteDatabase iSQLiteDatabaseG3 = g3(LLJLLL(true), tag);
        try {
            T tInvoke = runnable.invoke();
            j3(iSQLiteDatabaseG3, tag, true);
            return tInvoke;
        } catch (Throwable th) {
            j3(iSQLiteDatabaseG3, tag, false);
            throw th;
        }
    }

    public final boolean delete(String tableName, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        return i3(LLJLLL(true), tableName, str, strArr);
    }

    public final ICursor x3(String sql, boolean z, String[] strArr) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        return p3(LLJLLL(false), sql, strArr, z);
    }

    public static long w3(IMConvDBProxy iMConvDBProxy, String tableName, ContentValues contentValues) {
        iMConvDBProxy.getClass();
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        return iMConvDBProxy.m3(contentValues, iMConvDBProxy.LLJLLL(true), tableName, null);
    }

    public final long z3(String tableName, ContentValues contentValues, String str) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        return q3(contentValues, LLJLLL(true), tableName, str);
    }

    public final int update(String tableName, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        return s3(LLJLLL(true), tableName, contentValues, str, strArr);
    }
}
