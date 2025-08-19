package com.ss.android.ugc.aweme.usercenter.internal.logic;

import O.O;
import X.AbstractC380560EpH;
import X.C1141670fhq;
import X.C376460Eif;
import X.C378670EmE;
import X.C379350EnK;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterConfigDowngradeSettings;
import com.ss.android.ugc.aweme.usercenter.internal.model.SyncRequestType;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCRowStruct;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UCCoroutineTools;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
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
public final class UCReportManager {
    public static final UCReportManager LIZ = new UCReportManager();
    public static final Map<UCTable, Job> LIZIZ = new ConcurrentHashMap();
    public static final Map<UCTable, Boolean> LIZJ = new ConcurrentHashMap();

    public static void LIZ() {
        C379350EnK.LJ("cancelAllJob");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Job.DefaultImpls.cancel$default((Job) ((Map.Entry) it.next()).getValue(), (CancellationException) null, 1, (Object) null);
        }
        ((ConcurrentHashMap) LIZIZ).clear();
    }

    public static void LJI() {
        if (UserCenterUtils.LIZ() && !UserCenterConfigDowngradeSettings.LIZ().LJIIJ()) {
            LIZ();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            C376460Eif c376460Eif = UCTable.Companion;
            List listLIZ = C376460Eif.LIZ();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = ((ArrayList) listLIZ).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((UCTable) next).getConfig().LIZJ == SyncRequestType.Single) {
                    arrayList3.add(next);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                UCTable uCTable = (UCTable) it2.next();
                long jLJFF = C378670EmE.LJFF(uCTable);
                if (jLJFF > 0 && C1141670fhq.LIZ.LJ() >= jLJFF) {
                    arrayList.add(uCTable);
                } else {
                    arrayList2.add(uCTable);
                }
            }
            C379350EnK.LJ(O.C("scheduleAllTableReport, reportNowItems:", CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(318), 31, null)));
            BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), null, null, new UCReportManager$scheduleAllSingleRequestTableReport$4(arrayList, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), null, null, new UCReportManager$scheduleAllSingleRequestTableReport$5(arrayList2, null), 3, null);
        }
    }

    public static void LJ(List tables) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        if (!UserCenterUtils.LIZ() || UserCenterConfigDowngradeSettings.LIZ().LJIIJ()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), null, null, new UCReportManager$reportNow$1(tables, null), 3, null);
    }

    public static void LJII(UCTable uCTable) {
        long j;
        Job jobLaunch$default;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        Job job = (Job) concurrentHashMap.get(uCTable);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        long jLJFF = C378670EmE.LJFF(uCTable);
        long jLJ = C1141670fhq.LIZ.LJ();
        if (jLJFF > 0 && jLJ < jLJFF) {
            j = jLJFF - jLJ;
        } else {
            j = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scheduleTableForNextReport ");
        sb.append(uCTable);
        sb.append(", reportAt:");
        sb.append(jLJFF);
        sb.append(", waitTime:");
        sb.append(j);
        C379350EnK.LJ(StringBuilderCache.release(sb));
        if (j > 0 && (jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UCReportManager$scheduleTableForNextReport$1(j, uCTable, null), 2, null)) != null) {
            concurrentHashMap.put(uCTable, jobLaunch$default);
        }
    }

    public static void LIZIZ(UCRowStruct uCRowStruct, AbstractC380560EpH abstractC380560EpH) {
        if (abstractC380560EpH.LIZJ) {
            uCRowStruct.setOperationType(2);
        } else if (abstractC380560EpH.LIZ > 0) {
            uCRowStruct.setOperationType(1);
        } else {
            uCRowStruct.setOperationType(0);
        }
        if (uCRowStruct.getOperationType() != 0) {
            uCRowStruct.setModifyTime(abstractC380560EpH.LIZ);
        }
    }

    public static boolean LIZJ(UCTable uCTable, long j) {
        if (j <= 0) {
            return false;
        }
        long jLIZLLL = C378670EmE.LIZLLL(uCTable);
        long jLJIIIIZZ = UserCenterConfigDowngradeSettings.LIZ().LJIIIIZZ() * 1000;
        if (jLIZLLL != 0 && Math.abs(j - jLIZLLL) <= jLJIIIIZZ) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(UCTable table, long j) {
        long j2;
        Intrinsics.checkNotNullParameter(table, "table");
        if (LIZJ(table, j) && j >= C1141670fhq.LIZ.LJ()) {
            j2 = j;
        } else {
            j2 = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(table);
        sb.append(", rememberNextReportAt, ");
        sb.append(j);
        sb.append(" -> ");
        sb.append(j2);
        C379350EnK.LJ(StringBuilderCache.release(sb));
        C378670EmE.LJIIIZ(table, j2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(com.ss.android.ugc.aweme.usercenter.internal.model.UCTable r10, boolean r11, kotlin.coroutines.Continuation<? super kotlin.Result<com.ss.android.ugc.aweme.usercenter.internal.model.api.ReportResponse>> r12) {
        /*
            Method dump skipped, instructions count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.usercenter.internal.logic.UCReportManager.LJFF(com.ss.android.ugc.aweme.usercenter.internal.model.UCTable, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
