package com.ss.android.ugc.aweme.search.common.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.DisplayMetrics;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes13.dex */
public final class DisplayUtils {
    public static ScreenType LIZ = ScreenType.UNKNOWN;
    public static volatile Point[] LIZIZ = new Point[2];
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(864));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ScreenType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScreenType[] $VALUES;
        public static final ScreenType FULL_SCREEN;
        public static final ScreenType NORMAL_SCREEN;
        public static final ScreenType UNKNOWN;

        public static EnumEntries<ScreenType> getEntries() {
            return $ENTRIES;
        }

        public static ScreenType[] values() {
            return (ScreenType[]) $VALUES.clone();
        }

        static {
            ScreenType screenType = new ScreenType("FULL_SCREEN", 0);
            FULL_SCREEN = screenType;
            ScreenType screenType2 = new ScreenType("NORMAL_SCREEN", 1);
            NORMAL_SCREEN = screenType2;
            ScreenType screenType3 = new ScreenType("UNKNOWN", 2);
            UNKNOWN = screenType3;
            ScreenType[] screenTypeArr = {screenType, screenType2, screenType3};
            $VALUES = screenTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(screenTypeArr);
        }

        public static ScreenType valueOf(String str) {
            return (ScreenType) Enum.valueOf(ScreenType.class, str);
        }

        public ScreenType(String str, int i) {
        }
    }

    public static int LIZIZ(Context context) {
        Resources resources;
        DisplayMetrics displayMetrics;
        if (context != null && (resources = context.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return displayMetrics.heightPixels;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.LIZIZ[r6] != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        r0 = (android.view.WindowManager) r7.getSystemService("window");
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if (r0 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return LIZIZ(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006d, code lost:
    
        if (com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.LIZ == com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.ScreenType.FULL_SCREEN) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0076, code lost:
    
        r0 = r0.getDefaultDisplay();
        r1 = new android.graphics.Point();
        r0.getRealSize(r1);
        com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.LIZIZ[r6] = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
    
        r0 = com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.LIZIZ[r6];
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
    
        return r0.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0094, code lost:
    
        return LIZIZ(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0099, code lost:
    
        return LIZIZ(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000e, code lost:
    
        if (com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.LIZ == com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.ScreenType.FULL_SCREEN) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0010, code lost:
    
        if (r7 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (r7.getResources().getConfiguration().orientation == 1) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        r6 = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(android.content.Context r7) {
        /*
            com.ss.android.ugc.aweme.search.common.utils.DisplayUtils$ScreenType r0 = com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.LIZ
            com.ss.android.ugc.aweme.search.common.utils.DisplayUtils$ScreenType r5 = com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.ScreenType.UNKNOWN
            java.lang.String r4 = "window"
            r6 = 0
            r3 = 1
            if (r0 == r5) goto L32
            com.ss.android.ugc.aweme.search.common.utils.DisplayUtils$ScreenType r1 = com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.LIZ
            com.ss.android.ugc.aweme.search.common.utils.DisplayUtils$ScreenType r0 = com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.ScreenType.FULL_SCREEN
            if (r1 != r0) goto L95
        L10:
            if (r7 == 0) goto L90
            android.content.res.Resources r0 = r7.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.orientation
            if (r0 == r3) goto L1f
            r6 = 1
        L1f:
            android.graphics.Point[] r0 = com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.LIZIZ
            r0 = r0[r6]
            if (r0 != 0) goto L86
            java.lang.Object r0 = r7.getSystemService(r4)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            if (r0 != 0) goto L76
            int r0 = LIZIZ(r7)
            return r0
        L32:
            if (r7 == 0) goto L61
            java.lang.Object r1 = r7.getSystemService(r4)
            java.lang.String r0 = "null cannot be cast to non-null type android.view.WindowManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.view.WindowManager r1 = (android.view.WindowManager) r1
            if (r1 == 0) goto L61
            android.view.Display r1 = r1.getDefaultDisplay()
            android.graphics.Point r0 = new android.graphics.Point
            r0.<init>()
            r1.getRealSize(r0)
            int r2 = r0.x
            int r1 = r0.y
            if (r2 >= r1) goto L73
            float r0 = (float) r2
            float r1 = (float) r1
        L55:
            float r1 = r1 / r0
            r0 = 1073490166(0x3ffc28f6, float:1.97)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L70
            com.ss.android.ugc.aweme.search.common.utils.DisplayUtils$ScreenType r0 = com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.ScreenType.FULL_SCREEN
        L5f:
            com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.LIZ = r0
        L61:
            com.ss.android.ugc.aweme.search.common.utils.DisplayUtils$ScreenType r0 = com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.LIZ
            if (r0 != r5) goto L69
            com.ss.android.ugc.aweme.search.common.utils.DisplayUtils$ScreenType r0 = com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.ScreenType.NORMAL_SCREEN
            com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.LIZ = r0
        L69:
            com.ss.android.ugc.aweme.search.common.utils.DisplayUtils$ScreenType r1 = com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.LIZ
            com.ss.android.ugc.aweme.search.common.utils.DisplayUtils$ScreenType r0 = com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.ScreenType.FULL_SCREEN
            if (r1 != r0) goto L95
            goto L10
        L70:
            com.ss.android.ugc.aweme.search.common.utils.DisplayUtils$ScreenType r0 = com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.ScreenType.NORMAL_SCREEN
            goto L5f
        L73:
            float r0 = (float) r1
            float r1 = (float) r2
            goto L55
        L76:
            android.view.Display r0 = r0.getDefaultDisplay()
            android.graphics.Point r1 = new android.graphics.Point
            r1.<init>()
            r0.getRealSize(r1)
            android.graphics.Point[] r0 = com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.LIZIZ
            r0[r6] = r1
        L86:
            android.graphics.Point[] r0 = com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.LIZIZ
            r0 = r0[r6]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.y
            return r0
        L90:
            int r0 = LIZIZ(r7)
            return r0
        L95:
            int r0 = LIZIZ(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.utils.DisplayUtils.LIZ(android.content.Context):int");
    }
}
