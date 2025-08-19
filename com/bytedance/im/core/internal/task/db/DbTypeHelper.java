package com.bytedance.im.core.internal.task.db;

import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DbTypeHelper {
    static {
        new DbTypeHelper();
    }

    @JvmStatic
    public static final DbType LIZ(DbType dbType, IMSdkContext imSdkContext) {
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        boolean zO3 = imSdkContext.getIIMManagerService().getIMDBManager().o3();
        if (dbType == DbType.CONV && !zO3) {
            return DbType.SINGLE;
        }
        if (dbType != DbType.MSG || zO3) {
            return dbType;
        }
        return DbType.SINGLE;
    }
}
