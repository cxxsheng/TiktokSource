package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh;

import X.AbstractC1861480yQp;
import X.C1859830yOA;
import X.C1862000yRf;
import X.InterfaceC503730JiS;
import X.InterfaceC504900JkL;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.consult.rips.IMConsultCustomBoxInteract;
import com.ss.android.ugc.aweme.im.consult.rips.IMConsultStaffBoxInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.CSBBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.WorkBenchSessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class MsgTabDotDowngradeTask implements InterfaceC504900JkL {
    public final InterfaceC503730JiS a;
    public final Fragment b;
    public final ConcurrentHashMap<String, SessionInteract> c;

    @Override // X.InterfaceC504900JkL
    public final void i1(boolean z) {
    }

    @Override // X.InterfaceC504900JkL
    public final void onDestroy() {
    }

    @Override // X.InterfaceC504900JkL
    public final void onPause() {
    }

    @Override // X.InterfaceC504900JkL
    public final void onResume() {
    }

    @Override // X.InterfaceC504900JkL
    public final void update(List<? extends SessionInteract> readOnlySortedSessionList) {
        Intrinsics.checkNotNullParameter(readOnlySortedSessionList, "readOnlySortedSessionList");
    }

    @Override // X.InterfaceC504900JkL
    public final void onCreate() {
        PlatformAbility.LIZIZ.getAwemeNotice().LJIL(this.b, new Function1<List<? extends Integer>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh.MsgTabDotDowngradeTask.onCreate.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends Integer> list) {
                List<? extends Integer> downgradeDiffList = list;
                Intrinsics.checkNotNullParameter(downgradeDiffList, "downgradeDiffList");
                if (!downgradeDiffList.isEmpty()) {
                    TraceLog traceLog = new TraceLog(System.currentTimeMillis());
                    traceLog.LIZIZ("MsgTabDotDowngradeTask_onCreate", true);
                    if (downgradeDiffList.contains(9901)) {
                        BaseSessionListLogic.Companion.getClass();
                        ConcurrentHashMap<String, BaseCellModel> concurrentHashMap = BaseSessionListLogic.businessSessionMapGlobal;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, BaseCellModel> entry : concurrentHashMap.entrySet()) {
                            Integer cardType = entry.getValue().getCardType();
                            if (cardType != null && cardType.intValue() == 20001) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        if (!linkedHashMap.isEmpty()) {
                            BaseSessionListLogic.Companion.LJIILIIL(CollectionsKt___CollectionsKt.toMutableList(linkedHashMap.values()), traceLog);
                        }
                    }
                    if (downgradeDiffList.contains(106)) {
                        C1859830yOA.LJIIIIZZ().getClass();
                        AbstractC1861480yQp abstractC1861480yQpLJII = C1859830yOA.LJII("work_bench_cell_session_id");
                        if (abstractC1861480yQpLJII != null && (abstractC1861480yQpLJII instanceof WorkBenchSessionInteract)) {
                            C1859830yOA.LJIIIIZZ().getClass();
                            C1859830yOA.LJIIL(abstractC1861480yQpLJII, traceLog);
                        }
                    }
                    if (downgradeDiffList.contains(99201)) {
                        C1859830yOA.LJIIIIZZ().getClass();
                        AbstractC1861480yQp abstractC1861480yQpLJII2 = C1859830yOA.LJII("csb_box");
                        if (abstractC1861480yQpLJII2 != null && (abstractC1861480yQpLJII2 instanceof CSBBoxSessionInteract)) {
                            C1859830yOA.LJIIIIZZ().getClass();
                            C1859830yOA.LJIIL(abstractC1861480yQpLJII2, traceLog);
                        }
                    }
                    if (downgradeDiffList.contains(99003)) {
                        C1859830yOA.LJIIIIZZ().getClass();
                        AbstractC1861480yQp abstractC1861480yQpLJII3 = C1859830yOA.LJII("consult_staff_box");
                        if (abstractC1861480yQpLJII3 != null && (abstractC1861480yQpLJII3 instanceof IMConsultStaffBoxInteract)) {
                            C1859830yOA.LJIIIIZZ().getClass();
                            C1859830yOA.LJIIL(abstractC1861480yQpLJII3, traceLog);
                        }
                        C1859830yOA.LJIIIIZZ().getClass();
                        AbstractC1861480yQp abstractC1861480yQpLJII4 = C1859830yOA.LJII("cusser_custom_box");
                        if (abstractC1861480yQpLJII4 != null && (abstractC1861480yQpLJII4 instanceof IMConsultCustomBoxInteract)) {
                            C1859830yOA.LJIIIIZZ().getClass();
                            C1859830yOA.LJIIL(abstractC1861480yQpLJII4, traceLog);
                        }
                    }
                    if (downgradeDiffList.contains(99001)) {
                        BaseSessionListLogic.Companion.getClass();
                        ConcurrentHashMap<String, BaseCellModel> concurrentHashMap2 = BaseSessionListLogic.businessSessionMapGlobal;
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        for (Map.Entry<String, BaseCellModel> entry2 : concurrentHashMap2.entrySet()) {
                            Integer cardType2 = entry2.getValue().getCardType();
                            if (cardType2 != null && cardType2.intValue() == 10001) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        if (!linkedHashMap2.isEmpty()) {
                            BaseSessionListLogic.Companion.LJIILIIL(CollectionsKt___CollectionsKt.toMutableList(linkedHashMap2.values()), traceLog);
                        }
                    }
                    Iterator<T> it = downgradeDiffList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((Number) next).intValue() >= 99001) {
                            if (next != null) {
                                Collection<SessionInteract> collectionValues = MsgTabDotDowngradeTask.this.c.values();
                                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : collectionValues) {
                                    if (obj instanceof IMSessionInteract) {
                                        arrayList.add(obj);
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    Object next2 = it2.next();
                                    AtomicInteger atomicInteger = C1862000yRf.LIZ;
                                    if (downgradeDiffList.contains(Integer.valueOf(C1862000yRf.LJFF(((IMSessionInteract) next2).LJIJI())))) {
                                        arrayList2.add(next2);
                                    }
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("MsgTabDotDowngradeTask start refresh request with ");
                                sb.append(arrayList2.size());
                                sb.append(" items");
                                NoticeSessionUtilsKt.LIZLLL("ripsSession/batchRefresh", StringBuilderCache.release(sb));
                                MsgTabDotDowngradeTask.this.a.batchRefresh(arrayList2, "MsgTabDotDowngradeTask");
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC504900JkL
    public final void j1(List<? extends SessionInteract> allSessionList, List<? extends SessionInteract> list) {
        Intrinsics.checkNotNullParameter(allSessionList, "allSessionList");
    }

    public MsgTabDotDowngradeTask(SessionListLogic refreshHelper, FragmentActivity activity, Fragment messageFragment, ConcurrentHashMap sessionInteracts) {
        Intrinsics.checkNotNullParameter(refreshHelper, "refreshHelper");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(messageFragment, "messageFragment");
        Intrinsics.checkNotNullParameter(sessionInteracts, "sessionInteracts");
        this.a = refreshHelper;
        this.b = messageFragment;
        this.c = sessionInteracts;
    }
}
