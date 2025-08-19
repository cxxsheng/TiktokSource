package com.ss.android.ugc.aweme.ad.button;

import X.C0XNL;
import Y.AUListenerS207S0100000_22;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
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
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AdTextProgressDualButton extends View implements DownloadStatusChangeListener {
    public float a;
    public ValueAnimator b;
    public int c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public int h;
    public int i;
    public int j;
    public long k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f8462m;
    public int n;
    public String o;
    public String p;
    public final Lazy q;
    public final Lazy r;

    public final int getBgColor() {
        return this.f8462m;
    }

    public final long getButtonStyle() {
        return this.k;
    }

    public final int getButtonType() {
        return this.j;
    }

    public final int getDisplayMode() {
        return this.c;
    }

    public final String getIdleText() {
        return this.p;
    }

    public final int getLoadedRightButtonColor() {
        return this.i;
    }

    public final int getPercent() {
        return this.n;
    }

    public final String getPlayText() {
        return this.l;
    }

    public final String getText() {
        return this.o;
    }

    static {
        new Object() { // from class: X.0wFs
        };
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
        return (Paint) this.q.getValue();
    }

    private final Paint getTextPaint() {
        return (Paint) this.r.getValue();
    }

    public final int getIdleTextColor() {
        return ((Number) this.f.getValue()).intValue();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() {
        String str;
        int i = this.f8462m;
        int idleColor = this.i;
        if (i != idleColor) {
            idleColor = getIdleColor();
        }
        this.h = idleColor;
        if (this.j == 2) {
            str = this.p;
        } else {
            str = this.l;
        }
        LIZ(str, idleColor, null);
        this.c = 1;
    }

    public final void setButtonStyle(long j) {
        this.k = j;
    }

    public final void setButtonType(int i) {
        this.j = i;
    }

    public final void setDisplayMode(int i) {
        this.c = i;
    }

    public final void setLoadedRightButtonColor(int i) {
        this.i = i;
    }

    public final void setPercent(int i) {
        this.n = i;
    }

    public final void setBgColor(int i) {
        this.f8462m = i;
        invalidate();
    }

    public final void setIdleText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.p = str;
    }

    public final void setPlayText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.l = str;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.o = str;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
        int i = this.j;
        if (i == 2) {
            int loadingColor = getLoadingColor();
            String string = getContext().getResources().getString(R.string.__res_0x7f11733e);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            LIZ(string, loadingColor, null);
        } else if (i == 1 && this.k == 4) {
            LIZ(this.l, this.i, null);
        }
        this.c = 2;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.but.AdTextProgressDualButton", "com_ss_android_ugc_aweme_ad_button_AdTextProgressDualButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
        int idleColor;
        String string;
        int i = this.j;
        if (i != 2 ? i != 1 || this.k != 3 : this.k != 4) {
            idleColor = this.i;
        } else {
            idleColor = getIdleColor();
        }
        this.h = idleColor;
        if (this.j == 2) {
            string = getContext().getResources().getString(R.string.__res_0x7f11149b);
            Intrinsics.checkNotNull(string);
        } else {
            string = this.l;
        }
        LIZ(string, this.h, null);
        this.c = 3;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) throws Resources.NotFoundException {
        int idleColor;
        String string;
        int i = this.j;
        if (i != 2 ? i != 1 || this.k != 3 : this.k != 4) {
            idleColor = this.i;
        } else {
            idleColor = getIdleColor();
        }
        this.h = idleColor;
        if (this.j == 2) {
            string = getContext().getResources().getString(R.string.__res_0x7f114de1);
            Intrinsics.checkNotNull(string);
        } else {
            string = this.l;
        }
        LIZ(string, this.h, null);
        this.c = 4;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        getRectPaint().setColor(this.f8462m);
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        float f = this.a;
        canvas.drawRoundRect(rectF, f, f, getRectPaint());
        if (this.n > 0) {
            canvas.save();
            canvas.clipRect(new RectF(0.0f, 0.0f, (this.n / 100.0f) * getWidth(), getHeight()));
            float f2 = this.a;
            canvas.drawRoundRect(rectF, f2, f2, getRectPaint());
            canvas.restore();
        }
        canvas.drawText(this.o, getWidth() / 2.0f, ((getHeight() - getTextPaint().getFontMetrics().top) - getTextPaint().getFontMetrics().bottom) / 2.0f, getTextPaint());
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) throws Resources.NotFoundException {
        int i2 = this.j;
        if (i2 == 2) {
            int loadingColor = getLoadingColor();
            String string = getContext().getResources().getString(R.string.__res_0x7f111f0a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            LIZ(string, loadingColor, null);
        } else if (i2 == 1 && this.k == 4) {
            LIZ(this.l, this.i, null);
        }
        this.c = 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdTextProgressDualButton(final Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UnitUtils.dp2px(2.0d);
        this.c = 1;
        this.d = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ad.button.AdTextProgressDualButton$idleColor$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060035));
            }
        });
        this.e = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ad.button.AdTextProgressDualButton$loadingColor$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060040));
            }
        });
        this.f = LazyKt__LazyJVMKt.lazy((AdTextProgressDualButton$idleTextColor$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ad.button.AdTextProgressDualButton$idleTextColor$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return -1;
            }
        });
        this.g = LazyKt__LazyJVMKt.lazy((AdTextProgressDualButton$loadTextColor$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ad.button.AdTextProgressDualButton$loadTextColor$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return -1;
            }
        });
        this.l = "";
        this.f8462m = getLoadingColor();
        this.o = "";
        String string = context.getResources().getString(R.string.__res_0x7f114ddf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.p = string;
        this.q = LazyKt__LazyJVMKt.lazy((AdTextProgressDualButton$rectPaint$2) new Function0<Paint>() { // from class: com.ss.android.ugc.aweme.ad.button.AdTextProgressDualButton$rectPaint$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Paint invoke() {
                return new Paint();
            }
        });
        this.r = LazyKt__LazyJVMKt.lazy(new Function0<Paint>() { // from class: com.ss.android.ugc.aweme.ad.button.AdTextProgressDualButton$textPaint$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Paint invoke() {
                Paint paint = new Paint();
                paint.setColor(this.this$0.getIdleTextColor());
                paint.setTextSize(UnitUtils.dp2px(13.0d));
                paint.setAntiAlias(true);
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setTypeface(Typeface.DEFAULT_BOLD);
                return paint;
            }
        });
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        int i2 = this.j;
        if (i2 == 2) {
            ValueAnimator valueAnimator = this.b;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                setBgColor(getLoadingColor());
                getTextPaint().setColor(getLoadTextColor());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('%');
            this.o = StringBuilderCache.release(sb);
            this.n = i;
            invalidate();
        } else if (i2 == 1 && this.k == 4) {
            LIZ(this.l, this.i, null);
        }
        this.c = 2;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
        if (this.j == 2) {
            int idleColor = getIdleColor();
            int loadingColor = getLoadingColor();
            getTextPaint().setColor(getLoadTextColor());
            ValueAnimator valueAnimator = this.b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(idleColor), Integer.valueOf(loadingColor));
            this.b = valueAnimatorOfObject;
            if (valueAnimatorOfObject != null) {
                valueAnimatorOfObject.setDuration(250L);
                valueAnimatorOfObject.addUpdateListener(new AUListenerS207S0100000_22(this, 6));
                valueAnimatorOfObject.start();
            }
        }
        this.c = 2;
    }

    public final void LIZ(String text, int i, Float f) {
        Intrinsics.checkNotNullParameter(text, "text");
        setBgColor(i);
        this.o = text;
        getTextPaint().setColor(getIdleTextColor());
        if (f != null) {
            this.a = f.floatValue();
        }
        invalidate();
    }
}
