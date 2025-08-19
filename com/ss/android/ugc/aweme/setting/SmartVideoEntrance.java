package com.ss.android.ugc.aweme.setting;

import X.C693170R0u;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("smart_video_entrance")
/* loaded from: classes9.dex */
public final class SmartVideoEntrance {
    public static final SmartVideoEntrance INSTANCE = new SmartVideoEntrance();

    @Group(isDefault = true, value = "仅有下一步")
    public static final int OLD_STYLE = 0;

    @Group("一键成片+下一步，下一步没有选模板入口")
    public static final int WITH_SMART_VIDEO = 1;

    @JvmStatic
    public static final boolean supportSmartVideo() {
        return !isOldStyle();
    }

    @JvmStatic
    public static final boolean isOldStyle() {
        if (ABManager.getInstance().getIntValue(true, "smart_video_entrance", 31744, 0) == 0 || !C693170R0u.LIZ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean withSmartVideo() {
        if (ABManager.getInstance().getIntValue(true, "smart_video_entrance", 31744, 0) == 1 && C693170R0u.LIZ()) {
            return true;
        }
        return false;
    }
}
