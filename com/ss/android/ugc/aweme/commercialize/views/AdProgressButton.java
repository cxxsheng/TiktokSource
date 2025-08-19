package com.ss.android.ugc.aweme.commercialize.views;

import X.C0XNL;
import Y.AUListenerS206S0100000_21;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AdProgressButton extends View implements DownloadStatusChangeListener {
    public final float a;
    public final float b;
    public ValueAnimator c;
    public int d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public int h;
    public int i;
    public String j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9213m;
    public final Lazy n;
    public final Lazy o;
    public int p;

    public final int getDownloadStatus() {
        return this.p;
    }

    public final int getIdleColor() {
        return this.d;
    }

    public final String getIdleText() {
        return this.l;
    }

    public final String getText() {
        return this.j;
    }

    private final int getLoadTextColor() {
        return ((Number) this.g.getValue()).intValue();
    }

    private final int getLoadingColor() {
        return ((Number) this.e.getValue()).intValue();
    }

    private final Paint getRectPaint() {
        return (Paint) this.n.getValue();
    }

    private final Paint getTextPaint() {
        return (Paint) this.o.getValue();
    }

    public final int getIdleTextColor() {
        return ((Number) this.f.getValue()).intValue();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void LIZJ() {
        this.k = true;
        if (this.f9213m) {
            LIZ(getLoadingColor(), this.d, 300L);
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        this.p = 0;
        this.f9213m = true;
        if (this.k) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = this.h;
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0609af);
        }
        LIZLLL(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, getIdleTextColor(), this.l);
    }

    public final void setDownloadStatus(int i) {
        this.p = i;
    }

    public final void setIdleColor(int i) {
        this.d = i;
    }

    public final void setIdleText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.l = str;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.j = str;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
        this.p = 4;
        this.f9213m = false;
        int i = this.d;
        String string = getContext().getResources().getString(R.string.__res_0x7f11733e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZLLL(i, getLoadTextColor(), string);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
        this.p = 5;
        this.f9213m = false;
        int i = this.d;
        String string = getContext().getResources().getString(R.string.__res_0x7f11149b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZLLL(i, getIdleTextColor(), string);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
        this.p = 6;
        this.f9213m = false;
        int i = this.d;
        String string = getContext().getResources().getString(R.string.__res_0x7f114de1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZLLL(i, getIdleTextColor(), string);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.adp4", "com_ss_android_ugc_aweme_commercialize_views_AdProgressButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        getRectPaint().setColor(this.h);
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        float f = this.b;
        canvas.drawRoundRect(rectF, f, f, getRectPaint());
        if (this.i > 0) {
            canvas.save();
            canvas.clipRect(new RectF(0.0f, 0.0f, (this.i / 100.0f) * getWidth(), getHeight()));
            float f2 = this.b;
            canvas.drawRoundRect(rectF, f2, f2, getRectPaint());
            canvas.restore();
        }
        canvas.drawText(this.j, getWidth() / 2.0f, ((getHeight() - getTextPaint().getFontMetrics().top) - getTextPaint().getFontMetrics().bottom) / 2.0f, getTextPaint());
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
        this.p = 1;
        this.f9213m = false;
        LIZ(this.d, getLoadingColor(), 250L);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) throws Resources.NotFoundException {
        this.p = 3;
        this.f9213m = false;
        int i2 = this.d;
        String string = getContext().getResources().getString(R.string.__res_0x7f111f0a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZLLL(i2, getLoadTextColor(), string);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        this.p = 2;
        boolean zIsRunning = false;
        this.f9213m = false;
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            zIsRunning = valueAnimator.isRunning();
        }
        if (zIsRunning) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('%');
            this.j = StringBuilderCache.release(sb);
            this.i = i;
            invalidate();
            return;
        }
        this.h = getLoadingColor();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i);
        sb2.append('%');
        this.j = StringBuilderCache.release(sb2);
        this.i = i;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdProgressButton(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        float fApplyDimension = TypedValue.applyDimension(2, 1.0f, context.getResources().getDisplayMetrics());
        this.a = fApplyDimension;
        this.b = 2 * fApplyDimension;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0609af);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 141));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(50));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 140));
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0609af);
        this.j = "";
        String string = context.getResources().getString(R.string.__res_0x7f114ddf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.l = string;
        this.f9213m = true;
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(51));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 163));
    }

    public final void LIZLLL(int i, int i2, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.h = i;
        this.j = text;
        invalidate();
    }

    public final void LIZ(int i, int i2, long j) {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
        this.c = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            valueAnimatorOfObject.setDuration(j);
            valueAnimatorOfObject.addUpdateListener(new AUListenerS206S0100000_21(this, 3));
            valueAnimatorOfObject.start();
        }
    }

    public final void LIZIZ(String str, String str2, boolean z) throws Resources.NotFoundException {
        String str3;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        if (!z) {
            this.f9213m = true;
        }
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        this.j = str3;
        if (str == null) {
            str = "";
        }
        this.l = str;
        try {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.adp4", "bi", "java/lang/Exception", ProfileManager.VERSION);
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0609af);
        }
        this.d = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
    }
}
