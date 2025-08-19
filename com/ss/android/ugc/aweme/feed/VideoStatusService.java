package com.ss.android.ugc.aweme.feed;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.VideoStatusServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class VideoStatusService implements IVideoStatusService {
    public static final VideoStatusService INSTANCE = new VideoStatusService();
    public final /* synthetic */ IVideoStatusService $$delegate_0;

    @Override // com.ss.android.ugc.aweme.feed.IVideoStatusService
    public void interceptVideoPause(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.$$delegate_0.interceptVideoPause(requestId);
    }

    @Override // com.ss.android.ugc.aweme.feed.IVideoStatusService
    public void interceptVideoPause(String requestId, String str) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.$$delegate_0.interceptVideoPause(requestId, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.IVideoStatusService
    public boolean shouldInterceptVideoPause(String str) {
        return this.$$delegate_0.shouldInterceptVideoPause(str);
    }

    public VideoStatusService() {
        IVideoStatusService iVideoStatusServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IVideoStatusService.class, false);
        if (serviceFromMap != null) {
            iVideoStatusServiceLIZ = (IVideoStatusService) serviceFromMap;
        } else {
            iVideoStatusServiceLIZ = VideoStatusServiceImpl.LIZ();
        }
        this.$$delegate_0 = iVideoStatusServiceLIZ;
    }
}
