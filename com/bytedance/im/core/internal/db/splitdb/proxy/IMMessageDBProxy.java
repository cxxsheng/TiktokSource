package com.bytedance.im.core.internal.db.splitdb.proxy;

import android.content.ContentValues;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.splitdb.IMDBManager;
import com.bytedance.im.core.internal.db.splitdb.IMMessageDBHelper;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.mi.IMSdkContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMMessageDBProxy extends BaseIMDBProxy {
    @Override // com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy
    public final DbType l3() {
        return DbType.SPLIT_MSG_1;
    }

    public final List<Integer> A3() {
        return getIMDBManager().n3();
    }

    public static List D3() {
        IMMessageDBHelper.h.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(0);
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMMessageDBProxy(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final int z3(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return getIMDBManager().m3(conversationId);
    }

    public final String C3(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        IMMessageDBHelper.Companion companion = IMMessageDBHelper.h;
        IMSdkContext imSdkContext = this.imSdkContext;
        companion.getClass();
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        return IMMessageDBHelper.Companion.LIZ(imSdkContext.getIIMManagerService().getIMDBManager().m3(conversationId), Math.abs(conversationId.hashCode()) % 1);
    }

    public static String B3(int i, int i2) {
        IMMessageDBHelper.h.getClass();
        return IMMessageDBHelper.Companion.LIZ(i, i2);
    }

    public final ISQLiteDatabase t3(String str, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (str != null && str.length() != 0) {
            return g3(y3(str, true), tag);
        }
        return null;
    }

    public final ISQLiteDatabase x3(int i, boolean z) {
        IMMessageDBHelper iMMessageDBHelperL3 = getIMDBManager().l3(i);
        if (iMMessageDBHelperL3 != null) {
            return iMMessageDBHelperL3.LLJLLL(z);
        }
        return null;
    }

    public final ISQLiteDatabase y3(String conversationId, boolean z) {
        boolean z2;
        if (conversationId != null && conversationId.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return null;
        }
        IMDBManager iMDBManager = getIMDBManager();
        iMDBManager.getClass();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        IMMessageDBHelper iMMessageDBHelperL3 = iMDBManager.l3(iMDBManager.m3(conversationId));
        if (iMMessageDBHelperL3 == null) {
            return null;
        }
        return iMMessageDBHelperL3.LLJLLL(z);
    }

    public final ICursor G3(int i, String sql, String[] strArr) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        return p3(x3(i, false), sql, strArr, false);
    }

    public final ICursor H3(String str, String sql, String[] strArr) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        if (str != null && str.length() != 0) {
            return p3(y3(str, false), sql, strArr, false);
        }
        return null;
    }

    public final boolean w3(String str, String sql, String[] strArr) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        if (str == null || str.length() == 0) {
            return false;
        }
        return k3(y3(str, true), sql, strArr);
    }

    public final <T> T v3(String conversationId, String tag, Function0<? extends T> runnable) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ISQLiteDatabase iSQLiteDatabaseY3 = y3(conversationId, true);
        g3(iSQLiteDatabaseY3, tag);
        try {
            T tInvoke = runnable.invoke();
            j3(iSQLiteDatabaseY3, tag, true);
            return tInvoke;
        } catch (Throwable th) {
            j3(iSQLiteDatabaseY3, tag, false);
            throw th;
        }
    }

    public static long F3(IMMessageDBProxy iMMessageDBProxy, String str, String str2, ContentValues contentValues) {
        iMMessageDBProxy.getClass();
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        if (str != null && str.length() != 0) {
            return iMMessageDBProxy.E3(str2, null, contentValues, iMMessageDBProxy.z3(str));
        }
        return -1L;
    }

    public final long E3(String str, String str2, ContentValues contentValues, int i) {
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        if (str != null && str.length() != 0) {
            return m3(contentValues, x3(i, true), str, str2);
        }
        return -1L;
    }

    public static long I3(IMMessageDBProxy iMMessageDBProxy, String str, String str2, ContentValues contentValues) {
        iMMessageDBProxy.getClass();
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        if (str != null && str.length() != 0) {
            int iZ3 = iMMessageDBProxy.z3(str);
            if (str2 != null && str2.length() != 0) {
                return iMMessageDBProxy.q3(contentValues, iMMessageDBProxy.x3(iZ3, true), str2, null);
            }
            return -1L;
        }
        return -1L;
    }

    public final boolean u3(String str, String tableName, String str2, String[] strArr) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        if (str == null || str.length() == 0 || tableName.length() == 0) {
            return false;
        }
        return i3(x3(z3(str), true), tableName, str2, strArr);
    }

    public final int K3(String str, ContentValues contentValues, String str2, String[] strArr, int i) {
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        if (str != null && str.length() != 0) {
            return s3(x3(i, true), str, contentValues, str2, strArr);
        }
        return -1;
    }

    public final int J3(ContentValues contentValues, String str, String str2, String str3, String[] strArr) {
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            return K3(str2, contentValues, str3, strArr, z3(str));
        }
        return -1;
    }
}
