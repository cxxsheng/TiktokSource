package com.ss.android.ugc.aweme.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DisplayUtil {
    public static ScreenType LIZ = ScreenType.UNKNOWN;
    public static volatile Point[] LIZIZ = new Point[2];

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

    public static int LIZ(Context context) {
        Resources resources;
        DisplayMetrics displayMetrics;
        if (context != null && (resources = context.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return displayMetrics.heightPixels;
        }
        return 0;
    }

    public static int LIZIZ(Context context) {
        if (context != null) {
            char c = 1;
            if (context.getResources().getConfiguration().orientation == 1) {
                c = 0;
            }
            if (LIZIZ[c] == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (windowManager == null) {
                    return LIZ(context);
                }
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                LIZIZ[c] = point;
            }
            Point point2 = LIZIZ[c];
            Intrinsics.checkNotNull(point2);
            return point2.y;
        }
        return LIZ(context);
    }

    public static int LIZJ(Context context) {
        DisplayMetrics displayMetrics;
        if (context != null) {
            char c = 1;
            if (context.getResources().getConfiguration().orientation == 1) {
                c = 0;
            }
            if (LIZIZ[c] == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (windowManager == null) {
                    Resources resources = context.getResources();
                    if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
                        return 0;
                    }
                    return displayMetrics.widthPixels;
                }
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                LIZIZ[c] = point;
            }
            Point point2 = LIZIZ[c];
            Intrinsics.checkNotNull(point2);
            return point2.x;
        }
        return LIZ(context);
    }
}
