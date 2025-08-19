package com.bytedance.ies.dmt.ui.widget;

import X.C0XNL;
import X.C1485805kz;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.IColorChangeListener;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes23.dex */
public class DmtLoadingLayout extends FrameLayout implements IColorChangeListener, IScreenSizeView {
    public int mColorMode;
    public final String mDefaultContent;
    public int mIgnoreHeight;
    public DoubleColorBallAnimationView mProgress;
    public FrameLayout mProgressBarLayout;
    public boolean mUseScreenHeight;
    public TextView mWeakInfo;

    private void updateColorMode() {
    }

    public boolean com_bytedance_ies_dmt_ui_widget_DmtLoadingLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_dmt_ui_widget_DmtLoadingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private void adjustTopMargin() {
        if (!this.mUseScreenHeight) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mProgressBarLayout.getLayoutParams();
        int i = layoutParams.height;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        int screenHeight = (((ScreenUtils.getScreenHeight(getContext()) - this.mIgnoreHeight) - iArr[1]) / 2) - (i / 2);
        layoutParams.gravity = 49;
        layoutParams.topMargin = screenHeight;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mProgressBarLayout, layoutParams);
    }

    public DmtLoadingLayout(Context context) {
        this(context, null);
    }

    public void setStartAnimationAfterAttach(boolean z) {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.mProgress;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setStartAnimationAfterAttach(z);
        }
    }

    public void setWeakInfoShow(boolean z) {
        setWeakInfoShow(z, "", false);
    }

    @Override // com.bytedance.ies.dmt.ui.common.IColorChangeListener
    public void onColorModeChange(int i) {
        if (this.mColorMode != i) {
            this.mColorMode = i;
            updateColorMode();
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.IScreenSizeView
    public void setUseScreenHeight(int i) {
        this.mUseScreenHeight = true;
        this.mIgnoreHeight = i;
        adjustTopMargin();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.mProgress;
        if (doubleColorBallAnimationView == null) {
            return;
        }
        doubleColorBallAnimationView.setVisibility(i);
    }

    public void setProgressBarInfo(int i) {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        if (i > 0 && (doubleColorBallAnimationView = this.mProgress) != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) doubleColorBallAnimationView.getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mProgress, layoutParams);
        }
    }

    private void init(Context context) {
        View viewInflateLoadingLayout = inflateLoadingLayout(context, R.layout.__res_0x7f0d1ff9, this, true);
        this.mProgress = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflateLoadingLayout, R.id.ek7);
        this.mProgressBarLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflateLoadingLayout, R.id.u2b);
        this.mWeakInfo = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflateLoadingLayout, R.id._49t_res_0x7f0aca50);
    }

    public DmtLoadingLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean com_bytedance_ies_dmt_ui_widget_DmtLoadingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DmtLoadingLayout dmtLoadingLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(dmtLoadingLayout.com_bytedance_ies_dmt_ui_widget_DmtLoadingLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, dmtLoadingLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.DmtLoadingLayout", "com_bytedance_ies_dmt_ui_widget_DmtLoadingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DmtLoadingLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mColorMode = C1485805kz.LIZ.LIZ;
        this.mDefaultContent = "网络信号弱，马上加载完成";
        init(context);
    }

    public void setWeakInfoShow(boolean z, String str, boolean z2) {
        TextView textView = this.mWeakInfo;
        if (textView == null) {
            return;
        }
        if (z) {
            textView.setVisibility(0);
            if (!TextUtils.isEmpty(str) && "".equals(str)) {
                this.mWeakInfo.setText(str);
            } else {
                this.mWeakInfo.setText("网络信号弱，马上加载完成");
            }
            if (z2) {
                this.mWeakInfo.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
                return;
            }
            return;
        }
        textView.setVisibility(8);
    }

    public void setWeakInfoShow(boolean z, String str, int i) {
        TextView textView = this.mWeakInfo;
        if (textView == null) {
            return;
        }
        if (z) {
            textView.setVisibility(0);
            if (!TextUtils.isEmpty(str) && "".equals(str)) {
                this.mWeakInfo.setText(str);
            } else {
                this.mWeakInfo.setText("网络信号弱，马上加载完成");
            }
            this.mWeakInfo.setTextColor(i);
            return;
        }
        textView.setVisibility(8);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        adjustTopMargin();
    }

    public View inflateLoadingLayout(Context context, int i, ViewGroup viewGroup, boolean z) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, z);
    }
}
