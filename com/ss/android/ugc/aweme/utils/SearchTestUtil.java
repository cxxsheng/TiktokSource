package com.ss.android.ugc.aweme.utils;

import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public final class SearchTestUtil {
    public static final Companion Companion = new Companion();
    public static boolean isEnable = true;

    @JvmStatic
    public static final int changeFont(int i) {
        return Companion.changeFont(i);
    }

    @JvmStatic
    public static final int changeTheme(int i) {
        return Companion.changeTheme(i);
    }

    @JvmStatic
    public static final int disableAutoPlay() {
        return Companion.disableAutoPlay();
    }

    @JvmStatic
    public static final boolean isAutoPlayEnable() {
        return Companion.isAutoPlayEnable();
    }

    public static final class Companion {
        @JvmStatic
        public final boolean isAutoPlayEnable() {
            return true;
        }

        @JvmStatic
        public final int disableAutoPlay() {
            SearchTestUtil.isEnable = false;
            return 1;
        }

        @JvmStatic
        public final int changeTheme(int i) {
            Function0 function0 = (Function0) MapsKt__MapsKt.mapOf(TuplesKt.to(0, AFLambdaS318S0000000_20.get$arr$(670)), TuplesKt.to(1, AFLambdaS318S0000000_20.get$arr$(671))).get(Integer.valueOf(i));
            if (function0 != null) {
                function0.invoke();
            }
            return 1;
        }

        @JvmStatic
        public final int changeFont(int i) {
            ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
            FontMode fontMode = (FontMode) MapsKt__MapsKt.mapOf(TuplesKt.to(0, FontMode.FollowSystem), TuplesKt.to(1, FontMode.LargeFont115), TuplesKt.to(2, FontMode.LargeFont130)).get(Integer.valueOf(i));
            if (fontMode != null) {
                iLargeFontModeServiceLIZ.setFontMode(fontMode);
            }
            return 1;
        }
    }
}
