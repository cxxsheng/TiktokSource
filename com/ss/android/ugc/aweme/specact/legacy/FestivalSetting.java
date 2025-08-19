package com.ss.android.ugc.aweme.specact.legacy;

import com.bytedance.ies.NullValueException;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.specact.pendant.manager.FeedPendantSettingsHolder;

/* loaded from: classes22.dex */
public final class FestivalSetting implements IFestivalSetting {
    public static volatile FestivalSetting LIZ;

    public static FestivalSetting LIZIZ() {
        if (LIZ == null) {
            synchronized (FestivalSetting.class) {
                if (LIZ == null) {
                    LIZ = new FestivalSetting();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.legacy.IFestivalSetting
    public final UgAwemeActivitySetting LIZ() throws NullValueException {
        UgAwemeActivitySetting ugAwemeActivitySettingLIZ = FeedPendantSettingsHolder.LIZ();
        if (ugAwemeActivitySettingLIZ != null) {
            return ugAwemeActivitySettingLIZ;
        }
        throw new NullValueException();
    }
}
