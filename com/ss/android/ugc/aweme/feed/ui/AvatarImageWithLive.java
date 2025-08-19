package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import X.C2265751DfW;
import X.C814370VqK;
import X.C814470VqU;
import X.C928740aAP;
import Y.ACallableS396S0100000_9;
import Y.AContinuationS685S0100000_40;
import Y.AObjectS333S0100000_44;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.TextViewCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.experiment.LiveScrollableAreaExp;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import defpackage.v2;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AvatarImageWithLive extends RelativeLayout {
    public static final /* synthetic */ int k = 0;
    public SmartAvatarBorderView a;
    public AppCompatTextView b;
    public AutoRecycleFeedRemoteImageView c;
    public float d;
    public float e;
    public final boolean f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;

    public SmartAvatarBorderView getAvatarImageView() {
        return this.a;
    }

    private RelativeLayout.LayoutParams getAvatarLayoutParams() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    public final void LIZJ() {
        LIZLLL(false, 1, null);
    }

    private RelativeLayout.LayoutParams getDynamicLiveLayoutParams() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), 1);
        layoutParams.addRule(13);
        return layoutParams;
    }

    private RelativeLayout.LayoutParams getLiveLayoutParams() {
        Pair<Integer, Integer> pairLJIILL;
        if (!C2265751DfW.LIZIZ.LIZJ() && !FeedLargeScreenAdaption.LIZJ()) {
            pairLJIILL = C814370VqK.LIZLLL();
        } else {
            pairLJIILL = C814470VqU.LJIILL();
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) UIUtils.dip2Px(getContext(), pairLJIILL.getFirst().intValue()), (int) UIUtils.dip2Px(getContext(), pairLJIILL.getSecond().intValue()));
        layoutParams.addRule(10);
        layoutParams.addRule(14);
        layoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), 1);
        return layoutParams;
    }

    public void setBorderColor(int i) {
        SmartAvatarBorderView smartAvatarBorderView = this.a;
        if (smartAvatarBorderView != null) {
            smartAvatarBorderView.setBorderColor(i);
        }
    }

    public static int LIZ(User user) {
        if (user == null) {
            return 0;
        }
        long j = user.liveStatus;
        if (j == 2) {
            return 3;
        }
        if (j != 3 && !C928740aAP.LJ(user)) {
            return 1;
        }
        return 2;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.ava5", "com_ss_android_ugc_aweme_feed_ui_AvatarImageWithLive_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        ViewParent parent2;
        if (!this.f) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2 && LIZIZ(this.d, this.e)) {
                float fAbs = Math.abs(motionEvent.getX() - this.d);
                float fAbs2 = Math.abs(motionEvent.getY() - this.e);
                if (!LIZIZ(motionEvent.getX(), motionEvent.getY())) {
                    ViewParent parent3 = getParent();
                    if (parent3 != null) {
                        parent3.requestDisallowInterceptTouchEvent(false);
                    }
                } else if ((fAbs > this.i || fAbs2 > this.j) && (parent2 = getParent()) != null) {
                    parent2.requestDisallowInterceptTouchEvent(false);
                }
            }
        } else {
            this.d = motionEvent.getX();
            this.e = motionEvent.getY();
            if (LIZIZ(motionEvent.getX(), motionEvent.getY()) && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final boolean LIZIZ(float f, float f2) {
        if (f > this.g && f2 > this.h && f < getWidth() - this.g && f2 < getHeight() - this.h) {
            return true;
        }
        return false;
    }

    public AvatarImageWithLive(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f = LiveScrollableAreaExp.LIZ().LJFF();
        this.g = UIUtils.dip2Px(getContext(), LiveScrollableAreaExp.LIZ().LJIIIZ());
        this.h = UIUtils.dip2Px(getContext(), LiveScrollableAreaExp.LIZ().LJI());
        this.i = UIUtils.dip2Px(getContext(), LiveScrollableAreaExp.LIZ().LJII());
        this.j = UIUtils.dip2Px(getContext(), LiveScrollableAreaExp.LIZ().LJIIIIZZ());
        SmartAvatarBorderView smartAvatarBorderView = new SmartAvatarBorderView(getContext());
        this.a = smartAvatarBorderView;
        smartAvatarBorderView.getHierarchy().setPlaceholderImage(R.color.__res_0x7f060040, ScalingUtils.ScaleType.CENTER_CROP);
        addView(this.a, getAvatarLayoutParams());
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.b = appCompatTextView;
        appCompatTextView.setVisibility(8);
        addView(this.b, getLiveLayoutParams());
        AutoRecycleFeedRemoteImageView autoRecycleFeedRemoteImageView = new AutoRecycleFeedRemoteImageView(getContext());
        this.c = autoRecycleFeedRemoteImageView;
        autoRecycleFeedRemoteImageView.setVisibility(8);
        this.c.setActualImageResource(R.drawable.__res_0x7f0813ee);
        addView(this.c, getDynamicLiveLayoutParams());
    }

    public final void LIZLLL(boolean z, int i, JSONObject jSONObject) {
        AppCompatTextView appCompatTextView = this.b;
        if (appCompatTextView == null) {
            return;
        }
        if (!z) {
            appCompatTextView.setVisibility(8);
            return;
        }
        try {
            TextViewCompat.setAutoSizeTextTypeWithDefaults(appCompatTextView, 0);
            this.b.setText("");
            if (i != 2) {
                if (i == 3) {
                    this.b.setVisibility(8);
                    this.c.setVisibility(0);
                    if (jSONObject == null) {
                        return;
                    }
                    Task.call(new ACallableS396S0100000_9(jSONObject, 9), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS685S0100000_40(this, 2), Task.UI_THREAD_EXECUTOR);
                    return;
                }
                this.b.setVisibility(0);
                AwemePaasTargetUtilsKt.call(new AObjectS333S0100000_44(this, 12));
                this.c.setVisibility(8);
                return;
            }
            this.b.setVisibility(0);
            this.b.setBackgroundResource(R.drawable.__res_0x7f0813f2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.ava5", "sliv", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
