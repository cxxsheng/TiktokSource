package com.ss.android.ugc.aweme.refactor.douyin.share.impl;

import com.ss.android.ugc.aweme.experiment.SharePanelAdaptBigFontOpt2;
import com.ss.android.ugc.aweme.experiment.SharePanelBigFontEnable;
import com.ss.android.ugc.aweme.experiment.SharePanelElderModeSupervision;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareVideoSupportMarkTimeExp;
import com.ss.android.ugc.aweme.share.service.IShareBigFontService;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes38.dex */
public final class ShareBigFontImpl implements IShareBigFontService {
    public static volatile ShareBigFontImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(857));

    public static ShareBigFontImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ShareBigFontImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ShareBigFontImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static float LIZJ() {
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            return fontMode.getFontScale();
        }
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareBigFontService
    public final boolean enableElderMode() {
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ == null || !iLargeFontModeServiceLIZ.isElderModeEnable() || !((Boolean) SharePanelElderModeSupervision.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareBigFontService
    public final boolean LIZ() {
        if (enableElderMode() || IMShareVideoSupportMarkTimeExp.LIZ() || ((Boolean) this.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return ((Boolean) SharePanelAdaptBigFontOpt2.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareBigFontService
    public final boolean enable() {
        if (((Boolean) this.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (enableElderMode() || ((Boolean) SharePanelAdaptBigFontOpt2.LIZ.getValue()).booleanValue()) {
            return true;
        }
        if (LIZJ() <= 1.0f) {
            return false;
        }
        return ((Boolean) SharePanelBigFontEnable.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareBigFontService
    public final float getBigFontScale() {
        if (LIZJ() > 1.15f) {
            if (LIZ()) {
                return 1.15f;
            }
            return 1.3f;
        }
        if (LIZJ() > 1.0f) {
            return 1.15f;
        }
        return 1.0f;
    }
}
