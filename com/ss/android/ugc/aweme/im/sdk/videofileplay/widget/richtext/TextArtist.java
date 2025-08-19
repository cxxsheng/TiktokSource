package com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.richtext;

import X.AbstractC1171110gTK;
import X.C1740710vI2;
import X.C1883120yzj;
import X.C2295811Emu;
import X.C2295831Emw;
import Y.AComparatorS822S0100000_49;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ImageSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes46.dex */
public final class TextArtist {
    public static final HashSet<Character> LJJJ;
    public static final HashSet<Character> LJJJI;
    public static final HashSet<Character> LJJJIL;
    public static final String LJJJJ;
    public static final int LJJJJI;
    public static final int LJJJJIZL;
    public final CharSequence LIZ;
    public final C2295831Emw LIZIZ;
    public final TextPaint LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final ArrayList<? extends Object> LJFF;
    public final int LJI;
    public final int LJII;
    public final CharacterStyle[] LJIIIIZZ;
    public final ArrayList<IntRange> LJIIIZ;
    public final int LJIIJ;
    public float LJIIJJI;
    public int LJIIL;
    public float LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public final float[] LJIIZILJ;
    public float LJIJ;
    public final float[] LJIJI;
    public final float[] LJIJJ;
    public final float[] LJIJJLI;
    public final ArrayList<IntRange> LJIL;
    public final String LJJ;
    public final float[] LJJI;
    public final float[] LJJIFFI;
    public final Rect LJJII;
    public HashMap<Character, Float> LJJIII;
    public int LJJIIJ;
    public final C1883120yzj LJJIIJZLJL;
    public int LJJIIZ;
    public CharSequence LJJIIZI;
    public TextArtist LJJIJ;
    public final RectF LJJIJIIJI;
    public final Paint.FontMetrics LJJIJIIJIL;
    public final Paint.FontMetricsInt LJJIJIL;
    public final Paint.FontMetricsInt LJJIJL;
    public float LJJIJLIJ;
    public final Lazy LJJIL;
    public final Lazy LJJIZ;

    public final int LJIIIIZZ() {
        return this.LJIL.size();
    }

    public final float LJIIJ() {
        int iMin = Math.min(this.LJJIIZ, LJIIIIZZ());
        float f = -1.0f;
        for (int i = 0; i < iMin; i++) {
            float fLJIIIZ = LJIIIZ(i);
            if (fLJIIIZ > f) {
                f = fLJIIIZ;
            }
        }
        return f;
    }

    static {
        HashSet<Character> hashSet = new HashSet<>();
        LJJJ = hashSet;
        HashSet<Character> hashSet2 = new HashSet<>();
        LJJJI = hashSet2;
        LJJJIL = new HashSet<>();
        LJJJJI = 19968;
        LJJJJIZL = 40869;
        hashSet.add((char) 65292);
        hashSet.add((char) 12290);
        hashSet.add((char) 65311);
        hashSet.add((char) 65281);
        hashSet.add((char) 12289);
        hashSet.add((char) 65306);
        hashSet.add((char) 65289);
        hashSet.add((char) 12303);
        hashSet.add((char) 12309);
        hashSet.add((char) 65373);
        hashSet.add((char) 12305);
        hashSet.add((char) 12311);
        hashSet.add((char) 12299);
        hashSet.add((char) 12301);
        hashSet.add((char) 8221);
        hashSet.add((char) 8217);
        hashSet2.add((char) 65288);
        hashSet2.add((char) 12302);
        hashSet2.add((char) 12308);
        hashSet2.add((char) 65371);
        hashSet2.add((char) 12304);
        hashSet2.add((char) 12310);
        hashSet2.add((char) 12298);
        hashSet2.add((char) 12300);
        hashSet2.add((char) 8220);
        hashSet2.add((char) 8216);
        for (int i = 0; i < "，。、；：,.;”’!?！？".length(); i++) {
            LJJJIL.add(Character.valueOf("，。、；：,.;”’!?！？".charAt(i)));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new String(CollectionsKt___CollectionsKt.toCharArray(LJJJ)));
        sb.append(new String(CollectionsKt___CollectionsKt.toCharArray(LJJJI)));
        LJJJJ = StringBuilderCache.release(sb);
    }

