package com.bytedance.android.livesdk.utils.ab;

import X.C06EW;
import X.C1662206Wb;
import com.bytedance.android.livesdk.config.LIVE_LINK_GUEST_CLEAN_SCREEN_OPTIMIZE;
import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes34.dex */
public class CleanScreenABUtils {
    public static final Integer LIZ = new SSettingKey<Integer>() { // from class: X.06Wa
    }.getValue();
    public static final Integer LIZIZ = new SSettingKey<Integer>() { // from class: X.04VA
    }.getValue();

    public static void onSlideTipHide() {
    }

    public static int LIZJ() {
        return LIZ.intValue();
    }

    public static int LIZLLL() {
        return LIZIZ.intValue();
    }

    public static boolean LIZ() {
        return C06EW.LIZ.getValue().booleanValue();
    }

    public static boolean LIZIZ() {
        if (LIZLLL() != 0) {
            return true;
        }
        return false;
    }

    public static boolean canShowClearGuide() {
        if (LIZLLL() == 1 || LIZLLL() == 4) {
            return true;
        }
        return false;
    }

    public static boolean enableIntroduceCard() {
        return new SSettingKey<Boolean>() { // from class: X.06Wh
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue();
    }

    public static boolean enableToolbarIcon() {
        return new SSettingKey<Boolean>() { // from class: X.06Wj
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue();
    }

    public static boolean enterWithOriginMode() {
        if (!LIZIZ() && LIZJ() == 0) {
            return true;
        }
        return false;
    }

    public static boolean enterWithPureMode() {
        if (LIZJ() == 1 || LIZIZ()) {
            return true;
        }
        return false;
    }

    public static int getExitFrequencyConfigTimes() {
        return C1662206Wb.LIZ.getValue().LIZIZ();
    }

    public static boolean getExitFrequencyConfigType() {
        return C1662206Wb.LIZ.getValue().LIZJ();
    }

    public static boolean isNeedExitFrequencyConfig() {
        return C1662206Wb.LIZ.getValue().LIZ();
    }

    public static boolean useNewReset() {
        return new SSettingKey<Boolean>() { // from class: X.06Wl
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue();
    }

    public static boolean canHideMoreInMuitlCase() {
        if (LIZLLL() == 1 || LIZLLL() == 2 || LIZLLL() == 3 || LIZLLL() == 4) {
            return true;
        }
        return false;
    }

    public static boolean canZoom() {
        if (new SSettingKey<Boolean>() { // from class: X.06Wk
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            if (LIZLLL() == 2 || LIZLLL() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean enableClearModeCheck() {
        if ((LIZJ() == 1 || LIZJ() == 2) && !LIZIZ()) {
            return true;
        }
        return false;
    }

    public static boolean enableExitBtnV2() {
        if (LIZLLL() != 3 && LIZLLL() != 4) {
            return false;
        }
        return true;
    }

    public static boolean enableFlingExit() {
        if (new SSettingKey<Boolean>() { // from class: X.06Wg
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && LIZIZ()) {
            return true;
        }
        return false;
    }

    public static boolean enableOptimize() {
        if (!LIZIZ() && !enterWithSimpleMode() && !enterWithPureMode()) {
            return false;
        }
        return true;
    }

    public static boolean enterWithSimpleMode() {
        if (!LIZIZ()) {
            if (LIZJ() == 2 || LIZJ() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int getEnterClearMode() {
        if (enterWithPureMode()) {
            return 2;
        }
        if (enterWithOriginMode()) {
            return 1;
        }
        return 3;
    }

    public static boolean enableNewClear(Boolean bool) {
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        return !bool.booleanValue();
    }

    public static boolean enableCleanScreen(Boolean bool) {
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        if (!LIZIZ() && LIZJ() == 4 && !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public static boolean enableLinkGuestOptimize(Boolean bool) {
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        if (enableOptimize(bool) && LIVE_LINK_GUEST_CLEAN_SCREEN_OPTIMIZE.INSTANCE.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public static boolean enableOptimize(Boolean bool) {
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        if (!LIZIZ()) {
            if ((enterWithSimpleMode() || enterWithPureMode()) && !bool.booleanValue()) {
                return true;
            }
            return false;
        }
        return true;
    }
}
