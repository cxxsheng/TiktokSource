package com.ss.android.ugc.aweme.xsearch.live;

import X.C0XNL;
import X.C0Y9S;
import X.C861320Xjr;
import X.InterfaceC872350Y3y;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCore;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchLiveCoreForLynxWithPatch extends SearchLiveCore implements InterfaceC872350Y3y<Aweme> {
    public Function1<? super Aweme, ? extends Object> A;
    public Function0<? extends Object> B;
    public Function0<? extends Object> C;
    public Function0<? extends Object> D;
    public Function0<? extends Object> E;
    public boolean F;
    public final Lazy G;

    public final boolean getCurrentIsBrief() {
        return this.F;
    }

    public final Function1<Aweme, Object> getRealBind() {
        return this.A;
    }

    public final Function0<Object> getRealHideInteractView() {
        return this.E;
    }

    public final Function0<Object> getRealPause() {
        return this.C;
    }

    public final Function0<Object> getRealPlay() {
        return this.B;
    }

    public final Function0<Object> getRealShowInteractView() {
        return this.D;
    }

    private final C861320Xjr getMPatchDataCenterViewModel() {
        return (C861320Xjr) this.G.getValue();
    }

    public final void setCurrentIsBrief(boolean z) {
        this.F = z;
    }

    public final void setRealBind(Function1<? super Aweme, ? extends Object> function1) {
        this.A = function1;
    }

    public final void setRealHideInteractView(Function0<? extends Object> function0) {
        this.E = function0;
    }

    public final void setRealPause(Function0<? extends Object> function0) {
        this.C = function0;
    }

    public final void setRealPlay(Function0<? extends Object> function0) {
        this.B = function0;
    }

    public final void setRealShowInteractView(Function0<? extends Object> function0) {
        this.D = function0;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCore
    public final void LJIJJLI(Function0<? extends Object> realHide) {
        Intrinsics.checkNotNullParameter(realHide, "realHide");
        if (this.F) {
            this.E = realHide;
        } else {
            realHide.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCore
    public final void LJJI(Function0<? extends Object> realShow) {
        Intrinsics.checkNotNullParameter(realShow, "realShow");
        if (this.F) {
            this.D = realShow;
        } else {
            realShow.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCore
    public final void LJIL(Function0<? extends Object> realPause) {
        Intrinsics.checkNotNullParameter(realPause, "realPause");
        if (this.F) {
            this.C = realPause;
            this.B = null;
        } else {
            realPause.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCore
    public final void LJJ(Function0<? extends Object> realPlay) {
        Intrinsics.checkNotNullParameter(realPlay, "realPlay");
        if (this.F) {
            this.B = realPlay;
            this.C = null;
        } else {
            realPlay.invoke();
        }
    }

    @Override // X.InterfaceC872350Y3y
    public final void LJI(Aweme data) {
        C861320Xjr mPatchDataCenterViewModel;
        C0Y9S c0y9s;
        Intrinsics.checkNotNullParameter(data, "data");
        Function1<? super Aweme, ? extends Object> function1 = this.A;
        if (function1 != null) {
            function1.invoke(data);
        }
        Function0<? extends Object> function0 = this.B;
        if (function0 != null) {
            function0.invoke();
        }
        if (this.F) {
            this.F = false;
            this.B = null;
            this.C = null;
            this.E = null;
            this.D = null;
            View view = getDataProvider().r;
            if (view != null && (mPatchDataCenterViewModel = getMPatchDataCenterViewModel()) != null && (c0y9s = mPatchDataCenterViewModel.a) != null) {
                c0y9s.LIZIZ(view);
            }
        }
        this.F = false;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCore, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.l.SearchLiveCoreForLynxWithPatch", "com_ss_android_ugc_aweme_xsearch_live_SearchLiveCoreForLynxWithPatch_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCore
    public final void LJIJJ(Aweme aweme, Function1<? super Aweme, ? extends Object> realBind) {
        Intrinsics.checkNotNullParameter(realBind, "realBind");
        if (aweme != null && aweme.isBrief) {
            this.F = true;
            this.A = realBind;
        } else {
            realBind.invoke(aweme);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLiveCoreForLynxWithPatch(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(context, 1071));
    }
}
