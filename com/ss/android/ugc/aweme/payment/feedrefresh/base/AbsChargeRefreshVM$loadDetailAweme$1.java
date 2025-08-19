package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import X.C1681230tk6;
import X.C1693640u47;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeRefreshVM$loadDetailAweme$1", f = "AbsChargeRefreshVM.kt", i = {}, l = {80, 88}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class AbsChargeRefreshVM$loadDetailAweme$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $adIndex;
    public final /* synthetic */ String $aid;
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ Map<String, String> $extra;
    public final /* synthetic */ FeedParam $feedParam;
    public final /* synthetic */ boolean $fromAdPay;
    public final /* synthetic */ boolean $fromPay;
    public final /* synthetic */ C1693640u47 $payResult;
    public Object L$0;
    public int label;
    public final /* synthetic */ C1681230tk6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsChargeRefreshVM$loadDetailAweme$1(C1681230tk6 c1681230tk6, Aweme aweme, C1693640u47 c1693640u47, String str, Map<String, String> map, FeedParam feedParam, boolean z, boolean z2, int i, Continuation<? super AbsChargeRefreshVM$loadDetailAweme$1> continuation) {
        super(2, continuation);
        this.this$0 = c1681230tk6;
        this.$aweme = aweme;
        this.$payResult = c1693640u47;
        this.$aid = str;
        this.$extra = map;
        this.$feedParam = feedParam;
        this.$fromPay = z;
        this.$fromAdPay = z2;
        this.$adIndex = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AbsChargeRefreshVM$loadDetailAweme$1(this.this$0, this.$aweme, this.$payResult, this.$aid, this.$extra, this.$feedParam, this.$fromPay, this.$fromAdPay, this.$adIndex, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.feedrefresh.base.AbsChargeRefreshVM$loadDetailAweme$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
