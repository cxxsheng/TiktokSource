package com.bytedance.android.livesdk.livecommerce.utils;

import androidx.core.view.MotionEventCompat;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.utils.ECPreloadGeckoChannelUtil$startPreload$1", f = "ECPreloadGeckoChannelUtil.kt", i = {1}, l = {MotionEventCompat.AXIS_GENERIC_15, 52}, m = "invokeSuspend", n = {"i"}, s = {"I$0"})
/* loaded from: classes45.dex */
public final class ECPreloadGeckoChannelUtil$startPreload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $channels;
    public int I$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECPreloadGeckoChannelUtil$startPreload$1(List<String> list, Continuation<? super ECPreloadGeckoChannelUtil$startPreload$1> continuation) {
        super(2, continuation);
        this.$channels = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECPreloadGeckoChannelUtil$startPreload$1(this.$channels, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r4 < 6) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002d -> B:7:0x0016). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 60000(0xea60, double:2.9644E-319)
            r5 = 2
            r0 = 1
            if (r1 == 0) goto L30
            if (r1 == r0) goto L3c
            if (r1 != r5) goto L4b
            int r4 = r7.I$0
            kotlin.ResultKt.throwOnFailure(r8)
        L16:
            java.util.List<java.lang.String> r1 = r7.$channels
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.ECPreloadGeckoChannelUtil.LIZIZ
            boolean r0 = com.bytedance.android.livesdk.livecommerce.utils.ECPreloadGeckoChannelUtil.LIZIZ(r0, r1)
            if (r0 != 0) goto L53
            int r4 = r4 + 1
            r0 = 6
            if (r4 >= r0) goto L53
        L25:
            r7.I$0 = r4
            r7.label = r5
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r2, r7)
            if (r0 != r6) goto L16
            return r6
        L30:
            kotlin.ResultKt.throwOnFailure(r8)
            r7.label = r0
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r2, r7)
            if (r0 != r6) goto L3f
            return r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
        L3f:
            java.util.List<java.lang.String> r1 = r7.$channels
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.ECPreloadGeckoChannelUtil.LIZIZ
            boolean r0 = com.bytedance.android.livesdk.livecommerce.utils.ECPreloadGeckoChannelUtil.LIZIZ(r0, r1)
            if (r0 != 0) goto L53
            r4 = 1
            goto L25
        L4b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L53:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.utils.ECPreloadGeckoChannelUtil$startPreload$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
