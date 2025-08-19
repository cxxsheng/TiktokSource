package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C0E4J;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.ui.widget.LocateAwemeInListBtn;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import defpackage.v2;

/* loaded from: classes14.dex */
public class LocateAwemeInListBtn extends LinearLayout {
    public static final int i = UnitUtils.dp2px(108.0d);
    public static final int j = UnitUtils.dp2px(44.0d);
    public View.OnClickListener a;
    public DmtTextView b;
    public View c;
    public View d;
    public RotateAnimation e;
    public AnimationSet f;
    public AnimationSet g;
    public int h;

    public void setText(int i2) {
        this.b.setText(i2);
    }

    public final void LIZIZ(boolean z) {
        AnimationSet animationSet;
        clearAnimation();
        if (z) {
            if (!ViewUtils.LJI(this)) {
                animationSet = this.f;
            } else {
                return;
            }
        } else if (ViewUtils.LJI(this)) {
            if (ViewUtils.LJI(this) && !isShown()) {
                setVisibility(4);
                return;
            }
            animationSet = this.g;
        } else {
            return;
        }
        startAnimation(animationSet);
        setVisibility(0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.LocateAwemeInListBtn", "com_ss_android_ugc_aweme_profile_ui_widget_LocateAwemeInListBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setColorStyle(boolean z) {
        if (z) {
            setBackgroundResource(R.drawable.__res_0x7f084ef5);
            this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0615ed));
            this.c.setBackgroundResource(R.drawable.__res_0x7f085004);
            this.d.setBackgroundResource(R.drawable.__res_0x7f085035);
            return;
        }
        setBackgroundResource(R.drawable.__res_0x7f084ef4);
        this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
        this.c.setBackgroundResource(R.drawable.__res_0x7f085003);
        this.d.setBackgroundResource(R.drawable.__res_0x7f085034);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View.OnClickListener onClickListenerDelegate;
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onClickListenerDelegate = new C0E4J(this, onClickListener);
        } else {
            onClickListenerDelegate = onClickListener;
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            onClickListenerDelegate = new OnClickListenerDelegate(this, onClickListenerDelegate);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(onClickListenerDelegate);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
        this.a = onClickListener;
    }

    public final void LIZ(int i2, boolean z) {
        if (this.h == i2) {
            return;
        }
        this.h = i2;
        if (i2 == 0) {
            if (!z) {
                this.c.animate().cancel();
                this.c.setRotation(0.0f);
                return;
            } else {
                this.c.animate().rotation(0.0f).setDuration((long) ((Math.abs(this.c.getRotation() - 0.0f) / 180.0d) * 300.0d)).start();
                return;
            }
        }
        if (!z) {
            this.c.animate().cancel();
            this.c.setRotation(180.0f);
        } else {
            this.c.animate().rotation(180.0f).setDuration((long) ((Math.abs(this.c.getRotation() - 180.0f) / 180.0d) * 300.0d)).start();
        }
    }

    public LocateAwemeInListBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setMinimumWidth(i);
        setMinimumHeight(j);
        ViewCompat.setElevation(this, 5.0f);
        DmtTextView dmtTextView = new DmtTextView(getContext());
        this.b = dmtTextView;
        dmtTextView.setText(R.string.__res_0x7f116f51);
        this.b.setTypeface(Typeface.defaultFromStyle(1));
        this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
        this.b.setTextSize(1, 15.0f);
        this.b.setLineHeight(UnitUtils.dp2px(20.0d));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = UnitUtils.dp2px(5.0d);
        addView(this.b, layoutParams);
        int iDp2px = UnitUtils.dp2px(12.0d);
        View view = new View(getContext());
        this.c = view;
        view.setBackgroundResource(R.drawable.__res_0x7f085003);
        addView(this.c, new LinearLayout.LayoutParams(iDp2px, iDp2px));
        float f = iDp2px / 2;
        this.c.setPivotX(f);
        this.c.setPivotY(f);
        View view2 = new View(getContext());
        this.d = view2;
        view2.setBackgroundResource(R.drawable.__res_0x7f085034);
        addView(this.d, new LinearLayout.LayoutParams(iDp2px, iDp2px));
        this.c.setVisibility(0);
        this.d.setVisibility(8);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 43200.0f, 1, 0.5f, 1, 0.5f);
        this.e = rotateAnimation;
        rotateAnimation.setDuration(120000L);
        this.e.setInterpolator(new LinearInterpolator());
        this.e.setRepeatCount(-1);
        this.e.setRepeatMode(1);
        AnimationSet animationSet = new AnimationSet(true);
        this.f = animationSet;
        animationSet.addAnimation(new AlphaAnimation(0.0f, 1.0f));
        this.f.setDuration(300L);
        AnimationSet animationSet2 = new AnimationSet(true);
        this.g = animationSet2;
        animationSet2.addAnimation(new AlphaAnimation(1.0f, 0.0f));
        this.g.setDuration(300L);
        this.g.setAnimationListener(new Animation.AnimationListener() { // from class: X.0Wlg
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                this.a.setVisibility(4);
                LocateAwemeInListBtn locateAwemeInListBtn = this.a;
                locateAwemeInListBtn.c.setVisibility(0);
                locateAwemeInListBtn.d.setVisibility(8);
                locateAwemeInListBtn.e.cancel();
                locateAwemeInListBtn.d.clearAnimation();
                locateAwemeInListBtn.clearAnimation();
            }
        });
        DmtTextView dmtTextView2 = this.b;
        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
        profileLargeFontModeUtil.getClass();
        dmtTextView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        profileLargeFontModeUtil.LIZLLL(12, this.c);
        profileLargeFontModeUtil.LIZLLL(12, this.d);
        float fLJIIZILJ = ProfileLargeFontModeUtil.LJIIZILJ(12) / 2;
        this.c.setPivotX(fLJIIZILJ);
        this.c.setPivotY(fLJIIZILJ);
    }
}
