package com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl;

import X.C842180Wu5;
import X.C842340WuL;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.child.CleanSeekbarUIModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.child.LockedScreenUIModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.child.OperationUIModules;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.PlayCtrlPresenter$handlePlayCtrlVisibly$1$4", f = "PlayCtrlPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class PlayCtrlPresenter$handlePlayCtrlVisibly$1$4 extends SuspendLambda implements Function4<Boolean, Boolean, Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public /* synthetic */ boolean Z$1;
    public /* synthetic */ boolean Z$2;
    public int label;
    public final /* synthetic */ C842340WuL this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayCtrlPresenter$handlePlayCtrlVisibly$1$4(C842340WuL c842340WuL, Continuation<? super PlayCtrlPresenter$handlePlayCtrlVisibly$1$4> continuation) {
        super(4, continuation);
        this.this$0 = c842340WuL;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, Boolean bool3, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, boolean z2, boolean z3, Continuation<? super Unit> continuation) {
        PlayCtrlPresenter$handlePlayCtrlVisibly$1$4 playCtrlPresenter$handlePlayCtrlVisibly$1$4 = new PlayCtrlPresenter$handlePlayCtrlVisibly$1$4(this.this$0, continuation);
        playCtrlPresenter$handlePlayCtrlVisibly$1$4.Z$0 = z;
        playCtrlPresenter$handlePlayCtrlVisibly$1$4.Z$1 = z2;
        playCtrlPresenter$handlePlayCtrlVisibly$1$4.Z$2 = z3;
        return playCtrlPresenter$handlePlayCtrlVisibly$1$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            if (z) {
                if (z2) {
                    this.this$0.getQContext().getUiManager().setVisibility(LockedScreenUIModule.class, 0);
                } else {
                    this.this$0.getQContext().getUiManager().setVisibility(LockedScreenUIModule.class, 8);
                }
            } else if (z3) {
                this.this$0.getQContext().getUiManager().setVisibility(OperationUIModules.class, 0);
            } else if (C842180Wu5.LIZJ(this.this$0)) {
                this.this$0.getQContext().getUiManager().setVisibility(OperationUIModules.class, 8);
                this.this$0.getQContext().getUiManager().setVisibility(CleanSeekbarUIModule.class, 8);
            } else {
                this.this$0.getQContext().getUiManager().setVisibility(CleanSeekbarUIModule.class, 0);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
