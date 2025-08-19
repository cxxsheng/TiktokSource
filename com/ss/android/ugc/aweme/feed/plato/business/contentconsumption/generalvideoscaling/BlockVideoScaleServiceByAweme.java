package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling;

import X.C21588719Uc;
import X.C21629519e6;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BlockVideoScaleServiceByAweme implements IBlockVideoScaleService {
    public static BlockVideoScaleServiceByAweme LIZJ() {
        return new BlockVideoScaleServiceByAweme();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.IBlockVideoScaleService
    public final boolean LIZ(VideoItemParams videoItemParams, C21588719Uc config) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(config, "config");
        PanelType panelType = config.LIZJ;
        if (panelType != PanelType.UNKNOWN && panelType != PanelType.AD_LANDING_PAGE) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.IBlockVideoScaleService
    public final boolean LIZIZ(VideoItemParams videoItemParams, C21588719Uc config) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(config, "config");
        return C21629519e6.LJJLIIIJLLLLLLLZ(videoItemParams.getAweme());
    }
}
