package com.ss.android.ugc.aweme.closefriends.experiment;

import X.C118W;
import X.C19362310iI;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("disable_publish_mate_moment")
/* loaded from: classes33.dex */
public final class MomentPublishMateDowngradeSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(138));

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() || !C19362310iI.LIZIZ.LJIIIIZZ() || !C118W.LIZIZ.LJFF()) {
            return false;
        }
        return true;
    }
}
