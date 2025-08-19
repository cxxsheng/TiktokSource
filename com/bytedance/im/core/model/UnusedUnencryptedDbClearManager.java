package com.bytedance.im.core.model;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.exp.ImSdkUnusedUnencryptedDbClearAB;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class UnusedUnencryptedDbClearManager extends MultiInstanceBaseObject {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public final void g3() {
        boolean zZ3 = getSPUtils().Z3();
        if (!zZ3) {
            IMSdkContext context = this.imSdkContext;
            Intrinsics.checkNotNullParameter(context, "context");
            if (ImSdkUnusedUnencryptedDbClearAB.LIZ(context).LIZJ()) {
                logi("UnusedUnencryptedDbClearManager", "clearUnusedUnencryptedDb start");
                IMSdkContext context2 = this.imSdkContext;
                Intrinsics.checkNotNullParameter(context2, "context");
                executeDelay("clearUnusedUnencryptedDb", new ITaskRunnable() { // from class: com.bytedance.im.core.model.UnusedUnencryptedDbClearManager$clearUnusedUnencryptedDb$1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        try {
                            this.a.h3();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.mo.UnusedUnencryptedDbClearManager$clearUnusedUnencryptedDb$1", "oru", "java/lang/Throwable", ProfileManager.VERSION);
                            this.a.loge("UnusedUnencryptedDbClearManager", th);
                        }
                        return Unit.INSTANCE;
                    }
                }, null, ImSdkUnusedUnencryptedDbClearAB.LIZ(context2).LIZ());
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearUnusedUnencryptedDb isUnusedUnencryptedDbDeleted=");
        sb.append(zZ3);
        logi("UnusedUnencryptedDbClearManager", StringBuilderCache.release(sb));
    }

    public final void h3() {
        boolean zIsEncrypt = getIMDBHelper().isEncrypt();
        boolean zDeleteDatabase = false;
        String dbName = getIMDBHelper().getDbName(false);
        String str = "";
        if (dbName == null) {
            dbName = "";
        }
        boolean zI3 = i3(dbName);
        String dbName2 = getIMDBHelper().getDbName(true);
        if (dbName2 != null) {
            str = dbName2;
        }
        boolean zI32 = i3(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearUnusedUnencryptedDbInner isEncrypted=");
        sb.append(zIsEncrypt);
        sb.append(", unencryptedDbName=");
        sb.append(dbName);
        sb.append(", exists=");
        sb.append(zI3);
        sb.append(", encryptedDbName=");
        sb.append(str);
        sb.append(", exists=");
        sb.append(zI32);
        logi("UnusedUnencryptedDbClearManager", StringBuilderCache.release(sb));
        if (zI3 && zIsEncrypt && zI32) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("clearUnusedUnencryptedDbInner unencryptedDb deleted=");
            sb2.append(getSPUtils().Z3());
            logi("UnusedUnencryptedDbClearManager", StringBuilderCache.release(sb2));
            getIMPerfMonitor().y3(dbName, "UnusedUnencryptedDbClearManager");
            SPUtils sPUtils = getSPUtils();
            Context context = getIMClient().getContext();
            if (context != null) {
                zDeleteDatabase = context.deleteDatabase(dbName);
            }
            sPUtils.U4(zDeleteDatabase);
            return;
        }
        logi("UnusedUnencryptedDbClearManager", "clearUnusedUnencryptedDbInner unencryptedDb can not delete");
        getSPUtils().U4(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnusedUnencryptedDbClearManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final boolean i3(String str) {
        Context context;
        File databasePath;
        if (str.length() == 0 || (context = getIMClient().getContext()) == null || (databasePath = context.getDatabasePath(str)) == null) {
            return false;
        }
        return databasePath.exists();
    }
}
