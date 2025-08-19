package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.lynxpage;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Priority;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* loaded from: classes20.dex */
public final class FullPageNetwork {
    public static final Api LIZ = (Api) SearchApi.LJ().create(Api.class);

    public interface Api {
        @FormUrlEncoded
        @POST("{param}")
        @Priority(3)
        Task<BatchDetailList> buildTask(@Path(encoded = true, value = "param") String str, @FieldMap Map<String, String> map, @HeaderMap Map<String, String> map2);
    }

    public static Task LIZ(String path, Map paramMap, Map headerMap) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        Intrinsics.checkNotNullParameter(headerMap, "headerMap");
        try {
            return LIZ.buildTask(path, paramMap, headerMap);
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.lyn56.ful11", "bureta", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }
}
