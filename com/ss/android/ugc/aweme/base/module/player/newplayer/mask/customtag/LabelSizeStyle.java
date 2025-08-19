package com.ss.android.ugc.aweme.base.module.player.newplayer.mask.customtag;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.math.MathKt__MathJVMKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class LabelSizeStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LabelSizeStyle[] $VALUES;
    public static final LabelSizeStyle LARGE;
    public static final LabelSizeStyle MIDDLE;
    public static final LabelSizeStyle SMALL;
    public final int height;
    public final int horizontalPadding;
    public final float textSize;
    public final int verticalPadding;

    public static EnumEntries<LabelSizeStyle> getEntries() {
        return $ENTRIES;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getHorizontalPadding() {
        return this.horizontalPadding;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final int getVerticalPadding() {
        return this.verticalPadding;
    }

    public static LabelSizeStyle[] values() {
        return (LabelSizeStyle[]) $VALUES.clone();
    }

    static {
        float f = 3;
        float f2 = 0;
        LabelSizeStyle labelSizeStyle = new LabelSizeStyle(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 10.0f, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), "SMALL");
        SMALL = labelSizeStyle;
        LabelSizeStyle labelSizeStyle2 = new LabelSizeStyle(1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 10.0f, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), "MIDDLE");
        MIDDLE = labelSizeStyle2;
        LabelSizeStyle labelSizeStyle3 = new LabelSizeStyle(2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 12.0f, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), "LARGE");
        LARGE = labelSizeStyle3;
        LabelSizeStyle[] labelSizeStyleArr = {labelSizeStyle, labelSizeStyle2, labelSizeStyle3};
        $VALUES = labelSizeStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(labelSizeStyleArr);
    }

    public static LabelSizeStyle valueOf(String str) {
        return (LabelSizeStyle) Enum.valueOf(LabelSizeStyle.class, str);
    }

    public LabelSizeStyle(int i, int i2, float f, int i3, int i4, String str) {
        this.height = i2;
        this.textSize = f;
        this.horizontalPadding = i3;
        this.verticalPadding = i4;
    }
}
