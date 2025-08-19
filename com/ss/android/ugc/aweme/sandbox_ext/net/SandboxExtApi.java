package com.ss.android.ugc.aweme.sandbox_ext.net;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.GET;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes2.dex */
public final class SandboxExtApi {
    public static final IRetrofit LIZ = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://open-sandbox.douyin.com");

    public interface SandboxExtRealApi {
        @GET("/api/apps/v1/downUrl")
        ListenableFuture<SandboxUrlResponse> getDySandboxUrl();
    }

    public static SandboxUrlResponse LIZ() {
        try {
            return ((SandboxExtRealApi) LIZ.create(SandboxExtRealApi.class)).getDySandboxUrl().get();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san1.ne.san4", "gdysanur", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
