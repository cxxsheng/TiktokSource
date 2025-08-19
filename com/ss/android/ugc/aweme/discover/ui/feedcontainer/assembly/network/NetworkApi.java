package com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.network;

import X.C898510Z6o;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Priority;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Streaming;

/* loaded from: classes20.dex */
public final class NetworkApi {
    public static final RealApi LIZ = (RealApi) SearchApi.LJ().create(RealApi.class);

    public interface RealApi {
        @Streaming
        @FormUrlEncoded
        @POST("{param}")
        @Priority(3)
        Task<ChunkDataStream<C898510Z6o>> buildChunkStreamSearchTask(@Path(encoded = true, value = "param") String str, @FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("{param}")
        @Priority(3)
        Task<C898510Z6o> buildSearchTask(@Path(encoded = true, value = "param") String str, @FieldMap Map<String, String> map);
    }

    public static Task LIZ(String path, Map paramMap) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        try {
            return LIZ.buildChunkStreamSearchTask(path, paramMap);
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.ass2.n.NetworkApi", "buildChunkStreamSearchTask", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static Task LIZIZ(String path, Map paramMap) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        try {
            return LIZ.buildSearchTask(path, paramMap);
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.ass2.n.NetworkApi", "buildSearchRequestTask", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }
}
