package com.bytedance.android.sif.views;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.Space;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.sif.views.SifGradualChangeLinearLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SifGradualChangeLinearLayout extends LinearLayout implements SSWebView.WebScrollListener {
    public int a;
    public Space b;
    public int c;
    public int d;
    public View e;
    public boolean f;

    public final View getTitleBarGradualLayout() {
        return this.e;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ybg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.sif_nav_bar_divide)");
        Space space = (Space) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = space;
        if (space == null) {
            Intrinsics.throwUninitializedPropertyAccessException("space");
            space = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(space.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0hdC
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                SifGradualChangeLinearLayout sifGradualChangeLinearLayout = this.a;
                Space space2 = sifGradualChangeLinearLayout.b;
                Space space3 = null;
                if (space2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("space");
                    space2 = null;
                }
                sifGradualChangeLinearLayout.c = space2.getHeight();
                Space space4 = this.a.b;
                if (space4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("space");
                } else {
                    space3 = space4;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(space3.getViewTreeObserver(), this);
            }
        });
    }

    public final void setTitleBarGradualLayout(View view) {
        this.e = view;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sif.vie3.SifGradualChangeLinearLayout", "com_bytedance_android_sif_views_SifGradualChangeLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setGradualChangeMode(boolean z) {
        this.f = z;
        Space space = this.b;
        Space space2 = null;
        if (space == null) {
            Intrinsics.throwUninitializedPropertyAccessException("space");
            space = null;
        }
        if (space.getHeight() != this.c) {
            Space space3 = this.b;
            if (space3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("space");
                space3 = null;
            }
            ViewGroup.LayoutParams layoutParams = space3.getLayoutParams();
            layoutParams.height = this.c;
            Space space4 = this.b;
            if (space4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("space");
            } else {
                space2 = space4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space2, layoutParams);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        if (!this.f) {
            return super.dispatchTouchEvent(motionEvent);
        }
        Space space = null;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null) {
            if (numValueOf.intValue() == 0) {
                motionEvent.getY();
                this.a = (int) motionEvent.getY();
            } else if (numValueOf.intValue() == 2) {
                int y = (int) motionEvent.getY();
                int i = y - this.a;
                Space space2 = this.b;
                if (space2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("space");
                    space2 = null;
                }
                int height = space2.getHeight();
                this.a = y;
                if (height > 0 && i < 0) {
                    Space space3 = this.b;
                    if (space3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("space");
                        space3 = null;
                    }
                    ViewGroup.LayoutParams layoutParams = space3.getLayoutParams();
                    int i2 = layoutParams.height + i;
                    layoutParams.height = i2;
                    if (i2 < 0) {
                        layoutParams.height = 0;
                    }
                    Space space4 = this.b;
                    if (space4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("space");
                    } else {
                        space = space4;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space, layoutParams);
                    View view = this.e;
                    if (view != null) {
                        view.setAlpha(layoutParams.height / this.c);
                    }
                    return true;
                }
                if (height < this.c && this.d == 0 && i > 0) {
                    Space space5 = this.b;
                    if (space5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("space");
                        space5 = null;
                    }
                    ViewGroup.LayoutParams layoutParams2 = space5.getLayoutParams();
                    int i3 = layoutParams2.height + i;
                    layoutParams2.height = i3;
                    int i4 = this.c;
                    if (i3 > i4) {
                        layoutParams2.height = i4;
                    }
                    View view2 = this.e;
                    if (view2 != null) {
                        view2.setAlpha(layoutParams2.height / i4);
                    }
                    Space space6 = this.b;
                    if (space6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("space");
                    } else {
                        space = space6;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space, layoutParams2);
                    return true;
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public SifGradualChangeLinearLayout(Context context, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context, attributeSet, 0);
    }

    @Override // android.view.View, com.bytedance.ies.bullet.kit.web.SSWebView.WebScrollListener
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.d = i2;
    }
}
