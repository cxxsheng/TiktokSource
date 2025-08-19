package com.ss.android.ugc.aweme.editsticker;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.editsticker.RecordStickerAdaptComponent$realInit$1", f = "RecordStickerAdaptComponent.kt", i = {0}, l = {242}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class RecordStickerAdaptComponent$realInit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ RecordStickerAdaptComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordStickerAdaptComponent$realInit$1(RecordStickerAdaptComponent recordStickerAdaptComponent, Continuation<? super RecordStickerAdaptComponent$realInit$1> continuation) {
        super(2, continuation);
        this.this$0 = recordStickerAdaptComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecordStickerAdaptComponent$realInit$1 recordStickerAdaptComponent$realInit$1 = new RecordStickerAdaptComponent$realInit$1(this.this$0, continuation);
        recordStickerAdaptComponent$realInit$1.L$0 = obj;
        return recordStickerAdaptComponent$realInit$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 1
            if (r0 == 0) goto L6c
            if (r0 != r4) goto L85
            java.lang.Object r2 = r5.L$0
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            kotlin.ResultKt.throwOnFailure(r6)
        L12:
            com.ss.android.ugc.aweme.editsticker.RecordStickerAdaptComponent r0 = r5.this$0
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r0.getShortVideoContext()
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r0.LJIIIZ()
            if (r0 != 0) goto L2e
            com.ss.android.ugc.aweme.editsticker.RecordStickerAdaptComponent r0 = r5.this$0
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r0.getShortVideoContext()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            com.ss.ugc.aweme.creative.FlashMobExtraData r0 = r0.getFlashMobExtraData()
            if (r0 == 0) goto L66
        L2e:
            com.ss.android.ugc.aweme.editsticker.RecordStickerAdaptComponent r3 = r5.this$0
            X.0QlH r1 = r3.f9685t
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.editsticker.RecordStickerAdaptComponent.y
            r0 = r0[r4]
            java.lang.Object r0 = r1.getValue(r3, r0)
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.editsticker.RecordStickerAdaptComponent r3 = r5.this$0
            X.0QlH r1 = r3.f9685t
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.editsticker.RecordStickerAdaptComponent.y
            r0 = r0[r4]
            java.lang.Object r0 = r1.getValue(r3, r0)
            X.0QtW r0 = (X.InterfaceC688950QtW) r0
            if (r0 == 0) goto L63
            androidx.lifecycle.MutableLiveData r4 = r0.Qh1()
            if (r4 == 0) goto L63
            com.ss.android.ugc.aweme.editsticker.RecordStickerAdaptComponent r3 = r5.this$0
            kotlin.jvm.internal.ALambdaS489S0200000_16 r1 = new kotlin.jvm.internal.ALambdaS489S0200000_16
            r0 = 73
            r1.<init>(r2, r3, r0)
            X.0JrJ r0 = new X.0JrJ
            r0.<init>(r1)
            r4.observe(r3, r0)
        L63:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L66:
            com.ss.android.ugc.aweme.editsticker.RecordStickerAdaptComponent r0 = r5.this$0
            r0.aW0()
            goto L63
        L6c:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r2 = r5.L$0
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            com.ss.android.ugc.aweme.editsticker.RecordStickerAdaptComponent r0 = r5.this$0
            r0.init()
            r5.L$0 = r2
            r5.label = r4
            r0 = 16
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r5)
            if (r0 != r3) goto L12
            return r3
        L85:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.editsticker.RecordStickerAdaptComponent$realInit$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
