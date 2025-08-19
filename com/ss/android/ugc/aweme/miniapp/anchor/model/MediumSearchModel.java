package com.ss.android.ugc.aweme.miniapp.anchor.model;

import X.C1008460cEz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.anchor.AnchorApi;
import com.ss.android.ugc.aweme.miniapp.anchor.response.MediumSearchListResponse;
import com.ss.android.ugc.aweme.miniapp.anchor.response.model.MediumInfo;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MediumSearchModel extends ElementSearchModel<MediumInfo, MediumSearchListResponse> {
    @Override // com.ss.android.ugc.aweme.miniapp.anchor.model.ElementSearchModel
    public final void LJIIJJI(final int i, final Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.miniapp.anchor.model.MediumSearchModel$fetchList$1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    return ((AnchorApi.RealApi) AnchorApi.LIZ.create(AnchorApi.RealApi.class)).getMediumSearchList(String.valueOf(params[1]), 20, i).get();
                } catch (ExecutionException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.an.AnchorApi", "getMediumSearchList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                    throw AnchorApi.LIZIZ.propagateCompatibleException(e);
                }
            }
        }, 0);
    }
}
