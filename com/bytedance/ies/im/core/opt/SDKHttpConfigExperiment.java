package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.client.IMSdkOptionsHttpHostConfig;
import com.im.platform.PlatformAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("im_aweme_domain_switch_white_list")
/* loaded from: classes37.dex */
public final class SDKHttpConfigExperiment {
    public static final SDKHttpConfigExperiment INSTANCE = new SDKHttpConfigExperiment();

    @Group(isDefault = true)
    public static final IMSdkOptionsHttpHostConfig DEFAULT = new IMSdkOptionsHttpHostConfig();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(51));

    public final IMSdkOptionsHttpHostConfig getDEFAULT() {
        return DEFAULT;
    }

    public final IMSdkOptionsHttpHostConfig getValue() {
        return (IMSdkOptionsHttpHostConfig) value$delegate.getValue();
    }

    @JvmStatic
    public static final void update() {
        boolean z;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getPerfOpt().LJJJ()) {
            return;
        }
        ABManager aBManager = ABManager.getInstance();
        IMSdkOptionsHttpHostConfig iMSdkOptionsHttpHostConfig = DEFAULT;
        Object valueSafely = aBManager.getValueSafely(true, "im_aweme_domain_switch_white_list", 31744, IMSdkOptionsHttpHostConfig.class, iMSdkOptionsHttpHostConfig);
        if (iMSdkOptionsHttpHostConfig == valueSafely) {
            z = true;
        } else {
            z = false;
        }
        platformAbility.getPerfOpt().LJJIJ(SDKHttpConfigExperiment.class, IMSdkOptionsHttpHostConfig.class, valueSafely, z, false);
    }
}
