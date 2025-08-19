package com.tt.miniapp.util;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.largemode.BdpLargeModeService;
import com.bytedance.dux.tools.DuxUnitExtensionKt;

/* loaded from: classes4.dex */
public final class LargeFontModeUtil {
    public static final LargeFontModeUtil INSTANCE = new LargeFontModeUtil();

    private final boolean matchBigMode(float f) {
        return 1.25f <= f && f <= 1.35f;
    }

    private final boolean matchMiddleMode(float f) {
        return 1.1f <= f && f <= 1.2f;
    }

    public final float getMiddleRatio() {
        float fontScale = ((BdpLargeModeService) BdpManager.getInst().getService(BdpLargeModeService.class)).getFontScale();
        if (matchMiddleMode(fontScale) || matchBigMode(fontScale)) {
            return 1.15f;
        }
        return 1.0f;
    }

    public final int getMiddlePx(float f) {
        float fDp2px;
        float fontScale = ((BdpLargeModeService) BdpManager.getInst().getService(BdpLargeModeService.class)).getFontScale();
        if (matchMiddleMode(fontScale) || matchBigMode(fontScale)) {
            fDp2px = DuxUnitExtensionKt.dp2px(f * 1.15f);
        } else {
            fDp2px = DuxUnitExtensionKt.dp2px(f);
        }
        return (int) fDp2px;
    }

    public final float getMiddlePxFloat(float f) {
        float fontScale = ((BdpLargeModeService) BdpManager.getInst().getService(BdpLargeModeService.class)).getFontScale();
        if (matchMiddleMode(fontScale)) {
            return DuxUnitExtensionKt.dp2px(f * 1.15f);
        }
        if (matchBigMode(fontScale)) {
            return DuxUnitExtensionKt.dp2px(f * 1.15f);
        }
        return DuxUnitExtensionKt.dp2px(f);
    }
}
