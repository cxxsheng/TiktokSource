package com.ss.android.ugc.aweme.awemepaas_adapt;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DefaultHomepageCommonFlavorService implements IHomepageCommonFlavorService {
    public static volatile DefaultHomepageCommonFlavorService LIZ;

    public static DefaultHomepageCommonFlavorService LJIILJJIL() {
        if (LIZ == null) {
            synchronized (DefaultHomepageCommonFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultHomepageCommonFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomepageCommonFlavorService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomepageCommonFlavorService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomepageCommonFlavorService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomepageCommonFlavorService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomepageCommonFlavorService
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomepageCommonFlavorService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomepageCommonFlavorService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomepageCommonFlavorService
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomepageCommonFlavorService
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomepageCommonFlavorService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomepageCommonFlavorService
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomepageCommonFlavorService
    public final boolean LJIIIIZZ() {
        return !HomeGrayConfigMigrateExp.INSTANCE.getEnable();
    }

    public static IHomepageCommonFlavorService LJIILIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomepageCommonFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IHomepageCommonFlavorService) serviceFromMap;
        }
        return LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.IHomepageCommonFlavorService
    public final String LJ(String originStrSubTitle) {
        Intrinsics.checkNotNullParameter(originStrSubTitle, "originStrSubTitle");
        return originStrSubTitle;
    }
}
