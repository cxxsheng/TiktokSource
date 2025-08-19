package com.bytedance.android.livesdk.model;

import X.C07FN;
import com.bytedance.android.live.core.setting.LIVE_LONG_PRESS_DISLIKE;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DislikeConfigUtils {
    static {
        new DislikeConfigUtils();
    }

    @JvmStatic
    public static final C07FN getConfig() {
        C07FN value = LIVE_LONG_PRESS_DISLIKE.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    @JvmStatic
    public static final boolean shouldShowGuide() {
        if (getConfig().LJI() != 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isFeedbackInMore() {
        int iLIZJ = getConfig().LIZJ();
        if (iLIZJ == 1 || iLIZJ == 2 || iLIZJ == 5 || iLIZJ == 6) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isHideShare() {
        int iLJI = getConfig().LJI();
        if (iLJI != 5 && iLJI != 6) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean isMoreDislikeItemsOut() {
        int iLJI = getConfig().LJI();
        if (iLJI != 2 && iLJI != 4 && iLJI != 6) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean isMoreDislikeItems() {
        Boolean boolLIZIZ;
        int iLJI = getConfig().LJI();
        if (iLJI == 1 || iLJI == 3 || iLJI == 5 || ((boolLIZIZ = getConfig().LIZIZ()) != null && boolLIZIZ.booleanValue())) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isFeedbackInLongPress(C07FN c07fn) {
        if (c07fn == null) {
            c07fn = getConfig();
        }
        int iLIZJ = c07fn.LIZJ();
        if (iLIZJ != 3 && iLIZJ != 4 && iLIZJ != 5 && iLIZJ != 6) {
            return false;
        }
        return true;
    }
}
