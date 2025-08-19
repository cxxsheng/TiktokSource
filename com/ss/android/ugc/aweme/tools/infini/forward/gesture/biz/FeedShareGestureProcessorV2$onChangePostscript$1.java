package com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz;

import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz.FeedShareGestureProcessorV2$onChangePostscript$1", f = "FeedShareGestureProcessorV2.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class FeedShareGestureProcessorV2$onChangePostscript$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DynamicLayout $layout;
    public final /* synthetic */ Function0<Unit> $onDone;
    public final /* synthetic */ String $postscript;
    public final /* synthetic */ ImageView $postscriptView;
    public int label;
    public final /* synthetic */ FeedShareGestureProcessorV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedShareGestureProcessorV2$onChangePostscript$1(DynamicLayout dynamicLayout, FeedShareGestureProcessorV2 feedShareGestureProcessorV2, String str, ImageView imageView, Function0<Unit> function0, Continuation<? super FeedShareGestureProcessorV2$onChangePostscript$1> continuation) {
        super(2, continuation);
        this.$layout = dynamicLayout;
        this.this$0 = feedShareGestureProcessorV2;
        this.$postscript = str;
        this.$postscriptView = imageView;
        this.$onDone = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedShareGestureProcessorV2$onChangePostscript$1(this.$layout, this.this$0, this.$postscript, this.$postscriptView, this.$onDone, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r7 = 1
            if (r0 == 0) goto L11
            if (r0 != r7) goto L88
            kotlin.ResultKt.throwOnFailure(r9)
        Le:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L11:
            kotlin.ResultKt.throwOnFailure(r9)
            com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout r1 = r8.$layout
            java.lang.String r0 = "dynamicLayoutObj"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "mainShareContent"
            com.ss.android.ugc.aweme.services.share_story.layout.View r1 = com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt.findViewById(r1, r0)
            r3 = 0
            if (r1 == 0) goto L83
            com.ss.android.ugc.aweme.services.share_story.layout.Style r0 = r1.getStyle()
            if (r0 == 0) goto L83
            java.lang.Float r0 = r0.getOriginalWidth()
            if (r0 == 0) goto L83
            float r2 = r0.floatValue()
            com.ss.android.ugc.aweme.services.share_story.layout.Style r0 = r1.getStyle()
            if (r0 == 0) goto L83
            java.lang.Float r0 = r0.getOriginalHeight()
            if (r0 == 0) goto L83
            float r1 = r0.floatValue()
            r0 = 1091567616(0x41100000, float:9.0)
            float r2 = r2 * r0
            r0 = 1098907648(0x41800000, float:16.0)
            float r1 = r1 * r0
            float r2 = r2 / r1
            r0 = 1061158912(0x3f400000, float:0.75)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L83
            r0 = 1106247680(0x41f00000, float:30.0)
            float r0 = com.ss.android.ugc.tools.utils.UIUtils.dip2Px(r0)
            java.lang.Float r3 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r0)
        L5b:
            com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz.FeedShareGestureProcessorV2 r0 = r8.this$0
            android.content.Context r2 = r0.LIZ
            java.lang.String r1 = r8.$postscript
            if (r1 != 0) goto L65
            java.lang.String r1 = ""
        L65:
            int r0 = r3.intValue()
            kotlinx.coroutines.flow.Flow r5 = X.C763250Tq4.LIZ(r0, r2, r1)
            X.0Tq3 r4 = new X.0Tq3
            com.ss.android.ugc.aweme.services.share_story.layout.ImageView r3 = r8.$postscriptView
            com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz.FeedShareGestureProcessorV2 r2 = r8.this$0
            com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout r1 = r8.$layout
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r8.$onDone
            r4.<init>()
            r8.label = r7
            java.lang.Object r0 = r5.collect(r4, r8)
            if (r0 != r6) goto Le
            return r6
        L83:
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            goto L5b
        L88:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz.FeedShareGestureProcessorV2$onChangePostscript$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
