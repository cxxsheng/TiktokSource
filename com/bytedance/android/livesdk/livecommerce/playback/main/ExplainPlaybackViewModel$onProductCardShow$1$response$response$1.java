package com.bytedance.android.livesdk.livecommerce.playback.main;

import X.C1902520zV1;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel$onProductCardShow$1$response$response$1", f = "ExplainPlaybackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ExplainPlaybackViewModel$onProductCardShow$1$response$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1902520zV1>, Object> {
    public final /* synthetic */ ECUIPromotion $uiPromotion;
    public int label;
    public final /* synthetic */ ExplainPlaybackViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackViewModel$onProductCardShow$1$response$response$1(ExplainPlaybackViewModel explainPlaybackViewModel, ECUIPromotion eCUIPromotion, Continuation<? super ExplainPlaybackViewModel$onProductCardShow$1$response$response$1> continuation) {
        super(2, continuation);
        this.this$0 = explainPlaybackViewModel;
        this.$uiPromotion = eCUIPromotion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExplainPlaybackViewModel$onProductCardShow$1$response$response$1(this.this$0, this.$uiPromotion, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1902520zV1> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[PHI: r4
      0x0025: PHI (r4v3 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:12:0x0023, B:10:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[PHI: r4
      0x002b: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:12:0x0023, B:14:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037 A[PHI: r6
      0x0037: PHI (r6v3 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:20:0x0035, B:18:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d A[PHI: r6
      0x003d: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:20:0x0035, B:22:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            if (r0 != 0) goto L5a
            kotlin.ResultKt.throwOnFailure(r11)
            com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel r0 = r10.this$0
            X.0OEs r2 = r0.d
            com.bytedance.android.ec.model.promotion.ECUIPromotion r1 = r10.$uiPromotion
            X.0OFk r0 = r0.h
            if (r0 == 0) goto L58
            com.bytedance.android.ec.model.playback.ExplainPlaybackRequest r0 = r0.LIZ
        L16:
            com.bytedance.android.livesdk.livecommerce.playback.interaction.ExplainPlaybackInteractionRequest r3 = new com.bytedance.android.livesdk.livecommerce.playback.interaction.ExplainPlaybackInteractionRequest
            java.lang.String r9 = ""
            if (r1 == 0) goto L22
            java.lang.String r4 = r1.getPromotionId()
            if (r4 != 0) goto L25
        L22:
            r4 = r9
            if (r1 == 0) goto L2b
        L25:
            java.lang.String r5 = r1.getProductId()
            if (r5 != 0) goto L2c
        L2b:
            r5 = r9
        L2c:
            if (r0 == 0) goto L34
            java.lang.String r6 = r0.getRoomId()
            if (r6 != 0) goto L37
        L34:
            r6 = r9
            if (r0 == 0) goto L3d
        L37:
            java.lang.String r7 = r0.getAuthorId()
            if (r7 != 0) goto L3e
        L3d:
            r7 = r9
        L3e:
            if (r1 == 0) goto L46
            java.lang.String r8 = r1.getShopId()
            if (r8 != 0) goto L47
        L46:
            r8 = r9
        L47:
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.getSourcePage()
            if (r0 == 0) goto L50
            r9 = r0
        L50:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            X.0zV1 r0 = r2.LIZIZ(r3)
            return r0
        L58:
            r0 = 0
            goto L16
        L5a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel$onProductCardShow$1$response$response$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
