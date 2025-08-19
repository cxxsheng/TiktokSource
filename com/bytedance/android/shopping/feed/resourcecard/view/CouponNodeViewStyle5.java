package com.bytedance.android.shopping.feed.resourcecard.view;

import X.C0DE8;
import X.C0DHV;
import X.C0DK1;
import X.C0DK3;
import X.C0XNL;
import X.C341470DKc;
import X.C345790DaI;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ActivityCountDownTimer;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class CouponNodeViewStyle5 extends C0DK1 implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int e = 0;
    public final ECDraweeView a;
    public final TextView b;
    public final CouponCountDownView c;
    public final TextView d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            stopCountDown();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void stopCountDown() {
        ActivityCountDownTimer activityCountDownTimer;
        CouponCountDownView couponCountDownView = this.c;
        if (couponCountDownView != null && (activityCountDownTimer = couponCountDownView.d) != null) {
            activityCountDownTimer.stopCountDown();
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0DKD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleOwner lifecycleOwner;
                Lifecycle lifecycle;
                Object context = this.a.getContext();
                if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.removeObserver(this.a);
                }
            }
        });
    }

    @Override // X.C0DK1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.f.res8.v.CouponNodeViewStyle5", "com_bytedance_android_shopping_feed_resourcecard_view_CouponNodeViewStyle5_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponNodeViewStyle5(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d13, this, true);
        this.a = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_o_res_0x7f0a26a5);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_l_res_0x7f0a26a2);
        this.c = (CouponCountDownView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dpi);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e9y);
    }

    @Override // X.C0DK1
    public final void LIZ(C0DE8 anchorInflowFeedItem) {
        C0DK3 c0dk3LIZLLL;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Long lValueOf;
        Long lLIZ;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        C0DHV c0dhvLJIIIIZZ = anchorInflowFeedItem.LJIIIIZZ();
        if (c0dhvLJIIIIZZ != null && (c0dk3LIZLLL = c0dhvLJIIIIZZ.LIZLLL()) != null) {
            TextView textView = this.b;
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C345790DaI.LIZ(c0dk3LIZLLL.LJIIIIZZ()));
                sb.append(getContext().getString(R.string.__res_0x7f112888));
                textView.setText(StringBuilderCache.release(sb));
            }
            ECFrescoHelper.bindImage(this.a, c0dk3LIZLLL.LIZJ());
            CouponCountDownView couponCountDownView = this.c;
            if (couponCountDownView != null) {
                ActivityCountDownTimer activityCountDownTimer = new ActivityCountDownTimer();
                C341470DKc c341470DKcLJIIJ = c0dk3LIZLLL.LJIIJ();
                if (c341470DKcLJIIJ != null && (lLIZ = c341470DKcLJIIJ.LIZ()) != null) {
                    lValueOf = Long.valueOf(lLIZ.longValue() + (SystemClock.elapsedRealtime() / 1000));
                } else {
                    lValueOf = null;
                }
                couponCountDownView.f = new ALambdaS838S0100000_7(this, 573);
                if (lValueOf != null) {
                    lValueOf.longValue();
                    couponCountDownView.LIZIZ(lValueOf.longValue());
                    if (couponCountDownView.d == null) {
                        couponCountDownView.d = activityCountDownTimer;
                    }
                    ActivityCountDownTimer activityCountDownTimer2 = couponCountDownView.d;
                    if (activityCountDownTimer2 != null) {
                        activityCountDownTimer2.startCountDown(SystemClock.elapsedRealtime() / 1000, lValueOf.longValue(), couponCountDownView.e, null);
                    }
                }
            }
            Object context = getContext();
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(this);
            }
        }
    }
}
