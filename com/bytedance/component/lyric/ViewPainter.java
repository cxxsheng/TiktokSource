package com.bytedance.component.lyric;

import X.AbstractC652820PcL;
import X.C0PYT;
import X.C0XNL;
import X.C652110PbC;
import X.C652160PbH;
import X.C652170PbI;
import X.C652880PcR;
import Y.AUListenerS165S0300000_15;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.component.lyric.ViewPainter;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class ViewPainter extends View implements C0PYT {
    public C652880PcR a;
    public C652160PbH b;
    public int c;
    public boolean d;
    public ValueAnimator e;
    public int f;
    public RectF g;
    public int h;
    public final Rect i;
    public Function2<? super Integer, ? super Integer, Unit> j;
    public LyricsDisplayConfig k;
    public C652110PbC l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7461m;
    public final Rect n;

    public final int getAnimationY() {
        return this.f;
    }

    public final LyricsDisplayConfig getDisplayConfig() {
        return this.k;
    }

    public final RectF getDynamicRectF() {
        return this.g;
    }

    public final boolean getInScroll() {
        return this.f7461m;
    }

    public final C652110PbC getLyricRequest() {
        return this.l;
    }

    public final Rect getLyricsRect() {
        return this.n;
    }

    public final ValueAnimator getScrollAnimator() {
        return this.e;
    }

    @Override // X.C0PYT
    public final void reset() {
        ValueAnimator valueAnimator;
        this.a = null;
        this.b = null;
        this.d = false;
        ValueAnimator valueAnimator2 = this.e;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.e) != null) {
            valueAnimator.cancel();
        }
        this.c = -1;
        this.f = 0;
        this.g = new RectF();
        invalidate();
    }

    public final void setAnimating(boolean z) {
        this.d = z;
    }

    public final void setAnimationY(int i) {
        this.f = i;
    }

    public final void setInScroll(boolean z) {
        this.f7461m = z;
    }

    public final void setLyricRequest(C652110PbC c652110PbC) {
        this.l = c652110PbC;
    }

    public final void setScrollAnimator(ValueAnimator valueAnimator) {
        this.e = valueAnimator;
    }

    public final void setDisplayConfig(LyricsDisplayConfig lyricsDisplayConfig) {
        Intrinsics.checkNotNullParameter(lyricsDisplayConfig, "<set-?>");
        this.k = lyricsDisplayConfig;
    }

    public final void setDynamicRectF(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        this.g = rectF;
    }

    @Override // X.C0PYT
    public void setSizeChangeListener(Function2<? super Integer, ? super Integer, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.j = cb;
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
                CatcherTrace.reportThrowable(e, "c.b.com3.lyr.ViewPainter", "com_bytedance_component_lyric_ViewPainter_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Map<String, Rect> map;
        String str;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C652880PcR c652880PcR = this.a;
        if (c652880PcR != null) {
            String str2 = c652880PcR.LIZLLL;
            if (str2 == null) {
                str2 = "";
            }
            Rect rect = this.n;
            Paint paint = this.k.LJIIJ;
            C652110PbC c652110PbC = this.l;
            if (c652110PbC != null) {
                map = c652110PbC.LJIIL;
            } else {
                map = null;
            }
            rect.set(LIZIZ(paint, str2, map));
            AbstractC652820PcL abstractC652820PcL = this.k.LJII;
            int measuredWidth = getMeasuredWidth();
            getMeasuredHeight();
            float fLIZJ = abstractC652820PcL.LIZJ(measuredWidth);
            AbstractC652820PcL abstractC652820PcL2 = this.k.LJII;
            getMeasuredWidth();
            float fLIZLLL = abstractC652820PcL2.LIZLLL(this.n, getMeasuredHeight(), this.f);
            if (this.f7461m) {
                this.h = this.k.LJI + 1;
            } else {
                this.h = this.k.LJI;
            }
            if (this.k.LJI < 0) {
                this.h = 0;
            }
            int i = this.h;
            int i2 = 1;
            while (true) {
                float f = 0.0f;
                if (i2 >= i) {
                    break;
                }
                boolean z = c652880PcR.LJII;
                C652110PbC c652110PbC2 = this.l;
                if (c652110PbC2 != null) {
                    C652880PcR c652880PcR2 = (C652880PcR) C652170PbI.LJ(this.c + i2, c652110PbC2.LJIIIIZZ);
                    if (c652880PcR2 == null || (str = c652880PcR2.LIZLLL) == null) {
                        str = "";
                    }
                    this.i.set(LIZIZ(this.k.LJIIIIZZ, str, c652110PbC2.LJIIJJI));
                    if (z) {
                        f = this.k.LIZIZ;
                    }
                    LyricsDisplayConfig lyricsDisplayConfig = this.k;
                    float f2 = lyricsDisplayConfig.LIZ;
                    float f3 = C652170PbI.LIZ;
                    canvas.drawText(str, fLIZJ, (this.i.height() * i2) + fLIZLLL + (((int) ((f2 * f3) + 0.5f)) * i2) + ((int) ((f * f3) + 0.5f)), lyricsDisplayConfig.LJIIIIZZ);
                }
                i2++;
            }
            canvas.save();
            C652160PbH c652160PbH = this.b;
            if (c652160PbH != null && c652160PbH.LJ == 3) {
                RectF rectF = this.g;
                canvas.clipRect(0.0f, 0.0f, rectF.left, rectF.bottom);
            }
            LyricsDisplayConfig lyricsDisplayConfig2 = this.k;
            Float f4 = lyricsDisplayConfig2.LJIIIZ;
            if (f4 != null) {
                if (lyricsDisplayConfig2.LJIILJJIL) {
                    lyricsDisplayConfig2.LJIIJ.setStrokeWidth(f4.floatValue());
                } else {
                    lyricsDisplayConfig2.LJIIJ.setStrokeWidth(0.0f);
                }
                canvas.drawText(str2, fLIZJ, fLIZLLL, this.k.LJIIJ);
                this.k.LJIIJ.setStrokeWidth(0.0f);
            }
            LyricsDisplayConfig lyricsDisplayConfig3 = this.k;
            Shader shader = lyricsDisplayConfig3.LJIILLIIL;
            if (shader != null) {
                lyricsDisplayConfig3.LJIIJJI.setShader(shader);
            }
            canvas.drawText(str2, fLIZJ, fLIZLLL, this.k.LJIIJJI);
            canvas.restore();
            C652160PbH c652160PbH2 = this.b;
            if (c652160PbH2 != null && c652160PbH2.LJ == 3) {
                canvas.clipRect(this.g);
                canvas.drawText(str2, fLIZJ, fLIZLLL, this.k.LJIIJ);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPainter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -1;
        this.g = new RectF();
        this.h = 2;
        this.i = new Rect();
        this.k = new LyricsDisplayConfig();
        this.n = new Rect();
    }

    public static Rect LIZIZ(Paint paint, String str, Map map) {
        if (map != null && map.get(str) != null) {
            Rect rect = (Rect) map.get(str);
            if (rect == null) {
                return new Rect();
            }
            return rect;
        }
        Rect rect2 = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect2);
        if (map == null) {
            return rect2;
        }
        map.put(str, rect2);
        return rect2;
    }

    @Override // X.C0PYT
    public final void LIZ(C652110PbC request, final C652160PbH node, LyricsDisplayConfig displayConfig) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(displayConfig, "displayConfig");
        if (!Intrinsics.areEqual(request, this.l)) {
            reset();
        }
        this.l = request;
        this.k = displayConfig;
        this.b = node;
        displayConfig.LJII.LIZ(this.g, getMeasuredHeight(), getMeasuredWidth(), node.LJFF, node.LJI, true);
        if (node.LIZIZ < 0) {
            return;
        }
        if (!this.d && this.c != node.LIZ) {
            final int i = node.LIZ;
            ValueAnimator valueAnimator = this.e;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                ValueAnimator valueAnimator2 = this.e;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator valueAnimator3 = this.e;
                if (valueAnimator3 != null) {
                    valueAnimator3.removeAllUpdateListeners();
                }
                ValueAnimator valueAnimator4 = this.e;
                if (valueAnimator4 != null) {
                    valueAnimator4.removeAllListeners();
                }
                this.f = 0;
            }
            this.d = true;
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            Ref.IntRef intRef2 = new Ref.IntRef();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.n.height());
            this.e = valueAnimatorOfInt;
            if (valueAnimatorOfInt != null) {
                valueAnimatorOfInt.setDuration(230L);
            }
            ValueAnimator valueAnimator5 = this.e;
            if (valueAnimator5 != null) {
                valueAnimator5.addUpdateListener(new AUListenerS165S0300000_15(this, intRef2, intRef, 3));
            }
            ValueAnimator valueAnimator6 = this.e;
            if (valueAnimator6 != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimator6, new AnimatorListenerAdapter() { // from class: X.0PcG
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ViewPainter viewPainter = this.a;
                        if (viewPainter.b == null) {
                            return;
                        }
                        viewPainter.setAnimationY(0);
                        this.a.setAnimating(false);
                        ViewPainter viewPainter2 = this.a;
                        viewPainter2.c = i;
                        viewPainter2.a = node.LIZJ;
                        viewPainter2.setInScroll(false);
                        this.a.getDynamicRectF().left = 0.0f;
                        this.a.invalidate();
                    }
                });
            }
            ValueAnimator valueAnimator7 = this.e;
            if (valueAnimator7 != null) {
                valueAnimator7.start();
                return;
            }
            return;
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        Function2<? super Integer, ? super Integer, Unit> function2 = this.j;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i), Integer.valueOf(i2));
        }
        C652160PbH c652160PbH = this.b;
        if (c652160PbH != null) {
            this.k.LJII.LIZ(this.g, i, i2, c652160PbH.LJFF, c652160PbH.LJI, true);
        }
    }
}
