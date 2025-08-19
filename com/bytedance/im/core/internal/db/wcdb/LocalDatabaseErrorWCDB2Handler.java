package com.bytedance.im.core.internal.db.wcdb;

import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.internal.db.wcdb.LocalDatabaseErrorWCDB2Handler;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.compat.DatabaseErrorHandler;
import com.tencent.wcdb.compat.SQLiteDatabase;
import com.tencent.wcdb.core.Database;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes37.dex */
public class LocalDatabaseErrorWCDB2Handler extends MultiInstanceBaseObject implements DatabaseErrorHandler {
    public int a;
    public final AtomicBoolean b;

    public LocalDatabaseErrorWCDB2Handler(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.b = new AtomicBoolean(false);
    }

    public final synchronized double g3(SQLiteDatabase sQLiteDatabase) {
        String path;
        Database innerDB;
        String dbName = getIMDBHelper().getDbName();
        StringBuilder sb = new StringBuilder("WCDB2-msg-LocalDatabaseErrorWCDB2Handler,_tryRepairStart_");
        if (sQLiteDatabase == null) {
            path = null;
        } else {
            path = sQLiteDatabase.getPath();
        }
        sb.append(path);
        sb.append("_isEncrypt=");
        sb.append(getIMDBHelper().isEncrypt());
        sb.append("_dbName=");
        sb.append(dbName);
        logi(sb.toString());
        if (sQLiteDatabase != null && (innerDB = sQLiteDatabase.getInnerDB()) != null) {
            try {
                try {
                    double dRetrieve = innerDB.retrieve(new Database.ProgressMonitor() { // from class: X.14sf
                        @Override // com.tencent.wcdb.core.Database.ProgressMonitor
                        public final boolean onProgressUpdate(double d, double d2) {
                            return true;
                        }
                    });
                    logi("WCDB2-msg-LocalDatabaseErrorWCDB2Handler,_tryRepairEnd_result=" + dRetrieve);
                    return dRetrieve;
                } catch (WCDBException e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.wc.LocalDatabaseErrorWCDB2Handler", "trrep1", "com/tencent/wcdb/base/WCDBException", ProfileManager.VERSION);
                    logi("WCDB2-msg-LocalDatabaseErrorWCDB2Handler,_tryRepairEnd_wcdbErr=" + e.toStringForLog());
                    throw e;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.i.co.in.db.wc.LocalDatabaseErrorWCDB2Handler", "trrep1", "java/lang/Exception", ProfileManager.VERSION);
                logi("WCDB2-msg-LocalDatabaseErrorWCDB2Handler,_tryRepairEnd_err=" + e2);
                throw e2;
            }
        }
        return 0.0d;
    }

    @Override // com.tencent.wcdb.compat.DatabaseErrorHandler
    public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
        int i;
        String stackTraceString;
        double dG3;
        int iOrdinal;
        int iValue;
        int iValue2;
        boolean z;
        File file;
        logi("WCDB2-msg-LocalDatabaseErrorWCDB2Handler,onCorruption start repair");
        try {
            this.imSdkContext.LJIIIZ.getBridge().onDiskFullDbCorruption(true, "onCorruption", null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.wc.LocalDatabaseErrorWCDB2Handler", "ocor4", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!this.b.get() && (i = this.a) < 3) {
            this.a = i + 1;
            this.b.set(true);
            try {
                dG3 = g3(sQLiteDatabase);
                stackTraceString = "";
            } catch (WCDBException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.i.co.in.db.wc.LocalDatabaseErrorWCDB2Handler", "rep1", "com/tencent/wcdb/base/WCDBException", ProfileManager.VERSION);
                iOrdinal = e2.level.ordinal();
                iValue = e2.code.value();
                stackTraceString = e2.toStringForLog();
                iValue2 = e2.extendCode().value();
                dG3 = -1.0d;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.wc.LocalDatabaseErrorWCDB2Handler", "rep1", "java/lang/Throwable", ProfileManager.VERSION);
                stackTraceString = Log.getStackTraceString(th);
                dG3 = -2.0d;
            }
            iOrdinal = -1;
            iValue = -2;
            iValue2 = -3;
            if (dG3 > 0.0d) {
                z = true;
            } else {
                z = false;
            }
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_wcdb2_repair_result";
            teaEventMonitorBuilder.LIZ("im", "repair_scene");
            teaEventMonitorBuilder.LIZ(Double.valueOf(dG3), "recovery_percent");
            teaEventMonitorBuilder.LIZ(stackTraceString, "recovery_err");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(this.a), "repair_count");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(iOrdinal), "repair_error_level");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(iValue), "repair_error_code");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(iValue2), "extend_error_code");
            teaEventMonitorBuilder.LIZ(Boolean.valueOf(z), "repair_result");
            teaEventMonitorBuilder.LJFF();
            if (!z && sQLiteDatabase != null) {
                if (sQLiteDatabase.isOpen()) {
                    sQLiteDatabase.close();
                }
                try {
                    sQLiteDatabase.getInnerDB().removeFiles();
                } catch (WCDBException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.i.co.in.db.wc.LocalDatabaseErrorWCDB2Handler", "deldatfi", "com/tencent/wcdb/base/WCDBException", ProfileManager.VERSION);
                    TeaEventMonitorBuilder teaEventMonitorBuilder2 = new TeaEventMonitorBuilder(this.imSdkContext);
                    teaEventMonitorBuilder2.LIZ = "im_sdk_fatal_event";
                    teaEventMonitorBuilder2.LIZ("removeDBFilesAndRebuildData", Scene.SCENE_SERVICE);
                    teaEventMonitorBuilder2.LIZ(e3.toStringForLog(), "error_msg");
                    teaEventMonitorBuilder2.LJFF();
                    file = new File(sQLiteDatabase.getPath());
                    if (file.exists() && android.database.sqlite.SQLiteDatabase.deleteDatabase(file)) {
                        logi("WCDB2-msg-LocalDatabaseErrorWCDB2Handler,rebuildData");
                        getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14mH
                            @Override // java.lang.Runnable
                            public final void run() {
                                LocalDatabaseErrorWCDB2Handler localDatabaseErrorWCDB2Handler = this.a;
                                if (localDatabaseErrorWCDB2Handler.getContext() != null) {
                                    localDatabaseErrorWCDB2Handler.getIMClient().logout("DatabaseRepairManager rebuildData");
                                    localDatabaseErrorWCDB2Handler.getSPUtils().i3("wcdb2Repair");
                                    localDatabaseErrorWCDB2Handler.getIMClient().login("DatabaseRepairManager rebuildData", IMEnum.LoginSdkSource.INTERNAL);
                                }
                            }
                        });
                    }
                    logi("onCorruption tryRepair result,isRepairSuccess=" + z + ",recoveredPercent=" + dG3 + ",repairProcessCount=" + this.a + ",repairErr=" + stackTraceString);
                    this.b.set(false);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.i.co.in.db.wc.LocalDatabaseErrorWCDB2Handler", "deldatfi", "java/lang/Throwable", ProfileManager.VERSION);
                    TeaEventMonitorBuilder teaEventMonitorBuilder3 = new TeaEventMonitorBuilder(this.imSdkContext);
                    teaEventMonitorBuilder3.LIZ = "im_sdk_fatal_event";
                    teaEventMonitorBuilder3.LIZ("removeDBFilesAndRebuildData", Scene.SCENE_SERVICE);
                    teaEventMonitorBuilder3.LIZ("repairProcessCount=" + this.a, "error_msg");
                    teaEventMonitorBuilder3.LIZ(Log.getStackTraceString(th2), "error_stack");
                    teaEventMonitorBuilder3.LJFF();
                    file = new File(sQLiteDatabase.getPath());
                    if (file.exists()) {
                        logi("WCDB2-msg-LocalDatabaseErrorWCDB2Handler,rebuildData");
                        getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14mH
                            @Override // java.lang.Runnable
                            public final void run() {
                                LocalDatabaseErrorWCDB2Handler localDatabaseErrorWCDB2Handler = this.a;
                                if (localDatabaseErrorWCDB2Handler.getContext() != null) {
                                    localDatabaseErrorWCDB2Handler.getIMClient().logout("DatabaseRepairManager rebuildData");
                                    localDatabaseErrorWCDB2Handler.getSPUtils().i3("wcdb2Repair");
                                    localDatabaseErrorWCDB2Handler.getIMClient().login("DatabaseRepairManager rebuildData", IMEnum.LoginSdkSource.INTERNAL);
                                }
                            }
                        });
                    }
                    logi("onCorruption tryRepair result,isRepairSuccess=" + z + ",recoveredPercent=" + dG3 + ",repairProcessCount=" + this.a + ",repairErr=" + stackTraceString);
                    this.b.set(false);
                }
                logi("WCDB2-msg-LocalDatabaseErrorWCDB2Handler,rebuildData");
                getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14mH
                    @Override // java.lang.Runnable
                    public final void run() {
                        LocalDatabaseErrorWCDB2Handler localDatabaseErrorWCDB2Handler = this.a;
                        if (localDatabaseErrorWCDB2Handler.getContext() != null) {
                            localDatabaseErrorWCDB2Handler.getIMClient().logout("DatabaseRepairManager rebuildData");
                            localDatabaseErrorWCDB2Handler.getSPUtils().i3("wcdb2Repair");
                            localDatabaseErrorWCDB2Handler.getIMClient().login("DatabaseRepairManager rebuildData", IMEnum.LoginSdkSource.INTERNAL);
                        }
                    }
                });
            }
            logi("onCorruption tryRepair result,isRepairSuccess=" + z + ",recoveredPercent=" + dG3 + ",repairProcessCount=" + this.a + ",repairErr=" + stackTraceString);
            this.b.set(false);
        }
    }
}
