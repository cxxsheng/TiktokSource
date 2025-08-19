package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling;

import X.C1318760kJT;
import X.C21588719Uc;
import X.C2396821IlR;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelConfig;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BlockVideoScaleServiceByPanelType implements IBlockVideoScaleService {
    public static BlockVideoScaleServiceByPanelType LIZJ() {
        return new BlockVideoScaleServiceByPanelType();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.IBlockVideoScaleService
    public final boolean LIZ(VideoItemParams videoItemParams, C21588719Uc config) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(config, "config");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.IBlockVideoScaleService
    public final boolean LIZIZ(VideoItemParams videoItemParams, C21588719Uc config) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(config, "config");
        if (DetailPagePanelConfig.LIZIZ() && config.LIZJ != PanelType.DETAIL_PAGE) {
            C1318760kJT c1318760kJT = videoItemParams.mDataCenter;
            if (c1318760kJT == null) {
                return false;
            }
            return Intrinsics.areEqual(c1318760kJT.get("dpp_show", Boolean.FALSE), Boolean.TRUE);
        }
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            Activity activityP = videoItemParams.mFeedContext.getActivityP();
            if (activityP instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activityP;
            } else {
                fragmentActivity = null;
            }
            if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(fragmentActivity)) {
                C2396821IlR c2396821IlR = C2396821IlR.LIZIZ;
                if (!c2396821IlR.LJIJI() && c2396821IlR.LJIILJJIL()) {
                    return true;
                }
            }
        }
        if (config.LIZJ == PanelType.COMMENT) {
            C2396821IlR c2396821IlR2 = C2396821IlR.LIZIZ;
            if (c2396821IlR2.LJIJI() && c2396821IlR2.LJIIIZ()) {
                return false;
            }
        }
        if ((config.LIZJ == PanelType.DETAIL_PAGE && C2396821IlR.LIZIZ.LJIJI()) || !IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return false;
        }
        return true;
    }
}
