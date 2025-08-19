package com.bytedance.locallife.aweme.groupon.guesslike.contain;

import X.C0XNL;
import X.C828700WWb;
import X.InterfaceC991760bo3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.OverScroller;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeRecyclerView extends FpsRecyclerView {
    public Function1<? super OverScroller, Unit> c;
    public InterfaceC991760bo3 d;
    public OverScroller e;

    public final OverScroller getOverScroller() {
        return this.e;
    }

    public final InterfaceC991760bo3 getScrollStrategy() {
        return this.d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        OverScroller overScroller = this.e;
        if (overScroller != null) {
            this.c.invoke(overScroller);
        }
        super.onDetachedFromWindow();
    }

    public final void setOverScroller(OverScroller overScroller) {
        this.e = overScroller;
    }

    public final void setScrollStrategy(InterfaceC991760bo3 interfaceC991760bo3) {
        this.d = interfaceC991760bo3;
    }

    public final void setDetachedFlingCallback(Function1<? super OverScroller, Unit> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        this.c = func;
    }

    public final boolean LJJI(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.ss.android.ugc.aweme.views.FpsRecyclerView, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC991760bo3 interfaceC991760bo3 = this.d;
        if (interfaceC991760bo3 != null) {
            return interfaceC991760bo3.dispatchTouchEvent(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.ss.android.ugc.aweme.views.FpsRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.con12.GuessLikeRecyclerView", "com_bytedance_locallife_aweme_groupon_guesslike_contain_GuessLikeRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuessLikeRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = AFLambdaS381S0000000_23.get$arr$(91);
        this.e = C828700WWb.LIZ(C828700WWb.LIZIZ(this));
    }
}
