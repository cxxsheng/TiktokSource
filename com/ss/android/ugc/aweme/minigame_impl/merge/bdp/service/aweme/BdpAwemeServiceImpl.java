package com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.aweme;

import X.C0HIY;
import X.C1221210hm8;
import X.C1738700vEn;
import X.C1CFQ;
import X.C21324018Qh;
import X.C2250731CwO;
import X.C961720b1b;
import X.C964970b6q;
import X.InterfaceC967530bAy;
import Y.AObjectS143S0000000_53;
import Y.AObjectS831S0100000_50;
import Y.ARunnableS47S1200000_50;
import Y.ARunnableS8S2200000_50;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.byted.mgl.merge.service.api.aweme.AwemeHomePageCaptionListener;
import com.byted.mgl.merge.service.api.aweme.AwemeHomePageSideBarEntryAnimListener;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback;
import com.byted.mgl.merge.service.api.aweme.FollowDesignateAwemeUserCallback;
import com.byted.mgl.merge.service.api.aweme.GroupInfoCallback;
import com.byted.mgl.merge.service.api.aweme.JoinChatGroupCallback;
import com.byted.mgl.merge.service.api.aweme.JoinConversationCallback;
import com.byted.mgl.merge.service.api.aweme.OnInvitePanelCallback;
import com.byted.mgl.merge.service.api.aweme.OnProfileCardOpenCallback;
import com.byted.mgl.merge.service.api.aweme.OpenAwemeUserProfileCallback;
import com.byted.mgl.merge.service.api.aweme.RateAwemeOrderCallback;
import com.byted.mgl.merge.service.api.aweme.RequestAuthCodeListener;
import com.byted.mgl.merge.service.api.aweme.RequestAuthInfoListener;
import com.byted.mgl.merge.service.api.aweme.RequestAuthTicketListener;
import com.byted.mgl.merge.service.api.aweme.RequestLynxPaymentCallback;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthModel;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionAuthPopupConfig;
import com.byted.mgl.merge.service.api.permission.MglServerPermissionModel;
import com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestOptions;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.model.AwemeAccountInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.common.model.SendAuth$Request;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.ss.android.ugc.aweme.miniapp_api.experiment.BdpMiniGameGiftIconAb;
import com.ss.android.ugc.aweme.miniapp_api.experiment.BdpMiniGameIconAb;
import com.ss.android.ugc.aweme.miniapp_api.experiment.BdpMiniGameLoadingShowAb;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.miniapp_impl.abtest.experiment.MicroGamePayOptExp;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameUtils;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameServiceDefaultImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.aweme.BdpAwemeServiceImpl;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.router.RouterHelper;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.BdpTransferActivity;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.services.CrossPlatformLegacyServiceImpl;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class BdpAwemeServiceImpl implements BdpAwemeService {
    public boolean a;

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final boolean hasAwemeImpl() {
        return true;
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final boolean isSupportAwemeAuthAbility() {
        return true;
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void sendAuthorLiveCastingPageChanged(String str, String str2) {
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final Boolean skipRealNameAuth() {
        return Boolean.FALSE;
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final boolean isSideMenuInMainPageSync() {
        return HomeSideBarServiceProxy.INSTANCE.isLeftSideBarPageInMain();
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final boolean useMiniGameNewIcon() {
        return BdpMiniGameIconAb.INSTANCE.isMiniGameNewIcon();
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final boolean getIsNoNeedOpenSchemaMiddleActivity() {
        return ((C961720b1b) MicroGamePayOptExp.LIZIZ.getValue()).LIZIZ();
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final String getMiniGameGiftIcon() {
        return GsonProtectorUtils.toJson(GsonUtil.getGson(), BdpMiniGameGiftIconAb.getValue());
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final String getMiniGameLoadingShow() {
        return GsonProtectorUtils.toJson(GsonUtil.getGson(), BdpMiniGameLoadingShowAb.getValue());
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final int getPluginPreloadDelayOpt() {
        IPluginExperiment cc = IPluginExperiment.CC.getInstance();
        cc.LJIIJ();
        cc.LJI();
        return 0;
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final boolean isAwemeTeenMode() {
        return TeenModeServiceImpl.LIZ().isTeenModeON();
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final boolean isNoNeedBdpTransferActivity() {
        return ((C961720b1b) MicroGamePayOptExp.LIZIZ.getValue()).LIZ();
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final boolean isPad() {
        return PadCommonServiceImpl.LIZJ().isPad();
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final Boolean isColdBoot() {
        boolean z = true;
        if (true != RouteMonitor.LJJJJLL().isColdBoot()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final String getGameDetailSchema(String str) {
        IGameCPService gameCPService;
        if (TextUtils.isEmpty(str) || (gameCPService = GameCPManager.getGameCPService()) == null) {
            return "";
        }
        return gameCPService.K(str);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final boolean hasPOILocationPermission(Context context) {
        return ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).hasAllPermissions(context, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"});
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void setIsCanShowShareFlow(boolean z) {
        if (!z) {
            boolean zIsCanShow = ShareServiceImpl.LIZIZ().isCanShow();
            this.a = zIsCanShow;
            if (zIsCanShow) {
                ShareServiceImpl.LIZIZ().setIsCanShow(false);
                return;
            }
            return;
        }
        if (!this.a) {
            return;
        }
        ShareServiceImpl.LIZIZ().setIsCanShow(true);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final JSONObject getCjPaiInfo(Context context) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_version", TTCJPayUtils.getInstance().getSDKVersion());
            jSONObject.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
            jSONObject.put("device_platform", "android");
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            jSONObject.put("resolution", displayMetrics.heightPixels + "*" + displayMetrics.widthPixels);
            jSONObject.put("is_jailbreak", TTCJPayUtils.getInstance().getJailBreak());
            jSONObject.put("bio_type", TTCJPayUtils.getInstance().getBioType());
            jSONObject.put("biometric_params", ProfileManager.VERSION);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.aw.bdp6", "getCjPaiInfo", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static String LIZ(Map<String, String> map) throws NoSuchAlgorithmException, InvalidKeyException {
        TreeMap treeMap = new TreeMap();
        treeMap.putAll(map);
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (!z) {
                sb.append("&");
            }
            sb.append((String) entry.getKey());
            sb.append("=");
            sb.append((String) entry.getValue());
            z = false;
        }
        String string = sb.toString();
        BdpLogger.d("BdpAwemeServiceImpl", string);
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec("571a847a0c49be2861f687863c25".getBytes("UTF-8"), "HmacSHA256"));
            return C0HIY.LIZIZ(mac.doFinal(string.getBytes())).toLowerCase();
        } catch (UnsupportedEncodingException | InvalidKeyException | NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.aw.bdp6", "gesig2", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            BdpLogger.e("BdpAwemeServiceImpl", e.getMessage());
            return "";
        }
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final JSONArray fetchAwemeFriendsList(String str, int i) {
        return C21324018Qh.LIZ(i, str);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void sendPageEventInMainProcess(String str, JSONObject jSONObject) {
        sendPageEvent(str, jSONObject, true);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void getUserInfo(final String str, final BdpAwemeService.UserInfoCallback userInfoCallback) {
        BdpThreadUtil.runOnWorkIO(new Runnable() { // from class: X.0Wi6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String nickname;
                String uid;
                User userQueryUser;
                String str2 = "";
                try {
                    userQueryUser = CrossPlatformLegacyServiceImpl.createICrossPlatformLegacyServicebyMonsterPlugin(false).queryUser(str, "");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.aw.BdpAwemeServiceImpl$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (userQueryUser == null) {
                    nickname = "";
                    uid = "";
                } else {
                    nickname = userQueryUser.getNickname();
                    uid = userQueryUser.getUid();
                    if (userQueryUser.getAvatarThumb() != null && userQueryUser.getAvatarThumb().getUrlList() != null && userQueryUser.getAvatarThumb().getUrlList().size() > 0) {
                        str2 = userQueryUser.getAvatarThumb().getUrlList().get(0);
                    }
                }
                BdpAwemeService.UserInfoCallback userInfoCallback2 = userInfoCallback;
                if (userInfoCallback2 != null) {
                    userInfoCallback2.onResult(str2, nickname, uid);
                }
            }
        });
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void tryShowEntranceCaption(String str, AwemeHomePageCaptionListener awemeHomePageCaptionListener) {
        BdpPool.runOnMain(new ARunnableS47S1200000_50(this, str, awemeHomePageCaptionListener, 1));
    }

    public static TTCJPayUtils LIZIZ(Activity activity, final RequestLynxPaymentCallback requestLynxPaymentCallback) {
        TTCJPayUtils tTCJPayUtils = TTCJPayUtils.getInstance();
        tTCJPayUtils.setContext(activity);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        tTCJPayUtils.setAid(String.valueOf(appContextManager.getAppId()));
        tTCJPayUtils.setDid(DeviceRegisterManager.getDeviceId());
        HashMap map = new HashMap();
        map.put("channel", appContextManager.getChannel());
        map.put("iid", DeviceRegisterManager.getInstallId());
        tTCJPayUtils.setRiskInfoParams(map);
        tTCJPayUtils.setObserver(new TTCJPayObserver() { // from class: X.12Yd
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onMonitor(String str, int i, JSONObject jSONObject) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onPayCallback(TTCJPayResult tTCJPayResult) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onWebViewInit(WeakReference<WebView> weakReference) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public void onEvent(String str, Map<String, String> map2) {
                Map<String, String> map3 = map2;
                if (map3 == null) {
                    map3 = new HashMap<>();
                }
                RequestLynxPaymentCallback requestLynxPaymentCallback2 = requestLynxPaymentCallback;
                if (requestLynxPaymentCallback2 != null) {
                    map3.putAll(JsonUtils.jsonObject2Map(requestLynxPaymentCallback2.getMiniGameEventCommonParams()));
                }
                if (str != null) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map3, "com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.aweme.BdpAwemeServiceImpl", "com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.aweme.BdpAwemeServiceImpl$6", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                }
            }
        });
        return tTCJPayUtils;
    }

    public final String LIZLLL(String str, Map<String, String> map) {
        StringBuilder sb = new StringBuilder(str);
        boolean z = false;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (z) {
                sb.append("&");
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
            } else {
                sb.append("?");
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
                z = true;
            }
        }
        return sb.toString();
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void handlePageEventListenerInMainProcess(String str, boolean z, BdpAwemeService.JsEventCallback jsEventCallback) {
        handlePageEventListener(str, z, true, jsEventCallback);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void followDesignateAwemeUser(Activity activity, String str, FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback) {
        MiniGameServiceProxy.inst().getService().followDesignateAwemeUser(activity, str, followDesignateAwemeUserCallback);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void getAwemeAccountInfo(final String str, final String str2, final BdpAwemeService.GetAwemeAccountInfoListener getAwemeAccountInfoListener) {
        BdpPool.runOnAsyncIfMain(new Runnable() { // from class: X.1HJu
            @Override // java.lang.Runnable
            public final void run() {
                String str3 = str2;
                String str4 = str;
                BdpAwemeService.GetAwemeAccountInfoListener getAwemeAccountInfoListener2 = getAwemeAccountInfoListener;
                try {
                    User userQueryUser = CrossPlatformLegacyServiceImpl.createICrossPlatformLegacyServicebyMonsterPlugin(false).queryUser(str3, str4);
                    if (userQueryUser != null) {
                        String uniqueId = userQueryUser.getUniqueId();
                        if (TextUtils.isEmpty(uniqueId)) {
                            uniqueId = userQueryUser.getShortId();
                        }
                        AwemeAccountInfo.Builder builder = new AwemeAccountInfo.Builder();
                        builder.setAwemeId(uniqueId);
                        builder.setHasFollowed(C19315810an.LIZIZ(userQueryUser));
                        builder.setNickname(userQueryUser.getNickname());
                        builder.setUid(userQueryUser.getUid());
                        builder.setSecUid(userQueryUser.getSecUid());
                        if (userQueryUser.getAvatarThumb() != null && userQueryUser.getAvatarThumb().getUrlList() != null && userQueryUser.getAvatarThumb().getUrlList().size() > 0) {
                            builder.setAvatar(userQueryUser.getAvatarThumb().getUrlList().get(0));
                        }
                        getAwemeAccountInfoListener2.onResponse(builder.build());
                        return;
                    }
                    getAwemeAccountInfoListener2.onResponse(null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.aw.bdp6", "lambda$getAwemeAccountInfo$6", "java/lang/Exception", ProfileManager.VERSION);
                    getAwemeAccountInfoListener2.onResponse(null);
                }
            }
        });
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void getAwemeOfficialAccountInfo(final String str, final String str2, final BdpAwemeService.GetAwemeOfficialAccountInfoListener getAwemeOfficialAccountInfoListener) {
        BdpThreadUtil.runOnWorkIO(new Runnable() { // from class: X.1HJr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    User userQueryUser = CrossPlatformLegacyServiceImpl.createICrossPlatformLegacyServicebyMonsterPlugin(false).queryUser(str2, str);
                    if (userQueryUser != null) {
                        if (userQueryUser.getAvatarThumb() != null && userQueryUser.getAvatarThumb().getUrlList() != null) {
                            getAwemeOfficialAccountInfoListener.onResponse(new BdpAwemeService.AwemeOfficialAccountInfo(userQueryUser.getNickname(), userQueryUser.getAvatarThumb().getUrlList().get(0), MiniGameUtils.hasFollowedAweme(userQueryUser.getFollowStatus())));
                            return;
                        } else {
                            getAwemeOfficialAccountInfoListener.onResponse(new BdpAwemeService.AwemeOfficialAccountInfo(userQueryUser.getNickname(), null, MiniGameUtils.hasFollowedAweme(userQueryUser.getFollowStatus())));
                            return;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.aw.BdpAwemeServiceImpl$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                getAwemeOfficialAccountInfoListener.onResponse(null);
            }
        });
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void requestAuth(FragmentActivity fragmentActivity, String str, BdpAwemeService.AuthResultCallBack authResultCallBack) {
        MiniGameServiceProxy.inst().getService().reuqestAwemeGroupPermission(fragmentActivity, str, authResultCallBack);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void tryShowEntranceBubble(String str, String str2, AwemeHomePageCaptionListener awemeHomePageCaptionListener) {
        BdpPool.runOnMain(new ARunnableS8S2200000_50(this, str, str2, awemeHomePageCaptionListener, 0));
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void tryShowEntranceGuideAnim(final String str, final String str2, final AwemeHomePageSideBarEntryAnimListener awemeHomePageSideBarEntryAnimListener) {
        BdpPool.runOnMain(new Runnable() { // from class: X.0XVd
            @Override // java.lang.Runnable
            public final void run() {
                BdpAwemeServiceImpl bdpAwemeServiceImpl = this.a;
                String str3 = str2;
                String str4 = str;
                final AwemeHomePageSideBarEntryAnimListener awemeHomePageSideBarEntryAnimListener2 = awemeHomePageSideBarEntryAnimListener;
                bdpAwemeServiceImpl.getClass();
                HomeSideBarServiceProxy.INSTANCE.showEntranceAnim(new C0XTA("recently_apps", str4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str3), null, true, "", C0XTE.LIZ), new InterfaceC852270XOs() { // from class: X.0XVe
                    @Override // X.InterfaceC852270XOs
                    public final void onShowCancel() {
                        awemeHomePageSideBarEntryAnimListener2.onShowCancel();
                    }

                    @Override // X.InterfaceC852270XOs
                    public final void onShowEnd() {
                        awemeHomePageSideBarEntryAnimListener2.onShowEnd();
                    }

                    @Override // X.InterfaceC852270XOs
                    public final void onShowStart() {
                        awemeHomePageSideBarEntryAnimListener2.onShowStart();
                    }

                    @Override // X.InterfaceC852270XOs
                    public final void LIZ(SideBarEntryAnimFailReason sideBarEntryAnimFailReason) {
                        awemeHomePageSideBarEntryAnimListener2.onShowFailed(sideBarEntryAnimFailReason.name());
                    }
                });
            }
        });
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void rateAwemeOrder(Activity activity, String str, final RateAwemeOrderCallback rateAwemeOrderCallback) {
        Intent intent = new Intent();
        intent.putExtra("schema", str);
        BdpTransferActivity.X3(activity, intent, 9, new BdpActivityResultRequest.Callback() { // from class: X.1HJs
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i, int i2, Intent intent2) {
                RateAwemeOrderCallback rateAwemeOrderCallback2 = rateAwemeOrderCallback;
                if (rateAwemeOrderCallback2 != null) {
                    if (i2 == 0) {
                        boolean booleanExtra = false;
                        if (intent2 != null) {
                            booleanExtra = intent2.getBooleanExtra("isFinished", false);
                        }
                        rateAwemeOrderCallback2.onSucceed(Boolean.valueOf(booleanExtra));
                        return;
                    }
                    rateAwemeOrderCallback2.onFailed();
                }
            }
        });
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void checkFollowAwemeState(String str, String str2, FollowAwemeCallback followAwemeCallback) {
        try {
            User userQueryUser = CrossPlatformLegacyServiceImpl.createICrossPlatformLegacyServicebyMonsterPlugin(false).queryUser(str2, str);
            if (userQueryUser != null) {
                followAwemeCallback.onFollowAwemeResult(Boolean.valueOf(BdpApiUtils.hasFollowedAweme(userQueryUser.getFollowStatus())));
            } else {
                followAwemeCallback.onFailure(-1, "queryresult is null");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.aw.bdp6", "chfolawsta1", "java/lang/Exception", ProfileManager.VERSION);
            followAwemeCallback.onFailure(-1, "Network is out of reach");
            BdpLogger.e("BdpAwemeServiceImpl", e);
        }
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void requestAuthScopeInfo(final String appId, final BdpAwemeService.AuthTickerRequestResult authTickerRequestResult, final RequestAuthInfoListener requestAuthInfoListener) {
        int i = C1221210hm8.LIZ;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(authTickerRequestResult, "authTickerRequestResult");
        Intrinsics.checkNotNullParameter(requestAuthInfoListener, "requestAuthInfoListener");
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeIO(new Runnable() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.openPlatform.MiniAppAuthorizePlatformManager$requestAuthScopeInfo$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AwemeIpcProvider awemeIpcProvider = (AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class);
                String str = appId;
                List<String> scopeNames = authTickerRequestResult.normalScopesData.scopeNames;
                Intrinsics.checkNotNullExpressionValue(scopeNames, "scopeNames");
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(scopeNames, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                String str2 = authTickerRequestResult.ticket;
                final RequestAuthInfoListener requestAuthInfoListener2 = requestAuthInfoListener;
                awemeIpcProvider.requestGetAuthInfo(str, strJoinToString$default, str2, new IpcBaseCallback<Bundle>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.openPlatform.MiniAppAuthorizePlatformManager$requestAuthScopeInfo$1.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i2, String str3, Bundle bundle) {
                        JSONObject jSONObject;
                        String str4 = "";
                        if (i2 == 100) {
                            if (bundle != null) {
                                String string = bundle.getString("dict");
                                if (string != null) {
                                    try {
                                        jSONObject = new JSONObject(string);
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.ope52.MiniAppAuthorizePlatformManager$requestAuthScopeInfo$1$1", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                                        jSONObject = new JSONObject("");
                                    }
                                } else {
                                    jSONObject = new JSONObject("");
                                }
                                requestAuthInfoListener2.onSuccess(jSONObject);
                                return;
                            }
                            return;
                        }
                        if (i2 == 103 && bundle != null) {
                            int i3 = bundle.getInt("errorCode");
                            String string2 = bundle.getString("errorMsg");
                            RequestAuthInfoListener requestAuthInfoListener3 = requestAuthInfoListener2;
                            String strValueOf = String.valueOf(i3);
                            if (string2 != null) {
                                str4 = string2;
                            }
                            requestAuthInfoListener3.onFail(strValueOf, str4);
                        }
                    }
                });
            }
        });
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void requestAuthTicket(final String appId, final List<String> scopeNames, final RequestAuthTicketListener requestAuthTicketListener) {
        int i = C1221210hm8.LIZ;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(scopeNames, "scopeNames");
        Intrinsics.checkNotNullParameter(requestAuthTicketListener, "requestAuthTicketListener");
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeIO(new Runnable() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.openPlatform.MiniAppAuthorizePlatformManager$requestAuthTicket$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AwemeIpcProvider awemeIpcProvider = (AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class);
                String str = appId;
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(scopeNames, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                final RequestAuthTicketListener requestAuthTicketListener2 = requestAuthTicketListener;
                awemeIpcProvider.requestAuthTicket(str, strJoinToString$default, new IpcBaseCallback<Bundle>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.openPlatform.MiniAppAuthorizePlatformManager$requestAuthTicket$1.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i2, String str2, Bundle bundle) throws JSONException {
                        if (i2 == 100) {
                            if (bundle != null) {
                                JSONArray jSONArray = new JSONArray(bundle.getString(MiPushMessage.KEY_CONTENT));
                                boolean z = bundle.getBoolean("canSkipConfirm");
                                String string = bundle.getString("ticket");
                                int i3 = bundle.getInt("errorCode");
                                List<Object> arrayFromJsonArray = BdpApiUtils.getArrayFromJsonArray(jSONArray);
                                int i4 = C1221210hm8.LIZ;
                                Intrinsics.checkNotNull(arrayFromJsonArray);
                                Iterator<Object> it = arrayFromJsonArray.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!(it.next() instanceof String)) {
                                            break;
                                        }
                                    } else if (string != null && StringUtilsKt.isNonNullOrEmpty(string)) {
                                        requestAuthTicketListener2.onSuccess(new BdpAwemeService.AuthTickerRequestResult(new BdpAwemeService.ScopesData(arrayFromJsonArray, z), string));
                                        return;
                                    }
                                }
                                requestAuthTicketListener2.onFail(String.valueOf(i3), "normal scope's content is not list");
                                return;
                            }
                            return;
                        }
                        if (i2 != 103 || bundle == null) {
                            return;
                        }
                        requestAuthTicketListener2.onFail(String.valueOf(bundle.getInt("errorCode")), "normal scopes is null");
                    }
                });
            }
        });
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void showAuth(FragmentActivity fragmentActivity, String str, final BdpAwemeService.AuthResultCallBack authResultCallBack) {
        SendAuth$Request sendAuth$Request = new SendAuth$Request();
        sendAuth$Request.state = "";
        sendAuth$Request.scope = "im.group_fans.share,im.group_fans.create_list";
        sendAuth$Request.clientKey = str;
        Bundle bundle = new Bundle();
        sendAuth$Request.extras = bundle;
        bundle.putString("enter_from", "auth_spiderMan");
        sendAuth$Request.extras.putString("is_micro_game", ProfileManager.VERSION);
        Bundle bundle2 = new Bundle();
        sendAuth$Request.toBundle(bundle2);
        OpenPlatformServiceImpl.LJJIII().openLoadingAuthDialog(bundle2, new IAuthHalfResponseListener() { // from class: X.1HJq
            @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
            public final void onCancel(SendAuth$Response sendAuth$Response, String str2) {
                authResultCallBack.onUserDenied(true);
            }

            @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
            public final void onError(SendAuth$Response sendAuth$Response, String str2) {
                authResultCallBack.onUserDenied(false);
            }

            @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
            public final void onSuccess(SendAuth$Response sendAuth$Response, String str2) {
                authResultCallBack.onUserAuthorized(sendAuth$Response.authCode);
            }
        }, fragmentActivity, AuthJsbType.AUTH_NORMAL);
    }

    public static void LIZJ(int i, String str, JSONObject jSONObject) throws JSONException {
        String str2;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("_param_for_special", "micro_game");
            jSONObject2.put("mp_id", jSONObject.get("mp_id").toString());
            jSONObject2.put("mp_name", jSONObject.get("mp_name").toString());
            jSONObject2.put("launch_from", jSONObject.get("launch_from").toString());
            jSONObject2.put("location", jSONObject.get("location").toString());
            jSONObject2.put(Scene.SCENE_SERVICE, jSONObject.get(Scene.SCENE_SERVICE).toString());
            if (i == 0) {
                str2 = "success";
            } else {
                str2 = "fail";
            }
            jSONObject2.put("result", str2);
            jSONObject2.put("errorcode", i);
            jSONObject2.put("start_type", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.aw.bdp6", "openSchemaEventHelper", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        MiniGameServiceDefaultImpl.LJFF().remoteMobV3("mp_homepage_education_task_api_request_result", jSONObject2);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void cacheShareScreenshotContent(String str, String str2, Bundle bundle) {
        IExternalMiscService miscService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService();
        if (miscService != null && bundle != null) {
            HashMap map = new HashMap(3);
            map.put("_param_for_special", "micro_game");
            map.put("mp_id", bundle.getString("mp_id", ""));
            String string = bundle.getString("mp_name", "");
            map.put("mp_name", string);
            miscService.storageScreenshotInfo(new C1738700vEn(str, str2, ProfileManager.VERSION, ProfileManager.VERSION, bundle.getString("mp_icon", ""), string, bundle.getString("from_schema", ""), "", map));
            return;
        }
        BdpLogger.e("BdpAwemeServiceImpl", "cacheShareScreenshotContent failed, service is null");
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void sendPageEvent(String str, JSONObject jSONObject, boolean z) {
        if (z) {
            ((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).sendPageEvent(str, jSONObject);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEvent in minigame process, eventName=");
        sb.append(str);
        sb.append(", data=");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        BdpLogger.i("BdpAwemeServiceImpl", StringBuilderCache.release(sb));
        EventCenter.enqueueEvent(new Event(str, System.currentTimeMillis(), new ReadableMapImpl(jSONObject)));
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final boolean getChatGroupInfo(String str, final GroupInfoCallback groupInfoCallback, BdpUserInfo bdpUserInfo) throws NoSuchAlgorithmException, InvalidKeyException {
        if (!((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS143S0000000_53(5))).booleanValue()) {
            return false;
        }
        BdpInfoService bdpInfoService = (BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class);
        HashMap map = new HashMap();
        map.put("conversation_short_id", str);
        map.put("host_id", bdpInfoService.getHostInfo().getAppId());
        map.put("host_secret", "7Uj9KFMVja83WdDx9UqFVVmyASvJ2HGSGCnz7eQRQjryIxY665jo2g");
        String strLIZ = LIZ(map);
        BdpLogger.d("BdpAwemeServiceImpl", strLIZ);
        if (strLIZ.isEmpty()) {
            return false;
        }
        map.put("sign", strLIZ);
        String strLIZLLL = LIZLLL("https://developer.toutiao.com/api/apps/group_chat/info", map);
        BdpRequestOptions bdpRequestOptions = new BdpRequestOptions();
        bdpRequestOptions.connectTimeout = 2000L;
        HashMap map2 = new HashMap();
        if (bdpUserInfo != null) {
            map2.put("x-tma-host-sessionid", bdpUserInfo.sessionId);
        }
        ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).get(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), strLIZLLL, map2, bdpRequestOptions, new BdpResponseListener() { // from class: X.1C2B
            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener
            public final void onResponse(BdpResponse bdpResponse) {
                GroupInfoCallback groupInfoCallback2 = groupInfoCallback;
                try {
                    if (bdpResponse.isSuccessful()) {
                        groupInfoCallback2.onSuccess(new JSONObject(bdpResponse.getStringBody()));
                    } else {
                        groupInfoCallback2.onFail(new JSONObject(bdpResponse.getStringBody()));
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.aw.bdp6", "lambda$getChatGroupInfo$4", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("BdpAwemeServiceImpl", e.getMessage());
                    groupInfoCallback2.onFail(null);
                }
            }
        }, BdpRequest.FromSource.empty, null);
        return true;
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void requestServerPermissions(Collection<String> collection, String str, String str2, Function1<MglServerPermissionModel, Unit> function1) {
        MiniGameServiceDefaultImpl.LJFF().requestServerPermissions(collection, str, str2, function1);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void openCardProfilePanel(Activity activity, String str, String str2, OnProfileCardOpenCallback onProfileCardOpenCallback) {
        MiniGameServiceProxy.inst().getService().openProfileCard(activity, str, str2, onProfileCardOpenCallback);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void showInvitePanel(Activity activity, HashMap<String, String> map, HashMap<String, String> map2, OnInvitePanelCallback onInvitePanelCallback) {
        MiniGameServiceProxy.inst().getService().showInvitePanel(activity, map, map2, onInvitePanelCallback);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void fetchBulletContent(int i, int i2, Map<String, ?> map, final BdpAwemeService.FetchBulletContentCallBack fetchBulletContentCallBack) {
        IMProxy.get().getShareService().LJJJJ(i, i2, map, new InterfaceC967530bAy() { // from class: X.1EyF
            @Override // X.InterfaceC967530bAy
            public final void onFailure() {
                fetchBulletContentCallBack.onFailed();
            }

            @Override // X.InterfaceC967530bAy
            public final void onSuccess(int i3, Map<String, ?> map2) {
                fetchBulletContentCallBack.onSuccess(i3, map2);
            }
        });
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void openLiveAnchorPanel(Activity activity, String str, String str2, boolean z) {
        Intent intent = new Intent();
        intent.putExtra("schema", str);
        intent.putExtra("appId", str2);
        intent.putExtra("isLandScape", z);
        BdpTransferActivity.X3(activity, intent, 15, new C1CFQ());
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final boolean joinChatGroup(Activity activity, String str, boolean z, final JoinChatGroupCallback joinChatGroupCallback) {
        String str2;
        if (C964970b6q.LIZ(str)) {
            Intent intent = new Intent();
            intent.putExtra("appId", str);
            if (z) {
                str2 = "in_tmg";
            } else {
                str2 = "in_tma";
            }
            intent.putExtra("enterFrom", str2);
            BdpTransferActivity.X3(activity, intent, 1, new BdpActivityResultRequest.Callback() { // from class: X.1HJt
                @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                public final void onActivityResult(int i, int i2, Intent intent2) {
                    JoinChatGroupCallback joinChatGroupCallback2 = joinChatGroupCallback;
                    if (joinChatGroupCallback2 != null) {
                        if (i2 == 0) {
                            joinChatGroupCallback2.onSucceed();
                        } else {
                            joinChatGroupCallback2.onFailed();
                        }
                    }
                }
            });
            return true;
        }
        return false;
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void requestAuthCode(final String appId, final List<String> scopeNames, final String ticket, final RequestAuthCodeListener requestAuthCodeListener) {
        int i = C1221210hm8.LIZ;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(scopeNames, "scopeNames");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(requestAuthCodeListener, "requestAuthCodeListener");
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeIO(new Runnable() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.openPlatform.MiniAppAuthorizePlatformManager$requestAuthCode$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AwemeIpcProvider awemeIpcProvider = (AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class);
                String str = appId;
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(scopeNames, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                String str2 = ticket;
                final RequestAuthCodeListener requestAuthCodeListener2 = requestAuthCodeListener;
                awemeIpcProvider.requestAuthCode(str, strJoinToString$default, str2, new IpcBaseCallback<Bundle>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.openPlatform.MiniAppAuthorizePlatformManager$requestAuthCode$1.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i2, String str3, Bundle bundle) {
                        String str4 = "";
                        if (i2 == 100) {
                            if (bundle != null) {
                                String string = bundle.getString("authCode", "");
                                RequestAuthCodeListener requestAuthCodeListener3 = requestAuthCodeListener2;
                                Intrinsics.checkNotNull(string);
                                requestAuthCodeListener3.onSuccess(string);
                                return;
                            }
                            return;
                        }
                        if (i2 != 103 || bundle == null) {
                            return;
                        }
                        int i3 = bundle.getInt("errorCode");
                        String string2 = bundle.getString("errorMsg");
                        RequestAuthCodeListener requestAuthCodeListener4 = requestAuthCodeListener2;
                        String strValueOf = String.valueOf(i3);
                        if (string2 != null) {
                            str4 = string2;
                        }
                        requestAuthCodeListener4.onFail(strValueOf, str4);
                    }
                });
            }
        });
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void handlePageEventListener(String str, boolean z, boolean z2, final BdpAwemeService.JsEventCallback jsEventCallback) {
        if (!z2 || (!"waitDouPayStatus".equals(str) && ((C961720b1b) MicroGamePayOptExp.LIZIZ.getValue()).LIZ())) {
            JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.1BxZ
                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public final void onReceiveJsEvent(Js2NativeEvent js2NativeEvent) {
                    BdpAwemeService.JsEventCallback jsEventCallback2 = jsEventCallback;
                    JSONObject jSONObject = new JSONObject();
                    if (js2NativeEvent.getParams() != null) {
                        jSONObject = new JSONObject(js2NativeEvent.getParams().toMap());
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("eventName=");
                    sb.append(js2NativeEvent.getEventName());
                    sb.append(", data=");
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    BdpLogger.i("BdpAwemeServiceImpl", StringBuilderCache.release(sb));
                    if (jsEventCallback2 != null) {
                        jsEventCallback2.onReceiveJsEvent(js2NativeEvent.getEventName(), jSONObject);
                    }
                }
            };
            if (z) {
                EventCenter.registerJsEventSubscriber(str, jsEventSubscriber);
                return;
            } else {
                EventCenter.unregisterJsEventSubscriber(str, jsEventSubscriber);
                return;
            }
        }
        ((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).handlePageEventListener(str, z, new IpcBaseCallback<Bundle>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.aweme.BdpAwemeServiceImpl.13
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str2, Bundle bundle) {
                if (i == 100 && bundle != null) {
                    String string = bundle.getString("eventName");
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject = new JSONObject(bundle.getString("data"));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.aw.BdpAwemeServiceImpl$13", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    BdpAwemeService.JsEventCallback jsEventCallback2 = jsEventCallback;
                    if (jsEventCallback2 != null) {
                        jsEventCallback2.onReceiveJsEvent(string, jSONObject);
                    }
                }
            }
        });
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final boolean joinConversation(final Map<String, String> map, final JoinConversationCallback joinConversationCallback, final Activity activity, BdpUserInfo bdpUserInfo) {
        if (!((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS143S0000000_53(5))).booleanValue()) {
            return false;
        }
        map.put("sign", LIZ(map));
        BdpLogger.d("BdpAwemeServiceImpl", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
        HashMap map2 = new HashMap();
        if (bdpUserInfo != null) {
            map2.put("x-tma-host-sessionid", bdpUserInfo.sessionId);
        }
        String strLIZLLL = LIZLLL("https://developer.toutiao.com/api/apps/group_chat/join", map);
        BdpRequestOptions bdpRequestOptions = new BdpRequestOptions();
        bdpRequestOptions.connectTimeout = 2000L;
        ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).postJSON(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), strLIZLLL, map2, new JSONObject(), bdpRequestOptions, new BdpResponseListener() { // from class: X.1CFL
            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener
            public final void onResponse(BdpResponse bdpResponse) {
                Map map3 = map;
                Activity activity2 = activity;
                JoinConversationCallback joinConversationCallback2 = joinConversationCallback;
                try {
                    if (bdpResponse.isSuccessful()) {
                        JSONObject jSONObject = new JSONObject(bdpResponse.getStringBody());
                        int i = JSONObjectProtectorUtils.getInt(jSONObject, "err_no");
                        if (i == 0) {
                            String str = (String) map3.get("conversation_short_id");
                            Intent intent = new Intent();
                            intent.putExtra("conversationId", str);
                            BdpTransferActivity.X3(activity2, intent, 10, null);
                            joinConversationCallback2.onSuccess();
                            return;
                        }
                        if (i != -2) {
                            if (i != -1) {
                                if (i != 13002) {
                                    if (i != 13003) {
                                        joinConversationCallback2.onFail(jSONObject, JoinConversationCallback.Type.REQUEST_FAIL);
                                        return;
                                    } else {
                                        joinConversationCallback2.onFail(jSONObject, JoinConversationCallback.Type.GROUP_FULL);
                                        return;
                                    }
                                }
                                joinConversationCallback2.onFail(jSONObject, JoinConversationCallback.Type.NOT_AUTHENTICATE);
                                return;
                            }
                            joinConversationCallback2.onFail(jSONObject, JoinConversationCallback.Type.INTERNAL_ERROR);
                            return;
                        }
                        joinConversationCallback2.onFail(jSONObject, JoinConversationCallback.Type.APPLY_FAIL);
                        return;
                    }
                    joinConversationCallback2.onFail(new JSONObject(), JoinConversationCallback.Type.REQUEST_FAIL);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.aw.bdp6", "lambda$joinConversation$5", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("BdpAwemeServiceImpl", e.getMessage());
                    joinConversationCallback2.onFail(new JSONObject(), JoinConversationCallback.Type.INTERNAL_ERROR);
                }
            }
        }, BdpRequest.FromSource.empty, null);
        return true;
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void operateScene(String str, String str2, final JSONObject jSONObject, final BdpAwemeService.IOperateSceneListener iOperateSceneListener) throws JSONException {
        String string;
        str.getClass();
        if (!str.equals("checkScene")) {
            if (str.equals("navigateToScene")) {
                BdpLogger.d("BdpAwemeServiceImpl", "navigateToScene: start");
                final String string2 = "";
                if (!str2.isEmpty() && str2.equals("sidebar")) {
                    if (!HomeSideBarServiceProxy.INSTANCE.enable()) {
                        LIZJ(21101, "", jSONObject);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("scene ");
                        sb.append(str2);
                        sb.append(" is inaccessible");
                        iOperateSceneListener.onResult(21101, StringBuilderCache.release(sb));
                    } else {
                        try {
                            string = JSONObjectProtectorUtils.getString(jSONObject, "schema");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.aw.bdp6", "operateScene", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("BdpAwemeServiceImpl", e);
                            BdpLogger.d("BdpAwemeServiceImpl", "navigateToScene: schema get fail");
                            string = "aweme://land_tab?tabid=homepage_left_sidebar&enter_from=micro_game&business_id=recently_apps";
                            string2 = LiveAudienceAvatarConfig.DEFAULT;
                        }
                        try {
                            string2 = JSONObjectProtectorUtils.getString(jSONObject, "startType");
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min3.me.bd.se.aw.bdp6", "operateScene", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("BdpAwemeServiceImpl", e2);
                            BdpLogger.d("BdpAwemeServiceImpl", "navigateToScene: startType get fail");
                        }
                        ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(HostAppInfoUtil.getHostApplication(), string, new Function2<Boolean, String, Unit>() { // from class: X.1CCq
                            @Override // kotlin.jvm.functions.Function2
                            public final Unit invoke(Boolean bool, String str3) throws JSONException {
                                int i;
                                String str4;
                                if (bool.booleanValue()) {
                                    i = 0;
                                    str4 = "ok";
                                } else {
                                    i = 21102;
                                    str4 = "Router fail";
                                }
                                BdpAwemeServiceImpl bdpAwemeServiceImpl = this.d;
                                JSONObject jSONObject2 = jSONObject;
                                String str5 = string2;
                                bdpAwemeServiceImpl.getClass();
                                BdpAwemeServiceImpl.LIZJ(i, str5, jSONObject2);
                                iOperateSceneListener.onResult(i, str4);
                                return null;
                            }
                        });
                    }
                } else {
                    LIZJ(20001, "", jSONObject);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("expect params.scene to be one of \"sidebar\", but got ");
                    sb2.append(str2);
                    iOperateSceneListener.onResult(20001, StringBuilderCache.release(sb2));
                }
                BdpLogger.d("BdpAwemeServiceImpl", "navigateToScene: try and success");
                return;
            }
            return;
        }
        if (HomeSideBarServiceProxy.INSTANCE.enable()) {
            iOperateSceneListener.onResult(0, "succeed");
        } else {
            iOperateSceneListener.onResult(-1, "not exit");
        }
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void openSchema(Activity activity, String str, String str2, Function2<Boolean, String, Unit> function2, JSONObject jSONObject) {
        RouterHelper.LIZ(activity, str, str2, function2, jSONObject);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void requestSubscribeServerPermissions(Collection<MglServerPermissionAuthModel> collection, String str, String str2, String str3, Function1<Boolean, Unit> function1) {
        MiniGameServiceDefaultImpl.LJFF().requestSubscribeServerPermissions(collection, str, str2, str3, function1);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void showAuthDialog(Activity activity, MglServerPermissionAuthPopupConfig mglServerPermissionAuthPopupConfig, String str, String str2, Map<String, Object> map, OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener) {
        MiniGameServiceDefaultImpl.LJFF().showAuthorizeDialog(activity, mglServerPermissionAuthPopupConfig, str, str2, map, true, onMiniGameAuthorizeEventListener);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void joinFansGroup(boolean z, String str, String str2, String str3, boolean z2, BdpAwemeService.JoinFansGroupListener joinFansGroupListener) {
        OpenPlatformServiceImpl.LJJIII().LJIJJLI(new C2250731CwO(str, str3, str2, z, z2), new AObjectS831S0100000_50(joinFansGroupListener, 1));
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void showAuthDialog(Activity activity, Collection<String> collection, String str, String str2, Map<String, Object> map, OnMiniGameAuthorizeEventListener onMiniGameAuthorizeEventListener) {
        MiniGameServiceDefaultImpl.LJFF().showAuthorizeDialog(activity, collection, str, str2, map, true, onMiniGameAuthorizeEventListener);
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void openAwemeUserProfile(Activity activity, String str, String str2, boolean z, boolean z2, OpenAwemeUserProfileCallback openAwemeUserProfileCallback) {
        String str3;
        IRouterDepend routerDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend();
        if (routerDepend != null) {
            if (z) {
                str3 = "micro_game";
            } else {
                str3 = "micro_app";
            }
            routerDepend.openProfile(activity, str, str2, str3, "follow_button", z2);
            openAwemeUserProfileCallback.onSuccess();
            return;
        }
        openAwemeUserProfileCallback.onFailure(-1, "IRouterDepend is null");
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void requestLynxPayment(Activity activity, String str, int i, String str2, String str3, String str4, final RequestLynxPaymentCallback requestLynxPaymentCallback) {
        if (!ProcessUtil.isMainProcess(activity) && !ProcessUtil.isMiniAppProcess(activity) && !ProcessUtil.isMiniGameProcess(activity)) {
            TTCJPayUtils tTCJPayUtilsLIZIZ = LIZIZ(activity, requestLynxPaymentCallback);
            if (requestLynxPaymentCallback != null) {
                requestLynxPaymentCallback.payWidthType("h5_pay");
            }
            tTCJPayUtilsLIZIZ.pay(str, i, str2, str4, str3, new IH5PayCallback() { // from class: X.12fi
                @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
                public final void onResult(int i2, String str5) {
                    RequestLynxPaymentCallback requestLynxPaymentCallback2 = requestLynxPaymentCallback;
                    if (requestLynxPaymentCallback2 != null) {
                        requestLynxPaymentCallback2.onSuccess(i2, str5);
                    } else {
                        BdpLogger.e("BdpAwemeServiceImpl", "listener is null");
                    }
                }
            });
            return;
        }
        boolean z = true;
        if (SettingsManager.getInstance().getBooleanValue("miniapp_lynxpay_config", true)) {
            if (requestLynxPaymentCallback != null) {
                requestLynxPaymentCallback.payWidthType("lynx");
            }
            Intent intent = new Intent();
            intent.putExtra("sdkInfo", str);
            intent.putExtra("service", i);
            intent.putExtra("subway", str2);
            intent.putExtra("ext", str3);
            intent.putExtra("referer", str4);
            if (!ProcessUtil.isMiniAppProcess(activity) && !ProcessUtil.isMiniGameProcess(activity)) {
                z = false;
            }
            intent.putExtra("isMiniAppProcess", z);
            if (requestLynxPaymentCallback != null) {
                intent.putExtra("event_ext", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(requestLynxPaymentCallback.getMiniGameEventCommonParams()));
            }
            intent.setFlags(536870912);
            BdpTransferActivity.X3(activity, intent, 11, new BdpActivityResultRequest.Callback() { // from class: X.12ZF
                @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                public final void onActivityResult(int i2, int i3, Intent intent2) {
                    RequestLynxPaymentCallback requestLynxPaymentCallback2 = requestLynxPaymentCallback;
                    if (requestLynxPaymentCallback2 != null) {
                        if (i3 == 0) {
                            if (intent2 != null) {
                                requestLynxPaymentCallback2.onSuccess(intent2.getIntExtra("code", -1), intent2.getStringExtra("msg"));
                                return;
                            } else {
                                requestLynxPaymentCallback2.onSuccess(4, "支付取消");
                                return;
                            }
                        }
                        if (i3 == 2) {
                            String str5 = "pay failed";
                            if (intent2 != null) {
                                String stringExtra = intent2.getStringExtra("msg");
                                if (!TextUtils.isEmpty(stringExtra)) {
                                    str5 = stringExtra;
                                }
                                requestLynxPaymentCallback2.onFailed(i3, str5);
                                return;
                            }
                            requestLynxPaymentCallback2.onFailed(i3, "pay failed");
                            return;
                        }
                        requestLynxPaymentCallback2.onFailed(-1, "unknown");
                    }
                }
            });
            return;
        }
        TTCJPayUtils tTCJPayUtilsLIZIZ2 = LIZIZ(activity, requestLynxPaymentCallback);
        if (requestLynxPaymentCallback != null) {
            requestLynxPaymentCallback.payWidthType("h5_pay_from_sub_process");
        }
        tTCJPayUtilsLIZIZ2.payFromSubProcess(str, i, str2, str4, str3, new IH5PayCallback() { // from class: X.12fh
            @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
            public final void onResult(int i2, String str5) {
                RequestLynxPaymentCallback requestLynxPaymentCallback2 = requestLynxPaymentCallback;
                if (requestLynxPaymentCallback2 != null) {
                    requestLynxPaymentCallback2.onSuccess(i2, str5);
                } else {
                    BdpLogger.e("BdpAwemeServiceImpl", "listener is null");
                }
                TTCJPayUtils.getInstance().releaseAllFromSubProcess();
            }
        });
    }

    @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService
    public final void followAwemeAccountWithOutJump(final String str, final String str2, final int i, final int i2, final int i3, final String str3, final int i4, final String str4, final BdpAwemeService.FollowStatusListener followStatusListener, final String str5) {
        BdpThreadUtil.runOnWorkIO(new Runnable() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.aweme.BdpAwemeServiceImpl.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).followAwemeAccountWithOutJump(str, str2, i, i2, i3, str3, i4, str4, str5, new IpcBaseCallback<Integer>() { // from class: com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.aweme.BdpAwemeServiceImpl.1.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i5, String str6, Integer num) {
                        BdpAwemeService.FollowStatusListener followStatusListener2;
                        if (i5 == 100 && (followStatusListener2 = followStatusListener) != null) {
                            if (num != null) {
                                followStatusListener2.onFollow(num.intValue());
                                return;
                            } else {
                                followStatusListener2.onFollow(0);
                                return;
                            }
                        }
                        BdpAwemeService.FollowStatusListener followStatusListener3 = followStatusListener;
                        if (followStatusListener3 == null) {
                            return;
                        }
                        followStatusListener3.onFollow(0);
                    }
                });
            }
        });
    }
}
