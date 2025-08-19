package com.ss.android.ugc.aweme.miniapp.anchor.model;

import X.C1008460cEz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.anchor.AnchorApi;
import com.ss.android.ugc.aweme.miniapp.anchor.response.MediumRecommendListResponse;
import com.ss.android.ugc.aweme.miniapp.anchor.response.model.MediumInfo;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* loaded from: classes22.dex */
public final class MediumRecommendModel extends ElementRecommendModel<MediumInfo, MediumRecommendListResponse> {
    @Override // com.ss.android.ugc.aweme.miniapp.anchor.model.ElementRecommendModel
    public final void fetchList(final int i) {
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.miniapp.anchor.model.MediumRecommendModel.fetchList.1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    return ((AnchorApi.RealApi) AnchorApi.LIZ.create(AnchorApi.RealApi.class)).getMediumRecommendList(i, 20).get();
                } catch (ExecutionException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.an.AnchorApi", "getMediumRecommendList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                    throw AnchorApi.LIZIZ.propagateCompatibleException(e);
                }
            }
        }, 0);
    }
}
