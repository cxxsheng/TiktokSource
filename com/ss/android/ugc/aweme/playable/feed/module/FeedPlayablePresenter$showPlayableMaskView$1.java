package com.ss.android.ugc.aweme.playable.feed.module;

import X.C19I4;
import X.C19IA;
import X.C19IJ;
import X.C19JY;
import X.C21558619In;
import X.InterfaceC13300052h;
import android.content.Context;
import android.view.View;
import android.view.animation.AlphaAnimation;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.sdk.openadsdk.playable.PlayablePlugin;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableMaskView;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter$showPlayableMaskView$1", f = "FeedPlayablePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class FeedPlayablePresenter$showPlayableMaskView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AwemeRawAd $awemeRawAd;
    public final /* synthetic */ boolean $isSuccess;
    public int label;
    public final /* synthetic */ FeedPlayablePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPlayablePresenter$showPlayableMaskView$1(FeedPlayablePresenter feedPlayablePresenter, boolean z, AwemeRawAd awemeRawAd, Continuation<? super FeedPlayablePresenter$showPlayableMaskView$1> continuation) {
        super(2, continuation);
        this.this$0 = feedPlayablePresenter;
        this.$isSuccess = z;
        this.$awemeRawAd = awemeRawAd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedPlayablePresenter$showPlayableMaskView$1(this.this$0, this.$isSuccess, this.$awemeRawAd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Boolean boolBoxBoolean;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.Z().getVisibility() == 0) {
                return Unit.INSTANCE;
            }
            this.this$0.d0().setAlpha(0.0f);
            FeedPlayablePresenter feedPlayablePresenter = this.this$0;
            feedPlayablePresenter.c0().setZ(0.0f);
            Object value = feedPlayablePresenter.D.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((View) value).setZ(0.0f);
            feedPlayablePresenter.b0().setZ(0.0f);
            this.this$0.c0().setVisibility(8);
            this.this$0.X().setVisibility(8);
            this.this$0.Z().setVisibility(0);
            boolean z = C19IA.LIZ;
            C19IA.LJFF = System.currentTimeMillis();
            C19IA.LJIJ = true;
            Context context = this.this$0.getView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            boolean z2 = this.$isSuccess;
            C21558619In c21558619In = this.this$0.a;
            Aweme aweme = null;
            if (c21558619In != null) {
                boolBoxBoolean = Boxing.boxBoolean(c21558619In.i);
            } else {
                boolBoxBoolean = null;
            }
            AwemeRawAd awemeRawAd = this.$awemeRawAd;
            final FeedPlayablePresenter feedPlayablePresenter2 = this.this$0;
            String str = feedPlayablePresenter2.f11591m;
            final boolean z3 = this.$isSuccess;
            PlayableMaskView playableMaskView = new PlayableMaskView(context, z2, boolBoxBoolean, awemeRawAd, str, new InterfaceC13300052h() { // from class: X.19Il
                @Override // X.InterfaceC13300052h
                public final void LIZ() {
                    AwemeRawAd awemeRawAd2;
                    JSONObject jSONObjectLIZJ;
                    QLiveData<String> qLiveData;
                    String str2;
                    InterfaceC21559619Ix interfaceC21559619Ix;
                    QLiveData<Boolean> qLiveData2;
                    int replayCount;
                    PlayablePlugin playablePlugin;
                    PlayablePlugin playablePlugin2;
                    if (z3) {
                        feedPlayablePresenter2.Z().setVisibility(8);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(feedPlayablePresenter2.Z());
                        feedPlayablePresenter2.X().setVisibility(0);
                        feedPlayablePresenter2.q0();
                        jSONObjectLIZJ = C19I4.LIZ.LIZJ("playable_play_again");
                        C19JY c19jy = feedPlayablePresenter2.u;
                        if (c19jy != null && (playablePlugin2 = c19jy.LIZJ) != null) {
                            playablePlugin2.playableSendReplay();
                            playablePlugin2.setEnterFrom(2);
                        }
                        boolean z4 = C19IA.LIZ;
                        C19JY c19jy2 = feedPlayablePresenter2.u;
                        if (c19jy2 != null && (playablePlugin = c19jy2.LIZJ) != null) {
                            replayCount = playablePlugin.getReplayCount();
                        } else {
                            replayCount = 0;
                        }
                        C19IA.LJIIJJI = replayCount;
                        C19IA.LJIILLIIL = 2;
                        C19IA.LJIJ = false;
                        feedPlayablePresenter2.a0().startAnimation(C19IJ.LIZLLL(500L, true));
                        feedPlayablePresenter2.c0().setVisibility(0);
                    } else {
                        FeedPlayablePresenter feedPlayablePresenter3 = feedPlayablePresenter2;
                        feedPlayablePresenter3.getClass();
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        C19JY c19jy3 = feedPlayablePresenter3.u;
                        if (c19jy3 != null) {
                            feedPlayablePresenter3.g = c19jy3.LIZJ.getReplayCount();
                            c19jy3.LIZJ(0, false);
                            c19jy3.LIZJ.resetAll();
                            c19jy3.LIZJ.setEnterFrom(3);
                            c19jy3.LIZJ.setVideoSession(string);
                        }
                        feedPlayablePresenter3.p0();
                        IRifleContainerViewHandler iRifleContainerViewHandler = feedPlayablePresenter3.f11592t;
                        if (iRifleContainerViewHandler != null) {
                            iRifleContainerViewHandler.release();
                        }
                        feedPlayablePresenter3.f11592t = null;
                        C835860Wjt.LIZLLL(feedPlayablePresenter3.getView());
                        feedPlayablePresenter3.f = true;
                        C1654020t2D c1654020t2D = feedPlayablePresenter3.b;
                        if (c1654020t2D != null && (qLiveData2 = c1654020t2D.f) != null) {
                            qLiveData2.setValue(Boolean.FALSE);
                        }
                        C21558619In c21558619In2 = feedPlayablePresenter3.a;
                        if (c21558619In2 != null && (interfaceC21559619Ix = c21558619In2.g) != null) {
                            interfaceC21559619Ix.seek();
                            interfaceC21559619Ix.LIZ();
                            interfaceC21559619Ix.resumePlay();
                        }
                        C1654020t2D c1654020t2D2 = feedPlayablePresenter3.b;
                        if (c1654020t2D2 != null && (qLiveData = c1654020t2D2.c) != null) {
                            C21558619In c21558619In3 = feedPlayablePresenter3.a;
                            if (c21558619In3 != null) {
                                str2 = c21558619In3.c;
                            } else {
                                str2 = null;
                            }
                            qLiveData.setValue(str2);
                        }
                        feedPlayablePresenter3.k0();
                        feedPlayablePresenter3.i0();
                        feedPlayablePresenter3.r0(0L);
                        feedPlayablePresenter3.m0();
                        boolean z5 = C19IA.LIZ;
                        C19IA.LJIIJJI = feedPlayablePresenter3.g;
                        C19IA.LJIILLIIL = 3;
                        C19IA.LJIJ = false;
                        C19IA.LJIL = string;
                        C19IA.LJJIFFI = 0L;
                        C19IA.LJJII = 0L;
                        feedPlayablePresenter3.o0();
                        C21558619In c21558619In4 = feedPlayablePresenter3.a;
                        if (c21558619In4 != null) {
                            awemeRawAd2 = c21558619In4.e;
                        } else {
                            awemeRawAd2 = null;
                        }
                        feedPlayablePresenter3.f0(awemeRawAd2);
                        jSONObjectLIZJ = C19I4.LIZ.LIZJ("playable_play_again");
                    }
                    C19JY c19jy4 = feedPlayablePresenter2.u;
                    if (c19jy4 != null) {
                        c19jy4.LIZIZ(null);
                    }
                    feedPlayablePresenter2.n0(jSONObjectLIZJ);
                }
            });
            C21558619In c21558619In2 = this.this$0.a;
            if (c21558619In2 != null) {
                aweme = c21558619In2.d;
            }
            playableMaskView.setAweme(aweme);
            this.this$0.Z().addView(playableMaskView);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            playableMaskView.startAnimation(alphaAnimation);
            this.this$0.a0().startAnimation(C19IJ.LIZLLL(1000L, false));
            JSONObject jSONObjectLIZJ = C19I4.LIZ.LIZJ("othershow");
            C19JY c19jy = this.this$0.u;
            if (c19jy != null) {
                c19jy.LIZIZ(Boxing.boxBoolean(this.$isSuccess));
            }
            this.this$0.n0(jSONObjectLIZJ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
