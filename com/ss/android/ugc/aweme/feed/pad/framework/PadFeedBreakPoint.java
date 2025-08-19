package com.ss.android.ugc.aweme.feed.pad.framework;

import X.C814790Vr0;
import X.C814800Vr1;
import X.C814810Vr2;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.math.MathKt__MathJVMKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PadFeedBreakPoint {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadFeedBreakPoint[] $VALUES;
    public static final C814800Vr1 Companion;
    public static final PadFeedBreakPoint POINT_0;
    public static final PadFeedBreakPoint POINT_1024;
    public static final PadFeedBreakPoint POINT_1366;
    public static final PadFeedBreakPoint POINT_375;
    public static final PadFeedBreakPoint POINT_480;
    public static final PadFeedBreakPoint POINT_600;
    public static final PadFeedBreakPoint POINT_704;
    public static final PadFeedBreakPoint POINT_800;
    public static final PadFeedBreakPoint POINT_960;
    public final C814790Vr0 content;
    public final float size;

    public static EnumEntries<PadFeedBreakPoint> getEntries() {
        return $ENTRIES;
    }

    public final C814790Vr0 getContent() {
        return this.content;
    }

    public final float getSize() {
        return this.size;
    }

    public static PadFeedBreakPoint[] values() {
        return (PadFeedBreakPoint[]) $VALUES.clone();
    }

    public final boolean isSmall() {
        if (compareTo(POINT_480) < 0) {
            return true;
        }
        return false;
    }

    static {
        float f = 12;
        float f2 = 11;
        C814810Vr2 c814810Vr2 = new C814810Vr2(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 12);
        VerticalScale verticalScale = VerticalScale.SMALL;
        PadFeedBreakPoint padFeedBreakPoint = new PadFeedBreakPoint("POINT_0", 0, 0.0f, new C814790Vr0(c814810Vr2, verticalScale));
        POINT_0 = padFeedBreakPoint;
        PadFeedBreakPoint padFeedBreakPoint2 = new PadFeedBreakPoint("POINT_375", 1, 375.0f, new C814790Vr0(new C814810Vr2(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 12), verticalScale));
        POINT_375 = padFeedBreakPoint2;
        PadFeedBreakPoint padFeedBreakPoint3 = new PadFeedBreakPoint("POINT_480", 2, 480.0f, new C814790Vr0(new C814810Vr2(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 12), verticalScale));
        POINT_480 = padFeedBreakPoint3;
        PadFeedBreakPoint padFeedBreakPoint4 = new PadFeedBreakPoint("POINT_600", 3, 600.0f, new C814790Vr0(new C814810Vr2(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 12), verticalScale));
        POINT_600 = padFeedBreakPoint4;
        C814810Vr2 c814810Vr22 = new C814810Vr2(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 12);
        VerticalScale verticalScale2 = VerticalScale.NORMAL;
        PadFeedBreakPoint padFeedBreakPoint5 = new PadFeedBreakPoint("POINT_704", 4, 704.0f, new C814790Vr0(c814810Vr22, verticalScale2));
        POINT_704 = padFeedBreakPoint5;
        PadFeedBreakPoint padFeedBreakPoint6 = new PadFeedBreakPoint("POINT_800", 5, 800.0f, new C814790Vr0(new C814810Vr2(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 12), verticalScale2));
        POINT_800 = padFeedBreakPoint6;
        float f3 = 16;
        PadFeedBreakPoint padFeedBreakPoint7 = new PadFeedBreakPoint("POINT_960", 6, 960.0f, new C814790Vr0(new C814810Vr2(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 16), verticalScale2));
        POINT_960 = padFeedBreakPoint7;
        PadFeedBreakPoint padFeedBreakPoint8 = new PadFeedBreakPoint("POINT_1024", 7, 1024.0f, new C814790Vr0(new C814810Vr2(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 16), VerticalScale.LARGE));
        POINT_1024 = padFeedBreakPoint8;
        PadFeedBreakPoint padFeedBreakPoint9 = new PadFeedBreakPoint("POINT_1366", 8, 1366.0f, new C814790Vr0(new C814810Vr2(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 16), VerticalScale.HUGE));
        POINT_1366 = padFeedBreakPoint9;
        PadFeedBreakPoint[] padFeedBreakPointArr = {padFeedBreakPoint, padFeedBreakPoint2, padFeedBreakPoint3, padFeedBreakPoint4, padFeedBreakPoint5, padFeedBreakPoint6, padFeedBreakPoint7, padFeedBreakPoint8, padFeedBreakPoint9};
        $VALUES = padFeedBreakPointArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padFeedBreakPointArr);
        Companion = new C814800Vr1();
    }

    public static PadFeedBreakPoint valueOf(String str) {
        return (PadFeedBreakPoint) Enum.valueOf(PadFeedBreakPoint.class, str);
    }

    public PadFeedBreakPoint(String str, int i, float f, C814790Vr0 c814790Vr0) {
        this.size = f;
        this.content = c814790Vr0;
    }
}
