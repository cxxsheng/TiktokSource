package com.ss.android.ugc.aweme.shortvideo.api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.commercialize.service.CommerceMediaServiceImpl;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicList;
import java.util.concurrent.ExecutionException;
import retrofit2.http.GET;

/* loaded from: classes2.dex */
public final class MusicChoicesApi {
    public static final IRetrofit LIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ);
    public static final IRetrofitService LIZIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);

    public interface RealApi {
        @GET("/aweme/v1/commerce/music/choices/")
        ListenableFuture<MusicList> getCommerceMusicList();

        @GET("/aweme/v1/music/choices/")
        ListenableFuture<MusicList> getMusicList();
    }

    public static MusicList LIZ() {
        try {
            CommerceMediaServiceImpl.LIZJ().shouldUseCommerceMusic();
            CommerceMediaServiceImpl.LIZJ().isFromTCMUploadShootWay();
            return ((RealApi) LIZ.create(RealApi.class)).getMusicList().get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.api.mus48", "gmuli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw LIZIZ.propagateCompatibleException(e);
        }
    }
}
