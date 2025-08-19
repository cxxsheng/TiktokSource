package com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view;

import X.C0QID;
import X.C0XNL;
import Y.AUListenerS200S0100000_15;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewBoxView;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class PreviewBoxView extends View {
    public Paint a;
    public ValueAnimator b;
    public RectF c;
    public int d;
    public final Rect e;
    public final float f;
    public final float g;
    public int h;
    public final C0QID i;

    private float getHalfMaskAlpha() {
        return 0.5f;
    }

    public Rect getVisibleRect() {
        if (this.c == null) {
            return new Rect();
        }
        Rect rect = new Rect();
        RectF rectF = this.c;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        return rect;
    }

    public final void LIZ() {
        RectF rectF = this.c;
        if (rectF != null) {
            rectF.setEmpty();
        }
        if (this.c == null) {
            this.c = new RectF();
        }
        if (this.e.isEmpty()) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int i = getLayoutParams().width;
        int i2 = getLayoutParams().height;
        if ((i > 0 && i2 > 0) || (width != 0 && height != 0)) {
            this.c.set(this.e);
            invalidate();
        }
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        super.setPivotX(f);
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        super.setPivotY(f);
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
    }

    public final void LIZJ(int i) {
        setState(1);
        if (i > 0) {
            QmiHandler.removeMessages2(this.i, 0);
            C0QID c0qid = this.i;
            c0qid.sendMessageDelayed(Message.obtain(c0qid, 0, Boolean.TRUE), i);
            postInvalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.c;
        if (rectF != null && !rectF.isEmpty()) {
            canvas.save();
            canvas.drawColor(this.d);
            canvas.drawRect(this.c, this.a);
            canvas.restore();
        }
    }

    public void setMaskAlpha(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMaskAlpha ");
        sb.append(f);
        String message = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(message, "message");
        setAlpha(f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.pre2.v.PreviewBoxView", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_preview_view_PreviewBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setState(int i) {
        int i2 = this.h;
        this.h = i;
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && i2 != 3) {
                    QmiHandler.removeMessages2(this.i, 0);
                    return;
                }
                return;
            }
            QmiHandler.removeMessages2(this.i, 0);
            ValueAnimator valueAnimator = this.b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.b = null;
            }
            setMaskAlpha(this.g);
            return;
        }
        QmiHandler.removeMessages2(this.i, 0);
        ValueAnimator valueAnimator2 = this.b;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.b = null;
        }
        setMaskAlpha(this.f);
    }

    public final void LIZIZ(boolean z) {
        if (!z) {
            setState(2);
            return;
        }
        setState(3);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getAlpha(), this.g);
        this.b = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setEvaluator(new FloatEvaluator());
        this.b.setDuration(200L);
        this.b.addUpdateListener(new AUListenerS200S0100000_15(this, 18));
        TimonTransmit.android_animation_Animator_addListener(this.b, new AnimatorListenerAdapter() { // from class: X.0QIE
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.setState(2);
                PreviewBoxView previewBoxView = this.a;
                previewBoxView.b = null;
                previewBoxView.getClass();
            }
        });
        this.b.start();
    }

    public PreviewBoxView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = new Rect();
        this.f = getHalfMaskAlpha();
        this.g = 0.99f;
        this.h = 0;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0QID
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    if (message.what == 0) {
                        this.r.LIZIZ(((Boolean) message.obj).booleanValue());
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "PreviewBoxView_<init>_uiHandler");
        this.i = (C0QID) transmitHandler;
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060558);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZ();
    }
}
