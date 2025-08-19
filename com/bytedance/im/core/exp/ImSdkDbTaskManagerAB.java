package com.bytedance.im.core.exp;

import X.C20411414n7;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.DBThreadConfig;
import com.bytedance.im.core.abtest.DbThreadConfigs;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSdkDbTaskManagerAB {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new ImSdkDbTaskManagerAB();
    }

    @JvmStatic
    public static final boolean LIZIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getBridge().isLocalTest()) {
            return true;
        }
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        Boolean bool = Boolean.FALSE;
        aBSettingsManager.getClass();
        return ((Boolean) ABSettingsManager.LIZLLL(context, "im_sdk_db_task_monitor", bool, true)).booleanValue();
    }

    @JvmStatic
    public static final DBThreadConfig LIZ(IIMSdkClientInternal context, DbType dbType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        DbThreadConfigs dbThreadConfigs = new DbThreadConfigs(new DBThreadConfig(false, false, -1, -1), new DBThreadConfig(false, false, -1, -1), new DBThreadConfig(false, true, 4, 4), new DBThreadConfig(false, true, 4, 4), new DBThreadConfig(false, true, 4, 4));
        aBSettingsManager.getClass();
        DbThreadConfigs dbThreadConfigs2 = (DbThreadConfigs) ABSettingsManager.LIZLLL(context, "im_sdk_db_thread_opt_2", dbThreadConfigs, false);
        switch (C20411414n7.LIZ[dbType.ordinal()]) {
            case 1:
                DBThreadConfig dBThreadConfigLJ = dbThreadConfigs2.LJ();
                if (dBThreadConfigLJ != null) {
                    return dBThreadConfigLJ;
                }
                return new DBThreadConfig(false, false, -1, -1);
            case 2:
                DBThreadConfig dBThreadConfigLJ2 = dbThreadConfigs2.LJ();
                if (dBThreadConfigLJ2 != null) {
                    return dBThreadConfigLJ2;
                }
                return new DBThreadConfig(false, false, -1, -1);
            case 3:
                DBThreadConfig dBThreadConfigLIZ = dbThreadConfigs2.LIZ();
                if (dBThreadConfigLIZ != null) {
                    return dBThreadConfigLIZ;
                }
                return new DBThreadConfig(false, false, -1, -1);
            case 4:
                DBThreadConfig dBThreadConfigLIZJ = dbThreadConfigs2.LIZJ();
                if (dBThreadConfigLIZJ != null) {
                    return dBThreadConfigLIZJ;
                }
                return new DBThreadConfig(false, true, 4, 4);
            case 5:
                DBThreadConfig dBThreadConfigLIZLLL = dbThreadConfigs2.LIZLLL();
                if (dBThreadConfigLIZLLL != null) {
                    return dBThreadConfigLIZLLL;
                }
                return new DBThreadConfig(false, true, 4, 4);
            case 6:
                DBThreadConfig dBThreadConfigLIZIZ = dbThreadConfigs2.LIZIZ();
                if (dBThreadConfigLIZIZ != null) {
                    return dBThreadConfigLIZIZ;
                }
                return new DBThreadConfig(false, true, 4, 4);
            default:
                return new DBThreadConfig(false, false, -1, -1);
        }
    }
}
