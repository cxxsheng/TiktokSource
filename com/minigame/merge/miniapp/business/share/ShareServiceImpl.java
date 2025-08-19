package com.minigame.merge.miniapp.business.share;

import X.AbstractC1805820wz3;
import X.C0HEF;
import X.C1805830wz4;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.share.BdpShareService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ICaptureScreenManager;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService;
import com.bytedance.minigame.merge.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.minigame.merge.appbase.service.protocol.share.entity.ShareAppMessageEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnShareAppMessageApiInvokeParamBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.share.ShareScreenshotDialogHelper;
import com.minigame.merge.option.share.ShareInfoModel;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS37S2200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ShareServiceImpl extends ShareService {
    public ShareService.ShareInterceptor a;

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService
    public void clearShareInterceptor() {
        this.a = null;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService
    public ShareService.ShareInterceptor getShareInterceptor() {
        return this.a;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService
    public void registerScreenshotObserver() {
        C0HEF.LIZ.LIZ(new ICaptureScreenManager.CaptureScreenListener() { // from class: X.0J9m
            @Override // com.bytedance.bdp.appbase.service.protocol.device.manager.ICaptureScreenManager.CaptureScreenListener
            public final void onCaptureScreen(String str, long j) throws Throwable {
                Dialog dialog;
                BdpAppContext appContext = this.LIZ.getAppContext();
                Intrinsics.checkNotNullParameter(appContext, "appContext");
                C491620J9p c491620J9p = new C491620J9p(appContext);
                if (str != null) {
                    BdpAppContext bdpAppContext = c491620J9p.LIZ;
                    int i = C482310Ip0.LIZIZ;
                    new C473260IaP("mp_screenshot_request", bdpAppContext, null, null).LIZ();
                    Activity currentActivity = c491620J9p.LIZ.getCurrentActivity();
                    if (!((ForeBackgroundService) c491620J9p.LIZ.getService(ForeBackgroundService.class)).isBackground() && currentActivity != null && C491450J8y.LIZLLL(currentActivity)) {
                        if (((MiniGameViewService) c491620J9p.LIZ.getService(MiniGameViewService.class)).isCurrentXScreen()) {
                            BdpLogger.i("ScreenshotShareHelper", "is current xScreen, return");
                            return;
                        }
                        WeakReference<Dialog> weakReference = ShareScreenshotDialogHelper.LIZ;
                        if (weakReference == null || (dialog = weakReference.get()) == null || !dialog.isShowing()) {
                            Bitmap bitmapLJI = C491500J9d.LJI(currentActivity);
                            if (bitmapLJI != null) {
                                BdpPool.runOnMain(new ALambdaS285S0300000_11(c491620J9p, currentActivity, bitmapLJI, 26));
                            } else {
                                BdpLogger.e("ScreenshotShareHelper", "get snapshot failed");
                            }
                        }
                        try {
                            File finalCanonicalFile = IOUtils.getFinalCanonicalFile(str);
                            if (finalCanonicalFile == null) {
                                return;
                            }
                            String strFileMd5 = IOUtils.fileMd5(finalCanonicalFile);
                            Intrinsics.checkNotNullExpressionValue(strFileMd5, "fileMd5(file)");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onCaptureScreen uri=");
                            sb.append(str);
                            sb.append(", md5=");
                            sb.append(strFileMd5);
                            BdpLogger.i("ScreenshotShareHelper", StringBuilderCache.release(sb));
                            BdpIPC mainBdpIPC = ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC();
                            Intrinsics.checkNotNullExpressionValue(mainBdpIPC, "getInst().getService(Bdp…e::class.java).mainBdpIPC");
                            IpcInterface ipcInterfaceCreate = mainBdpIPC.create(AwemeMainIpcProvider.class);
                            Intrinsics.checkNotNullExpressionValue(ipcInterfaceCreate, "bdpIpc.create(AwemeMainIpcProvider::class.java)");
                            BdpPool.execute(new ALambdaS37S2200000_11((AwemeMainIpcProvider) ipcInterfaceCreate, str, strFileMd5, c491620J9p, 0));
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.sha.ScreenshotShareHelper", "onCaptureScreen", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("get screenshot md5 filed, e=");
                            sb2.append(e);
                            BdpLogger.e("ScreenshotShareHelper", StringBuilderCache.release(sb2));
                            return;
                        }
                    }
                    BdpLogger.i("ScreenshotShareHelper", "cur activity is null, or not at stack top");
                }
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        this.a = null;
        ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).clearShareInfo();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService
    public void getShareInfoForUnity(String channel, boolean z, final ShareService.OnGetShareInfoListener onGetShareInfoListener) throws JSONException {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.a = new ShareService.ShareInterceptor() { // from class: X.0J9r
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService.ShareInterceptor
            public final boolean onIntercept(boolean z2, JSONObject result, String errMsg) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                if (z2) {
                    ShareService.OnGetShareInfoListener onGetShareInfoListener2 = onGetShareInfoListener;
                    if (onGetShareInfoListener2 != null) {
                        onGetShareInfoListener2.onSuccess(result);
                        return true;
                    }
                    return true;
                }
                ShareService.OnGetShareInfoListener onGetShareInfoListener3 = onGetShareInfoListener;
                if (onGetShareInfoListener3 == null) {
                    return true;
                }
                onGetShareInfoListener3.onFail(errMsg);
                return true;
            }
        };
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("channel", channel);
        ShareInfoModel shareInfoModel = ShareInfoModel.parse(getAppContext(), jSONObject);
        if (shareInfoModel != null) {
            BdpAppContext appContext = getAppContext();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            new C1805830wz4(appContext, shareInfoModel, new ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError>() { // from class: X.0J9n
                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                public final void onCommonError(ExtendDataFetchResult<SandboxJsonObject, ShareAppMsgError> operateResult) {
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                public final void onSuccess(SandboxJsonObject data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                public final void onBusinessError(Enum failType, ExtendDataFetchResult operateResult) {
                    Intrinsics.checkNotNullParameter(failType, "failType");
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                }
            }).LJIIZILJ();
        } else {
            if (onGetShareInfoListener == null) {
                return;
            }
            onGetShareInfoListener.onFail("shareInfoModel null");
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService
    public void shareAppMessage(ShareAppMessageEntity shareAppMessageEntity, String originParam, ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> shareAppMessageListener) throws JSONException {
        String strOptString;
        int iHashCode;
        Intrinsics.checkNotNullParameter(shareAppMessageEntity, "shareAppMessageEntity");
        Intrinsics.checkNotNullParameter(originParam, "originParam");
        Intrinsics.checkNotNullParameter(shareAppMessageListener, "shareAppMessageListener");
        C1805830wz4 c1805830wz4 = new C1805830wz4(getAppContext(), ShareInfoModel.parse(getAppContext(), shareAppMessageEntity), shareAppMessageListener);
        JSONObject extra = shareAppMessageEntity.getExtra();
        if (extra == null || (strOptString = extra.optString("position")) == null || ((iHashCode = strOptString.hashCode()) == -1864965817 ? !strOptString.equals("quick_share_more") : !(iHashCode == 115029 ? strOptString.equals("top") : iHashCode == 528872205 && strOptString.equals("quick_share")))) {
            strOptString = "inside";
        }
        AbstractC1805820wz3.LJIJJ = strOptString;
        c1805830wz4.LJIIZILJ();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService
    public void getShareInfo(String channel, boolean z, final ShareService.OnGetShareInfoListener onGetShareInfoListener) throws JSONException {
        BdpCpApiInvokeParam bdpCpApiInvokeParamBuild;
        Intrinsics.checkNotNullParameter(channel, "channel");
        IApiRuntime apiRuntime = ((CpApiService) getAppContext().getService(CpApiService.class)).getApiRuntime();
        String currentWebViewUrl = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getCurrentWebViewUrl();
        if (TextUtils.isEmpty(currentWebViewUrl)) {
            currentWebViewUrl = null;
        }
        this.a = new ShareService.ShareInterceptor() { // from class: X.0J9q
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService.ShareInterceptor
            public final boolean onIntercept(boolean z2, JSONObject result, String errMsg) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                if (z2) {
                    ShareService.OnGetShareInfoListener onGetShareInfoListener2 = onGetShareInfoListener;
                    if (onGetShareInfoListener2 != null) {
                        onGetShareInfoListener2.onSuccess(result);
                        return true;
                    }
                    return true;
                }
                ShareService.OnGetShareInfoListener onGetShareInfoListener3 = onGetShareInfoListener;
                if (onGetShareInfoListener3 == null) {
                    return true;
                }
                onGetShareInfoListener3.onFail(errMsg);
                return true;
            }
        };
        if (z) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("position", "top");
            OnShareAppMessageApiInvokeParamBuilder onShareAppMessageApiInvokeParamBuilderCreate = OnShareAppMessageApiInvokeParamBuilder.create();
            onShareAppMessageApiInvokeParamBuilderCreate.channel(channel);
            onShareAppMessageApiInvokeParamBuilderCreate.webViewUrl(currentWebViewUrl);
            onShareAppMessageApiInvokeParamBuilderCreate.extra(jSONObject);
            bdpCpApiInvokeParamBuild = onShareAppMessageApiInvokeParamBuilderCreate.build();
        } else {
            OnShareAppMessageApiInvokeParamBuilder onShareAppMessageApiInvokeParamBuilderCreate2 = OnShareAppMessageApiInvokeParamBuilder.create();
            onShareAppMessageApiInvokeParamBuilderCreate2.channel(channel);
            onShareAppMessageApiInvokeParamBuilderCreate2.webViewUrl(currentWebViewUrl);
            bdpCpApiInvokeParamBuild = onShareAppMessageApiInvokeParamBuilderCreate2.build();
        }
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "when (isMenuShare) {\n   …)\n            }\n        }");
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).handleApiInvoke(ApiInvokeInfo.Builder.Companion.create(apiRuntime, "onShareAppMessage", bdpCpApiInvokeParamBuild).build());
    }
}
