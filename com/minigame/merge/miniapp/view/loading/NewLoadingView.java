package com.minigame.merge.miniapp.view.loading;

import X.C0JU3;
import X.C0XNL;
import X.C496360JRv;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.view.loading.NewLoadingView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class NewLoadingView extends RelativeLayout {
    public AnimatorSet A;
    public AnimatorSet B;
    public AnimatorSet C;
    public C0JU3 a;
    public C0JU3 b;
    public C0JU3 c;
    public int d;
    public int e;
    public int f;
    public int[] g;
    public int[] h;
    public int[] i;
    public RelativeLayout j;
    public RelativeLayout k;
    public RelativeLayout l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f8318m;
    public ObjectAnimator n;
    public ObjectAnimator o;
    public ObjectAnimator p;
    public ObjectAnimator q;
    public ObjectAnimator r;
    public ObjectAnimator s;

    /* renamed from: t, reason: collision with root package name */
    public ObjectAnimator f8319t;
    public ObjectAnimator u;
    public ObjectAnimator v;
    public ObjectAnimator w;
    public ObjectAnimator x;
    public ObjectAnimator y;
    public AnimatorSet z;

    public final void LIZ() {
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0JU0
            public CallbackRunnable _d_p;
            public final /* synthetic */ double a = 1.0d;

            @Override // java.lang.Runnable
            public final void run() {
                NewLoadingView newLoadingView = this.b;
                newLoadingView.a.setColor(newLoadingView.d);
                this.b.a.setAlpha(1.0f);
                this.b.a.setScaleX(1.0f);
                this.b.a.setScaleY(1.0f);
                NewLoadingView newLoadingView2 = this.b;
                C0JU3 c0ju3 = newLoadingView2.a;
                newLoadingView2.getContext();
                c0ju3.LIZ((int) (C496360JRv.LIZIZ(12.0f) * this.a));
            }
        });
        TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0JU2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NewLoadingView newLoadingView = this.a;
                newLoadingView.b.setColor(newLoadingView.e);
                this.a.b.setAlpha(1.0f);
                this.a.b.setScaleX(1.0f);
                this.a.b.setScaleY(1.0f);
                this.a.b.LIZ(0);
            }
        });
        TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.0JU1
            public CallbackRunnable _d_p;
            public final /* synthetic */ double a = 1.0d;

            @Override // java.lang.Runnable
            public final void run() {
                NewLoadingView newLoadingView = this.b;
                newLoadingView.c.setColor(newLoadingView.f);
                this.b.c.setAlpha(1.0f);
                this.b.c.setScaleX(1.0f);
                this.b.c.setScaleY(1.0f);
                NewLoadingView newLoadingView2 = this.b;
                C0JU3 c0ju3 = newLoadingView2.c;
                newLoadingView2.getContext();
                c0ju3.LIZ((int) ((-C496360JRv.LIZIZ(12.0f)) * this.a));
            }
        });
        invalidate();
    }

    public final void LIZJ() {
        AnimatorSet animatorSet = this.z;
        if (animatorSet != null) {
            if (animatorSet.isRunning()) {
                AppBrandLogger.d("tmg_NewLoadingView", "set.cancelDownload()");
                this.z.removeAllListeners();
                this.z.end();
                this.z.cancel();
            }
            this.z = null;
        }
    }

    public final void LIZIZ() {
        C0JU3 c0ju3 = this.a;
        int[] iArr = this.g;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(c0ju3, "color", iArr[0], iArr[1]);
        this.n = objectAnimatorOfInt;
        objectAnimatorOfInt.setDuration(300L);
        this.n.setEvaluator(new ArgbEvaluator());
        this.n.setRepeatMode(2);
        this.n.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a, "scaleX", 1.0f, 1.2f);
        this.o = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(300L);
        this.o.setInterpolator(new LinearInterpolator());
        this.o.setRepeatMode(2);
        this.o.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.a, "scaleY", 1.0f, 1.2f);
        this.p = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setDuration(300L);
        this.p.setInterpolator(new LinearInterpolator());
        this.p.setRepeatMode(2);
        this.p.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.a, "alpha", 0.0f, 1.0f);
        this.q = objectAnimatorOfFloat3;
        objectAnimatorOfFloat3.setDuration(300L);
        this.q.setInterpolator(new LinearInterpolator());
        this.q.setRepeatMode(2);
        this.q.setRepeatCount(-1);
        AnimatorSet animatorSet = new AnimatorSet();
        this.A = animatorSet;
        animatorSet.playTogether(this.n, this.o, this.p);
        C0JU3 c0ju32 = this.b;
        int[] iArr2 = this.h;
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(c0ju32, "color", iArr2[0], iArr2[1]);
        this.r = objectAnimatorOfInt2;
        objectAnimatorOfInt2.setDuration(300L);
        this.r.setEvaluator(new ArgbEvaluator());
        this.r.setRepeatMode(2);
        this.r.setRepeatCount(-1);
        this.r.setStartDelay(100L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.b, "scaleX", 1.0f, 1.2f);
        this.s = objectAnimatorOfFloat4;
        objectAnimatorOfFloat4.setDuration(300L);
        this.s.setInterpolator(new LinearInterpolator());
        this.s.setRepeatMode(2);
        this.s.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.b, "scaleY", 1.0f, 1.2f);
        this.f8319t = objectAnimatorOfFloat5;
        objectAnimatorOfFloat5.setDuration(300L);
        this.f8319t.setInterpolator(new LinearInterpolator());
        this.f8319t.setRepeatMode(2);
        this.f8319t.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.b, "alpha", 0.0f, 1.0f);
        this.u = objectAnimatorOfFloat6;
        objectAnimatorOfFloat6.setDuration(300L);
        this.u.setInterpolator(new LinearInterpolator());
        this.u.setRepeatMode(2);
        this.u.setRepeatCount(-1);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.B = animatorSet2;
        animatorSet2.playTogether(this.r, this.s, this.f8319t);
        this.B.setStartDelay(100L);
        C0JU3 c0ju33 = this.c;
        int[] iArr3 = this.i;
        ObjectAnimator objectAnimatorOfInt3 = ObjectAnimator.ofInt(c0ju33, "color", iArr3[0], iArr3[1]);
        this.v = objectAnimatorOfInt3;
        objectAnimatorOfInt3.setDuration(300L);
        this.v.setEvaluator(new ArgbEvaluator());
        this.v.setRepeatMode(2);
        this.v.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.c, "scaleX", 1.0f, 1.2f);
        this.w = objectAnimatorOfFloat7;
        objectAnimatorOfFloat7.setDuration(300L);
        this.w.setInterpolator(new LinearInterpolator());
        this.w.setRepeatMode(2);
        this.w.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.c, "scaleY", 1.0f, 1.2f);
        this.x = objectAnimatorOfFloat8;
        objectAnimatorOfFloat8.setDuration(300L);
        this.x.setInterpolator(new LinearInterpolator());
        this.x.setRepeatMode(2);
        this.x.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.c, "alpha", 0.0f, 1.0f);
        this.y = objectAnimatorOfFloat9;
        objectAnimatorOfFloat9.setDuration(300L);
        this.y.setInterpolator(new LinearInterpolator());
        this.y.setRepeatMode(2);
        this.y.setRepeatCount(-1);
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.C = animatorSet3;
        animatorSet3.playTogether(this.v, this.w, this.x);
        this.C.setStartDelay(200L);
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.z = animatorSet4;
        animatorSet4.playTogether(this.A, this.B, this.C);
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(0.48f, 0.04f, 0.52f, 0.96f, 1.0f, 1.0f);
        this.z.setInterpolator(PathInterpolatorCompat.create(0.48f, 0.04f, 0.52f, 0.96f));
        this.z.start();
    }

    public void setLoadingPoint1AnimColor(int[] iArr) {
        this.g = iArr;
    }

    public void setLoadingPoint1OrgColor(int i) {
        this.d = i;
    }

    public void setLoadingPoint2AnimColor(int[] iArr) {
        this.h = iArr;
    }

    public void setLoadingPoint2OrgColor(int i) {
        this.e = i;
    }

    public void setLoadingPoint3AnimColor(int[] iArr) {
        this.i = iArr;
    }

    public void setLoadingPoint3OrgColor(int i) {
        this.f = i;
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.loa5.NewLoadingView", "com_minigame_merge_miniapp_view_loading_NewLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public NewLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF");
        this.g = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4dFFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF")};
        this.h = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4dFFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF")};
        this.i = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4dFFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF")};
        this.a = new C0JU3(context);
        this.b = new C0JU3(context);
        this.c = new C0JU3(context);
        this.j = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) C496360JRv.LIZIZ(5.0f), (int) C496360JRv.LIZIZ(8.0f));
        layoutParams.addRule(14);
        this.j.addView(this.a, layoutParams);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.k = relativeLayout;
        relativeLayout.addView(this.b, layoutParams);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        this.l = relativeLayout2;
        relativeLayout2.addView(this.c, layoutParams);
        this.f8318m = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        this.f8318m.addView(this.j, layoutParams2);
        this.f8318m.addView(this.k, layoutParams2);
        this.f8318m.addView(this.l, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(13);
        addView(this.f8318m, layoutParams3);
    }
}
