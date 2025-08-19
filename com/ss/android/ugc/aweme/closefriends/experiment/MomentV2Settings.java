package com.ss.android.ugc.aweme.closefriends.experiment;

import X.C408030FsU;
import X.C408480FtD;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("moment_v2_settings")
/* loaded from: classes2.dex */
public final class MomentV2Settings {

    @Group(isDefault = true)
    public static final C408480FtD LIZ = new C408480FtD(Boolean.FALSE, Float.valueOf(0.4f), new C408030FsU(0, 1));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(153));

    public static boolean LIZ() {
        Boolean boolLIZ;
        C408480FtD c408480FtD = (C408480FtD) LIZIZ.getValue();
        if (c408480FtD != null && (boolLIZ = c408480FtD.LIZ()) != null) {
            return boolLIZ.booleanValue();
        }
        return false;
    }
}
