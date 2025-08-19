package com.ss.android.ugc.aweme.app.deprecated;

import X.AbstractC1270940j4L;
import X.C029F;
import X.C029G;
import X.C1148970ftc;
import X.C1271860j5p;
import X.C1281390jLC;
import X.C1570310qrC;
import X.C1606010rmm;
import X.C1EWE;
import X.C2054007uR;
import X.C2249061Cth;
import X.C2329561G0p;
import X.C278930Apk;
import X.C372501Qa;
import X.C819710Vyw;
import X.C850980XJt;
import X.C921650Zyy;
import X.InterfaceC2270331Dmu;
import X.InterfaceC278940Apl;
import X.RunnableC1271390j54;
import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.novelapi.NovelPluginUtil;
import com.bytedance.ies.ugc.aweme.novelapi.NovelUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.DeepLinkConstants$DeeplinkEnable;
import com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity;
import com.ss.android.ugc.aweme.app.experiment.LiveHandleUrlPluginOpt;
import com.ss.android.ugc.aweme.app.setting.WebcastCommandSourceSettings;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.deeplink.annotations.Owner;
import com.ss.android.ugc.aweme.deeplink.annotations.TestUrl;
import com.ss.android.ugc.aweme.deeplink.annotations.Title;
import com.ss.android.ugc.aweme.feed.experiments.LivePluginInstallOpt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLiteLiveExp;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.poi.PoiOpenPageServiceImpl;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.ALambdaS100S0400000_22;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

