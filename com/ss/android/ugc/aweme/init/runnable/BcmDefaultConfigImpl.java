package com.ss.android.ugc.aweme.init.runnable;

import com.bytedance.android.bcm.api.provider.IBcmDefaultConfig;
import com.ss.android.ugc.aweme.experiment.BcmSdkLazyInitOpt;

/* loaded from: classes47.dex */
public final class BcmDefaultConfigImpl implements IBcmDefaultConfig {
    public static final BcmDefaultConfigImpl LIZ = new BcmDefaultConfigImpl();

    public static BcmDefaultConfigImpl LIZLLL() {
        return new BcmDefaultConfigImpl();
    }

    @Override // com.bytedance.android.bcm.api.provider.IBcmDefaultConfig
    public final ExpressionRunner LIZ() {
        return new ExpressionRunner();
    }

    @Override // com.bytedance.android.bcm.api.provider.IBcmDefaultConfig
    public final BCMConfigLoader LIZIZ() {
        return new BCMConfigLoader();
    }

    @Override // com.bytedance.android.bcm.api.provider.IBcmDefaultConfig
    public final BCMForestLoader LIZJ() {
        return new BCMForestLoader("bcm_check", false);
    }

    @Override // com.bytedance.android.bcm.api.provider.IBcmDefaultConfig
    public final boolean isLazyOpt() {
        return ((Boolean) BcmSdkLazyInitOpt.LIZIZ.getValue()).booleanValue();
    }
}
