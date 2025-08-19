package com.ss.android.ugc.aweme.rank.impl.feed.similar;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.feed.model.SimilarAdModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public final class FeedSimilarAdFetchApi {
    public static final ISimilarAdFetchApi LIZ;

    public interface ISimilarAdFetchApi {
        @GET("/api/incentive/material/queryList/")
        ListenableFuture<SimilarAdModel> fetchSimilarAdList(@Query("query_infos") JSONArray jSONArray, @Query(Scene.SCENE_SERVICE) String str);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        Object objCreate = RetrofitFactoryExtKt.createRetrofitBuilder(StringBuilderCache.release(sb)).build().create(ISimilarAdFetchApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (ISimilarAdFetchApi) objCreate;
    }

    public static SimilarAdModel LIZ(String scene, JSONArray queryInfo) {
        Intrinsics.checkNotNullParameter(queryInfo, "queryInfo");
        Intrinsics.checkNotNullParameter(scene, "scene");
        try {
            return LIZ.fetchSimilarAdList(queryInfo, scene).get();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ra.im.f.sim13.fee175", "fetsim2adli", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
