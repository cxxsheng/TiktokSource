package com.bytedance.android.livesdkapi.service.dummy;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService;
import com.bytedance.android.livesdkapi.service.vs.IVSVideoService;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSVideoServiceDummy implements IVSVideoService {
    @Override // com.bytedance.android.livesdkapi.service.vs.IVSVideoService
    public void deleteCache(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSVideoService
    public Boolean enablePreviewPortraitFullScreen() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSVideoService
    public String getCachedVideoId(long j) {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSVideoService
    public Map<String, Pair<String, String>> getLocalVideoPath(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSVideoService
    public Boolean isLocalVideoVertical(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        return null;
    }

    public VSVideoServiceDummy() {
        ServiceManager.registerService(IVSVideoService.class, this);
        ServiceManager.registerService(IVSHistoryProgressService.class, new IVSHistoryProgressService() { // from class: X.06n4
            @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
            public final Long getFirstShowTime(Object any) {
                Intrinsics.checkNotNullParameter(any, "any");
                return null;
            }

            @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
            public final long getLocalPlayProgress(long j) {
                return 0L;
            }

            @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
            public final Observable<Long> getServerPlayProgress(long j) {
                return null;
            }

            @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
            public final void leave(long j, long j2) {
            }

            @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
            public final void saveFirstShowProgressToLocal(long j, long j2, boolean z) {
            }

            @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
            public final void saveProgressToLocal(long j, long j2) {
            }

            @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
            public final void saveProgressToServer(long j, long j2) {
            }

            @Override // com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService
            public final Observable<Object> synPlayHistory(long j, long j2, int i) {
                return null;
            }
        });
    }
}
