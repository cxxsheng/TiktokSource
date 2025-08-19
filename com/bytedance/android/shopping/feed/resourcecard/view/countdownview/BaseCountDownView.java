package com.bytedance.android.shopping.feed.resourcecard.view.countdownview;

import X.C0DKN;
import X.C0DLD;
import X.C0XNL;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ActivityCountDownTimer;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class BaseCountDownView extends LinearLayoutCompat {
    public TextView a;
    public TextView b;
    public TextView c;
    public final Lazy d;
    public Long e;
    public C0DLD f;
    public final C0DKN g;

    public abstract int getLayout();

    public final TextView getTvHours() {
        return this.a;
    }

    public final TextView getTvMins() {
        return this.b;
    }

    public final TextView getTvSecs() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LIZIZ();
    }

    public final ActivityCountDownTimer getCountDownTimer() {
        return (ActivityCountDownTimer) this.d.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getCountDownTimer().stopCountDown();
    }

    public final void LIZIZ() {
        Long l = this.e;
        if (l != null) {
            getCountDownTimer().startCountDown(SystemClock.elapsedRealtime() / 1000, (SystemClock.elapsedRealtime() / 1000) + l.longValue(), this.g, null);
        }
    }

    public final void setTvHours(TextView textView) {
        this.a = textView;
    }

    public final void setTvMins(TextView textView) {
        this.b = textView;
    }

    public final void setTvSecs(TextView textView) {
        this.c = textView;
    }

    public void LIZJ(long j) {
        long j2 = j / 1000;
        if (j2 > 0) {
            TextView textView = this.a;
            if (textView != null) {
                textView.setText(String.valueOf(j2 / 3600));
            }
            TextView textView2 = this.b;
            if (textView2 != null) {
                textView2.setText(String.valueOf((j2 % 3600) / 60));
            }
            TextView textView3 = this.c;
            if (textView3 != null) {
                textView3.setText(String.valueOf((j2 % 3600) % 60));
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.countdownview.BaseCountDownView", "com_bytedance_android_shopping_feed_resourcecard_view_countdownview_BaseCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0DKN] */
    public BaseCountDownView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(392));
        this.g = new SecKillCountDownTimer.CountDownTimerListener() { // from class: X.0DKN
            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onStart() {
            }

            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onFinish() {
                C0DLD c0dld = this.a.f;
                if (c0dld != null) {
                    c0dld.LIZ();
                }
            }

            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onTick(long j) {
                this.a.LIZJ(j);
            }
        };
        ShoppingAsyncInflater.Companion.get(context).getView(getLayout(), this, true);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2f0_res_0x7f0ab8f9);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2o__res_0x7f0aba72);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._29g_res_0x7f0abda4);
    }
}
