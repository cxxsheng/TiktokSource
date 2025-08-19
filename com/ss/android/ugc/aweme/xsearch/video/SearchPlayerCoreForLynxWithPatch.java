package com.ss.android.ugc.aweme.xsearch.video;

import X.C0XNL;
import X.C1181120gjT;
import X.C861320Xjr;
import X.InterfaceC872350Y3y;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchPlayerCoreForLynxWithPatch extends SearchPlayerCore implements InterfaceC872350Y3y<Aweme> {

    /* renamed from: t, reason: collision with root package name */
    public Function1<? super Aweme, ? extends Object> f13734t;
    public Function0<? extends Object> u;
    public Function0<? extends Object> v;
    public boolean w;
    public boolean x;
    public final Lazy y;

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore, X.InterfaceC872040Y2t
    public final boolean We() {
        return this.x;
    }

    public final boolean getCurrentIsBrief() {
        return this.w;
    }

    public final Function1<Aweme, Object> getRealBind() {
        return this.f13734t;
    }

    public final Function0<Object> getRealPause() {
        return this.v;
    }

    public final Function0<Object> getRealPlay() {
        return this.u;
    }

    private final C861320Xjr getMPatchDataCenterViewModel() {
        return (C861320Xjr) this.y.getValue();
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore
    public final void LJIJI() {
        if (this.w) {
            this.f13734t = null;
            this.u = null;
            this.v = null;
            this.w = false;
            View view = getDataProvider().b;
            if (view != null) {
                getMPatchDataCenterViewModel().a.LIZIZ(view);
            }
        }
    }

    public final void setCurrentIsBrief(boolean z) {
        this.w = z;
    }

    public final void setRealBind(Function1<? super Aweme, ? extends Object> function1) {
        this.f13734t = function1;
    }

    public final void setRealPause(Function0<? extends Object> function0) {
        this.v = function0;
    }

    public final void setRealPlay(Function0<? extends Object> function0) {
        this.u = function0;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore, X.InterfaceC872040Y2t
    public void setUnSharePlayerManager(boolean z) {
        this.x = z;
    }

    @Override // X.InterfaceC872350Y3y
    public final void LJI(Aweme data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Function1<? super Aweme, ? extends Object> function1 = this.f13734t;
        if (function1 != null) {
            function1.invoke(data);
        }
        Function0<? extends Object> function0 = this.u;
        if (function0 != null) {
            function0.invoke();
        }
        this.w = false;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore
    public final void LJIIL(Function0<? extends Object> realPause) {
        Intrinsics.checkNotNullParameter(realPause, "realPause");
        if (this.w) {
            this.u = null;
            this.v = realPause;
        } else {
            realPause.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore
    public final void LJIILJJIL(Function0<? extends Object> realPlay) {
        Intrinsics.checkNotNullParameter(realPlay, "realPlay");
        if (this.w) {
            this.v = null;
            this.u = realPlay;
        } else {
            realPlay.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore, com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.vi.SearchPlayerCoreForLynxWithPatch", "com_ss_android_ugc_aweme_xsearch_video_SearchPlayerCoreForLynxWithPatch_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPlayerCoreForLynxWithPatch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(context, 1110));
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore
    public final void LJIIJJI(Aweme aweme, Function1<? super Aweme, ? extends Object> realBind) {
        Intrinsics.checkNotNullParameter(realBind, "realBind");
        if (aweme != null && aweme.isBrief) {
            this.w = true;
            this.f13734t = realBind;
            if (getDataProvider().b == null) {
                C1181120gjT.LIZJ("SearchVideoPlayer", "item view should not be null!!", null);
            }
            if (aweme.fp == null) {
                C1181120gjT.LIZJ("SearchVideoPlayer", "aweme fp should not be null!!", null);
                return;
            }
            return;
        }
        realBind.invoke(aweme);
    }
}
