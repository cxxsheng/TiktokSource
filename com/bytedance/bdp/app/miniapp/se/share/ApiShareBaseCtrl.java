package com.bytedance.bdp.app.miniapp.se.share;

import X.C1806670x0Q;
import X.C1806890x0m;
import X.C1807180x1F;
import X.C493440JGp;
import X.InterfaceC1807140x1B;
import X.InterfaceC1807230x1K;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.chain.SuspendEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.NetResultHelper;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.DefServerErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareErr;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.manager.ActivityStackUtils;
import com.tt.miniapp.signature.SignatureContextService;
import com.tt.miniapphost.util.JsonBuilder;
import com.tt.miniapphost.util.TimeMeter;
import com.tt.option.share.ShareInfoModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class ApiShareBaseCtrl implements BdpShareCallback {
    public static String LJIJ = "inside";
    public final BdpAppContext LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public boolean LJ = true;
    public boolean LJFF;
    public boolean LJI;
    public ShareService.ShareInterceptor LJII;
    public final C1807180x1F LJIIIIZZ;
    public AtomicBoolean LJIIIZ;
    public AtomicBoolean LJIIJ;
    public AtomicBoolean LJIIJJI;
    public AtomicBoolean LJIIL;
    public InterfaceC1807140x1B LJIILIIL;
    public ShareInfoModel LJIILJJIL;
    public final ShareRequester LJIILL;
    public final ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> LJIILLIIL;
    public final C1806890x0m LJIIZILJ;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    public void onProcess(BdpShareCallback.ProcessResult processResult) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    public void onProcessEvent(String str, String str2) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    public final void onPublishResponseFinish(boolean z, String str, boolean z2, String str2, String str3) {
    }

    public enum ServerErrorNo {
        DEFAULT(0),
        GET_USERINFO_FAILED(12013),
        USER_HAS_NO_PERMISSION(12014),
        VIDEO_SHARE_PATH_VERIFY_FAIL(12015),
        VIDEO_SHARE_SPU_ID_INVALID(12016),
        SPECIFY_SHARE_PAGE_VERIFY_FAIL(12017),
        SHARE_CHANNEL_BLOCKED(12026);

        public final int errorNo;

        public int getErrorNo() {
            return this.errorNo;
        }

        public static ServerErrorNo getByValue(int i) {
            for (ServerErrorNo serverErrorNo : values()) {
                if (serverErrorNo.getErrorNo() == i) {
                    return serverErrorNo;
                }
            }
            return DEFAULT;
        }

        ServerErrorNo(int i) {
            this.errorNo = i;
        }
    }

    public final void LJIILL() {
        final String string = ResUtils.getString(R.string.__res_0x7f115abc);
        BdpPool.runOnMain(new Runnable() { // from class: X.0x0h
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (this.b.LJII() == null) {
                    return;
                }
                JsonBuilder jsonBuilder = new JsonBuilder();
                jsonBuilder.put(MiPushMessage.KEY_TITLE, string);
                jsonBuilder.put("duration", 1500);
                jsonBuilder.build();
                ((BasicUiService) this.b.LIZ.getService(BasicUiService.class)).showToast(string, 1000L);
            }
        });
    }

    public final void LJ() {
        this.LJIILLIIL.onCompleted(ExtendDataFetchResult.Companion.createOK(new SandboxJsonObject()));
    }

    public final String LJIIIZ() {
        if (TextUtils.isEmpty(this.LJIILJJIL.shareType)) {
            return "";
        }
        return this.LJIILJJIL.shareType;
    }

    public final boolean LJIIJJI() {
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        if (shareInfoModel == null || TextUtils.isEmpty(shareInfoModel.innerChannel)) {
            return false;
        }
        return this.LJIILJJIL.innerChannel.equals("token");
    }

    public final boolean LJIIL() {
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        if (shareInfoModel == null || TextUtils.isEmpty(shareInfoModel.innerChannel)) {
            return false;
        }
        return this.LJIILJJIL.innerChannel.equals(UGCMonitor.TYPE_VIDEO);
    }

    public final void LIZIZ() {
        ExtendDataFetchListener<SandboxJsonObject, ShareAppMsgError> extendDataFetchListener = this.LJIILLIIL;
        ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
        ResultType resultType = ResultType.ERROR_USER_CANCEL;
        extendDataFetchListener.onCompleted(companion.createSpecifyCommonError(resultType, resultType.getDesc()));
        ShareService.ShareInterceptor shareInterceptor = this.LJII;
        if (shareInterceptor != null) {
            shareInterceptor.LIZ(false, new JSONObject(), "cancel", null);
        }
    }

    public final Activity LJII() {
        Activity resumedActivity = ActivityStackUtils.INSTANCE.getResumedActivity();
        Class<? extends Activity> miniAppBulletActivityClass = ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).getMiniAppBulletActivityClass();
        if (resumedActivity != null && miniAppBulletActivityClass != null && TextUtils.equals(resumedActivity.getClass().getName(), miniAppBulletActivityClass.getName())) {
            return resumedActivity;
        }
        return this.LIZ.getCurrentActivity();
    }

    public final void LJIILIIL() {
        if (this.LJIIL == null) {
            this.LJIIL = new AtomicBoolean(true);
        }
        InnerEventHelper.mpShareWindow(this.LIZ, LJIIJ(null), LJIJ, LJIIIIZZ(), this.LJIILJJIL.shareType, "cancel", System.currentTimeMillis(), null);
        LIZIZ();
        LJIILL();
    }

    public final String LJIIIIZZ() {
        String valueFromQuery = this.LJIILJJIL.getValueFromQuery("content_type");
        if (TextUtils.isEmpty(valueFromQuery)) {
            if (TextUtils.equals(this.LJIILJJIL.innerChannel, UGCMonitor.TYPE_ARTICLE)) {
                valueFromQuery = "mp_article";
            } else if (TextUtils.equals(this.LJIILJJIL.innerChannel, UGCMonitor.TYPE_VIDEO)) {
                if (this.LJIILJJIL.isExtraContainVideoPath()) {
                    valueFromQuery = "screen_record";
                } else {
                    valueFromQuery = UGCMonitor.TYPE_SHORT_VIDEO;
                }
            } else {
                valueFromQuery = "mp";
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryString= ");
        sb.append(this.LJIILJJIL.queryString);
        sb.append(" query= ");
        sb.append(this.LJIILJJIL.query);
        sb.append(" contentType=");
        sb.append(valueFromQuery);
        BdpLogger.i("ApiShareBaseCtrl", StringBuilderCache.release(sb));
        return valueFromQuery;
    }

    public final void LJIILLIIL() {
        this.LJIIIZ = new AtomicBoolean(false);
        if (TextUtils.isEmpty(this.LJIILJJIL.imageUrl) || !((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).solidifyImageWhenImageShare()) {
            return;
        }
        this.LJIIIZ.set(true);
        ShareRequester shareRequester = this.LJIILL;
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        boolean z = shareInfoModel.withScreenShotImg;
        shareRequester.getClass();
        String str = shareInfoModel.imageUrl;
        Intrinsics.checkNotNullExpressionValue(str, "shareInfoModel.imageUrl");
        shareRequester.LJIILLIIL(3, str, z).map(new ALambdaS948S0100000_11(shareInfoModel, 188)).map(new ICnCall<NetResult<ShareInfoModel>, Object>() { // from class: X.0x0d
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<ShareInfoModel> netResult, Flow flow) {
                NetResult<ShareInfoModel> netResult2 = netResult;
                AtomicBoolean atomicBoolean = this.LIZ.LJIIIZ;
                if (atomicBoolean != null) {
                    atomicBoolean.set(false);
                }
                ShareInfoModel shareInfoModel2 = netResult2.data;
                if (shareInfoModel2 != null) {
                    this.LIZ.LJIILJJIL.imageUrl = shareInfoModel2.imageUrl;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("upload_image success, result url = ");
                    sb.append(this.LIZ.LJIILJJIL.imageUrl);
                    BdpLogger.i("ApiShareBaseCtrl", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("upload image fail, errMsg = ");
                    sb2.append(netResult2.errInfo.msg);
                    BdpLogger.i("ApiShareBaseCtrl", StringBuilderCache.release(sb2));
                    ApiShareBaseCtrl apiShareBaseCtrl = this.LIZ;
                    BdpAppContext bdpAppContext = apiShareBaseCtrl.LIZ;
                    ShareInfoModel shareInfoModel3 = apiShareBaseCtrl.LJIILJJIL;
                    C484580Isf.LIZ(bdpAppContext, shareInfoModel3.innerChannel, shareInfoModel3.from, ShareErr.UPLOAD_IMAGE_FAIL, netResult2.errInfo.msg);
                }
                InterfaceC1807140x1B interfaceC1807140x1B = this.LIZ.LJIILIIL;
                if (interfaceC1807140x1B != null) {
                    interfaceC1807140x1B.LIZ();
                    this.LIZ.LJIILIIL = null;
                }
                return null;
            }
        }).start(null);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    public void onCancel(String str) {
        BdpAppContext bdpAppContext = this.LIZ;
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        InnerEventHelper.mpShareObserver(bdpAppContext, shareInfoModel.innerChannel, shareInfoModel.from, "back_host", shareInfoModel.getExtra().getAliasId(), "cancel", false);
    }

    public final void LIZJ(ShareAppMsgError shareAppMsgError) {
        this.LJIILLIIL.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail(shareAppMsgError));
        ShareService.ShareInterceptor shareInterceptor = this.LJII;
        if (shareInterceptor != null) {
            shareInterceptor.LIZ(false, new JSONObject(), String.valueOf(shareAppMsgError.getValue()), shareAppMsgError);
        }
    }

    public final void LIZLLL(String str) {
        if (TextUtils.equals(str, "use cut template fail")) {
            this.LJIILLIIL.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail(ShareAppMsgError.USE_CUT_TEMPLATE_FAIL));
            ShareService.ShareInterceptor shareInterceptor = this.LJII;
            if (shareInterceptor != null) {
                shareInterceptor.LIZ(false, new JSONObject(), str, null);
                return;
            }
            return;
        }
        this.LJIILLIIL.onCompleted(ExtendDataFetchResult.Companion.createInternalError(str));
        ShareService.ShareInterceptor shareInterceptor2 = this.LJII;
        if (shareInterceptor2 != null) {
            shareInterceptor2.LIZ(false, new JSONObject(), str, null);
        }
    }

    public final void LJFF(ErrorInfo errorInfo) {
        String message;
        this.LJIILLIIL.onCompleted(NetResultHelper.convertExtendDataServerError(errorInfo));
        ShareService.ShareInterceptor shareInterceptor = this.LJII;
        if (shareInterceptor != null) {
            JSONObject jSONObject = new JSONObject();
            Throwable th = errorInfo.tr;
            if (th == null) {
                message = errorInfo.msg;
            } else {
                message = th.getMessage();
            }
            shareInterceptor.LIZ(false, jSONObject, message, null);
        }
    }

    public final String LJIIJ(String str) {
        if (LJIIJJI()) {
            return "token";
        }
        String strOptString = "link";
        if (!TextUtils.isEmpty(str)) {
            try {
                strOptString = new JSONObject(str).optString("share_method", "link");
                return strOptString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sha.api4", "gmpshmet", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.i("ApiShareBaseCtrl", "share callback lack field:share_method");
            }
        }
        return strOptString;
    }

    public final void LJIILJJIL(final boolean z) {
        long jCurrentMillis = 6000 - (TimeMeter.currentMillis() - this.LIZLLL);
        if (jCurrentMillis < PageSessionHandleDelay.DEFAULT) {
            jCurrentMillis = PageSessionHandleDelay.DEFAULT;
        }
        Chain<N> map = this.LJIILL.LJIILJJIL(this.LJIILJJIL, jCurrentMillis).map((ICnCall<NetResult<ShareInfoModel>, N>) new ICnCall<NetResult<ShareInfoModel>, ShareInfoModel>() { // from class: X.0x0T
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final ShareInfoModel call(NetResult<ShareInfoModel> netResult, Flow flow) {
                ShareErr shareErr;
                NetResult<ShareInfoModel> netResult2 = netResult;
                AtomicBoolean atomicBoolean = this.LIZ.LJIIJJI;
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                }
                if (netResult2.data != null) {
                    this.LIZ.LJIIIIZZ.LIZ("success", null);
                    this.LIZ.LJIILJJIL = netResult2.data;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request share_message success, imageUrl = ");
                    sb.append(this.LIZ.LJIILJJIL.imageUrl);
                    BdpLogger.i("ApiShareBaseCtrl", StringBuilderCache.release(sb));
                    return netResult2.data;
                }
                ErrorInfo errorInfo = netResult2.errInfo;
                String strBuildNativeErrorMsg = errorInfo.msg;
                if (errorInfo.errCode == DefServerErrorCode.permissionErr.code) {
                    this.LIZ.LIZJ(ShareAppMsgError.PERMISSION_DENIED);
                    shareErr = ShareErr.SHARE_APP_PERMISSION_DENIED;
                } else {
                    this.LIZ.LJFF(errorInfo);
                    shareErr = ShareErr.SHARE_REQUEST_ERROR;
                    ErrorInfo errorInfo2 = netResult2.errInfo;
                    if (errorInfo2.errCode == DefLocalErrorCode.netError.code) {
                        strBuildNativeErrorMsg = errorInfo2.netMsg;
                    }
                    Throwable th = errorInfo2.tr;
                    if (th != null) {
                        BdpRequestHelper bdpRequestHelper = BdpRequestHelper.INSTANCE;
                        int iBuildNativeErrorCode = bdpRequestHelper.buildNativeErrorCode(th);
                        switch (iBuildNativeErrorCode) {
                            case -108:
                            case -107:
                            case -106:
                            case -103:
                            case -102:
                            case -101:
                                strBuildNativeErrorMsg = bdpRequestHelper.buildNativeErrorMsg(iBuildNativeErrorCode);
                                shareErr = ShareErr.SHARE_REQUEST_USER_ERROR;
                                break;
                        }
                    }
                }
                if (netResult2.errInfo.tr != null) {
                    C1807180x1F c1807180x1F = this.LIZ.LJIIIIZZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get share info exception: ");
                    sb2.append(netResult2.errInfo.tr);
                    c1807180x1F.LIZ("fail", StringBuilderCache.release(sb2));
                } else {
                    this.LIZ.LJIIIIZZ.LIZ("fail", strBuildNativeErrorMsg);
                }
                this.LIZ.LJIILL();
                ApiShareBaseCtrl apiShareBaseCtrl = this.LIZ;
                apiShareBaseCtrl.LIZIZ = false;
                apiShareBaseCtrl.LIZJ = false;
                apiShareBaseCtrl.LJIIIZ = null;
                apiShareBaseCtrl.LJIIJJI = null;
                apiShareBaseCtrl.LJIIJ = null;
                apiShareBaseCtrl.LJIIL = null;
                apiShareBaseCtrl.LJIILIIL = null;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("request share info fail, error: ");
                sb3.append(strBuildNativeErrorMsg);
                BdpLogger.i("ApiShareBaseCtrl", StringBuilderCache.release(sb3));
                ApiShareBaseCtrl apiShareBaseCtrl2 = this.LIZ;
                BdpAppContext bdpAppContext = apiShareBaseCtrl2.LIZ;
                ShareInfoModel shareInfoModel = apiShareBaseCtrl2.LJIILJJIL;
                String str = shareInfoModel.innerChannel;
                String str2 = shareInfoModel.from;
                String str3 = shareInfoModel.functionFrom;
                String strLJIIJ = apiShareBaseCtrl2.LJIIJ("");
                String strLJIIIIZZ = this.LIZ.LJIIIIZZ();
                String strLJIIIZ = this.LIZ.LJIIIZ();
                ApiShareBaseCtrl apiShareBaseCtrl3 = this.LIZ;
                String str4 = apiShareBaseCtrl3.LJIILJJIL.shareAppInfo.appId;
                C484580Isf.LIZJ(bdpAppContext, str, str2, str3, "fail", strLJIIJ, strLJIIIIZZ, strLJIIIZ, shareErr, strBuildNativeErrorMsg, false, str4, apiShareBaseCtrl3.LIZ.getAppInfo().getAppId().equals(str4), 0);
                return null;
            }
        });
        map.runOnMain();
        map.map((ICnCall<N, N>) new ICnCall<ShareInfoModel, Object>() { // from class: X.0x0g
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(ShareInfoModel shareInfoModel, Flow flow) throws JSONException {
                ShareInfoModel shareInfoModel2 = shareInfoModel;
                if (shareInfoModel2 != null) {
                    final ApiShareBaseCtrl apiShareBaseCtrl = this.LIZIZ;
                    if (apiShareBaseCtrl.LJIILJJIL.imShareType == 1) {
                        final boolean z2 = z;
                        BdpLogger.i("ApiShareBaseCtrl", "deal with im card share");
                        Chain<Object> chainCreate = Chain.create();
                        chainCreate.runOnIO();
                        Chain<N> map2 = chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, Object>() { // from class: X.0x0b
                            @Override // com.bytedance.bdp.appbase.chain.ICnCall
                            public final Object call(Object obj, Flow flow2) throws SuspendEvent {
                                BdpShareBaseInfo.ShareExtraInfo shareExtraInfo = apiShareBaseCtrl.LJIILJJIL.shareExtra;
                                if (shareExtraInfo != null) {
                                    Object data = shareExtraInfo.getData("need_screenshot");
                                    if ((data instanceof Boolean) && ((Boolean) data).booleanValue()) {
                                        BdpLogger.i("ApiShareBaseCtrl", "im new share, need screen shot, upload");
                                        ApiShareBaseCtrl apiShareBaseCtrl2 = apiShareBaseCtrl;
                                        apiShareBaseCtrl2.LJIILJJIL.withScreenShotImg = true;
                                        C484490IsW c484490IsW = C484490IsW.LIZ;
                                        BdpAppContext appContext = apiShareBaseCtrl2.LIZ;
                                        c484490IsW.getClass();
                                        Intrinsics.checkNotNullParameter(appContext, "appContext");
                                        File fileLIZIZ = C484490IsW.LIZIZ(appContext, false, 480.0f);
                                        if (fileLIZIZ != null && fileLIZIZ.exists()) {
                                            final PuppetValue puppetValueSuspendChain = flow2.suspendChain();
                                            apiShareBaseCtrl.LJIILJJIL.imageUrl = fileLIZIZ.getAbsolutePath();
                                            apiShareBaseCtrl.LJIILLIIL();
                                            ApiShareBaseCtrl apiShareBaseCtrl3 = apiShareBaseCtrl;
                                            apiShareBaseCtrl3.LJIILIIL = new InterfaceC1807140x1B() { // from class: X.0x12
                                                @Override // X.InterfaceC1807140x1B
                                                public final void LIZ() {
                                                    BdpLogger.i("ApiShareBaseCtrl", "upload screen shot image end, request im share content");
                                                    puppetValueSuspendChain.resume(null);
                                                }
                                            };
                                            BdpPool.postMain(6000L, new RunnableC1806940x0r(apiShareBaseCtrl3));
                                            puppetValueSuspendChain.suspend();
                                            return null;
                                        }
                                        return null;
                                    }
                                    return null;
                                }
                                return null;
                            }
                        });
                        map2.runOnMain();
                        map2.map((ICnCall<N, N>) new ICnCall<Object, Object>() { // from class: X.0x0i
                            @Override // com.bytedance.bdp.appbase.chain.ICnCall
                            public final Object call(Object obj, Flow flow2) {
                                BdpLogger.i("ApiShareBaseCtrl", "request share content");
                                final ApiShareBaseCtrl apiShareBaseCtrl2 = apiShareBaseCtrl;
                                final ShareInfoModel shareInfoModel3 = apiShareBaseCtrl2.LJIILJJIL;
                                final boolean z3 = z2;
                                Chain<NetResult<ShareInfoModel>> chainLJIILIIL = apiShareBaseCtrl2.LJIILL.LJIILIIL(shareInfoModel3);
                                chainLJIILIIL.runOnMain();
                                chainLJIILIIL.map((ICnCall<NetResult<ShareInfoModel>, N>) new ICnCall<NetResult<ShareInfoModel>, Object>() { // from class: X.0x0Z
                                    @Override // com.bytedance.bdp.appbase.chain.ICnCall
                                    public final Object call(NetResult<ShareInfoModel> netResult, Flow flow3) throws JSONException {
                                        String str;
                                        NetResult<ShareInfoModel> netResult2 = netResult;
                                        if (netResult2 != null && netResult2.data != null) {
                                            apiShareBaseCtrl2.LJIIIIZZ.LIZ("success", null);
                                            apiShareBaseCtrl2.LJIILJJIL = netResult2.data;
                                            BdpLogger.i("ApiShareBaseCtrl", "request share content success, do share ");
                                            apiShareBaseCtrl2.LJI(shareInfoModel3, z3);
                                            return null;
                                        }
                                        C1807180x1F c1807180x1F = apiShareBaseCtrl2.LJIIIIZZ;
                                        if (netResult2 == null) {
                                            str = "share failed";
                                        } else {
                                            str = netResult2.errInfo.msg;
                                        }
                                        c1807180x1F.LIZ("fail", str);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("requestShareContent error happened, result = ");
                                        sb.append(netResult2);
                                        BdpLogger.i("ApiShareBaseCtrl", StringBuilderCache.release(sb));
                                        BdpAppContext bdpAppContext = apiShareBaseCtrl2.LIZ;
                                        ShareInfoModel shareInfoModel4 = shareInfoModel3;
                                        C484580Isf.LIZ(bdpAppContext, shareInfoModel4.innerChannel, shareInfoModel4.from, ShareErr.SHARE_REQUEST_ERROR, "shareContent");
                                        if (netResult2 != null) {
                                            apiShareBaseCtrl2.LJFF(netResult2.errInfo);
                                            return null;
                                        }
                                        apiShareBaseCtrl2.LIZLLL("request share content fail");
                                        return null;
                                    }
                                }).start();
                                return null;
                            }
                        }).start();
                        return null;
                    }
                    apiShareBaseCtrl.LJI(shareInfoModel2, z);
                    return null;
                }
                return null;
            }
        }).start(null);
    }

    public final void LJIIZILJ(JSONObject jSONObject) {
        String str;
        jSONObject.remove("shareWithBgmId");
        switch (jSONObject.optInt("shareWithShareBgmStatusCode", -1)) {
            case 500000:
                str = "success";
                break;
            case 500001:
            case 500004:
                str = "fail to fetch bgm";
                break;
            case 500002:
                str = "bgm not pgc music";
                break;
            case 500003:
                str = "fail to download bgm";
                break;
            case 500005:
                str = "fail to parse url link";
                break;
            case 500006:
                str = "user interrupt music download";
                break;
            default:
                str = null;
                break;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put("shareWithShareBgmStatus", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.sha.api4", "tra2defbgmres", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("ApiShareBaseCtrl", "transformDefaultBgmResult", e);
            }
        }
        jSONObject.remove("shareWithShareBgmStatusCode");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    public void onFail(String str, JSONArray jSONArray) {
        BdpAppContext bdpAppContext = this.LIZ;
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        InnerEventHelper.mpShareObserver(bdpAppContext, shareInfoModel.innerChannel, shareInfoModel.from, "back_host", shareInfoModel.getExtra().getAliasId(), "fail", false);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback
    public void onSuccess(String str, JSONArray jSONArray) {
        BdpAppContext bdpAppContext = this.LIZ;
        ShareInfoModel shareInfoModel = this.LJIILJJIL;
        InnerEventHelper.mpShareObserver(bdpAppContext, shareInfoModel.innerChannel, shareInfoModel.from, "back_host", shareInfoModel.getExtra().getAliasId(), "success", false);
    }

    public void LIZ(Activity activity, ShareInfoModel shareInfoModel) {
        BdpAppContext bdpAppContext = this.LIZ;
        ShareInfoModel shareInfoModel2 = this.LJIILJJIL;
        InnerEventHelper.mpShareObserver(bdpAppContext, shareInfoModel2.innerChannel, shareInfoModel2.from, "call_host", shareInfoModel2.getExtra().getAliasId(), null, true);
        ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).share(activity, shareInfoModel, this, null);
        ((ForeBackgroundService) this.LIZ.getService(ForeBackgroundService.class)).pauseBackgroundOverLimitTimeStrategy();
        if (this.LIZIZ) {
            InnerEventHelper.mpShareToPlatform(this.LIZ, LJIIJ(null), LJIJ, LJIIIIZZ(), LJIIIZ());
        }
        this.LIZ.removeLifeObserver(this.LJIIZILJ);
    }

    public final void LJI(ShareInfoModel shareInfoModel, boolean z) throws JSONException {
        BdpShareBaseInfo.ShareAppInfo shareAppInfo;
        String str;
        String signature;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do share, channel = ");
        sb.append(this.LJIILJJIL.innerChannel);
        sb.append(" shareType = ");
        sb.append(this.LJIILJJIL.shareType);
        BdpLogger.i("ApiShareBaseCtrl", StringBuilderCache.release(sb));
        AtomicBoolean atomicBoolean = this.LJIIL;
        if (atomicBoolean != null && atomicBoolean.get()) {
            return;
        }
        if (shareInfoModel != null && (shareAppInfo = shareInfoModel.shareAppInfo) != null && (str = shareAppInfo.schema) != null && !str.isEmpty()) {
            SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
            if (((SignatureContextService) this.LIZ.getService(SignatureContextService.class)).isEnabled() && (signature = ((SignatureContextService) this.LIZ.getService(SignatureContextService.class)).getSignature()) != null && !signature.isEmpty()) {
                builder.bdpLogField("xxig", signature);
            }
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild != null) {
                shareInfoModel.shareAppInfo.schema = schemaInfoBuild.toSchema();
            }
        }
        ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).registerShareCallback(this);
        JSONObject json = shareInfoModel.toJson();
        ShareService.ShareInterceptor shareInterceptor = this.LJII;
        if (shareInterceptor != null) {
            shareInterceptor.LIZ(true, json, "success", null);
            if (TextUtils.equals(shareInfoModel.from, "anchor")) {
                LJ();
            }
            ((ShareService) this.LIZ.getService(ShareService.class)).clearShareInterceptor();
            this.LJII = null;
            return;
        }
        if (!this.LJ && !this.LJI) {
            this.LJIILJJIL = shareInfoModel;
            this.LJFF = true;
            return;
        }
        this.LJI = false;
        if (!this.LIZJ && !z) {
            LJ();
        }
        Activity activityLJII = LJII();
        if (activityLJII != null) {
            shareInfoModel.shareDirect = Boolean.FALSE;
            LIZ(activityLJII, shareInfoModel);
        }
    }

    public ApiShareBaseCtrl(BdpAppContext bdpAppContext, ShareInfoModel shareInfoModel, C493440JGp c493440JGp) {
        final C1806670x0Q c1806670x0Q = (C1806670x0Q) this;
        C1806890x0m c1806890x0m = new C1806890x0m(c1806670x0Q);
        this.LJIIZILJ = c1806890x0m;
        this.LIZ = bdpAppContext;
        this.LJIILJJIL = shareInfoModel;
        this.LJIILL = new ShareRequester(bdpAppContext);
        this.LJIILLIIL = c493440JGp;
        bdpAppContext.addLifeObserver(c1806890x0m);
        C1807180x1F c1807180x1F = new C1807180x1F(LJII());
        this.LJIIIIZZ = c1807180x1F;
        c1807180x1F.LIZLLL = new InterfaceC1807230x1K() { // from class: X.0x16
            @Override // X.InterfaceC1807230x1K
            public final void onHide() {
            }

            @Override // X.InterfaceC1807230x1K
            public final void onShow() {
            }

            @Override // X.InterfaceC1807230x1K
            public final void onCancel() {
                c1806670x0Q.LJIILIIL();
            }
        };
        this.LJII = ((ShareService) bdpAppContext.getService(ShareService.class)).getShareInterceptor();
    }
}
