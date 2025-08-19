package com.bytedance.ies.ugc.aweme.learning.detail;

import X.AbstractC2139508Jq;
import X.C0M0H;
import X.C1075160dyZ;
import X.C1AHU;
import X.C1AI3;
import X.InterfaceC2264641Ddj;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.ugc.aweme.learning.model.ExternalFlowType;
import com.bytedance.ies.ugc.aweme.learning.model.FlowType;
import com.bytedance.ies.ugc.aweme.learning.model.PullType;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LearningDetailDataExtension extends CommonDataExtension<DetailFeedParam, Aweme> implements Disposable, ViewPager.OnPageChangeListener {
    public static final C1AI3 Companion = new Object() { // from class: X.1AI3
    };
    public View debugLabel;
    public volatile int requestCount;
    public final /* synthetic */ C1075160dyZ $$delegate_0 = new C1075160dyZ();
    public boolean isFirstRequest = true;
    public int curScrollState = -1;
    public int movePosition = -1;
    public String moveDirection = "NONE";
    public final Lazy cacheList$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS300S0000000_4.get$arr$(118));

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.learning.detail.LearningDetailDataExtension", f = "LearningDetailDataExtension.kt", i = {0, 0}, l = {67}, m = "doRequest", n = {"this", "isFirst"}, s = {"L$0", "Z$0"})
    /* renamed from: com.bytedance.ies.ugc.aweme.learning.detail.LearningDetailDataExtension$doRequest$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LearningDetailDataExtension.this.doRequest(false, this);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        this.$$delegate_0.dispose();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return true;
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.$$delegate_0.isDisposed();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
    }

    public void register(Disposable disposable) {
        this.$$delegate_0.LIZ(disposable);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public void onDestroy() {
        super.onDestroy();
        dispose();
    }

    private final List<Aweme> getCacheList() {
        return (List) this.cacheList$delegate.getValue();
    }

    private final int getCurrentIndex() {
        return getFeedContext().feedDataContext().getCurrentPosition();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H c0m0h = new C0M0H();
        c0m0h.LIZJ = true;
        c0m0h.LIZLLL = true;
        return c0m0h;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        Aweme injectData = getInjectData();
        if (injectData == null) {
            return null;
        }
        return CollectionsKt__CollectionsKt.mutableListOf(injectData);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        return doRequest(true, continuation);
    }

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        C1075160dyZ c1075160dyZ = this.$$delegate_0;
        c1075160dyZ.getClass();
        c1075160dyZ.LIZ(disposable);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        boolean z = this.isFirstRequest;
        this.isFirstRequest = false;
        return doRequest(z, continuation);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        initScroll(view);
        return true;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
        this.curScrollState = i;
        if (i == 0) {
            this.moveDirection = "NONE";
        }
    }

    private final void initScroll(InterfaceC2264641Ddj interfaceC2264641Ddj) {
        VerticalViewPager verticalViewPagerLJFF = getFeedContext().feedViewPagerContext().LJFF();
        if ((verticalViewPagerLJFF instanceof AbstractC2139508Jq) && verticalViewPagerLJFF != null) {
            verticalViewPagerLJFF.LJFF(this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    private final C1AHU getRequestParams(boolean z) {
        PullType pullType;
        String aid;
        if (z) {
            pullType = PullType.REFRESH;
        } else {
            pullType = PullType.LOAD_MORE;
        }
        FlowType flowType = FlowType.INTERNAL;
        Aweme injectData = getInjectData();
        if (injectData == null || (aid = injectData.getAid()) == null) {
            aid = "";
        }
        return new C1AHU(pullType, flowType, 6, aid, z, ExternalFlowType.FULL_SCREEN, 0, Integer.valueOf(getFeedParam().getChannelId()), false, Integer.valueOf(this.requestCount), 320);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object buildFullLoadMoreData(List<? extends Aweme> list, Continuation<? super List<? extends Aweme>> continuation) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(currentFeedData());
        if (!getCacheList().isEmpty()) {
            arrayList.removeAll(getCacheList());
        }
        arrayList.addAll(list);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cf  */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doRequest(boolean r11, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r12) throws org.json.JSONException {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.bytedance.ies.ugc.aweme.learning.detail.LearningDetailDataExtension.AnonymousClass1
            if (r0 == 0) goto L26
            r3 = r12
            com.bytedance.ies.ugc.aweme.learning.detail.LearningDetailDataExtension$doRequest$1 r3 = (com.bytedance.ies.ugc.aweme.learning.detail.LearningDetailDataExtension.AnonymousClass1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L26
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r2 = r3.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r7 = 1
            if (r0 == 0) goto L34
            if (r0 != r7) goto L2c
            boolean r11 = r3.Z$0
            java.lang.Object r9 = r3.L$0
            com.bytedance.ies.ugc.aweme.learning.detail.LearningDetailDataExtension r9 = (com.bytedance.ies.ugc.aweme.learning.detail.LearningDetailDataExtension) r9
            goto L4f
        L26:
            com.bytedance.ies.ugc.aweme.learning.detail.LearningDetailDataExtension$doRequest$1 r3 = new com.bytedance.ies.ugc.aweme.learning.detail.LearningDetailDataExtension$doRequest$1
            r3.<init>(r12)
            goto L12
        L2c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L34:
            kotlin.ResultKt.throwOnFailure(r2)
            if (r11 == 0) goto L3b
            r0 = 1
            goto L3c
        L3b:
            r0 = 0
        L3c:
            X.1AHU r0 = r10.getRequestParams(r0)     // Catch: java.lang.Throwable -> L68
            r3.L$0 = r10     // Catch: java.lang.Throwable -> L68
            r3.Z$0 = r11     // Catch: java.lang.Throwable -> L68
            r3.label = r7     // Catch: java.lang.Throwable -> L68
            java.lang.Object r2 = X.C2181131AHs.LIZIZ(r0, r3)     // Catch: java.lang.Throwable -> L68
            if (r2 != r1) goto L4d
            return r1
        L4d:
            r9 = r10
            goto L52
        L4f:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Throwable -> L66
        L52:
            com.bytedance.ies.ugc.aweme.learning.model.FeedLearningResponse r2 = (com.bytedance.ies.ugc.aweme.learning.model.FeedLearningResponse) r2     // Catch: java.lang.Throwable -> L66
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r9.getFeedParam()     // Catch: java.lang.Throwable -> L66
            com.ss.android.ugc.aweme.detail.param.DetailFeedParam r0 = (com.ss.android.ugc.aweme.detail.param.DetailFeedParam) r0     // Catch: java.lang.Throwable -> L66
            int r0 = r0.getPageType()     // Catch: java.lang.Throwable -> L66
            java.util.List r8 = com.bytedance.ies.ugc.aweme.learning.utils.LearningDataManagerKt.LIZ(r2, r0)     // Catch: java.lang.Throwable -> L66
            kotlin.Result.m1866constructorimpl(r8)     // Catch: java.lang.Throwable -> L66
            goto L7c
        L66:
            r4 = move-exception
            goto L6a
        L68:
            r4 = move-exception
            r9 = r10
        L6a:
            java.lang.String r3 = "c.b.ie.u.aw.lea.de.lea8"
            java.lang.String r2 = "dore"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r8)
        L7c:
            int r0 = r9.requestCount
            int r0 = r0 + 1
            r9.requestCount = r0
            if (r11 == 0) goto Lcf
            java.lang.String r6 = "refresh"
        L86:
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r8)
            r5 = r0 ^ 1
            java.lang.Throwable r4 = kotlin.Result.m1869exceptionOrNullimpl(r8)
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r9.getFeedParam()
            int r0 = r0.getChannelId()
            java.lang.String r2 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "homepage_learn"
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r0 = "request_type"
            r3.put(r0, r6)
            if (r2 != 0) goto Lac
            java.lang.String r2 = "0"
        Lac:
            java.lang.String r0 = "tab_id"
            r3.put(r0, r2)
            java.lang.String r0 = "enter_from"
            r3.put(r0, r1)
            java.lang.String r0 = "is_inner"
            r3.put(r0, r7)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            if (r4 == 0) goto Lc5
            X.C1AHV.LIZ(r4, r2)
        Lc5:
            java.lang.String r1 = "learning_response_result"
            r0 = 0
            com.bytedance.apm.ApmAgent.monitorStatusAndEvent(r1, r5, r3, r0, r2)
            kotlin.ResultKt.throwOnFailure(r8)
            return r8
        Lcf:
            java.lang.String r6 = "load_more"
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.learning.detail.LearningDetailDataExtension.doRequest(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
        String str;
        if (this.curScrollState == 1) {
            if (i == getCurrentIndex() && f > 0.0f) {
                this.movePosition = i + 1;
                str = "DOWN";
            } else if (i < getCurrentIndex()) {
                this.movePosition = i;
                str = "UP";
            } else {
                this.movePosition = -1;
                str = "NONE";
            }
            this.moveDirection = str;
        }
    }
}
