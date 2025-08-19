package com.bytedance.ies.ugc.aweme.cube;

import X.C1526580pif;
import X.C1527070pjS;
import X.C1GFB;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ExtensionFunctionKt {
    public static final C1526580pif LIZ(CubeConfig cubeConfig, String sessionId) {
        Intrinsics.checkNotNullParameter(cubeConfig, "<this>");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C1GFB.LIZ.getClass();
        Float fLJFF = C1GFB.LJFF(cubeConfig);
        C1526580pif c1526580pif = new C1526580pif();
        c1526580pif.LJIJJ = sessionId;
        c1526580pif.LJIILL = cubeConfig.getLynxInitConfig().getEnableSyncFlush();
        c1526580pif.LJIJJLI = Boolean.TRUE;
        if (fLJFF != null) {
            c1526580pif.LJIIJJI = fLJFF;
        } else if (Intrinsics.areEqual(cubeConfig.getLynxInitConfig().getFontScaleEnable(), Boolean.FALSE)) {
            c1526580pif.LJIIJJI = Float.valueOf(1.0f);
        } else {
            Float fontScale = cubeConfig.getLynxInitConfig().getFontScale();
            if (fontScale == null) {
                fontScale = Float.valueOf(LargeFontModeService.LIZ().getCurrentFontScale());
            }
            c1526580pif.LJIIJJI = fontScale;
        }
        C1527070pjS c1527070pjS = new C1527070pjS();
        c1527070pjS.LIZ = Boolean.valueOf(cubeConfig.getLynxInitConfig().getPresetSafePoint());
        c1527070pjS.LIZIZ = Integer.valueOf(cubeConfig.getLynxInitConfig().getThreadStrategy());
        c1526580pif.LIZ = c1527070pjS;
        c1526580pif.LJIIJ = Integer.valueOf(cubeConfig.getLynxInitConfig().widthSpec());
        c1526580pif.LJIIIZ = Integer.valueOf(cubeConfig.getLynxInitConfig().heightSpec());
        c1526580pif.LJJIIJ = cubeConfig.getLynxInitConfig().getEnableVsyncAlignedMessageLoop();
        c1526580pif.LJIJ = new ALambdaS934S0100000_50(cubeConfig, 93);
        String groupName = cubeConfig.getLynxInitConfig().getGroupName();
        if (groupName != null) {
            c1526580pif.LIZJ(groupName, cubeConfig.getLynxInitConfig().getShareGroup(), cubeConfig.getLynxInitConfig().getEnableCanvas(), cubeConfig.getLynxInitConfig().getJsPaths(), cubeConfig.getLynxInitConfig().getEnableDynamicV8(), cubeConfig.getLynxInitConfig().getEnableCanvasOptimize(), Boolean.valueOf(cubeConfig.getLynxInitConfig().getEnableJsGroupThread()));
        }
        return c1526580pif;
    }
}
