package com.ss.android.ugc.aweme.profile.experiment;

import X.C381700Er7;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("disable_familiar_recommend_list_auto_show")
/* loaded from: classes33.dex */
public final class DisableFamiliarRecommendListAutoShow {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(521));

    public static boolean LIZ(User user) {
        if (user == null || !((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (!C381700Er7.LIZIZ.LJIIJ(user.getUid()) && user.getFollowerCount() >= 1000) {
            return false;
        }
        return true;
    }
}
