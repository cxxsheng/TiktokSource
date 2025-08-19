package com.ss.android.ugc.aweme.commercialize.service;

import X.AnonymousClass1916;
import X.AnonymousClass1960;
import X.C146D;
import X.C19818112Zc;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.base.spi.IAdBaseQuickService;
import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.SlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdBaseQuickServiceImpl implements IAdBaseQuickService {
    public static volatile AdBaseQuickServiceImpl LIZ;

    public static AdBaseQuickServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (AdBaseQuickServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdBaseQuickServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAdBaseQuickService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdBaseQuickService.class, false);
        if (serviceFromMap != null) {
            return (IAdBaseQuickService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.spi.IAdBaseQuickService
    public final void LIZLLL(AnonymousClass1960 componentBlockModel) {
        Intrinsics.checkNotNullParameter(componentBlockModel, "componentBlockModel");
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(componentBlockModel.LJIIJ), "component_block", null);
        c19818112ZcLJ.LIZJ(componentBlockModel.LIZ, "component_name");
        c19818112ZcLJ.LIZJ(Integer.valueOf(componentBlockModel.LIZJ), "component_height");
        c19818112ZcLJ.LIZJ(Integer.valueOf(componentBlockModel.LIZIZ), "component_width");
        c19818112ZcLJ.LIZJ(Integer.valueOf(componentBlockModel.LIZLLL), "component_left");
        c19818112ZcLJ.LIZJ(Integer.valueOf(componentBlockModel.LJ), "component_top");
        c19818112ZcLJ.LIZJ(Integer.valueOf(componentBlockModel.LJFF), "left_item_top");
        c19818112ZcLJ.LIZJ(Integer.valueOf(componentBlockModel.LJII), "min_top");
        c19818112ZcLJ.LIZJ(Double.valueOf(componentBlockModel.LJIIIIZZ), "block_rate");
        c19818112ZcLJ.LIZJ(Integer.valueOf(componentBlockModel.LJI), "bottom_item_top");
        c19818112ZcLJ.LIZJ(Integer.valueOf(componentBlockModel.LJIIJJI), "quick_root_height");
        c19818112ZcLJ.LIZJ(Integer.valueOf(componentBlockModel.LJIIL), "quick_root_y");
        c19818112ZcLJ.LIZ(componentBlockModel.LJIIIZ);
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.spi.IAdBaseQuickService
    public final boolean LIZIZ(C146D c146d, boolean z) {
        return SlideBackExperiment.LIZ(c146d, z);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.spi.IAdBaseQuickService
    public final boolean LIZJ(C146D c146d, boolean z) {
        return AdComponentDirectShowExperiment.LIZ(c146d, z);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.spi.IAdBaseQuickService
    public final boolean LIZ(C146D c146d, boolean z, boolean z2) {
        if (AnonymousClass1916.LIZ(c146d, z, z2) != -1) {
            return true;
        }
        return false;
    }
}
