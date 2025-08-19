package com.ss.android.ugc.aweme.ad.container.bottomsheet;

import X.C0XNL;
import android.content.Context;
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
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class QponDownloadStateButton extends View implements DownloadStatusChangeListener {
    public final float a;
    public final float b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public int h;
    public String i;
    public int j;
    public final Lazy k;
    public final Lazy l;

    public final int getPercent() {
        return this.h;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final int getIdleBgColor() {
        return ((Number) this.c.getValue()).intValue();
    }

    private final int getIdleTextColor() {
        return ((Number) this.f.getValue()).intValue();
    }

    private final int getLoadTextColor() {
        return ((Number) this.g.getValue()).intValue();
    }

    private final int getLoadingBgColor() {
        return ((Number) this.e.getValue()).intValue();
    }

    private final int getLoadingColor() {
        return ((Number) this.d.getValue()).intValue();
    }

    private final Paint getRectPaint() {
        return (Paint) this.k.getValue();
    }

    private final Paint getTextPaint() {
        return (Paint) this.l.getValue();
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() {
        LIZ(getIdleBgColor(), getIdleTextColor(), "立即下载");
    }

    public final void setPercent(int i) {
        this.h = i;
    }

    private final void setText(String str) {
        this.i = str;
        invalidate();
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
        LIZ(getLoadingBgColor(), getLoadTextColor(), "重新下载");
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
        LIZ(getIdleBgColor(), getIdleTextColor(), "点击安装");
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) {
        LIZ(getIdleBgColor(), getIdleTextColor(), "立即打开");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.bot2.QponDownloadStateButton", "com_ss_android_ugc_aweme_ad_container_bottomsheet_QponDownloadStateButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        canvas.drawRoundRect(rectF, 0.0f, 0.0f, getRectPaint());
        if (this.h > 0) {
            canvas.save();
            canvas.clipRect(new RectF(0.0f, 0.0f, (this.h / 100.0f) * getWidth(), getHeight()));
            float f = this.b;
            canvas.drawRoundRect(rectF, f, f, getRectPaint());
            canvas.restore();
        }
        canvas.drawText(this.i, getWidth() / 2.0f, ((getHeight() - getTextPaint().getFontMetrics().top) - getTextPaint().getFontMetrics().bottom) / 2.0f, getTextPaint());
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
        LIZ(getLoadingBgColor(), getLoadTextColor(), "继续下载");
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        this.j = getLoadingBgColor();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('%');
        setText(StringBuilderCache.release(sb));
        this.h = i;
        invalidate();
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
        LIZ(getLoadingBgColor(), getLoadTextColor(), "立即下载");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QponDownloadStateButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        float fApplyDimension = TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        this.a = fApplyDimension;
        this.b = 0 * fApplyDimension;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(context, 90));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(context, 93));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS832S0100000_1(context, 92));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(152));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 91));
        this.i = "";
        this.j = getIdleBgColor();
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(87));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 248));
    }

    public final void LIZ(int i, int i2, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.j = i;
        setText(text);
        getTextPaint().setColor(i2);
        invalidate();
    }
}
