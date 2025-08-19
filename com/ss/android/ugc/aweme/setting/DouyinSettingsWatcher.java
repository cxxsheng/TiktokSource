package com.ss.android.ugc.aweme.setting;

import X.AbstractC1830560xcx;
import X.AbstractC2248521Csp;
import X.C01Z8;
import X.C1294810jgq;
import X.C1830590xd0;
import X.C1830670xd8;
import X.C1830840xdP;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingDataManager;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy;
import com.ss.android.ugc.aweme.settings.CampaignAppSettingsImpl;
import com.ss.android.ugc.aweme.settings.ICampaignAppSettingsApi;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.Lazy;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class DouyinSettingsWatcher extends AbstractC2248521Csp {
    public /* bridge */ /* synthetic */ void sync() {
    }

    public /* bridge */ /* synthetic */ void syncFail(Exception exc) {
    }

    @Override // X.AbstractC2248521Csp
    public void onChange(IESSettingsProxy iESSettingsProxy) {
        EventBusWrapper.postSticky(new C1294810jgq(iESSettingsProxy));
        ComplianceServiceProvider.antiAddictionService().LJJJJ(iESSettingsProxy);
        C1830590xd0 c1830590xd0 = C1830590xd0.LIZLLL;
        C1830590xd0 c1830590xd02 = C1830590xd0.LIZLLL;
        c1830590xd02.getClass();
        List<String> labFeatureIds = C01Z8.LIZIZ.LIZ.getLabFeatureIds();
        for (AbstractC1830560xcx abstractC1830560xcx : C1830670xd8.LIZJ.values()) {
            if (labFeatureIds.contains(abstractC1830560xcx.LIZ())) {
                c1830590xd02.LJII(abstractC1830560xcx.LIZ(), true);
            } else {
                c1830590xd02.LJII(abstractC1830560xcx.LIZ(), false);
            }
        }
        c1830590xd02.LIZIZ = Boolean.valueOf(c1830590xd02.LJ());
        Keva keva = C1830840xdP.LIZ;
        boolean zBooleanValue = iESSettingsProxy.getEnablePushAllianceSdk().booleanValue();
        Keva keva2 = C1830840xdP.LIZ;
        if (keva2 != null) {
            keva2.storeBoolean("key_enable_alliance_sdk", zBooleanValue);
        }
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("enable_alliance_alive_sdk", false);
        if (keva2 != null) {
            keva2.storeBoolean("key_enable_alliance_alive_sdk", booleanValue);
        }
        TTSettingDataManager.INSTANCE.registerTTSettingDataJSONObjectCallback(new TTSettingJSONObjectCallback() { // from class: com.ss.android.ugc.aweme.setting.DouyinSettingsWatcher.1
            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public void onFailed(Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }

            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public void onSuccess(JSONObject jSONObject) {
                ICampaignAppSettingsApi iCampaignAppSettingsApiLIZ;
                try {
                    Lazy<BehaviorSubject<JSONObject>> lazy = CampaignAppSettingsImpl.LIZ;
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICampaignAppSettingsApi.class, false);
                    if (serviceFromMap != null) {
                        iCampaignAppSettingsApiLIZ = (ICampaignAppSettingsApi) serviceFromMap;
                    } else {
                        iCampaignAppSettingsApiLIZ = CampaignAppSettingsImpl.LIZ();
                    }
                    iCampaignAppSettingsApiLIZ.onSendAppSettings().onNext(jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.DouyinSettingsWatcher$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }
}
