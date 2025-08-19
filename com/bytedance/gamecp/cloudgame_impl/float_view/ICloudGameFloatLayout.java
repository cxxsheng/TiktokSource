package com.bytedance.gamecp.cloudgame_impl.float_view;

import X.C0XNL;
import X.C19662011pX;
import X.C1EWE;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.view.GameViewContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class ICloudGameFloatLayout extends GameViewContainer {
    public static final /* synthetic */ int j = 0;
    public int b;
    public int c;
    public int d;
    public FloatViewAdsorbState e;
    public int f;
    public Function1<? super FloatViewAdsorbState, Unit> g;
    public final Lazy h;
    public boolean i;

    public void LIZLLL(int i) {
    }

    public boolean LJFF() {
        return false;
    }

    public void LJI(boolean z) {
    }

    public void LJII() {
    }

    public void LJIIIIZZ(GameOrientation gameOrientation, View view) {
    }

    public Integer getFloatViewHeight() {
        return null;
    }

    public ViewGroup.LayoutParams getFloatViewLayoutParam() {
        return null;
    }

    public Integer getFloatViewWidth() {
        return null;
    }

    public final int getBottomSafeDistance() {
        return this.c;
    }

    public final FloatViewAdsorbState getFloatViewAdsorbState() {
        return this.e;
    }

    public final int getFloatViewDragState() {
        return this.f;
    }

    public final int getOffset() {
        return this.d;
    }

    public final Function1<FloatViewAdsorbState, Unit> getOnAdsorbStateChangeListener() {
        return this.g;
    }

    public final int getTopSafeDistance() {
        return this.b;
    }

    private final ViewDragHelper getDragHelper() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewDragHelper) value;
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (getDragHelper().continueSettling(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public final void setBottomSafeDistance(int i) {
        this.c = i;
    }

    public final void setFloatViewDragState(int i) {
        this.f = i;
    }

    public final void setOffset(int i) {
        this.d = i;
    }

    public final void setOnAdsorbStateChangeListener(Function1<? super FloatViewAdsorbState, Unit> function1) {
        this.g = function1;
    }

    public final void setTopSafeDistance(int i) {
        this.b = i;
    }

    public final void setFloatViewAdsorbState(FloatViewAdsorbState floatViewAdsorbState) {
        Intrinsics.checkNotNullParameter(floatViewAdsorbState, "<set-?>");
        this.e = floatViewAdsorbState;
    }

    public void setFloatViewAdsorbStateChangeListener(Function1<? super FloatViewAdsorbState, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    public void LJ(FloatViewAdsorbState floatViewAdsorbState) {
        Intrinsics.checkNotNullParameter(floatViewAdsorbState, "floatViewAdsorbState");
        Function1<? super FloatViewAdsorbState, Unit> function1 = this.g;
        if (function1 != null) {
            function1.invoke(floatViewAdsorbState);
        }
    }

    public static int LIZIZ(GameOrientation gameOrientation) {
        if (C19662011pX.LIZ()) {
            return UtilityKotlinExtentionsKt.LIZJ(66);
        }
        if (gameOrientation == GameOrientation.PORTRAIT) {
            return UtilityKotlinExtentionsKt.LIZJ(44);
        }
        return UtilityKotlinExtentionsKt.LIZJ(24);
    }

    public final void LIZJ(GameOrientation gameOrientation) {
        int iLIZJ;
        int iLIZJ2;
        Intrinsics.checkNotNullParameter(gameOrientation, "gameOrientation");
        if (gameOrientation == GameOrientation.PORTRAIT) {
            iLIZJ = UtilityKotlinExtentionsKt.LIZJ(44);
        } else {
            iLIZJ = UtilityKotlinExtentionsKt.LIZJ(24);
        }
        this.b = iLIZJ;
        if (C19662011pX.LIZ()) {
            iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(30);
        } else {
            iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(20);
        }
        this.d = iLIZJ2;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zShouldInterceptTouchEvent = getDragHelper().shouldInterceptTouchEvent(ev);
        this.i = zShouldInterceptTouchEvent;
        if (!zShouldInterceptTouchEvent && (ev.getAction() == 0 || ev.getAction() == 1)) {
            ev.getAction();
        }
        Boolean boolValueOf = Boolean.valueOf(this.i);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.g.cl.flo9.icl1", "com_bytedance_gamecp_cloudgame_impl_float_view_ICloudGameFloatLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.gamecp.cloudgame_impl.view.GameViewContainer, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.i) {
            try {
                getDragHelper().processTouchEvent(event);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.g.cl.flo9.icl1", "com_bytedance_gamecp_cloudgame_impl_float_view_ICloudGameFloatLayout__onTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                C1EWE.LIZIZ(4, "ICloudGameFloatLayout", e.getMessage());
            }
            zOnTouchEvent = true;
            if (event.getAction() == 0 || event.getAction() == 1) {
                event.getAction();
            }
        } else {
            event.getAction();
            zOnTouchEvent = super.onTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.g.cl.flo9.icl1", "com_bytedance_gamecp_cloudgame_impl_float_view_ICloudGameFloatLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZ(ICloudGameFloatLayout iCloudGameFloatLayout, View view) {
        int measuredWidth;
        iCloudGameFloatLayout.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int i = layoutParams2.leftMargin;
        int i2 = layoutParams2.topMargin;
        int measuredWidth2 = iCloudGameFloatLayout.getMeasuredWidth() / 2;
        int measuredHeight = iCloudGameFloatLayout.getMeasuredHeight() / 2;
        int measuredWidth3 = view.getMeasuredWidth();
        view.getMeasuredHeight();
        if (i >= measuredWidth2 && i2 <= measuredHeight) {
            measuredWidth = (iCloudGameFloatLayout.getMeasuredWidth() - measuredWidth3) - iCloudGameFloatLayout.d;
            iCloudGameFloatLayout.e = FloatViewAdsorbState.ADSORB_RIGHT;
        } else if (i <= measuredWidth2 && i2 <= measuredHeight) {
            measuredWidth = iCloudGameFloatLayout.d;
            iCloudGameFloatLayout.e = FloatViewAdsorbState.ADSORB_LEFT;
        } else if (i <= measuredWidth2 && i2 >= measuredHeight) {
            measuredWidth = iCloudGameFloatLayout.d;
            iCloudGameFloatLayout.e = FloatViewAdsorbState.ADSORB_LEFT;
        } else if (i >= measuredWidth2 && i2 >= measuredHeight) {
            measuredWidth = (iCloudGameFloatLayout.getMeasuredWidth() - measuredWidth3) - iCloudGameFloatLayout.d;
            iCloudGameFloatLayout.e = FloatViewAdsorbState.ADSORB_RIGHT;
        } else {
            i2 = 0;
            measuredWidth = 0;
        }
        iCloudGameFloatLayout.LJ(iCloudGameFloatLayout.e);
        iCloudGameFloatLayout.getDragHelper().smoothSlideViewTo(view, measuredWidth, i2);
        ViewCompat.postInvalidateOnAnimation(iCloudGameFloatLayout);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ICloudGameFloatLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = UtilityKotlinExtentionsKt.LIZJ(40);
        this.c = UtilityKotlinExtentionsKt.LIZJ(55);
        this.d = UtilityKotlinExtentionsKt.LIZJ(5);
        this.e = FloatViewAdsorbState.INIT;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 192));
    }
}
