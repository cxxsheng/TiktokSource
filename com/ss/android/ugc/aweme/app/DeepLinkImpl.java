package com.ss.android.ugc.aweme.app;

import X.AbstractC1270940j4L;
import X.AbstractC1271100j4b;
import X.C01AS;
import X.C01QY;
import X.C02UV;
import X.C0VXU;
import X.C0WHO;
import X.C1070440dqx;
import X.C1155700g4T;
import X.C1157360g79;
import X.C1251010iYC;
import X.C1251120iYN;
import X.C1251150iYQ;
import X.C1252660iar;
import X.C1252820ib7;
import X.C1255840ifz;
import X.C1256620ihF;
import X.C1256670ihK;
import X.C1259350ile;
import X.C1270020j2r;
import X.C1270410j3U;
import X.C1270920j4J;
import X.C1271010j4S;
import X.C1271630j5S;
import X.C1271850j5o;
import X.C19868512hk;
import X.C1BKS;
import X.C1EAQ;
import X.C3276018t;
import X.C453900HkH;
import X.C454070HkY;
import X.C513801sb;
import X.C5634021l;
import X.InterfaceC1115660f1t;
import X.InterfaceC1145280fnf;
import X.InterfaceC1241420iIj;
import X.InterfaceC1251810iZU;
import X.InterfaceC1255830ify;
import X.InterfaceC1256750ihS;
import X.InterfaceC1553840qQd;
import X.InterfaceC964403j5;
import Y.ACallableS414S0100000_27;
import Y.AObjectS120S0000000_27;
import Y.AObjectS195S0200000_27;
import Y.AObjectS1S0410000_27;
import Y.AObjectS318S0100000_27;
import Y.AObjectS335S0200000_27;
import Y.AObjectS35S0000000_27;
import Y.ARunnableS155S0000000_27;
import Y.ARunnableS363S0100000_27;
import Y.ARunnableS83S0300000_27;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.TTNetInitMetrics;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.model.DeepLinkType;
import com.ss.android.agilelogger.ALog;
import com.ss.android.newmedia.message.SmartIntentUtil;
import com.ss.android.ugc.aweme.IMPushCatOptExp;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.app.DeepLinkImpl;
import com.ss.android.ugc.aweme.app.checker.DeeplinkLegalityCheckerProvider;
import com.ss.android.ugc.aweme.app.deprecated.services.PushParamsManager;
import com.ss.android.ugc.aweme.app.experiment.DeeplinkRefactorV4;
import com.ss.android.ugc.aweme.app.redirector.RedirectorProvider;
import com.ss.android.ugc.aweme.app.service.DefaultSearchLuckyImpl;
import com.ss.android.ugc.aweme.app.util.DeeplinkVendorHelper;
import com.ss.android.ugc.aweme.app.valuablelaunch.ValuableLaunchUploader;
import com.ss.android.ugc.aweme.campaign_impl.CampaignBaseServiceImpl;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$ToScene;
import com.ss.android.ugc.aweme.deeplink.ILinkManagerService;
import com.ss.android.ugc.aweme.deeplink.UGLibraQueryParamHandler;
import com.ss.android.ugc.aweme.deeplink.ab.DeeplinkHandlerActivityLaunchOptimizeExp;
import com.ss.android.ugc.aweme.deeplink.ab.link_proxy.UGLinkProxyManager;
import com.ss.android.ugc.aweme.feed.experiment.OpenPushFeedEncryptExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.dummy.ProxySchemaDummyServiceImpl;
import com.ss.android.ugc.aweme.im.DefaultPushType;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.marketing.impl.ECWidgetServiceImpl;
import com.ss.android.ugc.aweme.miniapp_api.MiniAppManager;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameManager;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelImpl;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.routemonitorapi.PresetRouteStage;
import com.ss.android.ugc.aweme.routemonitorapi.RouteResult;
import com.ss.android.ugc.aweme.search.api.back.ISearchBackService;
import com.ss.android.ugc.aweme.search.back.SearchBackServiceImpl;
import com.ss.android.ugc.aweme.service.RelationServiceImpl;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.zlink.DefaultLinkManagerImpl;
import com.ss.android.ugc.aweme.zlink.ZlinkUtils;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.settings.PushLegalityCheckExperiment;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class DeepLinkImpl {
    public static String fromOuterSchema = "";
    public C1270920j4J deeplinkEventComponent;
    public boolean justBuildIntentFlag;
    public Activity mActivity;
    public Context mAppContext;
    public Intent mIntent;
    public boolean mIsFromSelfApp;
    public C1251120iYN mLaunchInfo;
    public Intent mLauncherIntent;
    public InterfaceC1256750ihS mOnGetContextLancetIntentOut;
    public Uri mUri;
    public boolean useCommandV2Flag;
    public C1256670ihK launchDataBoat = new C1256670ihK();
    public boolean isFromSelf = false;
    public boolean mFromNotification = false;
    public boolean mIsFromShareReflow = false;
    public boolean isOpenAwemeDetail = false;
    public Intent mainIntent = null;
    public boolean mNoMatched = false;
    public String gdLabel = "";
    public String mPushBodyStr = "";
    public AbstractC1270940j4L mMatchedAdsCommand = new AbstractC1270940j4L() { // from class: X.0j4i
        @Override // X.AbstractC1270940j4L
        public final String name() {
            return "DefaultEmptyCommand";
        }
    };
    public boolean mIsAsyncHandleUri = false;
    public boolean mIsSmartRouterIntercepted = false;
    public boolean mIsCalledHandledUri = false;
    public boolean mIsSkipZlink = false;
    public boolean mIsFallback = false;
    public boolean mIsMiniAppDeepLink = false;
    public C1256620ihF mDeepLinkTrackTea = new C1256620ihF(this);
    public IMainService mMainServiceApi = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
    public IRouteMonitorApi mRouteMonitorApi = RouteMonitor.LJJJJLL();
    public String mTrackSessionId = "";
    public DeepLinkEnv$FromScene mFromScene = DeepLinkEnv$FromScene.DEFAULT_KNOWN;
    public DeepLinkEnv$ToScene mToScene = DeepLinkEnv$ToScene.DEFAULT_KNOWN;
    public boolean needAutoInvokeAfterDeeplink = true;
    public final C1271010j4S commandV2Handler = new C1271010j4S();
    public boolean mInvokeCallback = false;
    public int mActivityAnimType = 0;
    public boolean mHasCalledStartActivity = false;

    public static /* synthetic */ void lambda$getAppIntent$13() {
    }

    public static /* synthetic */ Intent lambda$getContextLancetIntentOut$15() {
        return null;
    }

    public void clear() {
        this.mNoMatched = false;
    }

    public Intent getIntent() {
        return this.mIntent;
    }

    public DeepLinkEnv$ToScene getToScene() {
        return this.mToScene;
    }

    public Context getContext() {
        Activity activity = this.mActivity;
        if (activity == null) {
            return this.mAppContext;
        }
        return activity;
    }

    public boolean isAppHot() {
        return AppMonitor.INSTANCE.isAppHot();
    }

    public boolean hasCalledStartActivity() {
        if (!this.mHasCalledStartActivity && !this.mRouteMonitorApi.LJIIJJI()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAppIntent$12() {
        this.mUri = Uri.parse(ProxySchemaDummyServiceImpl.LIZ().replaceSchema(this.mUri.toString()));
    }

    public Intent getContextLancetIntentOut() {
        if (this.mOnGetContextLancetIntentOut == null) {
            this.mOnGetContextLancetIntentOut = new InterfaceC1256750ihS() { // from class: X.0j4h
                @Override // X.InterfaceC1256750ihS
                public final Intent get() {
                    return DeepLinkImpl.lambda$getContextLancetIntentOut$15();
                }
            };
        }
        return this.mOnGetContextLancetIntentOut.get();
    }

    public void handleUriV2() {
        AbstractC1271100j4b abstractC1271100j4b = this.commandV2Handler.LIZIZ;
        if (abstractC1271100j4b != null) {
            abstractC1271100j4b.LJI(this.mPushBodyStr);
            this.commandV2Handler.LIZIZ.LIZLLL(this.mAppContext, this.mUri, this.mFromNotification);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$initMiniAppInDeeplink$10() throws JSONException {
        JSONObject adJson;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        try {
            adJson = MiniGameManager.inst().getAdJson();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.dee2", "lambda$initMiniAppInDeeplink$10", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
        if (MiniAppManager.inst().getAdJson() != null) {
            JSONObject adJson2 = MiniAppManager.inst().getAdJson();
            long jOptLong = adJson2.optLong("creative_id");
            String strOptString = adJson2.optString("log_extra");
            String strOptString2 = adJson2.optString("refer");
            if (!TextUtils.isEmpty(strOptString2)) {
                jSONObject2 = new JSONObject();
                jSONObject2.put("refer", strOptString2);
            } else {
                jSONObject2 = null;
            }
            MiniAppServiceProxy.inst().getService().logExcitingVideoAd(getContext(), "open_url_appback", jOptLong, strOptString, jSONObject2);
            MiniAppManager.inst().setAdJson(null);
            return null;
        }
        if (adJson != null) {
            long jOptLong2 = adJson.optLong("creative_id");
            String strOptString3 = adJson.optString("log_extra");
            String strOptString4 = adJson.optString("refer");
            if (!TextUtils.isEmpty(strOptString4)) {
                jSONObject = new JSONObject();
                jSONObject.put("refer", strOptString4);
            } else {
                jSONObject = null;
            }
            MiniGameServiceProxy.inst().getService().logExcitingVideoAd(getContext(), "open_url_appback", jOptLong2, strOptString3, jSONObject);
            MiniGameManager.inst().setAdJson(null);
            return null;
        }
        return null;
    }

    public void startAppActivity() {
        C1155700g4T.LIZ("startAppActivity start");
        Intent intent = getIntent();
        try {
            Context context = getContext();
            ISearchBackService iSearchBackServiceLIZJ = SearchBackServiceImpl.LIZJ();
            if (iSearchBackServiceLIZJ != null && context != null) {
                iSearchBackServiceLIZJ.parseUri(context, this.mUri);
            }
            if (!buildUrlsToIntents(intent)) {
                C1155700g4T.LIZ("intent inavailable");
                return;
            }
            this.mRouteMonitorApi.LJJJJI(this.mTrackSessionId, PresetRouteStage.DLI_RESOLVE_VENDOR_BACK, null);
            Uri uri = this.mUri;
            DeeplinkVendorHelper.LIZ(DeeplinkHandlerActivityLaunchOptimizeExp.LIZ(), context, this.mainIntent, uri);
            InterfaceC964403j5 interfaceC964403j5LIZIZ = CampaignBaseServiceImpl.LJFF().LIZIZ(this.mUri);
            if (interfaceC964403j5LIZIZ != null) {
                interfaceC964403j5LIZIZ.LJFF(this.mUri);
            }
            this.mRouteMonitorApi.LJJIFFI(this.mainIntent, this.mTrackSessionId);
            if (!this.justBuildIntentFlag) {
                this.mRouteMonitorApi.LJJJJI(this.mTrackSessionId, PresetRouteStage.DLI_START_ACTIVITY, null);
                startActivityWithOptions(this.mainIntent);
            }
            C1270020j2r.LIZ().LIZ = false;
            C1070440dqx.LIZ(getMonitorUrlMsg(this.mUri), "", null, true, this.mFromNotification);
            C1259350ile.LIZIZ(this.mUri, this.mFromNotification);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.dee2", "stappac", "java/lang/Exception", ProfileManager.VERSION);
            reportRouteMonitorResult(RouteResult.FAIL_EXCEPTION_STARTAPPACTIVITY);
            C1070440dqx.LIZ(getMonitorUrlMsg(this.mUri), e.getMessage(), null, false, this.mFromNotification);
            CrashlyticsWrapper.logException(e);
        }
    }

    private Intent getAppIntent() throws JSONException {
        Pair<Boolean, Intent> pairBuildIntentNormal;
        String queryParameter;
        boolean z;
        String str;
        C1155700g4T.LIZ("getAppIntent start");
        if (TextUtils.equals("shortlink", this.mUri.getHost())) {
            if (isAppHot()) {
                return null;
            }
            return HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(getContext());
        }
        if (!DeeplinkRefactorV4.LIZ()) {
            AwemePaasTargetUtilsKt.call(new AObjectS318S0100000_27(this, 0));
        }
        this.mRouteMonitorApi.LJJJJI(this.mTrackSessionId, PresetRouteStage.DLI_CHECK_SECURITY_RESULT, null);
        if (checkDeeplinkLegality((List) DeeplinkLegalityCheckerProvider.LIZIZ.getValue()) != null) {
            this.launchDataBoat.LIZ("default_homepage");
            return null;
        }
        C1155700g4T.LIZ("checkSchema allowed");
        this.mRouteMonitorApi.LJJIZ(this.mTrackSessionId);
        if (!DeeplinkRefactorV4.LIZ()) {
            String stringExtra = getIntent().getStringExtra("from_token");
            if (TextUtils.isEmpty(stringExtra)) {
                stringExtra = "";
            }
            Uri.Builder builderBuildUpon = this.mUri.buildUpon();
            builderBuildUpon.appendQueryParameter("from_token", stringExtra);
            boolean zEquals = TextUtils.equals(this.mUri.getQueryParameter("is_from_scan"), ProfileManager.VERSION);
            if (TextUtils.isEmpty(this.mUri.getQueryParameter("enter_method")) && zEquals) {
                builderBuildUpon.appendQueryParameter("enter_method", this.mUri.getQueryParameter("scan_from"));
            }
            if (TextUtils.isEmpty(this.mUri.getQueryParameter("enter_from"))) {
                if (TextUtils.equals("token", getIntent().getStringExtra("enter_from"))) {
                    builderBuildUpon.appendQueryParameter("enter_from", "token");
                } else {
                    if (this.mFromNotification) {
                        str = "push";
                    } else if (zEquals) {
                        str = "scan";
                    } else {
                        str = "deeplink";
                    }
                    builderBuildUpon.appendQueryParameter("enter_from", str);
                }
            }
            builderBuildUpon.appendQueryParameter("hybrid_secure_from", "deepLinkImpl");
            this.mUri = builderBuildUpon.build();
        }
        this.mUri.getQueryParameter("gd_label");
        RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).recommendService().LJFF();
        if (this.useCommandV2Flag) {
            pairBuildIntentNormal = buildIntentByCommandV2(this.mUri);
        } else {
            pairBuildIntentNormal = buildIntentNormal(this.mUri);
        }
        HashMap map = new HashMap();
        boolean zBooleanValue = ((Boolean) pairBuildIntentNormal.first).booleanValue();
        Intent intent = (Intent) pairBuildIntentNormal.second;
        if (C01QY.LIZ().LIZIZ()) {
            map.put("matched", String.valueOf(zBooleanValue));
            if (intent == null) {
                z = true;
            } else {
                z = false;
            }
            map.put("intent_is_null", String.valueOf(z));
            map.put(MiPushCommandMessage.KEY_COMMAND, this.mMatchedAdsCommand.name());
            map.put("useCommandV2Flag", String.valueOf(this.useCommandV2Flag));
            map.put("mIsSmartRouterIntercepted", String.valueOf(this.mIsSmartRouterIntercepted));
        }
        this.mRouteMonitorApi.LJJJJI(this.mTrackSessionId, PresetRouteStage.DLI_BUILD_ADSCOMMANDS, map);
        this.mRouteMonitorApi.LJIILL(this.mTrackSessionId, MiPushCommandMessage.KEY_COMMAND, this.mMatchedAdsCommand.name());
        if (intent != null && !isAppHot() && !intent.hasExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB")) {
            String queryParameter2 = this.mUri.getQueryParameter("tab_index");
            String strLIZIZ = C1271850j5o.LIZIZ(queryParameter2);
            if ("aweme".equals(this.mUri.getHost()) && "click_push_newvideo".equals(this.mUri.getQueryParameter("gd_label")) && TextUtils.equals(strLIZIZ, "FOLLOW")) {
                if (!TextUtils.isEmpty(strLIZIZ)) {
                    intent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", strLIZIZ);
                    intent.putExtra("route_cid", "DeepLinkImpl_getAppIntent_tabIndex_follow");
                }
            } else if (!TextUtils.isEmpty(strLIZIZ)) {
                intent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", strLIZIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DeepLinkImpl_getAppIntent_tabIndex_");
                sb.append(queryParameter2);
                intent.putExtra("route_cid", StringBuilderCache.release(sb));
            }
            intent.putExtra("is_from_push", true);
        }
        if (intent != null) {
            String queryParameter3 = this.mUri.getQueryParameter("backurl");
            if (!TextUtils.isEmpty(queryParameter3)) {
                intent.putExtra("backurl", queryParameter3);
            }
        }
        if (intent != null && ((Boolean) OpenPushFeedEncryptExp.LIZ.getValue()).booleanValue()) {
            String queryParameter4 = this.mUri.getQueryParameter("push_ids");
            if (!TextUtils.isEmpty(queryParameter4)) {
                intent.putExtra("push_ids", queryParameter4);
            }
        }
        C1270020j2r.LIZ().LIZ = false;
        Uri uri = this.mUri;
        if (uri != null && intent != null && (queryParameter = uri.getQueryParameter("trigger_by")) != null) {
            intent.putExtra("trigger_by", queryParameter);
        }
        if (intent != null && this.mUri.getQueryParameter("gd_label") != null && this.mUri.getQueryParameter("gd_label").startsWith("click_wap")) {
            intent.putExtra("ads_app_activity_by_wap_click", true);
        }
        if (!zBooleanValue) {
            this.mNoMatched = true;
            this.launchDataBoat.LIZ("default_homepage");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("open_url", this.mUri.toString());
                C1271630j5S.monitorCommonLog("service_monitor", "no_matched_deep_link", jSONObject);
                return intent;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.dee2", "gappint2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return intent;
    }

    public void setInvokeCallback(boolean z) {
        this.mInvokeCallback = z;
    }

    public void setOnGetContextLancetIntentOut(InterfaceC1256750ihS interfaceC1256750ihS) {
        this.mOnGetContextLancetIntentOut = interfaceC1256750ihS;
    }

    private String getMonitorUrlMsg(Uri uri) {
        if (uri != null) {
            return uri.toString();
        }
        return "";
    }

    private void startActivityByContext(Intent intent) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
        this.mHasCalledStartActivity = true;
    }

    public void setLauncherIntent(Intent intent) {
        if (this.mLauncherIntent == null && intent != null) {
            this.mLauncherIntent = new Intent(intent);
        }
    }

    private void checkMuteLaunch(Uri uri) {
        if (uri != null && !TextUtils.isEmpty(uri.toString()) && uri.getBooleanQueryParameter("is_mute_launch", false)) {
            MuteModeServiceImpl.LJJ().LJIILJJIL();
        }
    }

    private String getFromUserIdByParamsUrl(String str) {
        Uri uri = Uri.parse(URLDecoder.decode(str));
        if (uri.getQueryParameter("user_id") == null) {
            return "";
        }
        return uri.getQueryParameter("user_id");
    }

    private void handleHubbleZlink(Uri uri) {
        ILinkManagerService iLinkManagerServiceLIZ = DefaultLinkManagerImpl.LIZ();
        iLinkManagerServiceLIZ.newBieGuideParamByZLink(uri);
        iLinkManagerServiceLIZ.refreshParamByZLink(uri);
        iLinkManagerServiceLIZ.initCrossDiversionManager(uri);
        iLinkManagerServiceLIZ.notifyZlinkParamRefresh(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CallResult lambda$getAppIntent$14(CallScope callScope) {
        callScope.on(2, new ARunnableS363S0100000_27(this, 30));
        return callScope.onDefault(new ARunnableS155S0000000_27(9));
    }

    public static /* synthetic */ CallResult lambda$handleLuckyDeeplink$6(CallScope callScope) {
        callScope.on(1, new AObjectS35S0000000_27(1));
        return callScope.onDefault(new AObjectS35S0000000_27(2));
    }

    private void peekRouteOutCertInfoFromDeeplink(Uri uri) {
        IInterceptor iInterceptorLIZLLL = this.mRouteMonitorApi.LIZLLL();
        if (iInterceptorLIZLLL != null) {
            RouteIntent.Builder builder = new RouteIntent.Builder();
            builder.withUrl(uri.toString());
            iInterceptorLIZLLL.matchInterceptRules(builder.build());
        }
    }

    private void reportRouteMonitorResult(RouteResult routeResult) {
        if (routeResult == null) {
            return;
        }
        RouteMonitorManager routeMonitorManager = RouteMonitorManager.LJIIJJI;
        String str = this.mTrackSessionId;
        routeMonitorManager.getClass();
        C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(str);
        if (c1252820ib7LIZJ != null && !c1252820ib7LIZJ.LJIILJJIL) {
            this.mRouteMonitorApi.LJJIIJZLJL(this.mTrackSessionId, routeResult, routeResult.name());
        }
    }

    public C1251120iYN getLaunchInfo(Activity activity) {
        if (activity == null) {
            return null;
        }
        C1252820ib7 c1252820ib7LJII = RouteMonitorManager.LJIIJJI.LJII(activity);
        if (c1252820ib7LJII != null) {
            return c1252820ib7LJII.LJJIFFI;
        }
        C1251120iYN c1251120iYNLIZ = C1251010iYC.LIZ(activity, null);
        c1251120iYNLIZ.LIZJ = C1251150iYQ.LIZJ;
        return c1251120iYNLIZ;
    }

    private void handleLuckyDeeplink(Intent intent) {
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS120S0000000_27(0))).booleanValue() || intent == null) {
            return;
        }
        Uri data = intent.getData();
        if (data != null && AppContextManager.INSTANCE.isDouyinLite()) {
            LuckyDogSDK.tryPauseDialogQueue(data.toString(), "DeepLinkImplhandleLuckyDeeplink");
        }
        handleLuckyDeepLink(intent.getData(), DeepLinkType.TYPE_RECEIVE);
    }

    private void initMiniAppInDeeplink(Uri uri) {
        if (uri != null && !TextUtils.isEmpty(uri.toString())) {
            boolean zStartsWith = uri.toString().startsWith(InterfaceC1553840qQd.LIZIZ);
            if (zStartsWith) {
                Task.call(new ACallableS414S0100000_27(this, 6), Task.BACKGROUND_EXECUTOR);
            }
            this.mIsMiniAppDeepLink = zStartsWith;
        }
    }

    private boolean canBackupToSmartRouter(Uri uri) {
        String[] strArr = new String[0];
        try {
            strArr = (String[]) SettingsManager.getInstance().getValueSafely("deeplink_black_list_for_router", String[].class, C3276018t.LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.ex.dee20", "gdee1blaliforou1set", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (strArr == null) {
            return true;
        }
        if (uri == null) {
            return false;
        }
        String host = uri.getHost();
        String path = uri.getPath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(host);
        if (TextUtils.isEmpty(path)) {
            path = "";
        }
        sb.append(path);
        String strRelease = StringBuilderCache.release(sb);
        for (String str : strArr) {
            if (strRelease.startsWith(str)) {
                return false;
            }
        }
        return true;
    }

    private InterfaceC1241420iIj checkDeeplinkLegality(List<InterfaceC1241420iIj> list) throws NumberFormatException {
        String string;
        for (InterfaceC1241420iIj interfaceC1241420iIj : list) {
            Context context = getContext();
            Intent intent = this.mIntent;
            Uri data = this.mUri;
            if (data == null) {
                data = intent.getData();
            }
            RouteResult routeResultLIZIZ = interfaceC1241420iIj.LIZIZ(context, intent, data, this.mFromNotification, this.mFromScene, this.mIsFromSelfApp, this.mDeepLinkTrackTea);
            if (routeResultLIZIZ != RouteResult.SUCCESS) {
                reportRouteMonitorResult(routeResultLIZIZ);
                if (this.mInvokeCallback) {
                    onDeeplinkResultFailed(routeResultLIZIZ);
                }
                this.mNoMatched = true;
                String string2 = routeResultLIZIZ.toString();
                if (this.mIntent.getData() != null) {
                    string = this.mIntent.getData().toString();
                } else {
                    string = "";
                }
                C513801sb.LIZ("checkDeeplinkLegality", string2, string);
                return interfaceC1241420iIj;
            }
        }
        return null;
    }

    private void insertEventExtra(Intent intent) {
        if (intent == null) {
            return;
        }
        if (intent.getStringExtra("share_url_user_id") != null) {
            C1256670ihK c1256670ihK = this.launchDataBoat;
            String stringExtra = intent.getStringExtra("share_url_user_id");
            c1256670ihK.getClass();
            Intrinsics.checkNotNullParameter(stringExtra, "<set-?>");
            c1256670ihK.LJFF = stringExtra;
        } else if (intent.getStringExtra("share_sec_url_user_id") != null) {
            C1256670ihK c1256670ihK2 = this.launchDataBoat;
            String stringExtra2 = intent.getStringExtra("share_sec_url_user_id");
            c1256670ihK2.getClass();
            Intrinsics.checkNotNullParameter(stringExtra2, "<set-?>");
            c1256670ihK2.LJFF = stringExtra2;
        }
        if (intent.getStringExtra("share_url_link_id") != null) {
            C1256670ihK c1256670ihK3 = this.launchDataBoat;
            String stringExtra3 = intent.getStringExtra("share_url_link_id");
            c1256670ihK3.getClass();
            Intrinsics.checkNotNullParameter(stringExtra3, "<set-?>");
            c1256670ihK3.LJI = stringExtra3;
        }
    }

    private void onDeeplinkResultFailed(RouteResult routeResult) throws NumberFormatException {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDeeplinkResultFailed=");
        if (routeResult != null) {
            numValueOf = Integer.valueOf(routeResult.errorCode);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        CrashlyticsWrapper.log(6, "DeepLinkImpl", StringBuilderCache.release(sb));
        Activity activity = this.mActivity;
        if (activity != null) {
            if (routeResult == RouteResult.FAIL_PARSEURI) {
                if (!activity.isFinishing()) {
                    this.mActivity.finish();
                }
            } else if (routeResult == RouteResult.FAIL_PRIVACYPOLICYNOTAGREED) {
                C1BKS.b.LIZ(activity);
            }
        }
        C1256670ihK c1256670ihK = this.launchDataBoat;
        String strLJIIIZ = RouteMonitorManager.LJIIJJI.LJIIIZ(this.mIntent);
        c1256670ihK.getClass();
        Intrinsics.checkNotNullParameter(strLJIIIZ, "<set-?>");
        c1256670ihK.LJIIJ = strLJIIIZ;
        sendLaunchLog(routeResult);
    }

    private void startActivityWithOptions(Intent intent) {
        C1EAQ c1eaqLIZIZ;
        boolean zEquals = TextUtils.equals(intent.getComponent().getClassName(), "com.ss.android.ugc.aweme.detail.ui.DetailActivity");
        this.isOpenAwemeDetail = zEquals;
        if (zEquals) {
            this.mToScene = DeepLinkEnv$ToScene.AWEME_DETAIL;
        }
        Bundle bundle = null;
        if (zEquals && (c1eaqLIZIZ = ActivityOptionsCompat.LIZIZ(this.mMainServiceApi.R_anim_legacy_slide_right_to_left_quick(), this.mMainServiceApi.R_anim_legacy_slide_right_to_left_quick(), getContext())) != null) {
            bundle = c1eaqLIZIZ.toBundle();
        }
        if (C01AS.LIZ) {
            ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DeepLinkImpl startActivity, intent:");
            sb.append(intent);
            iLoginServiceLoginService.LJJI(StringBuilderCache.release(sb));
        }
        if (intent.getBooleanExtra("need_post", false)) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "DeepLinkImpl_startActivityWithOptions");
            transmitHandler.post(new ARunnableS83S0300000_27(this, intent, bundle, 1));
            return;
        }
        lambda$startActivityWithOptions$11(intent, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0097 A[PHI: r1
      0x0097: PHI (r1v2 android.content.Intent) = (r1v1 android.content.Intent), (r1v5 android.content.Intent) binds: [B:12:0x0043, B:17:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.util.Pair<java.lang.Boolean, android.content.Intent> buildIntentByCommandV2(android.net.Uri r13) {
        /*
            r12 = this;
            X.0j4S r4 = r12.commandV2Handler
            android.content.Context r5 = r12.mAppContext
            android.content.Intent r6 = r12.mIntent
            X.0ihK r2 = r12.launchDataBoat
            r4.getClass()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "deeplinkIntent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "uri"
            r7 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "launchDataBoat"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r8 = r7.getHost()
            java.lang.String r3 = ""
            if (r8 != 0) goto L29
            r8 = r3
        L29:
            java.lang.String r9 = r7.getPath()
            if (r9 != 0) goto L30
            r9 = r3
        L30:
            java.lang.String r0 = "from_token"
            java.lang.String r10 = r6.getStringExtra(r0)
            if (r10 != 0) goto L39
            r10 = r3
        L39:
            java.lang.String r1 = "from_notification"
            r0 = 0
            boolean r11 = com.ss.android.newmedia.message.SmartIntentUtil.getBooleanExtra(r6, r1, r0)
            X.0j4b r4 = r4.LIZIZ
            r1 = 0
            if (r4 == 0) goto L97
            com.bytedance.ies.security.ISecurityService r0 = com.bytedance.ies.security.SecurityServiceImpl.LJIIIIZZ()
            r0.LIZLLL()
            X.0i9z r0 = X.C1236000i9z.LIZ
            r0.LJ(r5, r6, r1)
            java.lang.String r0 = r4.LIZIZ(r7)
            r2.LIZ(r0)
            java.lang.String r1 = "push_body"
            boolean r0 = r6.hasExtra(r1)
            if (r0 == 0) goto L67
            java.lang.String r0 = r6.getStringExtra(r1)
            r4.LJI(r0)
        L67:
            android.content.Intent r1 = r4.LIZ(r5, r6, r7, r8, r9, r10, r11)
            if (r1 == 0) goto L97
            X.0ihF r0 = r12.mDeepLinkTrackTea
            r0.LJFF(r7)
            X.0ihK r0 = r12.launchDataBoat
            java.lang.String r0 = r0.LIZJ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L8b
            X.0ihK r2 = r12.launchDataBoat
            java.lang.String r0 = r7.getHost()
            if (r0 == 0) goto L88
            java.lang.String r3 = r7.getHost()
        L88:
            r2.LIZ(r3)
        L8b:
            android.util.Pair r2 = new android.util.Pair
            boolean r0 = r12.mIsCalledHandledUri
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2.<init>(r0, r1)
            return r2
        L97:
            X.0j4S r0 = r12.commandV2Handler
            X.0j4b r0 = r0.LIZIZ
            if (r0 == 0) goto L8b
            boolean r0 = r0.LJ()
            if (r0 == 0) goto L8b
            r0 = 1
            r12.mIsCalledHandledUri = r0
            goto L8b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.DeepLinkImpl.buildIntentByCommandV2(android.net.Uri):android.util.Pair");
    }

    private boolean buildUrlsToIntents(Intent intent) {
        String stringExtra;
        C1155700g4T.LIZ("buildUrlsToIntents start");
        String string = "";
        if (intent == null) {
            stringExtra = "";
        } else {
            stringExtra = intent.getStringExtra("rule_id");
        }
        if (this.mainIntent == null && !this.mIsSkipZlink) {
            this.mainIntent = getAppIntent();
        }
        Intent intent2 = this.mainIntent;
        if (intent2 == null) {
            Uri uri = this.mUri;
            if (uri != null) {
                string = uri.toString();
            }
            C1070440dqx.LIZ(string, "abs intent == null", null, false, this.mFromNotification);
            if (!isAppHot() && ((this.mNoMatched || this.mIsAsyncHandleUri) && !this.mIsFallback && !this.mIsSmartRouterIntercepted && !this.justBuildIntentFlag)) {
                Intent mainActivityIntent = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(getContext());
                this.mainIntent = mainActivityIntent;
                mainActivityIntent.putExtra("uri_string", this.mUri.toString());
                if (this.mIsAsyncHandleUri) {
                    this.mainIntent.putExtra("ignore_deeplink_end", ProfileManager.VERSION);
                }
                Intent intent3 = this.mainIntent;
                Context context = getContext();
                Intrinsics.checkNotNullParameter(intent3, "<this>");
                IPushParamsManager iPushParamsManagerLJI = PushParamsManager.LJI();
                Intrinsics.checkNotNullExpressionValue(iPushParamsManagerLJI, "getService(...)");
                iPushParamsManagerLJI.LIZLLL(context, intent3);
                lambda$startActivityWithOptions$11(this.mainIntent, null);
                this.mRouteMonitorApi.LJIILL(this.mTrackSessionId, "open_default_main", ProfileManager.VERSION);
            }
            C1155700g4T.LIZ("mainIntent == null");
            return false;
        }
        intent2.putExtra("uri_string", this.mUri.toString());
        this.mainIntent.putExtra("from_notification", this.mFromNotification);
        this.mainIntent.putExtra("repeat_from_notification", this.mFromNotification);
        this.mainIntent.putExtra("rule_id", stringExtra);
        if (!this.isFromSelf) {
            this.mainIntent.addFlags(268435456);
        }
        Intent intent4 = this.mainIntent;
        Context context2 = getContext();
        Intrinsics.checkNotNullParameter(intent4, "<this>");
        IPushParamsManager iPushParamsManagerLJI2 = PushParamsManager.LJI();
        Intrinsics.checkNotNullExpressionValue(iPushParamsManagerLJI2, "getService(...)");
        iPushParamsManagerLJI2.LIZLLL(context2, intent4);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0121  */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v13, types: [long] */
    /* JADX WARN: Type inference failed for: r4v16, types: [long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void sendLaunchLog(com.ss.android.ugc.aweme.routemonitorapi.RouteResult r20) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.DeepLinkImpl.sendLaunchLog(com.ss.android.ugc.aweme.routemonitorapi.RouteResult):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x03c4 A[PHI: r4 r5
      0x03c4: PHI (r4v5 boolean) = (r4v3 boolean), (r4v0 boolean), (r4v0 boolean), (r4v6 boolean) binds: [B:35:0x0451, B:41:0x04b0, B:47:0x0506, B:17:0x039b] A[DONT_GENERATE, DONT_INLINE]
      0x03c4: PHI (r5v10 android.content.Intent) = 
      (r5v4 android.content.Intent)
      (r5v6 android.content.Intent)
      (r5v8 android.content.Intent)
      (r5v12 android.content.Intent)
     binds: [B:35:0x0451, B:41:0x04b0, B:47:0x0506, B:17:0x039b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x04b2  */
    /* JADX WARN: Type inference failed for: r0v158, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.util.Pair<java.lang.Boolean, android.content.Intent> buildIntentNormal(android.net.Uri r15) {
        /*
            Method dump skipped, instructions count: 1318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.DeepLinkImpl.buildIntentNormal(android.net.Uri):android.util.Pair");
    }

    public static /* synthetic */ Boolean lambda$handleLuckyDeepLink$8(Uri uri, DeepLinkType deepLinkType) {
        boolean z;
        if (uri != null && deepLinkType != null) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: startActivityByActivityCompat, reason: merged with bridge method [inline-methods] */
    public void lambda$startActivityWithOptions$11(Intent intent, Bundle bundle) {
        ContextCompat.startActivity(getContext(), intent, bundle);
        this.mHasCalledStartActivity = true;
    }

    private void addRouteMonitorParams(String str, Intent intent) {
        Uri data = intent.getData();
        if (data != null && !TextUtils.isEmpty(data.toString()) && !data.isOpaque() && !TextUtils.isEmpty(str)) {
            RouteMonitorManager.LJIIJJI.getClass();
            C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(str);
            String queryParameter = data.getQueryParameter("item_type");
            if (queryParameter == null) {
                queryParameter = "";
            }
            if (c1252820ib7LIZJ != null) {
                c1252820ib7LIZJ.LJIJI.get("item_type");
                c1252820ib7LIZJ.LJIJI.put("item_type", queryParameter);
            }
        }
    }

    private void handleLuckyDeepLink(Uri uri, DeepLinkType deepLinkType) {
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS195S0200000_27(uri, deepLinkType, 0))).booleanValue()) {
            return;
        }
        String scheme = uri.getScheme();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(AppContextManager.INSTANCE.getAppId());
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease.equals(scheme) && C1157360g79.LIZ().isLuckySchema(uri.toString(), strRelease)) {
            ALog.i("DeepLinkImpl", "handleLuckyDeeplink() isLuckySchema, 注入全链路埋点");
            C1157360g79.onLuckyDeepLinkEvent(uri.toString(), deepLinkType);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x004e, code lost:
    
        r1 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[Catch: Exception -> 0x0045, TryCatch #1 {Exception -> 0x0045, blocks: (B:14:0x003c, B:16:0x0040, B:9:0x001f, B:11:0x0025, B:13:0x0033), top: B:37:0x001f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void recordBtmInfo(android.content.Intent r10, boolean r11) {
        /*
            r9 = this;
            android.content.Intent r1 = r9.getIntent()
            if (r1 == 0) goto L1d
            java.lang.String r0 = "from_token"
            java.lang.String r0 = r1.getStringExtra(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r7 = r0 ^ 1
        L12:
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "recbtmi"
            java.lang.String r3 = "c.s.a.u.aw.ap.dee2"
            if (r10 == 0) goto L3c
            goto L1f
        L1d:
            r7 = 0
            goto L12
        L1f:
            android.net.Uri r0 = r10.getData()     // Catch: java.lang.Exception -> L45
            if (r0 == 0) goto L3c
            android.net.Uri r0 = r10.getData()     // Catch: java.lang.Exception -> L45
            java.lang.String r0 = r0.getScheme()     // Catch: java.lang.Exception -> L45
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L45
            if (r0 != 0) goto L3c
            android.net.Uri r0 = r10.getData()     // Catch: java.lang.Exception -> L45
            java.lang.String r1 = r0.getScheme()     // Catch: java.lang.Exception -> L45
            goto L4e
        L3c:
            android.net.Uri r0 = r9.mUri     // Catch: java.lang.Exception -> L45
            if (r0 == 0) goto L4c
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Exception -> L45
            goto L4e
        L45:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L4c:
            java.lang.String r1 = ""
        L4e:
            com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker r0 = com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker.LIZJ
            r0.getClass()
            X.14S2 r0 = com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker.LIZ()
            java.lang.String r8 = r0.extractRealUrl(r1)
            com.bytedance.android.btm.api.BtmSDK r0 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            boolean r0 = r0.enableExternalEvokeAbility(r8)
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene r1 = r9.mFromScene
            boolean r0 = r9.mFromNotification
            java.lang.String r2 = X.C1280330jJU.LIZ(r1, r11, r0, r7, r8)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L8a
            android.net.Uri r0 = r9.mUri     // Catch: java.lang.Exception -> L85
            android.net.Uri$Builder r1 = r0.buildUpon()     // Catch: java.lang.Exception -> L85
            java.lang.String r0 = "source_btm_token"
            r1.appendQueryParameter(r0, r2)     // Catch: java.lang.Exception -> L85
            android.net.Uri r0 = r1.build()     // Catch: java.lang.Exception -> L85
            if (r0 == 0) goto L89
            r9.mUri = r0
            return
        L85:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        L89:
            return
        L8a:
            com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene r1 = r9.mFromScene
            boolean r0 = r9.mFromNotification
            X.C1280330jJU.LIZIZ(r1, r11, r0, r7, r8)
            return
        L92:
            com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene r1 = r9.mFromScene
            boolean r0 = r9.mFromNotification
            X.C1280330jJU.LIZIZ(r1, r11, r0, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.DeepLinkImpl.recordBtmInfo(android.content.Intent, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0299  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void afterDeeplink(android.content.Intent r25, android.net.Uri r26) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 699
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.DeepLinkImpl.afterDeeplink(android.content.Intent, android.net.Uri):void");
    }

    public static /* synthetic */ CallResult lambda$handleLuckyDeepLink$9(Uri uri, DeepLinkType deepLinkType, CallScope callScope) {
        callScope.on(1, new AObjectS35S0000000_27(3));
        return callScope.onDefault(new AObjectS335S0200000_27(uri, deepLinkType, 0));
    }

    public Pair<Intent, Boolean> buildIntentWithCommandV2(Context context, Intent intent, DeepLinkEnv$FromScene deepLinkEnv$FromScene, boolean z) throws JSONException, NumberFormatException {
        this.justBuildIntentFlag = true;
        this.useCommandV2Flag = true;
        this.needAutoInvokeAfterDeeplink = false;
        deeplink(context, intent, deepLinkEnv$FromScene, z);
        return new Pair<>(this.mainIntent, Boolean.valueOf(this.mIsCalledHandledUri));
    }

    public String matchCommandV2(Context context, Intent deeplinkIntent, Uri uri, List<String> useCommandV2NameList) {
        Uri uri2 = uri;
        C1271010j4S c1271010j4S = this.commandV2Handler;
        c1271010j4S.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
        Intrinsics.checkNotNullParameter(useCommandV2NameList, "useCommandV2NameList");
        Uri data = deeplinkIntent.getData();
        if (data == null) {
            if (uri2 != null) {
            }
            return null;
        }
        uri2 = data;
        String scheme = uri2.getScheme();
        String str = "";
        if (scheme == null) {
            scheme = "";
        }
        String host = uri2.getHost();
        if (host == null) {
            host = "";
        }
        String path = uri2.getPath();
        if (path != null) {
            str = path;
        }
        List<AbstractC1271100j4b> list = c1271010j4S.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (useCommandV2NameList.contains(((AbstractC1271100j4b) obj).LIZJ())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC1271100j4b abstractC1271100j4b = (AbstractC1271100j4b) it.next();
            if (abstractC1271100j4b.LJFF(deeplinkIntent, uri2, scheme, host, str)) {
                c1271010j4S.LIZIZ = abstractC1271100j4b;
                return abstractC1271100j4b.LIZJ();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0iez] */
    public void deeplink(final Context context, final Intent intent, final DeepLinkEnv$FromScene deepLinkEnv$FromScene, final boolean z) throws JSONException, NumberFormatException {
        setLauncherIntent(intent);
        if (DeeplinkRefactorV4.LIZ()) {
            for (final InterfaceC1251810iZU interfaceC1251810iZU : (List) RedirectorProvider.LIZ.getValue()) {
                if (interfaceC1251810iZU.LIZIZ(intent)) {
                    interfaceC1251810iZU.LIZ(context, intent, new Function1() { // from class: X.0iez
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return this.a.lambda$deeplink$0(interfaceC1251810iZU, intent, context, deepLinkEnv$FromScene, z, (Uri) obj);
                        }
                    });
                    return;
                }
            }
            realDeeplink(context, intent, deepLinkEnv$FromScene, z);
            return;
        }
        if (C02UV.LIZ(intent)) {
            CrashlyticsWrapper.log(4, "DeepLinkImpl", "ug link proxy, need wait");
            C1155700g4T.LIZ("ug link proxy");
            UGLinkProxyManager.LIZJ(intent, new AObjectS1S0410000_27(this, intent, context, deepLinkEnv$FromScene, z, 0));
            return;
        }
        C1270410j3U c1270410j3U = C1270410j3U.LIZ;
        if (c1270410j3U.isMaterialAbSchema(intent)) {
            CrashlyticsWrapper.log(4, "DeepLinkImpl", "Material AB schema, need wait");
            c1270410j3U.LIZIZ(intent, new AObjectS1S0410000_27(this, intent, context, deepLinkEnv$FromScene, z, 1));
        } else if (C5634021l.LIZ(intent.getData()) != null) {
            new C1255840ifz(context).LIZIZ(C5634021l.LIZ(intent.getData()), new InterfaceC1255830ify() { // from class: X.0j4f
                @Override // X.InterfaceC1255830ify
                public final void LIZ(Context context2, Intent intent2) throws JSONException, NumberFormatException {
                    this.LIZ.lambda$deeplink$3(intent, context, deepLinkEnv$FromScene, z, context2, intent2);
                }
            });
        } else {
            realDeeplink(context, intent, deepLinkEnv$FromScene, z);
        }
    }

    private void initParams(Context context, Intent intent, DeepLinkEnv$FromScene deepLinkEnv$FromScene, boolean z) throws NumberFormatException {
        String string;
        int i;
        long j;
        int i2;
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String str = "";
        if (intent.getData() == null) {
            string = "";
        } else {
            string = intent.getData().toString();
        }
        fromOuterSchema = string;
        C513801sb.LIZ("deeplink", "deeplinkMethod", string);
        C1155700g4T.LIZ("start deeplink");
        ECWidgetServiceImpl.LJFF().LIZJ(0, intent.getData(), Boolean.valueOf(!isAppHot()));
        boolean z2 = context instanceof Activity;
        if (z2) {
            Activity activity = (Activity) context;
            this.mActivity = activity;
            this.mLaunchInfo = getLaunchInfo(activity);
        } else {
            this.mAppContext = context;
        }
        this.mIntent = intent;
        this.mFromScene = deepLinkEnv$FromScene;
        this.mIsFromSelfApp = z;
        this.deeplinkEventComponent = new C1270920j4J(getContext(), intent);
        try {
            Intent intent2 = this.mIntent;
            if (intent2 != null) {
                intent2.putExtra("out_push_orientation", context.getResources().getConfiguration().orientation);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.dee2", "inp", "java/lang/Exception", ProfileManager.VERSION);
            C1155700g4T.LIZ("orientation get error");
        }
        setLauncherIntent(intent);
        C1256620ihF c1256620ihF = this.mDeepLinkTrackTea;
        c1256620ihF.getClass();
        c1256620ihF.LIZ = System.currentTimeMillis();
        if (z2) {
            this.mTrackSessionId = this.mRouteMonitorApi.LJJII((Activity) context);
        }
        addRouteMonitorParams(this.mTrackSessionId, intent);
        if (this.mInvokeCallback) {
            CrashlyticsWrapper.log(6, "DeepLinkImpl", "onDoFirstDeeplink");
            Activity activity2 = this.mActivity;
            if (activity2 != null) {
                AppMonitor.INSTANCE.setCurrentActivity(activity2);
            }
            this.mActivityAnimType = 1;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.set.ugv", "genaval8lauup", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (SettingsManager.getInstance().getBooleanValue("ug_route_monitor_valuable_launch_setting", true)) {
            if (!z) {
                ValuableLaunchUploader valuableLaunchUploader = ValuableLaunchUploader.LIZ;
                ValuableLaunchUploader.LIZ.LIZLLL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refreshValuableLaunchTask() called with: intent = ");
                sb.append(intent);
                ALog.i("ValuableLaunchUploader", StringBuilderCache.release(sb));
                ValuableLaunchUploader.LJI = RouteMonitor.LJJJJLL().LJJIJLIJ(intent);
                ValuableLaunchUploader.LJII = RouteMonitor.LJJJJLL().LJJJI();
                String url = RouteMonitor.LJJJJLL().getUrl();
                ValuableLaunchUploader.LJIIIIZZ = url;
                try {
                    Uri uri = Uri.parse(url);
                    if (uri != null && (queryParameter4 = uri.getQueryParameter("vv_count")) != null) {
                        i = Integer.parseInt(queryParameter4);
                    } else {
                        i = 1;
                    }
                    ValuableLaunchUploader.LJIIIZ = i;
                    if (uri == null || (queryParameter3 = uri.getQueryParameter("duration")) == null) {
                        j = 0;
                    } else {
                        j = Long.parseLong(queryParameter3);
                    }
                    ValuableLaunchUploader.LJIIJ = j;
                    if (uri == null || (queryParameter2 = uri.getQueryParameter("growth_deepevent")) == null) {
                        i2 = 1;
                    } else {
                        i2 = Integer.parseInt(queryParameter2);
                    }
                    ValuableLaunchUploader.LJIIJJI = i2;
                    if (uri != null && (queryParameter = uri.getQueryParameter("LandingPageUrl")) != null) {
                        str = queryParameter;
                    }
                    ValuableLaunchUploader.LJIIL = str;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ap.va.val", "papar2", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log("ValuableLaunchUploader", "参数错误");
                }
                ValuableLaunchUploader.LIZIZ = true;
                Task<Void> taskDelay = Task.delay(ValuableLaunchUploader.LJIIJ);
                Continuation continuation = new Continuation() { // from class: X.0j4Z
                    @Override // bolts.Continuation
                    public final Object then(Task<Void> task) {
                        ValuableLaunchUploader.LIZ.LIZ();
                        return null;
                    }
                };
                ExecutorService executorService = Task.BACKGROUND_EXECUTOR;
                taskDelay.continueWith(continuation, executorService, ValuableLaunchUploader.LJ.LIZ());
                Task.delay(600000L).continueWith(new Continuation() { // from class: X.0j4a
                    @Override // bolts.Continuation
                    public final Object then(Task<Void> task) {
                        ValuableLaunchUploader.LIZ.LIZLLL();
                        return null;
                    }
                }, executorService, ValuableLaunchUploader.LJFF.LIZ());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r8v4, types: [X.0ihL] */
    private void realDeeplink(Context context, Intent intent, DeepLinkEnv$FromScene deepLinkEnv$FromScene, boolean z) throws JSONException, NumberFormatException {
        Activity activity;
        if (!DeeplinkRefactorV4.LIZ()) {
            C1270410j3U c1270410j3U = C1270410j3U.LIZ;
            Uri uriLIZJ = c1270410j3U.LIZJ(intent);
            if (uriLIZJ != null) {
                intent.setData(uriLIZJ);
            }
            if (c1270410j3U.LIZ(intent)) {
                return;
            }
        }
        initParams(context, intent, deepLinkEnv$FromScene, z);
        InterfaceC1241420iIj interfaceC1241420iIjCheckDeeplinkLegality = checkDeeplinkLegality((List) DeeplinkLegalityCheckerProvider.LIZ.getValue());
        if (interfaceC1241420iIjCheckDeeplinkLegality != null) {
            if (interfaceC1241420iIjCheckDeeplinkLegality.LIZ() && !this.justBuildIntentFlag) {
                startActivityByContext(HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(getContext()));
                return;
            }
            return;
        }
        if (DeeplinkRefactorV4.LIZ()) {
            for (InterfaceC1115660f1t interfaceC1115660f1t : (List) RedirectorProvider.LIZIZ.getValue()) {
                Uri uriLIZ = interfaceC1115660f1t.LIZ(context, intent, z, this.mFromScene, this.mFromNotification);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(interfaceC1115660f1t.getClass().getSimpleName());
                sb.append(": ");
                sb.append(uriLIZ);
                CrashlyticsWrapper.log(4, "DeepLinkImpl", StringBuilderCache.release(sb));
                if (uriLIZ != null && uriLIZ.isHierarchical()) {
                    intent.setData(uriLIZ);
                }
            }
        }
        Uri data = intent.getData();
        this.mUri = data;
        C1251120iYN c1251120iYN = this.mLaunchInfo;
        if (c1251120iYN != null && data != null) {
            c1251120iYN.LJFF = data.toString();
        }
        UGLibraQueryParamHandler uGLibraQueryParamHandler = UGLibraQueryParamHandler.a;
        Uri uri = this.mUri;
        uGLibraQueryParamHandler.getClass();
        if (ABManager.getInstance().getBooleanValue(true, "upload_gd_label_to_feed_v2", 31744, true)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("recordDeeplink() called with: deeplink = ");
            sb2.append(uri);
            CrashlyticsWrapper.log(4, "UGLibraQueryParamHandler", StringBuilderCache.release(sb2));
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("gd_label");
                if (queryParameter != null) {
                    UGLibraQueryParamHandler.b = queryParameter;
                    Lazy lazy = UGLibraQueryParamHandler.f;
                    ((Keva) lazy.getValue()).storeString("gd_label", queryParameter);
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    UGLibraQueryParamHandler.c = jCurrentTimeMillis;
                    ((Keva) lazy.getValue()).storeLong("gd_label_active_timestamp", jCurrentTimeMillis);
                }
                String queryParameter2 = uri.getQueryParameter("gids");
                if (queryParameter2 != null && StringExtKt.isNotNullOrEmpty(queryParameter2)) {
                    UGLibraQueryParamHandler.d = queryParameter2;
                }
                String queryParameter3 = uri.getQueryParameter("cids");
                if (queryParameter3 != null && StringExtKt.isNotNullOrEmpty(queryParameter3)) {
                    UGLibraQueryParamHandler.e = queryParameter3;
                }
            }
        }
        handleLuckyDeeplink(intent);
        IPushParamsManager iPushParamsManagerLJI = PushParamsManager.LJI();
        Context context2 = getContext();
        Uri uri2 = this.mUri;
        IPushParamsManager.ParamsBuilder.LJI.getClass();
        iPushParamsManagerLJI.LIZJ(context2, IPushParamsManager.ParamsBuilder.Companion.LIZ(uri2, false, DefaultPushType.INSTANCE, null));
        this.isFromSelf = SmartIntentUtil.getBooleanExtra(intent, "is_from_self", false);
        this.mFromNotification = SmartIntentUtil.getBooleanExtra(intent, "from_notification", false);
        if (intent.hasExtra("push_body")) {
            CrashlyticsWrapper.log("MessageClickOpt", "real start deeplink");
            PushService.createIPushApibyMonsterPlugin(false).tryUnzipPushBody(this.mFromNotification, intent, context);
            PushService.createIPushApibyMonsterPlugin(false).trySupplyIntentData(intent);
            PushService.createIPushApibyMonsterPlugin(false).saveLatestPushBody(intent);
            this.mPushBodyStr = intent.getStringExtra("push_body");
            C1155700g4T.LIZ("push_body");
        }
        SplashAdServices.getSplashAdService().LJJIIJ(this.mFromNotification);
        final C1270920j4J c1270920j4J = this.deeplinkEventComponent;
        final boolean z2 = this.mFromNotification;
        final Uri uri3 = this.mUri;
        IRouteMonitorApi iRouteMonitorApi = this.mRouteMonitorApi;
        c1270920j4J.getClass();
        if (((C453900HkH) PushLegalityCheckExperiment.LIZIZ.getValue()).LIZIZ() && TextUtils.isEmpty(c1270920j4J.LIZIZ.getStringExtra("android.intent.extra.REFERRER"))) {
            c1270920j4J.LIZIZ.putExtra("push.legality.check.referrer", iRouteMonitorApi.LJIJ(iRouteMonitorApi.LJIIJ(c1270920j4J.LIZIZ)));
        }
        if (((Boolean) IMPushCatOptExp.LIZIZ.getValue()).booleanValue()) {
            Runnable runnable = new Runnable() { // from class: X.0j4c
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IPushApi iPushApiLIZ = C454070HkY.LIZ();
                    boolean z3 = z2;
                    C1270920j4J c1270920j4J2 = c1270920j4J;
                    iPushApiLIZ.notifyOnDeeplink(z3, c1270920j4J2.LIZ, c1270920j4J2.LIZIZ, uri3);
                }
            };
            ExecutorService executorService = C0VXU.LIZ;
            C0VXU.LIZ.execute(runnable);
        } else {
            C454070HkY.LIZ().notifyOnDeeplink(z2, c1270920j4J.LIZ, c1270920j4J.LIZIZ, uri3);
        }
        final C1256670ihK c1256670ihK = this.launchDataBoat;
        ?? r8 = new Object(c1256670ihK) { // from class: X.0ihL
            public final C1256670ihK LIZ;

            {
                this.LIZ = c1256670ihK;
            }

            public final Uri LIZ(Intent intent2, Uri uri4) {
                boolean z3;
                String queryParameter4;
                String queryParameter5 = uri4.getQueryParameter("gd_label");
                String queryParameter6 = uri4.getQueryParameter("params_url");
                String queryParameter7 = uri4.getQueryParameter("utm_source");
                if (intent2 != null && intent2.hasExtra("al_applink_data")) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    this.LIZ.LIZIZ("link_direct");
                    this.LIZ.LIZJ("fb");
                    C1256670ihK c1256670ihK2 = this.LIZ;
                    c1256670ihK2.getClass();
                    c1256670ihK2.LIZLLL = "facebook";
                }
                if (!TextUtils.isEmpty(queryParameter5)) {
                    this.LIZ.LIZIZ(queryParameter5);
                }
                if (!TextUtils.isEmpty(queryParameter7)) {
                    C1256670ihK c1256670ihK3 = this.LIZ;
                    c1256670ihK3.getClass();
                    Intrinsics.checkNotNullParameter(queryParameter7, "<set-?>");
                    c1256670ihK3.LIZLLL = queryParameter7;
                } else {
                    String queryParameter8 = uri4.getQueryParameter("params_url");
                    if (!TextUtils.isEmpty(queryParameter8)) {
                        String queryParameter9 = Uri.parse(queryParameter8).getQueryParameter("utm_source");
                        if (!TextUtils.isEmpty(queryParameter9)) {
                            C1256670ihK c1256670ihK4 = this.LIZ;
                            c1256670ihK4.getClass();
                            Intrinsics.checkNotNullParameter(queryParameter9, "<set-?>");
                            c1256670ihK4.LIZLLL = queryParameter9;
                        }
                    }
                }
                if (!TextUtils.isEmpty(queryParameter6)) {
                    String strDecode = URLDecoder.decode(queryParameter6);
                    Set<String> queryParameterNames = uri4.getQueryParameterNames();
                    Uri.Builder builderClearQuery = uri4.buildUpon().clearQuery();
                    for (String str : queryParameterNames) {
                        if (str.equals("params_url")) {
                            queryParameter4 = strDecode;
                        } else {
                            queryParameter4 = uri4.getQueryParameter(str);
                        }
                        builderClearQuery.appendQueryParameter(str, queryParameter4);
                    }
                    return builderClearQuery.build();
                }
                return uri4;
            }
        };
        if (DeeplinkRefactorV4.LIZ()) {
            r8.LIZ(getIntent(), this.mUri);
        } else {
            this.mUri = r8.LIZ(getIntent(), this.mUri);
        }
        if (this.mInvokeCallback && (activity = this.mActivity) != null) {
            C0WHO.LIZIZ(activity, this.mActivityAnimType);
        }
        Uri uri4 = this.mUri;
        if (uri4 != null && uri4.getQueryParameter("gd_label") != null) {
            this.gdLabel = this.mUri.getQueryParameter("gd_label");
            RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).recommendService().LJFF();
        }
        if (this.mUri != null) {
            SplashAdServices.getSplashAdService().LJIIL(this.mUri);
        }
        if (TTNetInitMetrics.LJFF()) {
            this.mIsFromShareReflow = ShareExtServiceImpl.LJJIJL().LJIILL(this.mUri);
        } else {
            TTNetInitMetrics.LJJJLL.add(new InterfaceC1145280fnf() { // from class: X.0j4d
                @Override // X.InterfaceC1145280fnf
                public final void LIZ() {
                    this.LIZ.mIsFromShareReflow = ShareExtServiceImpl.LJJIJL().LJIILL(this.LIZ.mUri);
                }
            });
        }
        ZlinkUtils zlinkUtils = ZlinkUtils.LIZ;
        Uri data2 = intent.getData();
        zlinkUtils.getClass();
        this.mIsSkipZlink = ZlinkUtils.LIZJ(data2);
        if (deepLinkEnv$FromScene != DeepLinkEnv$FromScene.LANDING || new C19868512hk().match(this.mUri.getHost(), this.mUri.getPath())) {
            getContext();
            ShareService shareServiceLIZIZ = ShareServiceImpl.LIZIZ();
            shareServiceLIZIZ.setIsDeepLink(true);
            shareServiceLIZIZ.setIsCanShow(false);
        }
        this.mRouteMonitorApi.LJJJJI(this.mTrackSessionId, PresetRouteStage.DLI_START_APP_ACTIVITY, null);
        if (!DeeplinkRefactorV4.LIZ()) {
            recordBtmInfo(this.mainIntent, z);
        }
        checkMuteLaunch(this.mUri);
        handleHubbleZlink(this.mUri);
        DefaultSearchLuckyImpl.LIZ().handle(this.mUri);
        C513801sb.LIZ("deeplink", "startAppActivity", this.mUri.toString());
        MLVideoChannelImpl.LJJIL().LJJIIJ(this.mUri);
        startAppActivity();
        if (this.needAutoInvokeAfterDeeplink) {
            afterDeeplink(intent, this.mUri);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$deeplink$1(Intent intent, Context context, DeepLinkEnv$FromScene deepLinkEnv$FromScene, boolean z, Uri uri) throws JSONException, NumberFormatException {
        if (uri != null && uri.isHierarchical()) {
            intent.setData(uri);
        }
        realDeeplink(context, intent, deepLinkEnv$FromScene, z);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$deeplink$2(Intent intent, Context context, DeepLinkEnv$FromScene deepLinkEnv$FromScene, boolean z, Uri uri) throws JSONException, NumberFormatException {
        if (uri != null && uri.isHierarchical()) {
            intent.setData(uri);
        }
        realDeeplink(context, intent, deepLinkEnv$FromScene, z);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deeplink$3(Intent intent, Context context, DeepLinkEnv$FromScene deepLinkEnv$FromScene, boolean z, Context context2, Intent intent2) throws JSONException, NumberFormatException {
        Uri data = intent2.getData();
        if (data != null && data.isHierarchical()) {
            intent.setData(data);
        }
        realDeeplink(context, intent, deepLinkEnv$FromScene, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$deeplink$0(InterfaceC1251810iZU interfaceC1251810iZU, Intent intent, Context context, DeepLinkEnv$FromScene deepLinkEnv$FromScene, boolean z, Uri uri) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(interfaceC1251810iZU.getClass().getSimpleName());
        sb.append(": ");
        sb.append(uri);
        CrashlyticsWrapper.log(4, "DeepLinkImpl", StringBuilderCache.release(sb));
        if (uri != null && uri.isHierarchical()) {
            intent.setData(uri);
        }
        realDeeplink(context, intent, deepLinkEnv$FromScene, z);
        return null;
    }
}
