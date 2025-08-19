package com.ss.android.ugc.aweme.feed.model.coordinator;

import X.C1023310ccw;
import X.C1023340ccz;
import X.C1023550cdK;
import X.C1023860cdp;
import X.C19353610gt;
import X.C2254131D4m;
import androidx.fragment.app.Fragment;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.data.processor.FTFeedRequestInsertAidPriority;
import com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FTFeedFlowCoordinator implements IFTFeedLoadCacheProxy, IFTFeedSendRequestProxy {
    public final Fragment fragment;
    public IFTFeedLoadCacheProxy loadCacheProxy;
    public final Lazy loadDataDelegate$delegate;
    public final Lazy processors$delegate;
    public IFTFeedSendRequestProxy sendRequestProxy;

    public final FTFeedLoadDataDelegate LIZLLL() {
        return (FTFeedLoadDataDelegate) this.loadDataDelegate$delegate.getValue();
    }

    public final Set<IFTFeedProcessor> LJ() {
        return (Set) this.processors$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.model.coordinator.IFTFeedSendRequestProxy
    public final boolean Q0() {
        IFTFeedSendRequestProxy iFTFeedSendRequestProxy = this.sendRequestProxy;
        if (iFTFeedSendRequestProxy != null) {
            return iFTFeedSendRequestProxy.Q0();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.coordinator.IFTFeedSendRequestProxy
    public final List<FamiliarFeed> getItems() {
        IFTFeedSendRequestProxy iFTFeedSendRequestProxy = this.sendRequestProxy;
        if (iFTFeedSendRequestProxy != null) {
            return iFTFeedSendRequestProxy.getItems();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.coordinator.IFTFeedSendRequestProxy
    public final boolean hasMore() {
        IFTFeedSendRequestProxy iFTFeedSendRequestProxy = this.sendRequestProxy;
        if (iFTFeedSendRequestProxy != null) {
            return iFTFeedSendRequestProxy.hasMore();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.coordinator.IFTFeedSendRequestProxy
    public final Pair<String, FTFeedRequestInsertAidPriority> LIZ() {
        int priority;
        FTFeedRequestInsertAidPriority second;
        C1023340ccz.LJ(this, "buildInsertAwemeRequestParam");
        Set<IFTFeedProcessor> setLJ = LJ();
        Pair<String, FTFeedRequestInsertAidPriority> pair = null;
        if (setLJ != null) {
            for (IFTFeedProcessor iFTFeedProcessor : setLJ) {
                Pair<String, FTFeedRequestInsertAidPriority> pairLIZ = iFTFeedProcessor.LIZ();
                if (pairLIZ != null) {
                    if (pair != null && (second = pair.getSecond()) != null) {
                        priority = second.getPriority();
                    } else {
                        priority = UserPublishActiveness.INVALID_VALUE;
                    }
                    if (priority > pairLIZ.getSecond().getPriority()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("insert high priority request aid: ");
                        sb.append(pairLIZ.getFirst());
                        C1023340ccz.LJI(iFTFeedProcessor, StringBuilderCache.release(sb));
                        pair = pairLIZ;
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("low priority request aid is ignored: ");
                        sb2.append(pairLIZ.getFirst());
                        C1023340ccz.LJI(iFTFeedProcessor, StringBuilderCache.release(sb2));
                    }
                }
            }
        }
        return pair;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.coordinator.IFTFeedLoadCacheProxy
    public final void LJJIJIL(FTFeedLoadCacheProxyParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        IFTFeedLoadCacheProxy iFTFeedLoadCacheProxy = this.loadCacheProxy;
        if (iFTFeedLoadCacheProxy != null) {
            iFTFeedLoadCacheProxy.LJJIJIL(param);
        }
    }

    public FTFeedFlowCoordinator(FeedFamiliarFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.processors$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(532));
        this.loadDataDelegate$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS854S0100000_23(this, 368));
    }

    public final void LIZIZ(C1023310ccw context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishResponse, listQueryType: ");
        sb.append(context.LIZ);
        sb.append(", isSuccess: ");
        sb.append(context.LIZIZ);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        Set<IFTFeedProcessor> setLJ = LJ();
        if (setLJ != null) {
            Iterator<T> it = setLJ.iterator();
            while (it.hasNext()) {
                ((IFTFeedProcessor) it.next()).LJFF(context);
            }
        }
    }

    public final void LIZJ(FTFeedRefreshParam requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        C1023340ccz.LJ(this, "firstRefresh");
        final FTFeedLoadDataDelegate fTFeedLoadDataDelegateLIZLLL = LIZLLL();
        fTFeedLoadDataDelegateLIZLLL.getClass();
        final String strLIZJ = requestParam.LIZJ();
        final FamiliarFeedStashType familiarFeedStashTypeLIZJ = C1023550cdK.LIZJ(requestParam);
        final int iLIZIZ = requestParam.LIZIZ();
        C2254131D4m.LIZ.getClass();
        C2254131D4m.LJFF(familiarFeedStashTypeLIZJ, "first_enter");
        Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedLoadDataDelegate$loadPreloadAndRefreshInner$1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C19353610gt.LIZJ("homepage_familiar").LJFF();
                FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
                FeedDrawStatistics.LJIIIZ();
                return C1023550cdK.LIZLLL(familiarFeedStashTypeLIZJ);
            }
        }, ThreadPoolHelper.getIOExecutor()).continueWith(new Continuation() { // from class: com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedLoadDataDelegate$loadPreloadAndRefreshInner$2
            @Override // bolts.Continuation
            public final Object then(Task task) {
                List<FamiliarFeed> arrayList;
                FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
                FeedDrawStatistics.LJIIJ();
                Collection collection = (Collection) task.getResult();
                if (collection != null && !collection.isEmpty()) {
                    arrayList = (List) task.getResult();
                } else {
                    arrayList = new ArrayList<>();
                }
                fTFeedLoadDataDelegateLIZLLL.LIZIZ(familiarFeedStashTypeLIZJ, arrayList, strLIZJ, iLIZIZ);
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public final void LJI(IFTFeedLoadCacheProxy loadCacheProxy, IFTFeedSendRequestProxy sendRequestProxy) {
        Intrinsics.checkNotNullParameter(loadCacheProxy, "loadCacheProxy");
        Intrinsics.checkNotNullParameter(sendRequestProxy, "sendRequestProxy");
        C1023340ccz.LJ(this, "setProxy");
        this.loadCacheProxy = loadCacheProxy;
        this.sendRequestProxy = sendRequestProxy;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.coordinator.IFTFeedSendRequestProxy
    public final boolean LJJIJLIJ(int i, C1023860cdp familiarFeedParam) {
        Intrinsics.checkNotNullParameter(familiarFeedParam, "familiarFeedParam");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestFeed, listQueryType: ");
        sb.append(i);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        IFTFeedSendRequestProxy iFTFeedSendRequestProxy = this.sendRequestProxy;
        if (iFTFeedSendRequestProxy != null) {
            return iFTFeedSendRequestProxy.LJJIJLIJ(i, familiarFeedParam);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0089 -> B:11:0x0038). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(X.C1023310ccw r13, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends java.util.List<X.C1023360cd1>, ? extends java.util.List<? extends kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Boolean>>>> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator$insertCustomData$1
            if (r0 == 0) goto La5
            r8 = r14
            com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator$insertCustomData$1 r8 = (com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator$insertCustomData$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La5
            int r2 = r2 - r1
            r8.label = r2
        L12:
            java.lang.Object r1 = r8.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r7 = 1
            if (r0 == 0) goto L8c
            if (r0 != r7) goto Lac
            java.lang.Object r2 = r8.L$5
            com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor r2 = (com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor) r2
            java.lang.Object r0 = r8.L$4
            java.util.Iterator r0 = (java.util.Iterator) r0
            java.lang.Object r4 = r8.L$3
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r3 = r8.L$2
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r13 = r8.L$1
            X.0ccw r13 = (X.C1023310ccw) r13
            java.lang.Object r5 = r8.L$0
            kotlin.ResultKt.throwOnFailure(r1)
        L38:
            kotlin.Pair r1 = (kotlin.Pair) r1
            if (r1 == 0) goto L6b
            java.lang.Object r11 = r1.getFirst()
            java.util.List r11 = (java.util.List) r11
            if (r11 == 0) goto L6b
            java.lang.StringBuilder r10 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r6 = "insertCustomData: "
            r10.append(r6)
            int r6 = r11.size()
            r10.append(r6)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r10)
            X.C1023340ccz.LJI(r2, r6)
            r3.addAll(r11)
            java.lang.Object r2 = r1.getSecond()
            if (r2 == 0) goto L6b
            java.lang.Object r1 = r1.getSecond()
            r4.add(r1)
        L6b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lb5
            java.lang.Object r2 = r0.next()
            com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor r2 = (com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor) r2
            r8.L$0 = r5
            r8.L$1 = r13
            r8.L$2 = r3
            r8.L$3 = r4
            r8.L$4 = r0
            r8.L$5 = r2
            r8.label = r7
            java.lang.Object r1 = r2.LJ(r13, r8)
            if (r1 != r9) goto L38
            return r9
        L8c:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Set r0 = r12.LJ()
            if (r0 == 0) goto Lb4
            java.util.Iterator r0 = r0.iterator()
            r5 = r12
            goto L6b
        La5:
            com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator$insertCustomData$1 r8 = new com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator$insertCustomData$1
            r8.<init>(r12, r14)
            goto L12
        Lac:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lb4:
            r5 = r12
        Lb5:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "insertCustomData, listQueryType: "
            r1.<init>(r0)
            int r0 = r13.LIZ
            r1.append(r0)
            java.lang.String r0 = ", all insert custom data: "
            r1.append(r0)
            int r0 = r3.size()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            X.C1023340ccz.LJ(r5, r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator.LJFF(X.0ccw, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
