package com.ss.android.ugc.aweme.poi.fontscale;

import X.AnonymousClass0979;
import X.C785590Ul0;
import com.bytedance.ies.ugc.aweme.poi.toolkit.fontscale.AdapteBigFontsettings;
import com.bytedance.ies.ugc.aweme.tempo.api.ITempoLoadConfig;
import com.bytedance.ies.ugc.aweme.tempo.api.TempoConfig;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoLoadConfig implements ITempoLoadConfig {
    public static TempoLoadConfig LIZIZ() {
        return new TempoLoadConfig();
    }

    @Override // com.bytedance.ies.ugc.aweme.tempo.api.ITempoLoadConfig
    public final Float LIZ(TempoConfig tempoConfig) {
        C785590Ul0 c785590Ul0;
        List<String> listLIZIZ;
        Intrinsics.checkNotNullParameter(tempoConfig, "tempoConfig");
        if (AnonymousClass0979.LIZ() && (c785590Ul0 = (C785590Ul0) AdapteBigFontsettings.LIZ.getValue()) != null && (listLIZIZ = c785590Ul0.LIZIZ()) != null && CollectionsKt___CollectionsKt.contains(listLIZIZ, tempoConfig.LIZ)) {
            float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
            if (currentFontScale >= 1.15f) {
                return Float.valueOf(1.15f);
            }
            return Float.valueOf(currentFontScale);
        }
        return null;
    }
}
