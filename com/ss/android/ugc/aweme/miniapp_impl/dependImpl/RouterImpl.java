package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import X.C0LKC;
import X.C1081320e8V;
import X.C1554370qRU;
import X.C1606010rmm;
import X.C20673115oE;
import X.InterfaceC20696715s2;
import X.InterfaceC20704415tH;
import Y.ACallableS33S0400000_42;
import Y.ACallableS34S0201000_42;
import Y.ACallableS70S0300000_42;
import Y.ARunnableS39S0400000_42;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.hostimpl.im.BdpDouYinOpenAuthRequest;
import com.bytedance.bdp.serviceapi.hostimpl.im.PrivacyAgreementConfig;
import com.bytedance.bdp.serviceapi.hostimpl.im.ShowDouYinOpenAuthListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.account.common.model.SendAuth$Request;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.IncentiveCardResultListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_api.listener.OpenPlatformMethodListener;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroShareInfo;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.MiniAppCommandChannel;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.MiniAppQrShareDialog;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.ShareMicroGameActivity;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.RouterService_extension;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MicroAppSharePackage;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.tt.appbrandimpl.MiniAppRedundantServiceImpl;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class RouterImpl implements IRouterDepend {
    public InterfaceC20704415tH LIZ;

    /* loaded from: classes50.dex */
    public class c {
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final Activity getCurForeGroundActivity() {
        return AppMonitor.INSTANCE.getCurrentActivity();
    }

    /* loaded from: classes38.dex */
    public class b implements InterfaceC20696715s2 {
        public final /* synthetic */ OnMicroShareEventListener LIZ;

        @Override // X.InterfaceC20696715s2
        public final void LIZ() {
        }

        @Override // X.InterfaceC20696715s2
        public final void onDismiss() {
        }

        @Override // X.InterfaceC20696715s2
        public final void onCancel() {
            OnMicroShareEventListener onMicroShareEventListener = this.LIZ;
            if (onMicroShareEventListener != null) {
                onMicroShareEventListener.onCancel("");
            }
        }

        public b(OnMicroShareEventListener onMicroShareEventListener) {
            this.LIZ = onMicroShareEventListener;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void fetchAnchorList() {
        AnchorListService.LJIIIIZZ().LJI(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.RouterImpl.3
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        });
    }

    /* loaded from: classes38.dex */
    public class a implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ Activity a;
        public final /* synthetic */ OnMicroShareEventListener b;
        public final /* synthetic */ ArrayList c;

        @Override // java.lang.Runnable
        public final void run() {
            RouterImpl routerImpl = RouterImpl.this;
            ShareDependService.LIZ.getClass();
            routerImpl.LIZ = C1081320e8V.LIZ().LJJIIZ(this.a, this.b, true, this.c);
        }

        public a(Activity activity, OnMicroShareEventListener onMicroShareEventListener, ArrayList arrayList) {
            this.a = activity;
            this.b = onMicroShareEventListener;
            this.c = arrayList;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void updateMicroRecord() {
        SharePrefCacheItem<Boolean> showMiniAppFreshGuideNotify = SharePrefCache.inst().getShowMiniAppFreshGuideNotify();
        Boolean bool = Boolean.TRUE;
        showMiniAppFreshGuideNotify.LIZLLL(bool, false);
        SharePrefCache.inst().getShowMiniAppFreshGuideBubble().LIZLLL(bool, false);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final boolean openThirdAppSuccess() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (applicationContext != null) {
            try {
                if (ToolUtils.isApplicationForeground(applicationContext, applicationContext.getPackageName()) && System.currentTimeMillis() - AppMonitor.INSTANCE.getLastTimeEnterBackground() >= 5000) {
                    return false;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.dep1.RouterImpl", "isappfor3", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return true;
    }

    public class d implements IAuthHalfResponseListener {
        public final /* synthetic */ ShowDouYinOpenAuthListener a;

        public d(ShowDouYinOpenAuthListener showDouYinOpenAuthListener) {
            this.a = showDouYinOpenAuthListener;
        }

        @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
        public final void onCancel(SendAuth$Response sendAuth$Response, String str) {
            ShowDouYinOpenAuthListener showDouYinOpenAuthListener = this.a;
            if (showDouYinOpenAuthListener != null) {
                showDouYinOpenAuthListener.onFail(sendAuth$Response.errorCode, sendAuth$Response.errorMsg);
            }
        }

        @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
        public final void onError(SendAuth$Response sendAuth$Response, String str) {
            ShowDouYinOpenAuthListener showDouYinOpenAuthListener = this.a;
            if (showDouYinOpenAuthListener != null) {
                showDouYinOpenAuthListener.onFail(sendAuth$Response.errorCode, sendAuth$Response.errorMsg);
            }
        }

        @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
        public final void onSuccess(SendAuth$Response sendAuth$Response, String str) {
            ShowDouYinOpenAuthListener showDouYinOpenAuthListener = this.a;
            if (showDouYinOpenAuthListener != null) {
                showDouYinOpenAuthListener.onSuccess(sendAuth$Response.grantedPermissions, sendAuth$Response.authCode, sendAuth$Response.extras.getBoolean("with_privacy_agreement"));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void updateChatMergeImInfo(GlobalMicroAppParams.MicroShareInfo microShareInfo) {
        if (TextUtils.equals(microShareInfo.getShareType(), "chat_mergeIM") && this.LIZ != null) {
            microShareInfo.setShareType("chat_merge");
            ShareDependService.LIZ.getClass();
            C1081320e8V.LIZ().LIZ(this.LIZ, microShareInfo, null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1084000eCp LIZ(com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams.MicroShareInfo r16) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.RouterImpl.LIZ(com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams$MicroShareInfo):X.0eCp");
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void startQRCodePermissionActivity(Activity activity, boolean z) {
        QrCodeImpl.LJIIJJI().LJIIJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void openAwemeDetailActivity(Activity activity, Intent intent) {
        if (intent != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, new Uri.Builder().scheme("aweme").authority("detail").build().toString());
            smartRouteBuildRoute.withParam(intent);
            smartRouteBuildRoute.open();
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final boolean handleAppbrandDisablePage(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("web_url");
            String strOptString2 = jSONObject.optString("web_title");
            if (jSONObject.optBoolean("is_half_page")) {
                Bundle bundle = new Bundle();
                bundle.putString("url", strOptString);
                bundle.putString(MiPushMessage.KEY_TITLE, strOptString2);
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity instanceof FragmentActivity) {
                    FragmentManager supportFragmentManager = ((FragmentActivity) topActivity).getSupportFragmentManager();
                    if (C1606010rmm.LIZIZ.LJIILIIL() != null) {
                        IHostLiveAd iHostLiveAdLJIILIIL = C1606010rmm.LIZIZ.LJIILIIL();
                        Objects.requireNonNull(iHostLiveAdLJIILIIL);
                        iHostLiveAdLJIILIIL.getLiveAdLandingPageDialogFragment(context, bundle, supportFragmentManager).show();
                        return true;
                    }
                    return true;
                }
                return true;
            }
            Intent intent = new Intent();
            intent.setFlags(268435456);
            if (!TextUtils.isEmpty(strOptString2)) {
                intent.putExtra(MiPushMessage.KEY_TITLE, strOptString2);
            }
            intent.setData(Uri.parse(strOptString));
            AppBaseUtils.LIZJ(context, intent);
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.RouterImpl", "happ4dis4pag", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void openShareGameActivity(Activity activity, GlobalMicroAppParams.MicroShareInfo microShareInfo) {
        ShareDependService.LIZ.getClass();
        MicroAppSharePackage microAppSharePackageLJIILJJIL = C1081320e8V.LIZ().LJIILJJIL(microShareInfo);
        Bundle extras = microAppSharePackageLJIILJJIL.getExtras();
        extras.putString("token", microShareInfo.getToken());
        MicroShareInfo microShareInfo2 = new MicroShareInfo();
        microShareInfo2.setChannel("awe_friend");
        extras.putString(MiPushMessage.KEY_EXTRA, GsonProtectorUtils.toJson(new Gson(), microShareInfo2));
        GlobalMicroAppParams.AppInfoEntity appInfo = microShareInfo.getAppInfo();
        if (appInfo != null && !TextUtils.isEmpty(appInfo.getAppId())) {
            extras.putString(Constants.APP_ID, appInfo.getAppId());
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("share_package", microAppSharePackageLJIILJJIL);
        Intent intent = new Intent(activity, (Class<?>) ShareMicroGameActivity.class);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void showIncentiveCard(FragmentActivity fragmentActivity, int i, IncentiveCardResultListener incentiveCardResultListener) {
        EnsureManager.ensureNotReachHere("功能已下线，预期不会走到这里");
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void openAdWebUrl(Context context, String str, String str2) {
        openAdWebUrl(context, str, str2, null, 0L, null, null, null, 0, 0);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void openFancyQrCodeDialog(Activity activity, GlobalMicroAppParams.MicroShareInfo microShareInfo, OnMicroShareEventListener onMicroShareEventListener) {
        Task.call(new ACallableS33S0400000_42(this, activity, microShareInfo, onMicroShareEventListener, 0), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void openShareDialog(Activity activity, OnMicroShareEventListener onMicroShareEventListener, ArrayList<String> arrayList) {
        BdpPool.runOnMain(new a(activity, onMicroShareEventListener, arrayList));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void screenShotQrShare(Activity activity, Object obj, OnMicroShareEventListener onMicroShareEventListener) {
        Task.call(new ACallableS70S0300000_42(activity, obj, onMicroShareEventListener, 0), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void openShareCommandDialog(Activity activity, GlobalMicroAppParams.MicroShareInfo microShareInfo, OnMicroShareEventListener onMicroShareEventListener) {
        if (microShareInfo != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new MiniAppQrShareDialog(activity, LIZ(microShareInfo), onMicroShareEventListener, new b(onMicroShareEventListener)));
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void openShareDialog(Activity activity, String[] strArr, OnMicroShareEventListener onMicroShareEventListener) {
        BdpPool.runOnMain(new ARunnableS39S0400000_42(this, activity, strArr, onMicroShareEventListener, 1));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final boolean openSSLocalUrl(Context context, String str, String str2) {
        if (!TextUtils.equals("sslocal", str2) && !TextUtils.equals("localsdk", str2) && !TextUtils.equals("aweme", str2)) {
            return false;
        }
        MiniAppRedundantServiceImpl.createIMiniAppRedundantServicebyMonsterPlugin(false).startAdsAppActivity(context, str);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void showDouYinOpenAuthHalf(FragmentActivity fragmentActivity, BdpDouYinOpenAuthRequest bdpDouYinOpenAuthRequest, ShowDouYinOpenAuthListener showDouYinOpenAuthListener) {
        SendAuth$Request sendAuth$Request = new SendAuth$Request();
        sendAuth$Request.clientKey = bdpDouYinOpenAuthRequest.getClientKey();
        sendAuth$Request.state = bdpDouYinOpenAuthRequest.getState();
        sendAuth$Request.scope = bdpDouYinOpenAuthRequest.getScope();
        sendAuth$Request.optionalScope0 = bdpDouYinOpenAuthRequest.getOptionalScope0();
        sendAuth$Request.optionalScope1 = bdpDouYinOpenAuthRequest.getOptionalScope1();
        sendAuth$Request.authFrom = "wap_to_native";
        PrivacyAgreementConfig privacyAgreementConfig = bdpDouYinOpenAuthRequest.getPrivacyAgreementConfig();
        if (privacyAgreementConfig != null) {
            if (sendAuth$Request.extras == null) {
                sendAuth$Request.extras = new Bundle();
            }
            sendAuth$Request.extras.putString("privacy_agreement_title", privacyAgreementConfig.getPrivacyAgreementTitle());
            sendAuth$Request.extras.putString("privacy_agreement_url", privacyAgreementConfig.getPrivacyAgreementUrl());
            sendAuth$Request.extras.putString("privacy_scopes", privacyAgreementConfig.getPrivacyScopes());
        }
        if (sendAuth$Request.extras == null) {
            sendAuth$Request.extras = new Bundle();
        }
        sendAuth$Request.extras.putBoolean("not_skip_confirm", bdpDouYinOpenAuthRequest.getNotSkipConfirm());
        Bundle bundle = new Bundle();
        sendAuth$Request.toBundle(bundle);
        if (!TextUtils.isEmpty(bdpDouYinOpenAuthRequest.getVerifyScope())) {
            bundle.putString("_aweme_params_verify_scope", bdpDouYinOpenAuthRequest.getVerifyScope());
        }
        if (!TextUtils.isEmpty(bdpDouYinOpenAuthRequest.getCommentId())) {
            bundle.putString("_bytedance_params_auth_comment_id", bdpDouYinOpenAuthRequest.getCommentId());
        }
        OpenPlatformServiceImpl.LJJIII().openLoadingAuthDialog(bundle, new d(showDouYinOpenAuthListener), fragmentActivity, AuthJsbType.AUTH_NORMAL);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void callOpenPlatformMethod(FragmentActivity fragmentActivity, String str, String str2, OpenPlatformMethodListener openPlatformMethodListener) {
        new C0LKC(str, str2).LIZ(fragmentActivity, openPlatformMethodListener);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final boolean startImagePreviewActivity(Activity activity, String str, List<String> list, int i) {
        Task.call(new ACallableS34S0201000_42(activity, i, list, 0), Task.UI_THREAD_EXECUTOR);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void openQrShareActivity(Activity activity, Intent intent, GlobalMicroAppParams.MicroShareInfo microShareInfo, OnMicroShareEventListener onMicroShareEventListener) {
        ShareDependService.LIZ.getClass();
        intent.putExtra("share_package", C1081320e8V.LIZ().LJIILJJIL(microShareInfo));
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void openImShareActivity(Activity activity, Intent intent, GlobalMicroAppParams.MicroShareInfo microShareInfo, String str, OnMicroShareEventListener onMicroShareEventListener) {
        ShareDependService.LIZ.getClass();
        MicroAppSharePackage microAppSharePackageLJIILJJIL = C1081320e8V.LIZ().LJIILJJIL(microShareInfo);
        microAppSharePackageLJIILJJIL.getExtras().putString("enter_from", str);
        intent.putExtra("share_package", microAppSharePackageLJIILJJIL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final boolean openProfile(Context context, String str, String str2, String str3, String str4, boolean z) {
        try {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//user/profile");
            smartRouteBuildRoute.withParam("uid", str);
            smartRouteBuildRoute.withParam("sec_user_id", str2);
            smartRouteBuildRoute.withParam("enter_from", str3);
            smartRouteBuildRoute.withParam("enter_method", str4);
            smartRouteBuildRoute.withParam("is_notify_miniapp_follow_status", z);
            smartRouteBuildRoute.withParam("is_have_intents", true);
            RouterService_extension.open(smartRouteBuildRoute, new OfgAppIdToken(ClientKey.MicroApp, ""));
            return true;
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.RouterImpl", "oppro", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openProfile:RouterService#open occurred ofg exception! err=");
            sb.append(e);
            BdpLogger.i("RouterImpl", StringBuilderCache.release(sb));
            return true;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void showCommandDialog(Activity activity, String str, String str2, String str3, String str4, OnMicroShareEventListener onMicroShareEventListener) {
        IntentChannel wechatMomentChannel;
        if (TextUtils.equals(str4, "weixin")) {
            wechatMomentChannel = new WechatChannel();
        } else if (TextUtils.equals(str4, "qq")) {
            wechatMomentChannel = new QQChannel();
        } else if (TextUtils.equals(str4, "qzone")) {
            wechatMomentChannel = new QzoneChannel();
        } else if (TextUtils.equals(str4, "weixin_moments")) {
            wechatMomentChannel = new WechatMomentChannel();
        } else {
            onMicroShareEventListener.onFail(null);
            return;
        }
        new MiniAppCommandChannel(wechatMomentChannel, str, str2, str3, onMicroShareEventListener).LJI(activity, new C20673115oE());
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend
    public final void openAdWebUrl(Context context, String str, String str2, String str3, long j, String str4, String str5, String str6, int i, int i2) {
        C1554370qRU c1554370qRU = new C1554370qRU();
        c1554370qRU.LIZIZ = str3;
        c1554370qRU.LIZ = Long.valueOf(j);
        c1554370qRU.LIZJ = str4;
        c1554370qRU.LIZLLL = str5;
        c1554370qRU.LJ = str6;
        c1554370qRU.LJI = i;
        c1554370qRU.LJII = i2;
        c1554370qRU.LJIIJ = 7;
        AdOpenUtilsService.LIZ().LJJII(context, str, str2, c1554370qRU);
    }
}
