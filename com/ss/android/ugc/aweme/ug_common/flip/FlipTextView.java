package com.ss.android.ugc.aweme.ug_common.flip;

import X.C0XNL;
import X.C10882047h;
import X.C10884047j;
import Y.AUListenerS0S0202000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class FlipTextView extends View {
    public final Paint a;
    public List<String> b;
    public int c;
    public int d;
    public String e;
    public String f;
    public int g;
    public final Rect h;
    public ValueAnimator i;
    public final C10884047j j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlipTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        LIZIZ(text, true);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug_.flip.FlipTextView", "com_ss_android_ugc_aweme_ug_common_flip_FlipTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTextAttr(C10882047h attr) {
        Intrinsics.checkNotNullParameter(attr, "attr");
        Integer num = attr.LIZ;
        if (num != null && attr.LIZIZ != null && attr.LIZJ != null) {
            this.a.setColor(num.intValue());
            Float f = attr.LIZIZ;
            if (f != null) {
                this.a.setTextSize(f.floatValue());
            }
            Typeface typeface = attr.LIZJ;
            if (typeface != null) {
                this.a.setTypeface(typeface);
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Paint.FontMetrics fontMetrics = this.a.getFontMetrics();
        float height = ((-(fontMetrics.ascent + fontMetrics.descent)) / 2.0f) + (getHeight() / 2.0f);
        canvas.drawText(this.f, getWidth() / 2.0f, this.g + height, this.a);
        canvas.drawText(this.e, getWidth() / 2.0f, height + this.g + getHeight(), this.a);
    }

    public final void LIZIZ(String str, boolean z) {
        this.g = 0;
        this.e = "";
        this.f = str;
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.i = null;
        if (z) {
            this.b = null;
            this.c = 0;
            this.d = 0;
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        IntRange indices;
        Paint paint = this.a;
        String str = this.f;
        int iMax = 0;
        paint.getTextBounds(str, 0, str.length(), this.h);
        int iHeight = this.h.height();
        int iMeasureText = (int) this.a.measureText(this.f);
        List<String> list = this.b;
        if (list != null && (indices = CollectionsKt__CollectionsKt.getIndices(list)) != null && indices.contains(this.c) && indices.contains(this.d)) {
            Iterator<Integer> it = new IntRange(this.c, this.d).iterator();
            while (it.hasNext()) {
                iMax = Math.max(iMax, (int) this.a.measureText(list.get(((IntIterator) it).nextInt())));
            }
            if (iMax > 0) {
                iMeasureText = iMax;
            }
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            size = RangesKt___RangesKt.coerceAtMost(size, iMeasureText);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != 1073741824) {
            size2 = RangesKt___RangesKt.coerceAtMost(size2, iHeight);
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FlipTextView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0, 0);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setAntiAlias(true);
        paint.setColor(-1);
        this.a = paint;
        this.e = "";
        this.f = "";
        this.h = new Rect();
        this.j = new C10884047j(this);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    public final void LIZ(final List<String> flipTextList, int i, final int i2, Function1<? super ValueAnimator, Unit> animatorBlock) {
        boolean z;
        Intrinsics.checkNotNullParameter(flipTextList, "flipTextList");
        Intrinsics.checkNotNullParameter(animatorBlock, "animatorBlock");
        IntRange indices = CollectionsKt__CollectionsKt.getIndices(flipTextList);
        int first = indices.getFirst();
        if (i <= indices.getLast() && first <= i) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int first2 = indices.getFirst();
            if (i2 <= indices.getLast() && first2 <= i2) {
                if (i2 == i) {
                    ValueAnimator valueAnimator = this.i;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    this.i = null;
                    setText(flipTextList.get(i));
                    return;
                }
                if (i2 > i) {
                    ValueAnimator valueAnimator2 = this.i;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    LIZIZ(flipTextList.get(i), false);
                    this.b = flipTextList;
                    this.c = i;
                    this.d = i2;
                    requestLayout();
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    animatorBlock.invoke(valueAnimatorOfFloat);
                    this.i = valueAnimatorOfFloat;
                    if (valueAnimatorOfFloat != null) {
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.047i
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                this.a.j.getClass();
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                this.a.LIZIZ(flipTextList.get(i2), false);
                                this.a.j.onAnimationEnd(animation);
                            }
                        });
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0202000_1(i, this, i2, flipTextList, 3));
                    }
                    TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.047k
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ValueAnimator valueAnimator3 = this.a.i;
                            if (valueAnimator3 != null) {
                                valueAnimator3.start();
                            }
                        }
                    });
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invalid params, from>to, from=");
                sb.append(i);
                sb.append(", to=");
                sb.append(i2);
                ALog.i("FlipTextView", StringBuilderCache.release(sb));
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invalid params, from=");
        sb2.append(i);
        sb2.append(", to=");
        sb2.append(i2);
        ALog.i("FlipTextView", StringBuilderCache.release(sb2));
    }
}
