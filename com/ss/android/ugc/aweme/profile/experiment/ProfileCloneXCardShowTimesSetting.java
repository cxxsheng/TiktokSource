package com.ss.android.ugc.aweme.profile.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("virtual_avatar_profile_extension_max_shown_count")
/* loaded from: classes33.dex */
public final class ProfileCloneXCardShowTimesSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(535));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