@Deprecated(message = "use {@see BaseDeeplinkRouter} instead. https://bytedance.feishu.cn/docs/doccnBXq8kMsw9yXgqB61uVv2ph")
/* loaded from: classes21.dex */
public class AdsCommands {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new C1271860j5p();
    }

    @Owner("lixiaowei.vv")
    @TestUrl("snssdk1128://webcast_room?source=ad_search_live&request_id=20211012111928010212046101422C1798&user_id=3104626348142364&room_id=7018008981683686159")
    @Title("打开直播页")
    /* loaded from: classes16.dex */
    public static final class WebLiveCommand extends AbstractC1270940j4L {
        public boolean hasReturn;
        public final int feedStyle3 = 3;
        public final long targetTabId = -1;

        @Override // X.AbstractC1270940j4L
        public String enterTo(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return "live";
        }

        @Override // X.AbstractC1270940j4L
        public String name() {
            return "WebLiveCommand";
        }

        private final boolean useTabV2() {
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                return Intrinsics.areEqual(liveService.getLiveSettingValue("live_off_webcast_tab_api", Boolean.FALSE), Boolean.TRUE);
            }
            return false;
        }

        private final void tryLogEnterLiveMerge(HashMap<String, String> map) {
            String str = map.get("gd_label");
            String str2 = map.get("enter_from_merge");
            HashMap map2 = new HashMap();
            map2.put("_param_live_platform", "live");
            if (str != null) {
                map2.put("gd_label", str);
                map2.put("enter_from_merge", "inner_ad");
            } else {
                if (str2 == null) {
                    str2 = "";
                }
                map2.put("enter_from_merge", str2);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_enter_live_merge", map2, "com.ss.android.ugc.aweme.app.deprecated.AdsCommands", "com.ss.android.ugc.aweme.app.deprecated.AdsCommands$WebLiveCommand", "tryLogEnterLiveMerge", "(Ljava/util/HashMap;)V", "0");
        }

        private final boolean isNewStyle(Context context) {
            String str;
            int iIntValue;
            if (useTabV2()) {
                return true;
            }
            LiveOuterService.LLLLLLIL().LJJIJLIJ();
            if (!C819710Vyw.LIZ.LIZ()) {
                return false;
            }
            if (C1606010rmm.LIZIZ != null && C1606010rmm.LIZIZ.LJIJ() != null) {
                Map<String, Object> feedTab = C1606010rmm.LIZIZ.LJIJ().getFeedTab(this.targetTabId);
                if (feedTab == null) {
                    return false;
                }
                if (feedTab.get("feed_url") instanceof String) {
                    Object obj = feedTab.get("feed_url");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (feedTab.get("feed_style") instanceof Integer) {
                    Object obj2 = feedTab.get("feed_style");
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    iIntValue = ((Integer) obj2).intValue();
                } else {
                    iIntValue = 0;
                }
                if (!StringUtils.isEmpty(str) && iIntValue == this.feedStyle3 && TTLiveService.getLiveService() != null) {
                    ILiveService liveService = TTLiveService.getLiveService();
                    Intrinsics.checkNotNull(liveService);
                    if (liveService.getStartLiveRoomIntercepter(context) != null) {
                        return true;
                    }
                }
                return false;
            }
            if (this.hasReturn) {
                return false;
            }
            this.hasReturn = true;
            return true;
        }

        private final void toLiveRoom(Context context, HashMap<String, String> map) {
            InterfaceC278940Apl startLiveRoomIntercepter;
            if (TTLiveService.getLiveService() != null) {
                ILiveService liveService = TTLiveService.getLiveService();
                Intrinsics.checkNotNull(liveService);
                if (liveService.getStartLiveRoomIntercepter(context) != null) {
                    HashMap map2 = new HashMap();
                    map2.put("intercept", "new_style");
                    String str = map.get("gd_label");
                    if (str != null) {
                        map2.put("gd_label", str);
                    }
                    String str2 = map.get("enter_from_merge");
                    if (str2 != null) {
                        map2.put("enter_from_merge", str2);
                    }
                    String str3 = map.get("enter_method");
                    if (str3 != null) {
                        map2.put("enter_method", str3);
                    }
                    String str4 = map.get("pop_type");
                    if (str4 != null) {
                        map2.put("pop_type", str4);
                    }
                    String str5 = map.get("gift_id");
                    if (str5 != null) {
                        map2.put("gift_id", str5);
                    }
                    ILiveService liveService2 = TTLiveService.getLiveService();
                    if (liveService2 != null && (startLiveRoomIntercepter = liveService2.getStartLiveRoomIntercepter(context)) != null) {
                        ((C278930Apk) startLiveRoomIntercepter).LIZ(map2);
                    }
                }
            }
        }

        @Override // X.AbstractC1270940j4L
        public boolean match(String host, String path) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            if (!Intrinsics.areEqual(host, "sign") && !Intrinsics.areEqual(host, "webcast_room") && !Intrinsics.areEqual(host, "webcast_profile") && !Intrinsics.areEqual(host, "webcast_feed") && !Intrinsics.areEqual(host, "webcast_feed_activity") && !Intrinsics.areEqual(host, "webcast_webview") && !Intrinsics.areEqual(host, "webcast_official_channel_live") && !Intrinsics.areEqual(host, "webcast_vs_room") && !Intrinsics.areEqual(host, "webcast_vs_draw") && !Intrinsics.areEqual(host, "webcast_friend_room") && !Intrinsics.areEqual(host, "webcast_lynxview") && !Intrinsics.areEqual(host, "webcast_dynamic") && !Intrinsics.areEqual(host, "webcast_room_draw") && !Intrinsics.areEqual(host, "webcast_redirect")) {
                return false;
            }
            return true;
        }

        @Override // X.AbstractC1270940j4L
        public void handleUri(Activity activity, Uri uri, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            handleUri((Context) activity, uri, z);
        }

        private final boolean enterSimpleLive(Context context, Uri uri, boolean z) {
            Object objCreateFailure;
            Long longOrNull;
            Object objCreateFailure2;
            try {
                objCreateFailure = uri.getQueryParameter("room_id");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.dep2.ads2", "ensimliv", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) == null) {
                return false;
            }
            long jLongValue = longOrNull.longValue();
            try {
                Uri.Builder builderAppendQueryParameter = Uri.parse(uri.toString()).buildUpon().appendQueryParameter("is_from_push", String.valueOf(z));
                if (uri.getQueryParameter("enter_from_merge") == null) {
                    builderAppendQueryParameter.appendQueryParameter("enter_from_merge", "webcast_room_schema");
                }
                if (uri.getQueryParameter("enter_method") == null) {
                    builderAppendQueryParameter.appendQueryParameter("enter_method", "webcast_room_schema");
                }
                objCreateFailure2 = builderAppendQueryParameter.build();
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ap.dep2.ads2", "ensimliv", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                objCreateFailure2 = null;
            }
            Uri uri2 = (Uri) objCreateFailure2;
            if (uri2 == null) {
                return false;
            }
            LiveOuterService.LLLLLLIL().LJJJLZIJ(context, Long.valueOf(jLongValue), uri2.toString(), null);
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.Boolean] */
        @Override // X.AbstractC1270940j4L
        public void handleUri(Context context, Uri uri, boolean z) {
            Uri uriBuild;
            Integer numValueOf;
            String strOptString;
            String strOptString2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            setTarget("web_live_page");
            if (z && StringUtilsKt.isNonNullOrEmpty(getPushBodyStr())) {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(getPushBodyStr()).optJSONObject("ttpush_event_extra");
                    String strOptString3 = null;
                    if (jSONObjectOptJSONObject != null) {
                        numValueOf = Integer.valueOf(jSONObjectOptJSONObject.optInt("template_id", -1));
                    } else {
                        numValueOf = null;
                    }
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("push_type", "");
                    } else {
                        strOptString = null;
                    }
                    if (jSONObjectOptJSONObject != null) {
                        strOptString2 = jSONObjectOptJSONObject.optString("event_type", "");
                    } else {
                        strOptString2 = null;
                    }
                    if (jSONObjectOptJSONObject != null) {
                        strOptString3 = jSONObjectOptJSONObject.optString("item_type", "");
                    }
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    if (TextUtils.isEmpty(uri.getQueryParameter("template_id")) && (numValueOf == null || numValueOf.intValue() != -1)) {
                        builderBuildUpon.appendQueryParameter("template_id", String.valueOf(numValueOf));
                    }
                    if (TextUtils.isEmpty(uri.getQueryParameter("push_type")) && StringUtilsKt.isNonNullOrEmpty(strOptString)) {
                        builderBuildUpon.appendQueryParameter("push_type", strOptString);
                    }
                    if (TextUtils.isEmpty(uri.getQueryParameter("event_type")) && StringUtilsKt.isNonNullOrEmpty(strOptString2)) {
                        builderBuildUpon.appendQueryParameter("event_type", String.valueOf(strOptString2));
                    }
                    if (TextUtils.isEmpty(uri.getQueryParameter("item_type")) && StringUtilsKt.isNonNullOrEmpty(strOptString3)) {
                        builderBuildUpon.appendQueryParameter("item_type", String.valueOf(strOptString3));
                    }
                    uriBuild = builderBuildUpon.build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.dep2.ads2", "huri", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                }
            } else {
                uriBuild = uri;
            }
            if (((Boolean) WebcastCommandSourceSettings.LIZ.getValue()).booleanValue()) {
                Uri.Builder builderBuildUpon2 = uriBuild.buildUpon();
                if (TextUtils.isEmpty(uriBuild.getQueryParameter("is_from_deeplink"))) {
                    builderBuildUpon2.appendQueryParameter("is_from_deeplink", DeepLinkConstants$DeeplinkEnable.IS_DEEPLINK.getValue());
                }
                uriBuild = builderBuildUpon2.build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            }
            boolean zIsLiveAvailable = LiveOuterService.LLLLLLIL().isLiveAvailable();
            if ((JxLiteLiveExp.LIZ() || LivePluginInstallOpt.LIZ()) && !zIsLiveAvailable && enterSimpleLive(context, uri, z)) {
                return;
            }
            if (!zIsLiveAvailable && AppMonitor.INSTANCE.isAppHot()) {
                realHandleWithPluginCheck(uriBuild, context, z, new C1281390jLC("webcast_room_schema", "webcast_room_schema", ""));
                return;
            }
            LiveOuterService.LLLLLLIL().LLIILZL();
            boolean z2 = false;
            if (!C2329561G0p.LIZ.LIZ(context)) {
                if (!AppMonitor.INSTANCE.isAppHot()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(context));
                    return;
                }
                return;
            }
            Lazy lazy = LiveHandleUrlPluginOpt.LIZ;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (LiveHandleUrlPluginOpt.LIZIZ || ((Boolean) LiveHandleUrlPluginOpt.LIZ.getValue()).booleanValue()) {
                    z2 = true;
                }
                callResult.value = Boolean.valueOf(z2);
            }
            if (((Boolean) callScope.getCallResult().value).booleanValue()) {
                realHandle(uriBuild, context, z, new C1281390jLC("webcast_room_schema", "webcast_room_schema", ""));
            } else {
                realHandleForPlugin(uriBuild, context, z, new C1281390jLC("webcast_room_schema", "webcast_room_schema", ""));
            }
        }

        public final void realHandleForPlugin(Uri uri, Context context, boolean z, C1281390jLC c1281390jLC) {
            OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.live.plugin"}, c1281390jLC);
            realHandle(uri, context, z, c1281390jLC);
        }

        private final void realHandleWithPluginCheck(final Uri uri, final Context context, final boolean z, final C1281390jLC c1281390jLC) {
            String host;
            boolean z2;
            OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.live.plugin"}, c1281390jLC);
            final LiveLogParam liveLogParam = new LiveLogParam();
            liveLogParam.LIZ = "webcast_room_schema";
            liveLogParam.LIZIZ = "webcast_room_schema";
            if (uri != null) {
                try {
                    host = uri.getHost();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.dep2.ads2", "rea1hwpluch", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                host = null;
            }
            liveLogParam.LIZJ("url_host", host);
            String queryParameter = uri.getQueryParameter("url");
            if (queryParameter != null && queryParameter.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                liveLogParam.LIZJ("url_path", Uri.parse(queryParameter).getPath());
            } else {
                String host2 = uri.getHost();
                if (host2 != null && StringsKt__StringsKt.contains$default((CharSequence) host2, (CharSequence) "webcast_redirect", false, 2, (Object) null)) {
                    liveLogParam.LIZJ("url_path", uri.getQueryParameter("entry"));
                }
            }
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_show", liveLogParam);
            LiveOuterService.LLLLLLIL().LLIILZL();
            C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.0a1n
                @Override // X.InterfaceC2270331Dmu
                public final void onSuccess() {
                    LiveOuterService.LLLLLLIL().LLIIIJ();
                    C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_success", liveLogParam);
                    this.realHandleForPlugin(uri, context, z, c1281390jLC);
                }

                @Override // X.InterfaceC2270331Dmu
                public final void onFail(int i) {
                    liveLogParam.LIZ(Integer.valueOf(i), "error_code");
                    LiveOuterService.LLLLLLIL().LLIIIJ();
                    C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_fail", liveLogParam);
                    LiveOuterService.LLLLLLIL().LLIILZL();
                    C2329561G0p.LIZ.LIZLLL(c1281390jLC);
                }
            }, c1281390jLC);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v10, types: [T, android.net.Uri, java.lang.Object] */
        private final void realHandle(Uri uri, Context context, boolean z, C1281390jLC c1281390jLC) {
            if (!Intrinsics.areEqual(uri.getHost(), "webcast_feed") && !Intrinsics.areEqual(uri.getHost(), "webcast_feed_activity")) {
                if (XrtcProxyServiceImpl.LJJIJ().isInAvCall()) {
                    if (XrtcProxyServiceImpl.LJJIJ().LIZLLL()) {
                        String string = context.getString(MainServiceImpl.createIMainServicebyMonsterPlugin(false).R_string_forbin_live_when_feedshare_float_window());
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), string, 1).show();
                        return;
                    } else {
                        String string2 = context.getString(MainServiceImpl.createIMainServicebyMonsterPlugin(false).R_string_forbin_live_when_avcall_float_window());
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), string2, 1).show();
                        return;
                    }
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = uri;
                try {
                    ?? Build = Uri.parse(uri.toString()).buildUpon().appendQueryParameter("is_from_push", String.valueOf(z)).build();
                    Intrinsics.checkNotNullExpressionValue(Build, "build(...)");
                    objectRef.element = Build;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.dep2.ads2", "rea1h", "java/lang/Throwable", ProfileManager.VERSION);
                    ExceptionMonitor.ensureNotReachHere(th);
                }
                try {
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (!iLiveOuterServiceLLLLLLIL.LIZIZ() && C372501Qa.LIZIZ.LJFF()) {
                        Boolean bool = Boolean.TRUE;
                        iLiveOuterServiceLLLLLLIL.LJJLIIIJL(bool, bool).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS100S0400000_22(iLiveOuterServiceLLLLLLIL, (ILiveOuterService) context, (Context) objectRef, (Ref.ObjectRef<Uri>) c1281390jLC, (C1281390jLC) 11), 124));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(" adsCommand  subscribe out, host=");
                        sb.append(((Uri) objectRef.element).getHost());
                        C1EWE.LIZIZ(4, "LiveSchemaUtils", StringBuilderCache.release(sb));
                        Ensure.ensureNotReachHere(new RuntimeException("live init in mian"), "live init in mian", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uri", ((Uri) objectRef.element).toString())));
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" adsCommand  ttlive do init, host=");
                    sb2.append(((Uri) objectRef.element).getHost());
                    C1EWE.LIZIZ(4, "LiveSchemaUtils", StringBuilderCache.release(sb2));
                    ILive live = iLiveOuterServiceLLLLLLIL.getLive();
                    Intrinsics.checkNotNull(live);
                    live.handleSchema(context, (Uri) objectRef.element);
                    iLiveOuterServiceLLLLLLIL.LLIILZL();
                    C2329561G0p.LIZ.LIZLLL(c1281390jLC);
                    return;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ap.dep2.ads2", "rea1h", "java/lang/Throwable", ProfileManager.VERSION);
                    ExceptionMonitor.ensureNotReachHere(th2);
                    return;
                }
            }
            HashMap<String, String> map = new HashMap<>();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames != null) {
                for (String str : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str);
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    map.put(str, queryParameter);
                }
            }
            try {
                if (isNewStyle(context)) {
                    tryLogEnterLiveMerge(map);
                    toLiveRoom(context, map);
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.dep2.ads2", "rea1h", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            LiveOuterService.LLLLLLIL().getLive().openLiveFeedActivity(context, map);
            LiveOuterService.LLLLLLIL().LLIILZL();
            C2329561G0p.LIZ.LIZLLL(c1281390jLC);
        }
    }

    /* loaded from: classes16.dex */
    public static final class DraftCommand extends AbstractC1270940j4L {
        @Override // X.AbstractC1270940j4L
        public final String name() {
            return "draftBox";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
        @Override // X.AbstractC1270940j4L
        public final boolean isAsyncHandleUri() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            return ((Boolean) callScope.getCallResult().value).booleanValue();
        }

        @Override // X.AbstractC1270940j4L
        public final boolean match(String host, String path) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            return Intrinsics.areEqual(host, "video/draft");
        }

        @Override // X.AbstractC1270940j4L
        public final void handleUri(Activity activity, Uri uri, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(activity);
            asyncServiceAsyncSpi.execute(new ALambdaS501S0200000_28(activity, uri, 7));
            setTarget("draft_box");
        }
    }

    @Owner("zhufangyuan.moon")
    @TestUrl("snssdk1128://novel_business?url=https%3A%2F%2Fapi.fanqiesdk.com%2Ffeoffline%2Fnovel_reader%2Fnovel%2Fbook%2Freader%2Fv2%2Fpage%2Findex.html%3Fgroup_id%3D6774584445648241165%26item_id%3D6774584445648241165%26book_id%3D6774532081998367758%26is_from_feed%3D1%26enter_from%3Dclick_channel_bookshelf%26from_type%3D3%26parent_enterfrom%3Dnovel_channel_bookshelf.tab%26category_name%3D%26bookshelf_source%3D%26bookshelf_uid_type%3D14&bounce_disable=1&hide_more=1&hide_bar=1&hide_status_bar=1&hide_back_buttonView=1&style_canvas=1&status_bar_color=black&use_offline=1&use_wk=1&novel_page_type=novel_reader&transparent_bg_back_icon=0")
    @Title("小说")
    public static final class NovelBusinessCommand extends AbstractC1270940j4L {
        @Override // X.AbstractC1270940j4L
        public final String name() {
            return "NovelBusinessCommand";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
        @Override // X.AbstractC1270940j4L
        public final boolean isAsyncHandleUri() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            return ((Boolean) callScope.getCallResult().value).booleanValue();
        }

        @Override // X.AbstractC1270940j4L
        public final boolean match(String host, String path) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            return Intrinsics.areEqual("novel_business", host);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v9, types: [T, android.net.Uri] */
        @Override // X.AbstractC1270940j4L
        public final void handleUri(Activity activity, Uri uri, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = NovelUtil.INSTANCE.appendThemeParaToUrl(uri, activity);
            }
            Uri uri2 = (Uri) callScope.getCallResult().value;
            Lazy lazy = NovelPluginUtil.LIZ;
            ALambdaS493S0200000_20 aLambdaS493S0200000_20 = new ALambdaS493S0200000_20(activity, uri2, 38);
            AFLambdaS415S0000000_2 aFLambdaS415S0000000_2 = AFLambdaS415S0000000_2.get$arr$(18);
            String string = uri2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            NovelPluginUtil.LIZ(aLambdaS493S0200000_20, aFLambdaS415S0000000_2, activity, "route", string, null);
        }
    }

    /* loaded from: classes16.dex */
    public static final class PublishCommand extends AbstractC1270940j4L {
        @Override // X.AbstractC1270940j4L
        public final String name() {
            return "PublishCommand";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
        @Override // X.AbstractC1270940j4L
        public final boolean isAsyncHandleUri() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            return ((Boolean) callScope.getCallResult().value).booleanValue();
        }

        @Override // X.AbstractC1270940j4L
        public final boolean match(String host, String path) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            return Intrinsics.areEqual(host, "publishVideo");
        }

        @Override // X.AbstractC1270940j4L
        public final void handleUri(Activity activity, Uri uri, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(activity);
            asyncServiceAsyncSpi.execute(new ALambdaS501S0200000_28(activity, uri, 8));
            setTarget("publish_video_page");
        }
    }

    /* loaded from: classes16.dex */
    public static final class UploadCommand extends AbstractC1270940j4L {
        @Override // X.AbstractC1270940j4L
        public final String name() {
            return "UploadCommand";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
        @Override // X.AbstractC1270940j4L
        public final boolean isAsyncHandleUri() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            return ((Boolean) callScope.getCallResult().value).booleanValue();
        }

        @Override // X.AbstractC1270940j4L
        public final boolean match(String host, String path) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            if (StringsKt__StringsJVMKt.equals("studio", host, true) && StringsKt__StringsJVMKt.equals("/upload", path, true)) {
                return true;
            }
            return false;
        }

        @Override // X.AbstractC1270940j4L
        public final void handleUri(Activity activity, Uri uri, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(activity);
            asyncServiceAsyncSpi.execute(new ALambdaS893S0100000_9(activity, 99));
            setTarget("video_record_page");
        }
    }

    @Owner("raoshaoyan")
    @TestUrl("snssdk1128://search/aigc?search_keyword=天空为什么是蓝的&enter_from=schema_test")
    @Title("AI 搜入口拦截")
    public static final class AiSearchCommand extends AbstractC1270940j4L {
        public WeakReference<Activity> LIZ;
        public final RunnableC1271390j54 LIZIZ = new Runnable() { // from class: X.0j54
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity activity;
                WeakReference<Activity> weakReference = this.a.LIZ;
                if (weakReference != null && (activity = weakReference.get()) != null && (activity instanceof DeepLinkHandlerActivity)) {
                    ((DeepLinkHandlerActivity) activity).finish();
                    this.a.LIZ = null;
                }
            }
        };

        @Override // X.AbstractC1270940j4L
        public final String name() {
            return "AiSearchCommand";
        }

        @Override // X.AbstractC1270940j4L
        public final boolean match(String host, String path) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(host);
            sb.append(path);
            return Intrinsics.areEqual(StringBuilderCache.release(sb), "search/aigc");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Boolean] */
        @Override // X.AbstractC1270940j4L
        public final Intent buildIntent(Activity activity, Uri uri, String host, String path, String fromTokenType, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
            ISearchService.LIZ.getClass();
            if (ISearchService.Companion.LIZIZ() == null) {
                AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
                asyncServiceFrom.withDialog(activity);
                asyncServiceFrom.execute(new ALambdaS485S0200000_12(activity, uri, 36));
                return HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(activity);
            }
            Intent intentBuildIntent = SmartRouter.buildRoute(activity, uri.toString()).buildIntent();
            if (intentBuildIntent == null && (activity instanceof DeepLinkHandlerActivity)) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                if (((Boolean) callScope.getCallResult().value).booleanValue() && !C2054007uR.LIZ()) {
                    ((DeepLinkHandlerActivity) activity).e = true;
                    this.LIZ = new WeakReference<>(activity);
                    MainThreadExecutor.INSTANCE.LIZ(C2054007uR.LIZIZ(), this.LIZIZ);
                }
            }
            return intentBuildIntent;
        }
    }

    @Owner("renrui.rr")
    @TestUrl("snssdk1128://search/visual?enter_from=xxx&enter_from_second=xxx&search_from=xxx&src_image=xxx&page_type=result&show_bg=1&show_selector=1")
    @Title("打开视觉搜索结果页")
    /* loaded from: classes16.dex */
    public static final class VisualSearchCommand extends AbstractC1270940j4L {
        @Override // X.AbstractC1270940j4L
        public final String name() {
            return "VisualSearchCommand";
        }

        @Override // X.AbstractC1270940j4L
        public final boolean match(String host, String path) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(host);
            sb.append(path);
            return Intrinsics.areEqual(StringBuilderCache.release(sb), "search/visual");
        }

        @Override // X.AbstractC1270940j4L
        public final Intent buildIntent(Activity activity, Uri uri, String host, String path, String fromTokenType, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
            ISearchService.LIZ.getClass();
            ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
            if (iSearchServiceLIZIZ == null) {
                AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
                asyncServiceFrom.withDialog(activity);
                asyncServiceFrom.execute(new ALambdaS495S0200000_22(activity, uri, 76));
                return HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(activity);
            }
            SmartRoute smartRouteLLIIII = iSearchServiceLIZIZ.LLIIII(activity, uri);
            if (smartRouteLLIIII != null) {
                return smartRouteLLIIII.buildIntent();
            }
            return null;
        }
    }

    @Owner("zouqieyi.roy")
    @TestUrl("snssdk1128://webview/?url=https%3A%2F%2Ftest-aweme.snssdk.com%2Ffalcon%2Fjsb_tester_web%2Fdmt%2F%3FcaseId%3D18849%26groupId%3D%26author%3Dzouqieyi.roy%26authorId%3D7291619%26isAutoTest%3D%26productionId%3D1&hybrid_sdk_version=bullet&use_bdx=1")
    @Title("打开webview")
    public static final class WebViewCommand extends AbstractC1270940j4L {
        public boolean LIZ;

        @Override // X.AbstractC1270940j4L
        public final String enterTo(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return "h5";
        }

        @Override // X.AbstractC1270940j4L
        public final String name() {
            return "WebViewCommand";
        }

        @Override // X.AbstractC1270940j4L
        public final boolean match(String host, String path) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            return Intrinsics.areEqual(host, "webview");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v30, types: [T, java.lang.String] */
        @Override // X.AbstractC1270940j4L
        public final void handleUri(Activity activity, Uri uri, boolean z) {
            boolean z2;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            if (this.LIZ || C1570310qrC.LIZIZ.LJIIJJI(uri, true)) {
                return;
            }
            String queryParameter = uri.getQueryParameter("id");
            if (C1148970ftc.LIZ(uri) && queryParameter != null && queryParameter.length() != 0) {
                if (ABManager.getInstance().getIntValue(true, "lhft_to_ecom_android", ClientExpManager.lhft_to_ecom_android()) == 0) {
                    setTarget("webview_page|to_feed");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(activity));
                    return;
                }
                if (ABManager.getInstance().getIntValue(true, "lhft_to_ecom_android", ClientExpManager.lhft_to_ecom_android()) == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    setTarget("webview_page|to_ecom_goods_detail_page");
                    WebLiveCommand webLiveCommand = new WebLiveCommand();
                    Uri uri2 = Uri.parse(StringsKt__StringsJVMKt.replace$default("sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_mall%2Fhomepage%2Ftemplate.js&enter_from=UG_iesproduct_2022&toufang_params=%7B%22page_key%22%3A%22product_detail%22%2C%22product_id%22%3A%22{id}%22%7D&page=ecom_mall&hide_nav_bar=1&hide_status_bar=0&status_bar_color=black&show_close=0&trans_status_bar=1&hide_loading=1&enable_share=0&show_back=0&web_bg_color=%23ffffffff&load_taro=0&top_level=1", "{id}", queryParameter, false, 4, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                    webLiveCommand.handleUri(activity, uri2, z);
                    return;
                }
                if (ABManager.getInstance().getIntValue(true, "lhft_to_ecom_android", ClientExpManager.lhft_to_ecom_android()) == 2) {
                    setTarget("webview_page|to_ecom_feed_page");
                    WebLiveCommand webLiveCommand2 = new WebLiveCommand();
                    Uri uri3 = Uri.parse(StringsKt__StringsJVMKt.replace$default("sslocal://webcast_lynxview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_mall%2Fhomepage%2Ftemplate.js&enter_from=UG_zjiesproduct_2022&toufang_params=%7B%22page_key%22%3A%22mix%22%2C%22url%22%3A%22https%3A%2F%2Famcn.bytedance.com%2Fug%2Farmor%2F623040fd8df75a02420060e1%3Fshow_loading%3D1%26pull_down_close%3D0%26enter_from%3DUG_zjiesproduct_2022%26ug_feed_type%3D1%26ug_pid%3D{id}%22%7D&page=ecom_mall&hide_nav_bar=1&hide_status_bar=0&status_bar_color=black&show_close=0&trans_status_bar=1&hide_loading=1&enable_share=0&show_back=0&web_bg_color=%23ffffffff&load_taro=0&top_level=1", "{id}", queryParameter, false, 4, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                    webLiveCommand2.handleUri(activity, uri3, z);
                    return;
                }
                if (ABManager.getInstance().getIntValue(true, "lhft_to_ecom_android", ClientExpManager.lhft_to_ecom_android()) == 3) {
                    setTarget("webview_page|to_ecom_new_comer_page");
                    WebLiveCommand webLiveCommand3 = new WebLiveCommand();
                    Uri uri4 = Uri.parse(StringsKt__StringsJVMKt.replace$default("sslocal://webcast_webview?type=fullscreen&hide_nav_bar=1&url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fug%2Fwebcast%2Fwebview%2Ffe_growth_gecko_h5%2Fpages%2FHighValueCustomer%2Findex.html%3Fenter_from%3Douter_ad%26ies_tag%3D%26force_insert_product_ids%3D{id}&use_bdx=1&status_bar_color=white&trans_status_bar=1&forbid_right_back=1", "{id}", queryParameter, false, 4, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(uri4, "parse(...)");
                    webLiveCommand3.handleUri(activity, uri4, z);
                    return;
                }
                setTarget("webview_page|to_feed_default");
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(activity));
                return;
            }
            if (PoiOpenPageServiceImpl.LJIIJJI().LIZJ(uri)) {
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String strReplace$default = StringsKt__StringsJVMKt.replace$default(string, C850980XJt.LIZ(), "aweme", false, 4, (Object) null);
                C2249061Cth.LIZLLL();
                C2249061Cth.LJFF.LJIIIZ(strReplace$default);
                setTarget("life_multi_tab");
                return;
            }
            if (!TextUtils.isEmpty(uri.getQueryParameter("rn_schema"))) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    String string2 = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    callResult.value = StringsKt__StringsJVMKt.replace$default(string2, C850980XJt.LIZ(), "aweme", false, 4, (Object) null);
                }
                C029F c029fLIZ = C029G.LIZ((String) callScope.getCallResult().value);
                String str = c029fLIZ.LIZ.get("rn_schema");
                if (str != null && str.length() != 0) {
                    c029fLIZ.LIZ.put("rn_schema", Uri.parse(c029fLIZ.LIZ.get("rn_schema")).buildUpon().appendQueryParameter("rn_scene", "deeplink").build().toString());
                }
                String string3 = c029fLIZ.LIZIZ().toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                C2249061Cth.LIZLLL();
                C2249061Cth.LJFF.LJIIIZ(string3);
            }
            setTarget("webview_page");
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x0109  */
        @Override // X.AbstractC1270940j4L
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final android.content.Intent buildIntent(android.app.Activity r10, android.net.Uri r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, boolean r15) {
            /*
                Method dump skipped, instructions count: 289
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.deprecated.AdsCommands.WebViewCommand.buildIntent(android.app.Activity, android.net.Uri, java.lang.String, java.lang.String, java.lang.String, boolean):android.content.Intent");
        }
    }
}
