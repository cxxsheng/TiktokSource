package com.ss.android.ugc.aweme.profile.experiment;

import X.C19362310iI;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("profile_more_items_settings")
/* loaded from: classes33.dex */
public final class ProfileMoreItemsSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(545));

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && C19362310iI.LIZIZ.LJIIIIZZ()) {
            return true;
        }
        return false;
    }
}