    public static boolean LJIILIIL(char c) {
        if (Intrinsics.compare((int) c, 48) >= 0 && Intrinsics.compare((int) c, 57) <= 0) {
            return true;
        }
        return false;
    }

    public static boolean LJIILL(Object obj) {
        if ((obj instanceof Character) && ((Character) obj).charValue() == '\n') {
            return true;
        }
        return false;
    }

    public final void LJIILLIIL(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJJIIZI = value;
        TextArtist textArtist = new TextArtist(value, this.LIZIZ, this.LIZJ);
        textArtist.LJIIL = this.LJIIL;
        textArtist.LJIILIIL = this.LJIILIIL;
        textArtist.LJIIJJI = this.LJIIJJI;
        this.LJJIJ = textArtist;
    }

    public static boolean LJIILJJIL(char c) {
        if (Intrinsics.compare((int) c, 65) < 0 || Intrinsics.compare((int) c, 90) > 0) {
            if (Intrinsics.compare((int) c, 97) >= 0 && Intrinsics.compare((int) c, 122) <= 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZ(int r5) {
        /*
            r4 = this;
            if (r5 < 0) goto L37
            int r0 = r4.LJI
            if (r5 >= r0) goto L37
            r3 = 0
            r2 = 0
        L8:
            java.util.ArrayList<? extends java.lang.Object> r0 = r4.LJFF
            java.lang.Object r1 = r0.get(r3)
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r1 instanceof java.lang.Character
            if (r0 != 0) goto L34
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L27
            java.lang.String r1 = (java.lang.String) r1
            int r0 = r1.length()
        L21:
            int r2 = r2 + r0
            if (r3 == r5) goto L36
            int r3 = r3 + 1
            goto L8
        L27:
            boolean r0 = r1 instanceof X.C2295811Emu
            if (r0 == 0) goto L34
            X.1Emu r1 = (X.C2295811Emu) r1
            java.lang.String r0 = r1.LIZ
            int r0 = r0.length()
            goto L21
        L34:
            r0 = 1
            goto L21
        L36:
            return r2
        L37:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.richtext.TextArtist.LIZ(int):int");
    }

    public final float LJIIIZ(int i) {
        int iIntValue;
        if (i >= 0 && i < LJIIIIZZ() && (iIntValue = this.LJIL.get(i).getEndInclusive().intValue()) >= 0) {
            float f = this.LJIJJ[iIntValue];
            float f2 = this.LJIJI[iIntValue];
            Object obj = this.LJFF.get(iIntValue);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            return f + LJIIJJI(f2, obj);
        }
        return -1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x02cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(int r24) {
        /*
            Method dump skipped, instructions count: 1136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.richtext.TextArtist.LJIIL(int):void");
    }

    public final void LJII(int i, Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        try {
            LJIIL(i);
            this.LIZIZ.setColor(this.LJIIL);
            ((Paint) this.LJJIZ.getValue()).setColor(this.LJIIL);
            this.LIZIZ.setTextSize(this.LJIILIIL);
            LIZLLL(i, canvas);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.videofileplay.w.richtext.TextArtist", "drate", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final float LJIIJJI(float f, Object obj) {
        float fFloatValue;
        float fMax = 0.0f;
        if (obj instanceof String) {
            obj = Character.valueOf(StringsKt___StringsKt.last((CharSequence) obj));
        } else {
            if (!(obj instanceof C2295811Emu)) {
            }
            return f - fMax;
        }
        Float f2 = this.LJJIII.get(obj);
        if (f2 != null) {
            fFloatValue = f2.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        fMax = Math.max(0.0f, fFloatValue - 0);
        return f - fMax;
    }

    public final void LIZIZ(int i, RectF result) {
        Intrinsics.checkNotNullParameter(result, "result");
        LJIIL(i);
        int iMin = Math.min(this.LJJIIZ, LJIIIIZZ());
        if (iMin == 0) {
            result.set(0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        if (iMin <= 1) {
            int iIntValue = ((IntRange) CollectionsKt___CollectionsKt.last((List) this.LJIL)).getEndInclusive().intValue();
            float f = this.LJIJJ[iIntValue];
            float f2 = this.LJIJI[iIntValue];
            result.left = 0.0f;
            result.top = 0.0f;
            result.right = f + f2;
            Paint.FontMetrics fontMetrics = this.LJJIJIIJIL;
            result.bottom = (fontMetrics.bottom + 0.0f) - fontMetrics.top;
            return;
        }
        result.left = 0.0f;
        result.top = -this.LJJIJIIJIL.top;
        float fLJIIJ = LJIIJ();
        float f3 = i;
        if (f3 - fLJIIJ > this.LJJI[1]) {
            result.right = fLJIIJ;
        } else {
            result.right = f3;
        }
        float f4 = result.top + ((this.LJJIJLIJ + this.LJIIJJI) * (iMin - 1));
        Paint.FontMetrics fontMetrics2 = this.LJJIJIIJIL;
        float f5 = fontMetrics2.bottom;
        float f6 = fontMetrics2.top;
        result.bottom = f4 + (f5 - f6) + (fontMetrics2.ascent - f6);
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [T, java.lang.Object] */
    public final void LIZLLL(int i, Canvas canvas) {
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (!this.LJIIIZ.isEmpty()) {
            objectRef.element = this.LJIIIZ.get(0);
        }
        Ref.IntRef intRef2 = new Ref.IntRef();
        int iLJIIIIZZ = LJIIIIZZ();
        for (int i2 = 0; i2 < iLJIIIIZZ; i2++) {
            int i3 = this.LJJIIZ;
            if (i2 < i3) {
                if (i2 == i3 - 1 && LJIIIIZZ() > this.LJJIIZ && this.LJJIIZI.length() > 0) {
                    IntRange intRange = this.LJIL.get(i2);
                    Intrinsics.checkNotNullExpressionValue(intRange, "get(...)");
                    IntRange intRange2 = intRange;
                    float fWidth = this.LJJIJIIJI.width();
                    float f = i;
                    float f2 = this.LJIJJ[intRange2.getEndInclusive().intValue()] + this.LJIJI[intRange2.getEndInclusive().intValue()];
                    if (fWidth < f - f2) {
                        LJFF(this, canvas, intRef2, objectRef, intRef, i2);
                        LJ(canvas, this, f2, this.LJIJJLI[intRange2.getEndInclusive().intValue()] - (-this.LJJIJIIJIL.top));
                    } else {
                        int first = intRange2.getFirst();
                        int last = intRange2.getLast();
                        if (first <= last) {
                            while (true) {
                                float f3 = this.LJIJJ[first];
                                if (this.LJIJI[first] + f3 + fWidth >= f) {
                                    LJ(canvas, this, f3, this.LJIJJLI[first] - (-this.LJJIJIIJIL.top));
                                    break;
                                } else {
                                    LJI(this, canvas, intRef2, objectRef, intRef, first);
                                    if (first != last) {
                                        first++;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    LJFF(this, canvas, intRef2, objectRef, intRef, i2);
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v56, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6, types: [int] */
    /* JADX WARN: Type inference failed for: r5v7, types: [int] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public TextArtist(CharSequence text, C2295831Emw textPaint, TextPaint textPaintForSpan) {
        Spanned spanned;
        AbstractC1171110gTK[] abstractC1171110gTKArr;
        ImageSpan[] imageSpanArr;
        IntRange intRange;
        int iIntValue;
        int iIntValue2;
        int i;
        int i2;
        IntRange intRange2;
        int length;
        ImageSpan imageSpan;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
        Intrinsics.checkNotNullParameter(textPaintForSpan, "textPaintForSpan");
        this.LIZ = text;
        this.LIZIZ = textPaint;
        this.LIZJ = textPaintForSpan;
        String string = text.toString();
        this.LIZLLL = string;
        int length2 = string.length();
        this.LJ = length2;
        this.LJII = 15;
        this.LJIIIZ = new ArrayList<>(15);
        this.LJIIJ = 15;
        this.LJIIL = -1;
        this.LJIILIIL = UIUtils.dip2Px(C1740710vI2.LIZJ(), 16);
        int i3 = 1;
        this.LJIILJJIL = true;
        this.LJIIZILJ = new float[length2];
        this.LJFF = new ArrayList<>(length2);
        Object obj = null;
        if (text instanceof Spanned) {
            spanned = (Spanned) text;
        } else {
            spanned = null;
        }
        ?? IntValue = 0;
        if (spanned != null) {
            Object[] spans = spanned.getSpans(0, length2, AbstractC1171110gTK.class);
            if (spans != null) {
                Arrays.sort(spans, new AComparatorS822S0100000_49(spanned, 4));
            }
            abstractC1171110gTKArr = (AbstractC1171110gTK[]) spans;
            if (abstractC1171110gTKArr != null) {
                for (AbstractC1171110gTK abstractC1171110gTK : abstractC1171110gTKArr) {
                    this.LJIIIZ.add(RangesKt___RangesKt.until(spanned.getSpanStart(abstractC1171110gTK), spanned.getSpanEnd(abstractC1171110gTK)));
                }
            }
        } else {
            abstractC1171110gTKArr = null;
        }
        this.LJIIIIZZ = abstractC1171110gTKArr;
        char[] charArray = this.LIZLLL.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        this.LIZIZ.getTextWidths(charArray, 0, charArray.length, this.LJIIZILJ);
        this.LJIJ = this.LJIILIIL;
        if (spanned != null) {
            Object[] spans2 = spanned.getSpans(0, this.LJ, ImageSpan.class);
            if (spans2 != null) {
                Arrays.sort(spans2, new AComparatorS822S0100000_49(spanned, 4));
            }
            imageSpanArr = (ImageSpan[]) spans2;
        } else {
            imageSpanArr = null;
        }
        ArrayList arrayList = new ArrayList(this.LJII);
        if (imageSpanArr != null) {
            for (ImageSpan imageSpan2 : imageSpanArr) {
                arrayList.add(RangesKt___RangesKt.until(spanned.getSpanStart(imageSpan2), spanned.getSpanEnd(imageSpan2)));
            }
        }
        if (!arrayList.isEmpty()) {
            intRange = (IntRange) arrayList.get(0);
        } else {
            intRange = null;
        }
        if (!this.LJIIIZ.isEmpty()) {
            IntRange intRange3 = this.LJIIIZ.get(0);
            Intrinsics.checkNotNullExpressionValue(intRange3, "get(...)");
            IntRange intRange4 = intRange3;
            iIntValue2 = intRange4.getStart().intValue();
            iIntValue = intRange4.getEndInclusive().intValue() + 1;
        } else {
            iIntValue = 2147483646;
            iIntValue2 = 2147483646;
        }
        int size = this.LJIIIZ.size();
        ArrayList arrayList2 = new ArrayList(this.LJII);
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.LJ - i3) {
            if (i4 >= iIntValue) {
                i5++;
                if (i5 < size) {
                    IntRange intRange5 = this.LJIIIZ.get(i5);
                    Intrinsics.checkNotNullExpressionValue(intRange5, "get(...)");
                    IntRange intRange6 = intRange5;
                    iIntValue2 = intRange6.getStart().intValue();
                    iIntValue = intRange6.getEndInclusive().intValue() + 1;
                } else {
                    iIntValue = 2147483646;
                    iIntValue2 = 2147483646;
                }
            }
            char cCharAt = this.LIZLLL.charAt(i4);
            int i6 = 2;
            if (!LJIILJJIL(cCharAt) && !LJIILIIL(cCharAt)) {
                if (this.LJIIZILJ[i4] == 0.0f) {
                    i4++;
                } else {
                    char cCharAt2 = this.LIZLLL.charAt(i4 + 1);
                    if ((cCharAt2 >= LJJJJI && cCharAt2 <= LJJJJIZL) || LJIILJJIL(cCharAt2) || LJIILIIL(cCharAt2) || !LJJJIL.contains(Character.valueOf(cCharAt2))) {
                        i6 = 1;
                    } else {
                        int i7 = i4 + 2;
                        if (i7 < this.LJ && StringsKt__StringsKt.contains$default("”’'\"", this.LIZLLL.charAt(i7), (boolean) IntValue, 2, obj)) {
                            i6 = 3;
                        }
                        arrayList2.add(RangesKt___RangesKt.until(i4, i4 + i6));
                    }
                    i4 += i6;
                    i3 = 1;
                }
            } else {
                int i8 = i4 + 1;
                int i9 = i8;
                int i10 = 1;
                while (true) {
                    if (i9 < i8 || i9 >= this.LJ || i9 == iIntValue2 || i9 == iIntValue) {
                        break;
                    }
                    char cCharAt3 = this.LIZLLL.charAt(i9);
                    i9++;
                    if (!LJIILJJIL(cCharAt3) && !LJIILIIL(cCharAt3)) {
                        if ((cCharAt3 < LJJJJI || cCharAt3 > LJJJJIZL) && LJJJIL.contains(Character.valueOf(cCharAt3))) {
                            i10++;
                        }
                    } else {
                        i10++;
                    }
                }
                if (i10 >= 2 && i10 <= this.LJIIJ) {
                    arrayList2.add(RangesKt___RangesKt.until(i4, i4 + i10));
                }
                i4 += i10;
                i3 = 1;
                obj = null;
                IntValue = 0;
            }
        }
        if (!arrayList2.isEmpty()) {
            intRange2 = (IntRange) arrayList2.get(IntValue == true ? 1 : 0);
            IntValue = 0;
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            intRange2 = null;
        }
        while (IntValue < this.LJ) {
            if (intRange != null && IntValue == intRange.getStart().intValue()) {
                if (imageSpanArr != null) {
                    length = imageSpanArr.length;
                } else {
                    length = 0;
                }
                if (length > i && imageSpanArr != null && (imageSpan = imageSpanArr[i]) != null) {
                    this.LJFF.add(new C2295811Emu(StringsKt__StringsKt.substring(this.LIZ, intRange), intRange, imageSpan));
                    IntValue += (intRange.getEndInclusive().intValue() - intRange.getStart().intValue()) + 1;
                    i++;
                    if (arrayList.size() > i) {
                        intRange = (IntRange) arrayList.get(i);
                    } else {
                        intRange = null;
                    }
                }
            } else if (intRange2 != null && IntValue == intRange2.getStart().intValue()) {
                this.LJFF.add(StringsKt__StringsKt.substring(this.LIZ, intRange2));
                IntValue += (intRange2.getEndInclusive().intValue() - intRange2.getStart().intValue()) + 1;
                i2++;
                if (arrayList2.size() > i2) {
                    intRange2 = (IntRange) arrayList2.get(i2);
                } else {
                    intRange2 = null;
                }
            } else {
                char cCharAt4 = this.LIZLLL.charAt(IntValue);
                if (this.LJIIZILJ[IntValue] <= 0.0f && (!this.LJFF.isEmpty())) {
                    Object objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) this.LJFF);
                    if (!(objLast instanceof Character) && !(objLast instanceof String)) {
                        this.LJFF.add(Character.valueOf(cCharAt4));
                    } else {
                        ArrayList<? extends Object> arrayList3 = this.LJFF;
                        arrayList3.remove(arrayList3.size() - 1);
                        StringBuilder sb = new StringBuilder();
                        sb.append(objLast);
                        sb.append(cCharAt4);
                        this.LJFF.add(sb.toString());
                    }
                } else {
                    this.LJFF.add(Character.valueOf(cCharAt4));
                }
                IntValue++;
            }
        }
        int size2 = this.LJFF.size();
        this.LJI = size2;
        this.LJIJI = new float[size2];
        this.LJIJJ = new float[size2];
        this.LJIJJLI = new float[size2];
        this.LJIL = new ArrayList<>(this.LJII);
        this.LJJ = "AM ";
        this.LJJI = new float[3];
        this.LJJIFFI = new float[1];
        this.LJJII = new Rect();
        this.LJJIII = new HashMap<>();
        this.LJJIIJZLJL = C1883120yzj.LIZ;
        this.LJJIIZ = UserPublishActiveness.INVALID_VALUE;
        this.LJJIIZI = "";
        this.LJJIJIIJI = new RectF();
        this.LJJIJIIJIL = new Paint.FontMetrics();
        this.LJJIJIL = new Paint.FontMetricsInt();
        this.LJJIJL = new Paint.FontMetricsInt();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS300S0000000_4.get$arr$(617));
        this.LJJIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(616));
    }

    public static final void LJ(Canvas canvas, TextArtist textArtist, float f, float f2) {
        canvas.save();
        canvas.translate(f, f2);
        TextArtist textArtist2 = textArtist.LJJIJ;
        if (textArtist2 != null) {
            int iWidth = (int) textArtist.LJJIJIIJI.width();
            textArtist.LJJIJIIJI.height();
            textArtist2.LJII(iWidth, canvas);
        }
        canvas.restore();
    }

    public static final void LIZJ(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, TextArtist textArtist, Ref.IntRef intRef, int i) {
        floatRef.element = 0.0f;
        floatRef2.element += textArtist.LJJIJLIJ + textArtist.LJIIJJI;
        int i2 = intRef.element;
        textArtist.LJIL.add(new IntRange(i2, Math.max(i2, i - 1)));
        intRef.element = i;
    }

    public static final void LJFF(TextArtist textArtist, Canvas canvas, Ref.IntRef intRef, Ref.ObjectRef<IntRange> objectRef, Ref.IntRef intRef2, int i) {
        IntRange intRange = textArtist.LJIL.get(i);
        Intrinsics.checkNotNullExpressionValue(intRange, "get(...)");
        IntRange intRange2 = intRange;
        int first = intRange2.getFirst();
        int last = intRange2.getLast();
        if (first > last) {
            return;
        }
        while (true) {
            LJI(textArtist, canvas, intRef, objectRef, intRef2, first);
            if (first != last) {
                first++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LJI(TextArtist textArtist, Canvas canvas, Ref.IntRef intRef, Ref.ObjectRef<IntRange> objectRef, Ref.IntRef intRef2, int i) {
        int iIntValue;
        T t2;
        CharacterStyle characterStyle;
        Object obj = textArtist.LJFF.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        float f = textArtist.LJIJJ[i];
        float f2 = textArtist.LJIJJLI[i];
        if (obj instanceof C2295811Emu) {
            C2295811Emu c2295811Emu = (C2295811Emu) obj;
            c2295811Emu.LIZJ.draw(canvas, c2295811Emu.LIZ, c2295811Emu.LIZIZ.getStart().intValue(), c2295811Emu.LIZIZ.getStart().intValue() + c2295811Emu.LIZ.length(), f, 0, (int) f2, 100, textArtist.LIZIZ);
            textArtist.LIZIZ.getFontMetricsInt(textArtist.LJJIJIL);
            textArtist.LIZIZ.LIZ = textArtist.LJJIJIL;
            intRef.element += c2295811Emu.LIZ.length();
            return;
        }
        String string = obj.toString();
        IntRange intRange = objectRef.element;
        if (intRange != null && intRange.contains(intRef.element)) {
            textArtist.LIZJ.set((TextPaint) textArtist.LIZIZ);
            CharacterStyle[] characterStyleArr = textArtist.LJIIIIZZ;
            if (characterStyleArr != null && (characterStyle = characterStyleArr[intRef2.element]) != null) {
                characterStyle.updateDrawState(textArtist.LIZJ);
            }
            canvas.drawText(string, f, f2, textArtist.LIZJ);
        } else {
            canvas.drawText(string, f, f2, textArtist.LIZIZ);
        }
        int length = intRef.element + string.length();
        intRef.element = length;
        IntRange intRange2 = objectRef.element;
        if (intRange2 != null) {
            iIntValue = intRange2.getEndInclusive().intValue();
        } else {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        }
        if (length <= iIntValue) {
            return;
        }
        intRef2.element++;
        int size = textArtist.LJIIIZ.size();
        int i2 = intRef2.element;
        if (size > i2) {
            t2 = textArtist.LJIIIZ.get(i2);
        } else {
            t2 = 0;
        }
        objectRef.element = t2;
    }
}
