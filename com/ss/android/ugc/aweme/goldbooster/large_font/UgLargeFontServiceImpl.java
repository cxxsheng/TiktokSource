package com.ss.android.ugc.aweme.goldbooster.large_font;

import X.C08WV;
import X.C21620319cc;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes45.dex */
public final class UgLargeFontServiceImpl implements IUgLargeFontService {
    @Override // com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService
    public boolean largeFontEnable() {
        Lazy lazy = UgLargeFontExperiment.LIZ;
        return ((Boolean) UgLargeFontExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService
    public float fontScale() {
        if (largeFontEnable()) {
            return C21620319cc.LIZIZ.LIZIZ().getValue();
        }
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService
    public float pendantScale() {
        FeedFontMode feedFontMode;
        if (largeFontEnable()) {
            int i = C08WV.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                feedFontMode = FeedFontMode.SCALE_115;
            } else {
                feedFontMode = FeedFontMode.SCALE_100;
            }
            return feedFontMode.getValue();
        }
        return 1.0f;
    }
}
