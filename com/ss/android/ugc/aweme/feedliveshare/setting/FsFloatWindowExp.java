package com.ss.android.ugc.aweme.feedliveshare.setting;

import X.C21289418Cz;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("xrtc_fs_float_window")
/* loaded from: classes40.dex */
public final class FsFloatWindowExp {

    @Group(isDefault = true, value = "默认打开")
    public static final C21289418Cz LIZ = new C21289418Cz();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(566));

    public static boolean LIZ() {
        Integer numLIZ;
        C21289418Cz c21289418Cz = (C21289418Cz) LIZIZ.getValue();
        if (c21289418Cz != null && (numLIZ = c21289418Cz.LIZ()) != null && numLIZ.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Integer numLIZIZ;
        C21289418Cz c21289418Cz = (C21289418Cz) LIZIZ.getValue();
        if (c21289418Cz != null && (numLIZIZ = c21289418Cz.LIZIZ()) != null && numLIZIZ.intValue() == 1 && !ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).isImReduction()) {
            return true;
        }
        return false;
    }
}
