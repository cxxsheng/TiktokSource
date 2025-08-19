package com.ss.android.ugc.aweme.pad_impl.feed.lvideo;

import com.ss.android.ugc.aweme.pad_api.business.feed.lvideo.IPadBusinessLongVideoService;
import com.ss.android.ugc.aweme.pad_api.business.feed.lvideo.PadLongVideoPlayPageType;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadLongVideoJXExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadLongVideoServiceMultiAppsExperiment;
import com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingReportHelper;
import com.ss.android.ugc.aweme.pad_impl.utils.PadUiUtil;

/* loaded from: classes33.dex */
public final class PadBusinessLongVideoServiceImpl implements IPadBusinessLongVideoService {
    public static volatile PadBusinessLongVideoServiceImpl LIZ;

    public static PadBusinessLongVideoServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (PadBusinessLongVideoServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadBusinessLongVideoServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.lvideo.IPadBusinessLongVideoService
    public final PadLongVideoPlayPageType LIZJ() {
        return PadLongVideoPlayPageType.PAD_LONG_VIDEO_RELATED_RIGHT;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.lvideo.IPadBusinessLongVideoService
    public final boolean LIZIZ() {
        if (!PadLongVideoServiceMultiAppsExperiment.LIZ()) {
            return false;
        }
        if (PadLongVideoJXExperiment.LIZ()) {
            if (!IPadUIService.LIZ.getInstance().LIZ()) {
                return false;
            }
            return IPadCommonServiceDelegate.INSTANCE.isPad();
        }
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.lvideo.IPadBusinessLongVideoService
    public final float LIZLLL() {
        if (!PadLongVideoServiceMultiAppsExperiment.LIZ()) {
            return 1.0f;
        }
        if (PadLongVideoJXExperiment.LIZ()) {
            if (!IPadUIService.LIZ.getInstance().LIZ() || !PadUiUtil.LIZIZ()) {
                return 1.0f;
            }
            return 0.6f;
        }
        if (!PadUiUtil.LIZIZ()) {
            return 1.0f;
        }
        return 0.6f;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.lvideo.IPadBusinessLongVideoService
    public final void LIZ(boolean z) {
        if (!PadLongVideoServiceMultiAppsExperiment.LIZ() || PadLongVideoJXExperiment.LIZ()) {
            return;
        }
        PadLandingReportHelper.PadLandingApi padLandingApi = PadLandingReportHelper.LIZ;
        PadLandingReportHelper.LIZ("homepage_mediumvideo", z);
    }
}
