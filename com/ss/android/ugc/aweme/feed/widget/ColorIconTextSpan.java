package com.ss.android.ugc.aweme.feed.widget;

import X.C03GH;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ColorIconTextSpan extends ReplacementSpan {
    public final Context a;
    public final Context b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final String g;
    public final String h;
    public final int i;
    public final float j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f10138m;
    public final float n;
    public Paint o;
    public Paint p;
    public WeakReference<Drawable> q;
    public float r;
    public final MutableLiveData<Drawable> s;

    /* renamed from: t, reason: collision with root package name */
    public float f10139t;
    public int u;
    public final Rect v;
    public final RectF w;

    public final Drawable LIZJ() throws Resources.NotFoundException {
        Drawable drawable = this.b.getResources().getDrawable(this.e);
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        return drawable;
    }

    public final void LIZLLL() {
        if (!TextUtils.isEmpty(this.c) && this.p == null) {
            this.p = new TextPaint();
            try {
                if (TextUtils.isEmpty(this.d)) {
                    Paint paint = this.p;
                    Intrinsics.checkNotNull(paint);
                    paint.setColor(this.i);
                } else {
                    Paint paint2 = this.p;
                    Intrinsics.checkNotNull(paint2);
                    paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.d));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.col13", "intepai", "java/lang/Exception", ProfileManager.VERSION);
                Paint paint3 = this.p;
                Intrinsics.checkNotNull(paint3);
                paint3.setColor(this.i);
            }
            Paint paint4 = this.p;
            Intrinsics.checkNotNull(paint4);
            paint4.setTextSize(this.n);
            Paint paint5 = this.p;
            Intrinsics.checkNotNull(paint5);
            paint5.setAntiAlias(true);
        }
    }

    public final void LIZIZ(Canvas canvas, float f, float f2) {
        Paint paint = this.p;
        if (paint == null) {
            return;
        }
        int i = this.u;
        String str = "";
        if (i > 0) {
            String str2 = this.c;
            if (str2 != null) {
                str = str2;
            }
            float f3 = this.f10139t * 2;
            float f4 = this.f10138m;
            Intrinsics.checkNotNull(paint);
            canvas.drawText(str, f + (f3 * f4) + (i * f4), f2, paint);
            return;
        }
        String str3 = this.c;
        if (str3 != null) {
            str = str3;
        }
        float intrinsicWidth = f + (6 * this.f10138m) + LIZJ().getIntrinsicWidth();
        float f5 = f2 - (1 * this.f10138m);
        Paint paint2 = this.p;
        Intrinsics.checkNotNull(paint2);
        canvas.drawText(str, intrinsicWidth, f5, paint2);
    }

    public final void LIZ(Canvas canvas, int i, float f) throws Resources.NotFoundException {
        Drawable drawableLIZJ;
        BitmapDrawable bitmapDrawable;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Drawable drawableLIZJ2 = LIZJ();
        if ((drawableLIZJ2 instanceof BitmapDrawable) && drawableLIZJ2 != null) {
            WeakReference<Drawable> weakReference = this.q;
            if (weakReference == null || (drawableLIZJ = weakReference.get()) == null) {
                drawableLIZJ = LIZJ();
                this.q = new WeakReference<>(drawableLIZJ);
            }
            if ((drawableLIZJ instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawableLIZJ) != null) {
                Bitmap bitmap = bitmapDrawable.getBitmap();
                Paint paint = new Paint();
                try {
                    if (TextUtils.isEmpty(this.g)) {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = this.i;
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.g);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.col13", "draadic", "java/lang/Exception", ProfileManager.VERSION);
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = this.i;
                }
                paint.setColorFilter(new PorterDuffColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, PorterDuff.Mode.SRC_ATOP));
                paint.setAntiAlias(true);
                if (this.u > 0) {
                    Rect rect = this.v;
                    rect.left = 0;
                    rect.top = 0;
                    rect.right = bitmap.getWidth();
                    rect.bottom = bitmap.getHeight();
                    float fDip2Px = UIUtils.dip2Px(this.b, this.u);
                    RectF rectF = this.w;
                    rectF.left = f + UIUtils.dip2Px(this.b, this.f10139t);
                    rectF.top = (i - fDip2Px) + UIUtils.dip2Px(this.b, 2.0f);
                    rectF.right = rectF.left + UIUtils.dip2Px(this.b, this.u);
                    rectF.bottom = rectF.top + fDip2Px;
                    canvas.drawBitmap(bitmap, this.v, this.w, paint);
                    return;
                }
                canvas.drawBitmap(bitmap, f + UIUtils.dip2Px(this.b, this.f10139t), (i - drawableLIZJ2.getMinimumHeight()) + UIUtils.dip2Px(this.b, 1.0f) + this.r, paint);
            }
        }
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        return (int) this.j;
    }

    public ColorIconTextSpan(Context context, String str, String str2, int i, String str3, String str4, int i2, int i3) throws Resources.NotFoundException {
        Drawable drawableLIZJ;
        float intrinsicWidth;
        Intrinsics.checkNotNullParameter(context, "context");
        this.s = new MutableLiveData<>();
        this.f10139t = 4.0f;
        this.v = new Rect();
        this.w = new RectF();
        this.a = context;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.b = applicationContext;
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15");
        float fApplyDimension = TypedValue.applyDimension(2, 1.0f, applicationContext.getResources().getDisplayMetrics());
        this.f10138m = fApplyDimension;
        this.n = i2 * fApplyDimension;
        this.k = i3 * fApplyDimension;
        this.l = 2 * fApplyDimension;
        this.c = str;
        this.d = str2;
        this.e = i;
        this.f = null;
        this.g = str3;
        this.h = str4;
        if (TextUtils.isEmpty(str)) {
            intrinsicWidth = 0.0f;
        } else {
            LIZLLL();
            Rect rect = new Rect();
            Paint paint = this.p;
            Intrinsics.checkNotNull(paint);
            Intrinsics.checkNotNull(str);
            paint.getTextBounds(str, 0, str.length(), rect);
            float fWidth = rect.width() + (4 * fApplyDimension * 3);
            WeakReference<Drawable> weakReference = this.q;
            if (weakReference == null || (drawableLIZJ = weakReference.get()) == null) {
                drawableLIZJ = LIZJ();
                this.q = new WeakReference<>(drawableLIZJ);
            }
            intrinsicWidth = fWidth + drawableLIZJ.getIntrinsicWidth();
        }
        this.j = intrinsicWidth;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(final Canvas canvas, CharSequence charSequence, int i, int i2, final float f, int i3, final int i4, int i5, Paint paint) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (!TextUtils.isEmpty(this.h) && this.o == null) {
            Paint paint2 = new Paint();
            this.o = paint2;
            try {
                Intrinsics.checkNotNull(paint2);
                paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.h));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.col13", "inbgpai", "java/lang/Exception", ProfileManager.VERSION);
                Paint paint3 = this.o;
                Intrinsics.checkNotNull(paint3);
                paint3.setColor(-1);
            }
            Paint paint4 = this.o;
            Intrinsics.checkNotNull(paint4);
            paint4.setStyle(Paint.Style.FILL);
            Paint paint5 = this.o;
            Intrinsics.checkNotNull(paint5);
            paint5.setAntiAlias(true);
        }
        LIZLLL();
        Paint paint6 = this.p;
        if (paint6 != null && this.o != null) {
            Intrinsics.checkNotNull(paint6);
            Paint.FontMetrics fontMetrics = paint6.getFontMetrics();
            float f2 = i4;
            float f3 = fontMetrics.ascent + f2;
            float f4 = f2 + fontMetrics.descent;
            float fMin = Math.min(Math.min(f3, canvas.getHeight() - f4), (this.k - (f4 - f3)) * 0.5f);
            float f5 = 1 * this.f10138m;
            RectF rectF = new RectF(f, (f3 - fMin) - f5, this.j + f, (f4 + fMin) - f5);
            float f6 = this.l;
            Paint paint7 = this.o;
            Intrinsics.checkNotNull(paint7);
            canvas.drawRoundRect(rectF, f6, f6, paint7);
        }
        if (this.f == null) {
            LIZIZ(canvas, f, i4);
            LIZ(canvas, i4, f);
        } else {
            MutableLiveData<Drawable> mutableLiveData = this.s;
            Object obj = this.a;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData.observe((LifecycleOwner) obj, new C03GH(new Function1<Drawable, Unit>() { // from class: com.ss.android.ugc.aweme.feed.widget.ColorIconTextSpan.draw.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) throws Resources.NotFoundException {
                    ColorIconTextSpan.this.LIZIZ(canvas, f, i4);
                    ColorIconTextSpan.this.LIZ(canvas, i4, f);
                    return Unit.INSTANCE;
                }
            }));
        }
    }
}
