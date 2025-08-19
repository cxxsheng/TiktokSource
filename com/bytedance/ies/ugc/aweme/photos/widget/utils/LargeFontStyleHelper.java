package com.bytedance.ies.ugc.aweme.photos.widget.utils;

import X.C1071420dsX;
import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.ab.AlbumDetailFontSizeChangeAB;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class LargeFontStyleHelper {
    public static final Lazy LIZ;
    public static final FontModeType LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FontModeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FontModeType[] $VALUES;
        public static final FontModeType BIG;
        public static final FontModeType MID;
        public static final FontModeType STD;

        public static EnumEntries<FontModeType> getEntries() {
            return $ENTRIES;
        }

        public static FontModeType[] values() {
            return (FontModeType[]) $VALUES.clone();
        }

        static {
            FontModeType fontModeType = new FontModeType("STD", 0);
            STD = fontModeType;
            FontModeType fontModeType2 = new FontModeType("MID", 1);
            MID = fontModeType2;
            FontModeType fontModeType3 = new FontModeType("BIG", 2);
            BIG = fontModeType3;
            FontModeType[] fontModeTypeArr = {fontModeType, fontModeType2, fontModeType3};
            $VALUES = fontModeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fontModeTypeArr);
        }

        public static FontModeType valueOf(String str) {
            return (FontModeType) Enum.valueOf(FontModeType.class, str);
        }

        public FontModeType(String str, int i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    static {
        /*
            com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper r0 = new com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper
            r0 = 35
            kotlin.jvm.internal.AFLambdaS322S0000000_24 r0 = kotlin.jvm.internal.AFLambdaS322S0000000_24.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS322S0000000_24 r0 = (kotlin.jvm.internal.AFLambdaS322S0000000_24) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper.LIZ = r0
            java.lang.Object r0 = r0.getValue()
            com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = (com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService) r0
            if (r0 == 0) goto L34
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = r0.getFontMode()
            if (r0 == 0) goto L34
            int[] r1 = X.C1071420dsX.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L31
            r0 = 2
            if (r1 != r0) goto L34
            com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper$FontModeType r0 = com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper.FontModeType.MID
        L2e:
            com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper.LIZIZ = r0
            return
        L31:
            com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper$FontModeType r0 = com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper.FontModeType.BIG
            goto L2e
        L34:
            com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper$FontModeType r0 = com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper.FontModeType.STD
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper.<clinit>():void");
    }

    /* loaded from: classes12.dex */
    public static final class Attr {
        public static final /* synthetic */ int LIZ = 0;

        public static Integer LJJIFFI(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return (Integer) LargeFontStyleHelper.LIZJ(null, AFLambdaS297S0000000_1.get$arr$(79));
        }

        public static int LJJIII(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(-2, AFLambdaS297S0000000_1.get$arr$(81))).intValue();
        }

        public static int LJJIIJ(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(0, AFLambdaS297S0000000_1.get$arr$(82))).intValue();
        }

        public static int LIZ(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), AFLambdaS297S0000000_1.get$arr$(58))).intValue();
        }

        public static int LIZJ(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), AFLambdaS297S0000000_1.get$arr$(60))).intValue();
        }

        public static int LJIILLIIL(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), AFLambdaS297S0000000_1.get$arr$(73))).intValue();
        }

        public static int LJIIZILJ(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), AFLambdaS297S0000000_1.get$arr$(74))).intValue();
        }

        public static int LJIJ(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 19, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), AFLambdaS297S0000000_1.get$arr$(75))).intValue();
        }

        public static int LJIJI(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), AFLambdaS297S0000000_1.get$arr$(76))).intValue();
        }

        public static int LJIJJ(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), AFLambdaS297S0000000_1.get$arr$(77))).intValue();
        }

        public static int LJJII(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), AFLambdaS297S0000000_1.get$arr$(80))).intValue();
        }

        public static int LJJIIZ(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0), AFLambdaS297S0000000_1.get$arr$(84))).intValue();
        }

        public static int LJJIIZI(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), AFLambdaS297S0000000_1.get$arr$(85))).intValue();
        }

        public static int LJJIJIIJIL(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), AFLambdaS297S0000000_1.get$arr$(88))).intValue();
        }

        public static int LIZIZ(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(59))).intValue();
        }

        public static int LIZLLL(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(61))).intValue();
        }

        public static int LJ(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(62))).intValue();
        }

        public static int LJFF(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))))).intValue();
        }

        public static int LJI(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(63))).intValue();
        }

        public static int LJII(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(64))).intValue();
        }

        public static int LJIIIIZZ(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(65))).intValue();
        }

        public static int LJIIIZ(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            float f = 48;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 54, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(66))).intValue();
        }

        public static int LJIIJ(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(67))).intValue();
        }

        public static int LJIIJJI(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(68))).intValue();
        }

        public static int LJIIL(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(69))).intValue();
        }

        public static int LJIILIIL(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(70))).intValue();
        }

        public static int LJIILJJIL(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(71))).intValue();
        }

        public static int LJIILL(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(72))).intValue();
        }

        public static int LJIJJLI(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(78))).intValue();
        }

        public static int LJIL(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))))).intValue();
        }

        public static int LJJ(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            float f = 6;
            return ((Number) LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))))).intValue();
        }

        public static int LJJI(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            float f = 20;
            return ((Number) LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))))).intValue();
        }

        public static int LJJIIJZLJL(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(83))).intValue();
        }

        public static int LJJIJ(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 70, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(86))).intValue();
        }

        public static int LJJIJIIJI(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(87))).intValue();
        }

        public static int LJJIJIL(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(89))).intValue();
        }

        public static int LJJIJL(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(90))).intValue();
        }

        public static int LJJIJLIJ(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(91))).intValue();
        }

        public static int LJJIL(Context context) {
            Intrinsics.checkNotNullParameter(context, "<this>");
            Lazy lazy = LargeFontStyleHelper.LIZ;
            return ((Number) LargeFontStyleHelper.LIZJ(LargeFontStyleHelper.LIZIZ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), AFLambdaS297S0000000_1.get$arr$(92))).intValue();
        }
    }

    public static Object LIZ(Object obj, Object obj2) {
        if (C1071420dsX.LIZIZ[LIZIZ.ordinal()] != 1) {
            return obj2;
        }
        return obj;
    }

    public static Object LIZJ(Object obj, Function0 function0) {
        if (!AlbumDetailFontSizeChangeAB.LIZ()) {
            return obj;
        }
        return function0.invoke();
    }

    public static Object LIZIZ(Object obj, Object obj2, Object obj3) {
        int i = C1071420dsX.LIZIZ[LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return obj3;
                }
                throw new NoWhenBranchMatchedException();
            }
            return obj2;
        }
        return obj;
    }
}
