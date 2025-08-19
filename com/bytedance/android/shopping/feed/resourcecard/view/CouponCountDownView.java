package com.bytedance.android.shopping.feed.resourcecard.view;

import X.C0DKM;
import X.C0XNL;
import android.content.Context;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CouponCountDownView extends LinearLayoutCompat {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public ActivityCountDownTimer d;
    public final C0DKM e;
    public Function0<Unit> f;

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.CouponCountDownView", "com_bytedance_android_shopping_feed_resourcecard_view_CouponCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(long j) {
        int i;
        int i2;
        int i3;
        double d = j;
        if (d > 0.0d) {
            i2 = (int) (d / 3600000);
            double d2 = d - (3600000 * i2);
            i3 = (int) (d2 / 60000);
            i = (int) ((d2 - (60000 * i3)) / 1000);
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
        }
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f1128a4, Integer.valueOf(i2)));
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setText(getContext().getString(R.string.__res_0x7f1128a4, Integer.valueOf(i3)));
        }
        TextView textView3 = this.c;
        if (textView3 != null) {
            textView3.setText(getContext().getString(R.string.__res_0x7f1128a4, Integer.valueOf(i)));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CouponCountDownView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0DKM] */
    public CouponCountDownView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d0f, this, true);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2f0_res_0x7f0ab8f9);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2o__res_0x7f0aba72);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._29g_res_0x7f0abda4);
        this.e = new SecKillCountDownTimer.CountDownTimerListener() { // from class: X.0DKM
            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onStart() {
            }

            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onFinish() {
                this.a.LIZIZ(0L);
                Function0<Unit> function0 = this.a.f;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onTick(long j) {
                this.a.LIZIZ(j);
            }
        };
    }
}
