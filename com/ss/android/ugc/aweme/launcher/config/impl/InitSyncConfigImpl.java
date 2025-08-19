package com.ss.android.ugc.aweme.launcher.config.impl;

import X.C02KZ;
import X.InterfaceC611702Ka;
import X.InterfaceC611802Kb;
import X.InterfaceC612002Kd;
import X.InterfaceC612102Ke;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.abmock.ConfigSyncRequestManager;
import com.bytedance.ies.abmock.sync.config.IInitSyncConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.legoImp.task.SaveUNotifyFetchRemotePluginTask;
import com.ss.android.ugc.aweme.legoImp.task.SaveUNotifyLoadRemotePatchTask;
import com.ss.android.ugc.aweme.setting.api.SettingApi;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public class InitSyncConfigImpl implements IInitSyncConfig {
    public static InitSyncConfigImpl LJI() {
        return new InitSyncConfigImpl();
    }

    @Override // com.bytedance.ies.abmock.sync.config.IInitSyncConfig
    public final InterfaceC612002Kd LIZ() {
        return new InterfaceC612002Kd() { // from class: X.0jgm
            @Override // X.InterfaceC612002Kd
            public final String LIZ(String str, String str2) {
                this.LIZ.getClass();
                SettingApi settingApi = (SettingApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(SettingApi.class);
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                String strLJI = C0IJF.LJIIL().LJI(applicationContext, "last_setting_version", "");
                int iLIZJ = C453690Hjw.LIZJ(applicationContext, TokenCert.with("bpea-getSimOperator_params_abtest"));
                try {
                    return settingApi.queryV3Setting((String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl.2
                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return 0;
                        }
                    }).second, C446150HUs.LIZ(), iLIZJ, strLJI, ConfigSyncRequestManager.INSTANCE.getLastSyncConfigFinishTime(), str, str2).get();
                } catch (InterruptedException | ExecutionException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lau1.con1.im.ini6", "lam2consynet4", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
        };
    }

    @Override // com.bytedance.ies.abmock.sync.config.IInitSyncConfig
    public final InterfaceC611802Kb LIZIZ() {
        return new InterfaceC611802Kb() { // from class: X.02Kn
            @Override // X.InterfaceC611802Kb
            public final void LIZ(int i, long j, String str) {
                HashMap map = new HashMap();
                map.put("task_type", String.valueOf(i));
                map.put("task_id", str);
                map.put("timestamp", String.valueOf(j));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("settings_sync_ignore", map, "com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl", "com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl$1", "traceIgnoreLog", "(Ljava/lang/String;IJ)V", "0");
            }

            @Override // X.InterfaceC611802Kb
            public final void LIZIZ(int i, long j, String str) {
                HashMap map = new HashMap();
                map.put("task_type", String.valueOf(i));
                map.put("task_id", str);
                map.put("timestamp", String.valueOf(j));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("settings_sync_verify", map, "com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl", "com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl$1", "traceSuccessLog", "(Ljava/lang/String;IJ)V", "0");
            }
        };
    }

    @Override // com.bytedance.ies.abmock.sync.config.IInitSyncConfig
    public final C02KZ LIZJ() {
        return new C02KZ() { // from class: X.02Kr
            @Override // X.C02KZ
            public final void LIZIZ(long j, String str) {
                HashMap map = new HashMap();
                map.put("trigger_scene", "byte_sync");
                map.put("status", "failed");
                map.put("task_id", str);
                map.put("timestamp", String.valueOf(j));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("setting_request_trace", map, "com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl", "com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl$3", "onError", "(Ljava/lang/String;J)V", "0");
            }

            @Override // X.C02KZ
            public final void onSuccess(String str, long j) {
                HashMap map = new HashMap();
                map.put("trigger_scene", "byte_sync");
                map.put("status", "success");
                map.put("task_id", str);
                map.put("timestamp", String.valueOf(j));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("setting_request_trace", map, "com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl", "com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl$3", "onSuccess", "(Ljava/lang/String;J)V", "0");
            }
        };
    }

    @Override // com.bytedance.ies.abmock.sync.config.IInitSyncConfig
    public final InterfaceC611702Ka LIZLLL() {
        return new InterfaceC611702Ka() { // from class: X.02Km
            @Override // X.InterfaceC611702Ka
            public final boolean LIZ(C02KW c02kw) {
                this.LIZ.getClass();
                if (ConfigSyncRequestManager.INSTANCE.shouldRequest(c02kw.LIZJ)) {
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    int appId = appContextManager.getAppId();
                    String tweakedChannel = appContextManager.getTweakedChannel();
                    String str = Build.BRAND;
                    String serverDeviceId = TeaAgent.getServerDeviceId();
                    String str2 = Build.MODEL;
                    String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
                    String strSubstring = Build.VERSION.RELEASE;
                    if (strSubstring != null && strSubstring.length() > 10) {
                        strSubstring = strSubstring.substring(0, 10);
                    }
                    String versionName = appContextManager.getVersionName();
                    String strValueOf2 = String.valueOf(appContextManager.getUpdateVersionCode());
                    String strValueOf3 = String.valueOf(appContextManager.getVersionCode());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(appId);
                    sb.append(";");
                    sb.append(tweakedChannel);
                    sb.append(";");
                    sb.append(str);
                    sb.append(";");
                    sb.append(serverDeviceId);
                    sb.append(";");
                    sb.append("android");
                    sb.append(";");
                    sb.append(str2);
                    sb.append(";");
                    sb.append(strValueOf);
                    sb.append(";");
                    sb.append(strSubstring);
                    sb.append(";");
                    sb.append(strValueOf2);
                    sb.append(";");
                    sb.append(strValueOf3);
                    sb.append(";");
                    sb.append(versionName);
                    String lowerCase = StringBuilderCache.release(sb).toLowerCase(Locale.getDefault());
                    String strMd5Hex = DigestUtils.md5Hex(lowerCase);
                    if (strMd5Hex != null && strMd5Hex.equals(c02kw.LJ)) {
                        HashMap map = new HashMap();
                        map.put("task_type", String.valueOf(3));
                        map.put("task_id", c02kw.LIZ);
                        map.put("timestamp", String.valueOf(c02kw.LIZJ));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("settings_sync_verify", map, "com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl", "com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl", "lambda$getDynamicConfigSyncListener$2", "(Lcom/bytedance/ies/abmock/sync/DynamicCoverSyncEntity;)Z", "0");
                        return true;
                    }
                    HashMap map2 = new HashMap();
                    map2.put("task_type", String.valueOf(3));
                    map2.put("task_id", c02kw.LIZ);
                    map2.put("timestamp", String.valueOf(c02kw.LIZJ));
                    map2.put("invalid_type", "params");
                    map2.put("clientParams", lowerCase);
                    if (strMd5Hex == null) {
                        strMd5Hex = "";
                    }
                    map2.put("client_params_Md5", strMd5Hex);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("settings_sync_ignore", map2, "com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl", "com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl", "lambda$getDynamicConfigSyncListener$2", "(Lcom/bytedance/ies/abmock/sync/DynamicCoverSyncEntity;)Z", "0");
                    return false;
                }
                HashMap map3 = new HashMap();
                map3.put("task_type", String.valueOf(3));
                map3.put("task_id", c02kw.LIZ);
                map3.put("timestamp", String.valueOf(c02kw.LIZJ));
                map3.put("invalid_type", "timestamp");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("settings_sync_ignore", map3, "com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl", "com.ss.android.ugc.aweme.launcher.config.impl.InitSyncConfigImpl", "lambda$getDynamicConfigSyncListener$2", "(Lcom/bytedance/ies/abmock/sync/DynamicCoverSyncEntity;)Z", "0");
                return false;
            }
        };
    }

    @Override // com.bytedance.ies.abmock.sync.config.IInitSyncConfig
    public final InterfaceC612102Ke LJ() {
        return new InterfaceC612102Ke() { // from class: X.02Ko
            @Override // X.InterfaceC612102Ke
            public final void LIZIZ(String str) {
                Lego.Transaction transaction = Lego.INSTANCE.transaction();
                transaction.add((LegoTask) new SaveUNotifyLoadRemotePatchTask(str));
                transaction.add((LegoTask) new SaveUNotifyFetchRemotePluginTask(str));
                transaction.commit();
            }
        };
    }

    public static IInitSyncConfig LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInitSyncConfig.class, false);
        if (serviceFromMap != null) {
            return (IInitSyncConfig) serviceFromMap;
        }
        return new InitSyncConfigImpl();
    }
}
