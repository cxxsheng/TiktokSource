package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("douyin_pic_size_switch")
/* loaded from: classes.dex */
public final class PictureSizeSwitch {
    public static final PictureSizeSwitch INSTANCE = new PictureSizeSwitch();

    @Group("图片尺寸使用原有方案")
    public static final int OLD_MODE = 1;

    @Group(isDefault = true, value = "图片尺寸使用2X")
    public static final int SWITCH_MODE = 0;
    public static final boolean optABEnable;
    public static final boolean plan;

    @JvmStatic
    public static /* synthetic */ void getOptABEnable$annotations() {
    }

    @JvmStatic
    public static /* synthetic */ void getPlan$annotations() {
    }

    public final int getOLD_MODE() {
        return OLD_MODE;
    }

    public final int getSWITCH_MODE() {
        return SWITCH_MODE;
    }

    public final boolean isSwitchMode() {
        if (optABEnable) {
            return plan;
        }
        if (ABManager.getInstance().getIntValue(true, "douyin_pic_size_switch", 31744, 0) == SWITCH_MODE) {
            return true;
        }
        return false;
    }

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "douyin_pic_size_switch", 31744, 0) != SWITCH_MODE) {
            z = false;
        }
        plan = z;
        optABEnable = OtherProfileScrollOptExperiment.isOptOpened;
    }
}
