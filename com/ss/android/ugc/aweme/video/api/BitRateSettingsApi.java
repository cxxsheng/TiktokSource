package com.ss.android.ugc.aweme.video.api;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.simkit.model.bitrateselect.RateSettingsResponse;
import com.ss.android.ugc.aweme.video.simkit.PlayerTypeAbConfigV2Aweme;
import java.util.concurrent.ExecutionException;
import retrofit2.http.GET;

/* loaded from: classes2.dex */
public final class BitRateSettingsApi {
    public static final IRetrofit LIZ = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ);

    public interface RealApi {
        @GET("/aweme/v1/rate/settings/")
        ListenableFuture<RateSettingsResponse<PlayerTypeAbConfigV2Aweme>> fetchRateSettings();
    }

    public static RateSettingsResponse LIZ() {
        int errorCode;
        try {
            return ((RealApi) LIZ.create(RealApi.class)).fetchRateSettings().get();
        } catch (IncompatibleClassChangeError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.api.bit8", "fetratset1", "java/lang/IncompatibleClassChangeError", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (ExecutionException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vi.api.bit8", "fetratset1", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            if ((e2.getCause() instanceof ApiServerException) && ((errorCode = ((ApiException) e2.getCause()).getErrorCode()) == 9 || errorCode == 14)) {
                return null;
            }
            throw RetrofitService.createIRetrofitServicebyMonsterPlugin(false).propagateCompatibleException(e2);
        }
    }
}
