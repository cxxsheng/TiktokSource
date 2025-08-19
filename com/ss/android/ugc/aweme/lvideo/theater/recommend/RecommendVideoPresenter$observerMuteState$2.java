package com.ss.android.ugc.aweme.lvideo.theater.recommend;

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

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoPresenter$observerMuteState$2", f = "RecommendVideoPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class RecommendVideoPresenter$observerMuteState$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DuxImageView $muteButton;
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ RecommendVideoPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendVideoPresenter$observerMuteState$2(DuxImageView duxImageView, RecommendVideoPresenter recommendVideoPresenter, Continuation<? super RecommendVideoPresenter$observerMuteState$2> continuation) {
        super(2, continuation);
        this.$muteButton = duxImageView;
        this.this$0 = recommendVideoPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendVideoPresenter$observerMuteState$2 recommendVideoPresenter$observerMuteState$2 = new RecommendVideoPresenter$observerMuteState$2(this.$muteButton, this.this$0, continuation);
        recommendVideoPresenter$observerMuteState$2.Z$0 = ((Boolean) obj).booleanValue();
        return recommendVideoPresenter$observerMuteState$2;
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
                this.$muteButton.setImageResource(R.drawable.__res_0x7f082edb);
                InterfaceC1684230tow interfaceC1684230tow = this.this$0.a;
                if (interfaceC1684230tow != null && (player2 = interfaceC1684230tow.getPlayer()) != null) {
                    player2.mute();
                }
            } else {
                this.$muteButton.setImageResource(R.drawable.__res_0x7f082ee5);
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
