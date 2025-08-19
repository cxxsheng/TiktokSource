package com.ss.android.ugc.aweme.minigame_api.merge.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.internal.Intrinsics;

@NoCache
@SettingsKey("bdi_ab_config")
@ABKey("bdi_ab_config")
/* loaded from: classes26.dex */
public final class InteractiveAbConfigSettings {
    public static final Companion Companion = new Companion();

    @Group(isDefault = true, value = "互动容器通用ab settings")
    public static CommonInteractiveAbConfig value = new CommonInteractiveAbConfig();

    public static final class Companion {
        public final CommonInteractiveAbConfig getValue() {
            return InteractiveAbConfigSettings.value;
        }

        public final void setValue(CommonInteractiveAbConfig commonInteractiveAbConfig) {
            Intrinsics.checkNotNullParameter(commonInteractiveAbConfig, "<set-?>");
            InteractiveAbConfigSettings.value = commonInteractiveAbConfig;
        }
    }
}
