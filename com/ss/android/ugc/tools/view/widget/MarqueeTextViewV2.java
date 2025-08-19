package com.ss.android.ugc.tools.view.widget;

import X.C0XNL;
import X.RunnableC1370300leb;
import X.RunnableC1370310lec;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.android.ugc.tools.view.widget.MarqueeTextViewV2;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class MarqueeTextViewV2 extends StyleTextView {
    public Marquee b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public final RunnableC1370300leb h;

    public final int getCount() {
        return this.d;
    }

    public final int getEndPosition() {
        return this.c;
    }

    public final int getSpeed() {
        return this.e;
    }

    public final int getTaskInterval() {
        return this.f;
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.g;
    }

    public final boolean LJIJJLI() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.g) {
            LJIL();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TimonTransmit.android_view_View_removeCallbacks(this, this.h);
        Marquee marquee = this.b;
        if (marquee != null && !marquee.LJII) {
            marquee.LJII = true;
        }
        setHorizontallyScrolling(false);
        setHorizontalFadingEdgeEnabled(false);
        setEllipsize(TextUtils.TruncateAt.END);
    }

    public final void LJIL() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.h);
        Marquee marquee = this.b;
        if (marquee != null && !marquee.LJII) {
            marquee.LJII = true;
        }
        if (LJIJJLI()) {
            setTextDirection(4);
            setLayoutDirection(1);
            invalidate();
            requestLayout();
        }
        TimonTransmit.android_view_View_postDelayed(this, this.h, 0L);
    }

    public static final class Marquee {
        public final MarqueeTextViewV2 LIZ;
        public int LIZIZ;
        public int LIZJ;
        public int LIZLLL;
        public int LJ;
        public final int LJFF;
        public final int LJI;
        public boolean LJII;
        public int LJIIIIZZ;
        public boolean LJIIIZ;
        public boolean LJIIJ;
        public final boolean LJIIJJI;
        public final RunnableC1370310lec LJIIL;

        public final void LIZ() {
            int i;
            int i2;
            int i3;
            if (this.LJII) {
                return;
            }
            int i4 = 1;
            int i5 = -1;
            if (this.LJIIIIZZ <= 0) {
                int i6 = this.LIZLLL;
                if (i6 > 0) {
                    this.LIZLLL = i6 - 1;
                    if (this.LJIIIZ) {
                        this.LJIIIZ = false;
                        this.LJIIIIZZ = this.LJFF;
                    } else {
                        MarqueeTextViewV2 marqueeTextViewV2 = this.LIZ;
                        int i7 = (-this.LJFF) - this.LJI;
                        if (this.LJIIJJI) {
                            i3 = -1;
                        } else {
                            i3 = 1;
                        }
                        marqueeTextViewV2.scrollBy(i7 * i3, 0);
                        this.LJIIIIZZ = this.LJFF + this.LJI;
                        final MarqueeTextViewV2$Marquee$scrollTaskInner$1 marqueeTextViewV2$Marquee$scrollTaskInner$1 = new MarqueeTextViewV2$Marquee$scrollTaskInner$1(this.LJIIL);
                        TimonTransmit.android_view_View_postOnAnimation(this.LIZ, new Runnable(marqueeTextViewV2$Marquee$scrollTaskInner$1) { // from class: X.0leY
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ Function0 a;

                            {
                                Intrinsics.checkNotNullParameter(marqueeTextViewV2$Marquee$scrollTaskInner$1, "function");
                                this.a = marqueeTextViewV2$Marquee$scrollTaskInner$1;
                            }

                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.a.invoke();
                            }
                        });
                        return;
                    }
                } else if (i6 < 0) {
                    if (this.LJIIIZ) {
                        this.LJIIIZ = false;
                        this.LJIIIIZZ = this.LJFF;
                    } else {
                        MarqueeTextViewV2 marqueeTextViewV22 = this.LIZ;
                        int i8 = (-this.LJFF) - this.LJI;
                        if (this.LJIIJJI) {
                            i2 = -1;
                        } else {
                            i2 = 1;
                        }
                        marqueeTextViewV22.scrollBy(i8 * i2, 0);
                        this.LJIIIIZZ = this.LJFF + this.LJI;
                        final Function0 marqueeTextViewV2$Marquee$scrollTaskInner$12 = new MarqueeTextViewV2$Marquee$scrollTaskInner$1(this.LJIIL);
                        TimonTransmit.android_view_View_postOnAnimation(this.LIZ, new Runnable(marqueeTextViewV2$Marquee$scrollTaskInner$12) { // from class: X.0leY
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ Function0 a;

                            {
                                Intrinsics.checkNotNullParameter(marqueeTextViewV2$Marquee$scrollTaskInner$12, "function");
                                this.a = marqueeTextViewV2$Marquee$scrollTaskInner$12;
                            }

                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.a.invoke();
                            }
                        });
                        return;
                    }
                } else if (this.LJIIJ) {
                    this.LJIIIIZZ = 0;
                } else {
                    if (!this.LJIIIZ) {
                        MarqueeTextViewV2 marqueeTextViewV23 = this.LIZ;
                        int i9 = (-this.LJFF) - this.LJI;
                        if (this.LJIIJJI) {
                            i = -1;
                        } else {
                            i = 1;
                        }
                        marqueeTextViewV23.scrollBy(i9 * i, 0);
                    }
                    this.LJIIJ = true;
                    if (this.LJIIIZ) {
                        this.LJIIIZ = true;
                        this.LJIIIIZZ = this.LJ;
                    } else {
                        this.LJIIIIZZ = this.LJI + this.LJ;
                    }
                    final Function0 marqueeTextViewV2$Marquee$scrollTaskInner$122 = new MarqueeTextViewV2$Marquee$scrollTaskInner$1(this.LJIIL);
                    TimonTransmit.android_view_View_postOnAnimation(this.LIZ, new Runnable(marqueeTextViewV2$Marquee$scrollTaskInner$122) { // from class: X.0leY
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ Function0 a;

                        {
                            Intrinsics.checkNotNullParameter(marqueeTextViewV2$Marquee$scrollTaskInner$122, "function");
                            this.a = marqueeTextViewV2$Marquee$scrollTaskInner$122;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.a.invoke();
                        }
                    });
                    return;
                }
            }
            int i10 = this.LJIIIIZZ;
            if (i10 <= 0) {
                this.LJII = true;
                return;
            }
            int i11 = this.LIZIZ;
            int i12 = (this.LIZJ * i11) / 1000;
            if (i12 > i10) {
                i12 = i10;
            } else if (i12 <= 0) {
                this.LJIIIIZZ = i10 - 1;
                int i13 = 1000 / i11;
                MarqueeTextViewV2 marqueeTextViewV24 = this.LIZ;
                if (!this.LJIIJJI) {
                    i5 = 1;
                }
                marqueeTextViewV24.scrollBy(i5, 0);
                final MarqueeTextViewV2$Marquee$innerMoveTask$1 marqueeTextViewV2$Marquee$innerMoveTask$1 = new MarqueeTextViewV2$Marquee$innerMoveTask$1(this.LJIIL);
                TimonTransmit.android_view_View_postOnAnimationDelayed(this.LIZ, new Runnable(marqueeTextViewV2$Marquee$innerMoveTask$1) { // from class: X.0leY
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Function0 a;

                    {
                        Intrinsics.checkNotNullParameter(marqueeTextViewV2$Marquee$innerMoveTask$1, "function");
                        this.a = marqueeTextViewV2$Marquee$innerMoveTask$1;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.a.invoke();
                    }
                }, i13);
                return;
            }
            this.LJIIIIZZ = i10 - i12;
            MarqueeTextViewV2 marqueeTextViewV25 = this.LIZ;
            if (this.LJIIJJI) {
                i4 = -1;
            }
            marqueeTextViewV25.scrollBy(i12 * i4, 0);
            final MarqueeTextViewV2$Marquee$innerMoveTask$2 marqueeTextViewV2$Marquee$innerMoveTask$2 = new MarqueeTextViewV2$Marquee$innerMoveTask$2(this.LJIIL);
            TimonTransmit.android_view_View_postOnAnimationDelayed(this.LIZ, new Runnable(marqueeTextViewV2$Marquee$innerMoveTask$2) { // from class: X.0leY
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(marqueeTextViewV2$Marquee$innerMoveTask$2, "function");
                    this.a = marqueeTextViewV2$Marquee$innerMoveTask$2;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            }, this.LIZJ);
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [X.0lec] */
        public Marquee(MarqueeTextViewV2 marqueeTextViewV2) {
            Intrinsics.checkNotNullParameter(marqueeTextViewV2, "marqueeTextViewV2");
            this.LIZ = marqueeTextViewV2;
            this.LIZIZ = 40;
            this.LIZJ = 10;
            this.LIZLLL = -1;
            this.LJII = true;
            this.LJIIIZ = true;
            this.LJIIL = new Runnable() { // from class: X.0lec
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ();
                }
            };
            this.LJFF = (int) marqueeTextViewV2.getPaint().measureText(marqueeTextViewV2.getText().toString());
            this.LJI = (marqueeTextViewV2.getMeasuredWidth() - marqueeTextViewV2.getPaddingLeft()) - marqueeTextViewV2.getPaddingRight();
            this.LJIIJJI = marqueeTextViewV2.LJIJJLI();
        }
    }

    public final void setCount(int i) {
        this.d = i;
    }

    public final void setEndPosition(int i) {
        this.c = i;
    }

    public final void setSpeed(int i) {
        this.e = i;
    }

    public final void setTaskInterval(int i) {
        this.f = i;
    }

    @Override // com.ss.android.ugc.tools.view.style.StyleTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.MarqueeTextViewV2", "com_ss_android_ugc_tools_view_widget_MarqueeTextViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setMarqueeEnable$creativex_lib_runtime_release(boolean z) {
        if (this.g != z) {
            this.g = z;
            if (z) {
                LJIL();
                return;
            }
            TimonTransmit.android_view_View_removeCallbacks(this, this.h);
            Marquee marquee = this.b;
            if (marquee != null && !marquee.LJII) {
                marquee.LJII = true;
            }
            setHorizontallyScrolling(false);
            setHorizontalFadingEdgeEnabled(false);
            setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        Marquee marquee = this.b;
        if (marquee != null && !marquee.LJII) {
            marquee.LJII = true;
        }
        this.b = null;
        super.setText(charSequence, bufferType);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0leb] */
    public MarqueeTextViewV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = -1;
        this.e = 40;
        this.f = 25;
        this.h = new Runnable() { // from class: X.0leb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MarqueeTextViewV2 marqueeTextViewV2 = this.a;
                if (((int) marqueeTextViewV2.getPaint().measureText(marqueeTextViewV2.getText().toString())) - ((marqueeTextViewV2.getMeasuredWidth() - marqueeTextViewV2.getPaddingLeft()) - marqueeTextViewV2.getPaddingRight()) > 0) {
                    marqueeTextViewV2.setHorizontallyScrolling(true);
                    marqueeTextViewV2.setHorizontalFadingEdgeEnabled(true);
                    marqueeTextViewV2.setEllipsize(null);
                    MarqueeTextViewV2.Marquee marquee = new MarqueeTextViewV2.Marquee(marqueeTextViewV2);
                    marqueeTextViewV2.b = marquee;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((Object) marqueeTextViewV2.getText());
                    sb.append(' ');
                    String str = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(str, "str");
                    int iMeasureText = (int) marqueeTextViewV2.getPaint().measureText(str);
                    if (iMeasureText >= 0) {
                        marquee.LJ = iMeasureText;
                        MarqueeTextViewV2.Marquee marquee2 = marqueeTextViewV2.b;
                        if (marquee2 != null) {
                            marquee2.LIZLLL = marqueeTextViewV2.d;
                            int i2 = (int) ((marqueeTextViewV2.e * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
                            if (i2 > 0) {
                                marquee2.LIZIZ = i2;
                            } else {
                                throw new IllegalArgumentException("speed must > 0");
                            }
                        }
                        MarqueeTextViewV2.Marquee marquee3 = marqueeTextViewV2.b;
                        if (marquee3 != null) {
                            int i3 = marqueeTextViewV2.f;
                            if (i3 > 0) {
                                marquee3.LIZJ = i3;
                                if (marquee3.LJII) {
                                    marquee3.LJII = false;
                                    marquee3.LIZ();
                                    return;
                                }
                                return;
                            }
                            throw new IllegalArgumentException("taskInterval must > 0");
                        }
                        return;
                    }
                    throw new IllegalArgumentException("endPosition must >= 0");
                }
            }
        };
    }
}
