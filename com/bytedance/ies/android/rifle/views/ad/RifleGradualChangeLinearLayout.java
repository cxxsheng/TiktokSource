package com.bytedance.ies.android.rifle.views.ad;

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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.views.ad.RifleGradualChangeLinearLayout;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RifleGradualChangeLinearLayout extends LinearLayout implements SSWebView.WebScrollListener {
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v9v);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.rifle_nav_bar_divide)");
        Space space = (Space) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = space;
        if (space == null) {
            Intrinsics.throwUninitializedPropertyAccessException("space");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(space.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0hdD
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                RifleGradualChangeLinearLayout rifleGradualChangeLinearLayout = this.a;
                Space space2 = rifleGradualChangeLinearLayout.b;
                if (space2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("space");
                }
                rifleGradualChangeLinearLayout.c = space2.getHeight();
                Space space3 = this.a.b;
                if (space3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("space");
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
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.vie3.ad.RifleGradualChangeLinearLayout", "com_bytedance_ies_android_rifle_views_ad_RifleGradualChangeLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setGradualChangeMode(boolean z) {
        this.f = z;
        Space space = this.b;
        if (space == null) {
            Intrinsics.throwUninitializedPropertyAccessException("space");
        }
        if (space.getHeight() != this.c) {
            Space space2 = this.b;
            if (space2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("space");
            }
            ViewGroup.LayoutParams layoutParams = space2.getLayoutParams();
            layoutParams.height = this.c;
            Space space3 = this.b;
            if (space3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("space");
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space3, layoutParams);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        if (!this.f) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null) {
            if (numValueOf.intValue() == 0) {
                motionEvent.getY();
                this.a = (int) motionEvent.getY();
            } else if (numValueOf.intValue() == 2) {
                int y = (int) motionEvent.getY();
                int i = y - this.a;
                Space space = this.b;
                if (space == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("space");
                }
                int height = space.getHeight();
                this.a = y;
                if (height > 0 && i < 0) {
                    Space space2 = this.b;
                    if (space2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("space");
                    }
                    ViewGroup.LayoutParams layoutParams = space2.getLayoutParams();
                    int i2 = layoutParams.height + i;
                    layoutParams.height = i2;
                    if (i2 < 0) {
                        layoutParams.height = 0;
                    }
                    Space space3 = this.b;
                    if (space3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("space");
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space3, layoutParams);
                    View view = this.e;
                    if (view != null) {
                        view.setAlpha(layoutParams.height / this.c);
                    }
                    return true;
                }
                if (height < this.c && this.d == 0 && i > 0) {
                    Space space4 = this.b;
                    if (space4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("space");
                    }
                    ViewGroup.LayoutParams layoutParams2 = space4.getLayoutParams();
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
                    Space space5 = this.b;
                    if (space5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("space");
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space5, layoutParams2);
                    return true;
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public RifleGradualChangeLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    @Override // android.view.View, com.bytedance.ies.bullet.kit.web.SSWebView.WebScrollListener
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.d = i2;
    }
}
