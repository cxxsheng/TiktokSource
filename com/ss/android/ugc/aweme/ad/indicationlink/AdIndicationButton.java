package com.ss.android.ugc.aweme.ad.indicationlink;

import X.C0XNL;
import Y.AUListenerS169S0300000_29;
import Y.AUListenerS213S0100000_29;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AdIndicationButton extends ImageView implements DownloadStatusChangeListener {
    public final float a;
    public final float b;
    public ValueAnimator c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public int k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f8506m;
    public final Lazy n;
    public final Lazy o;

    public final int getBgColor() {
        return this.j;
    }

    public final int getDisplayMode() {
        return this.g;
    }

    public final int getIdleColor() {
        return this.h;
    }

    public final String getIdleText() {
        return this.f8506m;
    }

    public final int getPercent() {
        return this.k;
    }

    public final String getText() {
        return this.l;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() {
        this.l = this.f8506m;
        this.g = 0;
    }

    private final int getDarkColor() {
        return ((Number) this.f.getValue()).intValue();
    }

    private final Paint getRectPaint() {
        return (Paint) this.n.getValue();
    }

    private final Paint getTextPaint() {
        return (Paint) this.o.getValue();
    }

    public final int getLoadingColor() {
        return ((Number) this.e.getValue()).intValue();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ImageStopLossLanect.clearImage(this);
    }

    public final void LIZIZ() {
        if (this.g == 4) {
            return;
        }
        LIZ(getDarkColor(), this.h, 300L);
    }

    public final void LIZJ() {
        if (this.g == 4) {
            return;
        }
        LIZ(getDarkColor(), this.h, 0L);
    }

    public final void setBgColor(int i) {
        this.j = i;
    }

    public final void setDisplayMode(int i) {
        this.g = i;
    }

    public final void setIdleColor(int i) {
        this.h = i;
    }

    public final void setPercent(int i) {
        this.k = i;
    }

    public final void setShowAnimatorFinish(boolean z) {
        this.i = z;
    }

    public final void setIdleText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f8506m = str;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.l = str;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
        this.g = 4;
        int loadingColor = getLoadingColor();
        String string = getContext().getResources().getString(R.string.__res_0x7f11733e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZLLL(loadingColor, string);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
        this.g = 2;
        int i = this.h;
        String string = getContext().getResources().getString(R.string.__res_0x7f11149b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZLLL(i, string);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
        this.g = 3;
        int i = this.h;
        String string = getContext().getResources().getString(R.string.__res_0x7f114de1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZLLL(i, string);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ind8.AdIndicationButton", "com_ss_android_ugc_aweme_ad_indicationlink_AdIndicationButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        getRectPaint().setColor(this.j);
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        if (!((Boolean) this.d.getValue()).booleanValue()) {
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, getRectPaint());
        }
        if (this.k > 0) {
            canvas.save();
            canvas.clipRect(new RectF(0.0f, 0.0f, (this.k / 100.0f) * getWidth(), getHeight()));
            float f = this.b;
            canvas.drawRoundRect(rectF, f, f, getRectPaint());
            canvas.restore();
        }
        canvas.drawText(this.l, getWidth() / 2.0f, ((getHeight() - getTextPaint().getFontMetrics().top) - getTextPaint().getFontMetrics().bottom) / 2.0f, getTextPaint());
    }

    public final void LIZLLL(int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.l = text;
        if (this.i) {
            this.j = i;
        }
        invalidate();
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) throws Resources.NotFoundException {
        this.g = 4;
        int loadingColor = getLoadingColor();
        String string = getContext().getResources().getString(R.string.__res_0x7f111f0a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZLLL(loadingColor, string);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
        LIZ(this.h, getDarkColor(), 300L);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        boolean zIsRunning;
        this.g = 4;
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
            this.l = StringBuilderCache.release(sb);
            this.k = i;
            invalidate();
            return;
        }
        this.j = getLoadingColor();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i);
        sb2.append('%');
        this.l = StringBuilderCache.release(sb2);
        this.k = i;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdIndicationButton(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        float fApplyDimension = TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        this.a = fApplyDimension;
        this.b = 0 * fApplyDimension;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(157));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 94));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(this, context, 17));
        this.g = 1;
        this.h = getLoadingColor();
        this.j = getLoadingColor();
        this.l = "";
        String string = context.getResources().getString(R.string.__res_0x7f114ddf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f8506m = string;
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(158));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 105));
    }

    public final void LIZ(int i, int i2, long j) {
        if (((Boolean) this.d.getValue()).booleanValue()) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable, new GradientDrawable()});
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(getContext(), 2.0f));
            if (j == 0) {
                gradientDrawable.setColor(i2);
                setBackground(gradientDrawable);
                return;
            }
            gradientDrawable.setColor(getLoadingColor());
            if (i == i2) {
                return;
            }
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
            Drawable drawable = layerDrawable.getDrawable(1);
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            if (drawableMutate instanceof GradientDrawable) {
                ((GradientDrawable) drawableMutate).setColor(i2);
            }
            valueAnimatorOfObject.addUpdateListener(new AUListenerS169S0300000_29(layerDrawable, drawableMutate, this, 0));
            valueAnimatorOfObject.setDuration(j);
            valueAnimatorOfObject.start();
            return;
        }
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
        this.c = valueAnimatorOfObject2;
        if (valueAnimatorOfObject2 == null) {
            return;
        }
        valueAnimatorOfObject2.setDuration(valueAnimatorOfObject2.getDuration());
        valueAnimatorOfObject2.addUpdateListener(new AUListenerS213S0100000_29(this, 36));
        valueAnimatorOfObject2.start();
    }
}
