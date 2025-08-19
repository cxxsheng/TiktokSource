package com.bytedance.dux.compose.notification;

import X.AnonymousClass0974;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.dux.compose.notification.DuxBasicPopupKt$DuxBasicPopup$1$1", f = "DuxBasicPopup.kt", i = {}, l = {66, 68}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DuxBasicPopupKt$DuxBasicPopup$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ Function0<Unit> $onDismissRequest;
    public final /* synthetic */ AnonymousClass0974<PopupState> $popupState$delegate;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxBasicPopupKt$DuxBasicPopup$1$1(long j, Function0<Unit> function0, AnonymousClass0974<PopupState> anonymousClass0974, Continuation<? super DuxBasicPopupKt$DuxBasicPopup$1$1> continuation) {
        super(2, continuation);
        this.$duration = j;
        this.$onDismissRequest = function0;
        this.$popupState$delegate = anonymousClass0974;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DuxBasicPopupKt$DuxBasicPopup$1$1(this.$duration, this.$onDismissRequest, this.$popupState$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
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
            r4 = 2
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L30
            if (r0 != r4) goto L4d
            kotlin.ResultKt.throwOnFailure(r6)
        L11:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r5.$onDismissRequest
            if (r0 == 0) goto L18
            r0.invoke()
        L18:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1b:
            kotlin.ResultKt.throwOnFailure(r6)
            X.0974<com.bytedance.dux.compose.notification.PopupState> r1 = r5.$popupState$delegate
            com.bytedance.dux.compose.notification.PopupState r0 = com.bytedance.dux.compose.notification.PopupState.Show
            r1.setValue(r0)
            long r0 = r5.$duration
            r5.label = r2
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.m3503delayVtjQ1oo(r0, r5)
            if (r0 != r3) goto L33
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
        L33:
            X.0974<com.bytedance.dux.compose.notification.PopupState> r1 = r5.$popupState$delegate
            com.bytedance.dux.compose.notification.PopupState r0 = com.bytedance.dux.compose.notification.PopupState.Hide
            r1.setValue(r0)
            kotlin.time.Duration$Companion r0 = kotlin.time.Duration.Companion
            r1 = 500(0x1f4, float:7.0E-43)
            kotlin.time.DurationUnit r0 = kotlin.time.DurationUnit.MILLISECONDS
            long r0 = kotlin.time.DurationKt.toDuration(r1, r0)
            r5.label = r4
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.m3503delayVtjQ1oo(r0, r5)
            if (r0 != r3) goto L11
            return r3
        L4d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.compose.notification.DuxBasicPopupKt$DuxBasicPopup$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
