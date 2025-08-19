package com.ss.android.ugc.aweme.commercialize.service;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.ab.AdComponentFontScaleExp;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;

/* loaded from: classes35.dex */
public final class AdLargeFontServiceImpl implements IAdLargeFontService {
    public static volatile AdLargeFontServiceImpl LIZ;

    public static AdLargeFontServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (AdLargeFontServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdLargeFontServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAdLargeFontService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdLargeFontService.class, false);
        if (serviceFromMap != null) {
            return (IAdLargeFontService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdLargeFontService
    public final float LIZ() {
        float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
        if (currentFontScale >= 1.3f) {
            return 1.3f;
        }
        if (currentFontScale >= 1.15f) {
            return 1.15f;
        }
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdLargeFontService
    public final float getCurrentFontScale() {
        if (LargeFontModeService.LIZ().getCurrentFontScale() >= 1.15f) {
            return 1.15f;
        }
        return ((Number) AdComponentFontScaleExp.LIZ.getValue()).floatValue();
    }
}
