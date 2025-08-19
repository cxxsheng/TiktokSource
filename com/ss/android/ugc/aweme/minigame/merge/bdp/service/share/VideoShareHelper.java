package com.ss.android.ugc.aweme.minigame.merge.bdp.service.share;

import X.C1806050wzQ;
import X.C1807320x1T;
import X.C485620IuL;
import android.app.Activity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.share.BdpShareCallback;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.miniapp_api.depend.IConstantDepend;
import com.ss.android.ugc.aweme.miniapp_api.model.params.CutSameParam;
import com.ss.android.ugc.aweme.miniapp_api.model.params.MainProcessProxyParam;
import com.ss.android.ugc.aweme.minigame.merge.MiniGameService;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.share.VideoShareHelper;
import com.ss.android.ugc.aweme.minigame.merge.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.port.in.IAVShootMobService;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class VideoShareHelper {
    public static final VideoShareHelper LIZ = new VideoShareHelper();

    public static void LJ(Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        BdpPool.execute(new ALambdaS536S0200000_11(activity, intent, 108));
    }

    public final void LIZLLL(Activity activity, ShareInfoModel shareInfoModel, BdpShareCallback bdpShareCallback) throws JSONException {
        boolean zIsGame;
        Map<String, String> shootCommonParams;
        if (TextUtils.equals(UGCMonitor.TYPE_VIDEO, shareInfoModel.innerChannel)) {
            Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
            intent.addFlags(268435456);
            LIZ(shareInfoModel, intent, 2, false);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            intent.putExtra("creation_id", string);
            intent.putExtra("shoot_way", "mp_record");
            ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new C1807320x1T(bdpShareCallback));
            intent.putExtra("proxy_type", 1);
            IAppInfo appInfo = shareInfoModel.getAppInfo();
            if (appInfo != null) {
                zIsGame = appInfo.isGame();
            } else {
                zIsGame = false;
            }
            intent.putExtra("is_micro_game", zIsGame);
            LJ(activity, intent);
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
            C485620IuL.LJII("shoot", jSONObject);
        }
    }

    public final boolean LIZJ(Activity activity, ShareInfoModel shareInfoModel, BdpShareCallback bdpShareCallback) throws IllegalStateException, JSONException, IOException, SecurityException, IllegalArgumentException {
        boolean zIsGame;
        Map<String, String> shootCommonParams;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareInfoModel, "shareInfoModel");
        if (shareInfoModel.getExtra().LIZ) {
            return true;
        }
        if (!TextUtils.isEmpty(shareInfoModel.getExtraString())) {
            String strLJFF = shareInfoModel.getExtra().LJFF();
            String str = "";
            if (strLJFF == null) {
                strLJFF = "";
            }
            if (!TextUtils.isEmpty(strLJFF)) {
                String strLJFF2 = shareInfoModel.getExtra().LJFF();
                if (strLJFF2 != null) {
                    str = strLJFF2;
                }
                MediaPlayer mediaPlayer = new MediaPlayer();
                try {
                    mediaPlayer.setDataSource(str);
                    mediaPlayer.prepare();
                    if (mediaPlayer.getDuration() < PageSessionHandleDelay.DEFAULT) {
                        MiniGameService.inst().getPopToastDepend().showLongToast(activity, activity.getString(R.string.__res_0x7f119ad7));
                        return false;
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.bd.se.sha.vid120", "issho4titoo3sho2", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                IConstantDepend constantDepend = MiniGameService.inst().getConstantDepend();
                Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
                intent.addFlags(268435456);
                intent.putExtra(constantDepend.getAVIntentExtraFilePath(), str);
                LIZ(shareInfoModel, intent, 1, false);
                ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new C1807320x1T(bdpShareCallback));
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Boolean shareDirect = shareInfoModel.shareDirect;
                Intrinsics.checkNotNullExpressionValue(shareDirect, "shareDirect");
                intent.putExtra("share_silent", shareDirect.booleanValue());
                intent.putExtra("creation_id", string);
                intent.putExtra("shoot_way", "record_screen");
                intent.putExtra("extra_cross_process", true);
                intent.putExtra("proxy_type", 2);
                IAppInfo appInfo = shareInfoModel.getAppInfo();
                if (appInfo != null) {
                    zIsGame = appInfo.isGame();
                } else {
                    zIsGame = false;
                }
                intent.putExtra("is_micro_game", zIsGame);
                LJ(activity, intent);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("shoot_way", "record_screen");
                jSONObject.put("creation_id", string);
                jSONObject.put("enter_from", "mp");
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
                C485620IuL.LJII("shoot", jSONObject);
                return false;
            }
            if (shareInfoModel.getExtra().LIZIZ() != null && !Intrinsics.areEqual(shareInfoModel.getExtra().getData("isCutSameDisable"), Boolean.TRUE)) {
                LIZIZ(activity, shareInfoModel.getExtra().LIZIZ(), null, shareInfoModel, null, bdpShareCallback);
                return false;
            }
            LIZLLL(activity, shareInfoModel, bdpShareCallback);
            return false;
        }
        LIZLLL(activity, shareInfoModel, bdpShareCallback);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.minigame.merge.option.share.ShareInfoModel r7, android.content.Intent r8, int r9, boolean r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame.merge.bdp.service.share.VideoShareHelper.LIZ(com.minigame.merge.option.share.ShareInfoModel, android.content.Intent, int, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(final Activity activity, String str, List list, final ShareInfoModel publishInfoModel, final C1806050wzQ c1806050wzQ, final BdpShareCallback bdpShareCallback) {
        final boolean z;
        boolean zIsGame;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(publishInfoModel, "publishInfoModel");
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        if (c1806050wzQ == null) {
            z = true;
        } else {
            z = false;
        }
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: X.0wzj
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                InterfaceC1806220wzh interfaceC1806220wzh = c1806050wzQ;
                Intrinsics.checkNotNull(interfaceC1806220wzh);
                ((C1806050wzQ) interfaceC1806220wzh).LIZ(0, "");
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) throws IllegalStateException, JSONException, IOException, SecurityException, IllegalArgumentException {
                Object obj;
                int i;
                VideoShareHelper videoShareHelper = VideoShareHelper.LIZ;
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
                InterfaceC1806220wzh interfaceC1806220wzh = c1806050wzQ;
                if (interfaceC1806220wzh != null) {
                    String str2 = "";
                    if (bundle == null) {
                        ((C1806050wzQ) interfaceC1806220wzh).LIZ(0, "");
                    } else if (bundle.get("proxy_result_silent_clip") != null) {
                        String string = bundle.getString("proxy_result_detail");
                        if (string != null) {
                            str2 = string;
                        }
                        if (bundle.getBoolean("proxy_result_silent_clip")) {
                            InterfaceC1806220wzh interfaceC1806220wzh2 = c1806050wzQ;
                            C1806260wzl c1806260wzl = new C1806260wzl(str2);
                            C1806050wzQ c1806050wzQ2 = (C1806050wzQ) interfaceC1806220wzh2;
                            c1806050wzQ2.getClass();
                            AppBrandLogger.i("ShareInfoConverter", "executeClipTask onSuccess");
                            if (c1806050wzQ2.LIZIZ.LJI.compareAndSet(false, true)) {
                                ((C1805920wzD) c1806050wzQ2.LIZ).LIZ(0, c1806260wzl.LIZ, "clipSuccess");
                            }
                        } else {
                            ((C1806050wzQ) c1806050wzQ).LIZ(i, str2);
                        }
                    }
                }
                BdpShareCallback bdpShareCallback2 = bdpShareCallback;
                if (bdpShareCallback2 != null) {
                    if (z && i != -1) {
                        bdpShareCallback2.onProcess(BdpShareCallback.ProcessResult.CUT_TEMPLATE_PROCESS_FAIL);
                        if (publishInfoModel.getExtra().LJII()) {
                            bdpShareCallback.onFail("use cut template fail", null);
                        } else {
                            publishInfoModel.updateExtraData("isCutSameDisable", Boolean.TRUE);
                            videoShareHelper.LIZJ(activity, publishInfoModel, bdpShareCallback);
                        }
                    }
                    if (bundle != null && bundle.get("proxy_result") != null) {
                        if (bundle.getBoolean("proxy_result")) {
                            bdpShareCallback.onSuccess(null, null);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("发布结果成功 called with: [");
                            sb.append(i);
                            sb.append(":]callbackData = [");
                            sb.append(bundle);
                            sb.append(']');
                            StringBuilderCache.release(sb);
                            return;
                        }
                        if (z || publishInfoModel.getExtra().LIZ) {
                            bdpShareCallback.onCancel(null);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("发布结果失败 called with: [");
                        sb2.append(i);
                        sb2.append(":]callbackData = [");
                        sb2.append(bundle);
                        sb2.append(']');
                        StringBuilderCache.release(sb2);
                    }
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
        intent.putExtra("proxy_type", 7);
        intent.putExtra("main_process_param", mainProcessProxyParam);
        IAppInfo appInfo = publishInfoModel.getAppInfo();
        if (appInfo != null) {
            zIsGame = appInfo.isGame();
        } else {
            zIsGame = false;
        }
        intent.putExtra("is_micro_game", zIsGame);
        List<String> materialFilePathList = cutSameParam.getMaterialFilePathList();
        if (materialFilePathList != null && !materialFilePathList.isEmpty()) {
            LIZ(publishInfoModel, intent, 1, true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        } else {
            intent.addFlags(268435456);
            LIZ(publishInfoModel, intent, 1, false);
            LJ(activity, intent);
        }
    }
}
