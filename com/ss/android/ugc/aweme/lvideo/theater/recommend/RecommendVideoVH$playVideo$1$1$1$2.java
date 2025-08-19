package com.ss.android.ugc.aweme.lvideo.theater.recommend;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH$playVideo$1$1$1$2", f = "RecommendVideoVH.kt", i = {0}, l = {261}, m = "invokeSuspend", n = {"countDownView"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class RecommendVideoVH$playVideo$1$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Boolean, Unit> $switchSceneAction;
    public int I$0;
    public int I$1;
    public Object L$0;
    public int label;
    public final /* synthetic */ RecommendVideoVH this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecommendVideoVH$playVideo$1$1$1$2(RecommendVideoVH recommendVideoVH, Function1<? super Boolean, Unit> function1, Continuation<? super RecommendVideoVH$playVideo$1$1$1$2> continuation) {
        super(2, continuation);
        this.this$0 = recommendVideoVH;
        this.$switchSceneAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendVideoVH$playVideo$1$1$1$2(this.this$0, this.$switchSceneAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0066 -> B:6:0x0017). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r7 = 0
            r3 = 1
            if (r0 == 0) goto L27
            if (r0 != r3) goto L69
            int r6 = r8.I$1
            int r5 = r8.I$0
            java.lang.Object r0 = r8.L$0
            android.widget.TextView r0 = (android.widget.TextView) r0
            kotlin.ResultKt.throwOnFailure(r9)
        L17:
            int r6 = r6 + 1
            if (r6 < r5) goto L41
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r8.$switchSceneAction
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            r1.invoke(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L27:
            kotlin.ResultKt.throwOnFailure(r9)
            com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH r0 = r8.this$0
            android.view.View r1 = r0.itemView
            r0 = 2131382283(0x7f0a500b, float:1.8384907E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            r0 = 2131398685(0x7f0a901d, float:1.8418174E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5 = 10
            r6 = 0
        L41:
            if (r0 == 0) goto L58
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            int r1 = 10 - r6
            r2.append(r1)
            java.lang.String r1 = "s后重播"
            r2.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r0.setText(r1)
        L58:
            r8.L$0 = r0
            r8.I$0 = r5
            r8.I$1 = r6
            r8.label = r3
            r1 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r1 = kotlinx.coroutines.DelayKt.delay(r1, r8)
            if (r1 != r4) goto L17
            return r4
        L69:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH$playVideo$1$1$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
