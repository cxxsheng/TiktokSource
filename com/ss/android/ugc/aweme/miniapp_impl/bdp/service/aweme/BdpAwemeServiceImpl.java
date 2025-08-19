package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.aweme;

import X.C0HIY;
import X.C1221230hmA;
import X.C19315810an;
import X.C21324018Qh;
import X.C2219421Bmz;
import X.C2219431Bn0;
import X.C2250731CwO;
import X.C789140Uqj;
import X.C964970b6q;
import X.InterfaceC1301440jrX;
import X.InterfaceC789150Uqk;
import X.InterfaceC967530bAy;
import Y.AObjectS142S0000000_52;
import Y.AObjectS827S0100000_35;
import Y.AObjectS831S0100000_50;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestOptions;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowDesignateAwemeUserCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.GroupInfoCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.InstallPluginCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinChatGroupCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinConversationCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.JoinFansGroupCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnInvitePanelCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OnProfileCardOpenCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.OpenAwemeUserProfileCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.RateAwemeOrderCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthCodeListener;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthInfoListener;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestAuthTicketListener;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.RequestLynxPaymentCallback;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.model.AwemeAccountInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.common.model.SendAuth$Request;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.IFileCacheManagerService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.view.BdpTransferActivity;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameUtils;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.CrossPlatformLegacyServiceImpl;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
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
public class BdpAwemeServiceImpl implements BdpAwemeService {
    public Boolean a;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final boolean hasAwemeImpl() {
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final boolean isSupportAwemeAuthAbility() {
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public boolean openMiniAppIsoWebViewActivity(Activity activity, Uri uri) {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void sendAuthorLiveCastingPageChanged(String str, String str2) {
    }

    /* loaded from: classes47.dex */
    public class c implements InterfaceC967530bAy {
        public final /* synthetic */ BdpAwemeService.FetchBulletContentCallBack LIZ;

        @Override // X.InterfaceC967530bAy
        public final void onFailure() {
            this.LIZ.onFailed();
        }

        public c(BdpAwemeService.FetchBulletContentCallBack fetchBulletContentCallBack) {
            this.LIZ = fetchBulletContentCallBack;
        }

        @Override // X.InterfaceC967530bAy
        public final void onSuccess(int i, Map<String, ?> map) {
            this.LIZ.onSuccess(i, map);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final boolean isAwemeTeenMode() {
        return TeenModeServiceImpl.LIZ().isTeenModeON();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final boolean isPad() {
        return PadCommonServiceImpl.LIZJ().isPad();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final int getPreDownloadLevel() {
        if (canPreDownloadResourceByHost("pkg")) {
            return 2;
        }
        if (canPreDownloadResourceByHost("plugin")) {
            return 1;
        }
        return 0;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final boolean isSideMenuInMainPageSync() {
        try {
            return ((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).getAwemeSideMenuInMainPageSync();
        } catch (IpcException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.se.aw.bdp6", "issidmen1inmaipagsy", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("BdpAwemeServiceImpl", "isSideMenuInMainPageSync ipc error", e2);
            return false;
        }
    }

    public class f implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ BdpAwemeService.GetAwemeOfficialAccountInfoListener c;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                User userQueryUser = CrossPlatformLegacyServiceImpl.createICrossPlatformLegacyServicebyMonsterPlugin(false).queryUser(this.a, this.b);
                if (userQueryUser != null) {
                    if (userQueryUser.getAvatarThumb() != null && userQueryUser.getAvatarThumb().getUrlList() != null) {
                        this.c.onResponse(new BdpAwemeService.AwemeOfficialAccountInfo(userQueryUser.getNickname(), userQueryUser.getAvatarThumb().getUrlList().get(0), MiniGameUtils.hasFollowedAweme(userQueryUser.getFollowStatus())));
                        return;
                    } else {
                        this.c.onResponse(new BdpAwemeService.AwemeOfficialAccountInfo(userQueryUser.getNickname(), null, MiniGameUtils.hasFollowedAweme(userQueryUser.getFollowStatus())));
                        return;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.aw.BdpAwemeServiceImpl$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.c.onResponse(null);
        }

        public f(String str, String str2, BdpAwemeService.GetAwemeOfficialAccountInfoListener getAwemeOfficialAccountInfoListener) {
            this.a = str;
            this.b = str2;
            this.c = getAwemeOfficialAccountInfoListener;
        }
    }

    /* loaded from: classes14.dex */
    public class g implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ String a;
        public final /* synthetic */ BdpAwemeService.UserInfoCallback b;

        @Override // java.lang.Runnable
        public final void run() {
            String nickname;
            String uid;
            User userQueryUser;
            String str = "";
            try {
                userQueryUser = CrossPlatformLegacyServiceImpl.createICrossPlatformLegacyServicebyMonsterPlugin(false).queryUser(this.a, "");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.aw.BdpAwemeServiceImpl$5", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (userQueryUser == null) {
                nickname = "";
                uid = "";
            } else {
                nickname = userQueryUser.getNickname();
                uid = userQueryUser.getUid();
                if (userQueryUser.getAvatarThumb() != null && userQueryUser.getAvatarThumb().getUrlList() != null && userQueryUser.getAvatarThumb().getUrlList().size() > 0) {
                    str = userQueryUser.getAvatarThumb().getUrlList().get(0);
                }
            }
            BdpAwemeService.UserInfoCallback userInfoCallback = this.b;
            if (userInfoCallback != null) {
                userInfoCallback.onResult(str, nickname, uid);
            }
        }

        public g(String str, BdpAwemeService.UserInfoCallback userInfoCallback) {
            this.a = str;
            this.b = userInfoCallback;
        }
    }

    public class b implements IAuthHalfResponseListener {
        public final /* synthetic */ BdpAwemeService.AuthResultCallBack a;

        public b(BdpAwemeService.AuthResultCallBack authResultCallBack) {
            this.a = authResultCallBack;
        }

        @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
        public final void onCancel(SendAuth$Response sendAuth$Response, String str) {
            this.a.onUserDenied(true);
        }

        @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
        public final void onError(SendAuth$Response sendAuth$Response, String str) {
            this.a.onUserDenied(false);
        }

        @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
        public final void onSuccess(SendAuth$Response sendAuth$Response, String str) {
            this.a.onUserAuthorized(sendAuth$Response.authCode);
        }
    }

    /* loaded from: classes43.dex */
    public class e implements InterfaceC789150Uqk {
        public final /* synthetic */ InstallPluginCallback LIZ;

        @Override // X.InterfaceC789150Uqk
        public final /* synthetic */ void onFailedInMainThread(String str, boolean z, int i) {
            C789140Uqj.LIZ(this, str, z, i);
        }

        @Override // X.InterfaceC789150Uqk
        public final /* synthetic */ void onSuccessInMainThread(String str, boolean z) {
            C789140Uqj.LIZIZ(this, str, z);
        }

        public e(InstallPluginCallback installPluginCallback) {
            this.LIZ = installPluginCallback;
        }

        @Override // X.InterfaceC789150Uqk
        public final void onSuccess(String str, boolean z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imczy onSuccess() called with: packageName = [");
            sb.append(str);
            sb.append("], isSilent = [");
            sb.append(z);
            sb.append("]");
            BdpLogger.i("BdpAwemeServiceImpl", StringBuilderCache.release(sb));
            this.LIZ.onSuccess(new JSONObject());
        }

        @Override // X.InterfaceC789150Uqk
        public final void onFailed(String str, boolean z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imczy onFailed() called with: packageName = [");
            sb.append(str);
            sb.append("], isSilent = [");
            sb.append(z);
            sb.append("]");
            BdpLogger.i("BdpAwemeServiceImpl", StringBuilderCache.release(sb));
            this.LIZ.onFail(new JSONObject());
        }

        @Override // X.InterfaceC789150Uqk
        public final void onFailed(String str, boolean z, int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imczy onFailed() called with: packageName = [");
            sb.append(str);
            sb.append("], isSilent = [");
            sb.append(z);
            sb.append("], errorCode = [");
            sb.append(i);
            sb.append("]");
            BdpLogger.i("BdpAwemeServiceImpl", StringBuilderCache.release(sb));
        }
    }

    /* loaded from: classes35.dex */
    public class h implements IH5PayCallback {
        public final /* synthetic */ RequestLynxPaymentCallback LIZ;

        public h(RequestLynxPaymentCallback requestLynxPaymentCallback) {
            this.LIZ = requestLynxPaymentCallback;
        }

        @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
        public final void onResult(int i, String str) {
            RequestLynxPaymentCallback requestLynxPaymentCallback = this.LIZ;
            if (requestLynxPaymentCallback != null) {
                requestLynxPaymentCallback.onSuccess(i, str);
            } else {
                BdpLogger.e("BdpAwemeServiceImpl", "listener is null");
            }
            TTCJPayUtils.getInstance().releaseAllFromSubProcess();
        }
    }

    /* loaded from: classes35.dex */
    public class i implements IH5PayCallback {
        public final /* synthetic */ RequestLynxPaymentCallback LIZ;

        public i(RequestLynxPaymentCallback requestLynxPaymentCallback) {
            this.LIZ = requestLynxPaymentCallback;
        }

        @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
        public final void onResult(int i, String str) {
            RequestLynxPaymentCallback requestLynxPaymentCallback = this.LIZ;
            if (requestLynxPaymentCallback != null) {
                requestLynxPaymentCallback.onSuccess(i, str);
            } else {
                BdpLogger.e("BdpAwemeServiceImpl", "listener is null");
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final String getGameDetailSchema(String str) {
        IGameCPService gameCPService;
        if (TextUtils.isEmpty(str) || (gameCPService = GameCPManager.getGameCPService()) == null) {
            return "";
        }
        return gameCPService.K(str);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final boolean hasPOILocationPermission(Context context) {
        return ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).hasAllPermissions(context, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"});
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void setIsCanShowShareFlow(boolean z) {
        ((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).setIsCanShowShareFlow(z);
    }

    /* loaded from: classes35.dex */
    public class d implements InterfaceC1301440jrX {
        @Override // X.InterfaceC1301440jrX
        public final void onDownloadProgressUpdate(int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imczy onDownloadProgressUpdate() called with: percent = [");
            sb.append(i);
            sb.append("]");
            BdpLogger.i("BdpAwemeServiceImpl", StringBuilderCache.release(sb));
        }
    }

    public static TTCJPayUtils LIZIZ(Activity activity) {
        TTCJPayUtils tTCJPayUtils = TTCJPayUtils.getInstance();
        tTCJPayUtils.setContext(activity);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        tTCJPayUtils.setAid(String.valueOf(appContextManager.getAppId()));
        tTCJPayUtils.setDid(DeviceRegisterManager.getDeviceId());
        HashMap map = new HashMap();
        map.put("channel", appContextManager.getChannel());
        map.put("iid", DeviceRegisterManager.getInstallId());
        tTCJPayUtils.setRiskInfoParams(map);
        tTCJPayUtils.setObserver(new j());
        return tTCJPayUtils;
    }

    public static AwemeAccountInfo.VerifyType LIZJ(User user) {
        if (!TextUtils.isEmpty(user.getEnterpriseVerifyReason())) {
            return AwemeAccountInfo.VerifyType.ORGANIZATION;
        }
        if (user.getUserPermission() != null && user.getUserPermission().get("OperationRoleBadge") != null) {
            return AwemeAccountInfo.VerifyType.MERCHANT;
        }
        if (user.getUserPermission() != null && user.getUserPermission().get("yellow_v_identify") != null) {
            return AwemeAccountInfo.VerifyType.PERSONAL;
        }
        return AwemeAccountInfo.VerifyType.NONE;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void isSideMenuInMainPage(final Function1<Boolean, Unit> function1) {
        ((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).getAwemeSideMenuInMainPage(new IpcBaseCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.aweme.b
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public final void onResponse(int i2, String str, Object obj) {
                Function1 function12 = function1;
                if (i2 == 100 && function12 != null) {
                    function12.invoke(obj);
                }
            }
        });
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
        } catch (UnsupportedEncodingException | InvalidKeyException | NoSuchAlgorithmException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.se.aw.bdp6", "gesig2", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            BdpLogger.e("BdpAwemeServiceImpl", e2.getMessage());
            return "";
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final boolean canPreDownloadResourceByHost(String str) {
        long jOptInt;
        IFileCacheManagerService iFileCacheManagerServiceLJIIJ = FileCacheManagerServiceImpl.LJIIJ();
        boolean z = true;
        if (iFileCacheManagerServiceLJIIJ.isDeepCleanDowngrade()) {
            iFileCacheManagerServiceLJIIJ.LJIIIZ();
            return true;
        }
        if (!"pkg".equals(str)) {
            return true;
        }
        if (this.a == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentTime=");
            sb.append(jCurrentTimeMillis);
            BdpLogger.i("BdpAwemeServiceImpl", StringBuilderCache.release(sb));
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_cache_clean_config");
            if (settingJson != null) {
                jOptInt = settingJson.optInt("disable_preload", 0);
            } else {
                jOptInt = 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("disablePeriod=");
            sb2.append(jOptInt);
            BdpLogger.i("BdpAwemeServiceImpl", StringBuilderCache.release(sb2));
            if (jOptInt > 0) {
                long j2 = BdpAppKVUtil.getInstance().getProcessSafeSp(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "bdp_storage_clean").getLong("manual_clean_time", -1L);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("manualCleanTime=");
                sb3.append(j2);
                BdpLogger.i("BdpAwemeServiceImpl", StringBuilderCache.release(sb3));
                if (j2 > 0 && jCurrentTimeMillis - j2 < jOptInt * 60 * 60 * 24 * 1000) {
                    z = false;
                }
            }
            this.a = Boolean.valueOf(z);
        }
        return this.a.booleanValue();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final JSONArray fetchAwemeFriendsList(String str, int i2) {
        return C21324018Qh.LIZ(i2, str);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void getUserInfo(String str, BdpAwemeService.UserInfoCallback userInfoCallback) {
        BdpThreadUtil.runOnWorkIO(new g(str, userInfoCallback));
    }

    /* loaded from: classes14.dex */
    public class j implements TTCJPayObserver {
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
        public void onEvent(String str, Map<String, String> map) {
            Map<String, String> map2 = map;
            if (str != null) {
                if (map2 == null) {
                    map2 = new HashMap<>();
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map2, "com.ss.android.ugc.aweme.miniapp_impl.bdp.service.aweme.BdpAwemeServiceImpl", "com.ss.android.ugc.aweme.miniapp_impl.bdp.service.aweme.BdpAwemeServiceImpl$8", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void installPlugin(String str, InstallPluginCallback installPluginCallback) {
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZIZ = str;
        c2219431Bn0.LIZJ = false;
        c2219431Bn0.LIZLLL = true;
        c2219431Bn0.LJIIIIZZ = new e(installPluginCallback);
        c2219431Bn0.LJIIIZ = new d();
        OldPluginService.createIPluginServicebyMonsterPlugin(false).install(new C2219421Bmz(c2219431Bn0));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void loadRecentContact(final Function1<? super List<?>, Unit> function1, final Function1<String, Unit> function12) {
        ((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).loadRecentContact(new IpcBaseCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.aweme.c
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public final void onResponse(int i2, String str, Object obj) {
                Function1 function13 = function12;
                Function1 function14 = function1;
                Bundle bundle = (Bundle) obj;
                if (i2 == 100) {
                    if (bundle == null) {
                        function13.invoke("result is null");
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < bundle.getInt("content_size"); i3++) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(MiPushMessage.KEY_CONTENT);
                        sb.append(i3);
                        arrayList.add(bundle.getSerializable(StringBuilderCache.release(sb)));
                    }
                    function14.invoke(arrayList);
                    return;
                }
                function13.invoke(str);
            }
        });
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

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void followDesignateAwemeUser(Activity activity, String str, FollowDesignateAwemeUserCallback followDesignateAwemeUserCallback) {
        MiniAppServiceProxy.inst().getService().followDesignateAwemeUser(activity, str, followDesignateAwemeUserCallback);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final boolean getAuthorizeInfo(String str, String str2, boolean z) {
        return OpenPlatformServiceImpl.LJJIII().getAuthorizeInfo(str, str2, z);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void getAwemeAccountInfo(final String str, final String str2, final BdpAwemeService.GetAwemeAccountInfoListener getAwemeAccountInfoListener) {
        BdpPool.runOnAsyncIfMain(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.aweme.g
            @Override // java.lang.Runnable
            public final void run() {
                BdpAwemeServiceImpl bdpAwemeServiceImpl = this.a;
                String str3 = str2;
                String str4 = str;
                BdpAwemeService.GetAwemeAccountInfoListener getAwemeAccountInfoListener2 = getAwemeAccountInfoListener;
                bdpAwemeServiceImpl.getClass();
                AwemeAccountInfo awemeAccountInfoBuild = null;
                try {
                    try {
                        User userQueryUser = CrossPlatformLegacyServiceImpl.createICrossPlatformLegacyServicebyMonsterPlugin(false).queryUser(str3, str4);
                        if (userQueryUser != null) {
                            BdpLogger.i("BdpAwemeServiceImpl", "get user success");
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
                            builder.setVerifyType(BdpAwemeServiceImpl.LIZJ(userQueryUser));
                            if (userQueryUser.getAvatarThumb() != null && userQueryUser.getAvatarThumb().getUrlList() != null && userQueryUser.getAvatarThumb().getUrlList().size() > 0) {
                                builder.setAvatar(userQueryUser.getAvatarThumb().getUrlList().get(0));
                            }
                            awemeAccountInfoBuild = builder.build();
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.se.aw.bdp6", "lam2awacc1inf23", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("BdpAwemeServiceImpl", e2.getMessage());
                    }
                } finally {
                    getAwemeAccountInfoListener2.onResponse(awemeAccountInfoBuild);
                }
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void getAwemeOfficialAccountInfo(String str, String str2, BdpAwemeService.GetAwemeOfficialAccountInfoListener getAwemeOfficialAccountInfoListener) {
        BdpThreadUtil.runOnWorkIO(new f(str2, str, getAwemeOfficialAccountInfoListener));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final boolean saveAuthorizeInfo(String str, String str2, boolean z) {
        return OpenPlatformServiceImpl.LJJIII().saveAuthorizeInfo(str, str2, z);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void rateAwemeOrder(Activity activity, String str, final RateAwemeOrderCallback rateAwemeOrderCallback) {
        Intent intent = new Intent();
        intent.putExtra("schema", str);
        BdpTransferActivity.W3(activity, intent, 9, new BdpActivityResultRequest.Callback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.view.d
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public final void onActivityResult(int i2, int i3, Intent intent2) {
                RateAwemeOrderCallback rateAwemeOrderCallback2 = rateAwemeOrderCallback;
                if (rateAwemeOrderCallback2 != null) {
                    if (i3 == 0) {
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

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void checkFollowAwemeState(String str, String str2, FollowAwemeCallback followAwemeCallback) {
        try {
            User userQueryUser = CrossPlatformLegacyServiceImpl.createICrossPlatformLegacyServicebyMonsterPlugin(false).queryUser(str2, str);
            if (userQueryUser != null) {
                followAwemeCallback.onFollowAwemeResult(Boolean.valueOf(BdpApiUtils.hasFollowedAweme(userQueryUser.getFollowStatus())));
            } else {
                followAwemeCallback.onFailure(-1, "queryresult is null");
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.se.aw.bdp6", "chfolawsta1", "java/lang/Exception", ProfileManager.VERSION);
            followAwemeCallback.onFailure(-1, "Network is out of reach");
            BdpLogger.e("BdpAwemeServiceImpl", e2);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void requestAuthScopeInfo(final String appId, final BdpAwemeService.AuthTickerRequestResult authTickerRequestResult, final RequestAuthInfoListener requestAuthInfoListener) {
        int i2 = C1221230hmA.LIZ;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(authTickerRequestResult, "authTickerRequestResult");
        Intrinsics.checkNotNullParameter(requestAuthInfoListener, "requestAuthInfoListener");
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeIO(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp_impl.openPlatform.MiniAppAuthorizePlatformManager$requestAuthScopeInfo$1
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
                awemeIpcProvider.requestGetAuthInfo(str, strJoinToString$default, str2, new IpcBaseCallback<Bundle>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.openPlatform.MiniAppAuthorizePlatformManager$requestAuthScopeInfo$1.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i3, String str3, Bundle bundle) {
                        JSONObject jSONObject;
                        String str4 = "";
                        if (i3 == 100) {
                            if (bundle != null) {
                                String string = bundle.getString("dict");
                                if (string != null) {
                                    try {
                                        jSONObject = new JSONObject(string);
                                    } catch (JSONException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.ope52.MiniAppAuthorizePlatformManager$requestAuthScopeInfo$1$1", "ores1", "org/json/JSONException", ProfileManager.VERSION);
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
                        if (i3 == 103 && bundle != null) {
                            int i4 = bundle.getInt("errorCode");
                            String string2 = bundle.getString("errorMsg");
                            RequestAuthInfoListener requestAuthInfoListener3 = requestAuthInfoListener2;
                            String strValueOf = String.valueOf(i4);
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

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void requestAuthTicket(final String appId, final List<String> scopeNames, final RequestAuthTicketListener requestAuthTicketListener) {
        int i2 = C1221230hmA.LIZ;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(scopeNames, "scopeNames");
        Intrinsics.checkNotNullParameter(requestAuthTicketListener, "requestAuthTicketListener");
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeIO(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp_impl.openPlatform.MiniAppAuthorizePlatformManager$requestAuthTicket$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AwemeIpcProvider awemeIpcProvider = (AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class);
                String str = appId;
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(scopeNames, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                final RequestAuthTicketListener requestAuthTicketListener2 = requestAuthTicketListener;
                awemeIpcProvider.requestAuthTicket(str, strJoinToString$default, new IpcBaseCallback<Bundle>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.openPlatform.MiniAppAuthorizePlatformManager$requestAuthTicket$1.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i3, String str2, Bundle bundle) throws JSONException {
                        if (i3 == 100) {
                            if (bundle != null) {
                                JSONArray jSONArray = new JSONArray(bundle.getString(MiPushMessage.KEY_CONTENT));
                                boolean z = bundle.getBoolean("canSkipConfirm");
                                String string = bundle.getString("ticket");
                                int i4 = bundle.getInt("errorCode");
                                List<Object> arrayFromJsonArray = BdpApiUtils.getArrayFromJsonArray(jSONArray);
                                int i5 = C1221230hmA.LIZ;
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
                                requestAuthTicketListener2.onFail(String.valueOf(i4), "normal scope's content is not list");
                                return;
                            }
                            return;
                        }
                        if (i3 != 103 || bundle == null) {
                            return;
                        }
                        requestAuthTicketListener2.onFail(String.valueOf(bundle.getInt("errorCode")), "normal scopes is null");
                    }
                });
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void showAuth(FragmentActivity fragmentActivity, String str, BdpAwemeService.AuthResultCallBack authResultCallBack) {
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
        OpenPlatformServiceImpl.LJJIII().openLoadingAuthDialog(bundle2, new b(authResultCallBack), fragmentActivity, AuthJsbType.AUTH_NORMAL);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final boolean getChatGroupInfo(String str, final GroupInfoCallback groupInfoCallback, BdpUserInfo bdpUserInfo) throws NoSuchAlgorithmException, InvalidKeyException {
        if (!((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS142S0000000_52(12))).booleanValue()) {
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
        ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).get(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), strLIZLLL, map2, bdpRequestOptions, new BdpResponseListener() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.aweme.a
            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener
            public final void onResponse(BdpResponse bdpResponse) {
                GroupInfoCallback groupInfoCallback2 = groupInfoCallback;
                try {
                    if (bdpResponse.isSuccessful()) {
                        groupInfoCallback2.onSuccess(new JSONObject(bdpResponse.getStringBody()));
                    } else {
                        groupInfoCallback2.onFail(new JSONObject(bdpResponse.getStringBody()));
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.se.aw.bdp6", "lam2cha3grinf10", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("BdpAwemeServiceImpl", e2.getMessage());
                    groupInfoCallback2.onFail(null);
                }
            }
        }, BdpRequest.FromSource.empty, null);
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void openCardProfilePanel(Activity activity, String str, String str2, OnProfileCardOpenCallback onProfileCardOpenCallback) {
        MiniAppServiceProxy.inst().getService().openProfileCard(activity, str, str2, onProfileCardOpenCallback);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void showInvitePanel(Activity activity, HashMap<String, String> map, HashMap<String, String> map2, OnInvitePanelCallback onInvitePanelCallback) {
        MiniAppServiceProxy.inst().getService().showInvitePanel(activity, map, map2, onInvitePanelCallback);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void fetchBulletContent(int i2, int i3, Map<String, ?> map, BdpAwemeService.FetchBulletContentCallBack fetchBulletContentCallBack) {
        IMProxy.get().getShareService().LJJJJ(i2, i3, map, new c(fetchBulletContentCallBack));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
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
            BdpTransferActivity.W3(activity, intent, 1, new BdpActivityResultRequest.Callback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.view.a
                @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                public final void onActivityResult(int i2, int i3, Intent intent2) {
                    JoinChatGroupCallback joinChatGroupCallback2 = joinChatGroupCallback;
                    if (joinChatGroupCallback2 != null) {
                        if (i3 == 0) {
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

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void joinFansGroup(String str, String str2, String str3, BdpAwemeService.JoinFansGroupListener joinFansGroupListener) {
        OpenPlatformServiceImpl.LJJIII().joinGroup(false, str, str3, str2, false, new AObjectS831S0100000_50(joinFansGroupListener, 0));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void requestAuthCode(final String appId, final List<String> scopeNames, final String ticket, final RequestAuthCodeListener requestAuthCodeListener) {
        int i2 = C1221230hmA.LIZ;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(scopeNames, "scopeNames");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(requestAuthCodeListener, "requestAuthCodeListener");
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeIO(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp_impl.openPlatform.MiniAppAuthorizePlatformManager$requestAuthCode$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AwemeIpcProvider awemeIpcProvider = (AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class);
                String str = appId;
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(scopeNames, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                String str2 = ticket;
                final RequestAuthCodeListener requestAuthCodeListener2 = requestAuthCodeListener;
                awemeIpcProvider.requestAuthCode(str, strJoinToString$default, str2, new IpcBaseCallback<Bundle>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.openPlatform.MiniAppAuthorizePlatformManager$requestAuthCode$1.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i3, String str3, Bundle bundle) {
                        String str4 = "";
                        if (i3 == 100) {
                            if (bundle != null) {
                                String string = bundle.getString("authCode", "");
                                RequestAuthCodeListener requestAuthCodeListener3 = requestAuthCodeListener2;
                                Intrinsics.checkNotNull(string);
                                requestAuthCodeListener3.onSuccess(string);
                                return;
                            }
                            return;
                        }
                        if (i3 != 103 || bundle == null) {
                            return;
                        }
                        int i4 = bundle.getInt("errorCode");
                        String string2 = bundle.getString("errorMsg");
                        RequestAuthCodeListener requestAuthCodeListener4 = requestAuthCodeListener2;
                        String strValueOf = String.valueOf(i4);
                        if (string2 != null) {
                            str4 = string2;
                        }
                        requestAuthCodeListener4.onFail(strValueOf, str4);
                    }
                });
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void showAwemeSideBarAnimGuide(String str, String str2, String str3, final Function1<Boolean, Unit> function1) {
        ((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).showAwemeSideBarAnimGuide(str, str2, str3, new IpcBaseCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.aweme.e
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public final void onResponse(int i2, String str4, Object obj) {
                Function1 function12 = function1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showAwemeSideBarAnimGuide statusCode:");
                sb.append(i2);
                sb.append(" message:");
                sb.append(str4);
                sb.append(" result:");
                sb.append(obj);
                BdpLogger.d("BdpAwemeServiceImpl", StringBuilderCache.release(sb));
                function12.invoke(obj);
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final boolean joinConversation(final Map<String, String> map, final JoinConversationCallback joinConversationCallback, final Activity activity, BdpUserInfo bdpUserInfo) {
        if (!((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS142S0000000_52(12))).booleanValue()) {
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
        ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).postJSON(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), strLIZLLL, map2, new JSONObject(), bdpRequestOptions, new BdpResponseListener() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.aweme.d
            @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener
            public final void onResponse(BdpResponse bdpResponse) {
                Map map3 = map;
                Activity activity2 = activity;
                JoinConversationCallback joinConversationCallback2 = joinConversationCallback;
                try {
                    if (bdpResponse.isSuccessful()) {
                        JSONObject jSONObject = new JSONObject(bdpResponse.getStringBody());
                        int i2 = JSONObjectProtectorUtils.getInt(jSONObject, "err_no");
                        if (i2 == 0) {
                            String str = (String) map3.get("conversation_short_id");
                            Intent intent = new Intent();
                            intent.putExtra("conversationId", str);
                            BdpTransferActivity.W3(activity2, intent, 10, null);
                            joinConversationCallback2.onSuccess();
                            return;
                        }
                        if (i2 != -2) {
                            if (i2 != -1) {
                                if (i2 != 13002) {
                                    if (i2 != 13003) {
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
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.bd.se.aw.bdp6", "lam147con87", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("BdpAwemeServiceImpl", e2.getMessage());
                    joinConversationCallback2.onFail(new JSONObject(), JoinConversationCallback.Type.INTERNAL_ERROR);
                }
            }
        }, BdpRequest.FromSource.empty, null);
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public void callCJPayMethod(Activity activity, String str, JSONObject jSONObject, Function1<JSONObject, Unit> function1, Function2<String, String, Unit> function2) {
        function2.invoke(null, null);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void openAwemeCamera(Activity activity, String str, HashMap<String, String> map, BdpAwemeService.AwemeCameraRequest awemeCameraRequest, BdpAwemeService.AwemeCameraCallback awemeCameraCallback) {
        MiniAppServiceProxy.inst().getService().openAwemeCameraActivity(activity, str, map, awemeCameraRequest, awemeCameraCallback);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void openAwemeUserProfile(Activity activity, String str, String str2, boolean z, boolean z2, OpenAwemeUserProfileCallback openAwemeUserProfileCallback) {
        String str3;
        IRouterDepend routerDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend();
        if (routerDepend != null) {
            setIsCanShowShareFlow(false);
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

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void joinFansGroup(Boolean bool, String str, String str2, String str3, boolean z, JSONObject jSONObject, JoinFansGroupCallback joinFansGroupCallback) {
        OpenPlatformServiceImpl.LJJIII().LJIJJLI(new C2250731CwO(str, str2, str3, bool.booleanValue(), z), new AObjectS827S0100000_35(joinFansGroupCallback, 1));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void requestLynxPayment(Activity activity, String str, int i2, String str2, String str3, String str4, final RequestLynxPaymentCallback requestLynxPaymentCallback) {
        if (!ProcessUtil.isMiniAppProcess(activity) && !ProcessUtil.isMiniGameProcess(activity)) {
            LIZIZ(activity).pay(str, i2, str2, str4, str3, new i(requestLynxPaymentCallback));
            return;
        }
        if (SettingsManager.getInstance().getBooleanValue("miniapp_lynxpay_config", true)) {
            Intent intent = new Intent();
            intent.putExtra("sdkInfo", str);
            intent.putExtra("service", i2);
            intent.putExtra("subway", str2);
            intent.putExtra("ext", str3);
            intent.putExtra("referer", str4);
            intent.putExtra("isMiniAppProcess", ProcessUtil.isMiniAppProcess(activity));
            intent.setFlags(536870912);
            BdpTransferActivity.W3(activity, intent, 11, new BdpActivityResultRequest.Callback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.view.f
                @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                public final void onActivityResult(int i3, int i4, Intent intent2) {
                    RequestLynxPaymentCallback requestLynxPaymentCallback2 = requestLynxPaymentCallback;
                    if (requestLynxPaymentCallback2 != null) {
                        if (i4 == 0) {
                            if (intent2 != null) {
                                requestLynxPaymentCallback2.onSuccess(intent2.getIntExtra("code", -1), intent2.getStringExtra("msg"));
                                return;
                            } else {
                                requestLynxPaymentCallback2.onSuccess(4, "支付取消");
                                return;
                            }
                        }
                        if (i4 != 2) {
                            return;
                        }
                        requestLynxPaymentCallback2.onFailed();
                    }
                }
            });
            return;
        }
        LIZIZ(activity).payFromSubProcess(str, i2, str2, str4, str3, new h(requestLynxPaymentCallback));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void showAwemeSideMenuCaption(String str, String str2, String str3, String str4, String str5, String str6, String str7, final Function1<Boolean, Unit> function1) {
        ((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).showAwemeSideMenuCaption(str, str2, str3, str4, str5, str6, str7, new IpcBaseCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.aweme.f
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public final void onResponse(int i2, String str8, Object obj) {
                Function1 function12 = function1;
                if (i2 == 100 && function12 != null) {
                    function12.invoke(obj);
                }
            }
        });
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void followAwemeAccountWithOutJump(final String str, final String str2, final int i2, final int i3, final int i4, final String str3, final int i5, final String str4, final BdpAwemeService.FollowStatusListener followStatusListener, final String str5) {
        BdpThreadUtil.runOnWorkIO(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.aweme.BdpAwemeServiceImpl.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).followAwemeAccountWithOutJump(str, str2, i2, i3, i4, str3, i5, str4, str5, new IpcBaseCallback<Integer>() { // from class: com.ss.android.ugc.aweme.miniapp_impl.bdp.service.aweme.BdpAwemeServiceImpl.1.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i6, String str6, Integer num) {
                        BdpAwemeService.FollowStatusListener followStatusListener2;
                        if (i6 == 100 && (followStatusListener2 = followStatusListener) != null) {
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
