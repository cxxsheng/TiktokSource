package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.AbstractC1020990cZC;
import X.C01BN;
import X.C0G0D;
import X.C1011320cJb;
import X.C1020630cYc;
import X.C1020670cYg;
import X.C1020710cYk;
import X.C1020750cYo;
import X.C1022650cbs;
import X.C1031290cpo;
import X.C1269800j2V;
import X.C19343610fH;
import X.C19363210iR;
import X.C2396831IlS;
import X.C798902xU;
import X.C938320aPr;
import X.InterfaceC1020980cZB;
import X.InterfaceC1021000cZD;
import android.os.Handler;
import android.util.Log;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.SmartFeedReusingConfig;
import com.ss.android.ugc.aweme.experiment.SmartFeedReusingExperiment;
import com.ss.android.ugc.aweme.feed.experiment.StatisticsBackupPctSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.PageDataParam;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.handler.TetrisHandlerGroup;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS297S0300000_23;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes17.dex */
public final class HandlerQueryTypeHandler extends TetrisHandlerGroup<C1020750cYo<FeedItemList>, C1020630cYc> {
    public Handler H;
    public final String TAG;
    public int indexOfBatch;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler", f = "HandlerQueryTypeHandler.kt", i = {0, 0, 0, 0}, l = {78, 81}, m = "handle", n = {"this", "chain", "modelState", "data"}, s = {"L$0", "L$1", "L$2", "L$3"})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler$handle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HandlerQueryTypeHandler.this.handle(null, this);
        }
    }

    public final int getIndexOfBatch() {
        return this.indexOfBatch;
    }

    public HandlerQueryTypeHandler() {
        super(true);
        this.TAG = "FeedFetchModel";
        this.indexOfBatch = -1;
    }

    public final void setH(Handler handler) {
        this.H = handler;
    }

    private final void tryCheckUserCenterLocalData(FeedItemList feedItemList) {
        if (feedItemList == null) {
            return;
        }
        C2396831IlS.LIZIZ.LJIIIZ("feed", feedItemList.getItems());
    }

    private final void checkStatisticsInfo(final List<? extends Aweme> list) {
        StatisticsBackupPctSetting.LIZ.getClass();
        int iIntValue = ((Number) StatisticsBackupPctSetting.LIZIZ.getValue()).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedFetchModel start to check statisticsInfo, delay:");
        sb.append(iIntValue);
        CrashlyticsWrapper.log(4, "FeedBackupHelper", StringBuilderCache.release(sb));
        Task.delay(iIntValue).continueWith(new bolts.Continuation() { // from class: X.0FxL
            /* JADX WARN: Removed duplicated region for block: B:19:0x0066 A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:5:0x0023, B:7:0x0033, B:9:0x0039, B:12:0x0048, B:14:0x0055, B:31:0x00aa, B:34:0x00b2, B:36:0x00bc, B:38:0x00c2, B:39:0x00c5, B:41:0x00cb, B:19:0x0066, B:21:0x0073, B:23:0x0080, B:26:0x008f, B:28:0x009c, B:42:0x00ce), top: B:69:0x0023 }] */
            /* JADX WARN: Removed duplicated region for block: B:26:0x008f A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:5:0x0023, B:7:0x0033, B:9:0x0039, B:12:0x0048, B:14:0x0055, B:31:0x00aa, B:34:0x00b2, B:36:0x00bc, B:38:0x00c2, B:39:0x00c5, B:41:0x00cb, B:19:0x0066, B:21:0x0073, B:23:0x0080, B:26:0x008f, B:28:0x009c, B:42:0x00ce), top: B:69:0x0023 }] */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00bc A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:5:0x0023, B:7:0x0033, B:9:0x0039, B:12:0x0048, B:14:0x0055, B:31:0x00aa, B:34:0x00b2, B:36:0x00bc, B:38:0x00c2, B:39:0x00c5, B:41:0x00cb, B:19:0x0066, B:21:0x0073, B:23:0x0080, B:26:0x008f, B:28:0x009c, B:42:0x00ce), top: B:69:0x0023 }] */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00e7  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x01a0  */
            /* JADX WARN: Removed duplicated region for block: B:78:0x00ce A[SYNTHETIC] */
            @Override // bolts.Continuation
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object then(bolts.Task<java.lang.Void> r16) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
                /*
                    Method dump skipped, instructions count: 423
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C411040FxL.then(bolts.Task):java.lang.Object");
            }
        }, Task.BACKGROUND_EXECUTOR);
    }

    private final void tryInsertAlienCard(FeedItemList feedItemList) {
        List<Aweme> items;
        if (!C01BN.LIZ() && !C1011320cJb.LIZ && (items = feedItemList.getItems()) != null && !items.isEmpty()) {
            RelationService relationService = RelationService.INSTANCE;
            InterfaceC1020980cZB recFeedCardShowController = relationService.getRecFeedCardShowController();
            if (this.indexOfBatch == 0) {
                recFeedCardShowController.reset();
            }
            String strLIZ = recFeedCardShowController.LIZ(this.indexOfBatch, items);
            if (!Intrinsics.areEqual(strLIZ, C19343610fH.LIZIZ.LJIIL("homepage_hot")) && !Intrinsics.areEqual(strLIZ, relationService.getRecUserBigCardTypeKey("homepage_hot")) && Intrinsics.areEqual(strLIZ, "6099")) {
                C19363210iR.LIZIZ.LJIIL().LJI(items);
            }
        }
    }

    private final void tryInsertAlienCard(FeedItemList feedItemList, C1020630cYc c1020630cYc) {
        if (feedItemList == null) {
            return;
        }
        int listQueryType = c1020630cYc.getListQueryType();
        if (listQueryType != 1 && listQueryType != 2) {
            if (listQueryType == 4) {
                this.indexOfBatch++;
                tryInsertAlienCard(feedItemList);
                return;
            }
            return;
        }
        this.indexOfBatch = 0;
        tryInsertAlienCard(feedItemList);
    }

    public final void notifyPageDataChange(FeedItemList feedItemList, C1020630cYc model) {
        Intrinsics.checkNotNullParameter(feedItemList, "feedItemList");
        Intrinsics.checkNotNullParameter(model, "model");
        model.getClass();
        if (CollectionUtils.isEmpty(null)) {
            return;
        }
        final PageDataParam pageDataParam = new PageDataParam();
        pageDataParam.LJFF(Integer.valueOf(model.getListQueryType()));
        pageDataParam.LIZLLL(new ArrayList(feedItemList.getItems()));
        if (this.H == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "HandlerQueryTypeHandler_notifyPageDataChange_H");
            this.H = transmitHandler;
        }
        Handler handler = this.H;
        Intrinsics.checkNotNull(handler);
        handler.post(new Runnable() { // from class: X.0G66
            public CallbackRunnable _d_p;
            public final /* synthetic */ List<C0G67> a = null;

            @Override // java.lang.Runnable
            public final void run() {
                List<C0G67> list = this.a;
                Intrinsics.checkNotNull(list);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    List<C0G67> list2 = this.a;
                    Intrinsics.checkNotNull(list2);
                    C0G67 c0g67 = list2.get(i);
                    if (c0g67 != null) {
                        c0g67.LJJJJL(pageDataParam);
                    }
                }
            }
        });
    }

    private final void afterHandle(FeedItemList feedItemList, C1020630cYc c1020630cYc) {
        Aweme aweme;
        Aweme aweme2;
        FeedItemList data = c1020630cYc.getData();
        Intrinsics.checkNotNull(data);
        FeedItemList feedItemList2 = data;
        Intrinsics.checkNotNull(feedItemList);
        feedItemList2.setCursor(feedItemList.getCursor());
        if (feedItemList2.getMaxCursor() != 0) {
            feedItemList2.setMaxCursor(Math.min(feedItemList2.getMaxCursor(), feedItemList.getMaxCursor()));
        }
        if (feedItemList2.getMinCursor() != 0) {
            feedItemList2.setMinCursor(Math.max(feedItemList2.getMinCursor(), feedItemList.getMinCursor()));
        }
        feedItemList2.setPitayaType(feedItemList.getPitayaType());
        int size = C0G0D.LIZ(feedItemList2.getItems()).size();
        for (int i = 0; i < size; i++) {
            List<Aweme> items = feedItemList2.getItems();
            if (items != null && (aweme2 = items.get(i)) != null) {
                aweme2.setAwemePosition(i);
            }
            List<Aweme> items2 = feedItemList2.getItems();
            if (items2 != null && (aweme = items2.get(i)) != null) {
                aweme.originAwemePosition = i;
            }
        }
        if (c1020630cYc.getListQueryType() == 1) {
            C1031290cpo.LIZ.getClass();
            C1031290cpo.LIZIZ += C1031290cpo.LIZJ + 1;
            C1031290cpo.LIZJ = 0;
        }
        checkStatisticsInfo(C0G0D.LIZIZ(feedItemList.getItems()));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009a  */
    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup, X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList>, X.C1020630cYc> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler.AnonymousClass1
            if (r0 == 0) goto L9a
            r7 = r12
            com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler$handle$1 r7 = (com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler.AnonymousClass1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9a
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r2 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r8 = 2
            r9 = 1
            if (r0 == 0) goto L3c
            if (r0 == r9) goto L28
            if (r0 != r8) goto La1
            kotlin.ResultKt.throwOnFailure(r2)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            java.lang.Object r5 = r7.L$3
            com.ss.android.ugc.aweme.feed.model.FeedItemList r5 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r5
            java.lang.Object r1 = r7.L$2
            X.0cYc r1 = (X.C1020630cYc) r1
            java.lang.Object r11 = r7.L$1
            X.0cY9 r11 = (X.InterfaceC1020340cY9) r11
            java.lang.Object r0 = r7.L$0
            com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler r0 = (com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler) r0
            kotlin.ResultKt.throwOnFailure(r2)
            goto L81
        L3c:
            kotlin.ResultKt.throwOnFailure(r2)
            java.lang.Object r0 = r11.request()
            X.0cYo r0 = (X.C1020750cYo) r0
            java.lang.Object r1 = r11.LIZIZ()
            X.0cYc r1 = (X.C1020630cYc) r1
            DATA r5 = r0.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            com.ss.android.ugc.aweme.feed.model.FeedItemList r5 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r5
            r10.tryInsertAlienCard(r5, r1)
            X.0taw r0 = X.C1675550taw.LIZ
            java.util.List r4 = r5.getItems()
            int r3 = r1.getListQueryType()
            androidx.fragment.app.Fragment r2 = r1.b
            r0.getClass()
            java.lang.String r0 = "homepage_hot"
            X.C1675550taw.LIZJ(r0, r4, r3, r2)
            r10.tryCheckUserCenterLocalData(r5)
            r10.handleQueryType(r5, r1)
            r7.L$0 = r10
            r7.L$1 = r11
            r7.L$2 = r1
            r7.L$3 = r5
            r7.label = r9
            java.lang.Object r0 = r10.triggerChildren(r11, r7)
            if (r0 != r6) goto L80
            return r6
        L80:
            r0 = r10
        L81:
            r0.afterHandle(r5, r1)
            java.lang.Object r1 = r11.request()
            r0 = 0
            r7.L$0 = r0
            r7.L$1 = r0
            r7.L$2 = r0
            r7.L$3 = r0
            r7.label = r8
            java.lang.Object r0 = r11.LIZ(r1, r7)
            if (r0 != r6) goto L25
            return r6
        L9a:
            com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler$handle$1 r7 = new com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler$handle$1
            r7.<init>(r12)
            goto L12
        La1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void handleQueryType(FeedItemList data, C1020630cYc model) {
        List<Aweme> items;
        IAwemeService iAwemeServiceLJIJI;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(model, "model");
        int listQueryType = model.getListQueryType();
        if (listQueryType != 1) {
            if (listQueryType != 2) {
                if (listQueryType != 4) {
                    if (listQueryType == 8) {
                        C938320aPr.LIZIZ.LIZIZ(data, 30);
                        handleRearRefreshData(model, data, new ALambdaS297S0300000_23(this, data, model, 12));
                        return;
                    }
                    return;
                }
                C938320aPr.LIZIZ.LIZIZ(data, 28);
                if (model.getData() == null) {
                    String str = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("data error:");
                    sb.append(Log.getStackTraceString(new Throwable()));
                    CrashlyticsWrapper.log(6, str, StringBuilderCache.release(sb));
                    model.mData = data;
                } else {
                    AbstractC1020990cZC abstractC1020990cZC = model.i;
                    if (abstractC1020990cZC != null && abstractC1020990cZC.LIZ() != -1) {
                        FeedItemList data2 = model.getData();
                        Intrinsics.checkNotNull(data2);
                        FeedItemList originData = data2;
                        Intrinsics.checkNotNullParameter(originData, "originData");
                        InterfaceC1021000cZD interfaceC1021000cZD = abstractC1020990cZC.LIZ;
                        if (interfaceC1021000cZD != null) {
                            interfaceC1021000cZD.LIZ(originData, data);
                        }
                        List<Aweme> items2 = originData.getItems();
                        if (items2 != null) {
                            items2.addAll(C0G0D.LIZIZ(data.getItems()));
                        }
                        originData.setHasMore(originData.getHasMore() & data.getHasMore());
                    } else {
                        FeedItemList data3 = model.getData();
                        Intrinsics.checkNotNull(data3);
                        List<Aweme> items3 = data3.getItems();
                        if (items3 != null) {
                            items3.addAll(C0G0D.LIZIZ(data.getItems()));
                        }
                        FeedItemList data4 = model.getData();
                        Intrinsics.checkNotNull(data4);
                        FeedItemList data5 = model.getData();
                        Intrinsics.checkNotNull(data5);
                        data4.setHasMore(data5.getHasMore() & data.getHasMore());
                    }
                    C1020710cYk c1020710cYk = C1269800j2V.LIZJ;
                    if (c1020710cYk == null || !c1020710cYk.LIZIZ()) {
                        C1020670cYg c1020670cYgLJJJJLL = model.LJJJJLL();
                        FeedItemList data6 = model.getData();
                        Intrinsics.checkNotNull(data6);
                        data6.getItems();
                        data.getItems();
                        model.getCurrentIndex();
                        c1020670cYgLJJJJLL.getClass();
                    }
                }
                notifyPageDataChange(data, model);
                return;
            }
            C938320aPr.LIZIZ.LIZIZ(data, 29);
            List<Aweme> items4 = data.getItems();
            if (items4 != null) {
                List<Aweme> items5 = model.getItems();
                if (items5 == null) {
                    items5 = CollectionsKt__CollectionsKt.emptyList();
                }
                items4.addAll(items5);
            }
            FeedItemList data7 = model.getData();
            Intrinsics.checkNotNull(data7);
            data7.setItems(data.getItems());
            notifyPageDataChange(data, model);
            return;
        }
        FeedItemList data8 = model.getData();
        if (data8 != null && (items = data8.getItems()) != null && items.size() > 0 && (iAwemeServiceLJIJI = AwemeService.LJIJI()) != null) {
            iAwemeServiceLJIJI.LIZ(new ArrayList(items));
        }
        model.mData = data;
        notifyPageDataChange(data, model);
        C938320aPr.LIZIZ.LIZIZ(data, 27);
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v11, types: [T, java.util.ArrayList] */
    private final void filterUnconsumedItems(List<? extends Aweme> list, Function1<? super List<Integer>, Unit> function1) {
        boolean z;
        Object objCreateFailure;
        Integer[] weights;
        SmartFeedReusingConfig smartFeedReusingConfig = (SmartFeedReusingConfig) SmartFeedReusingExperiment.LIZ.getValue();
        if (smartFeedReusingConfig != null && (weights = smartFeedReusingConfig.getWeights()) != null && weights.length != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && smartFeedReusingConfig.getMaxKeepCount() > 0) {
            final int threshold = smartFeedReusingConfig.getThreshold();
            Integer[] weights2 = smartFeedReusingConfig.getWeights();
            Intrinsics.checkNotNull(weights2);
            ArrayList arrayList = new ArrayList(weights2.length);
            int i = 0;
            for (Integer num : weights2) {
                i++;
                arrayList.add(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(num.intValue())));
            }
            Map<Integer, Integer> map = MapsKt__MapsKt.toMap(arrayList);
            ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
            if (iCommonFeedServiceLJJJ != null) {
                iCommonFeedServiceLJJJ.LJIIL();
                FeedEvaluateServiceImpl feedEvaluateServiceImpl = FeedEvaluateServiceImpl.LIZ;
                if (feedEvaluateServiceImpl != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(Scene.SCENE_SERVICE, "refresh");
                    linkedHashMap.put("unread_count", String.valueOf(list.size()));
                    for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ratio_");
                        sb.append(entry.getKey().intValue());
                        linkedHashMap.put(StringBuilderCache.release(sb), String.valueOf(entry.getValue().intValue()));
                    }
                    try {
                        objCreateFailure = feedEvaluateServiceImpl.LIZ("refresh", list, map);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pre.msg.HandlerQueryTypeHandler", "filterUnconsumedItems", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        linkedHashMap.put("status", "0");
                        String message = thM1869exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, message);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_feed_evaluate_result", linkedHashMap, "com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler", "com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler", "filterUnconsumedItems", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "0");
                        function1.invoke(null);
                        return;
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    List list2 = (List) objCreateFailure;
                    if (list2 != null && list2.size() == list.size()) {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = new ArrayList();
                        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        objectRef2.element = new ArrayList();
                        Sequence sequenceSortedWith = SequencesKt___SequencesKt.sortedWith(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.mapIndexed(CollectionsKt___CollectionsKt.asSequence(list2), (HandlerQueryTypeHandler$filterUnconsumedItems$keepItems$1) new Function2<Integer, Integer, Pair<? extends Integer, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler$filterUnconsumedItems$keepItems$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Integer> invoke(Integer num2, Integer num3) {
                                return TuplesKt.to(Integer.valueOf(num3.intValue()), Integer.valueOf(num2.intValue()));
                            }
                        }), new Function1<Pair<? extends Integer, ? extends Integer>, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler$filterUnconsumedItems$keepItems$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends Integer, ? extends Integer> pair) {
                                boolean z2;
                                Pair<? extends Integer, ? extends Integer> it = pair;
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (it.getFirst().intValue() >= threshold) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                return Boolean.valueOf(z2);
                            }
                        }), new Comparator() { // from class: X.02CD
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t2, T t3) {
                                return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t3).getFirst(), (Integer) ((Pair) t2).getFirst());
                            }
                        });
                        int iCount = SequencesKt___SequencesKt.count(sequenceSortedWith);
                        SequencesKt___SequencesKt.onEach(sequenceSortedWith, new ALambdaS477S0200000_4(objectRef, (Ref.ObjectRef<List<Integer>>) this, (HandlerQueryTypeHandler) 30));
                        Sequence sequenceFilterIndexed = SequencesKt___SequencesKt.filterIndexed(sequenceSortedWith, new ALambdaS946S0100000_9(smartFeedReusingConfig, 12));
                        SequencesKt___SequencesKt.onEach(sequenceFilterIndexed, new ALambdaS477S0200000_4(objectRef2, (Ref.ObjectRef<List<Integer>>) this, (HandlerQueryTypeHandler) 31));
                        List list3 = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(sequenceFilterIndexed, (HandlerQueryTypeHandler$filterUnconsumedItems$keepItems$7) new Function1<Pair<? extends Integer, ? extends Integer>, Integer>() { // from class: com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler$filterUnconsumedItems$keepItems$7
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Integer invoke(Pair<? extends Integer, ? extends Integer> pair) {
                                Pair<? extends Integer, ? extends Integer> it = pair;
                                Intrinsics.checkNotNullParameter(it, "it");
                                return it.getSecond();
                            }
                        }));
                        linkedHashMap.put("status", ProfileManager.VERSION);
                        linkedHashMap.put("validate_indexs", CollectionsKt___CollectionsKt.joinToString$default((Iterable) objectRef.element, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        linkedHashMap.put("final_indexs", CollectionsKt___CollectionsKt.joinToString$default((Iterable) objectRef2.element, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        linkedHashMap.put("validate_count", String.valueOf(iCount));
                        linkedHashMap.put("final_count", String.valueOf(list3.size()));
                        linkedHashMap.put("max_keep_count", String.valueOf(smartFeedReusingConfig.getMaxKeepCount()));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_feed_evaluate_result", linkedHashMap, "com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler", "com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler", "filterUnconsumedItems", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "0");
                        function1.invoke(list3);
                        return;
                    }
                    linkedHashMap.put("status", "0");
                    linkedHashMap.put(MiPushCommandMessage.KEY_REASON, "return size not match");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_feed_evaluate_result", linkedHashMap, "com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler", "com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler", "filterUnconsumedItems", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "0");
                    function1.invoke(null);
                    return;
                }
            }
            function1.invoke(null);
            return;
        }
        function1.invoke(null);
    }

    private final void handleRearRefreshData(C1020630cYc c1020630cYc, FeedItemList feedItemList, final Function0<Unit> function0) {
        final List<Aweme> items;
        final C1022650cbs c1022650cbsLJJJJZ = c1020630cYc.LJJJJZ();
        FeedItemList data = c1020630cYc.getData();
        if (data != null) {
            items = data.getItems();
        } else {
            items = null;
        }
        final List<Aweme> items2 = feedItemList.getItems();
        if (c1022650cbsLJJJJZ != null && items != null && items2 != null) {
            final int i = c1022650cbsLJJJJZ.LIZ + 1;
            if (i >= items.size()) {
                c1022650cbsLJJJJZ.LIZ = RangesKt___RangesKt.coerceAtLeast(items.size() - 1, 0);
                items.addAll(items2);
                function0.invoke();
                return;
            } else {
                final List<Aweme> listLIZ = C798902xU.LIZ(items.subList(i, items.size()));
                filterUnconsumedItems(listLIZ, new Function1<List<? extends Integer>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.presenter.msghandler.HandlerQueryTypeHandler.handleRearRefreshData.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Integer> list) {
                        List<? extends Integer> list2 = list;
                        int i2 = c1022650cbsLJJJJZ.LIZ + 1;
                        if (i2 < items.size()) {
                            List<Aweme> list3 = items;
                            List<Aweme> listSubList = list3.subList(i2, list3.size());
                            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                            if (iAwemeServiceLJIJI != null) {
                                iAwemeServiceLJIJI.LIZ(new ArrayList(listSubList));
                            }
                            listSubList.clear();
                            if (list2 != null) {
                                Iterator<? extends Integer> it = list2.iterator();
                                while (it.hasNext()) {
                                    int iIntValue = it.next().intValue();
                                    int i3 = i;
                                    if (iIntValue + i3 >= i2 && iIntValue < i3 - 1) {
                                        items.add(listLIZ.get(iIntValue));
                                    }
                                }
                            }
                            items.addAll(items2);
                            function0.invoke();
                        } else {
                            c1022650cbsLJJJJZ.LIZ = RangesKt___RangesKt.coerceAtLeast(items.size() - 1, 0);
                            items.addAll(items2);
                            function0.invoke();
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
        }
        function0.invoke();
    }
}
