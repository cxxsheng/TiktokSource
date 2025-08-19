package com.ttreader.tttext.lite;

import android.graphics.Paint;
import android.graphics.Typeface;
import com.ttreader.tttext.lite.TTTextDefinition;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes43.dex */
public class JavaFontManager {
    public final ValueCache<TTFont> font_cache_ = new ValueCache<>();
    public static final JavaFontManager font_manager_ = new JavaFontManager();
    public static final Paint paint = new Paint();
    public static int current_font_id_ = 0;
    public static TTFont current_font_ = null;
    public static float current_font_size_ = 0.0f;
    public static boolean current_fake_bold_ = false;
    public static boolean current_skew_ = false;
    public static final Paint.FontMetrics metrics = new Paint.FontMetrics();

    public static JavaFontManager GetInstance() {
        return font_manager_;
    }

    /* loaded from: classes42.dex */
    public static class ValueCache<Value> {
        public int current_id_;
        public final Map<Value, Integer> id_map_;
        public final Map<Integer, Value> value_map_;

        public ValueCache() {
            this.value_map_ = new ConcurrentHashMap();
            this.id_map_ = new ConcurrentHashMap();
            this.current_id_ = 1;
        }

        public Value GetValue(int i) {
            return this.value_map_.get(Integer.valueOf(i));
        }

        public void Unregister(int i) {
            Value value;
            if (i == 0 || (value = this.value_map_.get(Integer.valueOf(i))) == null) {
                return;
            }
            this.id_map_.remove(value);
            this.value_map_.remove(Integer.valueOf(i));
        }

        public int Register(Value value) {
            int i;
            if (value == null) {
                return 0;
            }
            Integer num = this.id_map_.get(value);
            if (num != null) {
                return num.intValue();
            }
            synchronized (this) {
                i = this.current_id_;
                this.current_id_ = i + 1;
            }
            this.value_map_.put(Integer.valueOf(i), value);
            this.id_map_.put(value, Integer.valueOf(i));
            return i;
        }
    }

    public int RegisterFont(TTFont tTFont) {
        return this.font_cache_.Register(tTFont);
    }

