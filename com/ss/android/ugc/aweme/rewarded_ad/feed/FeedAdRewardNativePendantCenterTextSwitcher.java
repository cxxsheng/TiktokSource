package com.ss.android.ugc.aweme.rewarded_ad.feed;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class FeedAdRewardNativePendantCenterTextSwitcher extends TextSwitcher {
    public static final AlphaAnimation a;
    public static final AlphaAnimation b;

    static {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(150L);
        a = alphaAnimation;
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(150L);
        b = alphaAnimation2;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rew.f.FeedAdRewardNativePendantCenterTextSwitcher", "com_ss_android_ugc_aweme_rewarded_ad_feed_FeedAdRewardNativePendantCenterTextSwitcher_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public FeedAdRewardNativePendantCenterTextSwitcher(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setInAnimation(a);
        setOutAnimation(b);
        setFactory(new ViewSwitcher.ViewFactory() { // from class: X.0BOQ
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1f78, null, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                C21398218ht.LIZLLL(textView);
                textView.setTypeface(textView.getTypeface(), 1);
                return textView;
            }
        });
    }
}
