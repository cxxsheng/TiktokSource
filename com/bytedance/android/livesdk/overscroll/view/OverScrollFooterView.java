package com.bytedance.android.livesdk.overscroll.view;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class OverScrollFooterView extends FrameLayout {
    public LinearLayout a;
    public LiveDoubleColorBallAnimationView b;
    public TextView c;
    public TextView d;
    public boolean e;

    public final float getTextAlpha() {
        if (this.e) {
            TextView textView = this.d;
            if (textView == null) {
                return 0.0f;
            }
            return textView.getAlpha();
        }
        TextView textView2 = this.c;
        if (textView2 == null) {
            return 0.0f;
        }
        return textView2.getAlpha();
    }

    public final void setTextAlpha(float f) {
        if (this.e) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setAlpha(f);
                return;
            }
            return;
        }
        TextView textView2 = this.c;
        if (textView2 == null) {
            return;
        }
        textView2.setAlpha(f);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.overscroll.v.OverScrollFooterView", "com_bytedance_android_livesdk_overscroll_view_OverScrollFooterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverScrollFooterView(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4008, this, true);
        this.b = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ga__res_0x7f0a2d31);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pwp);
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.py__res_0x7f0a6a05);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pwl);
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a55c));
        }
    }

    public final void setLoading(boolean z) {
        if (this.e) {
            LinearLayout linearLayout = this.a;
            if (linearLayout != null) {
                UtilityKotlinExtentionsKt.LJIL(linearLayout);
            }
            TextView textView = this.c;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView);
            }
            if (z) {
                TextView textView2 = this.d;
                if (textView2 != null) {
                    textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a55d));
                }
                LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.b;
                if (liveDoubleColorBallAnimationView != null) {
                    liveDoubleColorBallAnimationView.setVisibility(0);
                }
                LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = this.b;
                if (liveDoubleColorBallAnimationView2 != null) {
                    liveDoubleColorBallAnimationView2.startAnimate();
                    return;
                }
                return;
            }
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView3 = this.b;
            if (liveDoubleColorBallAnimationView3 != null) {
                liveDoubleColorBallAnimationView3.setVisibility(8);
            }
            TextView textView3 = this.d;
            if (textView3 == null) {
                return;
            }
            textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a55c));
            return;
        }
        TextView textView4 = this.c;
        if (textView4 != null) {
            UtilityKotlinExtentionsKt.LJIL(textView4);
        }
        LinearLayout linearLayout2 = this.a;
        if (linearLayout2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(linearLayout2);
    }
}
