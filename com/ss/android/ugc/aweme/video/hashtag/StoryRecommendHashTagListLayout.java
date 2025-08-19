package com.ss.android.ugc.aweme.video.hashtag;

import X.C0XNL;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class StoryRecommendHashTagListLayout extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public String d;
    public final ValueAnimator e;
    public final Lazy f;

    public final String getCreationId() {
        return this.d;
    }

    private final boolean getEverShowGuide() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    private final boolean getEverUseHashTag() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    public final Keva getKeva() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public final ViewGroup.MarginLayoutParams getMarginLayoutParams() {
        return (ViewGroup.MarginLayoutParams) this.f.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.cancel();
    }

    public final void setCreationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        Integer numValueOf;
        super.onViewAdded(view);
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            numValueOf.intValue();
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.has4.StoryRecommendHashTagListLayout", "com_ss_android_ugc_aweme_video_hashtag_StoryRecommendHashTagListLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryRecommendHashTagListLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(361));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 346));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 345));
        this.d = "";
        this.e = new ValueAnimator();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 347));
    }
}
