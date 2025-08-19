package com.ss.android.ugc.aweme.ad_xplayer_impl.views;

import X.C12EX;
import X.C1881280ywl;
import X.C19766412Ff;
import X.C19766612Fh;
import X.C678820QdB;
import X.InterfaceC19720811z1;
import X.InterfaceC19720911z2;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerDownloadFloatButton;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes35.dex */
public final class AdXPlayerDownloadFloatButton extends View implements InterfaceC19720811z1 {
    public Paint a;
    public Paint b;
    public float c;
    public float d;
    public float e;
    public final float f;
    public Path g;
    public Path h;
    public float i;
    public final int j;
    public Paint.FontMetricsInt k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f8522m;
    public int n;
    public int o;
    public int p;
    public String q;
    public boolean r;
    public C19766412Ff s;

    /* renamed from: t, reason: collision with root package name */
    public AdDownloadModel f8523t;
    public InterfaceC19720911z2 u;
    public int v;
    public int w;

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
    }

    public final InterfaceC19720911z2 getCallback() {
        return this.u;
    }

    @Override // X.InterfaceC19720811z1
    public final void LIZ() {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] iArrLJI = C12EX.LJI(context);
        this.n = iArrLJI[0];
        this.o = iArrLJI[1];
        setVisibility(0);
        if (getParent() instanceof View) {
            Object parent = getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            int width = ((View) parent).getWidth();
            setAlpha(0.0f);
            Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
            ObjectAnimator.ofFloat(this, "translationX", width - ((int) ((r0.getResources().getDisplayMetrics().density * 48.0f) + 0.5f))).setDuration(300L).start();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null) {
            duration.start();
        }
    }

    public final void LIZIZ() {
        C19766412Ff c19766412Ff = C1881280ywl.LIZ.LIZ;
        this.s = c19766412Ff;
        this.f8523t = C19766612Fh.LIZ(c19766412Ff);
        TTDownloader.inst(getContext()).bind(hashCode(), new DownloadStatusChangeListener() { // from class: X.12GG
            public DownloadModel a;

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onIdle() {
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton = this.b;
                Context context = adXPlayerDownloadFloatButton.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                adXPlayerDownloadFloatButton.p = C678820QdB.LIZ(context, R.color.__res_0x7f062527);
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton2 = this.b;
                String string = adXPlayerDownloadFloatButton2.getContext().getString(R.string.__res_0x7f11b9ac);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                adXPlayerDownloadFloatButton2.q = string;
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton = this.b;
                String string = adXPlayerDownloadFloatButton.getContext().getString(R.string.__res_0x7f11b9ab);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                adXPlayerDownloadFloatButton.q = string;
                this.b.invalidate();
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton = this.b;
                Context context = adXPlayerDownloadFloatButton.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                adXPlayerDownloadFloatButton.p = C678820QdB.LIZ(context, R.color.__res_0x7f062527);
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton2 = this.b;
                Paint paint = adXPlayerDownloadFloatButton2.a;
                if (paint != null) {
                    Context context2 = adXPlayerDownloadFloatButton2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    paint.setColor(C678820QdB.LIZ(context2, R.color.__res_0x7f062527));
                }
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton3 = this.b;
                String string = adXPlayerDownloadFloatButton3.getContext().getString(R.string.__res_0x7f11b9a9);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                adXPlayerDownloadFloatButton3.q = string;
                this.b.invalidate();
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onInstalled(DownloadShortInfo downloadShortInfo) {
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton = this.b;
                Context context = adXPlayerDownloadFloatButton.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                adXPlayerDownloadFloatButton.p = C678820QdB.LIZ(context, R.color.__res_0x7f062527);
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton2 = this.b;
                Paint paint = adXPlayerDownloadFloatButton2.a;
                if (paint != null) {
                    Context context2 = adXPlayerDownloadFloatButton2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    paint.setColor(C678820QdB.LIZ(context2, R.color.__res_0x7f062527));
                }
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton3 = this.b;
                String string = adXPlayerDownloadFloatButton3.getContext().getString(R.string.__res_0x7f11b9aa);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                adXPlayerDownloadFloatButton3.q = string;
                this.b.invalidate();
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                this.a = downloadModel;
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton = this.b;
                String string = adXPlayerDownloadFloatButton.getContext().getString(R.string.__res_0x7f11b9a8);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                adXPlayerDownloadFloatButton.q = string;
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton2 = this.b;
                Paint paint = adXPlayerDownloadFloatButton2.a;
                if (paint != null) {
                    Context context = adXPlayerDownloadFloatButton2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    paint.setColor(C678820QdB.LIZ(context, R.color.__res_0x7f062528));
                }
                this.b.invalidate();
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton = this.b;
                Context context = adXPlayerDownloadFloatButton.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                adXPlayerDownloadFloatButton.p = C678820QdB.LIZ(context, R.color.__res_0x7f062529);
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton2 = this.b;
                Paint paint = adXPlayerDownloadFloatButton2.a;
                if (paint != null) {
                    Context context2 = adXPlayerDownloadFloatButton2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    paint.setColor(C678820QdB.LIZ(context2, R.color.__res_0x7f062528));
                }
                AdXPlayerDownloadFloatButton adXPlayerDownloadFloatButton3 = this.b;
                String string = adXPlayerDownloadFloatButton3.getContext().getString(R.string.__res_0x7f11b9ad);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                adXPlayerDownloadFloatButton3.q = string;
                this.b.setProgress(i / 100.0f);
            }
        }, this.f8523t);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] iArrLJI = C12EX.LJI(context);
        int i = iArrLJI[0];
        this.n = i;
        this.o = iArrLJI[1];
        setTranslationX(i);
        setTranslationY(this.o * 0.6f);
    }

    public final void setCallback(InterfaceC19720911z2 interfaceC19720911z2) {
        this.u = interfaceC19720911z2;
    }

    public final void setProgress(float f) {
        this.i = f;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Path path;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        Path path2 = this.h;
        if (path2 != null) {
            canvas.clipPath(path2);
        }
        canvas.drawColor(this.p);
        Path path3 = this.g;
        if (path3 != null) {
            path3.reset();
        }
        Path path4 = this.g;
        if (path4 != null) {
            float width = (((getWidth() / 2) - this.d) - this.c) + 0.0f;
            float height = getHeight() / 2;
            float f = this.d;
            float f2 = this.e;
            float f3 = 2;
            path4.moveTo(width, ((height + f) + f2) - (this.i * ((f * f3) + (f2 * f3))));
        }
        float f4 = this.c;
        float f5 = f4 / 4;
        float f6 = -f4;
        while (f6 < getWidth() + this.c) {
            Path path5 = this.g;
            if (path5 != null) {
                path5.rQuadTo(f5 / 2, -this.e, f5, 0.0f);
            }
            Path path6 = this.g;
            if (path6 != null) {
                path6.rQuadTo(f5 / 2, this.e, f5, 0.0f);
            }
            f6 += this.c;
        }
        Path path7 = this.g;
        if (path7 != null) {
            path7.lineTo(getWidth(), getHeight());
        }
        Path path8 = this.g;
        if (path8 != null) {
            path8.lineTo(0.0f, getHeight());
        }
        Paint paint = this.a;
        if (paint != null && (path = this.g) != null) {
            canvas.drawPath(path, paint);
        }
        int i = (int) (this.i * 100);
        if (Intrinsics.areEqual(this.q, getContext().getString(R.string.__res_0x7f11b9ad))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('%');
            LIZJ(canvas, StringBuilderCache.release(sb));
        } else {
            LIZJ(canvas, this.q);
        }
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerDownloadFloatButton.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LIZJ(Canvas canvas, String str) {
        Paint.FontMetricsInt fontMetricsInt;
        Paint paint = this.b;
        if (paint != null && (fontMetricsInt = this.k) != null) {
            float width = getWidth() / 2;
            int height = getHeight() / 2;
            int i = fontMetricsInt.bottom;
            canvas.drawText(str, width, height + (((i - fontMetricsInt.top) / 2) - i), paint);
        }
    }

    public AdXPlayerDownloadFloatButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.e = 20.0f;
        this.f = 14.0f;
        this.j = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.p = C678820QdB.LIZ(context2, R.color.__res_0x7f062527);
        this.q = "下载";
        Paint paint = new Paint(1);
        this.a = paint;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        paint.setColor(C678820QdB.LIZ(context3, R.color.__res_0x7f062528));
        Paint paint2 = this.a;
        if (paint2 != null) {
            paint2.setStyle(Paint.Style.FILL);
        }
        Paint paint3 = new Paint(1);
        this.b = paint3;
        paint3.setStrokeWidth(10.0f);
        Paint paint4 = this.b;
        if (paint4 != null) {
            paint4.setColor(-1);
        }
        Paint paint5 = this.b;
        if (paint5 != null) {
            paint5.setTextAlign(Paint.Align.CENTER);
        }
        this.g = new Path();
        this.h = new Path();
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        int[] iArrLJI = C12EX.LJI(context4);
        this.n = iArrLJI[0];
        this.o = iArrLJI[1];
        C12EX.LJFF(getContext());
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        Paint.FontMetricsInt fontMetricsInt;
        super.onSizeChanged(i, i2, i3, i4);
        float fCoerceAtMost = (float) ((RangesKt___RangesKt.coerceAtMost(i, i2) * 0.9d) / 2);
        this.d = fCoerceAtMost;
        this.c = 2 * fCoerceAtMost;
        Path path = this.h;
        if (path != null) {
            path.addCircle(i / 2.0f, i2 / 2.0f, fCoerceAtMost, Path.Direction.CW);
        }
        float f = this.f * getResources().getDisplayMetrics().scaledDensity;
        Paint paint = this.b;
        if (paint != null) {
            paint.setTextSize(f);
        }
        Paint paint2 = this.b;
        if (paint2 != null) {
            fontMetricsInt = paint2.getFontMetricsInt();
        } else {
            fontMetricsInt = null;
        }
        this.k = fontMetricsInt;
        this.e = 0.0f;
        invalidate();
    }
}
