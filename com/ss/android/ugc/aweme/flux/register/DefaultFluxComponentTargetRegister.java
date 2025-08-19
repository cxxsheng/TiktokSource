package com.ss.android.ugc.aweme.flux.register;

import X.C1240920iHv;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.flux.component.ConstrainType;
import com.ss.android.ugc.aweme.flux.component.IFluxComponentRegister;
import com.ss.android.ugc.aweme.flux.component.IFluxComponentTargetRegister;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* loaded from: classes13.dex */
public final class DefaultFluxComponentTargetRegister implements IFluxComponentTargetRegister {
    public static volatile DefaultFluxComponentTargetRegister LIZ;

    public static DefaultFluxComponentTargetRegister LIZLLL() {
        if (LIZ == null) {
            synchronized (DefaultFluxComponentTargetRegister.class) {
                if (LIZ == null) {
                    LIZ = new DefaultFluxComponentTargetRegister();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentTargetRegister
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentTargetRegister
    public final ConstrainType LIZIZ() {
        return ConstrainType.FREEDOM;
    }

    @Override // com.ss.android.ugc.aweme.flux.component.IFluxComponentTargetRegister
    public final Set<IFluxComponentRegister> LIZ() {
        Set<IFluxComponentRegister> setCom_ss_android_ugc_aweme_flux_component_IFluxComponentRegister;
        IFluxComponentRegister.LIZ.getClass();
        if (ServiceManager.get() != null && (setCom_ss_android_ugc_aweme_flux_component_IFluxComponentRegister = MonsterSingleTon.com_ss_android_ugc_aweme_flux_component_IFluxComponentRegister(false)) != null && (!setCom_ss_android_ugc_aweme_flux_component_IFluxComponentRegister.isEmpty())) {
            return setCom_ss_android_ugc_aweme_flux_component_IFluxComponentRegister;
        }
        C1240920iHv.LIZJ("ServiceManager.IFluxComponentRegister 为 null", null);
        return SetsKt__SetsKt.emptySet();
    }
}
