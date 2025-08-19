package com.ss.android.ugc.aweme.notification.api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.message.model.UrgeListResponse;
import java.util.concurrent.ExecutionException;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public final class UrgeApiManager {
    public static final UrgeApi LIZ = (UrgeApi) PlatformAbility.LIZIZ.getNetwork().LIZ(UrgeApi.class, "https://aweme.snssdk.com");

    public interface UrgeApi {
        @GET("https://aweme.snssdk.com/aweme/v1/urge/history/list/")
        ListenableFuture<UrgeListResponse> fetchUrgeHistoryList(@Query("cursor") long j, @Query("user_type") int i, @Query("count") int i2);

        @GET("https://aweme.snssdk.com/aweme/v1/urge/list/")
        ListenableFuture<UrgeListResponse> fetchUrgeList(@Query("cursor") long j, @Query("user_type") int i, @Query("count") int i2);
    }

    public static UrgeListResponse LIZ(int i, long j) {
        try {
            return LIZ.fetchUrgeHistoryList(j, i, 10).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.api.urg", "feturghisli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static UrgeListResponse LIZIZ(int i, long j) {
        try {
            return LIZ.fetchUrgeList(j, i, 10).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.api.urg", "feturgli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }
}
