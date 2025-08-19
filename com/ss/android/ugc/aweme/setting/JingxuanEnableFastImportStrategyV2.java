package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("jingxuan_enable_fast_import_v2")
/* loaded from: classes.dex */
public final class JingxuanEnableFastImportStrategyV2 {

    @Group(isDefault = true, value = "关闭")
    public static final int DISABLE = 0;
    public static final JingxuanEnableFastImportStrategyV2 INSTANCE = new JingxuanEnableFastImportStrategyV2();

    public final int getDISABLE() {
        return DISABLE;
    }

    @JvmStatic
    public static final boolean isEnable() {
        if (ABManager.getInstance().getIntValue(true, "jingxuan_enable_fast_import_v2", 31744, 0) > 0) {
            return true;
        }
        return false;
    }

    public final boolean isEnableUnconventionalEncode() {
        if ((ABManager.getInstance().getIntValue(true, "jingxuan_enable_fast_import_v2", 31744, 0) & 2) > 0) {
            return true;
        }
        return false;
    }

    public final boolean isEnableUnconventionalFps() {
        if ((ABManager.getInstance().getIntValue(true, "jingxuan_enable_fast_import_v2", 31744, 0) & 8) > 0) {
            return true;
        }
        return false;
    }

    public final boolean isEnableUnconventionalResolution() {
        if ((ABManager.getInstance().getIntValue(true, "jingxuan_enable_fast_import_v2", 31744, 0) & 4) > 0) {
            return true;
        }
        return false;
    }
}
