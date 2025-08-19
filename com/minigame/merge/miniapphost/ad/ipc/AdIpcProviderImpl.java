package com.minigame.merge.miniapphost.ad.ipc;

import X.C21555219Hf;
import X.C21556219Hp;
import X.C486280IvP;
import X.InterfaceC1757440vj1;
import X.InterfaceC21555519Hi;
import X.InterfaceC21555619Hj;
import X.InterfaceC21555719Hk;
import X.InterfaceC21555919Hm;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.minigame.merge.miniapphost.ad.ipc.AdIpcDownloadModel;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.excitingvideo.model.ExcitingDownloadAdEventModel;
import com.ss.android.excitingvideo.track.TrackEventModel;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdIpcProviderImpl implements AdIpcProvider {
    @Override // com.minigame.merge.miniapphost.ad.ipc.AdIpcProvider
    public void onTrackEvent(JSONObject jSONObject) {
        InterfaceC21555719Hk.LIZ.onTrackEvent(TrackEventModel.fromJson(jSONObject));
    }

    @Override // com.minigame.merge.miniapphost.ad.ipc.AdIpcProvider
    public void adTrackUrls(List<String> list, JSONObject jSONObject) {
        InterfaceC1757440vj1.LIZ.adTrackUrls(list, jSONObject);
    }

    @Override // com.minigame.merge.miniapphost.ad.ipc.AdIpcProvider
    public void preload(String str, List<String> list) {
        InterfaceC21555619Hj.LIZ.preload(str, list);
    }

    @Override // com.minigame.merge.miniapphost.ad.ipc.AdIpcProvider
    public void logAdEventV3(String str, JSONObject jSONObject) {
        C21555219Hf c21555219Hf = InterfaceC21555519Hi.LIZ;
        Application application = BdpBaseApp.getApplication();
        InterfaceC21555919Hm interfaceC21555919Hm = c21555219Hf.LIZ;
        if (interfaceC21555919Hm != null) {
            interfaceC21555919Hm.onAdEventV3(application, str, jSONObject);
        }
    }

    @Override // com.minigame.merge.miniapphost.ad.ipc.AdIpcProvider
    public void cancelAdDownload(JSONObject jSONObject, IpcBaseCallback<AdIpcDownloadModel> ipcBaseCallback) throws JSONException {
        AdDownloadModel adDownloadModelLIZ = LIZ(jSONObject, ipcBaseCallback);
        if (adDownloadModelLIZ == null) {
            return;
        }
        TTDownloader.inst(BdpBaseApp.getApplication()).cancel(adDownloadModelLIZ.getDownloadUrl(), true);
        if (ipcBaseCallback != null) {
            ipcBaseCallback.onResponse(8, null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.downloadad.api.download.AdDownloadModel LIZ(org.json.JSONObject r8, com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback r9) throws org.json.JSONException {
        /*
            com.ss.android.downloadad.api.download.AdDownloadModel r7 = com.ss.android.downloadad.api.download.AdDownloadModel.fromJson(r8)
            r6 = 1
            if (r7 == 0) goto L27
            org.json.JSONObject r5 = r7.getExtra()
            if (r5 != 0) goto L12
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
        L12:
            java.lang.String r0 = "subprocess"
            r5.put(r0, r6)     // Catch: org.json.JSONException -> L18
            goto L24
        L18:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.mi.me.min1.ad.uti.tta"
            java.lang.String r0 = "apsub9fla"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L24:
            r7.setExtra(r5)
        L27:
            X.19Hn r0 = X.C21556219Hp.LIZ
            r5 = 0
            java.lang.String r3 = "AdIpcProviderImpl"
            if (r0 == 0) goto L4e
            if (r7 != 0) goto L51
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.String r0 = "hostProcessAdDownloadModel error downloadModel is null"
            r1[r5] = r0
            com.tt.miniapphost.AppBrandLogger.e(r3, r1)
        L39:
            r2 = 0
            if (r9 == 0) goto L41
            r0 = 9
            r9.onResponse(r0, r2, r2)
        L41:
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "TextUtils.isEmpty(downloadUrl) || TextUtils.isEmpty(adDownloadOperateType). callData: "
            r1[r5] = r0
            r1[r6] = r8
            com.bytedance.bdp.appbase.base.log.BdpLogger.logOrToast(r3, r1)
            return r2
        L4e:
            if (r7 == 0) goto L39
            goto L93
        L51:
            X.19Hl r0 = (X.C21555819Hl) r0
            X.19Hc r0 = r0.LIZ
            r0.getClass()
            com.ss.android.download.api.model.DeepLink r4 = r7.getDeepLink()
            if (r4 == 0) goto L93
            java.lang.String r0 = r4.getOpenUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L93
            java.lang.String r0 = r4.getOpenUrl()
            java.lang.String r2 = "__back_url__"
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L93
            java.lang.String r1 = r4.getOpenUrl()
            java.lang.String r0 = X.C12XN.LIZ
            java.lang.String r0 = r1.replace(r2, r0)
            r4.setOpenUrl(r0)
            com.ss.android.ugc.aweme.minigame.merge.MiniGameService r0 = com.ss.android.ugc.aweme.minigame.merge.MiniGameService.inst()
            com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend r2 = r0.getBaseLibDepend()
            Y.ARunnableS371S0100000_35 r1 = new Y.ARunnableS371S0100000_35
            r0 = 24
            r1.<init>(r7, r0)
            r2.callInBackground(r1)
        L93:
            java.lang.String r0 = r7.getDownloadUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L39
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapphost.ad.ipc.AdIpcProviderImpl.LIZ(org.json.JSONObject, com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback):com.ss.android.downloadad.api.download.AdDownloadModel");
    }

    @Override // com.minigame.merge.miniapphost.ad.ipc.AdIpcProvider
    public void bindAdDownload(JSONObject jSONObject, int i, final IpcBaseCallback<AdIpcDownloadModel> ipcBaseCallback) throws JSONException {
        AdDownloadModel adDownloadModelLIZ = LIZ(jSONObject, ipcBaseCallback);
        if (adDownloadModelLIZ == null) {
            return;
        }
        TTDownloader.inst(BdpBaseApp.getApplication()).bind(i, new DownloadStatusChangeListener() { // from class: X.19Hw
            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onIdle() {
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(1, null, null);
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(5, null, AdIpcDownloadModel.LIZ(downloadShortInfo));
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(7, null, AdIpcDownloadModel.LIZ(downloadShortInfo));
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onInstalled(DownloadShortInfo downloadShortInfo) {
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(6, null, AdIpcDownloadModel.LIZ(downloadShortInfo));
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(2, null, null);
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i2) {
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    AdIpcDownloadModel adIpcDownloadModelLIZ = AdIpcDownloadModel.LIZ(downloadShortInfo);
                    if (adIpcDownloadModelLIZ != null) {
                        adIpcDownloadModelLIZ.h = i2;
                    }
                    ipcBaseCallback2.onResponse(3, null, adIpcDownloadModelLIZ);
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i2) {
                IpcBaseCallback ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    AdIpcDownloadModel adIpcDownloadModelLIZ = AdIpcDownloadModel.LIZ(downloadShortInfo);
                    if (adIpcDownloadModelLIZ != null) {
                        adIpcDownloadModelLIZ.h = i2;
                    }
                    ipcBaseCallback2.onResponse(4, null, adIpcDownloadModelLIZ);
                }
            }
        }, adDownloadModelLIZ);
        if (ipcBaseCallback != null) {
            ipcBaseCallback.onResponse(8, null, null);
        }
    }

    @Override // com.minigame.merge.miniapphost.ad.ipc.AdIpcProvider
    public void unbindAdDownload(JSONObject jSONObject, int i, IpcBaseCallback<AdIpcDownloadModel> ipcBaseCallback) throws JSONException {
        AdDownloadModel adDownloadModelLIZ = LIZ(jSONObject, ipcBaseCallback);
        if (adDownloadModelLIZ == null) {
            return;
        }
        TTDownloader.inst(BdpBaseApp.getApplication()).unbind(adDownloadModelLIZ.getDownloadUrl(), i);
        if (ipcBaseCallback != null) {
            ipcBaseCallback.onResponse(8, null, null);
        }
    }

    @Override // com.minigame.merge.miniapphost.ad.ipc.AdIpcProvider
    public void startLive(String str, String str2, String str3, String str4) {
        Context contextLIZIZ = C486280IvP.LIZIZ();
        if (contextLIZIZ == null) {
            BdpLogger.i("AdIpcProviderImpl", "host activity is null");
            contextLIZIZ = BdpBaseApp.getApplication();
        }
        IpcCallback ipcCallback = new IpcCallback() { // from class: X.0x6l
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
            }
        };
        Activity activityLIZJ = C21556219Hp.LIZJ(contextLIZIZ);
        if (activityLIZJ != null) {
            contextLIZIZ = activityLIZJ;
        }
        Intent intent = new Intent(contextLIZIZ, (Class<?>) AdIpcActivity.class);
        if (!(contextLIZIZ instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("key.action", 1);
        intent.putExtra("from_app_id", str3);
        intent.putExtra("from_unique_id", str4);
        intent.putExtra("key.ad.live.data", str);
        intent.putExtra("key.data", str2);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, ipcCallback);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(contextLIZIZ, intent);
    }

    @Override // com.minigame.merge.miniapphost.ad.ipc.AdIpcProvider
    public void adDownload(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, IpcBaseCallback<AdIpcDownloadModel> ipcBaseCallback) throws JSONException {
        AdDownloadEventConfig adDownloadEventConfigBuild;
        AdDownloadController adDownloadControllerBuild;
        AdDownloadModel adDownloadModelLIZ = LIZ(jSONObject, ipcBaseCallback);
        if (adDownloadModelLIZ == null) {
            return;
        }
        BdpLogger.d("TTAdUtils", jSONObject2);
        if (jSONObject2 != null) {
            ExcitingDownloadAdEventModel excitingDownloadAdEventModelFromJson = ExcitingDownloadAdEventModel.fromJson(jSONObject2);
            AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
            builder.setClickButtonTag(excitingDownloadAdEventModelFromJson.getClickButtonTag());
            builder.setClickStartLabel(excitingDownloadAdEventModelFromJson.getClickStartLabel());
            builder.setClickPauseLabel(excitingDownloadAdEventModelFromJson.getClickPauseLabel());
            builder.setClickContinueLabel(excitingDownloadAdEventModelFromJson.getClickContinueLabel());
            builder.setClickInstallLabel(excitingDownloadAdEventModelFromJson.getClickInstallLabel());
            builder.setClickOpenLabel(excitingDownloadAdEventModelFromJson.getClickOpenLabel());
            builder.setClickTag(excitingDownloadAdEventModelFromJson.getClickTag());
            builder.setClickItemTag(excitingDownloadAdEventModelFromJson.getClickItemTag());
            builder.setClickStartTag(excitingDownloadAdEventModelFromJson.getClickStartTag());
            builder.setClickPauseTag(excitingDownloadAdEventModelFromJson.getClickPauseTag());
            builder.setClickContinueTag(excitingDownloadAdEventModelFromJson.getClickContinueTag());
            builder.setClickInstallTag(excitingDownloadAdEventModelFromJson.getClickInstallTag());
            builder.setClickOpenTag(excitingDownloadAdEventModelFromJson.getClickOpenTag());
            builder.setIsEnableClickEvent(excitingDownloadAdEventModelFromJson.isEnableClickEvent());
            builder.setIsEnableNoChargeClickEvent(excitingDownloadAdEventModelFromJson.isEnableNoChargeClickEvent());
            builder.setIsEnableV3Event(excitingDownloadAdEventModelFromJson.isEnableV3Event());
            builder.setExtraEventObject(excitingDownloadAdEventModelFromJson.getExtraEventObject());
            builder.setRefer(excitingDownloadAdEventModelFromJson.getClickRefer());
            builder.hasShowPkgInfo(excitingDownloadAdEventModelFromJson.getHasShowPkgInfo());
            builder.setAppPkgInfo(excitingDownloadAdEventModelFromJson.getAppPkgInfo());
            builder.setStorageDenyLabel(jSONObject2.optString("tt.ad.key.storage.deny.label"));
            adDownloadEventConfigBuild = builder.build();
        } else {
            AdDownloadEventConfig.Builder builder2 = new AdDownloadEventConfig.Builder();
            builder2.setClickButtonTag("landing_ad");
            builder2.setClickItemTag("landing_ad");
            builder2.setClickContinueLabel("click_continue");
            builder2.setClickInstallLabel("click_install");
            builder2.setClickPauseLabel("click_pause");
            adDownloadEventConfigBuild = builder2.build();
        }
        BdpLogger.d("TTAdUtils", jSONObject3);
        if (jSONObject3 == null) {
            adDownloadControllerBuild = null;
        } else {
            AdDownloadController.Builder builder3 = new AdDownloadController.Builder();
            builder3.setLinkMode(jSONObject3.optInt("tt.ad.key.auto.open"));
            builder3.setDownloadMode(jSONObject3.optInt("tt.ad.key.download.mode"));
            builder3.setIsEnableBackDialog(jSONObject3.optBoolean("tt.ad.key.is.enable.back.dialog"));
            adDownloadControllerBuild = builder3.build();
        }
        TTDownloader.inst(BdpBaseApp.getApplication()).action(adDownloadModelLIZ.getDownloadUrl(), adDownloadModelLIZ.getId(), 2, adDownloadEventConfigBuild, adDownloadControllerBuild, adDownloadModelLIZ);
        if (ipcBaseCallback != null) {
            ipcBaseCallback.onResponse(8, null, null);
        }
    }

    @Override // com.minigame.merge.miniapphost.ad.ipc.AdIpcProvider
    public void logAdEvent(String str, String str2, long j, long j2, String str3, JSONObject jSONObject, int i) {
        InterfaceC21555519Hi.LIZ.onAdEvent(BdpBaseApp.getApplication(), str, str2, j, j2, str3, jSONObject, i);
    }
}
