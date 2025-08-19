package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C0X9Z;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.SendDanmakuCompat$matchArchiveVideo$1", f = "SendDanmakuCompat.kt", i = {0}, l = {81, 84}, m = "invokeSuspend", n = {"isLandscape"}, s = {"Z$0"})
/* loaded from: classes14.dex */
public final class SendDanmakuCompat$matchArchiveVideo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ C0X9Z this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendDanmakuCompat$matchArchiveVideo$1(C0X9Z c0x9z, Aweme aweme, Continuation<? super SendDanmakuCompat$matchArchiveVideo$1> continuation) {
        super(2, continuation);
        this.this$0 = c0x9z;
        this.$aweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SendDanmakuCompat$matchArchiveVideo$1(this.this$0, this.$aweme, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            java.lang.String r5 = "danmaku_pub_done"
            java.lang.String r1 = ""
            r2 = 2
            r9 = 1
            if (r0 == 0) goto L39
            if (r0 == r9) goto L76
            if (r0 != r2) goto Le1
            kotlin.ResultKt.throwOnFailure(r13)
        L15:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r0 = r13.booleanValue()
            if (r0 != 0) goto L36
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.$aweme
            java.lang.String r0 = r0.getAid()
            r1.append(r0)
            java.lang.String r0 = " add watch later failed"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)
        L36:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L39:
            kotlin.ResultKt.throwOnFailure(r13)
            X.0X9Z r0 = r12.this$0
            X.0XAI r0 = r0.LIZJ
            boolean r4 = r0.isLandScape()
            X.0X9Z r0 = r12.this$0
            X.0XAI r0 = r0.LIZJ
            java.lang.String r7 = r0.getEventType()
            if (r7 != 0) goto L4f
            r7 = r1
        L4f:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.$aweme
            java.lang.String r6 = r0.getAid()
            if (r6 != 0) goto L58
            r6 = r1
        L58:
            r0 = 0
            X.C1450605fJ.LIZ(r7, r5, r6, r0)
            com.bytedance.keva.Keva r0 = X.C848220X9d.LIZ
            X.0X9Z r0 = r12.this$0
            androidx.fragment.app.Fragment r0 = r0.LIZ
            androidx.fragment.app.FragmentActivity r6 = r0.requireActivity()
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            r12.Z$0 = r4
            r12.label = r9
            java.lang.Object r13 = X.C848220X9d.LIZ(r6, r4, r12)
            if (r13 != r3) goto L7b
            return r3
        L76:
            boolean r4 = r12.Z$0
            kotlin.ResultKt.throwOnFailure(r13)
        L7b:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r0 = r13.booleanValue()
            if (r0 == 0) goto L36
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "adding "
            r6.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.$aweme
            java.lang.String r0 = r0.getAid()
            r6.append(r0)
            java.lang.String r0 = " to watchlater"
            r6.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)
            X.1Awd r6 = X.C2199921Awd.LIZIZ
            X.0X9Z r0 = r12.this$0
            androidx.fragment.app.Fragment r0 = r0.LIZ
            android.content.Context r7 = r0.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = r12.$aweme
            r10 = r4 ^ 1
            kotlin.Pair[] r4 = new kotlin.Pair[r2]
            X.0X9Z r0 = r12.this$0
            X.0XAI r0 = r0.LIZJ
            if (r0 == 0) goto Lc3
            java.lang.String r0 = r0.getEventType()
            if (r0 == 0) goto Lc3
            r1 = r0
        Lc3:
            java.lang.String r0 = "enter_from"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 0
            r4[r0] = r1
            java.lang.String r0 = "enter_method"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r5)
            r4[r9] = r0
            java.util.Map r11 = kotlin.collections.MapsKt.mapOf(r4)
            r12.label = r2
            java.lang.Object r13 = r6.LIZ(r7, r8, r9, r10, r11, r12)
            if (r13 != r3) goto L15
            return r3
        Le1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.SendDanmakuCompat$matchArchiveVideo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
