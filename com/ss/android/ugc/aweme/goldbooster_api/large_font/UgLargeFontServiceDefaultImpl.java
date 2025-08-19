package com.ss.android.ugc.aweme.goldbooster_api.large_font;

import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes12.dex */
public final class UgLargeFontServiceDefaultImpl implements IUgLargeFontService {
    public static volatile UgLargeFontServiceDefaultImpl LIZIZ;

    public static UgLargeFontServiceDefaultImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (UgLargeFontServiceDefaultImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new UgLargeFontServiceDefaultImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService
    public final float fontScale() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService
    public final boolean largeFontEnable() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService
    public final float pendantScale() {
        return 1.0f;
    }

    public static IUgLargeFontService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUgLargeFontService.class, false);
        if (serviceFromMap != null) {
            return (IUgLargeFontService) serviceFromMap;
        }
        return LIZIZ();
    }
}
