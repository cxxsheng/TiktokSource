package com.bytedance.im.core.internal.db.splitdb.repair;

import X.InterfaceC20451214tX;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.dependency.ISP;
import com.bytedance.im.core.exp.ImDbReconstructSettingSettings;
import com.bytedance.im.core.exp.ImDbReconstructSettingV2Settings;
import com.bytedance.im.core.internal.task.ExecutorFactory;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.DbReconstructUtils;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.repair.RepairManager;
import com.bytedance.im.core.repair.db.DBRepairModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class DBRepairModelDelegate extends MultiInstanceBaseObject implements InterfaceC20451214tX {
    public final boolean g3() {
        return getIMDBManager().getSPUtils().a4();
    }

    public final boolean h3() {
        return getIMDBManager().o3();
    }

    @Override // X.InterfaceC20451214tX
    public final Pair<Boolean, Boolean> K2() {
        RepairManager repairManager = getRepairManager();
        return new Pair<>(Boolean.valueOf(repairManager.a), Boolean.valueOf(repairManager.b));
    }

    @Override // X.InterfaceC20451214tX
    public final long LJIILIIL() {
        if (g3()) {
            return getSplitDBRepairModel().LJIILIIL();
        }
        return ImDbReconstructSettingSettings.LIZ(getDBRepairModel().imSdkContext).getReconstructTimeNeed();
    }

    @Override // X.InterfaceC20386414j5
    public final void LJLIIL() {
        if (g3()) {
            getSplitDBRepairModel().LJLIIL();
        } else {
            getDBRepairModel().LJLIIL();
        }
    }

    @Override // X.InterfaceC20386414j5
    public final void onInitEnd() {
        if (g3()) {
            getSplitDBRepairModel().onInitEnd();
        } else {
            getDBRepairModel().onInitEnd();
        }
    }

    @Override // X.InterfaceC20451214tX
    public final Pair<Long, Long> LJJLIIIJ() {
        if (g3()) {
            return getSplitDBRepairModel().LJJLIIIJ();
        }
        Pair<Long, Long> pairJ3 = getDBRepairModel().getSPUtils().J3();
        Intrinsics.checkNotNullExpressionValue(pairJ3, "getReconstructRemindInfo(...)");
        return pairJ3;
    }

    @Override // X.InterfaceC20451214tX
    public final Pair<Long, Long> LLLIL() {
        SPUtils sPUtils = getSPUtils();
        Long lValueOf = Long.valueOf(sPUtils.a.getLong(sPUtils.f4("last_db_open_error_time"), 0L));
        SPUtils sPUtils2 = getSPUtils();
        return new Pair<>(lValueOf, Long.valueOf(sPUtils2.a.getLong(sPUtils2.f4("last_db_op_error_time"), 0L)));
    }

    @Override // X.InterfaceC20451214tX
    public final int LLZILL() {
        if (h3()) {
            return getSplitDBRepairModel().LLZILL();
        }
        Object objExecuteReadBlock = executeReadBlock("DBRepairModelDelegate_getConvCount", DbType.CONV, DbExePriority.LOW, -1, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.repair.DBRepairModelDelegate$getConvCount$1
            /* JADX WARN: Removed duplicated region for block: B:36:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LJLJLLL() {
                /*
                    r9 = this;
                    com.bytedance.im.core.internal.db.splitdb.repair.DBRepairModelDelegate r0 = r9.a
                    com.bytedance.im.core.repair.db.DBRepairModel r8 = r0.getDBRepairModel()
                    r8.getClass()
                    java.lang.String r5 = "1"
                    java.lang.String r4 = "java/lang/Throwable"
                    java.lang.String r3 = "gcon8cou"
                    java.lang.String r2 = "c.b.i.co.rep6.db.dbr"
                    java.lang.String r7 = "IM_DB_Repair,count count = "
                    java.lang.String r1 = "SELECT count(*) FROM conversation_list"
                    r6 = 0
                    com.bytedance.im.core.internal.db.base.IMDBProxy r0 = r8.getIMDBProxy()     // Catch: java.lang.Throwable -> L1f
                    com.bytedance.im.core.db.wrapper.ICursor r6 = r0.rawQuery(r1, r6)     // Catch: java.lang.Throwable -> L1f
                    goto L23
                L1f:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
                L23:
                    if (r6 == 0) goto L57
                    boolean r0 = r6.moveToFirst()     // Catch: java.lang.Throwable -> L48
                    if (r0 == 0) goto L57
                    r0 = 0
                    int r1 = r6.getInt(r0)     // Catch: java.lang.Throwable -> L48
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L48
                    r0.<init>(r7)     // Catch: java.lang.Throwable -> L48
                    r0.append(r1)     // Catch: java.lang.Throwable -> L48
                    java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L48
                    r8.logi(r0)     // Catch: java.lang.Throwable -> L48
                    r6.close()     // Catch: java.lang.Throwable -> L43
                    goto L62
                L43:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
                    goto L62
                L48:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L4d
                    goto L59
                L4d:
                    r1 = move-exception
                    r6.close()     // Catch: java.lang.Throwable -> L52
                    throw r1
                L52:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
                    throw r1
                L57:
                    if (r6 == 0) goto L61
                L59:
                    r6.close()     // Catch: java.lang.Throwable -> L5d
                    goto L61
                L5d:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
                L61:
                    r1 = -1
                L62:
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.repair.DBRepairModelDelegate$getConvCount$1.LJLJLLL():java.lang.Object");
            }
        });
        Intrinsics.checkNotNull(objExecuteReadBlock);
        return ((Number) objExecuteReadBlock).intValue();
    }

    @Override // X.InterfaceC20451214tX
    public final int f0() {
        Object objExecuteReadBlock = executeReadBlock("DBRepairModelDelegate_getMsgCount", DbType.MSG, DbExePriority.LOW, -1, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.repair.DBRepairModelDelegate$getMsgCount$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return Integer.valueOf(this.a.getIMMsgDaoDelegate().getAllMsgCount());
            }
        });
        Intrinsics.checkNotNullExpressionValue(objExecuteReadBlock, "executeReadBlock(...)");
        return ((Number) objExecuteReadBlock).intValue();
    }

    @Override // X.InterfaceC20451214tX
    public final boolean LJJIII() {
        List<Integer> diskFullErrorCode;
        if (h3()) {
            return getSplitDBRepairModel().LJJIII();
        }
        DBRepairModel dBRepairModel = getDBRepairModel();
        LruCache<String, String> lruCache = dBRepairModel.j;
        if (lruCache != null && (diskFullErrorCode = ImDbReconstructSettingSettings.LIZ(dBRepairModel.imSdkContext).getDiskFullErrorCode()) != null) {
            Iterator<String> it = lruCache.snapshot().keySet().iterator();
            while (it.hasNext()) {
                Integer numL3 = dBRepairModel.l3(it.next());
                if (numL3 != null && diskFullErrorCode.contains(Integer.valueOf(numL3.intValue()))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC20451214tX
    public final JSONObject LIZJ() throws JSONException {
        if (h3()) {
            return getSplitDBRepairModel().LIZJ();
        }
        DBRepairModel dBRepairModel = getDBRepairModel();
        dBRepairModel.getClass();
        JSONObject jSONObject = new JSONObject();
        Pair<Long, Long> dBAndWalFileSize = dBRepairModel.getIMDBHelper().getDBAndWalFileSize();
        Object first = dBAndWalFileSize.first;
        Intrinsics.checkNotNullExpressionValue(first, "first");
        jSONObject.put("db_size", ((Number) first).longValue());
        Object second = dBAndWalFileSize.second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        jSONObject.put("wal_size", ((Number) second).longValue());
        long jK3 = dBRepairModel.getSPUtils().K3();
        if (jK3 > 0) {
            jSONObject.put("last_construct_days", TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - jK3));
        }
        SPUtils sPUtils = dBRepairModel.getSPUtils();
        boolean z = false;
        jSONObject.put("has_constructed", sPUtils.a.getBoolean(sPUtils.f4("reconstruct"), false));
        jSONObject.put("allow_sp_reset", dBRepairModel.g3());
        RepairManager repairManager = dBRepairModel.getRepairManager();
        jSONObject.put("is_db_open_error", repairManager.a);
        jSONObject.put("is_db_op_error", repairManager.b);
        Pair<Long, Long> pairLJJJJZ = dBRepairModel.LJJJJZ(0L);
        if (((Number) pairLJJJJZ.first).longValue() >= ((Number) pairLJJJJZ.second).longValue()) {
            z = true;
        }
        jSONObject.put("free_space_enough", z);
        long jLongValue = ((Number) pairLJJJJZ.second).longValue();
        Object first2 = pairLJJJJZ.first;
        Intrinsics.checkNotNullExpressionValue(first2, "first");
        jSONObject.put("need_clean_space", RangesKt___RangesKt.coerceAtLeast(jLongValue - ((Number) first2).longValue(), 0L));
        try {
            Runtime runtime = Runtime.getRuntime();
            long j = 1024;
            jSONObject.put("free_memory_mb", ((int) ((runtime.maxMemory() / j) / j)) - (((int) ((runtime.totalMemory() / j) / j)) - ((int) ((runtime.freeMemory() / j) / j))));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.rep6.db.dbr", "gchsta", "java/lang/Throwable", ProfileManager.VERSION);
        }
        jSONObject.put("db_error_count", dBRepairModel.getSPUtils().s3(Boolean.FALSE));
        Long freeSpaceMayEncrypted = dBRepairModel.getIMDBHelper().getFreeSpaceMayEncrypted();
        Intrinsics.checkNotNullExpressionValue(freeSpaceMayEncrypted, "getFreeSpaceMayEncrypted(...)");
        jSONObject.put("free_space", freeSpaceMayEncrypted.longValue());
        Long dBFileTotalSize = dBRepairModel.getIMDBHelper().getDBFileTotalSize(dBRepairModel.getIMDBHelper().getDBNameMayEncrypted(), dBRepairModel.n);
        Intrinsics.checkNotNullExpressionValue(dBFileTotalSize, "getDBFileTotalSize(...)");
        jSONObject.put("total_size", dBFileTotalSize.longValue());
        String str = dBRepairModel.g;
        if (TextUtils.isEmpty(str) && dBRepairModel.h) {
            str = "continue reconstruct";
        }
        if (str == null) {
            str = "";
        }
        jSONObject.put("reconstruct_reason", str);
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBRepairModelDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20451214tX
    public final Pair<Long, Long> LJJJJZ(long j) {
        if (h3()) {
            return getSplitDBRepairModel().LJJJJZ(j);
        }
        return getDBRepairModel().LJJJJZ(j);
    }

    @Override // X.InterfaceC20451214tX
    public final void LJJL(long j) {
        if (g3()) {
            getSplitDBRepairModel().LJJL(j);
            return;
        }
        DBRepairModel dBRepairModel = getDBRepairModel();
        dBRepairModel.getSPUtils().N4(new Pair<>(Long.valueOf(((Number) dBRepairModel.getSPUtils().J3().first).longValue() + 1), Long.valueOf(j)));
    }

    @Override // X.InterfaceC20451214tX
    public final void LJJI(boolean z) {
        if (g3()) {
            getSplitDBRepairModel().LJJI(z);
            return;
        }
        DBRepairModel dBRepairModel = getDBRepairModel();
        String str = dBRepairModel.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopReconstruct: ");
        sb.append(z);
        dBRepairModel.logi(str, StringBuilderCache.release(sb));
        DbReconstructUtils dbReconstructUtils = dBRepairModel.getDbReconstructUtils();
        dbReconstructUtils.logi("IM_DB_Repair clean All Reconstruct Task");
        ExecutorFactory executorFactory = dbReconstructUtils.getExecutorFactory();
        if (executorFactory.j != null) {
            executorFactory.j.shutdown();
            executorFactory.j = null;
        }
        dbReconstructUtils.d = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stop, ");
        sb2.append(z);
        dBRepairModel.k3(StringBuilderCache.release(sb2), false, false);
        dBRepairModel.getSPUtils().s4(true);
        SPUtils sPUtils = dBRepairModel.getSPUtils();
        sPUtils.a.putBoolean(sPUtils.f4("repconstruct_timeout"), z);
    }

    @Override // X.InterfaceC20451214tX
    public final Pair<Boolean, Boolean> H2(boolean z) {
        boolean z2;
        boolean z3;
        if (g3()) {
            return getSplitDBRepairModel().H2(z);
        }
        DBRepairModel dBRepairModel = getDBRepairModel();
        boolean zIsEmpty = dBRepairModel.getConversationListModel().a.LIZLLL.isEmpty();
        SPUtils sPUtils = dBRepairModel.getSPUtils();
        ISP isp = sPUtils.a;
        String strF4 = sPUtils.f4("repconstruct_timeout");
        boolean z4 = false;
        Boolean boolValueOf = Boolean.valueOf(isp.getBoolean(strF4, false));
        if (dBRepairModel.i == 0 && zIsEmpty) {
            z2 = true;
        } else {
            z2 = false;
        }
        RepairManager repairManager = dBRepairModel.getRepairManager();
        boolean z5 = repairManager.a;
        boolean z6 = repairManager.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IM_DB_Repair,isContinueReconstruct=");
        sb.append(z);
        sb.append(",reconstructTimeout=");
        sb.append(boolValueOf);
        sb.append(",convCountFirstFetch=");
        sb.append(dBRepairModel.i);
        sb.append(",convMapIsEmpty=");
        sb.append(zIsEmpty);
        sb.append(",finalRes=");
        sb.append(z2);
        sb.append(",dbOpenError=");
        sb.append(z5);
        sb.append(",dbOpError=");
        sb.append(z6);
        dBRepairModel.logi(StringBuilderCache.release(sb));
        if (z6 && ImDbReconstructSettingV2Settings.LIZ(dBRepairModel.imSdkContext).getEnableReConstructWhenDBError()) {
            z3 = true;
        } else {
            z3 = false;
        }
        Boolean boolValueOf2 = Boolean.valueOf(z3);
        if (z5 && ImDbReconstructSettingV2Settings.LIZ(dBRepairModel.imSdkContext).getEnableReConstructWhenDBError()) {
            z4 = true;
        }
        return new Pair<>(boolValueOf2, Boolean.valueOf(z4));
    }

    public final void i3(boolean z) {
        if (g3()) {
            SplitDBRepairModel splitDBRepairModel = getSplitDBRepairModel();
            splitDBRepairModel.h = true;
            splitDBRepairModel.d = -1;
            if (z) {
                splitDBRepairModel.k = null;
                splitDBRepairModel.i = false;
                splitDBRepairModel.e = "";
                LruCache<String, String> lruCache = splitDBRepairModel.b;
                if (lruCache != null) {
                    lruCache.evictAll();
                }
                LruCache<String, String> lruCache2 = splitDBRepairModel.c;
                if (lruCache2 != null) {
                    lruCache2.evictAll();
                }
            }
            int errorListMaxSize = (int) ImDbReconstructSettingSettings.LIZ(splitDBRepairModel.imSdkContext).getErrorListMaxSize();
            if (errorListMaxSize < 0) {
                errorListMaxSize = 50;
            }
            if (splitDBRepairModel.c == null) {
                splitDBRepairModel.c = new LruCache<>(errorListMaxSize);
            }
            if (splitDBRepairModel.b == null) {
                splitDBRepairModel.b = new LruCache<>(errorListMaxSize);
            }
            DbReconstructUtils dbReconstructUtils = splitDBRepairModel.getDbReconstructUtils();
            dbReconstructUtils.c.clear();
            dbReconstructUtils.d = false;
            dbReconstructUtils.e.clear();
            dbReconstructUtils.f = 0;
            dbReconstructUtils.g.clear();
            dbReconstructUtils.h = 0;
            return;
        }
        DBRepairModel dBRepairModel = getDBRepairModel();
        dBRepairModel.d = true;
        dBRepairModel.i = dBRepairModel.c;
        if (z) {
            dBRepairModel.k = null;
            dBRepairModel.f = false;
            dBRepairModel.g = "";
            dBRepairModel.j3();
        }
        int errorListMaxSize2 = (int) ImDbReconstructSettingSettings.LIZ(dBRepairModel.imSdkContext).getErrorListMaxSize();
        if (errorListMaxSize2 <= 0) {
            errorListMaxSize2 = dBRepairModel.b;
        }
        if (dBRepairModel.j == null) {
            dBRepairModel.j = new LruCache<>(errorListMaxSize2);
        }
        if (dBRepairModel.f7864m == null) {
            dBRepairModel.f7864m = new LruCache<>(errorListMaxSize2);
        }
        DbReconstructUtils dbReconstructUtils2 = dBRepairModel.getDbReconstructUtils();
        dbReconstructUtils2.c.clear();
        dbReconstructUtils2.d = false;
        dbReconstructUtils2.e.clear();
        dbReconstructUtils2.f = 0;
        dbReconstructUtils2.g.clear();
        dbReconstructUtils2.h = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    @Override // X.InterfaceC20451214tX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean y2(boolean r9) {
        /*
            r8 = this;
            boolean r0 = r8.g3()
            if (r0 == 0) goto Lf
            com.bytedance.im.core.internal.db.splitdb.repair.SplitDBRepairModel r0 = r8.getSplitDBRepairModel()
            boolean r3 = r0.y2(r9)
            return r3
        Lf:
            com.bytedance.im.core.repair.db.DBRepairModel r4 = r8.getDBRepairModel()
            r4.getClass()
            long r6 = java.lang.System.currentTimeMillis()
            boolean r0 = r4.d
            r3 = 0
            r5 = 1
            if (r0 == 0) goto Lc4
            if (r9 != 0) goto La3
            android.util.LruCache<java.lang.String, java.lang.String> r0 = r4.j
            r2 = 0
            if (r0 == 0) goto La1
            java.util.Map r0 = r0.snapshot()
            if (r0 == 0) goto La1
            java.util.Set r1 = r0.keySet()
        L31:
            android.util.LruCache<java.lang.String, java.lang.String> r0 = r4.f7864m
            if (r0 == 0) goto L3f
            java.util.Map r0 = r0.snapshot()
            if (r0 == 0) goto L3f
            java.util.Set r2 = r0.keySet()
        L3f:
            boolean r0 = r4.h3(r2)
            if (r0 != 0) goto L57
            boolean r0 = r4.h3(r1)
            if (r0 != 0) goto L57
            boolean r0 = r4.i3(r2)
            if (r0 != 0) goto L57
            boolean r0 = r4.i3(r1)
            if (r0 == 0) goto L58
        L57:
            r3 = 1
        L58:
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r6
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.lang.Long r6 = java.lang.Long.valueOf(r1)
            java.lang.String r0 = "cost_time"
            r7.put(r0, r6)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r9)
            java.lang.String r0 = "continue_reconstruct"
            r7.put(r0, r6)
            java.lang.String r6 = "checkDBNeedRepair"
            java.lang.String r0 = ""
            r4.q3(r6, r0, r7, r5)
            java.lang.String r6 = r4.a
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkDBNeedRepair needRepair="
            r5.append(r0)
            r5.append(r3)
            java.lang.String r0 = " duration="
            r5.append(r0)
            r5.append(r1)
            java.lang.String r0 = " ms,checkContinueReconstruct="
            r5.append(r0)
            r5.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            r4.logi(r6, r0)
            return r3
        La1:
            r1 = r2
            goto L31
        La3:
            com.bytedance.im.core.internal.utils.SPUtils r2 = r4.getSPUtils()
            com.bytedance.im.core.dependency.ISP r1 = r2.a
            java.lang.String r0 = "continue_repair"
            java.lang.String r0 = r2.f4(r0)
            boolean r0 = r1.getBoolean(r0, r3)
            if (r0 == 0) goto L58
            com.bytedance.im.core.internal.utils.SPUtils r0 = r4.getSPUtils()
            java.lang.String r0 = r0.p3()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L58
            goto L57
        Lc4:
            java.lang.String r0 = "not login"
            r4.o3(r0, r3)
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.repair.DBRepairModelDelegate.y2(boolean):boolean");
    }

    @Override // X.InterfaceC20451214tX
    public final boolean N2(Function1<? super Boolean, Unit> callback, Function1<? super Integer, Unit> repairedDbState, boolean z) {
        Pair<Boolean, String> pair;
        Boolean bool;
        Boolean bool2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(repairedDbState, "repairedDbState");
        if (h3()) {
            return getSplitDBRepairModel().N2(callback, repairedDbState, z);
        }
        DBRepairModel dBRepairModel = getDBRepairModel();
        synchronized (dBRepairModel) {
            Pair<Long, Long> dBAndWalFileSize = dBRepairModel.getIMDBHelper().getDBAndWalFileSize();
            Intrinsics.checkNotNullExpressionValue(dBAndWalFileSize, "getDBAndWalFileSize(...)");
            dBRepairModel.o = dBAndWalFileSize;
            dBRepairModel.h = z;
            dBRepairModel.logi(dBRepairModel.a, "reconstructDB start");
            dBRepairModel.p3();
            dBRepairModel.k = callback;
            dBRepairModel.l = repairedDbState;
            boolean zG3 = dBRepairModel.g3();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isLogin = ");
            sb.append(dBRepairModel.d);
            sb.append(", inReconstruct = ");
            sb.append(dBRepairModel.f);
            sb.append(", allowSpReset = ");
            sb.append(zG3);
            sb.append(", isContinueReconstruct = ");
            sb.append(z);
            String strRelease = StringBuilderCache.release(sb);
            boolean zBooleanValue = false;
            if (dBRepairModel.d && !dBRepairModel.f) {
                dBRepairModel.f = true;
                dBRepairModel.e = System.currentTimeMillis();
                dBRepairModel.logi(dBRepairModel.a, "startReconstruct");
                if (z) {
                    pair = new Pair<>(Boolean.TRUE, "");
                    dBRepairModel.getDbReconstructUtils().g3(dBRepairModel.getSPUtils().n3(), repairedDbState);
                } else {
                    pair = dBRepairModel.getIMDBHelper().forceReconstructDB(repairedDbState);
                }
                String str = dBRepairModel.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(", reconstructDB = ");
                String str2 = null;
                if (pair == null) {
                    bool = null;
                } else {
                    bool = (Boolean) pair.first;
                }
                sb2.append(bool);
                sb2.append(", reason = ");
                if (pair != null) {
                    str2 = (String) pair.second;
                }
                sb2.append(str2);
                dBRepairModel.logi(str, StringBuilderCache.release(sb2));
                if (pair != null && (bool2 = (Boolean) pair.first) != null) {
                    zBooleanValue = bool2.booleanValue();
                }
                return zBooleanValue;
            }
            String str3 = dBRepairModel.a;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(", reconstructDB = false");
            dBRepairModel.logi(str3, StringBuilderCache.release(sb3));
            dBRepairModel.k3(strRelease, false, true);
            return false;
        }
    }
}
