package com.bytedance.android.livesdk.utils.landscape;

import X.C279650Aqu;
import com.bytedance.android.live.core.setting.SettingKey;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* loaded from: classes52.dex */
public final class LiveLandscapeSlideConfig {
    public static final LiveLandscapeSlideConfig LIZ = new LiveLandscapeSlideConfig();
    public static final C279650Aqu LIZIZ = new SettingKey<C279650Aqu>() { // from class: X.0Aqv
        {
            new C279650Aqu();
            new C279650Aqu();
        }
    }.getValue();

    @JvmStatic
    public static final List<String> getSupportEntrances() {
        return LIZIZ.LJ();
    }

    @JvmStatic
    public static final boolean optDuplicate() {
        return LIZIZ.LIZ();
    }

    @JvmStatic
    public static final boolean isSettingExtEnable() {
        if (LIZIZ.LIZLLL() != 0) {
            return true;
        }
        return false;
    }
}
