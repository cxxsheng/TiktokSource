package com.ss.android.ugc.aweme.feed.double_column.ui;

import X.C0XNL;
import X.C1214150hak;
import X.C23573095k;
import Y.AUListenerS223S0200000_26;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.double_column.constants.SearchBarState;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DoubleColumnSearchTitle extends FrameLayout {
    public int a;
    public RelativeLayout b;
    public View c;
    public View d;
    public SearchBarState e;
    public ValueAnimator f;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Drawable background;
        super.onAttachedToWindow();
        this.b = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ita);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wzi);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v02);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sv9);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (background = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getBackground()) != null) {
            background.setAlpha(51);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.double_column.ui.DoubleColumnSearchTitle", "com_ss_android_ugc_aweme_feed_double_column_ui_DoubleColumnSearchTitle_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setOffset(int i) {
        View view;
        SearchBarState curState = this.e;
        Intrinsics.checkNotNullParameter(curState, "curState");
        if (i < 0 && curState == SearchBarState.EXPAND) {
            ValueAnimator valueAnimator = this.f;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(160L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS223S0200000_26(this, valueAnimatorOfFloat, 1));
            valueAnimatorOfFloat.start();
            this.f = valueAnimatorOfFloat;
            View view2 = this.d;
            if (view2 != null) {
                view2.setAlpha(1 + (i / 150.0f));
            }
            curState = SearchBarState.MIDDLE;
        } else if (i <= C23573095k.LIZLLL(-50) && curState == SearchBarState.MIDDLE) {
            View view3 = this.d;
            if (view3 != null) {
                view3.setAlpha(1.0f);
                C1214150hak.LJII(view3, C23573095k.LIZLLL(56));
                view3.requestLayout();
            }
            curState = SearchBarState.FOLD;
        } else if (i > C23573095k.LIZLLL(-50) && curState == SearchBarState.FOLD) {
            View view4 = this.d;
            if (view4 != null) {
                view4.setAlpha(1 + ((i * 0.8f) / C23573095k.LIZLLL(50)));
                C1214150hak.LJII(view4, C23573095k.LIZLLL(8));
                view4.requestLayout();
            }
            curState = SearchBarState.MIDDLE;
        } else if (i == 0 && curState == SearchBarState.MIDDLE) {
            View view5 = this.d;
            if (view5 != null) {
                view5.setAlpha(1 + ((i * 0.8f) / C23573095k.LIZLLL(50)));
            }
            ValueAnimator valueAnimator2 = this.f;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setDuration(240L);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS223S0200000_26(this, valueAnimatorOfFloat2, 2));
            valueAnimatorOfFloat2.start();
            this.f = valueAnimatorOfFloat2;
            curState = SearchBarState.EXPAND;
        } else if (curState == SearchBarState.MIDDLE && (view = this.d) != null) {
            view.setAlpha(1 + ((i * 0.8f) / C23573095k.LIZLLL(50)));
        }
        this.e = curState;
        this.a = i;
        RelativeLayout relativeLayout = this.b;
        if (relativeLayout != null) {
            CJPayViewExtensionsKt.setMargins(relativeLayout, C1214150hak.LIZIZ(relativeLayout), -this.a, C1214150hak.LIZJ(relativeLayout), C1214150hak.LIZ(relativeLayout));
        }
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleColumnSearchTitle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = SearchBarState.EXPAND;
    }
}
