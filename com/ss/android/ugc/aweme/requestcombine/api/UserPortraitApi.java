package com.ss.android.ugc.aweme.requestcombine.api;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.JsonObject;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.concurrent.ExecutionException;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class UserPortraitApi {
    public static final IRetrofit LIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ);

    public interface RealApi {
        @GET("/aweme/v1/efficiency_portrait/")
        ListenableFuture<JsonObject> fetchPortraits(@Query("group_list") String str);
    }

    public static JsonObject LIZ() {
        int errorCode;
        try {
            return ((RealApi) LIZ.create(RealApi.class)).fetchPortraits("bitrate_selection,socket_dynamic_timeout_strategy").get();
        } catch (IncompatibleClassChangeError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.req3.api.use42", "fetpor2", "java/lang/IncompatibleClassChangeError", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (ExecutionException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.req3.api.use42", "fetpor2", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            if ((e2.getCause() instanceof ApiServerException) && ((errorCode = ((ApiException) e2.getCause()).getErrorCode()) == 9 || errorCode == 14)) {
                return null;
            }
            throw RetrofitService.createIRetrofitServicebyMonsterPlugin(false).propagateCompatibleException(e2);
        }
    }
}
