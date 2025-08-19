package com.ss.android.ugc.aweme.update.request;

import X.C0O4J;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.update.HomePageSideBarShowUpdateDotAB;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* loaded from: classes12.dex */
public final class HomePageSideBarSettingDotComponentFactory implements IBaseComponentFactory {
    public static volatile HomePageSideBarSettingDotComponentFactory LIZ;

    public static HomePageSideBarSettingDotComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (HomePageSideBarSettingDotComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new HomePageSideBarSettingDotComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return 48000;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new HomePageSideBarSettingDotComponent();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue() && HomePageSideBarShowUpdateDotAB.LIZ()) {
            return true;
        }
        return false;
    }
}
