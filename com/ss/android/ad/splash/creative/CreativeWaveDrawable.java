package com.ss.android.ad.splash.creative;

import X.C0X6T;
import X.C0X7D;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.AFLambdaS433S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CreativeWaveDrawable extends Drawable implements Animatable {
    public static final RectF u = new RectF();
    public final Context a;
    public final String b;
    public final int c;
    public final Paint d;
    public final int e;
    public final Paint f;
    public final int g;
    public RectF h;
    public RectF i;
    public RectF j;
    public RectF k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final RectF f8333m;
    public boolean n;
    public final C0X6T o;
    public final Path p;
    public long q;
    public final int r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public Bitmap f8334t;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.o.LIZIZ();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.n = true;
        this.o.LIZ();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (isRunning()) {
            return;
        }
        this.n = false;
        this.o.LIZJ(1);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.d.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        canvas.clipRect(this.j);
        RectF rectF = this.k;
        if (rectF != null) {
            float f = 2;
            float fHeight = rectF.top + (rectF.height() / f);
            this.f.setShader(new LinearGradient(0.0f, fHeight, 0.0f, fHeight + this.l, this.e, 0, Shader.TileMode.CLAMP));
            canvas.drawRoundRect(rectF, rectF.width() / f, rectF.width() / f, this.f);
            this.f.setShader(null);
            Bitmap bitmap = this.f8334t;
            if (bitmap != null) {
                float fWidth = (this.j.width() - this.g) / f;
                float fLIZJ = rectF.top + C0X7D.LIZJ(this.a, 24.0f);
                if (this.c == 1) {
                    fWidth -= 5;
                }
                canvas.drawBitmap(bitmap, fWidth, fLIZJ, (Paint) null);
            }
        }
        canvas.clipPath(this.p, Region.Op.DIFFERENCE);
        RectF rectF2 = this.f8333m;
        float f2 = 2;
        canvas.drawRoundRect(rectF2, rectF2.width() / f2, this.f8333m.width() / f2, this.d);
        canvas.restore();
    }

    public CreativeWaveDrawable(Context context, String str, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = str;
        this.c = i;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(1073741823);
        this.d = paint;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99000000");
        this.e = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        this.f = paint2;
        this.g = C0X7D.LJ(context, 64);
        RectF rectF = u;
        this.h = rectF;
        this.i = rectF;
        this.j = rectF;
        this.f8333m = new RectF();
        this.o = new C0X6T(new ALambdaS851S0100000_20(this, 250), AFLambdaS433S0000000_20.get$arr$(11));
        this.p = new Path();
        this.r = -1;
        this.s = 1.0f;
    }

    public final void LIZ(RectF min, RectF max, float f, RectF rectF, int i) {
        String str;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        int i2;
        Intrinsics.checkNotNullParameter(min, "min");
        Intrinsics.checkNotNullParameter(max, "max");
        this.h = min;
        this.i = max;
        this.j = new RectF(max.left, max.top, max.right, f);
        this.l = i;
        this.k = rectF;
        setBounds((int) max.left, (int) max.top, (int) max.right, (int) max.bottom);
        this.p.reset();
        Path path = this.p;
        RectF rectF2 = this.h;
        float f2 = 2;
        path.addRoundRect(rectF2, rectF2.width() / f2, this.h.width() / f2, Path.Direction.CCW);
        if (this.h.width() != this.i.width() || this.h.height() != this.i.height()) {
            this.o.LIZJ(4);
        }
        if (rectF != null && (str = this.b) != null && str.length() != 0) {
            String str2 = this.b;
            int i3 = this.g;
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str2);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, i3, i3, true)) != null) {
                if (this.c == 1) {
                    int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth();
                    int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight();
                    Matrix matrix = new Matrix();
                    matrix.setRotate(10.0f);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, 0, 0, width, height, matrix, false);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap) {
                        if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.isRecycled()) {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                        }
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap == null) {
                            return;
                        }
                    }
                } else {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
                }
                int iLJ = C0X7D.LJ(this.a, 48);
                int i4 = iLJ + i;
                if (i4 > iLJ) {
                    int width2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                    int height2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                    int i5 = i4 - iLJ;
                    int i6 = width2 * height2;
                    int[] iArr = new int[i6];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, iArr, 0, width2, 0, 0, width2, height2);
                    for (int i7 = 0; i7 < i6; i7++) {
                        int i8 = i7 / width2;
                        if (i8 >= iLJ) {
                            int i9 = iArr[i7];
                            if ((i9 >>> 24) != 0) {
                                if (i8 <= i4) {
                                    i2 = (int) ((1 - ((i8 - iLJ) / i5)) * 255);
                                } else {
                                    i2 = 0;
                                }
                                iArr[i7] = (i2 << 24) | (i9 & ViewCompat.MEASURED_SIZE_MASK);
                            }
                        }
                    }
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr, width2, height2, Bitmap.Config.ARGB_8888);
                }
                this.f8334t = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
        }
    }
}
