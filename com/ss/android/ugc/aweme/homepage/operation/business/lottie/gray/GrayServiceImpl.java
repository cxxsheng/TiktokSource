package com.ss.android.ugc.aweme.homepage.operation.business.lottie.gray;

import X.InterfaceC21678519m0;
import com.ss.android.ugc.aweme.base.ConfigMode;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.homepage.operation.business.gray.IGrayService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class GrayServiceImpl implements IGrayService {
    public static volatile GrayServiceImpl LIZ;

    public static GrayServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (GrayServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new GrayServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.gray.IGrayService
    public final boolean LIZJ() {
        return HomeGrayConfigMigrateExp.INSTANCE.getEnable();
    }

    @Override // com.ss.android.ugc.aweme.homepage.operation.business.gray.IGrayService
    public final InterfaceC21678519m0 LIZIZ(ConfigMode configMode) {
        Intrinsics.checkNotNullParameter(configMode, "configMode");
        return new GrayConfigManager(configMode);
    }
}
