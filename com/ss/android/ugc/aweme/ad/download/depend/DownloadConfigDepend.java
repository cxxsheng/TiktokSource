package com.ss.android.ugc.aweme.ad.download.depend;

import X.C12JD;
import X.InterfaceC19568211aP;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingDataManager;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.socialbase.downloader.depend.IDownloadInterceptor;
import com.ss.android.socialbase.downloader.network.IDownloadHttpService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.download.config.IDownloadApi;
import com.ss.android.ugc.aweme.ad.download.depend.DownloadConfigDepend;
import com.ss.android.ugc.aweme.download.component_api.depend.IDownloadConfigDepend;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadConfigDepend implements IDownloadConfigDepend {
    public InterfaceC19568211aP adDownloadDepend;
    public JSONObject localCacheSettings;
    public JSONObject settings;

    @Override // com.ss.android.ugc.aweme.download.component_api.depend.IDownloadConfigDepend
    public boolean needAutoRefreshUnSuccessTask() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.depend.IDownloadConfigDepend
    public IDownloadHttpService getTTNetDownloadHttpService() {
        return new IDownloadHttpService() { // from class: X.0I8B
            public IDownloadApi LIZ;

            /* JADX WARN: Removed duplicated region for block: B:53:0x0135  */
            @Override // com.ss.android.socialbase.downloader.network.IDownloadHttpService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.socialbase.downloader.network.IDownloadHttpConnection downloadWithConnection(int r19, java.lang.String r20, java.util.List<com.ss.android.socialbase.downloader.model.HttpHeader> r21) throws java.io.IOException {
                /*
                    Method dump skipped, instructions count: 388
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0I8B.downloadWithConnection(int, java.lang.String, java.util.List):com.ss.android.socialbase.downloader.network.IDownloadHttpConnection");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.depend.IDownloadConfigDepend
    public C12JD getTTNetHandler() {
        return new C12JD() { // from class: X.0VJx
            public static final C0UGQ b = new Object() { // from class: X.0UGQ
            };
            public static volatile com.ss.android.socialbase.ttnet.IDownloadApi c;

            @Override // X.C12JD
            public final com.ss.android.socialbase.ttnet.IDownloadApi LIZ(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                C0UGQ c0ugq = b;
                com.ss.android.socialbase.ttnet.IDownloadApi iDownloadApi = c;
                if (iDownloadApi == null) {
                    synchronized (c0ugq) {
                        iDownloadApi = c;
                        if (iDownloadApi == null) {
                            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(url).needCommonParams(true).build().create(com.ss.android.socialbase.ttnet.IDownloadApi.class);
                            c = (com.ss.android.socialbase.ttnet.IDownloadApi) objCreate;
                            iDownloadApi = (com.ss.android.socialbase.ttnet.IDownloadApi) objCreate;
                        }
                    }
                    Intrinsics.checkNotNullExpressionValue(iDownloadApi, "synchronized(...)");
                }
                return iDownloadApi;
            }
        };
    }

    public DownloadConfigDepend() {
        TTSettingDataManager.INSTANCE.registerTTSettingDataJSONObjectCallback(new TTSettingJSONObjectCallback() { // from class: X.11bm
            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public final void onFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public final void onSuccess(JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("download_sdk_config")) != null) {
                    DownloadConfigDepend downloadConfigDepend = this.LIZ;
                    DownloadSetting.init();
                    downloadConfigDepend.updateLocalCacheSettings(jSONObjectOptJSONObject);
                    downloadConfigDepend.settings = jSONObjectOptJSONObject;
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.depend.IDownloadConfigDepend
    public String getDeviceId() {
        String deviceId = DeviceRegisterManager.getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
        return deviceId;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.depend.IDownloadConfigDepend
    public IDownloadInterceptor getDownloadInterceptor() {
        InterfaceC19568211aP interfaceC19568211aP = this.adDownloadDepend;
        if (interfaceC19568211aP != null) {
            return interfaceC19568211aP.LIZIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.depend.IDownloadConfigDepend
    public String getUserId() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        return curUserId;
    }

    @Override // com.ss.android.ugc.aweme.download.component_api.depend.IDownloadConfigDepend
    public JSONObject getSettings() {
        JSONObject jSONObject = this.settings;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = this.localCacheSettings;
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        JSONObject jSONObjectLoadLocalCacheSettings = loadLocalCacheSettings();
        this.localCacheSettings = jSONObjectLoadLocalCacheSettings;
        return jSONObjectLoadLocalCacheSettings;
    }

    private final JSONObject loadLocalCacheSettings() {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "sp_download_sdk_config", 0);
        JSONObject jSONObject = new JSONObject();
        String string = sharedPreferences.getString("settings", null);
        if (string != null) {
            try {
                return new JSONObject(string);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.dep.dow36", "loloccaset1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return jSONObject;
            }
        }
        return jSONObject;
    }

    public final void setAdDownloadDepend(InterfaceC19568211aP interfaceC19568211aP) {
        this.adDownloadDepend = interfaceC19568211aP;
    }

    public final void updateLocalCacheSettings(JSONObject jSONObject) {
        KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "sp_download_sdk_config", 0).edit().putString("settings", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
    }
}
