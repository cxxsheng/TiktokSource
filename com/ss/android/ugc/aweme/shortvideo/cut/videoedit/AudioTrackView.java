package com.ss.android.ugc.aweme.shortvideo.cut.videoedit;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.AudioTrackView;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class AudioTrackView extends View {
    public long a;
    public final Paint b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final Lazy f;
    public int g;

    public final long getDuraion() {
        return this.a;
    }

    public final float getEndPosition() {
        return this.d.right;
    }

    private final Bitmap getSrcBitmap() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Bitmap) value;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d.width() > 0 && !getSrcBitmap().isRecycled()) {
            getSrcBitmap().recycle();
        }
    }

    public final void setDuraion(long j) {
        this.a = j;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.videoedit.AudioTrackView", "com_ss_android_ugc_aweme_shortvideo_cut_videoedit_AudioTrackView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.d.width() <= 0) {
            return;
        }
        this.c.right = (getMeasuredHeight() * getSrcBitmap().getWidth()) / getSrcBitmap().getHeight();
        this.c.bottom = getMeasuredHeight();
        this.d.bottom = getMeasuredHeight();
        canvas.save();
        canvas.translate(this.g, 0.0f);
        canvas.clipRect(this.d);
        canvas.drawBitmap(getSrcBitmap(), this.e, this.c, this.b);
        canvas.restore();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioTrackView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new Paint();
        this.c = new Rect();
        this.d = new Rect(0, 0, 0, 0);
        this.e = new Rect(0, 0, 0, 0);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 555));
    }

    public final void LIZ(final float f, final float f2, final long j) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Ps8
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                if (this.a.getMeasuredWidth() <= 0) {
                    return;
                }
                this.a.setDuraion(j);
                if (UIUtils.isRTL(this.a)) {
                    AudioTrackView audioTrackView = this.a;
                    audioTrackView.d.right = audioTrackView.getMeasuredWidth();
                    this.a.d.left = (int) (r0.getMeasuredWidth() - f2);
                } else {
                    Rect rect = this.a.d;
                    rect.left = 0;
                    rect.right = (int) f2;
                }
                AudioTrackView audioTrackView2 = this.a;
                audioTrackView2.g = (int) f;
                audioTrackView2.invalidate();
            }
        });
    }
}
