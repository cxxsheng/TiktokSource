package com.ss.android.ugc.aweme.usercenter.internal.logic;

import X.AbstractC380560EpH;
import X.C376460Eif;
import X.C378670EmE;
import X.C379350EnK;
import X.C379820Eo5;
import X.C379860Eo9;
import X.C379910EoE;
import X.C379990EoM;
import X.C380000EoN;
import X.C380160Eod;
import X.C380170Eoe;
import X.C380380Eoz;
import X.C380390Ep0;
import X.C380400Ep1;
import X.C380410Ep2;
import X.C380420Ep3;
import X.C380430Ep4;
import X.C380440Ep5;
import X.C381410Eqe;
import X.C381530Eqq;
import X.InterfaceC379550Ene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.experiment.LocalDataCenterSettings;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterAndroidDowngradeSettings;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.MixRowData;
import com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UCCoroutineTools;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import com.ss.android.ugc.aweme.usercenter.model.PrivacyIdlModel;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class UCReportRowManager {
    public static final UCReportRowManager LIZ = new UCReportRowManager();
    public static final ConcurrentHashSet<UCTable> LIZIZ = new ConcurrentHashSet<>();

    public static void LIZJ(String reportTable) {
        Intrinsics.checkNotNullParameter(reportTable, "reportTable");
        if (UserCenterAndroidDowngradeSettings.LIZ().LIZIZ() == 1) {
            return;
        }
        UCTable.Companion.getClass();
        UCTable uCTableLIZIZ = C376460Eif.LIZIZ(reportTable);
        if (uCTableLIZIZ == null) {
            return;
        }
        if (!uCTableLIZIZ.isTableAndUCEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uCTableLIZIZ.getIdlTableName());
            sb.append(" disabled");
            C379350EnK.LJ(StringBuilderCache.release(sb));
            return;
        }
        ConcurrentHashSet<UCTable> concurrentHashSet = LIZIZ;
        if (concurrentHashSet.contains(uCTableLIZIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(uCTableLIZIZ.getIdlTableName());
            sb2.append(", already has report task");
            C379350EnK.LJ(StringBuilderCache.release(sb2));
            concurrentHashSet.add(uCTableLIZIZ);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("current time = ");
        sb3.append(UserCenterUtils.LIZJ());
        sb3.append(", last report time = ");
        sb3.append(C378670EmE.LIZLLL(uCTableLIZIZ));
        sb3.append(", interval = ");
        sb3.append(LocalDataCenterSettings.LIZ().LJ());
        C379350EnK.LJ(StringBuilderCache.release(sb3));
        if (UserCenterUtils.LIZJ() - C378670EmE.LIZLLL(uCTableLIZIZ) >= TimeUnit.SECONDS.toMillis(LocalDataCenterSettings.LIZ().LJ())) {
            LIZIZ(uCTableLIZIZ);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(uCTableLIZIZ.getIdlTableName());
        sb4.append(", not satisfied frequency");
        C379350EnK.LJ(StringBuilderCache.release(sb4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v45, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v22, types: [kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r3v12, types: [kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.ss.android.ugc.aweme.usercenter.model.PrivacyIdlModel] */
    public static void LIZIZ(UCTable uCTable) {
        ?? arrayList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uCTable.getIdlTableName());
        sb.append(", start report");
        C379350EnK.LJ(StringBuilderCache.release(sb));
        C378670EmE.LJII(uCTable, UserCenterUtils.LIZJ());
        Continuation continuation = null;
        continuation = null;
        continuation = null;
        continuation = null;
        continuation = null;
        continuation = null;
        continuation = null;
        continuation = null;
        continuation = null;
        switch (C379910EoE.LIZ[uCTable.ordinal()]) {
            case 1:
                List<C380420Ep3> listLIZLLL = TableStorageIns.LIZ.LIZJ().LJ().LIZLLL();
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
                for (C380420Ep3 from : listLIZLLL) {
                    MixRowData mixRowData = new MixRowData(0, null, null, null, null, null);
                    Intrinsics.checkNotNullParameter(from, "from");
                    PrivacyIdlModel privacyIdlModel = new PrivacyIdlModel();
                    privacyIdlModel.setOriginUid(from.LIZLLL);
                    mixRowData.setBlock(privacyIdlModel);
                    LIZ.getClass();
                    LIZ(mixRowData, from);
                    arrayList.add(mixRowData);
                }
                break;
            case 2:
                List<C380380Eoz> listLIZLLL2 = TableStorageIns.LIZ.LJIIL().LJ().LIZLLL();
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL2, 10));
                for (C380380Eoz c380380Eoz : listLIZLLL2) {
                    ?? r6 = continuation;
                    MixRowData mixRowData2 = new MixRowData(0, r6, r6, r6, r6, r6);
                    mixRowData2.setReverseBlock(C380160Eod.LJII(c380380Eoz));
                    LIZ.getClass();
                    LIZ(mixRowData2, c380380Eoz);
                    arrayList.add(mixRowData2);
                    continuation = r6;
                }
                break;
            case 3:
                List<C380440Ep5> listLIZLLL3 = TableStorageIns.LIZ.LJIIJ().LJ().LIZLLL();
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL3, 10));
                for (C380440Ep5 from2 : listLIZLLL3) {
                    MixRowData mixRowData3 = new MixRowData(0, null, null, null, null, null);
                    Intrinsics.checkNotNullParameter(from2, "from");
                    PrivacyIdlModel privacyIdlModel2 = new PrivacyIdlModel();
                    privacyIdlModel2.setOriginUid(from2.LIZLLL);
                    mixRowData3.setNotShow(privacyIdlModel2);
                    LIZ.getClass();
                    LIZ(mixRowData3, from2);
                    arrayList.add(mixRowData3);
                }
                break;
            case 4:
                List<C380430Ep4> listLIZLLL4 = TableStorageIns.LIZ.LJIIIZ().LJ().LIZLLL();
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL4, 10));
                for (C380430Ep4 from3 : listLIZLLL4) {
                    MixRowData mixRowData4 = new MixRowData(0, null, null, null, null, null);
                    Intrinsics.checkNotNullParameter(from3, "from");
                    PrivacyIdlModel privacyIdlModel3 = new PrivacyIdlModel();
                    privacyIdlModel3.setOriginUid(from3.LIZLLL);
                    mixRowData4.setNotOtherShow(privacyIdlModel3);
                    LIZ.getClass();
                    LIZ(mixRowData4, from3);
                    arrayList.add(mixRowData4);
                }
                break;
            case 5:
                List<C380390Ep0> listLIZLLL5 = TableStorageIns.LIZ.LJIILIIL().LJ().LIZLLL();
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL5, 10));
                for (C380390Ep0 c380390Ep0 : listLIZLLL5) {
                    MixRowData mixRowData5 = new MixRowData(0, null, null, null, null, null);
                    mixRowData5.setReverseNotOtherShow(C380170Eoe.LJII(c380390Ep0));
                    LIZ.getClass();
                    LIZ(mixRowData5, c380390Ep0);
                    arrayList.add(mixRowData5);
                }
                break;
            case 6:
                List<C380410Ep2> listLIZLLL6 = TableStorageIns.LIZ.LJIIIIZZ().LJ().LIZLLL();
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL6, 10));
                for (C380410Ep2 c380410Ep2 : listLIZLLL6) {
                    MixRowData mixRowData6 = new MixRowData(0, null, null, null, null, null);
                    mixRowData6.setMate(C379860Eo9.LJII(c380410Ep2));
                    LIZ.getClass();
                    LIZ(mixRowData6, c380410Ep2);
                    arrayList.add(mixRowData6);
                }
                break;
            case 7:
                List<C381410Eqe> listLIZLLL7 = TableStorageIns.LIZ.LIZIZ().LJ().LIZLLL();
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL7, 10));
                for (C381410Eqe c381410Eqe : listLIZLLL7) {
                    MixRowData mixRowData7 = new MixRowData(0, null, null, null, null, null);
                    mixRowData7.setBasicUserV2(C381530Eqq.LJII(c381410Eqe));
                    LIZ.getClass();
                    LIZ(mixRowData7, c381410Eqe);
                    arrayList.add(mixRowData7);
                }
                break;
            case 8:
                InterfaceC379550Ene<?, ?> interfaceC379550EneLJII = TableStorageIns.LIZ.LJII(UCTable.FAMILIAR_CONFIDENCE);
                if (!(interfaceC379550EneLJII instanceof C379990EoM) || interfaceC379550EneLJII == null) {
                    interfaceC379550EneLJII = (C379820Eo5) TableStorageIns.LIZLLL.getValue();
                }
                List<C380400Ep1> listLIZLLL8 = interfaceC379550EneLJII.LJ().LIZLLL();
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL8, 10));
                for (C380400Ep1 c380400Ep1 : listLIZLLL8) {
                    MixRowData mixRowData8 = new MixRowData(0, null, null, null, null, null);
                    mixRowData8.setFamiliarConfidence(C380000EoN.LJII(c380400Ep1));
                    LIZ.getClass();
                    LIZ(mixRowData8, c380400Ep1);
                    arrayList.add(mixRowData8);
                }
                break;
            default:
                arrayList = CollectionsKt__CollectionsKt.emptyList();
                break;
        }
        if (arrayList.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(uCTable);
            sb2.append(", cancel, table is empty");
            C379350EnK.LJ(StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(uCTable);
        sb3.append(", start, count=");
        sb3.append(arrayList.size());
        C379350EnK.LJ(StringBuilderCache.release(sb3));
        BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), continuation, continuation, new UCReportRowManager$realReport$1(uCTable, arrayList, continuation), 3, continuation);
    }

    public static void LIZ(MixRowData mixRowData, AbstractC380560EpH abstractC380560EpH) {
        int i;
        if (abstractC380560EpH.LIZJ) {
            i = 2;
        } else if (abstractC380560EpH.LIZ > 0) {
            i = 1;
        } else {
            i = 0;
        }
        mixRowData.setRowOp(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(int r19, int r20, com.ss.android.ugc.aweme.usercenter.internal.model.UCTable r21, java.util.List<com.ss.android.ugc.aweme.usercenter.internal.model.api.MixRowData> r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.usercenter.internal.logic.UCReportRowManager.LIZLLL(int, int, com.ss.android.ugc.aweme.usercenter.internal.model.UCTable, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
