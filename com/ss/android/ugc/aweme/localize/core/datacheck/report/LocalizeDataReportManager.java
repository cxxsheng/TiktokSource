package com.ss.android.ugc.aweme.localize.core.datacheck.report;

import O.O;
import X.C376790EjC;
import X.C376850EjI;
import X.C376870EjK;
import X.C376950EjS;
import X.InterfaceC377340Ek5;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeCoroutineTools;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeUtils;
import com.ss.android.ugc.aweme.localize.core.access.TableConfigHelper;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService;
import com.ss.android.ugc.aweme.localize.service.tabledefine.SyncMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* loaded from: classes54.dex */
public final class LocalizeDataReportManager {
    public static final LocalizeDataReportManager LIZ = new LocalizeDataReportManager();
    public static final Map<String, Job> LIZIZ = new ConcurrentHashMap();
    public static final Map<String, Boolean> LIZJ = new ConcurrentHashMap();

    public static void LIZ() {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        ((C376950EjS) LocalizeLog.LIZJ.getValue()).LIZ(C376870EjK.LIZIZ, "cancelAllJob");
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Job.DefaultImpls.cancel$default((Job) ((Map.Entry) it.next()).getValue(), (CancellationException) null, 1, (Object) null);
        }
        ((ConcurrentHashMap) LIZIZ).clear();
    }

    public static void LJFF() {
        if (LocalizeUtils.LIZJ() && !OutAbilityKt.LIZIZ().getConfig().LJ()) {
            LIZ();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List listLIZIZ = TableConfigHelper.LIZIZ();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listLIZIZ) {
                ILocalizeTableDefineService iLocalizeTableDefineService = (ILocalizeTableDefineService) obj;
                String tableName = iLocalizeTableDefineService.getConfig().LIZ;
                Intrinsics.checkNotNullParameter(tableName, "tableName");
                if (C376850EjI.LIZJ(tableName) && iLocalizeTableDefineService.getConfig().LIZJ == SyncMode.Single) {
                    arrayList3.add(obj);
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                String str = ((ILocalizeTableDefineService) it.next()).getConfig().LIZ;
                long jLJ = C376790EjC.LJ(str);
                if (jLJ > 0) {
                    long jLJ2 = OutAbilityKt.LIZ().LJ();
                    if (jLJ2 <= 0) {
                        jLJ2 = System.currentTimeMillis();
                    }
                    if (jLJ2 >= jLJ) {
                        arrayList.add(str);
                    }
                }
                arrayList2.add(str);
            }
            ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LocalizeLog.LIZ;
            LocalizeLog.LIZJ(O.C("scheduleAllTableReport, reportNowItems:", CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(243), 31, null)));
            BuildersKt__Builders_commonKt.launch$default(LocalizeCoroutineTools.LIZ(), null, null, new LocalizeDataReportManager$scheduleAllSingleRequestTableReport$4(arrayList, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(LocalizeCoroutineTools.LIZ(), null, null, new LocalizeDataReportManager$scheduleAllSingleRequestTableReport$5(arrayList2, null), 3, null);
        }
    }

    public static void LIZLLL(List tables) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        if (!LocalizeUtils.LIZJ() || OutAbilityKt.LIZIZ().getConfig().LJ()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LocalizeCoroutineTools.LIZ(), null, null, new LocalizeDataReportManager$reportNow$1(tables, null), 3, null);
    }

    public static void LJI(String str) {
        long j;
        Job jobLaunch$default;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        Job job = (Job) concurrentHashMap.get(str);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        long jLJ = C376790EjC.LJ(str);
        long jLJ2 = OutAbilityKt.LIZ().LJ();
        if (jLJ2 <= 0) {
            jLJ2 = System.currentTimeMillis();
        }
        if (jLJ > 0 && jLJ2 < jLJ) {
            j = jLJ - jLJ2;
        } else {
            j = 0;
        }
        ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap2 = LocalizeLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scheduleTableForNextReport ");
        sb.append(str);
        sb.append(", reportAt:");
        sb.append(jLJ);
        sb.append(", waitTime:");
        sb.append(j);
        LocalizeLog.LIZJ(StringBuilderCache.release(sb));
        if (j > 0 && (jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(LocalizeCoroutineTools.LIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LocalizeDataReportManager$scheduleTableForNextReport$1(j, str, null), 2, null)) != null) {
            concurrentHashMap.put(str, jobLaunch$default);
        }
    }

    public static boolean LIZIZ(long j, String str) {
        if (j <= 0) {
            return false;
        }
        long jLIZIZ = C376790EjC.LIZIZ(str);
        long jLIZLLL = OutAbilityKt.LIZIZ().getConfig().LIZLLL() * 1000;
        if (jLIZIZ != 0 && Math.abs(j - jLIZIZ) <= jLIZLLL) {
            return false;
        }
        return true;
    }

    public static void LIZJ(long j, String table) {
        Intrinsics.checkNotNullParameter(table, "table");
        long j2 = 0;
        if (LIZIZ(j, table)) {
            long jLJ = OutAbilityKt.LIZ().LJ();
            if (jLJ <= 0) {
                jLJ = System.currentTimeMillis();
            }
            if (j >= jLJ) {
                j2 = j;
            }
        }
        ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LocalizeLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(table);
        sb.append(", rememberNextReportAt, ");
        sb.append(j);
        sb.append(" -> ");
        sb.append(j2);
        LocalizeLog.LIZJ(StringBuilderCache.release(sb));
        C376790EjC.LJIIIZ(j2, table);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.lang.String r18, boolean r19, kotlin.coroutines.Continuation<? super kotlin.Result<X.C376860EjJ>> r20) {
        /*
            Method dump skipped, instructions count: 727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.datacheck.report.LocalizeDataReportManager.LJ(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
