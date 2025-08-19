package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1", f = "LoraMultiPortraitSwitchPanelComponent.kt", i = {}, l = {214}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $callbackKey;
    public final /* synthetic */ String $modelId;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LoraMultiPortraitSwitchPanelComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1(String str, LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent, String str2, Continuation<? super LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1> continuation) {
        super(2, continuation);
        this.$callbackKey = str;
        this.this$0 = loraMultiPortraitSwitchPanelComponent;
        this.$modelId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1 loraMultiPortraitSwitchPanelComponent$clickChooseModel$1 = new LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1(this.$callbackKey, this.this$0, this.$modelId, continuation);
        loraMultiPortraitSwitchPanelComponent$clickChooseModel$1.L$0 = obj;
        return loraMultiPortraitSwitchPanelComponent$clickChooseModel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            r15 = this;
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r15.label
            r2 = 1
            if (r0 == 0) goto L33
            if (r0 != r2) goto L6a
            java.lang.Object r0 = r15.L$0
            kotlin.ResultKt.throwOnFailure(r16)
            if (r0 != 0) goto L30
        L12:
            java.lang.String r3 = r15.$callbackKey
            com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelComponent r2 = r15.this$0
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSwitchPanelComponent.f12253m
            com.ss.android.ugc.aweme.services.external.IAIGCLoraService$ICreateModelCallback r1 = X.C091V.LIZ(r3)
            if (r1 == 0) goto L30
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.onFailed(r0)
            X.C091V.LIZJ(r3)
            android.app.Activity r0 = X.C2274291DtI.LJ(r2)
            r0.finish()
        L30:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L33:
            kotlin.ResultKt.throwOnFailure(r16)
            java.lang.Object r9 = r15.L$0
            kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            java.lang.String r0 = r15.$callbackKey
            com.ss.android.ugc.aweme.services.external.IAIGCLoraService$ICreateModelCallback r4 = X.C091V.LIZ(r0)
            if (r4 == 0) goto L12
            com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelComponent r7 = r15.this$0
            java.lang.String r8 = r15.$callbackKey
            java.lang.String r5 = r15.$modelId
            r10 = 0
            com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$dialogJob$1 r12 = new com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$dialogJob$1
            r12.<init>(r7, r8, r10)
            r13 = 3
            r11 = r10
            r14 = r10
            kotlinx.coroutines.Job r6 = kotlinx.coroutines.BuildersKt.launch$default(r9, r10, r11, r12, r13, r14)
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$1 r3 = new com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$1
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r15.L$0 = r4
            r15.label = r2
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r3, r15)
            if (r0 != r1) goto L30
            return r1
        L6a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
