package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling;

import X.C21588719Uc;
import X.C21589719Um;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VideoScaleService implements IVideoScaleService {
    public static final VideoScaleService INSTANCE = new VideoScaleService();
    public final /* synthetic */ IVideoScaleService $$delegate_0 = VideoScaleServiceImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.IVideoScaleService
    public void setPanelTransYParams(VideoItemParams videoItemParams, C21589719Um transYParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(transYParams, "transYParams");
        this.$$delegate_0.setPanelTransYParams(videoItemParams, transYParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.IVideoScaleService
    public void startScaleVideo(VideoItemParams videoItemParams, C21588719Uc config) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(config, "config");
        this.$$delegate_0.startScaleVideo(videoItemParams, config);
    }
}
