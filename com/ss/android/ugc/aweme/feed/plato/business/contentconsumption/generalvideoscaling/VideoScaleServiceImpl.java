package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling;

import X.C1025120cfr;
import X.C19MZ;
import X.C21588719Uc;
import X.C21589719Um;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VideoScaleServiceImpl implements IVideoScaleService {
    public static volatile VideoScaleServiceImpl LIZ;

    public static VideoScaleServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (VideoScaleServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new VideoScaleServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IVideoScaleService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IVideoScaleService.class, false);
        if (serviceFromMap != null) {
            return (IVideoScaleService) serviceFromMap;
        }
        return LIZIZ();
    }

    public static FeedItemFragmentVM LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null && !c1025120cfr.isDetached() && c1025120cfr.getActivity() != null) {
            try {
                return (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.gen15.vid185", "gfeitvm", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.IVideoScaleService
    public final void setPanelTransYParams(VideoItemParams videoItemParams, C21589719Um transYParams) {
        MutableLiveData<C21589719Um> mutableLiveData;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(transYParams, "transYParams");
        String aid = videoItemParams.getAweme().getAid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPanelTransYParams transYParams = ");
        sb.append(transYParams);
        sb.append(", panelType = ");
        sb.append(transYParams.LIZLLL);
        C19MZ.LIZ(aid, StringBuilderCache.release(sb));
        FeedItemFragmentVM feedItemFragmentVMLIZJ = LIZJ(videoItemParams);
        if (feedItemFragmentVMLIZJ != null && (mutableLiveData = feedItemFragmentVMLIZJ.e5) != null) {
            mutableLiveData.setValue(transYParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.IVideoScaleService
    public final void startScaleVideo(VideoItemParams videoItemParams, C21588719Uc config) {
        MutableLiveData<C21588719Uc> mutableLiveData;
        MutableLiveData<C21588719Uc> mutableLiveData2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(config, "config");
        String aid = videoItemParams.getAweme().getAid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startScaleVideo videoScalingConfig = ");
        sb.append(config);
        sb.append(", panelType = ");
        sb.append(config.LIZJ);
        C19MZ.LIZ(aid, StringBuilderCache.release(sb));
        if (config.LJII) {
            FeedItemFragmentVM feedItemFragmentVMLIZJ = LIZJ(videoItemParams);
            if (feedItemFragmentVMLIZJ != null && (mutableLiveData2 = feedItemFragmentVMLIZJ.f5) != null) {
                mutableLiveData2.setValue(config);
                return;
            }
            return;
        }
        FeedItemFragmentVM feedItemFragmentVMLIZJ2 = LIZJ(videoItemParams);
        if (feedItemFragmentVMLIZJ2 == null || (mutableLiveData = feedItemFragmentVMLIZJ2.f5) == null) {
            return;
        }
        mutableLiveData.postValue(config);
    }
}