    public TTFont GetFont(int i) {
        return this.font_cache_.GetValue(i);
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
            ApplyFont(i, TTTextUtils.Dp2Px(f), z, z2);
            Paint.FontMetrics fontMetrics = metrics;
            paint2.getFontMetrics(fontMetrics);
            fArr[0] = TTTextUtils.Px2Dp(fontMetrics.ascent);
            fArr[1] = TTTextUtils.Px2Dp(fontMetrics.descent);
        }
        return fArr;
    }

    public static void ApplyFont(Paint paint2, int i, TTTextDefinition.FontWeight fontWeight, TTTextDefinition.FontStyle fontStyle) {
        Typeface typeface;
        TTFont tTFontGetFont = GetInstance().GetFont(i);
        boolean z = true;
        if (tTFontGetFont != null && (typeface = tTFontGetFont.face) != null) {
            paint2.setTypeface(typeface);
            if (tTFontGetFont.font_weight.ordinal() >= fontWeight.ordinal()) {
                z = false;
            }
            paint2.setFakeBoldText(z);
            TTTextDefinition.FontStyle fontStyle2 = TTTextDefinition.FontStyle.kItalic;
            if (fontStyle == fontStyle2 && tTFontGetFont.font_style != fontStyle2) {
                paint2.setTextSkewX(-0.25f);
                return;
            } else {
                paint2.setTextSkewX(0.0f);
                return;
            }
        }
        paint2.setTypeface(Typeface.DEFAULT);
        if (TTTextDefinition.FontWeight.kNormal_400.ordinal() >= fontWeight.ordinal()) {
            z = false;
        }
        paint2.setFakeBoldText(z);
        if (fontStyle == TTTextDefinition.FontStyle.kItalic) {
            paint2.setTextSkewX(-0.25f);
        } else {
            paint2.setTextSkewX(0.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x007c A[PHI: r3
      0x007c: PHI (r3v3 boolean) = (r3v1 boolean), (r3v6 boolean), (r3v6 boolean) binds: [B:37:0x0077, B:16:0x0031, B:18:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void ApplyFont(int r5, float r6, com.ttreader.tttext.lite.TTTextDefinition.FontWeight r7, com.ttreader.tttext.lite.TTTextDefinition.FontStyle r8) {
        /*
            com.ttreader.tttext.lite.TTFont r4 = com.ttreader.tttext.lite.JavaFontManager.current_font_
            int r0 = com.ttreader.tttext.lite.JavaFontManager.current_font_id_
            if (r5 == r0) goto L1b
            com.ttreader.tttext.lite.JavaFontManager r0 = GetInstance()
            com.ttreader.tttext.lite.TTFont r4 = r0.GetFont(r5)
            if (r4 == 0) goto L7e
            android.graphics.Paint r1 = com.ttreader.tttext.lite.JavaFontManager.paint
            android.graphics.Typeface r0 = r4.face
            r1.setTypeface(r0)
        L17:
            com.ttreader.tttext.lite.JavaFontManager.current_font_id_ = r5
            com.ttreader.tttext.lite.JavaFontManager.current_font_ = r4
        L1b:
            r2 = 1
            if (r4 == 0) goto L68
            android.graphics.Typeface r0 = r4.face
            if (r0 == 0) goto L68
            com.ttreader.tttext.lite.TTTextDefinition$FontWeight r0 = r4.font_weight
            int r1 = r0.ordinal()
            int r0 = r7.ordinal()
            if (r1 >= r0) goto L66
            r3 = 1
        L2f:
            com.ttreader.tttext.lite.TTTextDefinition$FontStyle r1 = com.ttreader.tttext.lite.TTTextDefinition.FontStyle.kItalic
            if (r8 != r1) goto L7c
            com.ttreader.tttext.lite.TTTextDefinition$FontStyle r0 = r4.font_style
            if (r0 == r1) goto L7c
        L37:
            boolean r0 = com.ttreader.tttext.lite.JavaFontManager.current_fake_bold_
            if (r3 == r0) goto L42
            android.graphics.Paint r0 = com.ttreader.tttext.lite.JavaFontManager.paint
            r0.setFakeBoldText(r3)
            com.ttreader.tttext.lite.JavaFontManager.current_fake_bold_ = r3
        L42:
            boolean r0 = com.ttreader.tttext.lite.JavaFontManager.current_skew_
            if (r2 == r0) goto L51
            if (r2 == 0) goto L5f
            android.graphics.Paint r1 = com.ttreader.tttext.lite.JavaFontManager.paint
            r0 = -1098907648(0xffffffffbe800000, float:-0.25)
            r1.setTextSkewX(r0)
        L4f:
            com.ttreader.tttext.lite.JavaFontManager.current_skew_ = r2
        L51:
            float r0 = com.ttreader.tttext.lite.JavaFontManager.current_font_size_
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 == 0) goto L5e
            android.graphics.Paint r0 = com.ttreader.tttext.lite.JavaFontManager.paint
            r0.setTextSize(r6)
            com.ttreader.tttext.lite.JavaFontManager.current_font_size_ = r6
        L5e:
            return
        L5f:
            android.graphics.Paint r1 = com.ttreader.tttext.lite.JavaFontManager.paint
            r0 = 0
            r1.setTextSkewX(r0)
            goto L4f
        L66:
            r3 = 0
            goto L2f
        L68:
            com.ttreader.tttext.lite.TTTextDefinition$FontWeight r0 = com.ttreader.tttext.lite.TTTextDefinition.FontWeight.kNormal_400
            int r1 = r0.ordinal()
            int r0 = r7.ordinal()
            if (r1 >= r0) goto L7a
            r3 = 1
        L75:
            com.ttreader.tttext.lite.TTTextDefinition$FontStyle r0 = com.ttreader.tttext.lite.TTTextDefinition.FontStyle.kItalic
            if (r8 != r0) goto L7c
            goto L37
        L7a:
            r3 = 0
            goto L75
        L7c:
            r2 = 0
            goto L37
        L7e:
            android.graphics.Paint r1 = com.ttreader.tttext.lite.JavaFontManager.paint
            r0 = 0
            r1.setTypeface(r0)
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ttreader.tttext.lite.JavaFontManager.ApplyFont(int, float, com.ttreader.tttext.lite.TTTextDefinition$FontWeight, com.ttreader.tttext.lite.TTTextDefinition$FontStyle):void");
    }

    public static float[] GetTextAdvance(String str, int i, float f, boolean z, boolean z2) {
        float[] fArr = new float[str.length()];
        Paint paint2 = paint;
        synchronized (paint2) {
            ApplyFont(i, TTTextUtils.Dp2Px(f), z, z2);
            paint2.getTextWidths(str, fArr);
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            fArr[i2] = TTTextUtils.Px2Dp(fArr[i2]);
        }
        return fArr;
    }
}
