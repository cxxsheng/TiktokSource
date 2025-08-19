package com.ss.android.ugc.aweme.miniapp.bdp.service.share;

import android.app.Activity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.miniapp_api.depend.IConstantDepend;
import com.ss.android.ugc.aweme.miniapp_api.model.params.CutSameParam;
import com.ss.android.ugc.aweme.miniapp_api.model.params.MainProcessProxyParam;
import com.ss.android.ugc.aweme.port.in.IAVShootMobService;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.tt.miniapp.business.media.cut.AbsClipManager;
import com.tt.miniapphost.process.HostProcessBridge;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import com.tt.option.share.ShareInfoModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class VideoShareHelper {
    public static final VideoShareHelper LIZ = new VideoShareHelper();
    public static long LIZIZ;

    public static void LJFF(Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        BdpPool.runOnMain(new ALambdaS560S0200000_35(activity, intent, 51));
    }

    public final void LJ(Activity activity, ShareInfoModel shareInfoModel, BdpShareCallback bdpShareCallback, BdpShareCallback bdpShareCallback2) throws JSONException {
        Map<String, String> shootCommonParams;
        if (!TextUtils.equals(UGCMonitor.TYPE_VIDEO, shareInfoModel.innerChannel)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not video channel share , channel =  ");
            sb.append(shareInfoModel.innerChannel);
            BdpLogger.e("VideoShareHelper", StringBuilderCache.release(sb));
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.addFlags(268435456);
        LIZ(activity, shareInfoModel, intent, 2, false);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("openVideoRecord, creationId = ");
        sb2.append(string);
        BdpLogger.d("VideoShareHelper", StringBuilderCache.release(sb2));
        intent.putExtra("creation_id", string);
        intent.putExtra("shoot_way", "mp_record");
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new VideoShareHelper$fillCrossProcessCallBack$1(bdpShareCallback, bdpShareCallback2));
        intent.putExtra("proxy_type", 1);
        intent.putExtra("call_time", System.currentTimeMillis());
        LJFF(activity, intent);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("shoot_way", "mp_record");
        jSONObject.put("creation_id", string);
        IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
        if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin != null) {
            IAVShootMobService shootMobService = iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.getShootMobService();
            if (shootMobService != null) {
                shootCommonParams = shootMobService.getShootCommonParams();
            } else {
                shootCommonParams = null;
            }
            ExtensionsKt.putAll(jSONObject, shootCommonParams);
        }
        HostProcessBridge.logEvent("shoot", jSONObject);
    }

    public final boolean LIZJ(Activity activity, ShareInfoModel shareInfoModel, BdpShareCallback bdpShareCallback, BdpShareCallback bdpShareCallback2) throws IllegalStateException, JSONException, IOException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
        if (shareInfoModel.getExtra().hasClip()) {
            return true;
        }
        LIZIZ = SystemClock.elapsedRealtime();
        if (!TextUtils.isEmpty(shareInfoModel.getExtraString())) {
            String videoPath = shareInfoModel.getExtra().getVideoPath();
            String str = "";
            if (videoPath == null) {
                videoPath = "";
            }
            if (!TextUtils.isEmpty(videoPath)) {
                String videoPath2 = shareInfoModel.getExtra().getVideoPath();
                if (videoPath2 != null) {
                    str = videoPath2;
                }
                MediaPlayer mediaPlayer = new MediaPlayer();
                try {
                    mediaPlayer.setDataSource(str);
                    mediaPlayer.prepare();
                    long duration = mediaPlayer.getDuration();
                    if (duration < PageSessionHandleDelay.DEFAULT) {
                        MiniAppService.inst().getPopToastDepend().showLongToast(activity, activity.getString(R.string.__res_0x7f119ad7));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("video too short, not support to publish, duration = ");
                        sb.append(duration);
                        BdpLogger.i("VideoShareHelper", StringBuilderCache.release(sb));
                        return false;
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.sha.vid120", "issho4titoo3sho2", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("VideoShareHelper", e);
                }
                IConstantDepend constantDepend = MiniAppService.inst().getConstantDepend();
                Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
                intent.addFlags(268435456);
                intent.putExtra(constantDepend.getAVIntentExtraFilePath(), str);
                LIZ(activity, shareInfoModel, intent, 1, false);
                Map<String, String> shootCommonParams = null;
                ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new VideoShareHelper$fillCrossProcessCallBack$1(bdpShareCallback, null));
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("openVideoCut, creationId = ");
                sb2.append(string);
                BdpLogger.d("VideoShareHelper", StringBuilderCache.release(sb2));
                Boolean shareDirect = shareInfoModel.shareDirect;
                Intrinsics.checkNotNullExpressionValue(shareDirect, "shareDirect");
                intent.putExtra("share_silent", shareDirect.booleanValue());
                intent.putExtra("creation_id", string);
                intent.putExtra("shoot_way", "record_screen");
                intent.putExtra("extra_cross_process", true);
                intent.putExtra("proxy_type", 2);
                intent.putExtra("call_time", System.currentTimeMillis());
                LJFF(activity, intent);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("shoot_way", "record_screen");
                jSONObject.put("creation_id", string);
                jSONObject.put("enter_from", "mp");
                IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
                if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin != null) {
                    IAVShootMobService shootMobService = iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.getShootMobService();
                    if (shootMobService != null) {
                        shootCommonParams = shootMobService.getShootCommonParams();
                    }
                    ExtensionsKt.putAll(jSONObject, shootCommonParams);
                }
                HostProcessBridge.logEvent("shoot", jSONObject);
                return false;
            }
            if (shareInfoModel.getExtra().hasCutTemplateId() && !Intrinsics.areEqual(shareInfoModel.getExtra().getData("isCutSameDisable"), Boolean.TRUE)) {
                LIZIZ(activity, shareInfoModel.getExtra().getCutTemplateId(), null, shareInfoModel, null, bdpShareCallback);
                return false;
            }
            LJ(activity, shareInfoModel, bdpShareCallback, bdpShareCallback2);
            return false;
        }
        LJ(activity, shareInfoModel, bdpShareCallback, bdpShareCallback2);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d8  */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.app.Activity r17, com.bytedance.bdp.appbase.core.AppInfo r18, com.bytedance.bdp.cpapi.apt.api.miniappSe.handler.AbsUploadDouyinVideoDirectlyApiHandler.ParamParser r19, final com.ss.android.ugc.aweme.miniapp.bdp.service.video.BdpCustomVideoServiceImpl.C2432601 r20) {
        /*
            Method dump skipped, instructions count: 848
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp.bdp.service.share.VideoShareHelper.LIZLLL(android.app.Activity, com.bytedance.bdp.appbase.core.AppInfo, com.bytedance.bdp.cpapi.apt.api.miniappSe.handler.AbsUploadDouyinVideoDirectlyApiHandler$ParamParser, com.ss.android.ugc.aweme.miniapp.bdp.service.video.BdpCustomVideoServiceImpl$uploadDouyinVideo$1):void");
    }

    public static void LIZ(Activity activity, ShareInfoModel shareInfoModel, Intent intent, int i, boolean z) throws JSONException {
        String appId;
        String str;
        String appId2;
        JSONObject jSONObject;
        String str2;
        int i2;
        String strOptString;
        String strOptString2;
        String strOptString3;
        IAppInfo appInfo = shareInfoModel.getAppInfo();
        String appId3 = null;
        if (appInfo != null) {
            appId = appInfo.getAppId();
        } else {
            appId = null;
        }
        intent.putExtra("micro_app_id", appId);
        JSONObject jSONObject2 = new JSONObject();
        BdpShareBaseInfo.ShareAppInfo shareAppInfo = shareInfoModel.shareAppInfo;
        if (shareAppInfo != null) {
            str = shareAppInfo.schema;
        } else {
            str = null;
        }
        jSONObject2.put("schema", str);
        IAppInfo appInfo2 = shareInfoModel.getAppInfo();
        if (appInfo2 != null) {
            appId2 = appInfo2.getAppId();
        } else {
            appId2 = null;
        }
        jSONObject2.put("appId", appId2);
        jSONObject2.put("appTitle", shareInfoModel.title);
        jSONObject2.put("appUrl", shareInfoModel.queryString);
        jSONObject2.put("cardImage", shareInfoModel.imageUrl);
        jSONObject2.put("canMoveMiniAppToFront", z);
        try {
            if (TextUtils.isEmpty(shareInfoModel.getExtraString())) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(shareInfoModel.getExtraString());
            }
            String strOptString4 = jSONObject.optString("sticker_id");
            if (!TextUtils.isEmpty(strOptString4)) {
                intent.putExtra("sticker_id", strOptString4);
            }
            jSONObject.put("timor_video_source", i);
            ShareInfoModel.ShareExtraInfoModel extra = shareInfoModel.getExtra();
            if (extra != null && Intrinsics.areEqual(extra.hasPoiInfo(), Boolean.TRUE)) {
                IAppInfo appInfo3 = shareInfoModel.getAppInfo();
                if (appInfo3 != null) {
                    appId3 = appInfo3.getAppId();
                }
                jSONObject.put("appId", appId3);
                jSONObject.put("anchor_id", shareInfoModel.getExtra().getSpuId());
                jSONObject.put("anchor_title", shareInfoModel.title);
                int iOptInt = jSONObject.optInt("poi_type");
                if (iOptInt != 0 && iOptInt == 1) {
                    i2 = 13010;
                } else {
                    i2 = 2;
                }
                jSONObject.put("type", i2);
                JSONObject poiInfo = shareInfoModel.getExtra().getPoiInfo();
                String str3 = "";
                if (poiInfo == null || (strOptString = poiInfo.optString("poi_id")) == null) {
                    strOptString = "";
                }
                jSONObject.put("poi_id", strOptString);
                JSONObject poiInfo2 = shareInfoModel.getExtra().getPoiInfo();
                if (poiInfo2 == null || (strOptString2 = poiInfo2.optString("poi_name")) == null) {
                    strOptString2 = "";
                }
                jSONObject.put("poi_name", strOptString2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("biz_id", shareInfoModel.getExtra().getSpuId());
                jSONObject3.put("biz_type", 1);
                JSONObject poiInfo3 = shareInfoModel.getExtra().getPoiInfo();
                if (poiInfo3 != null && (strOptString3 = poiInfo3.optString("poi_id")) != null) {
                    str3 = strOptString3;
                }
                jSONObject3.put("ss_poi_id", str3);
                jSONObject.put("poi_indirect", jSONObject3);
            }
            jSONObject.put("channel", shareInfoModel.innerChannel);
            jSONObject.put("from", shareInfoModel.from);
            String str4 = "mp_taskset_center";
            if (Intrinsics.areEqual(jSONObject.optString("entrance_source"), "ma_taskbox")) {
                str2 = "mp_taskset_center";
            } else if (Intrinsics.areEqual(shareInfoModel.from, "menu")) {
                str2 = "mp_shoot_menu";
            } else if (Intrinsics.areEqual(shareInfoModel.from, "button")) {
                str2 = "mp_shoot_button";
            } else if (Intrinsics.areEqual(shareInfoModel.from, "screenshot")) {
                str2 = "mp_shoot_screenshot";
            } else {
                str2 = "direct_shoot";
            }
            jSONObject.put("mp_shoot_way", str2);
            if (!Intrinsics.areEqual(jSONObject.optString("entrance_source"), "ma_taskbox")) {
                str4 = "mp_shoot";
            }
            jSONObject.put("mp_bind_channel", str4);
            jSONObject2.put(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.sha.vid120", "fil1pubp", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("VideoShareHelper", e);
        }
        intent.putExtra("micro_app_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        intent.putExtra("micro_app_class", activity.getClass());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(final Activity activity, String str, List list, final ShareInfoModel publishInfoModel, final AbsClipManager.ClipCallback clipCallback, final BdpShareCallback bdpShareCallback) throws JSONException {
        final boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(publishInfoModel, "publishInfoModel");
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        if (clipCallback == null) {
            z = true;
        } else {
            z = false;
        }
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.VideoShareHelper$fillCrossProcessSilentClipCallBack$1
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                AbsClipManager.ClipCallback clipCallback2 = clipCallback;
                Intrinsics.checkNotNull(clipCallback2);
                clipCallback2.onFail(0, "");
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) throws IllegalStateException, JSONException, IOException, SecurityException, IllegalArgumentException {
                Object obj;
                int i;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onIpcCallback called with: callbackData = [");
                sb.append(bundle);
                sb.append(']');
                BdpLogger.d("VideoShareHelper", StringBuilderCache.release(sb));
                VideoShareHelper videoShareHelper = VideoShareHelper.LIZ;
                videoShareHelper.getClass();
                if (bundle != null) {
                    obj = bundle.get("proxy_result_silent_clip");
                } else {
                    obj = null;
                }
                if (obj != null && !bundle.getBoolean("proxy_result_silent_clip")) {
                    int i2 = bundle.getInt("proxy_result_code");
                    if (i2 != -1007) {
                        if (i2 != -1006) {
                            i = 0;
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 3;
                    }
                } else {
                    i = -1;
                }
                AbsClipManager.ClipCallback clipCallback2 = clipCallback;
                if (clipCallback2 != null) {
                    if (bundle == null) {
                        clipCallback2.onFail(0, "");
                    } else if (bundle.get("proxy_result_silent_clip") != null) {
                        String string = bundle.getString("proxy_result_detail");
                        if (string == null) {
                            string = "";
                        }
                        if (bundle.getBoolean("proxy_result_silent_clip")) {
                            clipCallback.onSuccess(new AbsClipManager.ClipResult(string));
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onIpcCallback() called with: [");
                            sb2.append(i);
                            sb2.append(':');
                            sb2.append(string);
                            sb2.append("]callbackData = [");
                            sb2.append(bundle);
                            sb2.append(']');
                            BdpLogger.d("VideoShareHelper", StringBuilderCache.release(sb2));
                            clipCallback.onFail(i, string);
                        }
                    }
                }
                BdpShareCallback bdpShareCallback2 = bdpShareCallback;
                if (bdpShareCallback2 != null) {
                    if (z && i != -1) {
                        bdpShareCallback2.onProcess(BdpShareCallback.ProcessResult.CUT_TEMPLATE_PROCESS_FAIL);
                        if (publishInfoModel.getExtra().isAbortWhenCutTemplateUnavailable()) {
                            bdpShareCallback.onFail("use cut template fail", null);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("跳转模板详情失败回调 called with: [");
                            sb3.append(i);
                            sb3.append(":]callbackData = [");
                            sb3.append(bundle);
                            sb3.append(']');
                            BdpLogger.d("VideoShareHelper", StringBuilderCache.release(sb3));
                        } else {
                            publishInfoModel.updateExtraData("isCutSameDisable", Boolean.TRUE);
                            videoShareHelper.LIZJ(activity, publishInfoModel, bdpShareCallback, null);
                        }
                    }
                    if (bundle != null && bundle.get("proxy_result") != null) {
                        if (bundle.getBoolean("proxy_result")) {
                            bdpShareCallback.onSuccess(bundle.getString("extra_data"), null);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("发布结果成功 called with: [");
                            sb4.append(i);
                            sb4.append(":]callbackData = [");
                            sb4.append(bundle);
                            sb4.append(']');
                            BdpLogger.d("VideoShareHelper", StringBuilderCache.release(sb4));
                            return;
                        }
                        if (z || publishInfoModel.getExtra().hasClip()) {
                            bdpShareCallback.onCancel(null);
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("发布结果失败 called with: [");
                        sb5.append(i);
                        sb5.append(":]callbackData = [");
                        sb5.append(bundle);
                        sb5.append(']');
                        BdpLogger.d("VideoShareHelper", StringBuilderCache.release(sb5));
                        return;
                    }
                    if (bundle == null || bundle.get("proxy_cancel") == null || !bundle.getBoolean("proxy_cancel")) {
                        return;
                    }
                    bdpShareCallback.onCancel("");
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("发布取消 called with: [");
                    sb6.append(i);
                    sb6.append(":]callbackData = [");
                    sb6.append(bundle);
                    sb6.append("]\"");
                    BdpLogger.d("VideoShareHelper", StringBuilderCache.release(sb6));
                }
            }
        });
        MainProcessProxyParam mainProcessProxyParam = new MainProcessProxyParam();
        CutSameParam cutSameParam = new CutSameParam();
        if (str == null) {
            str = "";
        }
        cutSameParam.setId(str);
        if (list == null) {
            list = new ArrayList();
        }
        cutSameParam.setMaterialFilePathList(list);
        mainProcessProxyParam.setCutSameParam(cutSameParam);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openVideoCutSame, creationId = ");
        sb.append(string);
        BdpLogger.d("VideoShareHelper", StringBuilderCache.release(sb));
        intent.putExtra("creation_id", string);
        intent.putExtra("proxy_type", 7);
        intent.putExtra("call_time", System.currentTimeMillis());
        intent.putExtra("main_process_param", mainProcessProxyParam);
        List<String> materialFilePathList = cutSameParam.getMaterialFilePathList();
        if (materialFilePathList != null && !materialFilePathList.isEmpty()) {
            LIZ(activity, publishInfoModel, intent, 1, true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        } else {
            intent.addFlags(268435456);
            LIZ(activity, publishInfoModel, intent, 1, false);
            LJFF(activity, intent);
        }
    }
}
