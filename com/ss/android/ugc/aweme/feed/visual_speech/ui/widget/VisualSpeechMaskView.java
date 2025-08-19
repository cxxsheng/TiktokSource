package com.ss.android.ugc.aweme.feed.visual_speech.ui.widget;

import X.C0G0D;
import X.C0XNL;
import X.C19VL;
import X.C21592119Vk;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class VisualSpeechMaskView extends View {
    public C21592119Vk a;
    public TextView b;
    public int c;
    public int d;
    public final Paint e;

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public final C21592119Vk getSelectionSegment() {
        return this.a;
    }

    public final TextView getTextView() {
        return this.b;
    }

    public final void setSelectionSegment(C21592119Vk c21592119Vk) {
        this.a = c21592119Vk;
    }

    public final void setTextView(final TextView textView) {
        this.b = textView;
        if (textView != null) {
            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.19Vl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c = textView.getLineHeight();
                    this.a.d = (int) textView.getLineSpacingExtra();
                    this.a.setMeasuredDimension(textView.getMeasuredWidth(), textView.getMeasuredHeight());
                }
            });
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vis3.ui.w.VisualSpeechMaskView", "com_ss_android_ugc_aweme_feed_visual_speech_ui_widget_VisualSpeechMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Integer numValueOf;
        float f;
        float f2;
        float f3;
        float f4;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        C21592119Vk c21592119Vk = this.a;
        if (c21592119Vk != null && (c21592119Vk.LIZIZ != 0 || c21592119Vk.LIZ != 0)) {
            TextView textView = this.b;
            if (textView != null) {
                numValueOf = Integer.valueOf(textView.getPaddingTop());
            } else {
                numValueOf = null;
            }
            int iLJI = C0G0D.LJI(numValueOf);
            int i = c21592119Vk.LJ;
            int i2 = c21592119Vk.LJFF;
            float f5 = c21592119Vk.LJI + 0.0f;
            float f6 = iLJI;
            float f7 = c21592119Vk.LJII + 0.0f + f6;
            float f8 = c21592119Vk.LJIIIIZZ + 0.0f;
            float f9 = c21592119Vk.LJIIIZ + 0.0f + f6;
            float measuredWidth = getMeasuredWidth() + 0.0f;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("drawSelectionBackground: ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            C19VL.LIZIZ("VisualSpeechMaskView", StringBuilderCache.release(sb), true);
            if (i == i2) {
                int i3 = c21592119Vk.LIZLLL;
                if (i2 == i3 - 1) {
                    f4 = f9 + this.c;
                } else {
                    f4 = (f9 + this.c) - this.d;
                }
                if (i2 == i3 - 1) {
                    f7 += this.d;
                }
                canvas.drawRect(f5, f7, f8, f4, this.e);
            } else if (i2 - i == 1) {
                if (f5 < f8) {
                    f2 = this.c + f7;
                } else {
                    f2 = (this.c + f7) - this.d;
                }
                canvas.drawRect(f5, f7, measuredWidth, f2, this.e);
                if (i2 == c21592119Vk.LIZLLL - 1) {
                    f3 = f9 + this.c;
                } else {
                    f3 = (f9 + this.c) - this.d;
                }
                canvas.drawRect(0.0f, f7 + this.c, f8, f3, this.e);
            } else {
                canvas.drawRect(f5, f7, measuredWidth, f7 + this.c, this.e);
                canvas.drawRect(0.0f, f7 + this.c, measuredWidth, f9, this.e);
                if (i2 == c21592119Vk.LIZLLL - 1) {
                    f = this.c + f9;
                } else {
                    f = (this.c + f9) - this.d;
                }
                canvas.drawRect(0.0f, f9, f8, f, this.e);
            }
        }
        canvas.restore();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSpeechMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1A04498D"));
        this.e = paint;
    }
}
