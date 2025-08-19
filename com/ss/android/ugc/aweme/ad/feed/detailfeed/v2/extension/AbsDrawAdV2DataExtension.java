package com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension;

import X.C0M2K;
import X.C19O0;
import X.InterfaceC21574319Oo;
import X.InterfaceC2264641Ddj;
import android.app.Activity;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ab.DrawV2FullscreenAb;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public abstract class AbsDrawAdV2DataExtension extends CommonDataExtension<AdDetailFeedParam, List<? extends Aweme>> {
    public static final C19O0 Companion = new Object() { // from class: X.19O0
    };
    public final AtomicBoolean hasMore = new AtomicBoolean(true);

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension", f = "AbsDrawAdV2DataExtension.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "doRefresh$suspendImpl", n = {"$this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension$doRefresh$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbsDrawAdV2DataExtension.doRefresh$suspendImpl(AbsDrawAdV2DataExtension.this, (Continuation<? super List<? extends Aweme>>) this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension", f = "AbsDrawAdV2DataExtension.kt", i = {0}, l = {69}, m = "requestAndProcess", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension$requestAndProcess$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430181 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2430181(Continuation<? super C2430181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AbsDrawAdV2DataExtension.this.requestAndProcess(false, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        return doLoadMore$suspendImpl(this, continuation);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        return doRefresh$suspendImpl(this, continuation);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    public abstract Object requestAweme(boolean z, Continuation<? super List<Aweme>> continuation);

    public final AtomicBoolean getHasMore() {
        return this.hasMore;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return this.hasMore.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void markAdScene(List<? extends Aweme> list) {
        String str;
        AdDetailFeedRewardModel adDetailFeedRewardModel = ((AdDetailFeedParam) getFeedParam()).getAdDetailFeedRewardModel();
        if (adDetailFeedRewardModel != null && adDetailFeedRewardModel.isV2()) {
            if (DrawV2FullscreenAb.INSTANCE.get()) {
                str = "DRAW_REWARD_AD_V2_FULL";
            } else {
                str = "DRAW_REWARD_AD_V2";
            }
        } else {
            str = "DRAW_REWARD_AD";
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) it.next());
            if (awemeRawAdLIZIZ != null) {
                awemeRawAdLIZIZ.adSceneMark = str;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC21574319Oo interfaceC21574319Oo = (InterfaceC21574319Oo) LazyKt__LazyJVMKt.lazy(new ALambdaS178S1100000_1((Activity) getDetailFeedContext().getActivity(), "key_ad_detail_reward_callback", 7)).getValue();
        if (interfaceC21574319Oo != null) {
            ((AdDetailFeedParam) getFeedParam()).setAdDetailFeedCallback(interfaceC21574319Oo);
        }
        C0M2K.LIZIZ(getDetailFeedContext().getActivity(), "key_ad_detail_reward_callback");
        return super.onInit(view);
    }

    public static /* synthetic */ Object doLoadMore$suspendImpl(AbsDrawAdV2DataExtension absDrawAdV2DataExtension, Continuation<? super List<? extends Aweme>> continuation) {
        return absDrawAdV2DataExtension.requestAndProcess(true, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object doRefresh$suspendImpl(com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension r5, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension.AnonymousClass1
            if (r0 == 0) goto L4f
            r4 = r6
            com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension$doRefresh$1 r4 = (com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension.AnonymousClass1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4f
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L40
            if (r1 != r0) goto L60
            java.lang.Object r5 = r4.L$0
            com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension r5 = (com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension) r5
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            java.util.List r3 = (java.util.List) r3
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L55
            java.lang.String r1 = "AbsDrawAdV2DataExtension"
            java.lang.String r0 = "doRefresh empty."
            com.ss.android.ugc.aweme.ad.base.log.AdALogHelper.LIZJ(r1, r0)
            kotlin.jvm.internal.ALambdaS875S0100000_44 r1 = new kotlin.jvm.internal.ALambdaS875S0100000_44
            r0 = 99
            r1.<init>(r5, r0)
            X.C415601cl.LIZ(r1)
            return r3
        L40:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.label = r0
            r0 = 0
            java.lang.Object r3 = r5.requestAndProcess(r0, r4)
            if (r3 != r2) goto L26
            return r2
        L4f:
            com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension$doRefresh$1 r4 = new com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension$doRefresh$1
            r4.<init>(r6)
            goto L12
        L55:
            kotlin.jvm.internal.ALambdaS875S0100000_44 r1 = new kotlin.jvm.internal.ALambdaS875S0100000_44
            r0 = 100
            r1.<init>(r5, r0)
            X.C415601cl.LIZ(r1)
            return r3
        L60:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension.doRefresh$suspendImpl(com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object requestAndProcess(boolean r6, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension.C2430181
            if (r0 == 0) goto L42
            r4 = r7
            com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension$requestAndProcess$1 r4 = (com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension.C2430181) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L42
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L32
            if (r1 != r0) goto L48
            java.lang.Object r0 = r4.L$0
            com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension r0 = (com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension) r0
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            java.util.List r3 = (java.util.List) r3
            com.ss.android.ugc.aweme.ad.feed.detailfeed.utils.DrawAdAwemeUtils.LIZ(r3)
            r0.markAdScene(r3)
            com.ss.android.ugc.aweme.ad.feed.detailfeed.utils.DrawAdAwemeUtils.LIZIZ(r3)
            return r3
        L32:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.label = r0
            java.lang.Object r3 = r5.requestAweme(r6, r4)
            if (r3 != r2) goto L40
            return r2
        L40:
            r0 = r5
            goto L26
        L42:
            com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension$requestAndProcess$1 r4 = new com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension$requestAndProcess$1
            r4.<init>(r7)
            goto L12
        L48:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.detailfeed.v2.extension.AbsDrawAdV2DataExtension.requestAndProcess(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
