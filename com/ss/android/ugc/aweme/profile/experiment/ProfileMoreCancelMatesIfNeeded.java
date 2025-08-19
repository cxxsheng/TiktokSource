package com.ss.android.ugc.aweme.profile.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("profile_more_cancel_mates_if_needed")
/* loaded from: classes33.dex */
public final class ProfileMoreCancelMatesIfNeeded {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(542));

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && ProfileMoreItemsSettings.LIZ()) {
            return true;
        }
        return false;
    }
}
