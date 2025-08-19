package com.bytedance.im.core.internal.db.splitdb.repair;

import X.InterfaceC20451214tX;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMClient;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.exp.ImDbReconstructSettingSettings;
import com.bytedance.im.core.exp.ImDbReconstructSettingV2Settings;
import com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper;
import com.bytedance.im.core.internal.db.splitdb.IMDBManager;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.task.ExecutorFactory;
import com.bytedance.im.core.internal.utils.DbReconstructUtils;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.repair.RepairManager;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class SplitDBRepairModel extends MultiInstanceBaseObject implements InterfaceC20451214tX {
    public final List<String> a;
    public LruCache<String, String> b;
    public LruCache<String, String> c;
    public int d;
    public String e;
    public boolean f;
    public Pair<Long, Long> g;
    public boolean h;
    public boolean i;
    public long j;
    public Function1<? super Boolean, Unit> k;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    @Override // X.InterfaceC20386414j5
    public final void LJLIIL() {
        j3("", true, true);
    }

    @Override // X.InterfaceC20451214tX
    public final Pair<Boolean, Boolean> K2() {
        return getDBRepairModelDelegate().K2();
    }

    @Override // X.InterfaceC20451214tX
    public final long LJIILIIL() {
        return ImDbReconstructSettingSettings.LIZ(this.imSdkContext).getReconstructTimeNeed();
    }

    @Override // X.InterfaceC20451214tX
    public final Pair<Long, Long> LJJLIIIJ() {
        Pair<Long, Long> pairJ3 = getSPUtils().J3();
        Intrinsics.checkNotNullExpressionValue(pairJ3, "getReconstructRemindInfo(...)");
        return pairJ3;
    }

    @Override // X.InterfaceC20451214tX
    public final Pair<Long, Long> LLLIL() {
        return getDBRepairModelDelegate().LLLIL();
    }

    @Override // X.InterfaceC20451214tX
    public final int f0() {
        return getIMMsgDaoDelegate().getAllMsgCount();
    }

    @Override // X.InterfaceC20386414j5
    public final void onInitEnd() {
        getSPUtils().s4(true);
    }

    public final boolean g3() {
        if (System.currentTimeMillis() - getSPUtils().K3() > ImDbReconstructSettingSettings.LIZ(this.imSdkContext).getAllowSpResetTime()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20451214tX
    public final boolean LJJIII() {
        LruCache<String, String> lruCache = this.c;
        if (lruCache != null) {
            Iterator<String> it = lruCache.snapshot().keySet().iterator();
            while (it.hasNext()) {
                Integer numK3 = k3(it.next());
                if (numK3 != null) {
                    int iIntValue = numK3.intValue();
                    List<Integer> diskFullErrorCode = ImDbReconstructSettingSettings.LIZ(this.imSdkContext).getDiskFullErrorCode();
                    if (diskFullErrorCode == null) {
                        return false;
                    }
                    if (diskFullErrorCode.contains(Integer.valueOf(iIntValue))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC20451214tX
    public final int LLZILL() {
        try {
            ISQLiteDatabase iSQLiteDatabaseLLJLLL = getIMDBManager().c.LLJLLL(true);
            if (iSQLiteDatabaseLLJLLL != null) {
                ICursor iCursorRawQuery = iSQLiteDatabaseLLJLLL.rawQuery("SELECT count(*) FROM conversation_list", null);
                if (iCursorRawQuery != null) {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            int i = iCursorRawQuery.getInt(0);
                            try {
                                iCursorRawQuery.close();
                                return i;
                            } catch (Throwable th) {
                                return i;
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                        } catch (Throwable th3) {
                            try {
                                iCursorRawQuery.close();
                                throw th3;
                            } finally {
                                CatcherTrace.reportThrowable(th2, "c.b.i.co.in.db.sp.rep6.spl14", "gcon8cou", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                    try {
                        iCursorRawQuery.close();
                        return -1;
                    } catch (Throwable th22) {
                        return -1;
                    }
                }
                return -1;
            }
            return -1;
        } catch (Throwable th222) {
            return -1;
        }
    }

    @Override // X.InterfaceC20451214tX
    public final JSONObject LIZJ() throws JSONException {
        boolean z;
        JSONObject jSONObject = new JSONObject();
        kotlin.Pair<Long, Long> pairG3 = getIMDBManager().g3();
        jSONObject.put("db_size", pairG3.getFirst().longValue());
        jSONObject.put("wal_size", pairG3.getSecond().longValue());
        jSONObject.put("allow_sp_reset", g3());
        jSONObject.put("db_error_count", getSPUtils().s3(Boolean.FALSE));
        Pair<Long, Long> pairLJJJJZ = LJJJJZ(0L);
        if (((Number) pairLJJJJZ.first).longValue() >= ((Number) pairLJJJJZ.second).longValue()) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.put("free_space_enough", z);
        jSONObject.put("free_space", getIMDBManager().j3());
        jSONObject.put("total_size", getIMDBManager().h3(this.a));
        RepairManager repairManager = getRepairManager();
        jSONObject.put("is_db_open_error", repairManager.a);
        jSONObject.put("is_db_op_error", repairManager.b);
        String str = this.e;
        if (TextUtils.isEmpty(str) && this.f) {
            str = "continue reconstruct";
        }
        jSONObject.put("reconstruct_reason", str);
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDBRepairModel(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"-wal", "-mbak", "-shm"});
        this.d = -1;
        this.e = "";
        this.g = new Pair<>(0L, 0L);
    }

    @Override // X.InterfaceC20451214tX
    public final Pair<Long, Long> LJJJJZ(long j) {
        long multipleSize = ImDbReconstructSettingSettings.LIZ(this.imSdkContext).getMultipleSize();
        if (j <= 0) {
            j = ImDbReconstructSettingSettings.LIZ(this.imSdkContext).getReconstructMinFreeSpace();
        }
        return new Pair<>(Long.valueOf(getIMDBManager().j3()), Long.valueOf(Math.max(getIMDBManager().h3(this.a) * multipleSize, j)));
    }

    @Override // X.InterfaceC20451214tX
    public final void LJJL(long j) {
        getSPUtils().N4(new Pair<>(Long.valueOf(((Number) getSPUtils().J3().first).longValue() + 1), Long.valueOf(j)));
    }

    public final Integer k3(String str) {
        Matcher matcher;
        String strGroup;
        if (str == null) {
            return null;
        }
        try {
            matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\(code (\\d+), errno (\\d+)\\)").matcher(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.rep6.spl14", "gercod", "java/lang/Exception", ProfileManager.VERSION);
            matcher = null;
        }
        boolean z = false;
        if (matcher != null && matcher.find()) {
            z = true;
        }
        if (!z || (strGroup = matcher.group(1)) == null) {
            return null;
        }
        return Integer.valueOf(Integer.parseInt(strGroup));
    }

    @Override // X.InterfaceC20451214tX
    public final void LJJI(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopReconstruct: ");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        DbReconstructUtils dbReconstructUtils = getDbReconstructUtils();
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
        j3(StringBuilderCache.release(sb2), false, false);
        getSPUtils().s4(true);
        SPUtils sPUtils = getSPUtils();
        sPUtils.a.putBoolean(sPUtils.f4("repconstruct_timeout"), z);
    }

    public final boolean h3(Set<String> set) {
        int iIntValue;
        List<Integer> allowErrorCode = ImDbReconstructSettingSettings.LIZ(this.imSdkContext).getAllowErrorCode();
        if (allowErrorCode == null) {
            return false;
        }
        Iterator<Integer> it = allowErrorCode.iterator();
        while (it.hasNext()) {
            int iIntValue2 = it.next().intValue();
            if (set != null) {
                Iterator<String> it2 = set.iterator();
                while (it2.hasNext()) {
                    Integer numK3 = k3(it2.next());
                    if (numK3 != null && (iIntValue = numK3.intValue()) == iIntValue2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("checkDBNeedRepair, errorCode = ");
                        sb.append(iIntValue);
                        sb.append(", needReconstruct");
                        logi(StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("errorCode = ");
                        sb2.append(iIntValue);
                        n3(StringBuilderCache.release(sb2), true);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("errorCode = ");
                        sb3.append(iIntValue);
                        this.e = StringBuilderCache.release(sb3);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean i3(Set<String> set) {
        List<String> allowErrorList = ImDbReconstructSettingSettings.LIZ(this.imSdkContext).getAllowErrorList();
        if (allowErrorList == null) {
            return false;
        }
        for (String str : allowErrorList) {
            if (set != null) {
                for (String str2 : set) {
                    if (StringsKt__StringsJVMKt.startsWith$default(str2, str, false, 2, null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("checkDBNeedRepair, errorMsg = ");
                        sb.append(str2);
                        sb.append(", needReconstruct");
                        logi(StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("errorMsg = ");
                        sb2.append(str2);
                        n3(StringBuilderCache.release(sb2), true);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("errorMsg = ");
                        sb3.append(str2);
                        this.e = StringBuilderCache.release(sb3);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC20451214tX
    public final Pair<Boolean, Boolean> H2(boolean z) {
        boolean z2;
        boolean z3;
        boolean zIsEmpty = getConversationListModel().a.LIZLLL.isEmpty();
        SPUtils sPUtils = getSPUtils();
        boolean z4 = false;
        Boolean boolValueOf = Boolean.valueOf(sPUtils.a.getBoolean(sPUtils.f4("repconstruct_timeout"), false));
        if (this.d == 0 && zIsEmpty) {
            z2 = true;
        } else {
            z2 = false;
        }
        RepairManager repairManager = getRepairManager();
        boolean z5 = repairManager.a;
        boolean z6 = repairManager.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IM_DB_Repair,isContinueReconstruct=");
        sb.append(z);
        sb.append(",reconstructTimeout=");
        sb.append(boolValueOf);
        sb.append(",convCountFirstFetch=");
        sb.append(this.d);
        sb.append(",convMapIsEmpty=");
        sb.append(zIsEmpty);
        sb.append(",finalRes=");
        sb.append(z2);
        sb.append(",dbOpenError=");
        sb.append(z5);
        sb.append(",dbOpError=");
        sb.append(z6);
        logi(StringBuilderCache.release(sb));
        if (z6 && ImDbReconstructSettingV2Settings.LIZ(this.imSdkContext).getEnableReConstructWhenDBError()) {
            z3 = true;
        } else {
            z3 = false;
        }
        Boolean boolValueOf2 = Boolean.valueOf(z3);
        if (z5 && ImDbReconstructSettingV2Settings.LIZ(this.imSdkContext).getEnableReConstructWhenDBError()) {
            z4 = true;
        }
        return new Pair<>(boolValueOf2, Boolean.valueOf(z4));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    @Override // X.InterfaceC20451214tX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean y2(boolean r8) {
        /*
            r7 = this;
            long r5 = java.lang.System.currentTimeMillis()
            boolean r0 = r7.h
            r4 = 1
            r3 = 0
            if (r0 == 0) goto La1
            if (r8 != 0) goto L80
            android.util.LruCache<java.lang.String, java.lang.String> r0 = r7.c
            r2 = 0
            if (r0 == 0) goto L7e
            java.util.Map r0 = r0.snapshot()
            if (r0 == 0) goto L7e
            java.util.Set r1 = r0.keySet()
        L1b:
            android.util.LruCache<java.lang.String, java.lang.String> r0 = r7.b
            if (r0 == 0) goto L29
            java.util.Map r0 = r0.snapshot()
            if (r0 == 0) goto L29
            java.util.Set r2 = r0.keySet()
        L29:
            boolean r0 = r7.h3(r2)
            if (r0 != 0) goto L41
            boolean r0 = r7.h3(r1)
            if (r0 != 0) goto L41
            boolean r0 = r7.i3(r2)
            if (r0 != 0) goto L41
            boolean r0 = r7.i3(r1)
            if (r0 == 0) goto L42
        L41:
            r3 = 1
        L42:
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r5
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.Long r5 = java.lang.Long.valueOf(r1)
            java.lang.String r0 = "cost_time"
            r6.put(r0, r5)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r8)
            java.lang.String r0 = "continue_reconstruct"
            r6.put(r0, r5)
            java.lang.String r5 = "checkDBNeedRepair"
            java.lang.String r0 = ""
            r7.o3(r5, r0, r6, r4)
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkDBNeedRepair using "
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = " ms"
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            r7.logi(r0)
            return r3
        L7e:
            r1 = r2
            goto L1b
        L80:
            com.bytedance.im.core.internal.utils.SPUtils r2 = r7.getSPUtils()
            com.bytedance.im.core.dependency.ISP r1 = r2.a
            java.lang.String r0 = "continue_repair"
            java.lang.String r0 = r2.f4(r0)
            boolean r0 = r1.getBoolean(r0, r3)
            if (r0 == 0) goto L42
            com.bytedance.im.core.internal.utils.SPUtils r0 = r7.getSPUtils()
            java.lang.String r0 = r0.p3()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L42
            goto L41
        La1:
            java.lang.String r0 = "not login"
            r7.n3(r0, r3)
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.repair.SplitDBRepairModel.y2(boolean):boolean");
    }

    public final void l3(String str, boolean z) {
        HashMap map = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.j;
        long jJ3 = getIMDBManager().j3();
        map.put("cost_time", Long.valueOf(jCurrentTimeMillis));
        map.put("db_size", this.g.first);
        map.put("wal_size", this.g.second);
        map.put("free_space", Long.valueOf(jJ3));
        o3("finishReconstruct", str, map, z);
    }

    public final void m3(String str, boolean z) {
        if (!getIMClient().getOptions().allowDBReconstructExp) {
            return;
        }
        SPUtils sPUtils = getSPUtils();
        if (sPUtils.a.getBoolean(sPUtils.f4("reconstruct"), false)) {
            SPUtils sPUtils2 = getSPUtils();
            sPUtils2.a.putBoolean(sPUtils2.f4("reconstruct"), false);
            if (str == null) {
                str = "";
            }
            o3("reconstruct", str, null, z);
        }
    }

    public final void n3(String str, boolean z) {
        HashMap map = new HashMap();
        kotlin.Pair<Long, Long> pairG3 = getIMDBManager().g3();
        long jJ3 = getIMDBManager().j3();
        map.put("db_size", pairG3.getFirst());
        map.put("wal_size", pairG3.getSecond());
        map.put("free_space", Long.valueOf(jJ3));
        o3("checkDBNeedRepair", str, map, z);
    }

    public final synchronized void j3(String reason, boolean z, boolean z2) {
        Function1<? super Boolean, Unit> function1;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.i) {
            LruCache<String, String> lruCache = this.b;
            if (lruCache != null) {
                lruCache.evictAll();
            }
            LruCache<String, String> lruCache2 = this.c;
            if (lruCache2 != null) {
                lruCache2.evictAll();
            }
            this.i = false;
            this.e = "";
            getSPUtils().s4(false);
            SPUtils sPUtils = getSPUtils();
            sPUtils.a.putBoolean(sPUtils.f4("repconstruct_timeout"), false);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finishReconstruct, use time: ");
            sb.append(jCurrentTimeMillis);
            logi(StringBuilderCache.release(sb));
            l3(reason, z);
            if (z) {
                getSPUtils().N4(new Pair<>(0L, Long.valueOf(System.currentTimeMillis())));
                getSPUtils().r4(new Pair<>(0L, Long.valueOf(System.currentTimeMillis())));
            }
        }
        if (z2 && (function1 = this.k) != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        this.k = null;
    }

    @Override // X.InterfaceC20451214tX
    public final boolean N2(Function1<? super Boolean, Unit> callback, Function1<? super Integer, Unit> repairedDBState, boolean z) {
        Pair pair;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(repairedDBState, "repairedDBState");
        kotlin.Pair<Long, Long> pairG3 = getIMDBManager().g3();
        this.g = new Pair<>(pairG3.getFirst(), pairG3.getSecond());
        this.f = z;
        logi("reconstructDB start");
        HashMap map = new HashMap();
        long jJ3 = getIMDBManager().j3();
        map.put("db_size", this.g.first);
        map.put("wal_size", this.g.second);
        map.put("free_space", Long.valueOf(jJ3));
        o3("startReconstruct", "", map, true);
        this.k = callback;
        boolean zG3 = g3();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isLogin = ");
        sb.append(this.h);
        sb.append(", inReconstruct = ");
        sb.append(this.i);
        sb.append(", allowSpReset = ");
        sb.append(zG3);
        sb.append(", isContinueReconstruct = ");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        if (this.h && !this.i) {
            this.i = true;
            this.j = System.currentTimeMillis();
            logi("startReconstruct");
            if (!z) {
                IMDBManager iMDBManager = getIMDBManager();
                iMDBManager.getClass();
                List<BaseIMDBHelper> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(iMDBManager.c, iMDBManager.d);
                listMutableListOf.addAll(iMDBManager.k3());
                Object second = "";
                boolean z2 = true;
                for (BaseIMDBHelper baseIMDBHelper : listMutableListOf) {
                    baseIMDBHelper.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("reconstructDb splitDb start name=");
                    sb2.append(baseIMDBHelper.E3());
                    baseIMDBHelper.logi(StringBuilderCache.release(sb2));
                    baseIMDBHelper.close();
                    kotlin.Pair pair2 = new kotlin.Pair(Boolean.TRUE, "");
                    if (z2 && ((Boolean) pair2.getFirst()).booleanValue()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (((CharSequence) pair2.getSecond()).length() > 0) {
                        second = pair2.getSecond();
                    }
                }
                if (z2) {
                    iMDBManager.b = 0L;
                    IMClient iMClient = iMDBManager.getIMClient();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listMutableListOf, 10));
                    Iterator it = listMutableListOf.iterator();
                    while (it.hasNext()) {
                        String strE3 = ((BaseIMDBHelper) it.next()).E3();
                        iMDBManager.getIMPerfMonitor().y3(strE3, "reconstruct");
                        arrayList.add(strE3);
                    }
                    iMClient.reconstruct((List<String>) arrayList, (Function1<Integer, Unit>) repairedDBState);
                }
                kotlin.Pair pair3 = new kotlin.Pair(Boolean.valueOf(z2), second);
                pair = new Pair(pair3.getFirst(), pair3.getSecond());
            } else {
                pair = new Pair(Boolean.TRUE, "");
                getDbReconstructUtils().g3(getSPUtils().n3(), repairedDBState);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(", reconstructDB = ");
            sb3.append(pair.first);
            sb3.append(", reason = ");
            sb3.append((String) pair.second);
            logi(StringBuilderCache.release(sb3));
            Boolean bool = (Boolean) pair.first;
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append(", reconstructDB = false");
        logi(StringBuilderCache.release(sb4));
        j3(strRelease, false, true);
        return false;
    }

    public final void o3(String str, String str2, Map map, boolean z) {
        String str3;
        Map linkedHashMap = map;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        if (!linkedHashMap.containsKey("continue_reconstruct")) {
            linkedHashMap.put("continue_reconstruct", Boolean.valueOf(this.f));
        }
        IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
        if (z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        iMPerfMonitor.D3(str, str3, true, true, str2, false, linkedHashMap);
    }
}
