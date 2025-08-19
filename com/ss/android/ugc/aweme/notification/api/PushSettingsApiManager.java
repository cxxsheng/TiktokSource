package com.ss.android.ugc.aweme.notification.api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import io.reactivex.Observable;
import java.util.concurrent.ExecutionException;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public final class PushSettingsApiManager {
    public static final PushUserSettingsApi LIZ = (PushUserSettingsApi) PlatformAbility.LIZIZ.getNetwork().LIZ(PushUserSettingsApi.class, "https://aweme.snssdk.com");

    public interface PushUserSettingsApi {
        @FormUrlEncoded
        @POST("https://aweme.snssdk.com/aweme/v1/user/set/settings/")
        ListenableFuture<BaseResponse> setItem(@Field("field") String str, @Field("value") int i);

        @FormUrlEncoded
        @POST("https://aweme.snssdk.com/aweme/v1/user/set/settings/")
        Observable<BaseResponse> setItemObservable(@Field("field") String str, @Field("value") int i);
    }

    public static BaseResponse LIZ(String str, int i) {
        try {
            return LIZ.setItem(str, i).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.api.pus30", "sepussetit", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }
}
