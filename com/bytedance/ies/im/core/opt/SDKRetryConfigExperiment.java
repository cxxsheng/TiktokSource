package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.client.IMSdkOptionsRetryConfig;
import com.im.platform.PlatformAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("im_options_retry_config")
/* loaded from: classes37.dex */
public final class SDKRetryConfigExperiment {
    public static final String TAG = "SDKRetryConfigExperiment";
    public static final SDKRetryConfigExperiment INSTANCE = new SDKRetryConfigExperiment();

    @Group(isDefault = true)
    public static final IMSdkOptionsRetryConfig DEFAULT = new IMSdkOptionsRetryConfig();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(52));

    public final IMSdkOptionsRetryConfig getDEFAULT() {
        return DEFAULT;
    }

    public final IMSdkOptionsRetryConfig getValue() {
        return (IMSdkOptionsRetryConfig) value$delegate.getValue();
    }

    @JvmStatic
    public static final void update() {
        boolean z;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getPerfOpt().LJJJ()) {
            return;
        }
        ABManager aBManager = ABManager.getInstance();
        IMSdkOptionsRetryConfig iMSdkOptionsRetryConfig = DEFAULT;
        Object valueSafely = aBManager.getValueSafely(true, "im_options_retry_config", 31744, IMSdkOptionsRetryConfig.class, iMSdkOptionsRetryConfig);
        if (iMSdkOptionsRetryConfig == valueSafely) {
            z = true;
        } else {
            z = false;
        }
        platformAbility.getPerfOpt().LJJIJ(SDKRetryConfigExperiment.class, IMSdkOptionsRetryConfig.class, valueSafely, z, false);
    }
}
