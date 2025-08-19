package com.ss.android.ugc.aweme.setting.api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.model.BlackList;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import io.reactivex.Observable;
import java.util.concurrent.ExecutionException;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes13.dex */
public final class BlackApiManager {
    public static final BlackApi LIZ = (BlackApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(BlackApi.class);

    public interface BlackApi {
        @GET("/aweme/v1/user/block/list/")
        ListenableFuture<BlackList> fetchBlackList(@Query("index") int i, @Query("count") int i2, @Query("source") int i3, @Query("hotsoon_filtered_count") int i4, @Query("hotsoon_has_more") int i5);

        @GET("/aweme/v1/im/set/chatpriv/")
        Observable<BaseResponse> setChatPermission(@Query("friend") boolean z, @Query("follow") boolean z2, @Query("mayfriend") boolean z3, @Query("stranger") boolean z4, @Query("mate") boolean z5);
    }

    public static BlackList LIZIZ() {
        try {
            return LIZ.fetchBlackList(0, 0, 0, 0, 0).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.api.bla3", "fetblcou", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static Observable<BaseResponse> LIZJ(ChatPermission chatPermission) {
        boolean zLIZIZ;
        boolean zLIZ;
        boolean zLJFF;
        boolean zLJ;
        boolean zLIZJ;
        if (chatPermission != null) {
            zLIZIZ = chatPermission.LIZIZ();
            zLIZ = chatPermission.LIZ();
            zLJFF = chatPermission.LJFF();
            zLJ = chatPermission.LJ();
            zLIZJ = chatPermission.LIZJ();
        } else {
            zLIZIZ = false;
            zLIZ = false;
            zLJFF = false;
            zLJ = false;
            zLIZJ = false;
        }
        return LIZ.setChatPermission(zLIZIZ, zLIZ, zLJFF, zLJ, zLIZJ);
    }

    public static Observable<BaseResponse> LIZLLL(String str, boolean z, ChatPermission chatPermission) {
        boolean zLIZIZ;
        boolean zLIZIZ2;
        boolean zLIZ;
        boolean zLJFF;
        boolean zLJ;
        boolean z2 = z;
        if (chatPermission != null) {
            zLIZIZ = chatPermission.LIZIZ();
            zLIZ = chatPermission.LIZ();
            zLJFF = chatPermission.LJFF();
            zLJ = chatPermission.LJ();
            zLIZIZ2 = chatPermission.LIZIZ();
        } else {
            zLIZIZ = false;
            zLIZIZ2 = false;
            zLIZ = false;
            zLJFF = false;
            zLJ = false;
        }
        if (!"friend".equals(str)) {
            if ("follow".equals(str)) {
                zLIZ = z2;
                z2 = zLIZIZ;
            } else if ("mayfriend".equals(str)) {
                zLJFF = z2;
                z2 = zLIZIZ;
            } else if ("stranger".equals(str)) {
                zLJ = z2;
                z2 = zLIZIZ;
            } else {
                if ("mate".equals(str)) {
                    zLIZIZ2 = z2;
                }
                z2 = zLIZIZ;
            }
        }
        return LIZ.setChatPermission(z2, zLIZ, zLJFF, zLJ, zLIZIZ2);
    }

    public static BlackList LIZ(int i, int i2, int i3, int i4) {
        try {
            return LIZ.fetchBlackList(i, 10, i2, i3, i4).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.api.bla3", "fetblali", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }
}
