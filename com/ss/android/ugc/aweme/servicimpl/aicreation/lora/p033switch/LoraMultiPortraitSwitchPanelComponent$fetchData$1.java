package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch;

import X.C0GFA;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSwitchPanelComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.FetchPortraitScene;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.lora.switch.LoraMultiPortraitSwitchPanelComponent$fetchData$1", f = "LoraMultiPortraitSwitchPanelComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LoraMultiPortraitSwitchPanelComponent$fetchData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Job> $job;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LoraMultiPortraitSwitchPanelComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraMultiPortraitSwitchPanelComponent$fetchData$1(LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent, Ref.ObjectRef<Job> objectRef, Continuation<? super LoraMultiPortraitSwitchPanelComponent$fetchData$1> continuation) {
        super(2, continuation);
        this.this$0 = loraMultiPortraitSwitchPanelComponent;
        this.$job = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoraMultiPortraitSwitchPanelComponent$fetchData$1 loraMultiPortraitSwitchPanelComponent$fetchData$1 = new LoraMultiPortraitSwitchPanelComponent$fetchData$1(this.this$0, this.$job, continuation);
        loraMultiPortraitSwitchPanelComponent$fetchData$1.L$0 = obj;
        return loraMultiPortraitSwitchPanelComponent$fetchData$1;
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
            final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, null, null, new LoraMultiPortraitSwitchPanelComponent$fetchData$1$dialogJob$1(this.this$0, this.$job, null), 3, null);
            String scene = FetchPortraitScene.MultiPortrait.getScene();
            final LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent = this.this$0;
            LoraPortraitFetcherKt.LIZ(scene, new C0GFA() { // from class: X.094o
                @Override // X.C0GFA
                public final void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
                }

                @Override // X.C0GFA
                public final void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
                }

                @Override // X.C0GFA
                public final void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse) {
                    ToolsLogUtil.e(C0GIK.LIZIZ, "MultiLoraPortraitSwitchPanelComponent", "onGetLoraMultiPortraitListFailed");
                    JobKt__JobKt.cancel$default(jobLaunch$default, "dialog no need show", null, 2, null);
                    InterfaceC679930Qey interfaceC679930Qey = loraMultiPortraitSwitchPanelComponent.h;
                    if (interfaceC679930Qey != null) {
                        interfaceC679930Qey.dismiss();
                    }
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, C2274291DtI.LJ(loraMultiPortraitSwitchPanelComponent));
                    C2274291DtI.LJ(loraMultiPortraitSwitchPanelComponent).finish();
                }

                @Override // X.C0GFA
                public final void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    JobKt__JobKt.cancel$default(jobLaunch$default, "dialog no need show", null, 2, null);
                    InterfaceC679930Qey interfaceC679930Qey = loraMultiPortraitSwitchPanelComponent.h;
                    if (interfaceC679930Qey != null) {
                        interfaceC679930Qey.dismiss();
                    }
                    LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent2 = loraMultiPortraitSwitchPanelComponent;
                    loraMultiPortraitSwitchPanelComponent2.getClass();
                    loraMultiPortraitSwitchPanelComponent2.setState(new ALambdaS893S0100000_9(data, 401));
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
