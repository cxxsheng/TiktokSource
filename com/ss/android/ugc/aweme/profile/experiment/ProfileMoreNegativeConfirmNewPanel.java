package com.ss.android.ugc.aweme.profile.experiment;

import X.C1DCZ;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("profile_more_negative_confirm_new_panel")
/* loaded from: classes33.dex */
public final class ProfileMoreNegativeConfirmNewPanel {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(546));

    public static boolean LIZ(User user) {
        if (((Boolean) LIZ.getValue()).booleanValue() && ProfileMoreItemsSettings.LIZ() && C1DCZ.LIZIZ.LIZ().LJI(user, "profile_more")) {
            return true;
        }
        return false;
    }
}
