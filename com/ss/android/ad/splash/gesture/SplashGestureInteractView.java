package com.ss.android.ad.splash.gesture;

import X.AbstractC21360818br;
import X.C21359518be;
import X.C21366418cl;
import X.C21371218dX;
import X.C2198208cb;
import Y.AUListenerS227S0100000_44;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.ss.android.ad.splash.core.model.compliance.GestureInteractArea;
import com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class SplashGestureInteractView extends C21366418cl {
    public GestureInteractArea d;
    public NormalAdButton e;
    public View f;
    public Rect g;
    public int h;
    public boolean i;
    public int j;
    public float k;
    public final Path l;

    /* renamed from: m, reason: collision with root package name */
    public final PointF f8337m;
    public final PointF n;
    public final Lazy o;

    private final Paint getMPaint() {
        return (Paint) this.o.getValue();
    }

    public final void LJIIJ() {
        boolean zLJIIIZ;
        GestureInteractArea gestureInteractArea = this.d;
        if (gestureInteractArea == null) {
            return;
        }
        int i = gestureInteractArea.LJIIIIZZ;
        if ((i == 1 || i == 2) && getMEventCallBack() != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS227S0100000_44(this, 1));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.18dS
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    View view = this.a.f;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    NormalAdButton normalAdButton = this.a.e;
                    if (normalAdButton != null) {
                        normalAdButton.setVisibility(8);
                    }
                }
            });
            valueAnimatorOfFloat.start();
            int i2 = gestureInteractArea.LJIIIIZZ;
            if (i2 != 1) {
                if (i2 == 2) {
                    C21371218dX c21371218dX = new C21371218dX();
                    c21371218dX.LIZIZ = gestureInteractArea.LJIIJ;
                    zLJIIIZ = LJIIIZ(c21371218dX);
                }
            } else {
                C21371218dX c21371218dX2 = new C21371218dX();
                c21371218dX2.LIZ = gestureInteractArea.LJIIIZ;
                zLJIIIZ = LJIIIZ(c21371218dX2);
            }
            if (zLJIIIZ) {
                return;
            }
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("refer", "slide");
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("trigger_method", "interactive_gesture");
        map2.put("interaction", "slide");
        AbstractC21360818br mEventCallBack = getMEventCallBack();
        if (mEventCallBack != null) {
            mEventCallBack.LJI(null, new PointF(0.0f, 0.0f), map, map2, 1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        canvas.drawPath(this.l, getMPaint());
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0158  */
    @Override // X.C21366418cl, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ad.splash.gesture.SplashGestureInteractView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public SplashGestureInteractView(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
        this.g = new Rect();
        this.l = new Path();
        this.f8337m = new PointF();
        this.n = new PointF();
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 54));
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66E91E63"));
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(C2198208cb.LIZIZ(getContext(), 3.0f));
    }
}
