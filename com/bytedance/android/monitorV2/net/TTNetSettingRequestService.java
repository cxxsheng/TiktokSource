package com.bytedance.android.monitorV2.net;

import X.AbstractC2337781GWf;
import X.C2305671F6s;
import X.C2337881GWp;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.google.gson.JsonObject;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes48.dex */
public final class TTNetSettingRequestService extends AbstractC2337781GWf {
    public static List LJ() {
        ArrayList arrayList = new ArrayList();
        try {
            Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.monitorV2.net.TTNetSettingRequestService.1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            });
            if (pairBuildBDNetworkTag != null && !TextUtils.isEmpty((CharSequence) pairBuildBDNetworkTag.first)) {
                arrayList.add(new Header((String) pairBuildBDNetworkTag.first, (String) pairBuildBDNetworkTag.second));
                return arrayList;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.ne.ttn6", "trgnettag", "java/lang/Throwable", ProfileManager.VERSION);
            MonitorLog.e("ISettingRequestService", "host app has not add the tag lib as dependency");
        }
        return arrayList;
    }

    @Override // X.InterfaceC2337931GWu
    public final C2337881GWp LIZ() {
        Call<String> callDoPost;
        try {
            try {
                callDoPost = ((MonitorNetApi) RetrofitUtils.createOkService(this.LIZ.getHost(), MonitorNetApi.class)).doPost(LJ(), LIZLLL());
                try {
                    String strBody = callDoPost.execute().body();
                    C2305671F6s.LJI.getClass();
                    C2305671F6s.LIZIZ(strBody);
                    C2337881GWp c2337881GWpLIZJ = LIZJ(strBody);
                    callDoPost.cancel();
                    return c2337881GWpLIZJ;
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.a.mon1.ne.ttn6", "steonefre", "java/lang/Throwable", ProfileManager.VERSION);
                        ExceptionUtil.handleException(th);
                        if (callDoPost != null) {
                            return null;
                        }
                        return null;
                    } finally {
                        if (callDoPost != null) {
                            callDoPost.cancel();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                callDoPost = null;
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.mon1.ne.ttn6", "steonefre", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th3);
        }
    }

    public final JsonObject LIZLLL() {
        if (this.LIZ.getAid() == null) {
            MonitorLog.e("ISettingRequestService", "monitor setting aid should not be null");
        }
        JsonObject jsonObject = new JsonObject();
        if (this.LIZ.getAid() != null) {
            jsonObject.addProperty("aid", this.LIZ.getAid());
        }
        String str = this.LIZ.LIZJ;
        if (str != null) {
            jsonObject.addProperty("os", str);
        }
        String str2 = this.LIZ.LIZLLL;
        if (str2 != null) {
            jsonObject.addProperty("os_version", str2);
        }
        String str3 = this.LIZ.LJ;
        if (str3 != null) {
            jsonObject.addProperty("install_id", str3);
        }
        String str4 = this.LIZ.LJFF;
        if (str4 != null) {
            jsonObject.addProperty("device_id", str4);
        }
        if (this.LIZ.getChannel() != null) {
            jsonObject.addProperty("channel", this.LIZ.getChannel());
        }
        if (this.LIZ.getVersionCode() != null) {
            jsonObject.addProperty("version_code", this.LIZ.getVersionCode());
        }
        String str5 = this.LIZ.LJIIIIZZ;
        if (str5 != null) {
            jsonObject.addProperty("update_version_code", str5);
        }
        String str6 = this.LIZ.LJIIIZ;
        if (str6 != null) {
            jsonObject.addProperty("region", str6);
        }
        String str7 = this.LIZ.LJIIJ;
        if (str7 != null) {
            jsonObject.addProperty("language", str7);
        }
        jsonObject.addProperty("device_model", Build.MODEL);
        jsonObject.addProperty("sdk_version", "9.2.0");
        jsonObject.addProperty("device_brand", Build.BRAND);
        return jsonObject;
    }

    public TTNetSettingRequestService(HybridSettingInitConfig hybridSettingInitConfig) {
        super(hybridSettingInitConfig);
    }
}
