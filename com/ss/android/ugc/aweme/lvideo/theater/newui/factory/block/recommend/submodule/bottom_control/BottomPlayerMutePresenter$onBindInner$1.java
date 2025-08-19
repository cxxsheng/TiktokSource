package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom_control;

import X.C09DR;
import X.InterfaceC1684230tow;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom_control.BottomPlayerMutePresenter$onBindInner$1", f = "BottomRightControlMuteModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BottomPlayerMutePresenter$onBindInner$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ BottomPlayerMutePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomPlayerMutePresenter$onBindInner$1(BottomPlayerMutePresenter bottomPlayerMutePresenter, Continuation<? super BottomPlayerMutePresenter$onBindInner$1> continuation) {
        super(2, continuation);
        this.this$0 = bottomPlayerMutePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BottomPlayerMutePresenter$onBindInner$1 bottomPlayerMutePresenter$onBindInner$1 = new BottomPlayerMutePresenter$onBindInner$1(this.this$0, continuation);
        bottomPlayerMutePresenter$onBindInner$1.Z$0 = ((Boolean) obj).booleanValue();
        return bottomPlayerMutePresenter$onBindInner$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C09DR player;
        C09DR player2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.Z$0) {
                DuxImageView duxImageViewB0 = this.this$0.b0();
                if (duxImageViewB0 != null) {
                    duxImageViewB0.setImageResource(R.drawable.__res_0x7f082edb);
                }
                InterfaceC1684230tow interfaceC1684230tow = this.this$0.a;
                if (interfaceC1684230tow != null && (player2 = interfaceC1684230tow.getPlayer()) != null) {
                    player2.mute();
                }
            } else {
                DuxImageView duxImageViewB02 = this.this$0.b0();
                if (duxImageViewB02 != null) {
                    duxImageViewB02.setImageResource(R.drawable.__res_0x7f082ee5);
                }
                InterfaceC1684230tow interfaceC1684230tow2 = this.this$0.a;
                if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null) {
                    player.unMute();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
