package com.ss.android.ugc.aweme.infoSticker.widget;

import X.C0XNL;
import X.C1G59;
import X.C418520GMl;
import X.C423810Gcq;
import X.InterfaceC619850OCu;
import Y.AUListenerS199S0100000_14;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.infoSticker.customsticker.helper.Coordinate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class AnimationPathView extends View {
    public final ArrayList<Path> a;
    public final ArrayList<Path> b;
    public final ArrayList<PathMeasure> c;
    public final Paint d;
    public float e;
    public float f;
    public List<? extends List<Coordinate>> g;
    public boolean h;
    public ValueAnimator i;
    public int j;
    public float k;
    public boolean l;

    public final InterfaceC619850OCu getCompleteListener() {
        return null;
    }

    public final void setCompleteListener(InterfaceC619850OCu interfaceC619850OCu) {
    }

    public final ValueAnimator getAnimator() {
        return this.i;
    }

    public final boolean getDynamicLength() {
        return this.l;
    }

    public final float getLength() {
        return this.e;
    }

    public final List<List<Coordinate>> getPoints() {
        return this.g;
    }

    public final float getRatio() {
        return this.k;
    }

    public final int getRepeatCount() {
        return this.j;
    }

    public final boolean getShowAnimation() {
        return this.h;
    }

    public final float getValue() {
        return this.f;
    }

    public final void setDynamicLength(boolean z) {
        this.l = z;
    }

    public final void setLength(float f) {
        this.e = f;
    }

    public final void setValue(float f) {
        this.f = f;
    }

    public final void setAnimator(ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<set-?>");
        this.i = valueAnimator;
    }

    public final void setRepeatCount(int i) {
        this.j = i;
        this.i.setRepeatCount(i);
    }

    public final void setRatio(float f) {
        this.k = f;
        this.d.setStrokeWidth(C423810Gcq.LIZIZ(getContext(), 2.0f) / f);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inf2.w.AnimationPathView", "com_ss_android_ugc_aweme_infoSticker_widget_AnimationPathView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPoints(List<? extends List<Coordinate>> list) {
        this.g = list;
        if (list != null) {
            this.a.clear();
            this.b.clear();
            this.c.clear();
            int size = list.size();
            if (size >= 0) {
                int i = 0;
                while (true) {
                    this.a.add(new Path());
                    this.b.add(new Path());
                    this.c.add(new PathMeasure());
                    if (i != size) {
                        i++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void setShowAnimation(boolean z) {
        this.h = z;
        if (z) {
            this.i.start();
            C1G59.LJIILIIL(C418520GMl.LIZIZ, "AnimationPathView# Start animation");
        } else {
            this.i.cancel();
            C1G59.LJIILIIL(C418520GMl.LIZIZ, "AnimationPathView# cancel animation");
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        List<? extends List<Coordinate>> list;
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.h && (list = this.g) != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                List<Coordinate> list2 = (List) obj;
                Path path = this.a.get(i);
                Intrinsics.checkNotNullExpressionValue(path, "get(...)");
                Path path2 = path;
                Path path3 = this.b.get(i);
                Intrinsics.checkNotNullExpressionValue(path3, "get(...)");
                Path path4 = path3;
                PathMeasure pathMeasure = this.c.get(i);
                Intrinsics.checkNotNullExpressionValue(pathMeasure, "get(...)");
                PathMeasure pathMeasure2 = pathMeasure;
                path2.moveTo(((Coordinate) list2.get(0)).getX(), ((Coordinate) list2.get(0)).getY());
                for (Coordinate coordinate : list2) {
                    path2.lineTo(coordinate.getX(), coordinate.getY());
                }
                path2.close();
                pathMeasure2.setPath(path2, true);
                this.e = pathMeasure2.getLength();
                path4.reset();
                path4.lineTo(0.0f, 0.0f);
                float f2 = 0.2f;
                if (this.l) {
                    float f3 = this.e;
                    float f4 = this.f;
                    float f5 = f3 * f4;
                    if (0.0f <= f4 && f4 <= 0.2f) {
                        f = f4 * 2;
                    } else if (0.2f <= f4 && f4 <= 0.4f) {
                        f = 0.4f;
                    } else {
                        f = ((1 - f4) * 2.0f) / 3.0f;
                    }
                    pathMeasure2.getSegment(f5, (f3 * f) + f5, path4, true);
                } else {
                    float f6 = this.e;
                    float f7 = this.f;
                    float f8 = f6 * f7;
                    if (0.0f <= f7 && f7 <= 0.2f) {
                        f2 = f7;
                    } else if (0.2f > f7 || f7 > 0.8f) {
                        f2 = 1.0f - f7;
                    }
                    pathMeasure2.getSegment(f8, (f6 * f2) + f8, path4, true);
                }
                canvas.drawPath(path4, this.d);
                i = i2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimationPathView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        this.b = new ArrayList<>();
        this.c = new ArrayList<>();
        Paint paint = new Paint();
        this.d = paint;
        this.k = 1.0f;
        paint.setAntiAlias(true);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
        paint.setStrokeWidth(C423810Gcq.LIZIZ(context, 2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
        this.i = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS199S0100000_14(this, 37));
        this.i.setDuration(1200L);
        this.i.setInterpolator(new AccelerateDecelerateInterpolator());
        this.i.setRepeatCount(this.j);
        TimonTransmit.android_animation_Animator_addListener(this.i, new Animator.AnimatorListener() { // from class: X.0OCs
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getCompleteListener();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getCompleteListener();
            }
        });
    }
}
