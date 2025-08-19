package com.ss.android.ugc.aweme.launcher.config.impl;

import X.AbstractC597202El;
import X.C02EK;
import X.C02F8;
import X.C02FB;
import X.C597402En;
import X.C610502Jo;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ChannelUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.datacenter.init.IABMockInitConfig;
import com.bytedance.ies.abmock.debugtool.mock.ConfigMock;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.sdk.app.ABVidStrategyExp;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ABMockCacheOpt;
import com.ss.android.ugc.aweme.experiment.ABMockCacheWithVid;
import com.ss.android.ugc.aweme.experiment.ABMockInterceptFeatureAb;
import com.ss.android.ugc.aweme.experiment.ABMockRemoveUselessVid;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ABMockInitConfigImpl implements IABMockInitConfig {
    public static ABMockInitConfigImpl LJIIIZ() {
        return new ABMockInitConfigImpl();
    }

    @Override // com.bytedance.ies.abmock.datacenter.init.IABMockInitConfig
    public final void LJFF() {
    }

    @Override // com.bytedance.ies.abmock.datacenter.init.IABMockInitConfig
    public final int LIZ() {
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        return 1;
    }

    @Override // com.bytedance.ies.abmock.datacenter.init.IABMockInitConfig
    public final boolean LIZIZ() {
        return ABMockCacheOpt.LIZ();
    }

    @Override // com.bytedance.ies.abmock.datacenter.init.IABMockInitConfig
    public final C597402En LIZLLL() {
        return new AbstractC597202El() { // from class: X.02Eo
            @Override // X.InterfaceC610702Jq
            public final void LJII() {
            }
        };
    }

    @Override // com.bytedance.ies.abmock.datacenter.init.IABMockInitConfig
    public final C02FB LJI() {
        return new C02F8() { // from class: X.02FA
            @Override // X.InterfaceC611002Jt
            public final void LJII() {
            }
        };
    }

    @Override // com.bytedance.ies.abmock.datacenter.init.IABMockInitConfig
    public final Application getApplication() {
        return ApplicationHolder.getApplication();
    }

    @Override // com.bytedance.ies.abmock.datacenter.init.IABMockInitConfig
    public final C02EK getProvider() {
        return new C610502Jo() { // from class: X.0j40
            public Boolean LIZ;
            public Boolean LIZIZ;

            @Override // X.C02EK
            public final ConfigMock LIZJ() {
                return ConfigMock.INSTANCE;
            }

            @Override // X.C610502Jo, X.C02EK
            public final boolean LJII() {
                return ABVidStrategyExp.LIZIZ();
            }

            @Override // X.C610502Jo, X.C02EK
            public final String LIZ() {
                String curUserId = AccountProxyService.userService().getCurUserId();
                if (curUserId == null) {
                    return "";
                }
                return curUserId;
            }

            @Override // X.C610502Jo, X.C02EK
            public final boolean LIZIZ() {
                if (ABVidStrategyExp.LIZ() == 1 || ABVidStrategyExp.LIZ() == 2) {
                    return true;
                }
                return false;
            }

            @Override // X.C02EK
            public final boolean LJ() {
                if (this.LIZIZ == null) {
                    this.LIZIZ = Boolean.valueOf(StringUtils.equal(AppContextManager.INSTANCE.getChannel(), "lark_inhouse"));
                }
                if (!this.LIZIZ.booleanValue()) {
                    if (this.LIZ == null) {
                        this.LIZ = Boolean.valueOf(StringUtils.equal(AppContextManager.INSTANCE.getChannel(), "release_test"));
                    }
                    if (!this.LIZ.booleanValue() && !ChannelUtils.isPerformanceTest() && !StringUtils.equal(AppContextManager.INSTANCE.getChannel(), "performance_test")) {
                        return false;
                    }
                    return true;
                }
                return true;
            }

            @Override // X.C610502Jo, X.C02EK
            public final void LJI(String str) {
                TeaAgent.setAbSDKVersion(str);
            }

            @Override // X.C610502Jo, X.C02EK
            public final void LIZLLL(String str, String str2) {
                List listAsList;
                Object[] objArr = (Object[]) SettingsManager.getInstance().getValueSafely("upload_key_list", String[].class, C1270740j41.LIZ);
                if (objArr != null && (listAsList = Arrays.asList(objArr)) != null && listAsList.contains(str)) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("key", str);
                    eventMapBuilderNewBuilder.appendParam("msg", str2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("abmockGetValueByKey", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.launcher.config.impl.ABMockInitConfigImpl", "com.ss.android.ugc.aweme.launcher.config.impl.ABMockInitConfigImpl$ProviderImpl", "traceGetValueByKey", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                }
            }

            @Override // X.C610502Jo, X.C02EK
            public final void LJFF(String str, String str2) throws JSONException {
                if (str2 == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("params_for_special", "abtest_ab_sdk");
                    jSONObject.put("ab_sdk_version_v2", str2);
                    if (str != null) {
                        if (str.isEmpty()) {
                            return;
                        } else {
                            jSONObject.put("trigger_vid", str);
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lau1.con1.im.abm4", "exp3vid3ne", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("abtest_ab_sdk_vid_exposure", jSONObject, "com.ss.android.ugc.aweme.launcher.config.impl.ABMockInitConfigImpl", "com.ss.android.ugc.aweme.launcher.config.impl.ABMockInitConfigImpl$ProviderImpl", "exposeVidsNew", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            }
        };
    }

    @Override // com.bytedance.ies.abmock.datacenter.init.IABMockInitConfig
    public final boolean LIZJ() {
        return ((Boolean) ABMockInterceptFeatureAb.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.ies.abmock.datacenter.init.IABMockInitConfig
    public final boolean LJ() {
        return ((Boolean) ABMockCacheWithVid.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.ies.abmock.datacenter.init.IABMockInitConfig
    public final boolean LJII() {
        return ((Boolean) ABMockRemoveUselessVid.LIZ.getValue()).booleanValue();
    }

    public static IABMockInitConfig LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IABMockInitConfig.class, false);
        if (serviceFromMap != null) {
            return (IABMockInitConfig) serviceFromMap;
        }
        return new ABMockInitConfigImpl();
    }
}
