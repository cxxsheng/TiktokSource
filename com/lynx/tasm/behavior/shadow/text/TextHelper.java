package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.lynx.tasm.behavior.ui.ShadowData;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.utils.DeviceUtils;
import com.lynx.tasm.utils.PixelUtils;
import com.lynx.tasm.utils.UIThreadUtils;
import com.lynx.tasm.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes46.dex */
public class TextHelper {
    public static final DecimalFormat decimalFormat = new DecimalFormat("###################.###########");

    public static int getStyleWeight(int i) {
        if (i == 1) {
            return 700;
        }
        if (i == 0) {
            return 400;
        }
        return (i - 1) * 100;
    }

    /* renamed from: com.lynx.tasm.behavior.shadow.text.TextHelper$2, reason: invalid class name */
    /* loaded from: classes26.dex */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] $SwitchMap$com$lynx$react$bridge$ReadableType;

        static {
            int[] iArr = new int[ReadableType.values().length];
            $SwitchMap$com$lynx$react$bridge$ReadableType = iArr;
            try {
                iArr[ReadableType.String.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lynx$react$bridge$ReadableType[ReadableType.Int.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lynx$react$bridge$ReadableType[ReadableType.Long.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$lynx$react$bridge$ReadableType[ReadableType.Number.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$lynx$react$bridge$ReadableType[ReadableType.Boolean.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$lynx$react$bridge$ReadableType[ReadableType.Null.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static String formatDoubleToString(double d) {
        return decimalFormat.format(d);
    }

    public static float calculateMaxWidth(Layout layout) {
        float fMax = -1.0f;
        for (int i = 0; i < layout.getLineCount(); i++) {
            fMax = Math.max(fMax, layout.getLineMax(i));
        }
        return fMax;
    }

    public static String formatDoubleToStringManually(double d) {
        if (d < 9.223372036854776E18d && d > -9.223372036854776E18d) {
            long jFloor = (long) Math.floor(d);
            if (d == jFloor) {
                return String.valueOf(jFloor);
            }
        }
        return formatDoubleToString(d);
    }

    public static String convertRawTextValue(Dynamic dynamic) {
        if (dynamic == null) {
            return null;
        }
        switch (AnonymousClass2.$SwitchMap$com$lynx$react$bridge$ReadableType[dynamic.getType().ordinal()]) {
        }
        return null;
    }

    public static void dispatchLayoutEvent(final TextShadowNode textShadowNode) {
        if (textShadowNode.isBindEvent("layout") && textShadowNode.getTextRenderer() != null && textShadowNode.getTextRenderer().getTextLayout() != null) {
            final LynxDetailEvent textLayoutEvent = getTextLayoutEvent(textShadowNode.getSignature(), textShadowNode.getTextRenderer().getTextLayout(), textShadowNode.getTextAttributes().getTextOverflow(), textShadowNode.getTextRenderer().getLineCount(), textShadowNode.getEllipsisCount(), textShadowNode.getSpannableStringLength(), textShadowNode.getTextRenderer().calculateMaxWidth(), textShadowNode.isLayoutEventContainTextSize());
            UIThreadUtils.runOnUiThread(new Runnable() { // from class: com.lynx.tasm.behavior.shadow.text.TextHelper.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    textShadowNode.getContext().getEventEmitter().sendCustomEvent(textLayoutEvent);
                }
            });
        }
    }

    public static void drawTextStroke(Layout layout, Canvas canvas) {
        Spanned spanned = (Spanned) layout.getText();
        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spanned.getSpans(0, spanned.length(), ForegroundColorSpan.class);
        if (foregroundColorSpanArr != null && foregroundColorSpanArr.length > 0) {
            for (ForegroundColorSpan foregroundColorSpan : foregroundColorSpanArr) {
                foregroundColorSpan.setDrawStroke(true);
            }
            layout.draw(canvas);
            for (ForegroundColorSpan foregroundColorSpan2 : foregroundColorSpanArr) {
                foregroundColorSpan2.setDrawStroke(false);
            }
        }
    }

    public static TextPaint newTextPaint(float f, String str) {
        Typeface cachedTypeface;
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(f);
        if (!TextUtils.isEmpty(str) && (cachedTypeface = TypefaceCache.getCachedTypeface(str, 0)) != null) {
            textPaint.setTypeface(cachedTypeface);
            return textPaint;
        }
        textPaint.setTypeface(DeviceUtils.getDefaultTypeface());
        return textPaint;
    }

    public static TextPaint newTextPaint(TextAttributes textAttributes, Typeface typeface) {
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(textAttributes.mFontSize);
        if (!TextUtils.isEmpty(textAttributes.mFontFamily) && typeface != null) {
            textPaint.setTypeface(typeface);
        } else {
            textPaint.setTypeface(DeviceUtils.getDefaultTypeface());
        }
        Integer num = textAttributes.mFontColor;
        if (num != null) {
            textPaint.setColor(num.intValue());
        }
        int i = textAttributes.mFontStyle;
        if (i != 0 || textAttributes.mFontWeight != 0) {
            updateTextPaintTypeFace(textPaint, textAttributes.mFontFamily, i, textAttributes.mFontWeight);
        }
        float f = textAttributes.mLetterSpacing;
        if (f != 1.0E21f) {
            textPaint.setLetterSpacing(f / textPaint.getTextSize());
        }
        ShadowData shadowData = textAttributes.mTextShadow;
        if (shadowData != null) {
            textPaint.setShadowLayer(shadowData.blurRadius, shadowData.offsetX, shadowData.offsetY, shadowData.color);
        }
        return textPaint;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList<java.lang.CharSequence> splitLineToWords(java.lang.CharSequence r6, boolean r7) {
        /*
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r3 = 0
            r2 = 0
        L7:
            int r0 = r6.length()
            if (r3 >= r0) goto L87
            char r5 = r6.charAt(r3)
            r0 = 19968(0x4e00, float:2.7981E-41)
            if (r5 < r0) goto L4d
            r0 = 40869(0x9fa5, float:5.727E-41)
            if (r5 > r0) goto L4d
            java.lang.String r0 = "[一-龥][\\u3002\\uff1f\\uff01\\uff0c\\u3001\\uff1b\\uff1a\\u2018\\u2019\\u201c\\u201d\\uff08\\uff09\\u3014\\u3015\\u3010\\u3011\\u2026\\u2014\\p{Punct}]*"
            java.util.regex.Pattern r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)
        L20:
            if (r1 == 0) goto L74
            int r0 = r6.length()
            java.lang.CharSequence r0 = r6.subSequence(r3, r0)
            java.util.regex.Matcher r1 = r1.matcher(r0)
            boolean r0 = r1.find()
            if (r0 == 0) goto L43
            int r0 = r1.end()
            int r3 = r3 + r0
            java.lang.CharSequence r0 = r6.subSequence(r2, r3)
            r4.add(r0)
            r2 = r3
        L41:
            r3 = r2
            goto L7
        L43:
            int r2 = r3 + 1
            java.lang.CharSequence r0 = r6.subSequence(r3, r2)
            r4.add(r0)
            goto L41
        L4d:
            boolean r0 = java.lang.Character.isLetter(r5)
            if (r0 == 0) goto L5a
            java.lang.String r0 = "\\w+\\p{Punct}*"
            java.util.regex.Pattern r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)
            goto L20
        L5a:
            boolean r0 = java.lang.Character.isDigit(r5)
            if (r0 == 0) goto L67
            java.lang.String r0 = "\\d+\\.\\d+"
            java.util.regex.Pattern r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)
            goto L20
        L67:
            boolean r0 = java.lang.Character.isSpaceChar(r5)
            if (r0 == 0) goto L74
            java.lang.String r0 = "\\s*"
            java.util.regex.Pattern r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)
            goto L20
        L74:
            boolean r0 = java.lang.Character.isHighSurrogate(r5)
            if (r0 == 0) goto L84
            int r2 = r3 + 2
            java.lang.CharSequence r0 = r6.subSequence(r3, r2)
            r4.add(r0)
            goto L41
        L84:
            int r3 = r3 + 1
            goto L7
        L87:
            if (r2 == r3) goto L90
            java.lang.CharSequence r0 = r6.subSequence(r2, r3)
            r4.add(r0)
        L90:
            r1 = 1
            if (r7 == 0) goto Lae
            r0 = 0
        L94:
            java.lang.Object r3 = r4.get(r0)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r2 = 0
        L9b:
            int r1 = r3.length()
            if (r2 >= r1) goto Lb4
            char r1 = r3.charAt(r2)
            boolean r1 = java.lang.Character.isWhitespace(r1)
            if (r1 == 0) goto Lb7
            int r2 = r2 + 1
            goto L9b
        Lae:
            int r0 = r4.size()
            int r0 = r0 - r1
            goto L94
        Lb4:
            r4.remove(r0)
        Lb7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.shadow.text.TextHelper.splitLineToWords(java.lang.CharSequence, boolean):java.util.ArrayList");
    }

    public static void drawLine(Canvas canvas, Layout layout) {
        int size;
        int size2;
        boolean z;
        boolean z2;
        Spanned spanned = (Spanned) layout.getText();
        TextDecorationSpan[] textDecorationSpanArr = (TextDecorationSpan[]) spanned.getSpans(0, spanned.length(), TextDecorationSpan.class);
        if (textDecorationSpanArr != null && textDecorationSpanArr.length != 0) {
            int spanStart = spanned.getSpanStart(textDecorationSpanArr[0]);
            int spanEnd = spanned.getSpanEnd(textDecorationSpanArr[0]);
            int textSize = (int) layout.getPaint().getTextSize();
            if (spanStart == 0) {
                for (int i = 1; i < textDecorationSpanArr.length; i++) {
                    int spanStart2 = spanned.getSpanStart(textDecorationSpanArr[i]);
                    int spanEnd2 = spanned.getSpanEnd(textDecorationSpanArr[i]);
                    AbsoluteSizeSpan[] absoluteSizeSpanArr = (AbsoluteSizeSpan[]) spanned.getSpans(spanStart2, spanEnd2, AbsoluteSizeSpan.class);
                    if (absoluteSizeSpanArr.length != 0) {
                        size2 = absoluteSizeSpanArr[0].getSize();
                    } else {
                        size2 = textSize;
                    }
                    TextDecorationSpan textDecorationSpan = textDecorationSpanArr[i];
                    draw(canvas, layout, textDecorationSpan.mTextDecorationStyle, textDecorationSpan.mTextDecorationColor, textDecorationSpan.mUnderline, textDecorationSpan.mLineThrough, spanStart2, spanEnd2, size2);
                    if (spanStart2 >= spanStart && spanEnd2 <= spanEnd) {
                        TextDecorationSpan textDecorationSpan2 = textDecorationSpanArr[0];
                        draw(canvas, layout, textDecorationSpan2.mTextDecorationStyle, textDecorationSpan2.mTextDecorationColor, textDecorationSpan2.mUnderline, textDecorationSpan2.mLineThrough, spanEnd2 + 1, spanEnd, textSize);
                        TextDecorationSpan textDecorationSpan3 = textDecorationSpanArr[0];
                        if (textDecorationSpan3.mUnderline && !textDecorationSpanArr[i].mUnderline) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (textDecorationSpan3.mLineThrough && !textDecorationSpanArr[i].mLineThrough) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        draw(canvas, layout, textDecorationSpan3.mTextDecorationStyle, textDecorationSpan3.mTextDecorationColor, z, z2, spanStart2, spanEnd2, size2);
                        spanEnd = spanStart2;
                    }
                }
                TextDecorationSpan textDecorationSpan4 = textDecorationSpanArr[0];
                draw(canvas, layout, textDecorationSpan4.mTextDecorationStyle, textDecorationSpan4.mTextDecorationColor, textDecorationSpan4.mUnderline, textDecorationSpan4.mLineThrough, spanStart, spanEnd, textSize);
                return;
            }
            for (int i2 = 0; i2 < textDecorationSpanArr.length; i2++) {
                int spanStart3 = spanned.getSpanStart(textDecorationSpanArr[i2]);
                int spanEnd3 = spanned.getSpanEnd(textDecorationSpanArr[i2]);
                AbsoluteSizeSpan[] absoluteSizeSpanArr2 = (AbsoluteSizeSpan[]) spanned.getSpans(spanStart3, spanEnd3, AbsoluteSizeSpan.class);
                if (absoluteSizeSpanArr2.length != 0) {
                    size = absoluteSizeSpanArr2[0].getSize();
                } else {
                    size = textSize;
                }
                TextDecorationSpan textDecorationSpan5 = textDecorationSpanArr[i2];
                draw(canvas, layout, textDecorationSpan5.mTextDecorationStyle, textDecorationSpan5.mTextDecorationColor, textDecorationSpan5.mUnderline, textDecorationSpan5.mLineThrough, spanStart3, spanEnd3, size);
            }
        }
    }

    public static TextPaint newTextPaint(LynxContext lynxContext, TextAttributes textAttributes, TypefaceCache.TypefaceListener typefaceListener) {
        return newTextPaint(textAttributes, getTypeFaceFromCache(lynxContext, textAttributes, typefaceListener));
    }

    public static Typeface getTypeFaceFromCache(LynxContext lynxContext, TextAttributes textAttributes, TypefaceCache.TypefaceListener typefaceListener) {
        String str = textAttributes.mFontFamily;
        if (!TextUtils.isEmpty(str)) {
            return TypefaceCache.getTypeface(lynxContext, str, textAttributes.getTypefaceStyle());
        }
        return null;
    }

    public static double getTextWidth(String str, String str2, String str3) {
        if (Math.round(UnitUtils.toPx(str2, 0.0f, 0.0f, 0.0f, 0.0f, PixelUtils.dipToPx(14.0f))) == 0) {
            return 0.0d;
        }
        return PixelUtils.pxToDip(newTextPaint(r0, str3).measureText(str));
    }

    public static int calcTextTranslateTopOffsetAndAdjustFontMetric(int i, Paint.FontMetricsInt fontMetricsInt, boolean z) {
        int i2 = fontMetricsInt.top;
        int i3 = fontMetricsInt.ascent;
        int i4 = fontMetricsInt.descent;
        int i5 = i4 - i3;
        int i6 = (i - i5) / 2;
        int i7 = (i - i6) - i5;
        int i8 = fontMetricsInt.bottom;
        int i9 = i8 - i2;
        int i10 = (i - i9) / 2;
        int i11 = i3 - i6;
        fontMetricsInt.ascent = i11;
        int i12 = i4 + i7;
        fontMetricsInt.descent = i12;
        int i13 = i2 - i10;
        fontMetricsInt.top = i13;
        int i14 = i8 + ((i - i10) - i9);
        fontMetricsInt.bottom = i14;
        if (i12 < 0) {
            fontMetricsInt.ascent = i11 - i12;
            fontMetricsInt.descent = 0;
        }
        int i15 = fontMetricsInt.ascent;
        if (i15 > 0) {
            fontMetricsInt.descent -= i15;
            fontMetricsInt.ascent = 0;
        }
        if (i14 < 0) {
            fontMetricsInt.top = i13 - i14;
            fontMetricsInt.bottom = 0;
        }
        int i16 = fontMetricsInt.top;
        if (i16 > 0) {
            fontMetricsInt.bottom -= i16;
            fontMetricsInt.top = 0;
        }
        if (z) {
            return i2 - fontMetricsInt.top;
        }
        return i3 - fontMetricsInt.ascent;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0085 A[Catch: Exception -> 0x00fb, LOOP:2: B:23:0x007f->B:25:0x0085, LOOP_END, TryCatch #0 {Exception -> 0x00fb, blocks: (B:3:0x000b, B:5:0x0013, B:7:0x0026, B:11:0x002f, B:12:0x0047, B:14:0x004d, B:15:0x0061, B:17:0x0065, B:19:0x006b, B:23:0x007f, B:25:0x0085, B:26:0x0097, B:31:0x00c2, B:21:0x0077, B:20:0x0075, B:27:0x009a, B:29:0x00b7, B:30:0x00b9), top: B:42:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void drawText(android.graphics.Canvas r15, android.text.Layout r16, float r17) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.shadow.text.TextHelper.drawText(android.graphics.Canvas, android.text.Layout, float):void");
    }

    public static String getFirstLineText(String str, String str2, String str3, String str4) {
        float px = 0.0f;
        int iRound = Math.round(UnitUtils.toPx(str2, 0.0f, 0.0f, 0.0f, 0.0f, PixelUtils.dipToPx(14.0f)));
        if (!TextUtils.isEmpty(str4)) {
            px = UnitUtils.toPx(str4, 0.0f, 0.0f, 0.0f, 0.0f, PixelUtils.dipToPx(0.0f));
        }
        if (iRound == 0 || px < 1.0f) {
            return "";
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(str, 0, str.length(), newTextPaint(iRound, str3), (int) Math.floor(px));
        builderObtain.setMaxLines(1);
        StaticLayout staticLayoutBuild = builderObtain.build();
        if (staticLayoutBuild.getLineCount() <= 0) {
            return "";
        }
        return str.substring(staticLayoutBuild.getLineStart(0), staticLayoutBuild.getLineEnd(0));
    }

    public static void updateTextPaintTypeFace(TextPaint textPaint, String str, int i, int i2) {
        int style;
        Typeface typefaceCreate;
        int style2;
        boolean z;
        Typeface typeface = textPaint.getTypeface();
        boolean z2 = true;
        if (Build.VERSION.SDK_INT >= 28) {
            int styleWeight = getStyleWeight(i2);
            if (i == 2) {
                z = true;
            } else {
                z = false;
            }
            typefaceCreate = Typeface.create(typeface, styleWeight, z);
        } else {
            if (typeface == null) {
                style = 0;
            } else {
                style = typeface.getStyle();
            }
            int i3 = style | i;
            if (typeface == null) {
                typefaceCreate = Typeface.defaultFromStyle(i3);
            } else {
                typefaceCreate = Typeface.create(typeface, i3);
            }
        }
        textPaint.setTypeface(typefaceCreate);
        if (i > 0 && TextUtils.isEmpty(str)) {
            if (typefaceCreate != null) {
                style2 = typefaceCreate.getStyle();
            } else {
                style2 = 0;
            }
            int i4 = (~style2) & i;
            if ((i4 & 1) == 0 || i2 != 1) {
                z2 = false;
            }
            textPaint.setFakeBoldText(z2);
            if ((i4 & 2) != 0) {
                textPaint.setTextSkewX(-0.25f);
            }
        }
    }

    public static void updateTextPaintColor(TextPaint textPaint, boolean z, int i, int i2, float f) {
        if (z) {
            textPaint.setStyle(Paint.Style.STROKE);
            textPaint.setStrokeWidth(f);
            textPaint.setColor(i2);
            textPaint.bgColor = 0;
            return;
        }
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setColor(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        if (r2 < 1.0f) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.lynx.react.bridge.JavaOnlyMap getTextInfo(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, int r15) {
        /*
            r4 = 0
            r0 = 1096810496(0x41600000, float:14.0)
            float r8 = com.lynx.tasm.utils.PixelUtils.dipToPx(r0)
            r3 = r12
            r5 = r4
            r6 = r4
            r7 = r4
            float r0 = com.lynx.tasm.utils.UnitUtils.toPx(r3, r4, r5, r6, r7, r8)
            int r3 = java.lang.Math.round(r0)
            r5 = r14
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L3a
            r2 = 0
        L1b:
            com.lynx.react.bridge.JavaOnlyMap r7 = new com.lynx.react.bridge.JavaOnlyMap
            r7.<init>()
            r9 = r11
            boolean r0 = r9.isEmpty()
            java.lang.String r8 = "width"
            if (r0 != 0) goto L35
            if (r3 == 0) goto L35
            r1 = 1065353216(0x3f800000, float:1.0)
            r0 = 1
            r10 = r15
            if (r10 <= r0) goto L47
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto L50
        L35:
            double r0 = (double) r4
            r7.putDouble(r8, r0)
            return r7
        L3a:
            float r10 = com.lynx.tasm.utils.PixelUtils.dipToPx(r4)
            r6 = r4
            r7 = r4
            r8 = r4
            r9 = r4
            float r2 = com.lynx.tasm.utils.UnitUtils.toPx(r5, r6, r7, r8, r9, r10)
            goto L1b
        L47:
            if (r10 != r0) goto L50
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto L50
            r2 = 1191181824(0x46fffe00, float:32767.0)
        L50:
            float r0 = (float) r3
            r1 = r13
            android.text.TextPaint r4 = newTextPaint(r0, r1)
            com.lynx.react.bridge.JavaOnlyArray r6 = new com.lynx.react.bridge.JavaOnlyArray
            r6.<init>()
            int r3 = r9.length()
            double r0 = (double) r2
            double r1 = java.lang.Math.floor(r0)
            int r0 = (int) r1
            r5 = 0
            android.text.StaticLayout$Builder r0 = android.text.StaticLayout.Builder.obtain(r9, r5, r3, r4, r0)
            r0.setMaxLines(r10)
            android.text.StaticLayout r4 = r0.build()
            float r0 = calculateMaxWidth(r4)
            float r3 = com.lynx.tasm.utils.PixelUtils.pxToDip(r0)
            int r2 = r4.getLineCount()
        L7d:
            if (r5 >= r2) goto L91
            int r1 = r4.getLineStart(r5)
            int r0 = r4.getLineEnd(r5)
            java.lang.String r0 = r9.substring(r1, r0)
            r6.add(r0)
            int r5 = r5 + 1
            goto L7d
        L91:
            double r0 = (double) r3
            r7.putDouble(r8, r0)
            java.lang.String r0 = "content"
            r7.putArray(r0, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.shadow.text.TextHelper.getTextInfo(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int):com.lynx.react.bridge.JavaOnlyMap");
    }

    public static void drawSolid(Canvas canvas, Layout layout, int i, boolean z, boolean z2, int i2, int i3, float f) {
        Paint paint = new Paint();
        paint.setColor(i);
        float f2 = f / 3.0f;
        paint.setStrokeWidth(f2 / 5.0f);
        int lineForOffset = layout.getLineForOffset(i2);
        int lineForOffset2 = layout.getLineForOffset(i3);
        for (int i4 = lineForOffset; i4 <= lineForOffset2; i4++) {
            float lineLeft = layout.getLineLeft(i4);
            float lineBaseline = layout.getLineBaseline(i4);
            float lineMax = layout.getLineMax(i4);
            if (i4 == lineForOffset) {
                lineMax = (lineLeft + lineMax) - layout.getPrimaryHorizontal(i2);
                lineLeft = layout.getPrimaryHorizontal(i2);
            }
            if (i4 == lineForOffset2) {
                lineMax = layout.getPrimaryHorizontal(i3) - lineLeft;
            }
            if (z) {
                float f3 = lineBaseline + (f2 / 3.0f);
                canvas.drawLine(lineLeft, f3, lineLeft + lineMax, f3, paint);
            }
            if (z2) {
                float f4 = lineBaseline - ((f / 15.0f) * 4.0f);
                canvas.drawLine(lineLeft, f4, lineLeft + lineMax, f4, paint);
            }
        }
    }

    public static void drawDash(Canvas canvas, Layout layout, int i, boolean z, boolean z2, int i2, int i3, float f) {
        int lineForOffset = layout.getLineForOffset(i2);
        int lineForOffset2 = layout.getLineForOffset(i3);
        Paint paint = new Paint();
        paint.setColor(i);
        float f2 = f / 3.0f;
        paint.setStrokeWidth(f2 / 5.0f);
        paint.setPathEffect(new DashPathEffect(new float[]{f / 7.0f, f / 20.0f}, 0.0f));
        for (int i4 = lineForOffset; i4 <= lineForOffset2; i4++) {
            float lineLeft = layout.getLineLeft(i4);
            float lineBaseline = layout.getLineBaseline(i4);
            float lineMax = layout.getLineMax(i4);
            if (i4 == lineForOffset) {
                lineMax = (lineLeft + lineMax) - layout.getPrimaryHorizontal(i2);
                lineLeft = layout.getPrimaryHorizontal(i2);
            }
            if (i4 == lineForOffset2) {
                lineMax = layout.getPrimaryHorizontal(i3) - lineLeft;
            }
            if (z) {
                float f3 = lineBaseline + (f2 / 3.0f);
                canvas.drawLine(lineLeft, f3, lineLeft + lineMax, f3, paint);
            }
            if (z2) {
                float f4 = lineBaseline - ((f / 15.0f) * 4.0f);
                canvas.drawLine(lineLeft, f4, lineLeft + lineMax, f4, paint);
            }
        }
    }

    public static void drawDotted(Canvas canvas, Layout layout, int i, boolean z, boolean z2, int i2, int i3, float f) {
        Paint paint = new Paint();
        paint.setColor(i);
        float f2 = 3.0f;
        float f3 = f / 3.0f;
        float f4 = f / 4.0f;
        int lineForOffset = layout.getLineForOffset(i2);
        int lineForOffset2 = layout.getLineForOffset(i3);
        paint.setStrokeWidth(f3 / 5.0f);
        int i4 = lineForOffset;
        while (i4 <= lineForOffset2) {
            float lineLeft = layout.getLineLeft(i4);
            float lineBaseline = layout.getLineBaseline(i4);
            float lineMax = layout.getLineMax(i4);
            if (i4 == lineForOffset) {
                lineMax = (lineLeft + lineMax) - layout.getPrimaryHorizontal(i2);
                lineLeft = layout.getPrimaryHorizontal(i2);
            }
            if (i4 == lineForOffset2) {
                lineMax = layout.getPrimaryHorizontal(i3) - lineLeft;
            }
            int iFloor = (int) Math.floor(lineMax / f4);
            if (iFloor == 0) {
                return;
            }
            float f5 = 0.0f;
            if (z) {
                float f6 = 0.0f;
                int i5 = 0;
                while (i5 < iFloor + 1) {
                    canvas.drawPoint(lineLeft + f6, (f3 / f2) + lineBaseline, paint);
                    f6 += f4;
                    i5++;
                    f2 = 3.0f;
                }
            }
            if (z2) {
                float f7 = lineBaseline - ((f / 15.0f) * 4.0f);
                for (int i6 = 0; i6 < iFloor + 1; i6++) {
                    canvas.drawPoint(lineLeft + f5, f7, paint);
                    f5 += f4;
                }
            }
            i4++;
            f2 = 3.0f;
        }
    }

    public static void drawDouble(Canvas canvas, Layout layout, int i, boolean z, boolean z2, int i2, int i3, float f) {
        Paint paint = new Paint();
        paint.setColor(i);
        float f2 = f / 3.0f;
        int lineForOffset = layout.getLineForOffset(i2);
        int lineForOffset2 = layout.getLineForOffset(i3);
        float f3 = f2 / 5.0f;
        paint.setStrokeWidth(f3);
        for (int i4 = lineForOffset; i4 <= lineForOffset2; i4++) {
            float lineLeft = layout.getLineLeft(i4);
            float lineBaseline = layout.getLineBaseline(i4);
            float lineMax = layout.getLineMax(i4);
            if (i4 == lineForOffset) {
                lineMax = (lineLeft + lineMax) - layout.getPrimaryHorizontal(i2);
                lineLeft = layout.getPrimaryHorizontal(i2);
            }
            if (i4 == lineForOffset2) {
                lineMax = layout.getPrimaryHorizontal(i3) - lineLeft;
            }
            if (z) {
                float f4 = lineBaseline + (f2 / 3.0f);
                float f5 = lineLeft + lineMax;
                canvas.drawLine(lineLeft, f4, f5, f4, paint);
                float f6 = lineBaseline + (f3 * 3.0f);
                canvas.drawLine(lineLeft, f6, f5, f6, paint);
            }
            if (z2) {
                float f7 = lineBaseline - ((f / 15.0f) * 4.0f);
                float f8 = lineLeft + lineMax;
                float f9 = lineLeft;
                canvas.drawLine(f9, f7, f8, f7, paint);
                float f10 = f7 + ((f2 / 15.0f) * 4.0f);
                canvas.drawLine(f9, f10, f8, f10, paint);
            }
        }
    }

    public static void drawWavy(Canvas canvas, Layout layout, int i, boolean z, boolean z2, int i2, int i3, float f) {
        float f2 = 2.0f;
        float f3 = f / 2.0f;
        float f4 = f / 3.0f;
        int lineForOffset = layout.getLineForOffset(i2);
        int lineForOffset2 = layout.getLineForOffset(i3);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(i);
        paint.setStrokeWidth(f4 / 5.0f);
        int i4 = lineForOffset;
        while (i4 <= lineForOffset2) {
            float lineLeft = layout.getLineLeft(i4);
            float lineBaseline = layout.getLineBaseline(i4);
            float lineMax = layout.getLineMax(i4);
            if (i4 == lineForOffset) {
                lineMax = (lineLeft + lineMax) - layout.getPrimaryHorizontal(i2);
                lineLeft = layout.getPrimaryHorizontal(i2);
            }
            if (i4 == lineForOffset2) {
                lineMax = layout.getPrimaryHorizontal(i3) - lineLeft;
            }
            int iRound = Math.round(lineMax / f3);
            float f5 = 0.0f;
            canvas = canvas;
            if (z) {
                Path path = new Path();
                float f6 = lineBaseline + (f4 / f2);
                path.moveTo(lineLeft, f6);
                float f7 = 0.0f;
                for (int i5 = 0; i5 < iRound; i5++) {
                    float f8 = f3 / 4.0f;
                    path.quadTo(lineLeft + f8 + f7, lineBaseline, (f3 / 2.0f) + lineLeft + f7, f6);
                    path.quadTo(lineLeft + (f8 * 3.0f) + f7, lineBaseline + f4, lineLeft + f3 + f7, f6);
                    f7 += f3;
                }
                canvas.drawPath(path, paint);
            }
            if (z2) {
                Path path2 = new Path();
                float f9 = lineBaseline - ((f / 15.0f) * 4.0f);
                path2.moveTo(lineLeft, f9);
                for (int i6 = 0; i6 < iRound; i6++) {
                    float f10 = f3 / 4.0f;
                    float f11 = f4 / 2.0f;
                    path2.quadTo(lineLeft + f10 + f5, f9 - f11, (f3 / 2.0f) + lineLeft + f5, f9);
                    path2.quadTo((f10 * 3.0f) + lineLeft + f5, f11 + f9, lineLeft + f3 + f5, f9);
                    f5 += f3;
                }
                canvas.drawPath(path2, paint);
            }
            i4++;
            f2 = 2.0f;
        }
    }

    public static LynxDetailEvent getTextLayoutEvent(int i, Layout layout, int i2, int i3, int i4, int i5, float f, boolean z) {
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(i, "layout");
        lynxDetailEvent.addDetail("lineCount", Integer.valueOf(i3));
        if (i3 <= layout.getLineCount() && i3 != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < i3; i6++) {
                HashMap map = new HashMap();
                map.put("start", Integer.valueOf(layout.getLineStart(i6)));
                map.put("end", Integer.valueOf(layout.getLineEnd(i6)));
                map.put("ellipsisCount", Integer.valueOf(layout.getEllipsisCount(i6)));
                arrayList.add(map);
            }
            HashMap map2 = (HashMap) arrayList.get(i3 - 1);
            int iIntValue = ((Integer) map2.get("ellipsisCount")).intValue();
            int iIntValue2 = ((Integer) map2.get("end")).intValue();
            if (i4 <= 0) {
                if (i3 >= layout.getLineCount() && i2 != 0) {
                    i4 = iIntValue;
                } else {
                    i4 = i5 - iIntValue2;
                }
            }
            map2.put("ellipsisCount", Integer.valueOf(i4));
            map2.put("end", Integer.valueOf(i5));
            lynxDetailEvent.addDetail("lines", arrayList);
            if (z) {
                HashMap map3 = new HashMap();
                map3.put("width", Float.valueOf(PixelUtils.pxToDip(f)));
                map3.put("height", Float.valueOf(PixelUtils.pxToDip(layout.getLineBottom(r4))));
                lynxDetailEvent.addDetail("size", map3);
            }
            return lynxDetailEvent;
        }
        LLog.e("TextHelper", "getTextLayoutEvent: get lineCount error");
        lynxDetailEvent.addDetail("lineCount", 0);
        return lynxDetailEvent;
    }

    public static void draw(Canvas canvas, Layout layout, int i, int i2, boolean z, boolean z2, int i3, int i4, int i5) {
        if (i3 < i4) {
            if (!z && !z2) {
                return;
            }
            if (i != 4) {
                if (i != 8) {
                    if (i != 16) {
                        if (i != 32) {
                            if (i != 64) {
                                return;
                            }
                            drawWavy(canvas, layout, i2, z, z2, i3, i4, i5);
                            return;
                        }
                        drawDash(canvas, layout, i2, z, z2, i3, i4, i5);
                        return;
                    }
                    drawDotted(canvas, layout, i2, z, z2, i3, i4, i5);
                    return;
                }
                drawDouble(canvas, layout, i2, z, z2, i3, i4, i5);
                return;
            }
            drawSolid(canvas, layout, i2, z, z2, i3, i4, i5);
        }
    }
}
