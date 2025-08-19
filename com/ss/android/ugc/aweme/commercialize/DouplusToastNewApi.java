package com.ss.android.ugc.aweme.commercialize;

import X.InterfaceC1670480tSl;
import Y.AContinuationS678S0100000_33;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.commercialize.model.DouPlusNewToastResponse;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.xiaomi.mipush.sdk.Constants;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes28.dex */
public final class DouplusToastNewApi {
    public static final RealApi LIZ;

    public interface RealApi {
        @FormUrlEncoded
        @POST("aweme/incentive/v1/toast/info")
        Task<DouPlusNewToastResponse> getDouplusNewToastResp(@Field("source") int i, @Field("item_id") long j, @Field("sec_author_id") String str, @Field("toast_common_limit") boolean z, @Field("toast_model_limit") boolean z2, @Field("message_item_toast_limit") boolean z3, @Field(Constants.EXTRA_KEY_TOPICS) String[] strArr);
    }

    static {
        RealApi realApi;
        IRetrofitFactory iRetrofitFactory;
        IRetrofit iRetrofitCreate;
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iRetrofitFactory = (IRetrofitFactory) serviceManager.getService(IRetrofitFactory.class)) != null && (iRetrofitCreate = iRetrofitFactory.create(CommonConstants.LIZIZ)) != null) {
            realApi = (RealApi) iRetrofitCreate.create(RealApi.class);
        } else {
            realApi = null;
        }
        LIZ = realApi;
    }

    public static void LIZ(int i, long j, String str, boolean z, boolean z2, InterfaceC1670480tSl interfaceC1670480tSl) {
        Task<DouPlusNewToastResponse> douplusNewToastResp;
        try {
            RealApi realApi = LIZ;
            if (realApi != null && (douplusNewToastResp = realApi.getDouplusNewToastResp(i, j, str, z, z2, false, null)) != null) {
                douplusNewToastResp.continueWith(new AContinuationS678S0100000_33(interfaceC1670480tSl, 0), Task.UI_THREAD_EXECUTOR);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.dou56", "gdou4netoares11", "java/lang/Exception", ProfileManager.VERSION);
            if (interfaceC1670480tSl != null) {
                interfaceC1670480tSl.onFail();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
