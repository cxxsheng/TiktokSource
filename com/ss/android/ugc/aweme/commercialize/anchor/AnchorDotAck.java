package com.ss.android.ugc.aweme.commercialize.anchor;

import X.C01MK;
import X.C390601Wz;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorDotAck;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes36.dex */
public final class AnchorDotAck {
    public static final Keva LIZ;
    public static final AnchorDotAckApi LIZIZ;

    public interface AnchorDotAckApi {
        @POST("/aweme/v1/poi_api/anchor_entry_show_ack/")
        Task<BaseResponse> ackAnchorDot(@Body C01MK c01mk);
    }

    public static boolean LIZIZ() {
        return LIZ.getBoolean("show_entry_red_dot", false);
    }

    static {
        Keva repo = Keva.getRepo("anchor_data_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
        LIZIZ = (AnchorDotAckApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(AnchorDotAckApi.class);
    }

    public static void LIZ(int i, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        LIZIZ.ackAnchorDot(new C01MK(CollectionsKt__CollectionsJVMKt.listOf(new C390601Wz(Integer.valueOf(i), content)))).continueWith((Continuation<BaseResponse, TContinuationResult>) new Continuation() { // from class: X.12qJ
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (((BaseResponse) task.getResult()).status_code == 0) {
                    AnchorDotAck.LIZ.storeBoolean("show_entry_red_dot", false);
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
