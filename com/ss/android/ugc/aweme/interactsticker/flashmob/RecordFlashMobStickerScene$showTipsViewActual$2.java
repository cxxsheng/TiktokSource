package com.ss.android.ugc.aweme.interactsticker.flashmob;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene$showTipsViewActual$2", f = "RecordFlashMobStickerScene.kt", i = {}, l = {2057, 2061}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class RecordFlashMobStickerScene$showTipsViewActual$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Boolean $needAutoHide;
    public int label;
    public final /* synthetic */ RecordFlashMobStickerScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordFlashMobStickerScene$showTipsViewActual$2(RecordFlashMobStickerScene recordFlashMobStickerScene, Boolean bool, Continuation<? super RecordFlashMobStickerScene$showTipsViewActual$2> continuation) {
        super(2, continuation);
        this.this$0 = recordFlashMobStickerScene;
        this.$needAutoHide = bool;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordFlashMobStickerScene$showTipsViewActual$2(this.this$0, this.$needAutoHide, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 2
            r5 = 1
            if (r0 == 0) goto L1e
            if (r0 == r5) goto L2c
            if (r0 != r4) goto L68
            kotlin.ResultKt.throwOnFailure(r7)
        L11:
            com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene r0 = r6.this$0
            com.bytedance.dux.text.DuxTextView r1 = r0.K
            if (r1 == 0) goto L1b
            r0 = 4
            r1.setVisibility(r0)
        L1b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            r6.label = r5
            r0 = 200(0xc8, double:9.9E-322)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r6)
            if (r0 != r3) goto L2f
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r7)
        L2f:
            com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene r0 = r6.this$0
            com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerView r0 = r0.LLLFF()
            com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView r2 = r0.getFlashMobView()
            if (r2 == 0) goto L47
            com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene r0 = r6.this$0
            com.ss.android.ugc.aweme.sticker.flash.FlashMobUtils r1 = com.ss.android.ugc.aweme.sticker.flash.FlashMobUtils.LIZ
            com.bytedance.dux.text.DuxTextView r0 = r0.K
            r1.getClass()
            com.ss.android.ugc.aweme.sticker.flash.FlashMobUtils.LJIILJJIL(r2, r0)
        L47:
            com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene r0 = r6.this$0
            com.bytedance.dux.text.DuxTextView r1 = r0.K
            if (r1 == 0) goto L51
            r0 = 0
            r1.setVisibility(r0)
        L51:
            java.lang.Boolean r1 = r6.$needAutoHide
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1b
            r6.label = r4
            r0 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r6)
            if (r0 != r3) goto L11
            return r3
        L68:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene$showTipsViewActual$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
