package com.ss.android.ugc.aweme.teen.commonfeed.ui.widget;

import X.C0XNL;
import X.C1485805kz;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.IColorChangeListener;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.ies.dmt.ui.widget.IScreenSizeView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TeenLandscapeLoadingWidget extends FrameLayout implements IColorChangeListener, IScreenSizeView {
    public final DoubleColorBallAnimationView a;
    public final DmtTextView b;
    public final LinearLayout c;
    public int d;
    public boolean e;
    public int f;

    public final void LIZ() {
        LinearLayout linearLayout;
        if (this.e && (linearLayout = this.c) != null) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
            int screenHeight = (((ScreenUtils.getScreenHeight(getContext()) - this.f) - iArr[1]) / 2) - (linearLayout.getMeasuredHeight() / 2);
            layoutParams2.gravity = 49;
            layoutParams2.topMargin = screenHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
        }
    }

    @Override // com.bytedance.ies.dmt.ui.common.IColorChangeListener
    public final void onColorModeChange(int i) {
        if (this.d != i) {
            this.d = i;
        }
    }

    public final void setBoxViewBackground(Drawable drawable) {
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            ViewCompat.setBackground(linearLayout, drawable);
        }
    }

    public final void setBottomText(String str) {
        DmtTextView dmtTextView;
        if ((str == null || str.length() == 0) && (dmtTextView = this.b) != null) {
            dmtTextView.setText(str);
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.IScreenSizeView
    public void setUseScreenHeight(int i) {
        this.e = true;
        this.f = i;
        LIZ();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.a;
        if (doubleColorBallAnimationView != null) {
            if (i == 0) {
                doubleColorBallAnimationView.LIZIZ();
            } else {
                if (!doubleColorBallAnimationView.LIZ()) {
                    return;
                }
                doubleColorBallAnimationView.LIZJ();
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ui.w.TeenLandscapeLoadingWidget", "com_ss_android_ugc_aweme_teen_commonfeed_ui_widget_TeenLandscapeLoadingWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenLandscapeLoadingWidget(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = C1485805kz.LIZ.LIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d365e, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z64);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z_4_res_0x7f0aaaed);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.z8a);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZ();
    }
}
