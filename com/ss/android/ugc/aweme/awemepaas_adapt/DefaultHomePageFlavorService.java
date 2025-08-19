package com.ss.android.ugc.aweme.awemepaas_adapt;

import X.C2399271IpO;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeLiveDegradeAB;
import com.ss.android.ugc.aweme.homepage.experiment.HomeScrollMonitorGlobalSwitch;
import com.ss.android.ugc.aweme.homepage.tab.land.back.experiment.TabLandBackComponentExp;

/* loaded from: classes36.dex */
public final class DefaultHomePageFlavorService implements IHomePageFlavorService {
    public static volatile DefaultHomePageFlavorService LIZ;

    public static DefaultHomePageFlavorService LJIJJLI() {
        if (LIZ == null) {
            synchronized (DefaultHomePageFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultHomePageFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final void LJIILIIL() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final void LJIILLIIL() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final void LJIIZILJ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final void LJIJI() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final boolean LIZ() {
        return C2399271IpO.LIZIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final boolean LIZIZ() {
        return C2399271IpO.LIZIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final boolean LIZJ() {
        return !AwemeLiveDegradeAB.LIZ("live_component_degrade");
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final boolean LJIJ() {
        return ((Boolean) HomeScrollMonitorGlobalSwitch.LIZ.getValue()).booleanValue();
    }

    public static IHomePageFlavorService LJIJJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomePageFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IHomePageFlavorService) serviceFromMap;
        }
        return LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomePageFlavorService
    public final boolean LJIIJJI() {
        if (((Boolean) TabLandBackComponentExp.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
