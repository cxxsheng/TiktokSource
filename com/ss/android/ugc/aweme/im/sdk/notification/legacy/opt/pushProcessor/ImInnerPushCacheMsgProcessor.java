package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushProcessor;

import X.C1705330uMy;
import X.C2246251CpA;
import X.C2246271CpC;
import X.C2246341CpJ;
import X.C2246391CpO;
import X.C2246811Cq4;
import X.C559630LqQ;
import X.InterfaceC2246311CpG;
import Y.ACallableS139S0200000_48;
import Y.AComparatorS66S0000000_12;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContentBuilder;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushProcessor.ImInnerPushCacheMsgProcessor;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushProcessor.ImInnerPushCacheMsgProcessor$addImAsbInnerPushRequest$1;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.ImPushCheckStage;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushOptExp;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.utils.ProcessUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ImInnerPushCacheMsgProcessor {
    public final InterfaceC2246311CpG LIZ;
    public final CopyOnWriteArrayList<C2246341CpJ> LIZIZ;
    public boolean LIZJ;
    public final IInnerPushService LIZLLL;

    public ImInnerPushCacheMsgProcessor(C2246251CpA manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = manager;
        this.LIZIZ = new CopyOnWriteArrayList<>();
        this.LIZLLL = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
    }

    public final void LIZ(List<Message> listUpdate) {
        Intrinsics.checkNotNullParameter(listUpdate, "listUpdate");
        if (InnerPushOptExp.INSTANCE.optImPushThread()) {
            AhaUtil.Companion.getClass();
            if (UIUtils.isInUIThread()) {
                ImTask.callInBackground("ImInnerPushCacheMsgProcessor_onUpdateMsg", new ACallableS139S0200000_48(this, listUpdate, 7));
                return;
            }
        }
        if (!IMInternalService.createIIMInternalServicebyMonsterPlugin(false).isImReduction()) {
            DefaultFlavorService.LIZIZ().isImReduction();
            ProcessUtil processUtil = ProcessUtil.INSTANCE;
            if (!processUtil.isMainProcess()) {
                IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushCacheMsgProcessor_onUpdateMsg push notice in invalid process", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("processName", processUtil.getCurrentProcessName())));
                return;
            }
            Iterator<C2246341CpJ> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                C2246341CpJ next = it.next();
                for (Message message : listUpdate) {
                    if (Intrinsics.areEqual(next.a.getUuid(), message.getUuid())) {
                        next.a = message;
                        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushCacheMsgProcessor_onUpdateMsg success", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("msgID", Long.valueOf(message.getMsgId()))));
                    }
                }
            }
            for (Message message2 : listUpdate) {
                if (C1705330uMy.LIZLLL(message2) && CommonExtKt.LJJJJ(message2) && !CommonExtKt.LJJJJI(message2) && CommonExtKt.LJJJLIIL(message2)) {
                    C2246251CpA c2246251CpA = C2246251CpA.a;
                    List<Message> listOrigin = CollectionsKt__CollectionsJVMKt.listOf(message2);
                    ReceiveMsgExtra receiveMsgExtra = new ReceiveMsgExtra();
                    c2246251CpA.getClass();
                    Intrinsics.checkNotNullParameter(listOrigin, "listOrigin");
                    C2246251CpA.b.LIZJ(listOrigin, 0, receiveMsgExtra);
                }
            }
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushCacheMsgProcessor_onUpdateMsg onUpdateMsg can not update for settings", null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(final boolean z, final boolean z2, final boolean z3, final TraceLog traceLog) {
        Message message;
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        if (this.LIZIZ.isEmpty()) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LIZIZ.size() > 0) {
            message = this.LIZIZ.get(0).a;
        } else {
            message = null;
        }
        CheckResult checkResultLIZ = C2246811Cq4.LIZ(message, new C2246391CpO(ImPushCheckStage.EVADE_BEFORE_CACHE_SHOW, null, false, 6));
        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushCacheMsgProcessor_showAggregatedNotification evade check", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ)), TuplesKt.to("callPath", traceLog.LIZ()), TuplesKt.to("checkResult", checkResultLIZ.toString())));
        if (checkResultLIZ.getPass()) {
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            Object[] array = this.LIZIZ.toArray();
            Arrays.sort(array);
            int length = array.length;
            for (int i = 0; i < length; i++) {
                if (this.LIZIZ.size() > i) {
                    this.LIZIZ.set(i, array[i]);
                }
            }
            final ArrayList arrayList = new ArrayList(this.LIZIZ);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C2246341CpJ) it.next()).a);
            }
            C2246811Cq4.LIZJ(arrayList2, new C2246391CpO(ImPushCheckStage.FILTER_BEFORE_CACHE_SHOW, null, false, 6), new Function2<List<? extends Message>, CheckResult, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushProcessor.ImInnerPushCacheMsgProcessor$showAggregatedNotification$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends Message> list, CheckResult checkResult) {
                    NotificationContent notificationContentLIZ;
                    int i2;
                    List<? extends Message> filteredList = list;
                    CheckResult checkResult2 = checkResult;
                    Intrinsics.checkNotNullParameter(filteredList, "filteredList");
                    Intrinsics.checkNotNullParameter(checkResult2, "checkResult");
                    ImInnerPushCacheMsgProcessor imInnerPushCacheMsgProcessor = this.this$0;
                    IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(imInnerPushCacheMsgProcessor.LIZLLL, imInnerPushCacheMsgProcessor.LIZIZ.get(0).a, "stage_pre_request", System.currentTimeMillis() - jCurrentTimeMillis, checkResult2, null, 16, null);
                    final Map<String, Integer> mapLIZLLL = this.this$0.LIZ.LIZLLL();
                    if (filteredList.isEmpty()) {
                        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushCacheMsgProcessor_showAggregatedNotification filter empty", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opID", Long.valueOf(traceLog.LIZ))));
                        this.this$0.LIZIZ.clear();
                        mapLIZLLL.clear();
                        ImInnerPushCacheMsgProcessor imInnerPushCacheMsgProcessor2 = this.this$0;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("过滤，");
                        sb.append(checkResult2.getReason());
                        StringBuilderCache.release(sb);
                        imInnerPushCacheMsgProcessor2.getClass();
                    } else {
                        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(filteredList, new AComparatorS66S0000000_12(7));
                        ArrayList<C2246341CpJ> arrayList3 = arrayList;
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                        Iterator it2 = listSortedWith.iterator();
                        while (true) {
                            notificationContentLIZ = null;
                            C2246341CpJ c2246341CpJ = null;
                            if (!it2.hasNext()) {
                                break;
                            }
                            Message message2 = (Message) it2.next();
                            Iterator<C2246341CpJ> it3 = arrayList3.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                C2246341CpJ next = it3.next();
                                if (Intrinsics.areEqual(next.a, message2)) {
                                    c2246341CpJ = next;
                                    break;
                                }
                            }
                            C2246341CpJ c2246341CpJ2 = c2246341CpJ;
                            if (c2246341CpJ2 != null) {
                                i2 = c2246341CpJ2.b;
                            } else {
                                i2 = -1;
                            }
                            arrayList4.add(new C2246341CpJ(message2, i2));
                        }
                        final ArrayList arrayList5 = new ArrayList(arrayList4);
                        if (InnerPushOptExp.INSTANCE.optImPushThread()) {
                            try {
                                C2246271CpC c2246271CpC = (C2246271CpC) NotificationContentBuilder.LIZIZ.getValue();
                                boolean z4 = z;
                                boolean z5 = this.this$0.LIZJ;
                                c2246271CpC.getClass();
                                notificationContentLIZ = C2246271CpC.LIZ(z4, arrayList5, mapLIZLLL, z5);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.pushProcessor.ImInnerPushCacheMsgProcessor$showAggregatedNotification$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                C559630LqQ.LJI(e, false, false, 14);
                            }
                            this.this$0.LIZIZ.clear();
                            mapLIZLLL.clear();
                            if (notificationContentLIZ != null) {
                                ImInnerPushCacheMsgProcessor imInnerPushCacheMsgProcessor3 = this.this$0;
                                boolean z6 = z2;
                                long j = jCurrentTimeMillis2;
                                boolean z7 = z3;
                                imInnerPushCacheMsgProcessor3.LIZ.LJ(notificationContentLIZ, new ImInnerPushCacheMsgProcessor$addImAsbInnerPushRequest$1(notificationContentLIZ, imInnerPushCacheMsgProcessor3, z6, j, traceLog, z7));
                            }
                        } else {
                            final boolean z8 = z;
                            final ImInnerPushCacheMsgProcessor imInnerPushCacheMsgProcessor4 = this.this$0;
                            Task taskCallInBackground = ImTask.callInBackground("ImInnerPushCacheMsgProcessor_showAggregatedNotification", new Callable() { // from class: X.1CpE
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    try {
                                        C2246271CpC c2246271CpC2 = (C2246271CpC) NotificationContentBuilder.LIZIZ.getValue();
                                        boolean z9 = z8;
                                        ArrayList<C2246341CpJ> arrayList6 = arrayList5;
                                        Map<String, Integer> map = mapLIZLLL;
                                        boolean z10 = imInnerPushCacheMsgProcessor4.LIZJ;
                                        c2246271CpC2.getClass();
                                        return C2246271CpC.LIZ(z9, arrayList6, map, z10);
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.no.leg.op.pushProcessor.ImInnerPushCacheMsgProcessor$showAggregatedNotification$2$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                        C559630LqQ.LJI(e2, false, false, 14);
                                        return null;
                                    }
                                }
                            });
                            final ImInnerPushCacheMsgProcessor imInnerPushCacheMsgProcessor5 = this.this$0;
                            final boolean z9 = z2;
                            final long j2 = jCurrentTimeMillis2;
                            final boolean z10 = z3;
                            final TraceLog traceLog2 = traceLog;
                            taskCallInBackground.continueWith(new Continuation() { // from class: X.1CpF
                                @Override // bolts.Continuation
                                public final Object then(Task task) {
                                    imInnerPushCacheMsgProcessor5.LIZIZ.clear();
                                    mapLIZLLL.clear();
                                    NotificationContent notificationContent = (NotificationContent) task.getResult();
                                    if (notificationContent != null) {
                                        ImInnerPushCacheMsgProcessor imInnerPushCacheMsgProcessor6 = imInnerPushCacheMsgProcessor5;
                                        boolean z11 = z9;
                                        long j3 = j2;
                                        boolean z12 = z10;
                                        imInnerPushCacheMsgProcessor6.LIZ.LJ(notificationContent, new ImInnerPushCacheMsgProcessor$addImAsbInnerPushRequest$1(notificationContent, imInnerPushCacheMsgProcessor6, z11, j3, traceLog2, z12));
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, Task.UI_THREAD_EXECUTOR);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(this.LIZLLL, this.LIZIZ.get(0).a, "stage_pre_request", System.currentTimeMillis() - jCurrentTimeMillis, checkResultLIZ, null, 16, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("规避，");
        sb.append(checkResultLIZ.getReason());
        StringBuilderCache.release(sb);
    }
}
