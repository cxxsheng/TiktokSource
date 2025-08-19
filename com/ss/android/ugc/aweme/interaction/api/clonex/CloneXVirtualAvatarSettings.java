package com.ss.android.ugc.aweme.interaction.api.clonex;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@SettingsKey("clonex_virtual_avatar_configs")
/* loaded from: classes42.dex */
public final class CloneXVirtualAvatarSettings {

    @Group(isDefault = true)
    public static final CloneXVirtualAvatarSettingsModel LIZ = new CloneXVirtualAvatarSettingsModel(true, 1, 20, 6, 10, null, "功能内测中，正在逐步开放");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(363));

    public static CloneXVirtualAvatarSettingsModel LIZ() {
        CloneXVirtualAvatarSettingsModel cloneXVirtualAvatarSettingsModel = (CloneXVirtualAvatarSettingsModel) LIZIZ.getValue();
        if (cloneXVirtualAvatarSettingsModel == null) {
            return LIZ;
        }
        return cloneXVirtualAvatarSettingsModel;
    }
}
