package com.ttreader.tttext.dyreader;

import X.C21749519xS;
import X.C2181531AJg;
import X.C2223181Bt3;
import X.C2223201Bt5;
import android.graphics.Paint;
import android.graphics.Typeface;
import com.GlobalProxyLancet;
import com.ttreader.tttext.dyreader.TTTextDefinition;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes43.dex */
public class JavaFontManager {
    public final C2181531AJg<C2223201Bt5> font_cache_ = new C2181531AJg<>();
    public static final JavaFontManager font_manager_ = new JavaFontManager();
    public static final Paint paint = new Paint();
    public static int current_font_id_ = 0;
    public static C2223201Bt5 current_font_ = null;
    public static float current_font_size_ = 0.0f;
    public static boolean current_fake_bold_ = false;
    public static boolean current_skew_ = false;
    public static final Paint.FontMetrics metrics = new Paint.FontMetrics();

    public static JavaFontManager GetInstance() {
        return font_manager_;
    }

    public C2223201Bt5 GetFont(int i) {
        return (C2223201Bt5) ((ConcurrentHashMap) this.font_cache_.LIZ).get(Integer.valueOf(i));
    }

    public int RegisterFont(C2223201Bt5 c2223201Bt5) {
        int i;
        C2181531AJg<C2223201Bt5> c2181531AJg = this.font_cache_;
        if (c2223201Bt5 == null) {
            c2181531AJg.getClass();
            return 0;
        }
        Integer num = (Integer) ((ConcurrentHashMap) c2181531AJg.LIZIZ).get(c2223201Bt5);
        if (num != null) {
            return num.intValue();
        }
        synchronized (c2181531AJg) {
            i = c2181531AJg.LIZJ;
            c2181531AJg.LIZJ = i + 1;
        }
        ((ConcurrentHashMap) c2181531AJg.LIZ).put(Integer.valueOf(i), c2223201Bt5);
        ((ConcurrentHashMap) c2181531AJg.LIZIZ).put(c2223201Bt5, Integer.valueOf(i));
        return i;
    }

