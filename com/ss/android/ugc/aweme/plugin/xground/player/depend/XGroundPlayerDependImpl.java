package com.ss.android.ugc.aweme.plugin.xground.player.depend;

import X.AbstractC19578111c0;
import X.C0LIX;
import X.C0LJS;
import X.C0X1P;
import X.C1280830jKI;
import X.C1836420xmP;
import X.C20049013Px;
import X.C2219421Bmz;
import X.C2219431Bn0;
import X.C440190H7u;
import X.C789140Uqj;
import X.InterfaceC1301440jrX;
import X.InterfaceC1631510sRu;
import X.InterfaceC2251081Cwx;
import X.InterfaceC789150Uqk;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.webkit.WebView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.push.DuxPush;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.common.model.SendAuth$Request;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.account.TTAccountInit;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.service.IExternalGroupService;
import com.ss.android.ugc.aweme.im.service.share.model.IMGameShareInviteSharePackage;
import com.ss.android.ugc.aweme.invite.model.InviteFriendResp;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.plugin.xground.ground.utils.XGroundHighlightHelper;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameInfo;
import com.ss.android.ugc.aweme.plugin.xground.player.api.DependCallBack;
import com.ss.android.ugc.aweme.plugin.xground.player.api.DependFollowCallback;
import com.ss.android.ugc.aweme.plugin.xground.player.api.DependFollowInfo;
import com.ss.android.ugc.aweme.plugin.xground.player.api.DependHighlightInfo;
import com.ss.android.ugc.aweme.plugin.xground.player.api.HighlightCallback;
import com.ss.android.ugc.aweme.plugin.xground.player.api.HighlightPublishStatus;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend;
import com.ss.android.ugc.aweme.plugin.xground.player.depend.CloudGameApi;
import com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundApi;
import com.ss.android.ugc.aweme.plugin.xground.player.depend.model.BaseCloudGameResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener;
import com.ss.android.ugc.aweme.service.RelationServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS58S1000000_7;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import org.reactivestreams.Subscription;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class XGroundPlayerDependImpl implements XGroundPlayerDepend {
    public static final Companion LIZ = new Companion(0);
    public static final int LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static volatile XGroundPlayerDependImpl LJ;

    public static XGroundPlayerDependImpl LIZLLL() {
        if (LJ == null) {
            synchronized (XGroundPlayerDependImpl.class) {
                if (LJ == null) {
                    LJ = new XGroundPlayerDependImpl();
                }
            }
        }
        return LJ;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void cancelPublishHighlight() {
        XGroundHighlightHelper.LIZ.LIZIZ(HighlightPublishStatus.Canceled);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final long getAppVersionCode() {
        return AppContextManager.INSTANCE.getUpdateVersionCode();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final String getDeviceId() {
        return DeviceRegisterManager.getDeviceId();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final String getInstallId() {
        return TeaAgent.getInstallId();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final String getCurrentUserId() {
        return AccountProxyService.userService().getCurUserId();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final long getNetworkSpeed() {
        return (long) C20049013Px.LJ().getSpeed();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final String getSessionId() {
        String strLIZLLL = C1280830jKI.LIZLLL();
        if (strLIZLLL == null) {
            return "";
        }
        return strLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final int getUserAuthStatus() {
        return AccountProxyService.userService().getUserAuthStatus();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final boolean isAppLogin() {
        return AccountProxyService.userService().isLogin();
    }

    public static XGroundPlayerDepend LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(XGroundPlayerDepend.class, false);
        if (serviceFromMap != null) {
            return (XGroundPlayerDepend) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final boolean isPluginInstalled() {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin == null || !iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.ss.android.ugc.aweme.plugin.xground.player")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final Map<String, String> getTTokenHeaders() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(TTAccountInit.getConfig().host());
        Map<String, String> mapAddRequestHeader = TTTokenManager.addRequestHeader(StringBuilderCache.release(sb));
        if (mapAddRequestHeader == null) {
            return new HashMap();
        }
        return mapAddRequestHeader;
    }

    static {
        LocalTest.get().enableBoe();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final Map<String, String> getUserInfo() {
        List<String> urlList;
        String str;
        User curUser = AccountProxyService.userService().getCurUser();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (curUser != null) {
            String nickname = curUser.getNickname();
            if (nickname != null) {
                linkedHashMap.put("nickname", nickname);
            }
            UrlModel avatarMedium = curUser.getAvatarMedium();
            if (avatarMedium != null && (urlList = avatarMedium.getUrlList()) != null && (!urlList.isEmpty())) {
                List<String> urlList2 = avatarMedium.getUrlList();
                if (urlList2 == null || (str = urlList2.get(0)) == null) {
                    str = "";
                }
                linkedHashMap.put("avatar", str);
            }
            String uniqueId = curUser.getUniqueId();
            if (uniqueId != null) {
                linkedHashMap.put("unique_id", uniqueId);
            }
            String shortId = curUser.getShortId();
            if (shortId != null) {
                linkedHashMap.put("short_id", shortId);
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void liveGamePay(String outOrderId) {
        IGameCpCloudGameService cloudGameService;
        Intrinsics.checkNotNullParameter(outOrderId, "outOrderId");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null && (cloudGameService = gameCPService.getCloudGameService()) != null) {
            cloudGameService.cloudGamePay(outOrderId);
        }
    }

    public static void LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!activity.isFinishing() && Intrinsics.areEqual("com.ss.android.ugc.aweme.plugin.xground.ground.ui.CloudGameTranslatePushActivity", activity.getClass().getName())) {
            activity.finish();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finish ");
            sb.append(activity);
            ALog.i("XGroundPlayerDependImpl", StringBuilderCache.release(sb));
        }
    }

    public static String LJIIIIZZ(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 3 && Intrinsics.areEqual(listSplit$default.get(1), "sandbox")) {
            ALog.d("XGroundPlayerDependImpl", "cloudgame api useSandbox");
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final Observable<Boolean> getGameCollectState(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        XGroundApi.LIZ.getClass();
        Observable map = XGroundApi.Companion.LIZ().queryCollectionState(gameId).map(new XGroundPlayerDependImpl$sam$io_reactivex_functions_Function$0(new ALambdaS58S1000000_7(gameId, 13)));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static void LJFF(Activity activity) {
        int i;
        int i2;
        DisplayMetrics displayMetrics;
        DisplayMetrics displayMetrics2;
        DisplayMetrics displayMetrics3;
        DisplayMetrics displayMetrics4;
        DisplayMetrics displayMetrics5;
        DisplayMetrics displayMetrics6;
        if (activity != null) {
            Resources resources = activity.getResources();
            if (resources != null && (displayMetrics6 = resources.getDisplayMetrics()) != null) {
                i = displayMetrics6.widthPixels;
            } else {
                i = 0;
                if (activity == null) {
                    return;
                }
            }
            Resources resources2 = activity.getResources();
            if (resources2 != null && (displayMetrics5 = resources2.getDisplayMetrics()) != null) {
                i2 = displayMetrics5.heightPixels;
            } else {
                i2 = 0;
                if (activity == null) {
                    return;
                }
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 0) {
                Resources resources3 = activity.getResources();
                if (resources3 != null && (displayMetrics4 = resources3.getDisplayMetrics()) != null) {
                    displayMetrics4.widthPixels = Math.max(i, i2);
                }
                Resources resources4 = activity.getResources();
                if (resources4 != null && (displayMetrics3 = resources4.getDisplayMetrics()) != null) {
                    displayMetrics3.heightPixels = Math.min(i, i2);
                    return;
                }
                return;
            }
            Resources resources5 = activity.getResources();
            if (resources5 != null && (displayMetrics2 = resources5.getDisplayMetrics()) != null) {
                displayMetrics2.widthPixels = Math.min(i, i2);
            }
            Resources resources6 = activity.getResources();
            if (resources6 == null || (displayMetrics = resources6.getDisplayMetrics()) == null) {
                return;
            }
            displayMetrics.heightPixels = Math.max(i, i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final Observable<String> getToken(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        String appId = String.valueOf(AppContextManager.INSTANCE.getAppId());
        String deviceId = DeviceRegisterManager.getDeviceId();
        if (deviceId == null) {
            deviceId = "";
        }
        Intrinsics.checkNotNullParameter(appId, "appId");
        String str = (String) CollectionsKt___CollectionsKt.first(StringsKt__StringsKt.split$default((CharSequence) gameId, new String[]{"###"}, false, 0, 6, (Object) null));
        XGroundTokenApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(true).createBuilder("https://cgp.snssdk.com/").build().create(XGroundTokenApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Observable<XGroundXTokenResponseV2> token = ((XGroundTokenApi) objCreate).getToken(appId, deviceId, str);
        final AFLambdaS359S0000000_7 aFLambdaS359S0000000_7 = AFLambdaS359S0000000_7.get$arr$(337);
        Observable<String> observableObserveOn = token.map(new Function(aFLambdaS359S0000000_7) { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundTokenApiKt$sam$io_reactivex_functions_Function$0
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS359S0000000_7, "function");
                this.a = aFLambdaS359S0000000_7;
            }

            @Override // io.reactivex.functions.Function
            public final /* synthetic */ Object apply(Object obj) {
                return this.a.invoke(obj);
            }
        }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void showSwitchHDPush(final Activity activity, final Function0<Unit> clickCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.showSwitchHDPush.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                XGroundPlayerDependImpl xGroundPlayerDependImpl = XGroundPlayerDependImpl.this;
                Activity activity2 = activity;
                xGroundPlayerDependImpl.getClass();
                XGroundPlayerDependImpl.LJFF(activity2);
                Function2<Context, BreakPointUpdate, Integer> function2 = DuxPush.LJIIJJI;
                Activity activity3 = activity;
                Function0<Unit> function0 = clickCallback;
                C0X1P c0x1p = new C0X1P(activity3);
                C0X1P.LJFF(c0x1p, "当前网络优秀，可切换超清体验更好的效果");
                c0x1p.LJI = "切换";
                c0x1p.LJFF = 2;
                c0x1p.LJIIJJI = false;
                c0x1p.LIZLLL(new ALambdaS888S0100000_4(function0, (Function0<Unit>) 634));
                c0x1p.LJIIIZ = true;
                DuxPush duxPushLIZ = c0x1p.LIZ();
                duxPushLIZ.LIZIZ();
                Flowable.LJIL(duxPushLIZ).LJIIIIZZ(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).map(new XGroundPlayerDependImpl$sam$io_reactivex_functions_Function$0(AFLambdaS397S0000000_39.get$arr$(234))).LJJIIZI();
            }
        });
    }

    public final void onEvent(String str, Map<String, String> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "cloud_games");
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, linkedHashMap, "com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl", "com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final Observable<Boolean> updateGameCollectState(String gameId, boolean z) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        XGroundApi.LIZ.getClass();
        Observable<Boolean> observableDoOnNext = XGroundApi.Companion.LIZ().updateCollectState(gameId, z ? 1 : 0).map(new XGroundPlayerDependImpl$sam$io_reactivex_functions_Function$0((C2432991) new Function1<BaseResponse, Boolean>() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.updateGameCollectState.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(BaseResponse baseResponse) {
                boolean z2;
                BaseResponse it = baseResponse;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.status_code == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            }
        })).doOnNext(new XGroundPlayerDependImpl$sam$io_reactivex_functions_Consumer$0(AFLambdaS397S0000000_39.get$arr$(235)));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void LIZ(boolean z, final InterfaceC789150Uqk interfaceC789150Uqk) {
        onEvent("cl_g_install_plugin", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_silent", String.valueOf(z))));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("installPlugin, isSilent:");
        sb.append(z);
        ALog.i("XGroundPlayerDependImpl", StringBuilderCache.release(sb));
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZ = AppContextManager.INSTANCE.getApplicationContext();
        c2219431Bn0.LIZIZ = "com.ss.android.ugc.aweme.plugin.xground.player";
        c2219431Bn0.LIZJ = z;
        c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl$installPlugin$config$1
            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onFailedInMainThread(String str, boolean z2, int i) {
                C789140Uqj.LIZ(this, str, z2, i);
            }

            @Override // X.InterfaceC789150Uqk
            public final /* synthetic */ void onSuccessInMainThread(String str, boolean z2) {
                C789140Uqj.LIZIZ(this, str, z2);
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(final String str, final boolean z2) {
                final XGroundPlayerDependImpl xGroundPlayerDependImpl = this.LIZ;
                Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl$installPlugin$config$1$onFailed$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onFailed(packageName= ");
                        sb2.append(str);
                        sb2.append("?, isSilent=");
                        sb2.append(z2);
                        sb2.append(')');
                        ALog.i("XGroundPlayerDependImpl", StringBuilderCache.release(sb2));
                        xGroundPlayerDependImpl.onEvent("cl_g_enter_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("fail_reason", "install_plugin_fail")));
                        xGroundPlayerDependImpl.onEvent("cl_g_install_plugin_failed", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_silent", String.valueOf(z2))));
                    }
                };
                xGroundPlayerDependImpl.getClass();
                ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
                if (defaultExecutor != null) {
                    defaultExecutor.execute(runnable);
                }
                InterfaceC789150Uqk interfaceC789150Uqk2 = interfaceC789150Uqk;
                if (interfaceC789150Uqk2 != null) {
                    interfaceC789150Uqk2.onFailed(str, z2);
                }
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccess(final String str, final boolean z2) {
                final XGroundPlayerDependImpl xGroundPlayerDependImpl = this.LIZ;
                Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl$installPlugin$config$1$onSuccess$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onSuccess(packageName= ");
                        sb2.append(str);
                        sb2.append(", isSilent= ");
                        sb2.append(z2);
                        sb2.append(')');
                        ALog.i("XGroundPlayerDependImpl", StringBuilderCache.release(sb2));
                        xGroundPlayerDependImpl.onEvent("cl_g_install_plugin_success", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_silent", String.valueOf(z2))));
                    }
                };
                xGroundPlayerDependImpl.getClass();
                ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
                if (defaultExecutor != null) {
                    defaultExecutor.execute(runnable);
                }
                InterfaceC789150Uqk interfaceC789150Uqk2 = interfaceC789150Uqk;
                if (interfaceC789150Uqk2 != null) {
                    interfaceC789150Uqk2.onSuccess(str, z2);
                }
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(final String str, final boolean z2, final int i) {
                final XGroundPlayerDependImpl xGroundPlayerDependImpl = this.LIZ;
                Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl$installPlugin$config$1$onFailed$2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onFailed(packageName= ");
                        sb2.append(str);
                        sb2.append(", isSilent= ");
                        sb2.append(z2);
                        sb2.append(", errorCode= ");
                        sb2.append(i);
                        sb2.append(')');
                        ALog.i("XGroundPlayerDependImpl", StringBuilderCache.release(sb2));
                        xGroundPlayerDependImpl.onEvent("cl_g_enter_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("fail_reason", "install_plugin_fail")));
                        xGroundPlayerDependImpl.onEvent("cl_g_install_plugin_failed", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_silent", String.valueOf(z2)), TuplesKt.to("error_code", String.valueOf(i))));
                    }
                };
                xGroundPlayerDependImpl.getClass();
                ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
                if (defaultExecutor != null) {
                    defaultExecutor.execute(runnable);
                }
                InterfaceC789150Uqk interfaceC789150Uqk2 = interfaceC789150Uqk;
                if (interfaceC789150Uqk2 != null) {
                    interfaceC789150Uqk2.onFailed(str, z2, i);
                }
            }
        };
        c2219431Bn0.LJIIIZ = new InterfaceC1301440jrX() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl$installPlugin$config$2
            @Override // X.InterfaceC1301440jrX
            public final void onDownloadProgressUpdate(int i) {
            }
        };
        C2219421Bmz c2219421BmzLIZ = c2219431Bn0.LIZ();
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null) {
            iPluginServiceCreateIPluginServicebyMonsterPlugin.install(c2219421BmzLIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void getAgreementUrl(String gameId, final Function6<? super Integer, ? super String, ? super String, ? super String, ? super String, ? super String, Unit> privacyCallback) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(privacyCallback, "privacyCallback");
        try {
            CloudGameApi.LIZ.getClass();
            CloudGameApi.Companion.LIZ().queryCloudGameInfo(gameId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<BaseCloudGameResponse>() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.getAgreementUrl.1
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
                @Override // io.reactivex.Observer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onError(java.lang.Throwable r12) {
                    /*
                        r11 = this;
                        java.lang.String r0 = "p0"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                        boolean r0 = r12 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                        r5 = 0
                        if (r0 == 0) goto L79
                        r1 = r12
                        com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r1
                        java.lang.Object r0 = r1.getRawResponse()
                        boolean r0 = r0 instanceof com.ss.android.ugc.aweme.base.api.BaseResponse
                        if (r0 == 0) goto L79
                        java.lang.Object r4 = r1.getRawResponse()
                        java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.BaseResponse"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
                        com.ss.android.ugc.aweme.base.api.BaseResponse r4 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r4
                        if (r4 == 0) goto L7a
                        int r3 = r4.error_code
                        java.lang.String r2 = r4.status_msg
                        if (r2 != 0) goto L2a
                    L28:
                        java.lang.String r2 = "网络错误"
                    L2a:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "getAgreementUrl，code = "
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r0 = ", message="
                        r1.append(r0)
                        r1.append(r2)
                        java.lang.String r0 = ", logid = "
                        r1.append(r0)
                        if (r4 == 0) goto L4b
                        com.ss.android.ugc.aweme.base.api.BaseResponse$ServerTimeExtra r0 = r4.extra
                        if (r0 == 0) goto L4b
                        java.lang.String r5 = r0.logid
                    L4b:
                        r1.append(r5)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "XGroundPlayerDependImpl"
                        com.ss.android.agilelogger.ALog.e(r0, r1, r12)
                        kotlin.jvm.functions.Function6<java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.Unit> r4 = r1
                        java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "failed, "
                        r1.append(r0)
                        r1.append(r2)
                        java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r7 = ""
                        java.lang.String r8 = ""
                        java.lang.String r9 = ""
                        java.lang.String r10 = ""
                        r4.invoke(r5, r6, r7, r8, r9, r10)
                        return
                    L79:
                        r4 = r5
                    L7a:
                        r3 = -1
                        goto L28
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.C2432871.onError(java.lang.Throwable):void");
                }

                @Override // io.reactivex.Observer
                public final void onNext(BaseCloudGameResponse baseCloudGameResponse) {
                    String asString;
                    String asString2;
                    String asString3;
                    String asString4;
                    BaseCloudGameResponse response = baseCloudGameResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    int code = response.getCode();
                    JsonObject data = response.getData();
                    if (data == null) {
                        data = new JsonObject();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getAgreementUrl data=");
                    sb.append(data);
                    ALog.d("XGroundPlayerDependImpl", StringBuilderCache.release(sb));
                    JsonElement jsonElement = data.get("user_service_agreement_url");
                    String str = "";
                    if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                        asString = "";
                    }
                    JsonElement jsonElement2 = data.get("user_privacy_agreement_url");
                    if (jsonElement2 == null || (asString2 = jsonElement2.getAsString()) == null) {
                        asString2 = "";
                    }
                    JsonElement jsonElement3 = data.get("user_service_agreement_text");
                    if (jsonElement3 == null || (asString3 = jsonElement3.getAsString()) == null) {
                        asString3 = "";
                    }
                    JsonElement jsonElement4 = data.get("user_privacy_agreement_text");
                    if (jsonElement4 != null && (asString4 = jsonElement4.getAsString()) != null) {
                        str = asString4;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getAgreementUrl code = ");
                    sb2.append(code);
                    sb2.append(", userServiceAgreementUrl=");
                    sb2.append(asString);
                    sb2.append(", privacyAgreementUrl=");
                    sb2.append(asString2);
                    sb2.append(" ,userServiceAgreementText= ");
                    sb2.append(asString3);
                    sb2.append(", privacyAgreementText=");
                    sb2.append(str);
                    ALog.d("XGroundPlayerDependImpl", StringBuilderCache.release(sb2));
                    privacyCallback.invoke(Integer.valueOf(code), "success", asString, asString2, asString3, str);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.xg.pl.dep.xgr", "gagrur", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAgreementUrl code = -1, Exception=");
            sb.append(e.getMessage());
            ALog.e("XGroundPlayerDependImpl", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("failed, exception=");
            sb2.append(e.getMessage());
            privacyCallback.invoke(-1, StringBuilderCache.release(sb2), "", "", "", "");
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void joinGroup(String groupId, DependCallBack callback) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String currentUserId = getCurrentUserId();
        if (currentUserId != null) {
            IExternalGroupService groupService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getGroupService();
            AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(groupId);
            addGroupMemberParams.LJII("XGroundPlayerDependImpl");
            addGroupMemberParams.LJI("group_XGroundPlayer");
            addGroupMemberParams.LIZ(C1836420xmP.LIZ(26, Long.parseLong(currentUserId), null));
            addGroupMemberParams.LIZIZ(Long.valueOf(Long.parseLong(currentUserId)));
            addGroupMemberParams.LJII = new ALambdaS920S0100000_36(callback, 469);
            groupService.LJIIIIZZ(addGroupMemberParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void tryFollowUser(DependFollowInfo userInfo, final DependFollowCallback callback) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        XGroundApi.LIZ.getClass();
        XGroundApi.Companion.LIZ().tryFollowUser(String.valueOf(userInfo.getFollowUserId()), 1, userInfo.getFrom(), userInfo.getFromPre(), userInfo.getChannelId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<FollowUserResponse>() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.tryFollowUser.1
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
            @Override // io.reactivex.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onError(java.lang.Throwable r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "p0"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    boolean r0 = r7 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                    r5 = 0
                    if (r0 == 0) goto L50
                    r1 = r7
                    com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r1
                    java.lang.Object r0 = r1.getRawResponse()
                    boolean r0 = r0 instanceof com.ss.android.ugc.aweme.base.api.BaseResponse
                    if (r0 == 0) goto L50
                    java.lang.Object r4 = r1.getRawResponse()
                    java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.BaseResponse"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
                    com.ss.android.ugc.aweme.base.api.BaseResponse r4 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r4
                L20:
                    com.ss.android.ugc.aweme.plugin.xground.player.api.DependFollowCallback r3 = r1
                    if (r4 == 0) goto L4e
                    int r2 = r4.error_code
                    java.lang.String r1 = r4.status_msg
                    if (r1 != 0) goto L2c
                L2a:
                    java.lang.String r1 = "网络错误"
                L2c:
                    r0 = 0
                    r3.onFollowResult(r0, r2, r1)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "关注请求发送失败，logid = "
                    r1.append(r0)
                    if (r4 == 0) goto L41
                    com.ss.android.ugc.aweme.base.api.BaseResponse$ServerTimeExtra r0 = r4.extra
                    if (r0 == 0) goto L41
                    java.lang.String r5 = r0.logid
                L41:
                    r1.append(r5)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "XGroundPlayerDependImpl"
                    com.ss.android.agilelogger.ALog.e(r0, r1, r7)
                    return
                L4e:
                    r2 = 1
                    goto L2a
                L50:
                    r4 = r5
                    goto L20
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.C2432981.onError(java.lang.Throwable):void");
            }

            @Override // io.reactivex.Observer
            public final void onNext(FollowUserResponse followUserResponse) {
                String str;
                FollowUserResponse p0 = followUserResponse;
                Intrinsics.checkNotNullParameter(p0, "p0");
                DependFollowCallback dependFollowCallback = callback;
                boolean z = true;
                if (p0.getFollowStatus() != 1 && p0.getFollowStatus() != 2) {
                    z = false;
                }
                int i = p0.status_code;
                String str2 = p0.status_msg;
                if (str2 == null) {
                    str2 = "";
                }
                dependFollowCallback.onFollowResult(z, i, str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("关注请求成功，logid = ");
                BaseResponse.ServerTimeExtra serverTimeExtra = p0.extra;
                if (serverTimeExtra != null) {
                    str = serverTimeExtra.logid;
                } else {
                    str = null;
                }
                sb.append(str);
                ALog.d("XGroundPlayerDependImpl", StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void showQueuingUpPush(final CloudGameInfo cloudGameInfo, boolean z) {
        Intrinsics.checkNotNullParameter(cloudGameInfo, "cloudGameInfo");
        ALog.e("XGroundPlayerDependImpl", "showQueuingUpPush");
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.isAudienceLinkEngineOn()) {
                ALog.i("XGroundPlayerDependImpl", "正在连麦中，不展示排队Push");
                return;
            }
            Activity[] activityStack = ActivityStack.getActivityStack();
            Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
            ArrayList arrayList = new ArrayList();
            for (Activity activity : activityStack) {
                if (activity instanceof FragmentActivity) {
                    ComponentActivity componentActivity = (ComponentActivity) activity;
                    if (!componentActivity.isFinishing() && componentActivity.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                        arrayList.add(activity);
                    }
                }
            }
            final Activity activity2 = (Activity) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
            if (activity2 == null && z) {
                Intent intent = new Intent();
                intent.addFlags(268435456);
                Application application = C440190H7u.LIZ;
                Intrinsics.checkNotNull(application);
                intent.setClass(application, GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.plugin.xground.ground.ui.CloudGameTranslatePushActivity"));
                intent.putExtra("game_id", cloudGameInfo.getId());
                intent.putExtra("game_extra", cloudGameInfo.LIZIZ);
                intent.putExtra("game_boe", cloudGameInfo.isBoe());
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(application, intent);
                return;
            }
            Flowable.LJIL(cloudGameInfo).observeOn(Schedulers.io()).map(new XGroundPlayerDependImpl$sam$io_reactivex_functions_Function$0(new ALambdaS512S0200000_39(activity2, this, 178))).observeOn(AndroidSchedulers.mainThread()).map(new XGroundPlayerDependImpl$sam$io_reactivex_functions_Function$0(AFLambdaS397S0000000_39.get$arr$(233))).subscribe(new InterfaceC1631510sRu<DuxPush>() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.showQueuingUpPush.3
                @Override // X.InterfaceC1631510sRu
                public final void onComplete() {
                }

                @Override // X.InterfaceC1631510sRu
                public final void onSubscribe(Subscription subscription) {
                    ALog.e("XGroundPlayerDependImpl", "onSubscribe");
                    if (subscription != null) {
                        subscription.request(Long.MAX_VALUE);
                    }
                }

                @Override // X.InterfaceC1631510sRu
                public final void onNext(DuxPush push) {
                    Intrinsics.checkNotNullParameter(push, "push");
                    ALog.e("XGroundPlayerDependImpl", "onNext");
                    Flowable.LJIL(push).LJIIIIZZ(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).map(new XGroundPlayerDependImpl$sam$io_reactivex_functions_Function$0(new ALambdaS512S0200000_39(activity2, this, 179))).LJJIIZI();
                }

                @Override // X.InterfaceC1631510sRu
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("展示push出现问题：id = ");
                    sb.append(cloudGameInfo.getId());
                    sb.append(" extra = ");
                    sb.append(CloudGameInfo.LIZ(cloudGameInfo, null, 3));
                    ALog.e("XGroundPlayerDependImpl", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onError-->");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    sb2.append(Unit.INSTANCE);
                    ALog.e("XGroundPlayerDependImpl", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onError-->");
                    sb3.append(e.getLocalizedMessage());
                    ALog.e("XGroundPlayerDependImpl", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("展示push出现问题：id = ");
                    sb4.append(cloudGameInfo.getId());
                    sb4.append(" extra = ");
                    sb4.append(CloudGameInfo.LIZ(cloudGameInfo, null, 3));
                    ALog.e("XGroundPlayerDependImpl", StringBuilderCache.release(sb4), e);
                }
            });
            return;
        }
        ALog.i("XGroundPlayerDependImpl", "未成年人模式/基本功能模式开启中，不展示排队Push");
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void shareGame(Context context, CloudGameInfo cloudGameInfo, DependCallBack dependCallBack) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cloudGameInfo, "cloudGameInfo");
        shareGame(context, "", cloudGameInfo, dependCallBack);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void openAuthorizeWithCallBack(FragmentActivity fragmentActivity, Bundle bundle, final DependCallBack callBack) {
        int i;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        SendAuth$Request sendAuth$Request = new SendAuth$Request();
        sendAuth$Request.clientKey = bundle.getString("auth_client_key");
        sendAuth$Request.scope = bundle.getString("auth_scope", "");
        sendAuth$Request.optionalScope0 = bundle.getString("auth_scope_optional", "");
        sendAuth$Request.optionalScope1 = bundle.getString("auth_scope_optional_1", "");
        Bundle bundle2 = new Bundle();
        sendAuth$Request.toBundle(bundle2);
        if (bundle.getBoolean("is_landscape")) {
            i = 1;
        } else {
            i = 2;
        }
        bundle2.putInt("aweme_auth_dialog_orientation", i);
        bundle2.putString("_bytedance_params_auth_comment_id", bundle.getString("comment_id", ""));
        bundle2.putBundle("_bytedance_params_extra", bundle.getBundle("extra_bundle"));
        OpenPlatformServiceImpl.LJJIII().openLoadingAuthDialog(bundle2, new IAuthHalfResponseListener() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.openAuthorizeWithCallBack.1
            @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
            public final void onCancel(SendAuth$Response response, String isAutoAuth) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                XGroundPlayerDependImpl xGroundPlayerDependImpl = XGroundPlayerDependImpl.this;
                DependCallBack dependCallBack = callBack;
                xGroundPlayerDependImpl.getClass();
                XGroundPlayerDependImpl.LJI(dependCallBack, -2, response, isAutoAuth);
            }

            @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
            public final void onError(SendAuth$Response response, String isAutoAuth) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                XGroundPlayerDependImpl xGroundPlayerDependImpl = XGroundPlayerDependImpl.this;
                DependCallBack dependCallBack = callBack;
                xGroundPlayerDependImpl.getClass();
                XGroundPlayerDependImpl.LJI(dependCallBack, -1, response, isAutoAuth);
            }

            @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
            public final void onSuccess(SendAuth$Response response, String isAutoAuth) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                XGroundPlayerDependImpl xGroundPlayerDependImpl = XGroundPlayerDependImpl.this;
                DependCallBack dependCallBack = callBack;
                xGroundPlayerDependImpl.getClass();
                XGroundPlayerDependImpl.LJI(dependCallBack, 0, response, isAutoAuth);
            }
        }, fragmentActivity, AuthJsbType.AUTH_NORMAL);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void uploadAction(String gameId, int i, final Function2<? super Integer, ? super String, Unit> actionCallback) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        if (gameId.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            actionCallback.invoke(-1, "gameId isEmpty");
        }
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) gameId, new String[]{"###"}, false, 0, 6, (Object) null);
            String str2 = (String) listSplit$default.get(0);
            if (listSplit$default.size() == 2) {
                str = (String) listSplit$default.get(1);
            } else {
                str = "101_douyin_1";
            }
            String strLJIIIIZZ = LJIIIIZZ(str);
            CloudGameApi.LIZ.getClass();
            CloudGameApi cloudGameApiLIZ = CloudGameApi.Companion.LIZ();
            String strValueOf = String.valueOf(AppContextManager.INSTANCE.getAppId());
            String deviceId = DeviceRegisterManager.getDeviceId();
            if (deviceId == null) {
                deviceId = "";
            }
            cloudGameApiLIZ.uploadAction(strValueOf, deviceId, str2, str, i, strLJIIIIZZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<BaseCloudGameResponse>() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.uploadAction.1
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // io.reactivex.Observer
                public final void onNext(BaseCloudGameResponse baseCloudGameResponse) {
                    BaseCloudGameResponse response = baseCloudGameResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    int code = response.getCode();
                    String str3 = response.message;
                    if (str3 == null) {
                        str3 = "";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("uploadAction code=");
                    sb.append(code);
                    sb.append(", message=");
                    sb.append(str3);
                    ALog.d("XGroundPlayerDependImpl", StringBuilderCache.release(sb));
                    actionCallback.invoke(Integer.valueOf(code), str3);
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
                @Override // io.reactivex.Observer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onError(java.lang.Throwable r7) {
                    /*
                        r6 = this;
                        java.lang.String r0 = "p0"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        boolean r0 = r7 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                        r5 = 0
                        if (r0 == 0) goto L61
                        r1 = r7
                        com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r1
                        java.lang.Object r0 = r1.getRawResponse()
                        boolean r0 = r0 instanceof com.ss.android.ugc.aweme.base.api.BaseResponse
                        if (r0 == 0) goto L61
                        java.lang.Object r4 = r1.getRawResponse()
                        java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.BaseResponse"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
                        com.ss.android.ugc.aweme.base.api.BaseResponse r4 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r4
                        if (r4 == 0) goto L62
                        int r3 = r4.error_code
                        java.lang.String r2 = r4.status_msg
                        if (r2 != 0) goto L2a
                    L28:
                        java.lang.String r2 = "网络错误"
                    L2a:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "uploadAction，code="
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r0 = ", message="
                        r1.append(r0)
                        r1.append(r2)
                        java.lang.String r0 = ", logid = "
                        r1.append(r0)
                        if (r4 == 0) goto L4b
                        com.ss.android.ugc.aweme.base.api.BaseResponse$ServerTimeExtra r0 = r4.extra
                        if (r0 == 0) goto L4b
                        java.lang.String r5 = r0.logid
                    L4b:
                        r1.append(r5)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "XGroundPlayerDependImpl"
                        com.ss.android.agilelogger.ALog.e(r0, r1, r7)
                        kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, kotlin.Unit> r1 = r1
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                        r1.invoke(r0, r2)
                        return
                    L61:
                        r4 = r5
                    L62:
                        r3 = -1
                        goto L28
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.C2433001.onError(java.lang.Throwable):void");
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.xg.pl.dep.xgr", "upact", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uploadAction code=$-1, msg=");
            sb.append(e.getMessage());
            ALog.e("XGroundPlayerDependImpl", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("failed, exception=");
            sb2.append(e.getMessage());
            actionCallback.invoke(-1, StringBuilderCache.release(sb2));
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void isActionFinished(String gameId, final int i, final Function3<? super Integer, ? super String, ? super Boolean, Unit> actionCallback) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        Set actionCodes = SetsKt__SetsJVMKt.setOf(Integer.valueOf(i));
        final Function4<Integer, String, Set<? extends Integer>, Set<? extends Integer>, Unit> function4 = new Function4<Integer, String, Set<? extends Integer>, Set<? extends Integer>, Unit>() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.isActionFinished.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str2, Set<? extends Integer> set, Set<? extends Integer> set2) {
                int iIntValue = num.intValue();
                String message = str2;
                Set<? extends Integer> finishedActions = set;
                Set<? extends Integer> unfinishedActions = set2;
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(finishedActions, "finishedActions");
                Intrinsics.checkNotNullParameter(unfinishedActions, "unfinishedActions");
                if (iIntValue != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isActionFinished code=");
                    sb.append(iIntValue);
                    sb.append(", msg=");
                    sb.append(message);
                    sb.append(", unfinished");
                    ALog.d("XGroundPlayerDependImpl", StringBuilderCache.release(sb));
                    actionCallback.invoke(Integer.valueOf(iIntValue), message, Boolean.FALSE);
                } else if (finishedActions.contains(Integer.valueOf(i))) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("isActionFinished code=");
                    sb2.append(iIntValue);
                    sb2.append(", msg=");
                    sb2.append(message);
                    sb2.append(", finished");
                    ALog.d("XGroundPlayerDependImpl", StringBuilderCache.release(sb2));
                    actionCallback.invoke(Integer.valueOf(iIntValue), message, Boolean.TRUE);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("isActionFinished code=");
                    sb3.append(iIntValue);
                    sb3.append(", msg=");
                    sb3.append(message);
                    sb3.append(", unfinished");
                    ALog.d("XGroundPlayerDependImpl", StringBuilderCache.release(sb3));
                    actionCallback.invoke(Integer.valueOf(iIntValue), message, Boolean.FALSE);
                }
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(actionCodes, "actionCodes");
        if (gameId.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            function4.invoke(-1, "gameId isEmpty", SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet());
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) gameId, new String[]{"###"}, false, 0, 6, (Object) null);
        String str2 = (String) listSplit$default.get(0);
        if (listSplit$default.size() == 2) {
            str = (String) listSplit$default.get(1);
        } else {
            str = "101_douyin_1";
        }
        String strLJIIIIZZ = LJIIIIZZ(str);
        int size = actionCodes.size();
        String str3 = "";
        String strRelease = "";
        for (int i2 = 0; i2 < size; i2++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(((Number) CollectionsKt___CollectionsKt.elementAt(actionCodes, i2)).intValue());
            strRelease = StringBuilderCache.release(sb);
            if (i2 != actionCodes.size() - 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(',');
                strRelease = StringBuilderCache.release(sb2);
            }
        }
        try {
            CloudGameApi.LIZ.getClass();
            CloudGameApi cloudGameApiLIZ = CloudGameApi.Companion.LIZ();
            String strValueOf = String.valueOf(AppContextManager.INSTANCE.getAppId());
            String deviceId = DeviceRegisterManager.getDeviceId();
            if (deviceId != null) {
                str3 = deviceId;
            }
            cloudGameApiLIZ.getAction(strValueOf, str3, str2, str, strRelease, strLJIIIIZZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<BaseCloudGameResponse>() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.isActionFinished.1
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
                @Override // io.reactivex.Observer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onError(java.lang.Throwable r7) {
                    /*
                        r6 = this;
                        java.lang.String r0 = "p0"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        boolean r0 = r7 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                        r5 = 0
                        if (r0 == 0) goto L79
                        r1 = r7
                        com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r1
                        java.lang.Object r0 = r1.getRawResponse()
                        boolean r0 = r0 instanceof com.ss.android.ugc.aweme.base.api.BaseResponse
                        if (r0 == 0) goto L79
                        java.lang.Object r4 = r1.getRawResponse()
                        java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.BaseResponse"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
                        com.ss.android.ugc.aweme.base.api.BaseResponse r4 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r4
                        if (r4 == 0) goto L7a
                        int r3 = r4.error_code
                        java.lang.String r2 = r4.status_msg
                        if (r2 != 0) goto L2a
                    L28:
                        java.lang.String r2 = "网络错误"
                    L2a:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "isActionFinished，code="
                        r1.append(r0)
                        r1.append(r3)
                        java.lang.String r0 = " , message="
                        r1.append(r0)
                        r1.append(r2)
                        java.lang.String r0 = ", logid = "
                        r1.append(r0)
                        if (r4 == 0) goto L4b
                        com.ss.android.ugc.aweme.base.api.BaseResponse$ServerTimeExtra r0 = r4.extra
                        if (r0 == 0) goto L4b
                        java.lang.String r5 = r0.logid
                    L4b:
                        r1.append(r5)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "XGroundPlayerDependImpl"
                        com.ss.android.agilelogger.ALog.e(r0, r1, r7)
                        kotlin.jvm.functions.Function4<java.lang.Integer, java.lang.String, java.util.Set<java.lang.Integer>, java.util.Set<java.lang.Integer>, kotlin.Unit> r4 = r1
                        java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "failed, "
                        r1.append(r0)
                        r1.append(r2)
                        java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.util.Set r1 = kotlin.collections.SetsKt__SetsKt.emptySet()
                        java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.emptySet()
                        r4.invoke(r3, r2, r1, r0)
                        return
                    L79:
                        r4 = r5
                    L7a:
                        r3 = -1
                        goto L28
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.C2432881.onError(java.lang.Throwable):void");
                }

                @Override // io.reactivex.Observer
                public final void onNext(BaseCloudGameResponse baseCloudGameResponse) {
                    BaseCloudGameResponse response = baseCloudGameResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    int code = response.getCode();
                    JsonObject data = response.getData();
                    if (data == null) {
                        data = new JsonObject();
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("isActionFinished code=");
                    sb3.append(code);
                    sb3.append(" , data=");
                    sb3.append(data);
                    ALog.d("XGroundPlayerDependImpl", StringBuilderCache.release(sb3));
                    if (code == 0) {
                        JsonArray asJsonArray = data.getAsJsonArray("finished");
                        if (asJsonArray == null) {
                            asJsonArray = new JsonArray();
                        }
                        JsonArray asJsonArray2 = data.getAsJsonArray("unfinished");
                        if (asJsonArray2 == null) {
                            asJsonArray2 = new JsonArray();
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("isActionFinished finishedArray=");
                        sb4.append(asJsonArray);
                        sb4.append(", unFinishedArray=");
                        sb4.append(asJsonArray2);
                        ALog.d("XGroundPlayerDependImpl", StringBuilderCache.release(sb4));
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        Iterator<JsonElement> it = asJsonArray.iterator();
                        while (it.hasNext()) {
                            linkedHashSet.add(Integer.valueOf(it.next().getAsInt()));
                        }
                        Iterator<JsonElement> it2 = asJsonArray2.iterator();
                        while (it2.hasNext()) {
                            linkedHashSet2.add(Integer.valueOf(it2.next().getAsInt()));
                        }
                        function4.invoke(Integer.valueOf(code), "success", linkedHashSet, linkedHashSet2);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("isActionFinished 请求成功 ，finishedSet=");
                        sb5.append(linkedHashSet);
                        sb5.append(", unFinishedSet=");
                        sb5.append(linkedHashSet2);
                        ALog.d("XGroundPlayerDependImpl", StringBuilderCache.release(sb5));
                        return;
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("isActionFinished 请求失败，code=");
                    sb6.append(code);
                    ALog.e("XGroundPlayerDependImpl", StringBuilderCache.release(sb6));
                    Function4<Integer, String, Set<Integer>, Set<Integer>, Unit> function42 = function4;
                    Integer numValueOf = Integer.valueOf(code);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("请求失败，code=");
                    sb7.append(code);
                    function42.invoke(numValueOf, StringBuilderCache.release(sb7), SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet());
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.xg.pl.dep.xgr", "isactfin2", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("isActionFinished code=$-1, msg=");
            sb3.append(e.getMessage());
            ALog.e("XGroundPlayerDependImpl", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("failed, exception=");
            sb4.append(e.getMessage());
            function4.invoke(-1, StringBuilderCache.release(sb4), SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet());
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void publishHighlight(Activity activity, DependHighlightInfo dependHighlightInfo, HighlightCallback callback, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dependHighlightInfo, "dependHighlightInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        XGroundHighlightHelper.LIZ.LIZ(activity, dependHighlightInfo, callback, i);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void showNormalPush(final Activity activity, final String title, final String actionText, final Function0<Unit> clickCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(actionText, "actionText");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.showNormalPush.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                XGroundPlayerDependImpl xGroundPlayerDependImpl = XGroundPlayerDependImpl.this;
                Activity activity2 = activity;
                xGroundPlayerDependImpl.getClass();
                XGroundPlayerDependImpl.LJFF(activity2);
                Function2<Context, BreakPointUpdate, Integer> function2 = DuxPush.LJIIJJI;
                Activity activity3 = activity;
                String str = title;
                String actionText2 = actionText;
                Function0<Unit> function0 = clickCallback;
                C0X1P c0x1p = new C0X1P(activity3);
                C0X1P.LJFF(c0x1p, str);
                c0x1p.LJIIJJI = false;
                Intrinsics.checkNotNullParameter(actionText2, "actionText");
                c0x1p.LJI = actionText2;
                c0x1p.LJFF = 2;
                c0x1p.LIZLLL(new ALambdaS888S0100000_4(function0, (Function0<Unit>) 633));
                c0x1p.LJIIIZ = true;
                DuxPush duxPushLIZ = c0x1p.LIZ();
                duxPushLIZ.LIZIZ();
                Flowable.LJIL(duxPushLIZ).LJIIIIZZ(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).map(new XGroundPlayerDependImpl$sam$io_reactivex_functions_Function$0(AFLambdaS397S0000000_39.get$arr$(232))).LJJIIZI();
            }
        });
    }

    public static void LJI(DependCallBack dependCallBack, int i, SendAuth$Response sendAuth$Response, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = sendAuth$Response.authCode;
        if (str2 != null) {
            linkedHashMap.put("auth_code", str2);
        }
        String str3 = sendAuth$Response.grantedPermissions;
        if (str3 != null) {
            linkedHashMap.put("auth_granted", str3);
        }
        linkedHashMap.put("err_code", String.valueOf(sendAuth$Response.errorCode));
        String str4 = sendAuth$Response.errorMsg;
        if (str4 != null) {
            linkedHashMap.put("err_msg", str4);
        }
        linkedHashMap.put("auth_auto", str);
        DependCallBack.DefaultImpls.onResult$default(dependCallBack, i, null, linkedHashMap, 2, null);
    }

    public static void LJII(DependCallBack dependCallBack, int i, Integer num, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (num != null) {
            linkedHashMap.put("err_code", String.valueOf(num.intValue()));
        }
        if (str != null) {
            linkedHashMap.put("err_msg", str);
        }
        DependCallBack.DefaultImpls.onResult$default(dependCallBack, i, null, linkedHashMap, 2, null);
    }

    public static String LIZIZ(CloudGameInfo cloudGameInfo, String str, String str2, String str3) throws JSONException {
        String id = cloudGameInfo.getId();
        JSONObject jSONObjectLIZ = CloudGameInfo.LIZ(cloudGameInfo, str, 2);
        if (str2 != null) {
            jSONObjectLIZ.put("room_id", str2);
        }
        if (str3 != null) {
            jSONObjectLIZ.put("room_extra", str3);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", id);
        jSONObject.put(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ));
        Uri uriBuild = Uri.parse("sslocal://xground_player/play").buildUpon().appendQueryParameter("cloud_game_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).appendQueryParameter("game_reset", "false").appendQueryParameter("cloud_game_is_boe", String.valueOf(cloudGameInfo.isBoe())).build();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share uri:");
        sb.append(uriBuild);
        ALog.d("XGroundPlayerDependImpl", StringBuilderCache.release(sb));
        String string = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void doALog(String type, String tag, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if ("v".equals(type)) {
            ALog.v(tag, str);
            return;
        }
        if ("i".equals(type)) {
            ALog.i(tag, str);
            return;
        }
        if ("d".equals(type)) {
            ALog.d(tag, str);
            return;
        }
        if ("w".equals(type)) {
            ALog.w(tag, str);
            return;
        }
        if ("e".equals(type)) {
            ALog.e(tag, str);
        } else if ("et".equals(type)) {
            ALog.e(tag, str, th);
        } else {
            if (!"f".equals(type)) {
                return;
            }
            ALog.syncFlush();
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void downloadApk(Context context, String url, String title, final DependCallBack callBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        DownloadUtils downloadUtils = DownloadUtils.LIZ;
        AbsAppDownloadEventHandler absAppDownloadEventHandler = new AbsAppDownloadEventHandler() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.downloadApk.1
            @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
            public final void handleDownloadCancel(DownloadInfo downloadInfo) {
                super.handleDownloadCancel(downloadInfo);
                DependCallBack.DefaultImpls.onResult$default(callBack, -1, null, null, 6, null);
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
            public final void handleAppInstalled(Context context2, String str) {
                super.handleAppInstalled(context2, str);
                DependCallBack.DefaultImpls.onResult$default(callBack, 0, null, null, 6, null);
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventHandler, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
            public final void handleDownloadEvent(int i, int i2, String str, int i3, long j) {
                super.handleDownloadEvent(i, i2, str, i3, j);
                DependCallBack.DefaultImpls.onResult$default(callBack, -5, null, null, 6, null);
            }
        };
        downloadUtils.getClass();
        AbstractC19578111c0 abstractC19578111c0With = AppDownloadServiceDelegate.LJIIL().with(url);
        abstractC19578111c0With.LIZLLL = title;
        abstractC19578111c0With.LJJJI = absAppDownloadEventHandler;
        abstractC19578111c0With.LJIILL = "application/vnd.android.package-archive";
        abstractC19578111c0With.LJIILJJIL = true;
        abstractC19578111c0With.LJJ = true;
        abstractC19578111c0With.LJIJJ = true;
        abstractC19578111c0With.monitorScene("cloud_game");
        abstractC19578111c0With.setCacheLifeTimeMax(1209600L);
        abstractC19578111c0With.download(DownloadScene.APK);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void sendGameRoomInviteRequest(final String roomId, final String roomExtra, final CloudGameInfo cloudgameInfo, final DependCallBack callBack) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(roomExtra, "roomExtra");
        Intrinsics.checkNotNullParameter(cloudgameInfo, "cloudgameInfo");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.LIZ = "cloud_game_invite";
        builder.LJ = cloudgameInfo.getGameIconUrl();
        builder.LIZJ("game_name", cloudgameInfo.getGameName());
        builder.LIZJ("scheme", LIZIZ(cloudgameInfo, "invitation_card", roomId, roomExtra));
        builder.LIZJ("game_id", cloudgameInfo.getId());
        builder.LIZJ("room_id", roomId);
        IExternalContactSelectPanelService contactSelectPanelService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getContactSelectPanelService();
        Activity topActivity = ActivityStack.getTopActivity();
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(1, null);
        SharePackage sharePackage = new SharePackage(builder);
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.b = sharePackage;
        enterRelationParams.z = 3;
        enterRelationParams.L0 = 1;
        builderLIZ.setCallback(new Callback() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.sendGameRoomInviteRequest.1
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) throws JSONException {
                boolean z;
                Observable<InviteFriendResp> observableInviteFriend;
                RelationPanelData relationPanelData = (RelationPanelData) obj;
                if (relationPanelData.getShareStatus() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                callBack.onResult(relationPanelData.getShareStatus(), "", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_success", String.valueOf(z))));
                if (z) {
                    XGroundPlayerDependImpl xGroundPlayerDependImpl = this;
                    CloudGameInfo cloudGameInfo = cloudgameInfo;
                    String str = roomId;
                    String str2 = roomExtra;
                    xGroundPlayerDependImpl.getClass();
                    String strLIZIZ = XGroundPlayerDependImpl.LIZIZ(cloudGameInfo, "push_message", str, str2);
                    XGroundPlayerDependImpl xGroundPlayerDependImpl2 = this;
                    CloudGameInfo cloudGameInfo2 = cloudgameInfo;
                    String str3 = roomId;
                    String str4 = roomExtra;
                    xGroundPlayerDependImpl2.getClass();
                    String strLIZIZ2 = XGroundPlayerDependImpl.LIZIZ(cloudGameInfo2, "push_message", str3, str4);
                    ArrayList<String> stringArrayList = relationPanelData.getExtra().getStringArrayList("selected_users");
                    if (stringArrayList != null) {
                        XGroundPlayerDependImpl xGroundPlayerDependImpl3 = this;
                        String str5 = roomId;
                        CloudGameInfo cloudGameInfo3 = cloudgameInfo;
                        Iterator<String> it = stringArrayList.iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            Intrinsics.checkNotNull(next);
                            String id = cloudGameInfo3.getId();
                            xGroundPlayerDependImpl3.getClass();
                            HashMap map = new HashMap();
                            map.put("source", 3);
                            map.put("sec_uid", next);
                            map.put("open_url", strLIZIZ2);
                            map.put("open_url_inapp", strLIZIZ);
                            map.put("game_room_id", str5);
                            if (id != null && StringUtilsKt.isNonNullOrEmpty(id)) {
                                map.put("game_id", id);
                            }
                            map.put("game_invite_scene", "single_chat");
                            InterfaceC2251081Cwx familiarInviteService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getFamiliarInviteService();
                            if (familiarInviteService != null && (observableInviteFriend = familiarInviteService.inviteFriend(map)) != null) {
                                observableInviteFriend.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new XGroundPlayerDependImpl$sam$io_reactivex_functions_Consumer$0(AFLambdaS397S0000000_39.get$arr$(231)), new XGroundPlayerDependImpl$sam$io_reactivex_functions_Consumer$0((XGroundPlayerDependImpl$callingPush$1$2) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl$callingPush$1$2
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("inviteForCloudGame-sendCallingPushMethod, invite error:");
                                        sb.append(th);
                                        ALog.e("XGroundPlayerDependImpl", StringBuilderCache.release(sb));
                                        return Unit.INSTANCE;
                                    }
                                }));
                            } else {
                                ALog.e("XGroundPlayerDependImpl", "inviteForCloudGame-sendCallingPushMethod, but inviteFriend is null");
                            }
                        }
                    }
                }
            }
        });
        contactSelectPanelService.enterChooseContact(topActivity, builderLIZ.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void shareGame(Context context, String str, CloudGameInfo cloudGameInfo, final DependCallBack dependCallBack) throws JSONException {
        boolean z;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cloudGameInfo, "cloudGameInfo");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            str = LIZIZ(cloudGameInfo, "chat", null, null);
        }
        Integer num = 0;
        String gameName = cloudGameInfo.getGameName();
        String gameIconUrl = cloudGameInfo.getGameIconUrl();
        Integer num2 = 9700;
        Integer num3 = 1;
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.LIZ = "game_share_invite";
        builder.LJ = gameIconUrl;
        String str2 = "";
        builder.LIZJ("client_key", "");
        builder.LIZJ(Constants.PACKAGE_NAME, "");
        builder.LIZJ("app_name", "");
        builder.LIZJ("room_id", "0");
        if (str == null) {
            str = "";
        }
        builder.LIZJ("scheme", str);
        builder.LIZJ("game_station_scheme", "");
        if (gameName == null) {
            gameName = "";
        }
        builder.LIZJ("game_name", gameName);
        builder.LIZJ(MiPushMessage.KEY_TITLE, "");
        builder.LIZJ("detail", "云游戏-免下载");
        builder.LIZJ("link_id", "");
        if (num2 != null) {
            if (num2.intValue() == 9702) {
                str2 = "from_camp";
            } else if (num2.intValue() == 9701) {
                str2 = "from_game";
            }
        }
        builder.LIZJ("invite_type", str2);
        Bundle bundle = builder.LJIIJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        bundle.putInt("game_id", iIntValue);
        bundle.putBoolean("from_third_part", true);
        bundle.putInt("refresh_time_interval_type", 1);
        bundle.putBoolean("should_refresh_status", false);
        bundle.putBoolean("should_check_app_exists", false);
        bundle.putInt("scheme_domain", 1);
        bundle.putInt("scheme_type", 0);
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        bundle.putInt("aweme_type", iIntValue2);
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        bundle.putInt("room_status", iIntValue3);
        bundle.putBoolean("should_open_game_station", false);
        IMGameShareInviteSharePackage iMGameShareInviteSharePackage = new IMGameShareInviteSharePackage(builder);
        if (cloudGameInfo.isLandScape()) {
            i = 20;
        } else {
            i = 24;
        }
        IExternalContactSelectPanelService contactSelectPanelService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getContactSelectPanelService();
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(i, null);
        builderLIZ.setCallback(new Callback() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.shareGame.1
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                DependCallBack dependCallBack2;
                int i2;
                RelationPanelData relationPanelData = (RelationPanelData) obj;
                if (relationPanelData != null && (dependCallBack2 = dependCallBack) != null) {
                    if (relationPanelData.getShareStatus() == 1) {
                        i2 = 0;
                    } else {
                        i2 = -1;
                    }
                    DependCallBack.DefaultImpls.onResult$default(dependCallBack2, i2, null, null, 6, null);
                }
            }
        });
        EnterRelationParams enterRelationParams = builderLIZ.LIZ;
        enterRelationParams.b = iMGameShareInviteSharePackage;
        contactSelectPanelService.enterChooseContact(context, enterRelationParams);
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void playRewardedAdWithCallback(Context context, String str, String str2, JSONObject jSONObject, final DependCallBack callBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        RewardedAdSdkService.LIZ().loadAndShowRewardedVideoAd(context, str, str2, jSONObject, new RewardedVideoAdListener() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.playRewardedAdWithCallback.1
            @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
            public final void onSuccess() {
                XGroundPlayerDependImpl xGroundPlayerDependImpl = XGroundPlayerDependImpl.this;
                DependCallBack dependCallBack = callBack;
                xGroundPlayerDependImpl.getClass();
                XGroundPlayerDependImpl.LJII(dependCallBack, -5, null, null);
            }

            @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
            public final void onError(int i, String str3, JSONObject jSONObject2) {
                XGroundPlayerDependImpl xGroundPlayerDependImpl = XGroundPlayerDependImpl.this;
                DependCallBack dependCallBack = callBack;
                Integer numValueOf = Integer.valueOf(i);
                xGroundPlayerDependImpl.getClass();
                XGroundPlayerDependImpl.LJII(dependCallBack, -1, numValueOf, str3);
            }

            @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
            public final void onComplete(int i, int i2, int i3) {
                if (i >= i2) {
                    XGroundPlayerDependImpl xGroundPlayerDependImpl = XGroundPlayerDependImpl.this;
                    DependCallBack dependCallBack = callBack;
                    xGroundPlayerDependImpl.getClass();
                    XGroundPlayerDependImpl.LJII(dependCallBack, 0, null, null);
                    return;
                }
                XGroundPlayerDependImpl xGroundPlayerDependImpl2 = XGroundPlayerDependImpl.this;
                DependCallBack dependCallBack2 = callBack;
                xGroundPlayerDependImpl2.getClass();
                XGroundPlayerDependImpl.LJII(dependCallBack2, -2, null, null);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void realNameExchange(FragmentActivity fragmentActivity, String sourceFrom, boolean z, String clientKey, final DependCallBack dependCallBack) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(sourceFrom, "sourceFrom");
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Bundle bundle = new Bundle();
        bundle.putString("_bytedance_params_client_key", clientKey);
        OpenPlatformServiceImpl.LJJIII().LJIJI(fragmentActivity, new C0LJS(!z, clientKey, bundle, AuthJsbType.AUTH_NORMAL), new C0LIX() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.realNameExchange.1
            @Override // X.C0LIX
            public final void onResult(boolean z2, int i, String str, JSONObject jSONObject) {
                String strOptString;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String strOptString2 = null;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("authCode");
                } else {
                    strOptString = null;
                }
                linkedHashMap.put("auth_code", strOptString);
                if (jSONObject != null) {
                    strOptString2 = jSONObject.optString("grantedPermissions");
                }
                linkedHashMap.put("auth_granted", strOptString2);
                linkedHashMap.put("err_code", String.valueOf(i));
                linkedHashMap.put("err_msg", str);
                if (z2) {
                    DependCallBack dependCallBack2 = dependCallBack;
                    if (dependCallBack2 != null) {
                        dependCallBack2.onResult(0, str, linkedHashMap);
                        return;
                    }
                    return;
                }
                DependCallBack dependCallBack3 = dependCallBack;
                if (dependCallBack3 == null) {
                    return;
                }
                dependCallBack3.onResult(-1, str, linkedHashMap);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void openCJPayWithCallBack(Context context, Map<String, String> requestParams, Map<String, String> map, Map<String, String> map2, final DependCallBack callBack) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
        companion.setContext(context);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        companion.setAid(String.valueOf(appContextManager.getAppId()));
        companion.setDid(TeaAgent.getServerDeviceId());
        Map<String, String> map3 = map2;
        if (map2 == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("did", TeaAgent.getServerDeviceId());
            linkedHashMap.put("channel", appContextManager.getChannel());
            linkedHashMap.put("iid", DeviceRegisterManager.getInstallId());
            map3 = linkedHashMap;
        }
        companion.setRiskInfoParams(map3);
        if (LocalTest.get().enableBoe()) {
            i = 2;
        } else {
            i = 1;
        }
        companion.setServerType(i);
        companion.setGameNewStyle(true);
        companion.setGameNewCounterStyle(true);
        companion.setObserver(new TTCJPayObserver() { // from class: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.openCJPayWithCallBack.1
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onWebViewInit(WeakReference<WebView> weakReference) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onPayCallback(TTCJPayResult tTCJPayResult) {
                String strRelease;
                if (tTCJPayResult != null) {
                    DependCallBack dependCallBack = callBack;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("cj_code", String.valueOf(tTCJPayResult.getCode()));
                    Map<String, String> callBackInfo = tTCJPayResult.getCallBackInfo();
                    if (callBackInfo != null) {
                        linkedHashMap2.putAll(callBackInfo);
                    }
                    Companion companion2 = XGroundPlayerDependImpl.LIZ;
                    int code = tTCJPayResult.getCode();
                    companion2.getClass();
                    if (code != 0) {
                        switch (code) {
                            case 101:
                                strRelease = "支付进行中";
                                break;
                            case 102:
                                strRelease = "支付失败";
                                break;
                            case 103:
                                strRelease = "支付超时";
                                break;
                            case 104:
                                strRelease = "支付取消";
                                break;
                            case 105:
                                strRelease = "吊起收银台失败";
                                break;
                            default:
                                switch (code) {
                                    case 107:
                                        strRelease = "h5唤起失败";
                                        break;
                                    case 108:
                                        strRelease = "登录失效";
                                        break;
                                    case 109:
                                        strRelease = "网络错误";
                                        break;
                                    default:
                                        switch (code) {
                                            case 112:
                                                strRelease = "请求参数非法";
                                                break;
                                            case 113:
                                                strRelease = "余额不足";
                                                break;
                                            case 114:
                                                strRelease = "调用宿主app";
                                                break;
                                            default:
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("支付失败：");
                                                sb.append(code);
                                                strRelease = StringBuilderCache.release(sb);
                                                break;
                                        }
                                }
                        }
                    } else {
                        strRelease = "支付成功";
                    }
                    int code2 = tTCJPayResult.getCode();
                    if (code2 != 0) {
                        switch (code2) {
                            case 101:
                                dependCallBack.onResult(-5, strRelease, linkedHashMap2);
                                break;
                            case 102:
                                dependCallBack.onResult(-1, strRelease, linkedHashMap2);
                                break;
                            case 103:
                                dependCallBack.onResult(-6, strRelease, linkedHashMap2);
                                break;
                            case 104:
                                dependCallBack.onResult(-2, strRelease, linkedHashMap2);
                                break;
                            default:
                                dependCallBack.onResult(-3, strRelease, linkedHashMap2);
                                break;
                        }
                        return;
                    }
                    dependCallBack.onResult(0, strRelease, linkedHashMap2);
                    return;
                }
                DependCallBack.DefaultImpls.onResult$default(callBack, -4, "财经返回结果为空", null, 4, null);
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public void onEvent(String str, Map<String, String> map4) {
                if (StringUtilsKt.isNonNullOrEmpty(str)) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map4, "com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl", "com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl$openCJPayWithCallBack$1", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                }
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onMonitor(String str, int i2, JSONObject jSONObject) {
                if (str != null) {
                    TerminalMonitor.monitorStatusRate(str, i2, jSONObject);
                }
            }
        });
        companion.setRequestParams(requestParams);
        Map<String, String> map4 = map;
        if (map == null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("sessionid", C1280830jKI.LIZLLL());
            map4 = linkedHashMap2;
        }
        companion.setLoginToken(map4);
        companion.execute();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    public final void initLiveGameEnv(Context ctx, String gameId, String gameName, CompositeDisposable compositeDisposable, Function3<? super String, ? super Integer, ? super String, Unit> function3, Function2<? super String, ? super Function2<? super Boolean, ? super String, Unit>, Unit> function2) {
        IGameCpCloudGameService cloudGameService;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        IGameCPService gameCPService = GameCPManager.getGameCPService();
        if (gameCPService != null && (cloudGameService = gameCPService.getCloudGameService()) != null) {
            cloudGameService.initGameEnv(ctx, gameId, gameName, compositeDisposable, function3, function2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void checkRealNameAuthCode(java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, int r11, java.lang.String r12, java.lang.String r13, final kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.String, ? super com.google.gson.JsonObject, kotlin.Unit> r14) {
        /*
            r6 = this;
            java.lang.String r0 = "appID"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "deviceID"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "authCode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "actionCallback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            r0 = -1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            if (r1 != 0) goto L31
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L31
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 != 0) goto L31
            r0 = 1
            if (r10 == r0) goto L3b
            r0 = 2
            if (r10 == r0) goto L3b
        L31:
            com.google.gson.JsonObject r1 = new com.google.gson.JsonObject
            r1.<init>()
            java.lang.String r0 = "请求参数错误"
            r14.invoke(r5, r0, r1)
        L3b:
            com.google.gson.JsonObject r2 = new com.google.gson.JsonObject
            r2.<init>()
            java.lang.String r0 = "app_id"
            r2.addProperty(r0, r7)
            java.lang.String r0 = "device_id"
            r2.addProperty(r0, r8)
            java.lang.String r0 = "code"
            r2.addProperty(r0, r9)
            java.lang.String r1 = "auth_type"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r2.addProperty(r1, r0)
            java.lang.String r1 = "auth_source"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r2.addProperty(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            if (r0 != 0) goto L6c
            java.lang.String r0 = "package_name"
            r2.addProperty(r0, r12)
        L6c:
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            if (r0 != 0) goto L7e
            java.lang.String r0 = "sub_channel"
            r2.addProperty(r0, r13)
            if (r13 == 0) goto L7e
            java.lang.String r1 = LJIIIIZZ(r13)
            goto L80
        L7e:
            java.lang.String r1 = "0"
        L80:
            com.ss.android.ugc.aweme.plugin.xground.player.depend.CloudGameApi$Companion r0 = com.ss.android.ugc.aweme.plugin.xground.player.depend.CloudGameApi.LIZ     // Catch: java.lang.Exception -> La6
            r0.getClass()     // Catch: java.lang.Exception -> La6
            com.ss.android.ugc.aweme.plugin.xground.player.depend.CloudGameApi r0 = com.ss.android.ugc.aweme.plugin.xground.player.depend.CloudGameApi.Companion.LIZ()     // Catch: java.lang.Exception -> La6
            io.reactivex.Observable r1 = r0.postRealNameAuthCode(r2, r1)     // Catch: java.lang.Exception -> La6
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()     // Catch: java.lang.Exception -> La6
            io.reactivex.Observable r1 = r1.subscribeOn(r0)     // Catch: java.lang.Exception -> La6
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()     // Catch: java.lang.Exception -> La6
            io.reactivex.Observable r1 = r1.observeOn(r0)     // Catch: java.lang.Exception -> La6
            com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl$checkRealNameAuthCode$2 r0 = new com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl$checkRealNameAuthCode$2     // Catch: java.lang.Exception -> La6
            r0.<init>()     // Catch: java.lang.Exception -> La6
            r1.subscribe(r0)     // Catch: java.lang.Exception -> La6
            return
        La6:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.plu.xg.pl.dep.xgr"
            java.lang.String r2 = "chrea1naaut1cod"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = r4.getMessage()
            if (r1 != 0) goto Lba
            java.lang.String r1 = "解析请求结果异常"
        Lba:
            com.google.gson.JsonObject r0 = new com.google.gson.JsonObject
            r0.<init>()
            r14.invoke(r5, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.checkRealNameAuthCode(java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String, java.lang.String, kotlin.jvm.functions.Function3):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008a  */
    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void postTwoFactorRealNameData(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, int r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, final kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.String, ? super com.google.gson.JsonObject, kotlin.Unit> r15) {
        /*
            r6 = this;
            java.lang.String r0 = "appID"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "deviceID"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "identityName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "identityNumber"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "actionCallback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            r0 = -1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r1 != 0) goto L36
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto L36
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 != 0) goto L36
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 == 0) goto L40
        L36:
            com.google.gson.JsonObject r1 = new com.google.gson.JsonObject
            r1.<init>()
            java.lang.String r0 = "请求参数错误"
            r15.invoke(r2, r0, r1)
        L40:
            com.google.gson.JsonObject r3 = new com.google.gson.JsonObject
            r3.<init>()
            java.lang.String r0 = "app_id"
            r3.addProperty(r0, r7)
            java.lang.String r0 = "device_id"
            r3.addProperty(r0, r8)
            java.lang.String r0 = "identity_name"
            r3.addProperty(r0, r9)
            java.lang.String r0 = "identity_number"
            r3.addProperty(r0, r10)
            java.lang.String r1 = "auth_source"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r3.addProperty(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            if (r0 != 0) goto L6d
            java.lang.String r0 = "package_name"
            r3.addProperty(r0, r12)
        L6d:
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            if (r0 != 0) goto L8a
            java.lang.String r0 = "sub_channel"
            r3.addProperty(r0, r13)
            if (r13 == 0) goto L8a
            java.lang.String r1 = LJIIIIZZ(r13)
        L7e:
            boolean r0 = android.text.TextUtils.isEmpty(r14)
            if (r0 != 0) goto L8d
            java.lang.String r0 = "token"
            r3.addProperty(r0, r14)
            goto L8d
        L8a:
            java.lang.String r1 = "0"
            goto L7e
        L8d:
            com.ss.android.ugc.aweme.plugin.xground.player.depend.CloudGameApi$Companion r0 = com.ss.android.ugc.aweme.plugin.xground.player.depend.CloudGameApi.LIZ     // Catch: java.lang.Exception -> Lb3
            r0.getClass()     // Catch: java.lang.Exception -> Lb3
            com.ss.android.ugc.aweme.plugin.xground.player.depend.CloudGameApi r0 = com.ss.android.ugc.aweme.plugin.xground.player.depend.CloudGameApi.Companion.LIZ()     // Catch: java.lang.Exception -> Lb3
            io.reactivex.Observable r1 = r0.postRealNameData(r3, r1)     // Catch: java.lang.Exception -> Lb3
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()     // Catch: java.lang.Exception -> Lb3
            io.reactivex.Observable r1 = r1.subscribeOn(r0)     // Catch: java.lang.Exception -> Lb3
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()     // Catch: java.lang.Exception -> Lb3
            io.reactivex.Observable r1 = r1.observeOn(r0)     // Catch: java.lang.Exception -> Lb3
            com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl$internalPostTwoFactorRealNameData$1 r0 = new com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl$internalPostTwoFactorRealNameData$1     // Catch: java.lang.Exception -> Lb3
            r0.<init>()     // Catch: java.lang.Exception -> Lb3
            r1.subscribe(r0)     // Catch: java.lang.Exception -> Lb3
            return
        Lb3:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "1"
            java.lang.String r1 = "c.s.a.u.aw.plu.xg.pl.dep.xgr"
            java.lang.String r0 = "int1potwofac1rea1nad"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "internalPostTwoFactorRealNameData code=$-1, msg="
            r1.append(r0)
            java.lang.String r0 = r5.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "XGroundPlayerDependImpl"
            com.ss.android.agilelogger.ALog.e(r0, r1)
            java.lang.String r1 = r5.getMessage()
            if (r1 != 0) goto Le0
            java.lang.String r1 = "解析请求结果异常"
        Le0:
            com.google.gson.JsonObject r0 = new com.google.gson.JsonObject
            r0.<init>()
            r15.invoke(r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl.postTwoFactorRealNameData(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function3):void");
    }
}
