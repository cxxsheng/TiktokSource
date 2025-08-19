package com.ss.android.ugc.aweme.legou.biz.api.quality;

import android.app.Application;
import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LegouExperimentServiceDefault implements ILegouExperimentService {
    public static volatile LegouExperimentServiceDefault LIZ;

    public static LegouExperimentServiceDefault LJIJJLI() {
        if (LIZ == null) {
            synchronized (LegouExperimentServiceDefault.class) {
                if (LIZ == null) {
                    LIZ = new LegouExperimentServiceDefault();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJIILIIL() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJIILLIIL() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJIIZILJ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJIJ() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJIJI() {
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final boolean isColdBootTaskOptV2Enable() {
        return false;
    }

    public static ILegouExperimentService LJIJJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILegouExperimentService.class, false);
        if (serviceFromMap != null) {
            return (ILegouExperimentService) serviceFromMap;
        }
        return LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.legou.biz.api.quality.ILegouExperimentService
    public final void LJIIIIZZ(Context context, Application application) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(application, "application");
    }
}