    public static float[] MultiGetTextAdvances(byte[] bArr) throws IOException {
        C21749519xS c21749519xS = new C21749519xS(new ByteArrayInputStream(bArr));
        try {
            String strLIZ = c21749519xS.LIZ();
            int i = c21749519xS.readInt();
            float[] fArr = new float[c21749519xS.readInt()];
            GetInstance();
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = c21749519xS.readInt();
                int i5 = c21749519xS.readInt();
                int i6 = c21749519xS.readInt();
                float f = c21749519xS.readFloat();
                boolean z = c21749519xS.readBoolean();
                boolean z2 = c21749519xS.readBoolean();
                Paint paint2 = paint;
                synchronized (paint2) {
                    ApplyFont(i6, f * C2223181Bt3.LIZ, z, z2);
                    for (float f2 : GetTextAdvances(paint2, metrics, strLIZ, i4, i5)) {
                        fArr[i2] = f2;
                        i2++;
                    }
                }
            }
            return fArr;
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static void ApplyFont(int i, float f, boolean z, boolean z2) {
        TTTextDefinition.FontWeight fontWeight;
        TTTextDefinition.FontStyle fontStyle;
        if (z) {
            fontWeight = TTTextDefinition.FontWeight.kBold_700;
        } else {
            fontWeight = TTTextDefinition.FontWeight.kNormal_400;
        }
        if (z2) {
            fontStyle = TTTextDefinition.FontStyle.kItalic;
        } else {
            fontStyle = TTTextDefinition.FontStyle.kNormal;
        }
        ApplyFont(i, f, fontWeight, fontStyle);
    }

    public static float[] GetFontMetrics(int i, float f, boolean z, boolean z2) {
        float[] fArr = new float[2];
        Paint paint2 = paint;
        synchronized (paint2) {
            ApplyFont(i, f * C2223181Bt3.LIZ, z, z2);
            Paint.FontMetrics fontMetrics = metrics;
            paint2.getFontMetrics(fontMetrics);
            float f2 = fontMetrics.ascent;
            float f3 = C2223181Bt3.LIZ;
            fArr[0] = f2 / f3;
            fArr[1] = fontMetrics.descent / f3;
        }
        return fArr;
    }

    public static void ApplyFont(Paint paint2, int i, TTTextDefinition.FontWeight fontWeight, TTTextDefinition.FontStyle fontStyle) {
        Typeface typeface;
        C2223201Bt5 c2223201Bt5GetFont = GetInstance().GetFont(i);
        boolean z = false;
        if (c2223201Bt5GetFont != null && (typeface = c2223201Bt5GetFont.LIZ) != null) {
            paint2.setTypeface(typeface);
            if (c2223201Bt5GetFont.LIZIZ.ordinal() < fontWeight.ordinal()) {
                z = true;
            }
            paint2.setFakeBoldText(z);
            TTTextDefinition.FontStyle fontStyle2 = TTTextDefinition.FontStyle.kItalic;
            if (fontStyle == fontStyle2 && c2223201Bt5GetFont.LIZJ != fontStyle2) {
                paint2.setTextSkewX(-0.25f);
                return;
            } else {
                paint2.setTextSkewX(0.0f);
                return;
            }
        }
        paint2.setFakeBoldText(false);
        paint2.setTextSkewX(0.0f);
        if (fontWeight.ordinal() > TTTextDefinition.FontWeight.kNormal_400.ordinal()) {
            paint2.setTypeface(Typeface.DEFAULT_BOLD);
        } else if (fontStyle == TTTextDefinition.FontStyle.kItalic) {
            paint2.setTypeface(Typeface.SANS_SERIF);
        } else {
            paint2.setTypeface(Typeface.DEFAULT);
        }
    }

    public static void ApplyFont(int i, float f, TTTextDefinition.FontWeight fontWeight, TTTextDefinition.FontStyle fontStyle) {
        boolean z;
        C2223201Bt5 c2223201Bt5GetFont = current_font_;
        if (i != current_font_id_) {
            c2223201Bt5GetFont = GetInstance().GetFont(i);
            if (c2223201Bt5GetFont != null) {
                paint.setTypeface(c2223201Bt5GetFont.LIZ);
            }
            current_font_id_ = i;
            current_font_ = c2223201Bt5GetFont;
        }
        boolean z2 = false;
        if (c2223201Bt5GetFont != null && c2223201Bt5GetFont.LIZ != null) {
            if (c2223201Bt5GetFont.LIZIZ.ordinal() < fontWeight.ordinal()) {
                z = true;
            } else {
                z = false;
            }
            if (z != current_fake_bold_) {
                paint.setFakeBoldText(z);
                current_fake_bold_ = z;
            }
            TTTextDefinition.FontStyle fontStyle2 = TTTextDefinition.FontStyle.kItalic;
            if (fontStyle == fontStyle2 && c2223201Bt5GetFont.LIZJ != fontStyle2) {
                z2 = true;
            }
            if (z2 != current_skew_) {
                if (z2) {
                    paint.setTextSkewX(-0.25f);
                } else {
                    paint.setTextSkewX(0.0f);
                }
                current_skew_ = z2;
            }
        } else {
            if (!current_fake_bold_) {
                paint.setFakeBoldText(false);
                current_fake_bold_ = false;
            }
            if (!current_skew_) {
                paint.setTextSkewX(0.0f);
                current_skew_ = false;
            }
            if (fontWeight.ordinal() > TTTextDefinition.FontWeight.kNormal_400.ordinal()) {
                paint.setTypeface(Typeface.DEFAULT_BOLD);
            } else if (fontStyle == TTTextDefinition.FontStyle.kItalic) {
                paint.setTypeface(Typeface.SANS_SERIF);
            } else {
                paint.setTypeface(Typeface.DEFAULT);
            }
        }
        if (current_font_size_ != f) {
            paint.setTextSize(f);
            current_font_size_ = f;
        }
    }

    public static float[] GetTextAdvance(String str, int i, float f, boolean z, boolean z2) {
        float[] fArr = new float[str.length()];
        Paint paint2 = paint;
        synchronized (paint2) {
            ApplyFont(i, f * C2223181Bt3.LIZ, z, z2);
            paint2.getTextWidths(str, fArr);
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            fArr[i2] = fArr[i2] / C2223181Bt3.LIZ;
        }
        return fArr;
    }

    public static float[] GetTextAdvances(Paint paint2, Paint.FontMetrics fontMetrics, String str, int i, int i2) {
        float[] fArr = new float[i2 + 2];
        paint2.getTextWidths(str, i, i + i2, fArr);
        paint2.getFontMetrics(fontMetrics);
        for (int i3 = 0; i3 < i2; i3++) {
            fArr[i3] = fArr[i3] / C2223181Bt3.LIZ;
        }
        float f = fontMetrics.ascent;
        float f2 = C2223181Bt3.LIZ;
        fArr[i2] = f / f2;
        fArr[i2 + 1] = fontMetrics.descent / f2;
        return fArr;
    }

    public static float[][] MultiGetTextAdvances(String str, int i, int[] iArr, int[] iArr2, int[] iArr3, float[] fArr, boolean[] zArr, boolean[] zArr2) {
        float[][] fArr2 = new float[i][];
        for (int i2 = 0; i2 < i; i2++) {
            Paint paint2 = paint;
            synchronized (paint2) {
                ApplyFont(iArr3[i2], fArr[i2] * C2223181Bt3.LIZ, zArr[i2], zArr2[i2]);
                fArr2[i2] = GetTextAdvances(paint2, metrics, str, iArr[i2], iArr2[i2]);
            }
        }
        return fArr2;
    }
}
