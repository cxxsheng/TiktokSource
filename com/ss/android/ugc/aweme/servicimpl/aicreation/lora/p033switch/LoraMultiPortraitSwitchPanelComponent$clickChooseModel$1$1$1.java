package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch;

import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS18S2300000_4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$1", f = "LoraMultiPortraitSwitchPanelComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $callbackKey;
    public final /* synthetic */ Job $dialogJob;
    public final /* synthetic */ String $modelId;
    public final /* synthetic */ IAIGCLoraService.ICreateModelCallback $this_apply;
    public int label;
    public final /* synthetic */ LoraMultiPortraitSwitchPanelComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$1(IAIGCLoraService.ICreateModelCallback iCreateModelCallback, String str, Job job, LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent, String str2, Continuation<? super LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$1> continuation) {
        super(2, continuation);
        this.$this_apply = iCreateModelCallback;
        this.$modelId = str;
        this.$dialogJob = job;
        this.this$0 = loraMultiPortraitSwitchPanelComponent;
        this.$callbackKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoraMultiPortraitSwitchPanelComponent$clickChooseModel$1$1$1(this.$this_apply, this.$modelId, this.$dialogJob, this.this$0, this.$callbackKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IAIGCLoraService.ICreateModelCallback iCreateModelCallback = this.$this_apply;
            String str = this.$modelId;
            iCreateModelCallback.onPause(str, new ALambdaS18S2300000_4(this.$dialogJob, this.this$0, iCreateModelCallback, str, this.$callbackKey, 0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
