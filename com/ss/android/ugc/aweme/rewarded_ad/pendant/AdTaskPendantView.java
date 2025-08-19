package com.ss.android.ugc.aweme.rewarded_ad.pendant;

import X.C0XNL;
import X.C1130750fQE;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieListener;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.pendant_base.view.base.SimpleRoundProgress;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AdTaskPendantView extends C1130750fQE {
    public static final /* synthetic */ int D = 0;
    public Map<Integer, View> C;

    public final void setBannerText(String str) {
        if (str != null && str.length() != 0) {
            ((TextView) a(R.id.bo2)).setText(str);
        }
    }

    public final void setProgress(float f) {
        if (f >= 0.0f && f <= 1.0f) {
            ((SimpleRoundProgress) a(R.id.progress_view)).setProgress(f);
        }
    }

    public final View a(int i) {
        if (this.C == null) {
            this.C = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.C.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.C.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C1130750fQE, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rew.pen1.AdTaskPendantView", "com_ss_android_ugc_aweme_rewarded_ad_pendant_AdTaskPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setBannerTextColor(String str) {
        if (str != null && str.length() != 0) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            if ((str.length() == 7 || str.length() == 9) && str.charAt(0) == '#') {
                ((TextView) a(R.id.bo2)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            }
        }
    }

    public final void setLottie(final String str) {
        if (str != null && str.length() != 0) {
            ((LottieAnimationView) a(R.id.lottie_view)).setAnimationFromUrl(str);
            ((LottieAnimationView) a(R.id.lottie_view)).setFailureListener(new LottieListener() { // from class: X.0fKT
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lottie ");
                    sb.append(str);
                    sb.append(" load failed, fallback to ad_task_pendant_lottie.json");
                    StringBuilderCache.release(sb);
                    ((LottieAnimationView) this.a(R.id.lottie_view)).setAnimation("ad_task_pendant_lottie.json");
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdTaskPendantView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.C = new LinkedHashMap();
    }
}
