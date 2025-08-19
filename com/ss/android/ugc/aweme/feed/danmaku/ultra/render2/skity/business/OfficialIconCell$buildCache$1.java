package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business;

import androidx.core.view.MotionEventCompat;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.OfficialIconCell$buildCache$1", f = "OfficialIconCell.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class OfficialIconCell$buildCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ OfficialIconCell this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfficialIconCell$buildCache$1(OfficialIconCell officialIconCell, Continuation<? super OfficialIconCell$buildCache$1> continuation) {
        super(2, continuation);
        this.this$0 = officialIconCell;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OfficialIconCell$buildCache$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 0
            r1 = 1
            if (r0 == 0) goto L52
            if (r0 != r1) goto L68
            java.lang.Object r4 = r6.L$0
            com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.OfficialIconCell r4 = (com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.OfficialIconCell) r4
            kotlin.ResultKt.throwOnFailure(r7)
        L13:
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            if (r7 == 0) goto L66
            com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.OfficialIconCell r0 = r6.this$0
            android.graphics.Rect r3 = r0.LJIIJ
            int r2 = r7.getWidth()
            int r1 = r7.getHeight()
            r0 = 0
            r3.set(r0, r0, r2, r1)
        L27:
            r4.LJII = r7
            com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.OfficialIconCell r3 = r6.this$0
            android.graphics.Bitmap r2 = r3.LJII
            if (r2 == 0) goto L4d
            X.0XBJ r1 = X.C0XBJ.LIZ
            int r0 = r2.getGenerationId()
            com.bytedance.skity.graphics.Image r5 = r1.LIZ(r0)
            if (r5 != 0) goto L4d
            X.0XBH r0 = com.bytedance.skity.graphics.Image.Companion
            r0.getClass()
            com.bytedance.skity.graphics.Image r5 = X.C0XBH.LIZ(r2)
            if (r5 == 0) goto L4d
            int r0 = r2.getGenerationId()
            r1.LIZIZ(r0, r5)
        L4d:
            r3.LJIIIIZZ = r5
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L52:
            kotlin.ResultKt.throwOnFailure(r7)
            com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.OfficialIconCell r4 = r6.this$0
            X.0Kmz r0 = r4.LJIILIIL
            if (r0 == 0) goto L66
            r6.L$0 = r4
            r6.label = r1
            java.lang.Object r7 = r0.LIZ(r6)
            if (r7 != r2) goto L13
            return r2
        L66:
            r7 = r5
            goto L27
        L68:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business.OfficialIconCell$buildCache$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
