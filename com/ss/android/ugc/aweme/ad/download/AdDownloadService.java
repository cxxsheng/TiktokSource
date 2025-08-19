package com.ss.android.ugc.aweme.ad.download;

import X.C1555630qTW;
import X.C190U;
import X.C19573211bD;
import X.C19574011bL;
import X.C19576611bl;
import X.C19586611dN;
import X.C19617311iK;
import X.C19617411iL;
import Y.AContinuationS684S0100000_39;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.manager.DownloadInstallHelper;
import com.ss.android.downloadlib.addownload.model.DownloadInstallInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.OrderItem;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService;
import com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import com.ss.android.ugc.aweme.ad.download.utils.DownloadUtils;
import com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService;
import com.ss.android.ugc.aweme.commercialize.event.AdCardClose;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdDownloadService implements IAdDownloadService {
    public static final C19617411iL LIZ = new C19617411iL();
    public static final C19617311iK LIZIZ = new C19617311iK();
    public static volatile AdDownloadService LIZJ;

    public static AdDownloadService LJII() {
        if (LIZJ == null) {
            synchronized (AdDownloadService.class) {
                if (LIZJ == null) {
                    LIZJ = new AdDownloadService();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService
    public final C19573211bD LIZIZ() {
        return new C19573211bD();
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService
    public final C1555630qTW LJ() {
        return new C1555630qTW();
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService
    public final C19576611bl LJFF() {
        C19576611bl c19576611bl = new C19576611bl();
        C19617411iL c19617411iL = LIZ;
        c19617411iL.getClass();
        c19576611bl.LJFF = LIZIZ.getValue(c19617411iL, C19617411iL.LIZ[0]);
        return c19576611bl;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService
    public final C19586611dN LJI(C19574011bL downloadBarParams) {
        Intrinsics.checkNotNullParameter(downloadBarParams, "downloadBarParams");
        return C190U.LIZ(downloadBarParams);
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService
    public final IJsAppDownloadManager createBridgeDownloadHandler(final Context context, final JsDownloadListener jsDownloadListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new IJsAppDownloadManager(context, jsDownloadListener) { // from class: X.11an
            public final JsDownloadListener a;
            public final C19570711ao b;

            @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
            public final void onPause() {
                this.b.LIZLLL();
            }

            @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
            public final void onDestroy() {
                C19570711ao c19570711ao = this.b;
                c19570711ao.LIZLLL();
                DownloadUtils.LIZIZ().removeDownloadCompletedListener(c19570711ao);
                ((HashMap) c19570711ao.LIZIZ).clear();
                ((HashMap) c19570711ao.LIZJ).clear();
                ((HashMap) c19570711ao.LIZLLL).clear();
                c19570711ao.LJ = null;
            }

            @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
            public final void LIZJ() throws JSONException {
                C19570711ao c19570711ao = this.b;
                if (c19570711ao.LIZ != null) {
                    try {
                        JSONArray jSONArrayLIZ = c19570711ao.LIZ(DownloadUtils.LIZLLL().getDownloadPauseTask());
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("task_list", jSONArrayLIZ);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("message", "success");
                        jSONObject2.put("method", "get_download_pause_task");
                        jSONObject2.put("data", jSONObject);
                        c19570711ao.LIZ.sendJsMsg("app_ad_event", jSONObject2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.br.app10", "gdowpauta", "java/lang/Exception", ProfileManager.VERSION);
                        e.getStackTrace();
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
            public final void LIZLLL() throws JSONException {
                C19570711ao c19570711ao = this.b;
                if (c19570711ao.LIZ != null) {
                    try {
                        JSONArray jSONArrayLIZ = c19570711ao.LIZ(DownloadUtils.LIZLLL().getDownloadingTask());
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("task_list", jSONArrayLIZ);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("message", "success");
                        jSONObject2.put("method", "get_downloading_task");
                        jSONObject2.put("data", jSONObject);
                        c19570711ao.LIZ.sendJsMsg("app_ad_event", jSONObject2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.br.app10", "gdow7ta", "java/lang/Exception", ProfileManager.VERSION);
                        e.getStackTrace();
                    }
                }
            }

            public static AdDownloadModel LJI(JSONObject jSONObject) throws JSONException {
                if (jSONObject == null) {
                    return null;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                C19573011bB c19573011bB = new C19573011bB();
                c19573011bB.LJ(jSONObjectOptJSONObject);
                return C19571511aw.LIZ.LIZJ(c19573011bB, null, null, null, null);
            }

            @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
            public final void LIZIZ(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                final JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("task_list");
                C19570711ao c19570711ao = this.b;
                c19570711ao.getClass();
                if (jSONArrayOptJSONArray != null) {
                    final C1515890pRQ c1515890pRQ = new C1515890pRQ(c19570711ao, jSONArrayOptJSONArray);
                    try {
                        final ArrayList arrayList = new ArrayList();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                            DownloadInstallInfo downloadInstallInfo = new DownloadInstallInfo();
                            downloadInstallInfo.setAppPackageName(jSONObject2.optString("pkg_name"));
                            downloadInstallInfo.setVersionName(jSONObject2.optString("version_name"));
                            arrayList.add(downloadInstallInfo);
                        }
                        DownloadUtils.LIZLLL().getDownloadInstallStatus(arrayList, new DownloadInstallHelper.DownloadInstallCallback() { // from class: X.0pRP
                            @Override // com.ss.android.downloadlib.addownload.manager.DownloadInstallHelper.DownloadInstallCallback
                            public final void onInstallQueryComplete(List<? extends DownloadInstallInfo> result) throws JSONException {
                                Intrinsics.checkNotNullParameter(result, "result");
                                if (!CollectionUtils.isEmpty(result) && result.size() == arrayList.size()) {
                                    try {
                                        int length2 = jSONArrayOptJSONArray.length();
                                        for (int i2 = 0; i2 < length2; i2++) {
                                            JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2);
                                            int installStatus = result.get(i2).getInstallStatus();
                                            String str = "";
                                            if (installStatus == DownloadInstallInfo.DOWNLOAD_INSTALL_DEFAULT) {
                                                str = "default";
                                            } else if (installStatus == DownloadInstallInfo.DOWNLOAD_INSTALL_NORMAL) {
                                                str = LiveAudienceAvatarConfig.DEFAULT;
                                            } else if (installStatus == DownloadInstallInfo.DOWNLOAD_INSTALL_UPGRADE) {
                                                str = "upgrade";
                                            }
                                            jSONObject3.put("install_status", str);
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.ut.DownloadUtils$getInstallStatus$1", "onInstallQueryComplete", "java/lang/Exception", ProfileManager.VERSION);
                                        e.getStackTrace();
                                    }
                                    C1515890pRQ c1515890pRQ2 = (C1515890pRQ) c1515890pRQ;
                                    C19570711ao c19570711ao2 = c1515890pRQ2.LIZ;
                                    JSONArray jSONArray = c1515890pRQ2.LIZIZ;
                                    if (c19570711ao2.LIZ != null) {
                                        try {
                                            JSONObject jSONObject4 = new JSONObject();
                                            jSONObject4.put("task_list", jSONArray);
                                            JSONObject jSONObject5 = new JSONObject();
                                            jSONObject5.put("message", "success");
                                            jSONObject5.put("method", "get_install_status");
                                            jSONObject5.put("data", jSONObject4);
                                            c19570711ao2.LIZ.sendJsMsg("app_ad_event", jSONObject5);
                                        } catch (JSONException e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ad.do.br.app10", "lam2dowins2sta16", "org/json/JSONException", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                        }
                                    }
                                }
                            }
                        });
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.ut.DownloadUtils", "gins2sta", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
            public final void cancelDownload(JSONObject jSONObject) throws JSONException {
                boolean z;
                if (jSONObject == null || this.a == null) {
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                AdDownloadModel adDownloadModelLJI = LJI(jSONObject);
                C19570711ao c19570711ao = this.b;
                c19570711ao.getClass();
                if (adDownloadModelLJI != null && jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("force");
                    JSONObject jSONObject2 = new JSONObject();
                    ToolUtils.safePut(jSONObject2, "cancel_source", jSONObjectOptJSONObject.optString("from_scene"));
                    TTDownloader tTDownloaderInst = TTDownloader.inst(c19570711ao.LJ);
                    String downloadUrl = adDownloadModelLJI.getDownloadUrl();
                    if (iOptInt != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tTDownloaderInst.cancel(downloadUrl, z, jSONObject2);
                    ((HashMap) c19570711ao.LIZLLL).put(adDownloadModelLJI.getDownloadUrl(), jSONObjectOptJSONObject);
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
            public final void LIZ(Context context2) {
                C19570711ao c19570711ao = this.b;
                c19570711ao.getClass();
                DownloadUtils.LJFF("onResume download bind, add downloadStatusChangeListener");
                for (Map.Entry entry : ((HashMap) c19570711ao.LIZIZ).entrySet()) {
                    if (entry != null && !TextUtils.isEmpty((CharSequence) entry.getKey()) && entry.getValue() != null) {
                        if (c19570711ao.LIZIZ()) {
                            DownloadUtils.LIZIZ().bind(context2, c19570711ao.LJFF, (DownloadStatusChangeListener) ((HashMap) c19570711ao.LIZJ).get(entry.getKey()), (DownloadModel) entry.getValue());
                        } else if (c19570711ao.LIZJ()) {
                            MiniGameServiceProxy.inst().getService().getTTDownloaderIpcService().bind(context2, c19570711ao.LJFF, (DownloadStatusChangeListener) ((HashMap) c19570711ao.LIZJ).get(entry.getKey()), (DownloadModel) entry.getValue());
                        } else {
                            MiniAppServiceProxy.inst().getService().getTTDownloaderIpcService().bind(context2, c19570711ao.LJFF, (DownloadStatusChangeListener) ((HashMap) c19570711ao.LIZJ).get(entry.getKey()), (DownloadModel) entry.getValue());
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
            public final void unSubscribe(JSONObject jSONObject) throws JSONException {
                if (jSONObject == null) {
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                AdDownloadModel adDownloadModelLJI = LJI(jSONObject);
                C19570711ao c19570711ao = this.b;
                if (c19570711ao.LIZ != null && adDownloadModelLJI != null) {
                    ((HashMap) c19570711ao.LIZIZ).remove(adDownloadModelLJI.getDownloadUrl());
                    if (c19570711ao.LIZIZ()) {
                        DownloadUtils.LIZIZ().unbind(adDownloadModelLJI.getDownloadUrl(), c19570711ao.LJFF);
                    } else if (c19570711ao.LIZJ()) {
                        MiniGameServiceProxy.inst().getService().getTTDownloaderIpcService().unbind(adDownloadModelLJI.getDownloadUrl(), c19570711ao.LJFF);
                    } else {
                        MiniAppServiceProxy.inst().getService().getTTDownloaderIpcService().unbind(adDownloadModelLJI.getDownloadUrl(), c19570711ao.LJFF);
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("message", "success");
                        jSONObject2.put("status", "unsubscribed");
                        jSONObject2.put("appad", jSONObjectOptJSONObject);
                        JsDownloadListener jsDownloadListener2 = c19570711ao.LIZ;
                        if (jsDownloadListener2 != null) {
                            jsDownloadListener2.sendJsMsg("app_ad_event", jSONObject2);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.br.app10", "unsub1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = jsDownloadListener;
                this.b = new C19570711ao(context, jsDownloadListener);
            }

            @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
            public final void LJ(JSONObject jSONObject, C11UZ c11uz) {
                final int iOptInt;
                if (jSONObject != null && jSONObject.optInt("day_num") > 0) {
                    iOptInt = jSONObject.optInt("day_num");
                } else {
                    iOptInt = 7;
                }
                try {
                    Task.callInBackground(new Callable() { // from class: X.11Uc
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return DownloadUtils.LIZLLL().getDataProvider().getRecentUnInstalledModels(iOptInt);
                        }
                    }).continueWith(new AContinuationS684S0100000_39(c11uz, 4), Task.UI_THREAD_EXECUTOR);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.br.adb2", "gaddowli", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
            public final void LJFF(JSONObject jSONObject, C11UZ c11uz) {
                try {
                    Task.callInBackground(new Callable() { // from class: X.11Ub
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return DownloadUtils.LIZLLL().getDownloadManagementManager().getDownloadManagementAppList();
                        }
                    }).continueWith(new AContinuationS684S0100000_39(c11uz, 5), Task.UI_THREAD_EXECUTOR);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.br.adb2", "gdowman3li", "java/lang/Exception", ProfileManager.VERSION);
                    if (c11uz != null) {
                        c11uz.onFailed();
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
            public final void LJII(JSONObject jSONObject, C11UZ c11uz) throws JSONException {
                if (jSONObject == null) {
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                boolean z = false;
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("order_id")) {
                    String strOptString = jSONObjectOptJSONObject.optString("order_id");
                    String strOptString2 = jSONObjectOptJSONObject.optString("biz_type", "ad");
                    long jOptLong = jSONObjectOptJSONObject.optLong("cid");
                    String strOptString3 = jSONObjectOptJSONObject.optString("log_extra");
                    int iOptInt = jSONObjectOptJSONObject.optInt("is_cancel", 0);
                    String strOptString4 = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_EXTRA);
                    OrderItem orderItem = new OrderItem();
                    orderItem.bizType = strOptString2;
                    orderItem.orderId = strOptString;
                    AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
                    builder.setId(jOptLong);
                    builder.setLogExtra(strOptString3);
                    orderItem.downloadModel = builder.build();
                    if (!C1020003s3.LIZIZ(strOptString4)) {
                        try {
                            orderItem.downloadModel.setExtra(new JSONObject(strOptString4));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.br.adb2", "doword", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    if (Intrinsics.areEqual(strOptString2, "scomponent") && orderItem.downloadModel.getExtra() != null) {
                        AdDownloadModel adDownloadModel = orderItem.downloadModel;
                        if (adDownloadModel.getExtra().optInt("is_ad_event", 1) == 1) {
                            z = true;
                        }
                        adDownloadModel.setIsAd(z);
                    }
                    if (iOptInt == 0) {
                        DownloadUtils.LIZLLL().getOrderDownloader().addOrder(orderItem);
                    } else {
                        DownloadUtils.LIZLLL().getOrderDownloader().cancelOrder(orderItem);
                    }
                    c11uz.onSuccess();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0063 A[PHI: r13
              0x0063: PHI (r13v1 org.json.JSONObject) = (r13v0 org.json.JSONObject), (r13v4 org.json.JSONObject), (r13v4 org.json.JSONObject) binds: [B:9:0x0036, B:14:0x0049, B:16:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(android.content.Context r18, org.json.JSONObject r19) throws org.json.JSONException, java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 445
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19570611an.subscribe(android.content.Context, org.json.JSONObject):void");
            }

            @Override // com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager
            public final AdDownloadModel download(Context context2, JSONObject jSONObject) throws JSONException {
                JSONObject jSONObjectOptJSONObject;
                String strOptString;
                DownloadController downloadController;
                String strOptString2;
                String strOptString3;
                AdDownloadEventConfig adDownloadEventConfigLIZLLL;
                AdDownloadEventConfig eventConfig;
                boolean z;
                JSONObject jSONObjectOptJSONObject2;
                DownloadEventConfig downloadEventConfig;
                int iOptInt;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("jsb app ad download, params: ");
                sb.append(jSONObject);
                DownloadUtils.LJFF(StringBuilderCache.release(sb));
                String strOptString4 = null;
                if (jSONObject != null) {
                    jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                } else {
                    jSONObjectOptJSONObject = null;
                }
                C19573011bB c19573011bB = new C19573011bB();
                c19573011bB.LJ(jSONObjectOptJSONObject);
                AdDownloadModel adDownloadModelLIZJ = C19571511aw.LIZ.LIZJ(c19573011bB, null, null, null, null);
                AdDownloadController adDownloadControllerLIZIZ = C19571311au.LIZIZ(c19573011bB);
                JSONObject extra = adDownloadModelLIZJ.getExtra();
                if (extra != null) {
                    strOptString = extra.optString("product_type");
                } else {
                    strOptString = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(strOptString, "live_union");
                if (!zAreEqual || (downloadController = ModelManager.getInstance().getDownloadController(adDownloadModelLIZJ.getId())) == null || !(downloadController instanceof AdDownloadController)) {
                    downloadController = adDownloadControllerLIZIZ;
                }
                if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt("call_scene")) != 0) {
                    adDownloadModelLIZJ.setCallScene(iOptInt);
                }
                if (jSONObject != null) {
                    strOptString2 = jSONObject.optString("tag");
                } else {
                    strOptString2 = null;
                }
                if (Intrinsics.areEqual(strOptString2, "live_ad") && adDownloadModelLIZJ.getId() == 0) {
                    adDownloadModelLIZJ.setId(c19573011bB.hashCode());
                    JSONObject extra2 = adDownloadModelLIZJ.getExtra();
                    if (extra2 == null) {
                        extra2 = new JSONObject();
                    }
                    extra2.put("log_extra", adDownloadModelLIZJ.getLogExtra());
                    adDownloadModelLIZJ.setExtra(extra2);
                }
                if (jSONObject != null) {
                    strOptString3 = jSONObject.optString("tag");
                } else {
                    strOptString3 = null;
                }
                if (Intrinsics.areEqual(strOptString3, "live_ad") && adDownloadModelLIZJ.getId() == 0) {
                    String str = c19573011bB.LJJIIJZLJL;
                    String str2 = c19573011bB.LJJIIZ;
                    AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
                    builder.setClickItemTag(str);
                    builder.setClickButtonTag(str);
                    builder.setRefer(str2);
                    builder.setDownloadScene(0);
                    builder.setIsEnableClickEvent(false);
                    builder.setIsEnableV3Event(true);
                    Intrinsics.checkNotNull(builder);
                    adDownloadEventConfigLIZLLL = C19571211at.LIZLLL(builder);
                } else if (c19573011bB.LJIILL) {
                    if (c19573011bB.LJJIJIIJI == 1) {
                        adDownloadEventConfigLIZLLL = C19571211at.LIZIZ(C19571211at.LIZ, c19573011bB.LJJIIJZLJL, false, true, false, null, c19573011bB.LJJIIZ, null, null, 208);
                    } else {
                        adDownloadEventConfigLIZLLL = C19571211at.LIZIZ(C19571211at.LIZ, c19573011bB.LJJIIJZLJL, false, false, true, null, c19573011bB.LJJIIZ, null, null, 208);
                        if (c19573011bB.LJJIJIIJI == 0) {
                            adDownloadEventConfigLIZLLL.setDownloadScene(0);
                        }
                    }
                } else {
                    String str3 = c19573011bB.LJJIIJZLJL;
                    String str4 = c19573011bB.LJJIIZ;
                    boolean z2 = c19573011bB.LJJIJIIJIL;
                    AdDownloadEventConfig.Builder builder2 = new AdDownloadEventConfig.Builder();
                    builder2.setClickItemTag(str3);
                    builder2.setClickButtonTag(str3);
                    builder2.setRefer(str4);
                    builder2.setDownloadScene(0);
                    builder2.setIsEnableClickEvent(true);
                    builder2.setIsEnableV3Event(z2);
                    Intrinsics.checkNotNull(builder2);
                    adDownloadEventConfigLIZLLL = C19571211at.LIZLLL(builder2);
                }
                if (zAreEqual && (downloadEventConfig = ModelManager.getInstance().getDownloadEventConfig(adDownloadModelLIZJ.getId())) != null && (downloadEventConfig instanceof AdDownloadEventConfig)) {
                    eventConfig = (AdDownloadEventConfig) downloadEventConfig;
                } else {
                    eventConfig = adDownloadEventConfigLIZLLL;
                }
                if (jSONObjectOptJSONObject != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("extParam")) != null) {
                    String strOptString5 = jSONObjectOptJSONObject2.optString("refer");
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("ad_extra_data");
                    eventConfig.setExtraEventObject(new C19568111aO((AwemeRawAd) null, strOptString5, jSONObjectOptJSONObject3));
                    if (StringExtKt.isNotNullOrEmpty(strOptString5)) {
                        eventConfig.setRefer(strOptString5);
                    }
                    eventConfig.setExtraEventObject(jSONObjectOptJSONObject3);
                }
                if (jSONObject != null) {
                    strOptString4 = jSONObject.optString("tag");
                }
                if (Intrinsics.areEqual(strOptString4, "live_ad")) {
                    eventConfig.setDownloadScene(0);
                }
                C19570811ap.LIZ(c19573011bB, adDownloadModelLIZJ);
                Intrinsics.checkNotNullParameter(eventConfig, "eventConfig");
                JSONObject jSONObjectLIZIZ = C19572911bA.LIZIZ(c19573011bB, adDownloadModelLIZJ, eventConfig.getDownloadScene());
                jSONObjectLIZIZ.put("from", "bridge");
                jSONObjectLIZIZ.put("is_landing_page_ad", c19573011bB.LJJIJ ? 1 : 0);
                IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                if (iAppLogDepend != null) {
                    iAppLogDepend.onEventV3Json("ad_download_check", jSONObjectLIZIZ);
                }
                C19570711ao c19570711ao = this.b;
                c19570711ao.getClass();
                if (c19573011bB.LJJIJ) {
                    String str5 = c19573011bB.LJI;
                    DownloadStatusChangeListener c11q6 = (DownloadStatusChangeListener) ((HashMap) c19570711ao.LIZJ).get(str5);
                    if (c11q6 == null) {
                        c11q6 = new C11Q6(c19570711ao, adDownloadModelLIZJ, jSONObjectOptJSONObject);
                        ((HashMap) c19570711ao.LIZJ).put(str5, c11q6);
                    }
                    AdDownloadModel adDownloadModelLIZJ2 = C19571511aw.LIZ.LIZJ(c19573011bB, str5, null, null, null);
                    C19570811ap.LIZ(c19573011bB, adDownloadModelLIZJ2);
                    DownloadUtils.LJ().tryStartDownload(context2, (String) null, c19573011bB.LJJI, (DownloadModel) adDownloadModelLIZJ2, (DownloadEventConfig) eventConfig, downloadController, c11q6, c19570711ao.LJFF, true);
                    z = false;
                } else {
                    if (!((HashMap) c19570711ao.LIZIZ).containsKey(adDownloadModelLIZJ.getDownloadUrl())) {
                        ((HashMap) c19570711ao.LIZIZ).put(adDownloadModelLIZJ.getDownloadUrl(), adDownloadModelLIZJ);
                    }
                    AdXPlayerService.Companion.get().trackDownLoadInner();
                    CommercializeGlueService.LJJIFFI().LJIJI(2, context2);
                    DownloadStatusChangeListener downloadStatusChangeListener = (DownloadStatusChangeListener) ((HashMap) c19570711ao.LIZJ).get(adDownloadModelLIZJ.getDownloadUrl());
                    if (c19570711ao.LIZIZ()) {
                        DownloadUtils.LIZIZ().bind(context2, c19570711ao.LJFF, downloadStatusChangeListener, adDownloadModelLIZJ);
                    } else if (c19570711ao.LIZJ()) {
                        MiniGameServiceProxy.inst().getService().getTTDownloaderIpcService().bind(context2, c19570711ao.LJFF, downloadStatusChangeListener, adDownloadModelLIZJ);
                    } else {
                        MiniAppServiceProxy.inst().getService().getTTDownloaderIpcService().bind(context2, c19570711ao.LJFF, downloadStatusChangeListener, adDownloadModelLIZJ);
                    }
                    if (c19570711ao.LIZIZ()) {
                        z = false;
                        DownloadUtils.LIZIZ().action(adDownloadModelLIZJ.getDownloadUrl(), adDownloadModelLIZJ.getId(), 2, eventConfig, downloadController);
                    } else {
                        z = false;
                        if (c19570711ao.LIZJ()) {
                            MiniGameServiceProxy.inst().getService().getTTDownloaderIpcService().action(adDownloadModelLIZJ.getDownloadUrl(), adDownloadModelLIZJ.getId(), 2, eventConfig, downloadController);
                        } else {
                            MiniAppServiceProxy.inst().getService().getTTDownloaderIpcService().action(adDownloadModelLIZJ.getDownloadUrl(), adDownloadModelLIZJ.getId(), 2, eventConfig, downloadController);
                        }
                    }
                }
                if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.optBoolean("disable_close_card", z)) {
                    EventBusWrapper.post(new AdCardClose(-1));
                }
                return adDownloadModelLIZJ;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService
    public final void LIZJ(Context context, String str, String str2, String str3, JSONObject jSONObject, boolean z) {
        DownloadUtils.LJI(context, str, str2, str3, jSONObject, z, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a3 A[SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, org.json.JSONObject r26, java.lang.String r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.download.AdDownloadService.LIZ(android.content.Context, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject, java.lang.String):void");
    }
}
