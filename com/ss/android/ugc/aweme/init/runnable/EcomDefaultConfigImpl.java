package com.ss.android.ugc.aweme.init.runnable;

import X.C2303761Ezj;
import X.C418801dH;
import com.bytedance.android.ecom.bcm.track.api.provider.IEcomDefaultConfig;
import com.ss.android.ugc.aweme.experiment.EcomSdkLazyInitOpt;

/* loaded from: classes47.dex */
public final class EcomDefaultConfigImpl implements IEcomDefaultConfig {
    public static final EcomDefaultConfigImpl LIZ = new EcomDefaultConfigImpl();

    public static EcomDefaultConfigImpl LIZIZ() {
        return new EcomDefaultConfigImpl();
    }

    @Override // com.bytedance.android.ecom.bcm.track.api.provider.IEcomDefaultConfig
    public final C2303761Ezj LIZ() {
        return new C2303761Ezj();
    }

    @Override // com.bytedance.android.ecom.bcm.track.api.provider.IEcomDefaultConfig
    public final C418801dH getSettingDepend() {
        return new C418801dH();
    }

    @Override // com.bytedance.android.ecom.bcm.track.api.provider.IEcomDefaultConfig
    public final boolean isLazyOpt() {
        return ((Boolean) EcomSdkLazyInitOpt.LIZIZ.getValue()).booleanValue();
    }
}
