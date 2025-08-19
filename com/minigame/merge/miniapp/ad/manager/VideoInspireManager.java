package com.minigame.merge.miniapp.ad.manager;

import X.C0IZ9;
import X.C0JRY;
import X.C13455058g;
import X.C1805640wyl;
import X.C473260IaP;
import X.C482310Ip0;
import X.C496360JRv;
import android.app.Activity;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import com.byted.mgl.merge.service.api.share.BdpShareCallback;
import com.byted.mgl.merge.service.api.share.BdpShareDialogCallback;
import com.byted.mgl.merge.service.api.share.BdpShareService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.ad.manager.VideoInspireManager;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import com.minigame.merge.miniapp.dialog.VideoInspireDialogFragment;
import com.minigame.merge.miniapp.eum.AdDialogStyle;
import com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapphost.game.IGameModuleManagerService;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.miniapphost.util.TimeMeter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.ALambdaS350S0300000_35;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class VideoInspireManager implements BdpShareCallback {
    public static final C1805640wyl LJIIIZ = new C1805640wyl();
    public static VideoInspireManager LJIIJ;
    public WeakReference<VideoInspireDialogFragment> LIZ;
    public long LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public GameAdModel LJ;
    public String LJFF;
    public BdpAppContext LJI;
    public boolean LJII;
    public final Map<String, Boolean> LJIIIIZZ = new ConcurrentHashMap();

    public static void LJII(final BdpAppContext bdpAppContext) {
        final String strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f115abc);
        BdpPool.runOnMain(new Runnable() { // from class: X.0Iph
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (bdpAppContext.getCurrentActivity() == null) {
                    return;
                }
                C477550IhK c477550IhK = new C477550IhK();
                ((ArrayMap) c477550IhK.LIZIZ).put(MiPushMessage.KEY_TITLE, strLJIIJJI);
                ((ArrayMap) c477550IhK.LIZIZ).put("duration", 1500);
                c477550IhK.LIZ();
                BasicUiService basicUiService = (BasicUiService) bdpAppContext.getService(BasicUiService.class);
                String msg = strLJIIJJI;
                Intrinsics.checkNotNullExpressionValue(msg, "msg");
                basicUiService.showToast(msg, 1000L);
            }
        });
    }

    public final void LJ(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        GameAdModel gameAdModel = this.LJ;
        if (gameAdModel != null) {
            gameAdModel.onAdStateChanged("close", data);
        }
    }

    public static void LIZ(Runnable runnable) {
        BdpLogger.i("VideoInspireManager", "执行continuePreTask");
        BdpPool.postLogic(runnable);
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onProcess(BdpShareCallback.ProcessResult processResult) {
        Intrinsics.checkNotNullParameter(processResult, "processResult");
        BdpLogger.i("VideoInspireManager", "录频分享取消onProcess");
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onCancel(String str) throws JSONException {
        this.LIZIZ = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("录频分享取消");
        sb.append(str);
        BdpLogger.e("VideoInspireManager", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("count", 0);
        LJ(jSONObject);
        if (this.LJII && str == null) {
            LJFF("cancel", "", "", false, false);
        }
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onFail(String str, JSONArray jSONArray) throws JSONException {
        this.LIZIZ = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("录频分享失败");
        sb.append(str);
        BdpLogger.i("VideoInspireManager", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("count", 0);
        LJ(jSONObject);
    }

    public final boolean LIZJ(BdpAppContext bdpAppContext, String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        PathService pathService = (PathService) bdpAppContext.getService(PathService.class);
        String realPath = pathService.toRealPath(str);
        String schemePath = pathService.toSchemePath(realPath);
        if (!PathUtil.isLocalTTFileSchemePath(schemePath) && !MglPathUtil.LIZLLL(bdpAppContext.getApplicationContext(), realPath) && (realPath = (String) ((PkgSources) bdpAppContext.getService(PkgSources.class)).loadMiniGameFileDao().map(new ALambdaS142S1000000_11(schemePath, 29)).getOrNull()) == null) {
            return false;
        }
        File file = new File(realPath);
        if (!file.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("视频不存在:");
            sb.append(realPath);
            BdpLogger.i("VideoInspireManager", StringBuilderCache.release(sb));
            return false;
        }
        if (!pathService.isReadable(file)) {
            return false;
        }
        this.LIZJ = realPath;
        this.LIZLLL = str;
        return true;
    }

    public final void LIZIZ(BdpAppContext bdpAppContext, ShareInfoModel shareInfoModel) {
        boolean z = true;
        BdpLogger.i("VideoInspireManager", "执行分享doShare");
        ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).registerShareCallback(this);
        JSONObject json = shareInfoModel.toJson();
        if (TextUtils.isEmpty(json.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) && !TextUtils.isEmpty(shareInfoModel.path)) {
            try {
                json.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, shareInfoModel.path);
                json.put("withShareTicket", shareInfoModel.isWithShareTicket());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ad.man.vid40", "dosh", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("VideoInspireManager", e.getLocalizedMessage());
            }
        }
        Activity currentActivity = bdpAppContext.getCurrentActivity();
        shareInfoModel.shareExtra.updateData("video_source", "game_incentive_screen");
        if (!TextUtils.equals(shareInfoModel.shareType, "chat_merge") && !TextUtils.equals(shareInfoModel.shareType, "chat_mergeIM")) {
            z = false;
        }
        shareInfoModel.isShieldSelf = z;
        if (currentActivity != null) {
            ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).share(currentActivity, shareInfoModel, this);
            ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZ();
        }
    }

    public final void onEvent(BdpAppContext bdpAppContext, AdDialogStyle adDialogStyle) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(adDialogStyle, "adDialogStyle");
        int i = C13455058g.LIZ[adDialogStyle.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
                    if (schemeInfo != null) {
                        schemeInfo.getHost();
                    }
                    String appId = bdpAppContext.getAppInfo().getAppId();
                    String appName = bdpAppContext.getAppInfo().getAppName();
                    String str = this.LJFF;
                    int i2 = C482310Ip0.LIZIZ;
                    C473260IaP c473260IaP = new C473260IaP("mp_video_ad_no_request_popup_show", bdpAppContext, null, null);
                    c473260IaP.LIZ.kv("_param_for_special", "micro_game");
                    c473260IaP.LIZ.kv("mp_id", appId);
                    c473260IaP.LIZ.kv("mp_name", appName);
                    c473260IaP.LIZ.kv("ad_unit_id", str);
                    c473260IaP.LIZ();
                    return;
                }
                return;
            }
            SchemaInfo schemeInfo2 = bdpAppContext.getAppInfo().getSchemeInfo();
            if (schemeInfo2 != null) {
                schemeInfo2.getHost();
            }
            C482310Ip0.LJJJJZ(bdpAppContext, bdpAppContext.getAppInfo().getAppId(), bdpAppContext.getAppInfo().getAppName(), this.LJFF, "chat");
            return;
        }
        SchemaInfo schemeInfo3 = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo3 != null) {
            schemeInfo3.getHost();
        }
        C482310Ip0.LJJJJZ(bdpAppContext, bdpAppContext.getAppInfo().getAppId(), bdpAppContext.getAppInfo().getAppName(), this.LJFF, "video_record");
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onSuccess(String str, JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject;
        String appId;
        String appName;
        IAppInfo appInfo;
        IAppInfo appInfo2;
        IAppInfo appInfo3;
        SchemaInfo schemeInfo;
        VideoInspireDialogFragment videoInspireDialogFragment;
        Dialog dialog;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("录频分享成功");
        sb.append(str);
        BdpLogger.i("VideoInspireManager", StringBuilderCache.release(sb));
        this.LIZIZ = System.currentTimeMillis();
        WeakReference<VideoInspireDialogFragment> weakReference = this.LIZ;
        if (weakReference != null && (videoInspireDialogFragment = weakReference.get()) != null && (dialog = videoInspireDialogFragment.getDialog()) != null) {
            dialog.dismiss();
        }
        BdpAppContext bdpAppContext = this.LJI;
        if (bdpAppContext != null) {
            SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(bdpAppContext.getApplicationContext(), "no_ad_inspire_video_sp");
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesLIZIZ, "getSharedPreferences(\n  …NSPIRE_VIDEO_SP\n        )");
            int i = Calendar.getInstance(TimeZone.getDefault()).get(6);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(bdpAppContext.getAppInfo().getAppId());
            sb2.append("has_interval_success_times");
            int i2 = sharedPreferencesLIZIZ.getInt(StringBuilderCache.release(sb2), 0);
            SharedPreferences.Editor editorEdit = sharedPreferencesLIZIZ.edit();
            if (editorEdit != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(bdpAppContext.getAppInfo().getAppId());
                sb3.append("last_interval_day");
                SharedPreferences.Editor editorPutInt = editorEdit.putInt(StringBuilderCache.release(sb3), i);
                if (editorPutInt != null) {
                    editorPutInt.apply();
                }
            }
            SharedPreferences.Editor editorEdit2 = sharedPreferencesLIZIZ.edit();
            if (editorEdit2 != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(bdpAppContext.getAppInfo().getAppId());
                sb4.append("has_interval_success_times");
                SharedPreferences.Editor editorPutInt2 = editorEdit2.putInt(StringBuilderCache.release(sb4), i2 + 1);
                if (editorPutInt2 != null) {
                    editorPutInt2.apply();
                }
            }
        }
        try {
            if (str == null) {
                str = "";
            }
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ad.man.vid40", "osu", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("VideoInspireManager", e.getLocalizedMessage());
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        boolean zHas = jSONObject.has("extra_privateType");
        if (zHas && JSONObjectProtectorUtils.getBoolean(jSONObject, "extra_privateType")) {
            jSONObject2.put("count", 0);
            LJ(jSONObject2);
        } else {
            jSONObject2.put("count", 1);
            LJ(jSONObject2);
            if (!zHas) {
                return;
            }
        }
        BdpAppContext bdpAppContext2 = this.LJI;
        if (bdpAppContext2 != null && (appInfo3 = bdpAppContext2.getAppInfo()) != null && (schemeInfo = appInfo3.getSchemeInfo()) != null) {
            schemeInfo.getHost();
        }
        BdpAppContext bdpAppContext3 = this.LJI;
        if (bdpAppContext3 != null && (appInfo2 = bdpAppContext3.getAppInfo()) != null) {
            appId = appInfo2.getAppId();
        } else {
            appId = null;
        }
        BdpAppContext bdpAppContext4 = this.LJI;
        if (bdpAppContext4 != null && (appInfo = bdpAppContext4.getAppInfo()) != null) {
            appName = appInfo.getAppName();
        } else {
            appName = null;
        }
        int i3 = C482310Ip0.LIZIZ;
        C473260IaP c473260IaP = new C473260IaP("mp_publish_btn_click", bdpAppContext2, null, null);
        c473260IaP.LIZ.kv("_param_for_special", "micro_game");
        c473260IaP.LIZ.kv("mp_id", appId);
        c473260IaP.LIZ.kv("mp_name", appName);
        c473260IaP.LIZ();
    }

    public final void LJI(final FragmentActivity activity, final BdpAppContext bdpAppContext, final ShareInfoModel shareInfoModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
        ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).openShareDialog(activity, shareInfoModel, new BdpShareDialogCallback() { // from class: X.0wys
            @Override // com.byted.mgl.merge.service.api.share.BdpShareDialogCallback
            public final void onCancel() throws JSONException {
                this.onCancel(C496360JRv.LJIIJJI(R.string.__res_0x7f115abc));
            }

            @Override // com.byted.mgl.merge.service.api.share.BdpShareDialogCallback
            public final void onSuccess(String str) throws JSONException {
                BdpLogger.i("VideoInspireManager", "share success from BdpShareDialogCallback");
                this.onSuccess(str, null);
            }

            @Override // com.byted.mgl.merge.service.api.share.BdpShareDialogCallback
            public final void onItemClick(String str, boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("点击分享item--shareType:");
                sb.append(str);
                BdpLogger.i("VideoInspireManager", StringBuilderCache.release(sb));
                C1805760wyx c1805760wyx = new C1805760wyx(activity);
                long jCurrentMillis = TimeMeter.currentMillis();
                shareInfoModel.shareType = str;
                BdpAppContext bdpAppContext2 = bdpAppContext;
                c1805760wyx.LJFF = "link";
                c1805760wyx.LJI = str;
                c1805760wyx.LJ = "mp";
                c1805760wyx.LJII = "incentive";
                c1805760wyx.LJIIIIZZ = jCurrentMillis;
                c1805760wyx.LJIIIZ = bdpAppContext2;
                BdpThreadUtil.runOnUIThread(new RunnableC1805770wyy(c1805760wyx));
                VideoInspireManager videoInspireManager = this;
                BdpAppContext bdpAppContext3 = bdpAppContext;
                ShareInfoModel shareInfoModel2 = shareInfoModel;
                videoInspireManager.getClass();
                new ShareRequester(bdpAppContext3).LJIIJ(shareInfoModel2, 6000L).map(new ALambdaS350S0300000_35(c1805760wyx, videoInspireManager, bdpAppContext3, 7)).start(null);
            }
        }, false);
    }

    public final void onFailEvent(BdpAppContext bdpAppContext, int i, String screenRecordReason) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(screenRecordReason, "screenRecordReason");
        SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            schemeInfo.getHost();
        }
        String appId = bdpAppContext.getAppInfo().getAppId();
        String appName = bdpAppContext.getAppInfo().getAppName();
        String str = this.LJFF;
        String strValueOf = String.valueOf(i);
        int i2 = C482310Ip0.LIZIZ;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_video_ad_request_fail", bdpAppContext, null, null);
        c473260IaPLIZ.LIZ.kv("_param_for_special", "micro_game");
        c473260IaPLIZ.LIZ.kv("mp_id", appId);
        c473260IaPLIZ.LIZ.kv("mp_name", appName);
        c473260IaPLIZ.LIZ.kv("ad_unit_id", str);
        c473260IaPLIZ.LIZ.kv("ad_type", "rewarded_video_ad");
        c473260IaPLIZ.LIZ.kv("result_type", "fail");
        c473260IaPLIZ.LIZ.kv("is_screen_record", screenRecordReason);
        c473260IaPLIZ.LIZ.kv("err_code", strValueOf);
        c473260IaPLIZ.LIZ();
    }

    public final void LJFF(String resultType, String str, String resultJsonStr, boolean z, boolean z2) {
        JSONObject jSONObject;
        String markConfig;
        IGameModuleManagerService iGameModuleManagerService;
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(resultJsonStr, "resultJsonStr");
        try {
            jSONObject = new JSONObject(resultJsonStr);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ad.man.vid40", "opubfin1", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("VideoInspireManager", e.getLocalizedMessage());
            jSONObject = new JSONObject();
        }
        BdpAppContext bdpAppContext = this.LJI;
        String strOptString = jSONObject.optString("shareWithBgmId", "");
        BdpAppContext bdpAppContext2 = this.LJI;
        if (bdpAppContext2 != null && (iGameModuleManagerService = (IGameModuleManagerService) bdpAppContext2.getService(IGameModuleManagerService.class)) != null) {
            markConfig = iGameModuleManagerService.getMarkConfig();
        } else {
            markConfig = null;
        }
        C482310Ip0.LJJIJIIJIL(0, bdpAppContext, null, "incentive", "screen_record", null, null, resultType, null, strOptString, markConfig, str, null, z, z2);
    }

    @Override // com.byted.mgl.merge.service.api.share.BdpShareCallback
    public final void onPublishResponseFinish(boolean z, String str, boolean z2, String str2, boolean z3, String str3) {
        String str4;
        String str5 = str3;
        if (z) {
            str4 = "success";
        } else {
            str4 = "fail";
        }
        if (str5 == null) {
            str5 = "";
        }
        LJFF(str4, str2, str5, z2, z3);
    }

    public final void LIZLLL(final BdpAppContext bdpAppContext, String adUnitId, final GameAdModel adModel, final int i, final Runnable runnable, final AdCallback<Object> adCallback) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adModel, "adModel");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        if (!Intrinsics.areEqual(adUnitId, adModel.adUnitId)) {
            LIZ(runnable);
            BdpLogger.i("VideoInspireManager", "回调的广告id异常");
        } else {
            this.LJI = bdpAppContext;
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.postOnIO();
            chainCreate.join(new ALambdaS948S0100000_11(bdpAppContext, 330)).join(new ALambdaS948S0100000_11(bdpAppContext, 331)).map(new Function2<Flow, BdpResponse, Unit>() { // from class: com.minigame.merge.miniapp.ad.manager.VideoInspireManager$doMicroGameInspireVideoAdBackup$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX WARN: Removed duplicated region for block: B:59:0x021e  */
                /* JADX WARN: Removed duplicated region for block: B:62:0x022a  */
                /* JADX WARN: Removed duplicated region for block: B:63:0x0232  */
                /* JADX WARN: Removed duplicated region for block: B:75:0x02c4  */
                @Override // kotlin.jvm.functions.Function2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.bdp.appbase.chain.Flow r18, com.bytedance.bdp.serviceapi.defaults.network.BdpResponse r19) throws java.security.NoSuchAlgorithmException {
                    /*
                        Method dump skipped, instructions count: 1081
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.ad.manager.VideoInspireManager$doMicroGameInspireVideoAdBackup$3.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                }
            }).start();
        }
    }
}
