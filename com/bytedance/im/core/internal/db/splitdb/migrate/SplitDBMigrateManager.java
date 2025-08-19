package com.bytedance.im.core.internal.db.splitdb.migrate;

import O.O;
import X.C774670UKg;
import X.InterfaceC20415814np;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.SplitDbMigrateConfig;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMMentionDao;
import com.bytedance.im.core.internal.db.IMAttachmentDao;
import com.bytedance.im.core.internal.db.IMMsgDao;
import com.bytedance.im.core.internal.db.IMMsgKvDao;
import com.bytedance.im.core.internal.db.IMMsgPropertyDao;
import com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper;
import com.bytedance.im.core.internal.db.splitdb.IMConvDBHelper;
import com.bytedance.im.core.internal.db.splitdb.IMInfoDBHelper;
import com.bytedance.im.core.internal.db.splitdb.IMMessageDBHelper;
import com.bytedance.im.core.internal.db.splitdb.SplitDaoProvider;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgDao;
import com.bytedance.im.core.internal.db.splitdb.migrate.SplitDBNewUser;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.task.db.DbTask;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseForIMClient;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS152S0110000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SplitDBMigrateManager extends SplitDaoProvider implements InterfaceC20415814np {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public final boolean B3() {
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        boolean z = false;
        if (ABSettingsManager.LIZIZ(context, "im_sdk_split_db_v2", 0, false) == 1) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplitDBMigrate ImSdkSplitDbAB enable ");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        return z;
    }

    public final boolean C3() {
        SPUtils sPUtils = getSPUtils();
        String strF4 = sPUtils.f4("split_db_migrate_start_v2");
        boolean z = sPUtils.a.getBoolean(strF4, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils isSplitDbMigrateStart splitDb key=");
        sb.append(strF4);
        sb.append(", value=");
        sb.append(z);
        sPUtils.logi(StringBuilderCache.release(sb));
        return z;
    }

    public final SplitDbMigrateConfig y3() {
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        SplitDbMigrateConfig splitDbMigrateConfig = new SplitDbMigrateConfig(0, 3, 3, 3, 104857600L, 0);
        aBSettingsManager.getClass();
        SplitDbMigrateConfig splitDbMigrateConfig2 = (SplitDbMigrateConfig) ABSettingsManager.LIZLLL(context, "im_split_db_migrate_config", splitDbMigrateConfig, true);
        if (splitDbMigrateConfig2.LJI() > getSPUtils().a.getInt("split_db_migrate_v2", 0)) {
            SPUtils sPUtils = getSPUtils();
            sPUtils.a.putLong(sPUtils.f4("split_db_migrate_time_v2"), 0L);
            sPUtils.a.putInt(sPUtils.f4("split_db_migrate_times_v2"), 0);
            sPUtils.a.putInt(sPUtils.f4("split_db_migrate_resume_times_v2"), 0);
            sPUtils.j3();
            sPUtils.a.putInt("split_db_migrate_v2", splitDbMigrateConfig2.LJI());
        }
        return splitDbMigrateConfig2;
    }

    public final boolean z3() {
        boolean z;
        boolean zA3 = A3(getIMDBManager().c.E3());
        boolean zA32 = A3(getIMDBManager().d.E3());
        loop0: while (true) {
            z = false;
            for (BaseIMDBHelper baseIMDBHelper : getIMDBManager().k3()) {
                if (z || A3(baseIMDBHelper.E3())) {
                    z = true;
                }
            }
        }
        if (!zA3 && !zA32 && !z) {
            return false;
        }
        return true;
    }

    public final void K3() {
        logi("SplitDBMigrate migrate start!");
        MigrateProgress migrateProgress = new MigrateProgress(false, false, false, true, Long.MAX_VALUE, Long.MAX_VALUE, null, true, null);
        M3(migrateProgress);
        MigrateMetrics migrateMetrics = new MigrateMetrics(false, "", 0L, 0L, 0L, 0L, 0L);
        getIMPerfMonitor().W3("migrateStart");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SPUtils sPUtils = getSPUtils();
        sPUtils.a.putLong(sPUtils.f4("split_db_migrate_time_v2"), Long.valueOf(jCurrentTimeMillis));
        migrateMetrics.setMigrateStartTime(jCurrentTimeMillis);
        L3(migrateMetrics);
        getSPUtils().k3(false);
        SPUtils sPUtils2 = getSPUtils();
        sPUtils2.a.putInt(sPUtils2.f4("split_db_migrate_times_v2"), sPUtils2.a.getInt(sPUtils2.f4("split_db_migrate_times_v2"), 0) + 1);
        getSPUtils().P4(true);
        MigrateStateReporter migrateStateReporter = (MigrateStateReporter) getInstance(MigrateStateReporter.class);
        migrateStateReporter.getClass();
        final ALambdaS872S0100000_41 aLambdaS872S0100000_41 = new ALambdaS872S0100000_41(migrateStateReporter, 67);
        migrateStateReporter.executeReadBlock("onSplitMigrateStart", DbType.SINGLE, DbExePriority.NORMAL, null, new ITaskRunnable(aLambdaS872S0100000_41) { // from class: com.bytedance.im.core.internal.db.splitdb.migrate.MigrateStateReporter$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS872S0100000_41, "function");
                this.a = aLambdaS872S0100000_41;
            }

            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final /* synthetic */ Object LJLJLLL() {
                return this.a.invoke();
            }
        });
        F3(migrateProgress, migrateMetrics);
    }

    public final UseSplitDb N3() {
        DirectUseState directUseState;
        boolean zExists;
        File databasePath;
        Context context;
        File databasePath2;
        UseSplitDb useSplitDb;
        boolean z;
        Context context2;
        File databasePath3;
        boolean z2;
        SplitDBNewUser.Companion companion = SplitDBNewUser.a;
        IMSdkContext context3 = this.imSdkContext;
        companion.getClass();
        Intrinsics.checkNotNullParameter(context3, "context");
        MultiInstanceBaseForIMClient multiInstanceBaseForIMClient = (MultiInstanceBaseForIMClient) context3.LJIILJJIL(SplitDBNewUser.class);
        String str = "";
        boolean z3 = true;
        if (multiInstanceBaseForIMClient.imSdkContext.isPigeon()) {
            directUseState = DirectUseState.SINGLE;
        } else if (!multiInstanceBaseForIMClient.getBridge().enableNewUserSplitDbAB()) {
            SPUtils sPUtils = multiInstanceBaseForIMClient.getSPUtils();
            if (sPUtils.a.getBoolean(sPUtils.f4("split_db_new_user"), false)) {
                multiInstanceBaseForIMClient.logi("SplitDBNewUser disable to rollback");
                SPUtils sPUtils2 = multiInstanceBaseForIMClient.getSPUtils();
                sPUtils2.a.putBoolean(sPUtils2.f4("split_db_new_user"), false);
                multiInstanceBaseForIMClient.getIMPerfMonitor().P3("disable_to_rollback");
                directUseState = DirectUseState.ROLLBACK;
            } else {
                SPUtils sPUtils3 = multiInstanceBaseForIMClient.getSPUtils();
                if (sPUtils3.a.getBoolean(sPUtils3.f4("new_user_single_db"), false)) {
                    multiInstanceBaseForIMClient.logi("SplitDBNewUser disable to default");
                    SPUtils sPUtils4 = multiInstanceBaseForIMClient.getSPUtils();
                    sPUtils4.a.putBoolean(sPUtils4.f4("new_user_single_db"), false);
                    multiInstanceBaseForIMClient.getIMPerfMonitor().P3("disable_to_default");
                    directUseState = DirectUseState.DEFAULT;
                } else {
                    multiInstanceBaseForIMClient.logi("SplitDBNewUser not enable to default");
                    directUseState = DirectUseState.DEFAULT;
                }
            }
        } else {
            SPUtils sPUtils5 = multiInstanceBaseForIMClient.getSPUtils();
            if (sPUtils5.a.getBoolean(sPUtils5.f4("split_db_new_user"), false)) {
                multiInstanceBaseForIMClient.logi("SplitDBNewUser already split");
                directUseState = DirectUseState.SPLIT;
            } else {
                SPUtils sPUtils6 = multiInstanceBaseForIMClient.getSPUtils();
                if (sPUtils6.a.getBoolean(sPUtils6.f4("new_user_single_db"), false)) {
                    multiInstanceBaseForIMClient.logi("SplitDBNewUser already single");
                    directUseState = DirectUseState.SINGLE;
                } else {
                    try {
                        String oldDBNameMayEncrypted = multiInstanceBaseForIMClient.getIMDBHelper().getOldDBNameMayEncrypted();
                        if (oldDBNameMayEncrypted == null) {
                            oldDBNameMayEncrypted = "";
                        }
                        if (oldDBNameMayEncrypted.length() > 0 && (context = multiInstanceBaseForIMClient.getContext()) != null && (databasePath2 = context.getDatabasePath(oldDBNameMayEncrypted)) != null) {
                            zExists = databasePath2.exists();
                        } else {
                            zExists = false;
                        }
                        multiInstanceBaseForIMClient.logi("SplitDBNewUser oldDb: " + oldDBNameMayEncrypted + ", exists: " + zExists);
                        if (!zExists) {
                            String strE3 = multiInstanceBaseForIMClient.getIMDBManager().c.E3();
                            if (strE3.length() > 0) {
                                Context context4 = multiInstanceBaseForIMClient.getContext();
                                if (context4 != null && (databasePath = context4.getDatabasePath(strE3)) != null) {
                                    zExists = databasePath.exists();
                                } else {
                                    zExists = false;
                                }
                            }
                            multiInstanceBaseForIMClient.logi("SplitDBNewUser splitDB: " + strE3 + ", exists: " + zExists);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.mig1.SplitDBNewUser", "isNewInstallUser", "java/lang/Exception", ProfileManager.VERSION);
                        multiInstanceBaseForIMClient.loge("SplitDBNewUser isNewInstallUser error", e);
                    }
                    if (!zExists) {
                        if (multiInstanceBaseForIMClient.getBridge().matchNewUserSplitAB()) {
                            multiInstanceBaseForIMClient.logi("SplitDBNewUser use split");
                            SPUtils sPUtils7 = multiInstanceBaseForIMClient.getSPUtils();
                            sPUtils7.a.putBoolean(sPUtils7.f4("split_db_new_user"), true);
                            multiInstanceBaseForIMClient.getIMPerfMonitor().P3("split");
                            directUseState = DirectUseState.SPLIT;
                        } else if (multiInstanceBaseForIMClient.getBridge().matchNewUserSingleAB()) {
                            multiInstanceBaseForIMClient.logi("SplitDBNewUser use single");
                            multiInstanceBaseForIMClient.getIMPerfMonitor().P3("single");
                            SPUtils sPUtils8 = multiInstanceBaseForIMClient.getSPUtils();
                            sPUtils8.a.putBoolean(sPUtils8.f4("new_user_single_db"), true);
                            directUseState = DirectUseState.SINGLE;
                        } else {
                            multiInstanceBaseForIMClient.logi("SplitDBNewUser not match ab, to default");
                            directUseState = DirectUseState.DEFAULT;
                        }
                    } else {
                        multiInstanceBaseForIMClient.logi("SplitDBNewUser not new user, to default");
                        directUseState = DirectUseState.DEFAULT;
                    }
                }
            }
        }
        int i = C774670UKg.LIZ[directUseState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    try {
                        String oldDBNameMayEncrypted2 = getIMDBHelper().getOldDBNameMayEncrypted();
                        if (oldDBNameMayEncrypted2 == null) {
                            oldDBNameMayEncrypted2 = "";
                        }
                        if (B3() && getSPUtils().a4()) {
                            logi("SplitDBMigrate direct use split db!");
                            useSplitDb = new UseSplitDb(true, false);
                        } else if (!B3()) {
                            if (!C3() && !getSPUtils().a4()) {
                                SPUtils sPUtils9 = getSPUtils();
                                String strF4 = sPUtils9.f4("split_db_migrate_success_v2");
                                boolean z4 = sPUtils9.a.getBoolean(strF4, false);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("IMSDK_SPUtils isSplitDbMigrateSuccess splitDb key=");
                                sb.append(strF4);
                                sb.append(", value=");
                                sb.append(z4);
                                sPUtils9.logi(StringBuilderCache.release(sb));
                                if (z4) {
                                    logi("SplitDBMigrate split db migrated, need delete!");
                                    getIMClient().getBridge().getHostUtils().postTaskAfterBootFinish("SplitDBMigrateManager_delayDeleteSplitDb", new ALambdaS872S0100000_41(this, 71));
                                }
                            } else {
                                logi("SplitDBMigrate split db disabled, need rollback!");
                                if (!A3(oldDBNameMayEncrypted2)) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                J3(z2);
                            }
                            logi("SplitDBMigrate split db disabled, do not need migrate!");
                            useSplitDb = new UseSplitDb(false, false);
                        } else if (z3()) {
                            logi("SplitDBMigrate split db exists!");
                            if (C3()) {
                                logi("SplitDBMigrate migrate interrupted, try to resume!");
                                useSplitDb = new UseSplitDb(false, true);
                            } else {
                                logi("SplitDBMigrate migrate success, direct use split db!");
                                useSplitDb = new UseSplitDb(true, false);
                            }
                        } else if (A3(oldDBNameMayEncrypted2)) {
                            logi("SplitDBMigrate old db file exists, need migrate!");
                            if (oldDBNameMayEncrypted2.length() != 0 && (context2 = getIMClient().getContext()) != null && (databasePath3 = context2.getDatabasePath(oldDBNameMayEncrypted2)) != null && databasePath3.exists() && databasePath3.length() <= y3().LIZ() && databasePath3.getFreeSpace() >= databasePath3.length() * y3().LJ()) {
                                logi("SplitDBMigrate allow migrate!");
                                useSplitDb = new UseSplitDb(false, true);
                            } else {
                                logi("SplitDBMigrate disallow migrate!");
                                useSplitDb = new UseSplitDb(false, false);
                            }
                        } else {
                            logi("SplitDBMigrate old db not exists, direct use split db!");
                            I3(false);
                            useSplitDb = new UseSplitDb(true, false);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.mig1.spl7", "neeusespldb", "java/lang/Throwable", ProfileManager.VERSION);
                        loge("SplitDBMigrate needUseSplitDb", th);
                        useSplitDb = new UseSplitDb(false, false);
                    }
                    int iLIZLLL = y3().LIZLLL();
                    if (useSplitDb.LIZ && iLIZLLL > 0 && getSPUtils().H3() >= iLIZLLL) {
                        useSplitDb.LIZ = false;
                        useSplitDb.LIZIZ = false;
                        logi("SplitDBMigrate reach max error count, rollback");
                        getIMClient().getBridge().getHostUtils().postTaskAfterBootFinish("SplitDBMigrateManager_checkRollbackWithErrorCount", new ALambdaS872S0100000_41(this, 70));
                        String oldDBNameMayEncrypted3 = getIMDBHelper().getOldDBNameMayEncrypted();
                        if (oldDBNameMayEncrypted3 != null) {
                            str = oldDBNameMayEncrypted3;
                        }
                        J3(!A3(str));
                    }
                    if (useSplitDb.LIZIZ) {
                        SPUtils sPUtils10 = getSPUtils();
                        if (sPUtils10.a.getInt(sPUtils10.f4("split_db_migrate_times_v2"), 0) >= y3().LIZJ()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        SPUtils sPUtils11 = getSPUtils();
                        if (jCurrentTimeMillis - sPUtils11.a.getLong(sPUtils11.f4("split_db_migrate_time_v2"), 0L) >= 86400000) {
                            z3 = false;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SplitDBMigrate isMigrateTimesLimit: ");
                        sb2.append(z);
                        sb2.append(", isMigrateIntervalLimit: ");
                        sb2.append(z3);
                        logi(StringBuilderCache.release(sb2));
                        if (z || z3) {
                            useSplitDb.LIZIZ = false;
                        }
                    }
                    boolean z5 = useSplitDb.LIZ;
                    boolean z6 = useSplitDb.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("SplitDBMigrate isUseSplitDb: ");
                    sb3.append(z5);
                    sb3.append(", isNeedMigrate: ");
                    sb3.append(z6);
                    logi(StringBuilderCache.release(sb3));
                    getIMClient().getBridge().getHostUtils().postTaskAfterBootFinish("SplitDBMigrateManager_useSplitDb", new ALambdaS152S0110000_41(z5, this, 0));
                    return useSplitDb;
                }
                logi("SplitDBMigrate rollback new user split");
                J3(true);
                return new UseSplitDb(false, false);
            }
            logi("SplitDBMigrate new user split");
            return new UseSplitDb(true, false);
        }
        logi("SplitDBMigrate new user single");
        return new UseSplitDb(false, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDBMigrateManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final boolean A3(String str) {
        Context context;
        File databasePath;
        if (str.length() == 0 || (context = getIMClient().getContext()) == null || (databasePath = context.getDatabasePath(str)) == null) {
            return false;
        }
        return databasePath.exists();
    }

    public final void J3(final boolean z) {
        getSPUtils().V4(false);
        getSPUtils().j3();
        getIMPerfMonitor().W3("rollbackStart");
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.db.splitdb.migrate.SplitDBMigrateManager$rollback$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getIMClient().logout("SplitDBMigrateManager_rollback");
                if (z) {
                    this.a.getSPUtils().i3(null);
                }
                this.a.getIMClient().login("SplitDBMigrateManager_rollback", IMEnum.LoginSdkSource.INTERNAL);
            }
        });
        getIMClient().getBridge().getHostUtils().postTaskAfterBootFinish("SplitDBMigrateManager_delayDeleteSplitDb", new ALambdaS872S0100000_41(this, 71));
    }

    public final void L3(MigrateMetrics migrateMetrics) {
        if (migrateMetrics == null) {
            SPUtils sPUtils = getSPUtils();
            sPUtils.a.putString(sPUtils.f4("split_db_migrate_metrics_v2"), "");
        } else {
            SPUtils sPUtils2 = getSPUtils();
            sPUtils2.a.putString(sPUtils2.f4("split_db_migrate_metrics_v2"), getCommonUtil().p3(migrateMetrics));
        }
    }

    public final void M3(MigrateProgress migrateProgress) {
        if (migrateProgress == null) {
            SPUtils sPUtils = getSPUtils();
            sPUtils.a.putString(sPUtils.f4("split_db_migrate_progress_v2"), "");
            return;
        }
        String strP3 = getCommonUtil().p3(migrateProgress);
        Intrinsics.checkNotNullExpressionValue(strP3, "toJson(...)");
        SPUtils sPUtils2 = getSPUtils();
        sPUtils2.a.putString(sPUtils2.f4("split_db_migrate_progress_v2"), strP3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplitDBMigrate updateMigrateProcess ");
        sb.append(migrateProgress);
        logi(StringBuilderCache.release(sb));
    }

    public final void x3(String str) {
        try {
            IMConvDBHelper iMConvDBHelper = getIMDBManager().c;
            iMConvDBHelper.close();
            String strE3 = iMConvDBHelper.E3();
            if (A3(strE3)) {
                w3(strE3, str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.mig1.spl7", "delspldbfiifexi2", "java/lang/Throwable", ProfileManager.VERSION);
            loge("SplitDBMigrate delete_split_conv_db_fail", th);
        }
        try {
            IMInfoDBHelper iMInfoDBHelper = getIMDBManager().d;
            iMInfoDBHelper.close();
            String strE32 = iMInfoDBHelper.E3();
            if (A3(strE32)) {
                w3(strE32, str);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.i.co.in.db.sp.mig1.spl7", "delspldbfiifexi2", "java/lang/Throwable", ProfileManager.VERSION);
            loge("SplitDBMigrate delete_split_info_db_fail", th2);
        }
        int i = 0;
        for (Object obj : getIMDBManager().k3()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            BaseIMDBHelper baseIMDBHelper = (BaseIMDBHelper) obj;
            try {
                baseIMDBHelper.close();
                String strE33 = baseIMDBHelper.E3();
                if (A3(strE33)) {
                    w3(strE33, str);
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.i.co.in.db.sp.mig1.spl7", "delspldbfiifexi2", "java/lang/Throwable", ProfileManager.VERSION);
                loge("SplitDBMigrate deleteDbFileIfExists", th3);
                IMMonitor.LIZLLL(this.imSdkContext, th3);
            }
            i = i2;
        }
    }

    public final void I3(boolean z) {
        boolean z2;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        getSPUtils().P4(false);
        getSPUtils().Q4(true);
        SPUtils sPUtils = getSPUtils();
        sPUtils.a.putInt(sPUtils.f4("split_db_migrate_times_v2"), 0);
        SPUtils sPUtils2 = getSPUtils();
        sPUtils2.a.putInt(sPUtils2.f4("split_db_migrate_resume_times_v2"), 0);
        SPUtils sPUtils3 = getSPUtils();
        sPUtils3.a.putLong(sPUtils3.f4("split_db_migrate_time_v2"), 0L);
        M3(null);
        L3(null);
        getSPUtils().j3();
        if (z) {
            final MigrateStateReporter migrateStateReporter = (MigrateStateReporter) getInstance(MigrateStateReporter.class);
            migrateStateReporter.getClass();
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List<String> list = (List) migrateStateReporter.executeReadBlock("onSplitMigrateSuccess_getAllConversation", DbType.CONV, DbExePriority.NORMAL, CollectionsKt__CollectionsKt.emptyList(), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.migrate.MigrateStateReporter$onMigrateSuccess$splitConversationIds$1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        return ((SplitDbIMConversationDao) migrateStateReporter.c.getValue()).getAllConversationId();
                    }
                });
                Intrinsics.checkNotNull(list);
                for (final String str : list) {
                    linkedHashMap.put(str, migrateStateReporter.executeReadBlock("onSplitMigrateSuccess_getAllMsg", DbType.MSG, DbExePriority.NORMAL, 0, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.migrate.MigrateStateReporter$onMigrateSuccess$1$1
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            MultiInstanceBaseObject multiInstanceBaseObject = (MultiInstanceBaseObject) migrateStateReporter.d.getValue();
                            String conversationId = str;
                            multiInstanceBaseObject.getClass();
                            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            ICursor iCursorH3 = null;
                            int count = 0;
                            try {
                                String strC3 = multiInstanceBaseObject.getIMMessageDBProxy().C3(conversationId);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("SELECT COUNT(*) FROM ");
                                sb.append(strC3);
                                sb.append(" WHERE ");
                                sb.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                                sb.append(" =?");
                                iCursorH3 = multiInstanceBaseObject.getIMMessageDBProxy().H3(conversationId, StringBuilderCache.release(sb), new String[]{conversationId});
                                if (iCursorH3 != null) {
                                    if (iCursorH3.moveToFirst()) {
                                        count = iCursorH3.getInt(0);
                                    } else {
                                        count = iCursorH3.getCount();
                                    }
                                }
                                multiInstanceBaseObject.getReportManager().reportDBCost("SplitDbIMMsgDao.getAllMsgCountByConversation(String)", jCurrentTimeMillis);
                            } finally {
                                try {
                                    multiInstanceBaseObject.getIMMessageDBProxy().close(iCursorH3);
                                    return Integer.valueOf(count);
                                } catch (Throwable th) {
                                }
                            }
                            multiInstanceBaseObject.getIMMessageDBProxy().close(iCursorH3);
                            return Integer.valueOf(count);
                        }
                    }));
                }
                Set setSubtract = CollectionsKt___CollectionsKt.subtract(((LinkedHashMap) migrateStateReporter.e).keySet(), linkedHashMap.keySet());
                final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (final String str2 : ((LinkedHashMap) migrateStateReporter.e).keySet()) {
                    Integer num = (Integer) ((LinkedHashMap) migrateStateReporter.e).get(str2);
                    if (num != null) {
                        iIntValue3 = num.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    Integer num2 = (Integer) linkedHashMap.get(str2);
                    if (num2 != null) {
                        iIntValue4 = num2.intValue();
                    } else {
                        iIntValue4 = 0;
                    }
                    if (iIntValue3 > iIntValue4) {
                        Integer num3 = (Integer) migrateStateReporter.executeReadBlock("onSplitMigrateSuccess_getAllMsgCount", DbType.SINGLE, DbExePriority.NORMAL, 0, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.migrate.MigrateStateReporter$onMigrateSuccess$2$oldMsgCount$1
                            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                            public final Object LJLJLLL() {
                                return Integer.valueOf(((IMMsgDao) migrateStateReporter.b.getValue()).L3(str2));
                            }
                        });
                        if (num3 != null && num3.intValue() == 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("SplitDBMigrateState ");
                            sb.append(str2);
                            sb.append(" oldMsg is 0");
                            migrateStateReporter.logi(StringBuilderCache.release(sb));
                        } else {
                            linkedHashMap2.put(str2, Integer.valueOf(iIntValue3 - iIntValue4));
                        }
                    }
                }
                int size = setSubtract.size();
                Iterator it = linkedHashMap2.keySet().iterator();
                int i = 0;
                while (it.hasNext()) {
                    Integer num4 = (Integer) linkedHashMap2.get((String) it.next());
                    if (num4 != null) {
                        iIntValue2 = num4.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    i += iIntValue2;
                }
                if (size <= 0 && i <= 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                Iterator it2 = ((LinkedHashMap) migrateStateReporter.e).keySet().iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Integer num5 = (Integer) ((LinkedHashMap) migrateStateReporter.e).get((String) it2.next());
                    if (num5 != null) {
                        iIntValue = num5.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    i2 += iIntValue;
                }
                int size2 = migrateStateReporter.e.size();
                long jI3 = migrateStateReporter.getSPUtils().I3(true);
                SPUtils sPUtils4 = migrateStateReporter.getSPUtils();
                String string = sPUtils4.a.getString(sPUtils4.i4(1, "recent_conv_range", true), "");
                migrateStateReporter.getIMPerfMonitor().X3(z2, size2, i2, size, i, migrateStateReporter.f, jI3, migrateStateReporter.g, string);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SplitDBMigrateState onMigrateSuccess hasLeak:");
                sb2.append(z2);
                sb2.append(", conversations:");
                sb2.append(size2);
                sb2.append(", messages:");
                sb2.append(i2);
                sb2.append(" leak_conversations:");
                sb2.append(size);
                sb2.append(", leak_messages:");
                sb2.append(i);
                sb2.append(", recent_version:");
                sb2.append(migrateStateReporter.f);
                sb2.append(", recent_version_split:");
                sb2.append(jI3);
                sb2.append(", link_range:");
                sb2.append(migrateStateReporter.g);
                sb2.append(", link_range_split:");
                sb2.append(string);
                migrateStateReporter.logi(StringBuilderCache.release(sb2));
                if (size > 0) {
                    migrateStateReporter.g3("leak conversations", setSubtract, AFLambdaS397S0000000_39.get$arr$(BuildConfig.VERSION_CODE));
                }
                if (i > 0) {
                    migrateStateReporter.g3("leak messages", linkedHashMap2.keySet(), new Function1<String, String>() { // from class: com.bytedance.im.core.internal.db.splitdb.migrate.MigrateStateReporter$onMigrateSuccess$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ String invoke(String str3) {
                            String it3 = str3;
                            Intrinsics.checkNotNullParameter(it3, "it");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(it3);
                            sb3.append('(');
                            sb3.append(linkedHashMap2.get(it3));
                            sb3.append(')');
                            return StringBuilderCache.release(sb3);
                        }
                    });
                }
                if (z2) {
                    IMSdkContext context = migrateStateReporter.imSdkContext;
                    Intrinsics.checkNotNullParameter(context, "context");
                    ABSettingsManager.LIZ.getClass();
                    if (ABSettingsManager.LIZIZ(context, "im_sdk_split_migrate_opt", 0, false) == 1) {
                        migrateStateReporter.getSPUtils().k3(true);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.mig1.mig2", "omig1su", "java/lang/Exception", ProfileManager.VERSION);
                migrateStateReporter.loge("SplitDBMigrateState onMigrateSuccess", e);
            }
        }
    }

    public static final class UseSplitDb {
        public boolean LIZ;
        public boolean LIZIZ;

        public UseSplitDb(boolean z, boolean z2) {
            this.LIZ = z;
            this.LIZIZ = z2;
        }
    }

    public final boolean D3(MigrateProgress migrateProgress, MigrateMetrics migrateMetrics) {
        boolean zG3;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (!migrateProgress.isConvDbMigrateFinish()) {
            ISQLiteDatabase iSQLiteDatabaseLLJLLL = getIMDBManager().c.LLJLLL(true);
            if (iSQLiteDatabaseLLJLLL != null) {
                final IMConvDBMigrateTask iMConvDBMigrateTask = new IMConvDBMigrateTask(this.imSdkContext, iSQLiteDatabaseLLJLLL);
                zG3 = iMConvDBMigrateTask.g3(new Function0<Unit>() { // from class: com.bytedance.im.core.internal.db.splitdb.migrate.IMConvDBMigrateTask$startMigrate$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        IMConvDBMigrateTask iMConvDBMigrateTask2 = iMConvDBMigrateTask;
                        ISQLiteDatabase iSQLiteDatabase = iMConvDBMigrateTask2.a;
                        iMConvDBMigrateTask2.getClass();
                        LinkedHashMap<String, String> linkedHashMap = IMConvDBMigrateTask.e;
                        Set<String> setKeySet = linkedHashMap.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                        List<String> list = CollectionsKt___CollectionsKt.toList(setKeySet);
                        Collection<String> collectionValues = linkedHashMap.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        iSQLiteDatabase.execSQL(iMConvDBMigrateTask2.j3("conversation_list", "conversation_list", list, CollectionsKt___CollectionsKt.toList(collectionValues)));
                        IMConvDBMigrateTask iMConvDBMigrateTask3 = iMConvDBMigrateTask;
                        ISQLiteDatabase iSQLiteDatabase2 = iMConvDBMigrateTask3.a;
                        iMConvDBMigrateTask3.getClass();
                        LinkedHashMap<String, String> linkedHashMap2 = IMConvDBMigrateTask.f;
                        Set<String> setKeySet2 = linkedHashMap2.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
                        List<String> list2 = CollectionsKt___CollectionsKt.toList(setKeySet2);
                        Collection<String> collectionValues2 = linkedHashMap2.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                        iSQLiteDatabase2.execSQL(iMConvDBMigrateTask3.j3("conversation_core", "conversation_core", list2, CollectionsKt___CollectionsKt.toList(collectionValues2)));
                        IMConvDBMigrateTask iMConvDBMigrateTask4 = iMConvDBMigrateTask;
                        ISQLiteDatabase iSQLiteDatabase3 = iMConvDBMigrateTask4.a;
                        iMConvDBMigrateTask4.getClass();
                        LinkedHashMap<String, String> linkedHashMap3 = IMConvDBMigrateTask.g;
                        Set<String> setKeySet3 = linkedHashMap3.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet3, "<get-keys>(...)");
                        List<String> list3 = CollectionsKt___CollectionsKt.toList(setKeySet3);
                        Collection<String> collectionValues3 = linkedHashMap3.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
                        iSQLiteDatabase3.execSQL(iMConvDBMigrateTask4.j3("conversation_setting", "conversation_setting", list3, CollectionsKt___CollectionsKt.toList(collectionValues3)));
                        IMConvDBMigrateTask iMConvDBMigrateTask5 = iMConvDBMigrateTask;
                        ISQLiteDatabase iSQLiteDatabase4 = iMConvDBMigrateTask5.a;
                        iMConvDBMigrateTask5.getClass();
                        LinkedHashMap<String, String> linkedHashMap4 = IMConvDBMigrateTask.h;
                        Set<String> setKeySet4 = linkedHashMap4.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet4, "<get-keys>(...)");
                        List<String> list4 = CollectionsKt___CollectionsKt.toList(setKeySet4);
                        Collection<String> collectionValues4 = linkedHashMap4.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues4, "<get-values>(...)");
                        iSQLiteDatabase4.execSQL(iMConvDBMigrateTask5.j3("conversation_kv", "conversation_kv", list4, CollectionsKt___CollectionsKt.toList(collectionValues4)));
                        IMConvDBMigrateTask iMConvDBMigrateTask6 = iMConvDBMigrateTask;
                        ISQLiteDatabase iSQLiteDatabase5 = iMConvDBMigrateTask6.a;
                        iMConvDBMigrateTask6.getClass();
                        LinkedHashMap<String, String> linkedHashMap5 = IMConvDBMigrateTask.i;
                        Set<String> setKeySet5 = linkedHashMap5.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet5, "<get-keys>(...)");
                        List<String> list5 = CollectionsKt___CollectionsKt.toList(setKeySet5);
                        Collection<String> collectionValues5 = linkedHashMap5.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues5, "<get-values>(...)");
                        iSQLiteDatabase5.execSQL(iMConvDBMigrateTask6.j3("participant", "participant", list5, CollectionsKt___CollectionsKt.toList(collectionValues5)));
                        IMConvDBMigrateTask iMConvDBMigrateTask7 = iMConvDBMigrateTask;
                        ISQLiteDatabase iSQLiteDatabase6 = iMConvDBMigrateTask7.a;
                        iMConvDBMigrateTask7.getClass();
                        LinkedHashMap<String, String> linkedHashMap6 = IMConvDBMigrateTask.j;
                        Set<String> setKeySet6 = linkedHashMap6.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet6, "<get-keys>(...)");
                        List<String> list6 = CollectionsKt___CollectionsKt.toList(setKeySet6);
                        Collection<String> collectionValues6 = linkedHashMap6.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues6, "<get-values>(...)");
                        iSQLiteDatabase6.execSQL(iMConvDBMigrateTask7.j3("participant_read", "participant_read", list6, CollectionsKt___CollectionsKt.toList(collectionValues6)));
                        return Unit.INSTANCE;
                    }
                });
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                migrateMetrics.setMigrateConvCost(jCurrentTimeMillis);
                L3(migrateMetrics);
                migrateProgress.setConvDbMigrateFinish(zG3);
                M3(migrateProgress);
            } else {
                zG3 = false;
                jCurrentTimeMillis = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SplitDBMigrate migrate conversation: ");
            sb.append(zG3);
            sb.append(", cost: ");
            sb.append(jCurrentTimeMillis);
            sb.append("ms");
            logi(StringBuilderCache.release(sb));
            return zG3;
        }
        logi("SplitDBMigrate conversation already migrate");
        return true;
    }

    public final boolean E3(MigrateProgress migrateProgress, MigrateMetrics migrateMetrics) {
        long jCurrentTimeMillis;
        boolean z;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (!migrateProgress.isInfoDbMigrateFinish()) {
            ISQLiteDatabase iSQLiteDatabaseLLJLLL = getIMDBManager().d.LLJLLL(true);
            if (iSQLiteDatabaseLLJLLL != null) {
                final IMInfoDBMigrateTask iMInfoDBMigrateTask = new IMInfoDBMigrateTask(this.imSdkContext, iSQLiteDatabaseLLJLLL);
                boolean zG3 = iMInfoDBMigrateTask.g3(new Function0<Unit>() { // from class: com.bytedance.im.core.internal.db.splitdb.migrate.IMInfoDBMigrateTask$startMigrate$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        IMInfoDBMigrateTask iMInfoDBMigrateTask2 = iMInfoDBMigrateTask;
                        ISQLiteDatabase iSQLiteDatabase = iMInfoDBMigrateTask2.a;
                        iMInfoDBMigrateTask2.getClass();
                        LinkedHashMap<String, String> linkedHashMap = IMInfoDBMigrateTask.e;
                        Set<String> setKeySet = linkedHashMap.keySet();
                        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                        List<String> list = CollectionsKt___CollectionsKt.toList(setKeySet);
                        Collection<String> collectionValues = linkedHashMap.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        iSQLiteDatabase.execSQL(iMInfoDBMigrateTask2.j3("share_merge_msg", "share_merge_msg", list, CollectionsKt___CollectionsKt.toList(collectionValues)));
                        return Unit.INSTANCE;
                    }
                });
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                migrateMetrics.setMigrateInfoCost(jCurrentTimeMillis);
                L3(migrateMetrics);
                migrateProgress.setInfoDbMigrateFinish(true);
                M3(migrateProgress);
                z = zG3;
            } else {
                jCurrentTimeMillis = 0;
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SplitDBMigrate migrate info: ");
            sb.append(z);
            sb.append(", cost: ");
            sb.append(jCurrentTimeMillis);
            sb.append("ms");
            logi(StringBuilderCache.release(sb));
            return z;
        }
        logi("SplitDBMigrate info already migrate");
        return true;
    }

    public final void w3(String str, String str2) {
        File databasePath;
        logi(O.C("SplitDBMigrate deleteDatabase splitDb dbName=", str, ", from=", str2));
        getIMPerfMonitor().y3(str, str2);
        Context context = getIMClient().getContext();
        if (context != null) {
            context.deleteDatabase(str);
        }
        try {
            Context context2 = getIMClient().getContext();
            if (context2 != null && (databasePath = context2.getDatabasePath(str)) != null) {
                new StringBuilder();
                File file = new File(O.C(databasePath.getPath(), "-mbak"));
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.mig1.spl7", "deldat", "java/lang/Exception", ProfileManager.VERSION);
            loge("SplitDBMigrate delete master file error", e);
        }
    }

    public final void F3(MigrateProgress migrateProgress, MigrateMetrics migrateMetrics) {
        boolean z;
        boolean zD3;
        boolean zG3;
        boolean zE3;
        String str = ProfileManager.VERSION;
        ThreadLocal<Boolean> threadLocal = DbTask.l;
        Boolean bool = Boolean.TRUE;
        threadLocal.set(bool);
        DbTask.f7856m.set(bool);
        try {
            getIMDBHelper().getDatabase();
            try {
                zD3 = D3(migrateProgress, migrateMetrics);
                try {
                    if (migrateProgress.isConvDbMigrateFinish()) {
                        zG3 = G3(migrateProgress, migrateMetrics);
                    } else {
                        migrateMetrics.setErrorMsg("migrateMsgInner conv db not migrate finish");
                        zG3 = false;
                    }
                    try {
                        if (migrateProgress.isMsgDbMigrateFinish()) {
                            zE3 = E3(migrateProgress, migrateMetrics);
                        } else {
                            migrateMetrics.setErrorMsg("migrateInfoInner msg db not migrate finish");
                            zE3 = false;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.mig1.spl7", "domig1", "java/lang/Exception", ProfileManager.VERSION);
                        migrateMetrics.setErrorMsg(O.C("migrateInfoInner ", e.getMessage()));
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.i.co.in.db.sp.mig1.spl7", "domig1", "java/lang/Exception", ProfileManager.VERSION);
                    migrateMetrics.setErrorMsg(O.C("migrateMsgInner ", e2.getMessage()));
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.i.co.in.db.sp.mig1.spl7", "domig1", "java/lang/Exception", ProfileManager.VERSION);
                migrateMetrics.setErrorMsg(O.C("migrateConvInner ", e3.getMessage()));
            }
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.i.co.in.db.sp.mig1.spl7", "domig1", "java/lang/Exception", ProfileManager.VERSION);
            migrateMetrics.setErrorMsg(O.C("getOldDB ", e4.getMessage()));
        }
        if (zD3 && zE3 && zG3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            List<BaseIMDBHelper> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(getIMDBManager().c, getIMDBManager().d);
            listMutableListOf.addAll(getIMDBManager().k3());
            for (BaseIMDBHelper baseIMDBHelper : listMutableListOf) {
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.mig1.spl7", "mig1inn", "java/lang/Throwable", ProfileManager.VERSION);
                    new StringBuilder();
                    migrateMetrics.setErrorMsg(O.C(baseIMDBHelper.E3(), " checkIntegrity ", th.getMessage()));
                }
                if (!baseIMDBHelper.x3()) {
                    new StringBuilder();
                    migrateMetrics.setErrorMsg(O.C(baseIMDBHelper.E3(), " checkIntegrity failed"));
                    z = false;
                    break;
                }
            }
        }
        DbTask.l.remove();
        DbTask.Companion.LIZ();
        migrateMetrics.setSuccess(z);
        if (z) {
            logi("SplitDBMigrate migrate success!");
            I3(true);
            getIMPerfMonitor().W3("migrateSuccess");
        } else {
            loge(O.C("SplitDBMigrate migrate failed! ", migrateMetrics.getErrorMsg()));
            x3("split_db_migrate_failed");
            String errorMsg = migrateMetrics.getErrorMsg();
            getSPUtils().P4(false);
            getSPUtils().Q4(false);
            SPUtils sPUtils = getSPUtils();
            sPUtils.a.putInt(sPUtils.f4("split_db_migrate_resume_times_v2"), 0);
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(getIMPerfMonitor().imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_split_migrate_state";
            teaEventMonitorBuilder.LIZ("migrateFailed", "stage");
            if (errorMsg != null) {
                teaEventMonitorBuilder.LIZ(errorMsg, "error_msg");
            }
            teaEventMonitorBuilder.LJFF();
            M3(null);
            L3(null);
        }
        if (migrateMetrics.isSuccess()) {
            str = "0";
        }
        String errorMsg2 = migrateMetrics.getErrorMsg();
        if (errorMsg2 == null) {
            errorMsg2 = "";
        }
        long migrateConvCost = migrateMetrics.getMigrateConvCost() + migrateMetrics.getMigrateInfoCost() + migrateMetrics.getMigrateMsgCost() + migrateMetrics.getMigrateFtsCost();
        long jCurrentTimeMillis = System.currentTimeMillis() - migrateMetrics.getMigrateStartTime();
        SPUtils sPUtils2 = getSPUtils();
        SPUtils sPUtils3 = getSPUtils();
        getIMPerfMonitor().D3("im_sdk_split_db_migrate", str, true, true, errorMsg2, true, MapsKt__MapsKt.mapOf(TuplesKt.to("migrate_conv_cost", String.valueOf(migrateMetrics.getMigrateConvCost())), TuplesKt.to("migrate_info_cost", String.valueOf(migrateMetrics.getMigrateInfoCost())), TuplesKt.to("migrate_msg_cost", String.valueOf(migrateMetrics.getMigrateMsgCost())), TuplesKt.to("migrate_fts_cost", String.valueOf(migrateMetrics.getMigrateFtsCost())), TuplesKt.to("total_cost", String.valueOf(migrateConvCost)), TuplesKt.to("real_cost", String.valueOf(jCurrentTimeMillis)), TuplesKt.to("resume_count", String.valueOf(sPUtils2.a.getInt(sPUtils2.f4("split_db_migrate_resume_times_v2"), 0))), TuplesKt.to("retry_count", String.valueOf(sPUtils3.a.getInt(sPUtils3.f4("split_db_migrate_times_v2"), 0)))));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:16|(3:84|18|88)(1:87)|86|81|14) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ee, code lost:
    
        r13 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00f6, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r13, "c.b.i.co.in.db.sp.da.spl1", "gneemig1con3idli", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r11.loge("getConversationIdList", r13);
        com.bytedance.im.core.metric.IMMonitor.LIZLLL(r11.imSdkContext, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x02c3, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02c4, code lost:
    
        r11.h3().close((com.bytedance.im.core.db.wrapper.ICursor) null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x02cc, code lost:
    
        throw r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0047, code lost:
    
        r19.setMigrateMsgDbConversationIdGroup(r12);
        r19.setMsgDbMigrateFinish(false);
        r19.setMsgDbMigratePageFinish(false);
        r19.setCurrentMsgDbMigrateRowId(r19.getNextMsgDbMigrateRowId());
        r19.setNextMsgDbMigrateRowId(r2);
        r19.setMsgDbMigrateHasMore(r10);
        M3(r19);
        r2 = H3(r19, r20);
        r16 = 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0049 A[PHI: r2 r16
      0x0049: PHI (r2v2 boolean) = (r2v0 boolean), (r2v24 boolean) binds: [B:69:0x02c0, B:7:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x0049: PHI (r16v1 int) = (r16v0 int), (r16v5 int) binds: [B:69:0x02c0, B:7:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.bytedance.im.core.internal.db.splitdb.migrate.MigrateProgress] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean G3(com.bytedance.im.core.internal.db.splitdb.migrate.MigrateProgress r19, com.bytedance.im.core.internal.db.splitdb.migrate.MigrateMetrics r20) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.migrate.SplitDBMigrateManager.G3(com.bytedance.im.core.internal.db.splitdb.migrate.MigrateProgress, com.bytedance.im.core.internal.db.splitdb.migrate.MigrateMetrics):boolean");
    }

    public final boolean H3(MigrateProgress migrateProgress, MigrateMetrics migrateMetrics) {
        long jLongValue;
        ISQLiteDatabase iSQLiteDatabaseLLJLLL;
        Long l;
        Map<Integer, Map<Integer, List<List<String>>>> migrateMsgDbConversationIdGroup = migrateProgress.getMigrateMsgDbConversationIdGroup();
        if (migrateMsgDbConversationIdGroup == null) {
            migrateMsgDbConversationIdGroup = new LinkedHashMap<>();
        }
        boolean z = true;
        long jCurrentTimeMillis = 0;
        boolean z2 = true;
        for (Map.Entry<Integer, Map<Integer, List<List<String>>>> entry : migrateMsgDbConversationIdGroup.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SplitDBMigrate migrateMsgWithConvGroup start db:");
            sb.append(iIntValue);
            logi(StringBuilderCache.release(sb));
            Map<Integer, Long> msgDbMigrateCursorMap = migrateProgress.getMsgDbMigrateCursorMap();
            if (msgDbMigrateCursorMap != null && (l = msgDbMigrateCursorMap.get(Integer.valueOf(iIntValue))) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = Long.MAX_VALUE;
            }
            if (jLongValue != Long.MAX_VALUE && jLongValue <= migrateProgress.getCurrentMsgDbMigrateRowId()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SplitDBMigrate msgDb ");
                sb2.append(iIntValue);
                sb2.append(" is ");
                sb2.append(jLongValue);
                sb2.append(", current is ");
                sb2.append(migrateProgress.getCurrentMsgDbMigrateRowId());
                sb2.append(", continue");
                logi(StringBuilderCache.release(sb2));
            } else {
                IMMessageDBHelper iMMessageDBHelperL3 = getIMDBManager().l3(iIntValue);
                if (iMMessageDBHelperL3 != null && (iSQLiteDatabaseLLJLLL = iMMessageDBHelperL3.LLJLLL(z)) != null) {
                    Iterator<Map.Entry<Integer, List<List<String>>>> it = entry.getValue().entrySet().iterator();
                    boolean z3 = true;
                    while (it.hasNext()) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        Map.Entry<Integer, List<List<String>>> next = it.next();
                        int iIntValue2 = next.getKey().intValue();
                        IMMessageDBHelper.h.getClass();
                        String strLIZ = IMMessageDBHelper.Companion.LIZ(iIntValue, iIntValue2);
                        Iterator<T> it2 = next.getValue().iterator();
                        boolean z4 = true;
                        while (it2.hasNext()) {
                            List list = (List) it2.next();
                            if (!list.isEmpty()) {
                                final IMMsgDBMigrateTask iMMsgDBMigrateTask = new IMMsgDBMigrateTask(this.imSdkContext, list, strLIZ, iSQLiteDatabaseLLJLLL);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("SplitDBMigrate startMigrate msg ");
                                sb3.append(iMMsgDBMigrateTask.f);
                                sb3.append(" conversations:");
                                sb3.append(iMMsgDBMigrateTask.e.size());
                                iMMsgDBMigrateTask.logi(StringBuilderCache.release(sb3));
                                boolean zG3 = iMMsgDBMigrateTask.g3(new Function0<Unit>() { // from class: com.bytedance.im.core.internal.db.splitdb.migrate.IMMsgDBMigrateTask$startMigrate$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        IMMsgDBMigrateTask iMMsgDBMigrateTask2 = iMMsgDBMigrateTask;
                                        ISQLiteDatabase iSQLiteDatabase = iMMsgDBMigrateTask2.a;
                                        String str = iMMsgDBMigrateTask2.f;
                                        List<String> list2 = iMMsgDBMigrateTask2.e;
                                        iMMsgDBMigrateTask2.getClass();
                                        LinkedHashMap<String, String> linkedHashMap = IMMsgDBMigrateTask.h;
                                        Set<String> setKeySet = linkedHashMap.keySet();
                                        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                                        List list3 = CollectionsKt___CollectionsKt.toList(setKeySet);
                                        Collection<String> collectionValues = linkedHashMap.values();
                                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                                        List list4 = CollectionsKt___CollectionsKt.toList(collectionValues);
                                        StringBuilder sb4 = new StringBuilder();
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("INSERT OR IGNORE INTO ");
                                        sb5.append(str);
                                        char c = '(';
                                        sb5.append('(');
                                        sb4.append(StringBuilderCache.release(sb5));
                                        sb4.append(iMMsgDBMigrateTask2.getCommonUtil().LLLLIIL(list4, Constants.ACCEPT_TIME_SEPARATOR_SP));
                                        sb4.append(") SELECT ");
                                        sb4.append(iMMsgDBMigrateTask2.getCommonUtil().LLLLIIL(list3, Constants.ACCEPT_TIME_SEPARATOR_SP));
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append(" FROM ");
                                        sb6.append(iMMsgDBMigrateTask2.d);
                                        sb6.append('.');
                                        sb6.append("msg");
                                        sb4.append(StringBuilderCache.release(sb6));
                                        sb4.append(" WHERE ");
                                        int i = 0;
                                        for (Object obj : list2) {
                                            int i2 = i + 1;
                                            if (i < 0) {
                                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                            }
                                            StringBuilder sb7 = StringBuilderCache.get();
                                            sb7.append(c);
                                            sb7.append(IMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                                            sb7.append("='");
                                            sb7.append((String) obj);
                                            sb7.append("')");
                                            sb4.append(StringBuilderCache.release(sb7));
                                            if (i < list2.size() - 1) {
                                                sb4.append(" OR ");
                                            }
                                            i = i2;
                                            c = '(';
                                        }
                                        String string = sb4.toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        iSQLiteDatabase.execSQL(string);
                                        IMMsgDBMigrateTask iMMsgDBMigrateTask3 = iMMsgDBMigrateTask;
                                        ISQLiteDatabase iSQLiteDatabase2 = iMMsgDBMigrateTask3.a;
                                        List<String> list5 = iMMsgDBMigrateTask3.e;
                                        iMMsgDBMigrateTask3.getClass();
                                        LinkedHashMap<String, String> linkedHashMap2 = IMMsgDBMigrateTask.k;
                                        Set<String> setKeySet2 = linkedHashMap2.keySet();
                                        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
                                        List list6 = CollectionsKt___CollectionsKt.toList(setKeySet2);
                                        Collection<String> collectionValues2 = linkedHashMap2.values();
                                        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                                        List list7 = CollectionsKt___CollectionsKt.toList(collectionValues2);
                                        StringBuilder sb8 = new StringBuilder();
                                        StringBuilder sb9 = StringBuilderCache.get();
                                        sb9.append("INSERT OR IGNORE INTO ");
                                        sb9.append("attachment");
                                        sb9.append('(');
                                        sb8.append(StringBuilderCache.release(sb9));
                                        sb8.append(iMMsgDBMigrateTask3.getCommonUtil().LLLLIIL(list7, Constants.ACCEPT_TIME_SEPARATOR_SP));
                                        sb8.append(") SELECT ");
                                        sb8.append(iMMsgDBMigrateTask3.getCommonUtil().LLLLIIL(list6, Constants.ACCEPT_TIME_SEPARATOR_SP));
                                        StringBuilder sb10 = StringBuilderCache.get();
                                        sb10.append(" FROM ");
                                        sb10.append(iMMsgDBMigrateTask3.d);
                                        sb10.append('.');
                                        sb10.append("attchment");
                                        sb10.append(" LEFT JOIN ");
                                        sb10.append(iMMsgDBMigrateTask3.d);
                                        sb10.append('.');
                                        sb10.append("msg");
                                        sb8.append(StringBuilderCache.release(sb10));
                                        StringBuilder sb11 = StringBuilderCache.get();
                                        sb11.append(" WHERE ");
                                        sb11.append(iMMsgDBMigrateTask3.d);
                                        sb11.append('.');
                                        sb11.append("attchment");
                                        sb11.append('.');
                                        sb11.append(IMAttachmentDao.DBAttachmentColumn.COLUMN_UUID.key);
                                        sb11.append('=');
                                        sb8.append(StringBuilderCache.release(sb11));
                                        StringBuilder sb12 = StringBuilderCache.get();
                                        sb12.append(iMMsgDBMigrateTask3.d);
                                        sb12.append('.');
                                        sb12.append("msg");
                                        sb12.append('.');
                                        IMMsgDao.DBMsgColumn dBMsgColumn = IMMsgDao.DBMsgColumn.COLUMN_MSG_ID;
                                        sb12.append(dBMsgColumn.key);
                                        sb8.append(StringBuilderCache.release(sb12));
                                        StringBuilder sb13 = StringBuilderCache.get();
                                        sb13.append(" AND ");
                                        sb13.append(iMMsgDBMigrateTask3.d);
                                        sb13.append('.');
                                        sb13.append("msg");
                                        sb13.append('.');
                                        IMMsgDao.DBMsgColumn dBMsgColumn2 = IMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID;
                                        sb13.append(dBMsgColumn2.key);
                                        sb13.append(" IN (");
                                        sb8.append(StringBuilderCache.release(sb13));
                                        sb8.append(iMMsgDBMigrateTask3.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list5));
                                        sb8.append(")");
                                        String string2 = sb8.toString();
                                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                        iSQLiteDatabase2.execSQL(string2);
                                        IMMsgDBMigrateTask iMMsgDBMigrateTask4 = iMMsgDBMigrateTask;
                                        ISQLiteDatabase iSQLiteDatabase3 = iMMsgDBMigrateTask4.a;
                                        List<String> list8 = iMMsgDBMigrateTask4.e;
                                        iMMsgDBMigrateTask4.getClass();
                                        LinkedHashMap<String, String> linkedHashMap3 = IMMsgDBMigrateTask.j;
                                        Set<String> setKeySet3 = linkedHashMap3.keySet();
                                        Intrinsics.checkNotNullExpressionValue(setKeySet3, "<get-keys>(...)");
                                        List list9 = CollectionsKt___CollectionsKt.toList(setKeySet3);
                                        Collection<String> collectionValues3 = linkedHashMap3.values();
                                        Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
                                        List list10 = CollectionsKt___CollectionsKt.toList(collectionValues3);
                                        StringBuilder sb14 = new StringBuilder();
                                        StringBuilder sb15 = StringBuilderCache.get();
                                        sb15.append("INSERT OR IGNORE INTO ");
                                        sb15.append("msg_property_new");
                                        sb15.append('(');
                                        sb14.append(StringBuilderCache.release(sb15));
                                        sb14.append(iMMsgDBMigrateTask4.getCommonUtil().LLLLIIL(list10, Constants.ACCEPT_TIME_SEPARATOR_SP));
                                        sb14.append(") SELECT ");
                                        sb14.append(iMMsgDBMigrateTask4.getCommonUtil().LLLLIIL(list9, Constants.ACCEPT_TIME_SEPARATOR_SP));
                                        StringBuilder sb16 = StringBuilderCache.get();
                                        sb16.append(" FROM ");
                                        sb16.append(iMMsgDBMigrateTask4.d);
                                        sb16.append('.');
                                        sb16.append("msg_property_new");
                                        sb14.append(StringBuilderCache.release(sb16));
                                        StringBuilder sb17 = StringBuilderCache.get();
                                        sb17.append(" WHERE ");
                                        sb17.append(iMMsgDBMigrateTask4.d);
                                        sb17.append('.');
                                        sb17.append("msg_property_new");
                                        sb17.append('.');
                                        sb17.append(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.key);
                                        sb17.append(" IN (");
                                        sb14.append(StringBuilderCache.release(sb17));
                                        sb14.append(iMMsgDBMigrateTask4.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list8));
                                        sb14.append(")");
                                        String string3 = sb14.toString();
                                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                        iSQLiteDatabase3.execSQL(string3);
                                        IMMsgDBMigrateTask iMMsgDBMigrateTask5 = iMMsgDBMigrateTask;
                                        ISQLiteDatabase iSQLiteDatabase4 = iMMsgDBMigrateTask5.a;
                                        List<String> list11 = iMMsgDBMigrateTask5.e;
                                        iMMsgDBMigrateTask5.getClass();
                                        LinkedHashMap<String, String> linkedHashMap4 = IMMsgDBMigrateTask.i;
                                        Set<String> setKeySet4 = linkedHashMap4.keySet();
                                        Intrinsics.checkNotNullExpressionValue(setKeySet4, "<get-keys>(...)");
                                        List list12 = CollectionsKt___CollectionsKt.toList(setKeySet4);
                                        Collection<String> collectionValues4 = linkedHashMap4.values();
                                        Intrinsics.checkNotNullExpressionValue(collectionValues4, "<get-values>(...)");
                                        List list13 = CollectionsKt___CollectionsKt.toList(collectionValues4);
                                        StringBuilder sb18 = new StringBuilder();
                                        StringBuilder sb19 = StringBuilderCache.get();
                                        sb19.append("INSERT OR IGNORE INTO ");
                                        sb19.append("message_kv");
                                        sb19.append('(');
                                        sb18.append(StringBuilderCache.release(sb19));
                                        sb18.append(iMMsgDBMigrateTask5.getCommonUtil().LLLLIIL(list13, Constants.ACCEPT_TIME_SEPARATOR_SP));
                                        sb18.append(") SELECT ");
                                        sb18.append(iMMsgDBMigrateTask5.getCommonUtil().LLLLIIL(list12, Constants.ACCEPT_TIME_SEPARATOR_SP));
                                        StringBuilder sb20 = StringBuilderCache.get();
                                        sb20.append(" FROM ");
                                        sb20.append(iMMsgDBMigrateTask5.d);
                                        sb20.append('.');
                                        sb20.append("message_kv");
                                        sb20.append(" LEFT JOIN ");
                                        sb20.append("msg");
                                        sb18.append(StringBuilderCache.release(sb20));
                                        StringBuilder sb21 = StringBuilderCache.get();
                                        sb21.append(" WHERE ");
                                        sb21.append(iMMsgDBMigrateTask5.d);
                                        sb21.append('.');
                                        sb21.append("message_kv");
                                        sb21.append('.');
                                        sb21.append(IMMsgKvDao.DBConversationKvColumn.COLUMN_MSG_ID.key);
                                        sb21.append('=');
                                        sb18.append(StringBuilderCache.release(sb21));
                                        StringBuilder sb22 = StringBuilderCache.get();
                                        sb22.append(iMMsgDBMigrateTask5.d);
                                        sb22.append('.');
                                        sb22.append("msg");
                                        sb22.append('.');
                                        sb22.append(dBMsgColumn.key);
                                        sb18.append(StringBuilderCache.release(sb22));
                                        StringBuilder sb23 = StringBuilderCache.get();
                                        sb23.append(" AND ");
                                        sb23.append(iMMsgDBMigrateTask5.d);
                                        sb23.append('.');
                                        sb23.append("msg");
                                        sb23.append('.');
                                        sb23.append(dBMsgColumn2.key);
                                        sb23.append(" IN (");
                                        sb18.append(StringBuilderCache.release(sb23));
                                        sb18.append(iMMsgDBMigrateTask5.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list11));
                                        sb18.append(")");
                                        String string4 = sb18.toString();
                                        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                                        iSQLiteDatabase4.execSQL(string4);
                                        IMMsgDBMigrateTask iMMsgDBMigrateTask6 = iMMsgDBMigrateTask;
                                        ISQLiteDatabase iSQLiteDatabase5 = iMMsgDBMigrateTask6.a;
                                        List<String> list14 = iMMsgDBMigrateTask6.e;
                                        iMMsgDBMigrateTask6.getClass();
                                        LinkedHashMap<String, String> linkedHashMap5 = IMMsgDBMigrateTask.l;
                                        Set<String> setKeySet5 = linkedHashMap5.keySet();
                                        Intrinsics.checkNotNullExpressionValue(setKeySet5, "<get-keys>(...)");
                                        List list15 = CollectionsKt___CollectionsKt.toList(setKeySet5);
                                        Collection<String> collectionValues5 = linkedHashMap5.values();
                                        Intrinsics.checkNotNullExpressionValue(collectionValues5, "<get-values>(...)");
                                        List list16 = CollectionsKt___CollectionsKt.toList(collectionValues5);
                                        StringBuilder sb24 = new StringBuilder();
                                        StringBuilder sb25 = StringBuilderCache.get();
                                        sb25.append("INSERT OR IGNORE INTO ");
                                        sb25.append("mention");
                                        sb25.append('(');
                                        sb24.append(StringBuilderCache.release(sb25));
                                        sb24.append(iMMsgDBMigrateTask6.getCommonUtil().LLLLIIL(list16, Constants.ACCEPT_TIME_SEPARATOR_SP));
                                        sb24.append(") SELECT ");
                                        sb24.append(iMMsgDBMigrateTask6.getCommonUtil().LLLLIIL(list15, Constants.ACCEPT_TIME_SEPARATOR_SP));
                                        StringBuilder sb26 = StringBuilderCache.get();
                                        sb26.append(" FROM ");
                                        sb26.append(iMMsgDBMigrateTask6.d);
                                        sb26.append('.');
                                        sb26.append("mention");
                                        sb24.append(StringBuilderCache.release(sb26));
                                        StringBuilder sb27 = StringBuilderCache.get();
                                        sb27.append(" WHERE ");
                                        sb27.append(iMMsgDBMigrateTask6.d);
                                        sb27.append('.');
                                        sb27.append("mention");
                                        sb27.append('.');
                                        sb27.append(IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.key);
                                        sb27.append(" IN (");
                                        sb24.append(StringBuilderCache.release(sb27));
                                        sb24.append(iMMsgDBMigrateTask6.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list14));
                                        sb24.append(")");
                                        String string5 = sb24.toString();
                                        Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                                        iSQLiteDatabase5.execSQL(string5);
                                        return Unit.INSTANCE;
                                    }
                                });
                                if (z4 && zG3) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("SplitDBMigrate migrate_msg_table success:");
                                sb4.append(zG3);
                                sb4.append(" db:");
                                sb4.append(iIntValue);
                                sb4.append(", table:");
                                sb4.append(iIntValue2);
                                logi(StringBuilderCache.release(sb4));
                            }
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("SplitDBMigrate migrateMsgWithConvGroup db:");
                        sb5.append(iIntValue);
                        sb5.append(" all_table_success:");
                        sb5.append(z4);
                        logi(StringBuilderCache.release(sb5));
                        if (z3 && z4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z2 && z4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                        migrateMetrics.setMigrateMsgCost(migrateMetrics.getMigrateMsgCost() + jCurrentTimeMillis);
                        L3(migrateMetrics);
                        if (z4) {
                            it.remove();
                            M3(migrateProgress);
                        }
                    }
                    if (z3) {
                        Map<Integer, Long> msgDbMigrateCursorMap2 = migrateProgress.getMsgDbMigrateCursorMap();
                        if (msgDbMigrateCursorMap2 == null) {
                            msgDbMigrateCursorMap2 = new LinkedHashMap<>();
                        }
                        Long l2 = msgDbMigrateCursorMap2.get(Integer.valueOf(iIntValue));
                        long currentMsgDbMigrateRowId = migrateProgress.getCurrentMsgDbMigrateRowId();
                        msgDbMigrateCursorMap2.put(Integer.valueOf(iIntValue), Long.valueOf(currentMsgDbMigrateRowId));
                        migrateProgress.setMsgDbMigrateCursorMap(msgDbMigrateCursorMap2);
                        M3(migrateProgress);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("SplitDBMigrate msgDb ");
                        sb6.append(iIntValue);
                        sb6.append(" migrate from ");
                        sb6.append(l2);
                        sb6.append(" to ");
                        sb6.append(currentMsgDbMigrateRowId);
                        logi(StringBuilderCache.release(sb6));
                    }
                    z = true;
                } else {
                    z2 = false;
                }
            }
        }
        migrateProgress.setMigrateMsgDbConversationIdGroup(null);
        migrateProgress.setMsgDbMigratePageFinish(z);
        M3(migrateProgress);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("SplitDBMigrate migrate message page: ");
        sb7.append(z2);
        sb7.append(", cost: ");
        sb7.append(jCurrentTimeMillis);
        sb7.append("ms, cursor: ");
        sb7.append(migrateProgress.getCurrentMsgDbMigrateRowId());
        sb7.append(", hasMore: ");
        sb7.append(migrateProgress.isMsgDbMigrateHasMore());
        sb7.append(", next cursor: ");
        sb7.append(migrateProgress.getNextMsgDbMigrateRowId());
        logi(StringBuilderCache.release(sb7));
        return z2;
    }
}
