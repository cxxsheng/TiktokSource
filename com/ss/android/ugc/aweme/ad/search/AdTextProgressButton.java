package com.ss.android.ugc.aweme.ad.search;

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
public final class AdTextProgressButton extends View implements DownloadStatusChangeListener {
    public final float a;
    public final float b;
    public ValueAnimator c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public int h;
    public int i;
    public String j;
    public String k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8513m;

    public final int getBgColor() {
        return this.h;
    }

    public final String getIdleText() {
        return this.k;
    }

    public final int getPercent() {
        return this.i;
    }

    public final String getText() {
        return this.j;
    }

    private final int getIdleColor() {
        return ((Number) this.d.getValue()).intValue();
    }

    private final int getLoadTextColor() {
        return ((Number) this.g.getValue()).intValue();
    }

    private final int getLoadingColor() {
        return ((Number) this.e.getValue()).intValue();
    }

    private final Paint getRectPaint() {
        return (Paint) this.l.getValue();
    }

    private final Paint getTextPaint() {
        return (Paint) this.f8513m.getValue();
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

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() {
        LIZ(getIdleColor(), getIdleTextColor(), this.k);
    }

    public final void setBgColor(int i) {
        this.h = i;
    }

    public final void setPercent(int i) {
        this.i = i;
    }

    public final void setIdleText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.k = str;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.j = str;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
        int loadingColor = getLoadingColor();
        String string = getContext().getResources().getString(R.string.__res_0x7f11733e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ(loadingColor, getLoadTextColor(), string);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
        int idleColor = getIdleColor();
        String string = getContext().getResources().getString(R.string.__res_0x7f11149b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ(idleColor, getIdleTextColor(), string);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
        int idleColor = getIdleColor();
        String string = getContext().getResources().getString(R.string.__res_0x7f114de1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ(idleColor, getIdleTextColor(), string);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.sea.AdTextProgressButton", "com_ss_android_ugc_aweme_ad_search_AdTextProgressButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) throws Resources.NotFoundException {
        int loadingColor = getLoadingColor();
        String string = getContext().getResources().getString(R.string.__res_0x7f111f0a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ(loadingColor, getLoadTextColor(), string);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        boolean zIsRunning;
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            zIsRunning = valueAnimator.isRunning();
        } else {
            zIsRunning = false;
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
        getTextPaint().setColor(getLoadTextColor());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i);
        sb2.append('%');
        this.j = StringBuilderCache.release(sb2);
        this.i = i;
        invalidate();
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
        int idleColor = getIdleColor();
        int loadingColor = getLoadingColor();
        getTextPaint().setColor(getLoadTextColor());
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(idleColor), Integer.valueOf(loadingColor));
        this.c = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            valueAnimatorOfObject.setDuration(250L);
            valueAnimatorOfObject.addUpdateListener(new AUListenerS206S0100000_21(this, 0));
            valueAnimatorOfObject.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdTextProgressButton(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        float fApplyDimension = TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        this.a = fApplyDimension;
        this.b = 2 * fApplyDimension;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 95));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 97));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(4));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 96));
        this.h = getLoadingColor();
        this.j = "";
        String string = context.getResources().getString(R.string.__res_0x7f114ddf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.k = string;
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(5));
        this.f8513m = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 2));
    }

    public final void LIZ(int i, int i2, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.h = i;
        this.j = text;
        getTextPaint().setColor(i2);
        invalidate();
    }
}
