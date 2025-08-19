package com.ss.android.ugc.aweme.ad.similaradvert.multimaterialadvert;

import X.C19779812Kj;
import X.C19A0;
import X.C215364199z;
import X.InterfaceC1572150quA;
import Y.AContinuationS688S0100000_44;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes40.dex */
public final class AdMultiMaterialApi {
    public static final MultiMaterialApi LIZ;

    public interface MultiMaterialApi {
        @FormUrlEncoded
        @POST("/api/ad/v1/attach/material/")
        Task<C215364199z> requestMultiMaterialData(@Field("recommend_extra") String str);
    }

    static {
        MultiMaterialApi multiMaterialApi;
        InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
        if (interfaceC1572150quALIZ != null) {
            multiMaterialApi = (MultiMaterialApi) interfaceC1572150quALIZ.LIZ(MultiMaterialApi.class);
        } else {
            multiMaterialApi = null;
        }
        LIZ = multiMaterialApi;
    }

    public static void LIZ(String str, C19A0 c19a0) {
        Task<C215364199z> taskRequestMultiMaterialData;
        try {
            MultiMaterialApi multiMaterialApi = LIZ;
            if (multiMaterialApi != null && (taskRequestMultiMaterialData = multiMaterialApi.requestMultiMaterialData(str)) != null) {
                taskRequestMultiMaterialData.continueWith(new AContinuationS688S0100000_44(c19a0, 1));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.sim61.mul121.adm4", "remulmat1d", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
