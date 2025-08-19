package com.ss.android.ugc.aweme.deeplink.route;

import X.C1B2Z;
import X.C1E0S;
import X.C1J3K;
import X.C929660aBt;
import X.C929670aBu;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class FormatLiveDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C1B2Z Companion = new Object() { // from class: X.1B2Z
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("format_live", "com.bytedance.android.formatimpl.enterroom.FormatLiveActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "format_live";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.0xZa
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "format_live";
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) {
                int iIntValue;
                int iIntValue2;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                String strLIZ = DeeplinkUtilsKt.LIZ(params, "format_live_play_id");
                String strLIZ2 = DeeplinkUtilsKt.LIZ(params, "format_live_preview_type");
                String str = "0";
                if (strLIZ2 == null) {
                    strLIZ2 = "0";
                }
                String strLIZ3 = DeeplinkUtilsKt.LIZ(params, "task_type");
                if (strLIZ3 == null) {
                    strLIZ3 = "0";
                }
                String strLIZ4 = DeeplinkUtilsKt.LIZ(params, "play_type");
                if (strLIZ4 != null) {
                    str = strLIZ4;
                }
                Bundle bundle = new Bundle();
                String strLIZ5 = DeeplinkUtilsKt.LIZ(params, "enter_from");
                if (strLIZ5 == null) {
                    strLIZ5 = "";
                }
                bundle.putString("enter_from", strLIZ5);
                String strLIZ6 = DeeplinkUtilsKt.LIZ(params, "enter_method");
                if (strLIZ6 == null) {
                    strLIZ6 = "";
                }
                bundle.putString("enter_method", strLIZ6);
                Bundle bundle2 = new Bundle();
                String strLIZ7 = DeeplinkUtilsKt.LIZ(params, "business_extra");
                if (strLIZ7 == null) {
                    strLIZ7 = "";
                }
                bundle2.putString("business_extra", strLIZ7);
                String strLIZ8 = DeeplinkUtilsKt.LIZ(params, "log_extra");
                if (strLIZ8 == null) {
                    strLIZ8 = "";
                }
                bundle2.putString("log_extra", strLIZ8);
                String strLIZ9 = DeeplinkUtilsKt.LIZ(params, "is_login_before_enter");
                if (strLIZ9 == null) {
                    strLIZ9 = "";
                }
                bundle2.putString("is_login_before_enter", strLIZ9);
                bundle2.putString("enter_trigger_time", String.valueOf(System.currentTimeMillis()));
                bundle2.putString("enter_live_method", "schema");
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZ3);
                int iIntValue3 = 0;
                if (intOrNull != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                bundle2.putInt("task_type", iIntValue);
                Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                if (intOrNull2 != null) {
                    iIntValue2 = intOrNull2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                bundle2.putInt("play_type", iIntValue2);
                Integer intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZ2);
                if (intOrNull3 != null) {
                    iIntValue3 = intOrNull3.intValue();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("format_live_play_id", strLIZ);
                bundle3.putString("format_live_nick_name", "");
                bundle3.putInt("format_live_preview_type", iIntValue3);
                bundle3.putBundle("format_live_mob_param", bundle);
                bundle3.putBundle("format_live_extra_param", bundle2);
                return bundle3;
            }
        };
    }

    private final boolean formatCheckRequireParameter(Uri uri) {
        if (uri == null) {
            return true;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Iterator<T> it = requiredParameterNames().iterator();
        while (it.hasNext()) {
            if (!queryParameterNames.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    private final void mobLiveEnter(Map<String, ? extends Object> map) {
        String str;
        String str2;
        String str3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source", "scan");
        String str4 = null;
        if (map != null) {
            try {
                Object obj = map.get("format_live_play_id");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                String str5 = "";
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put("format_live_play_id", str);
                Object obj2 = map.get("enter_from");
                if (!(obj2 instanceof String) || (str2 = (String) obj2) == null) {
                    str2 = "";
                }
                linkedHashMap.put("enter_from", str2);
                Object obj3 = map.get("enter_method");
                if ((obj3 instanceof String) && (str3 = (String) obj3) != null) {
                    str5 = str3;
                }
                str4 = (String) linkedHashMap.put("enter_method", str5);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.rou.FormatLiveDeeplinkRoute", "mobLiveEnter", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(str4);
        commonTrace("format_live_tech_enter_room", 0, "", new JSONObject(), new JSONObject(), FormatExtensionKtKt.toJSONObject(linkedHashMap), "0", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("format_live_tech_enter_room", linkedHashMap, "com.ss.android.ugc.aweme.deeplink.route.FormatLiveDeeplinkRoute", "com.ss.android.ugc.aweme.deeplink.route.FormatLiveDeeplinkRoute", "mobLiveEnter", "(Ljava/util/Map;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        Object obj;
        if (uri == null) {
            return super.parseParamsFromUri(uri);
        }
        Map<String, Object> linkedHashMap = new LinkedHashMap<>();
        String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "play_id");
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (loaderUtil.isNotNullOrEmpty(queryParameterSafely)) {
            safelyPutValue(linkedHashMap, "format_live_play_id", queryParameterSafely);
        }
        String queryParameterSafely2 = RouterServiceKt.getQueryParameterSafely(uri, "enter_from");
        if (loaderUtil.isNotNullOrEmpty(queryParameterSafely2)) {
            safelyPutValue(linkedHashMap, "enter_from", queryParameterSafely2);
        }
        String queryParameterSafely3 = RouterServiceKt.getQueryParameterSafely(uri, "enter_method");
        if (loaderUtil.isNotNullOrEmpty(queryParameterSafely3)) {
            safelyPutValue(linkedHashMap, "enter_method", queryParameterSafely3);
        }
        if (AccountProxyService.userService().isLogin()) {
            obj = ProfileManager.VERSION;
        } else {
            obj = "0";
        }
        safelyPutValue(linkedHashMap, "is_login_before_enter", obj);
        String queryParameterSafely4 = RouterServiceKt.getQueryParameterSafely(uri, "preview_type");
        if (loaderUtil.isNotNullOrEmpty(queryParameterSafely4)) {
            safelyPutValue(linkedHashMap, "format_live_preview_type", queryParameterSafely4);
        }
        String queryParameterSafely5 = RouterServiceKt.getQueryParameterSafely(uri, "task_type");
        if (loaderUtil.isNotNullOrEmpty(queryParameterSafely5)) {
            safelyPutValue(linkedHashMap, "task_type", queryParameterSafely5);
        }
        String queryParameterSafely6 = RouterServiceKt.getQueryParameterSafely(uri, "play_type");
        if (loaderUtil.isNotNullOrEmpty(queryParameterSafely6)) {
            safelyPutValue(linkedHashMap, "play_type", queryParameterSafely6);
        }
        return linkedHashMap;
    }

    private final void formatMergeExtraBundle(Bundle bundle, Map<String, Object> map) {
        Set<String> setKeySet;
        Object obj;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            for (String str : setKeySet) {
                if (!map.containsKey(str) && (obj = bundle.get(str)) != null) {
                    map.put(str, obj);
                }
            }
        }
    }

    private final Intent formatBuildIntent(Map<String, ? extends Object> map, Context context) {
        String defaultTag;
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Context applicationContext;
        Bundle bundleBuildExtra;
        DeeplinkHandlerV2 deeplinkHandlerV2Mo820getHandler = mo820getHandler();
        if (deeplinkHandlerV2Mo820getHandler == null || (defaultTag = deeplinkHandlerV2Mo820getHandler.selectTag(context, map)) == null) {
            defaultTag = getDefaultTag();
        }
        String str = getAllTags().get(defaultTag);
        if (str == null) {
            return new Intent();
        }
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.FormatLiveDeeplinkRoute", "forbuint2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        }
        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
            return new Intent();
        }
        if (context == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        } else {
            applicationContext = context;
        }
        Intent intent = new Intent(applicationContext, (Class<?>) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
        DeeplinkHandlerV2 deeplinkHandlerV2Mo820getHandler2 = mo820getHandler();
        if (deeplinkHandlerV2Mo820getHandler2 != null && (bundleBuildExtra = deeplinkHandlerV2Mo820getHandler2.buildExtra(context, map, defaultTag, new IntentWriteProxy(intent))) != null) {
            intent.putExtras(bundleBuildExtra);
        }
        return intent;
    }

    public final void mobEnterFailed(String str, Map<String, ? extends Object> map) {
        String str2;
        String str3;
        String str4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source", "scan");
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, str);
        String str5 = null;
        if (map != null) {
            try {
                Object obj = map.get("format_live_play_id");
                if (obj instanceof String) {
                    str2 = (String) obj;
                } else {
                    str2 = null;
                }
                String str6 = "";
                if (str2 == null) {
                    str2 = "";
                }
                linkedHashMap.put("format_live_play_id", str2);
                Object obj2 = map.get("enter_from");
                if (!(obj2 instanceof String) || (str3 = (String) obj2) == null) {
                    str3 = "";
                }
                linkedHashMap.put("enter_from", str3);
                Object obj3 = map.get("enter_method");
                if ((obj3 instanceof String) && (str4 = (String) obj3) != null) {
                    str6 = str4;
                }
                str5 = (String) linkedHashMap.put("enter_method", str6);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.rou.FormatLiveDeeplinkRoute", "mobEnterFailed", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(str5);
        commonTrace("format_live_tech_enter_room_fail", 0, "", new JSONObject(), new JSONObject(), FormatExtensionKtKt.toJSONObject(linkedHashMap), "0", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("format_live_tech_enter_room_fail", linkedHashMap, "com.ss.android.ugc.aweme.deeplink.route.FormatLiveDeeplinkRoute", "com.ss.android.ugc.aweme.deeplink.route.FormatLiveDeeplinkRoute", "mobEnterFailed", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.IRouteAction
    public Object open(final Context context, String str, Bundle bundle) {
        mobLiveEnter(null);
        if (str != null && context != null) {
            try {
                Uri uri = Uri.parse(str);
                if (!formatCheckRequireParameter(uri)) {
                    mobEnterFailed("fail_reason_require_param_null", null);
                    return Boolean.FALSE;
                }
                final Map<String, Object> paramsFromUri = parseParamsFromUri(uri);
                formatMergeExtraBundle(bundle, paramsFromUri);
                DeeplinkHandlerV2 deeplinkHandlerV2Mo820getHandler = mo820getHandler();
                if (deeplinkHandlerV2Mo820getHandler != null) {
                    Intrinsics.checkNotNull(uri);
                    if (!deeplinkHandlerV2Mo820getHandler.checkSafety(uri, paramsFromUri)) {
                        mobEnterFailed("fail_reason_check_safety", paramsFromUri);
                        return Boolean.FALSE;
                    }
                }
                final Intent buildIntent = formatBuildIntent(paramsFromUri, context);
                try {
                    if (AccountProxyService.userService().isLogin()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, buildIntent);
                        return Boolean.TRUE;
                    }
                    IFormatSDKService formatSDKService = LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
                    if (formatSDKService != null) {
                        formatSDKService.checkUserLogin(context, new C1E0S<C1J3K>() { // from class: X.1B2Y
                            @Override // X.C1E0S
                            public final void onResult(C1J3K c1j3k) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, buildIntent);
                            }

                            @Override // X.C1E0S
                            public final void onFailure(String exception) {
                                Intrinsics.checkNotNullParameter(exception, "exception");
                                this.mobEnterFailed("fail_reason_login_fail", paramsFromUri);
                            }
                        });
                    }
                    return Boolean.TRUE;
                } catch (ActivityNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.FormatLiveDeeplinkRoute", "op", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    mobEnterFailed("fail_reason_other", paramsFromUri);
                    return Boolean.FALSE;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dee.rou.FormatLiveDeeplinkRoute", "op", "java/lang/Exception", ProfileManager.VERSION);
                mobEnterFailed("fail_reason_parse_error", null);
                return Boolean.FALSE;
            }
        }
        mobEnterFailed("fail_reason_ori_param_null", null);
        return Boolean.FALSE;
    }

    private final void commonTrace(String str, int i, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str3, String str4) {
        try {
            IFormatSDKService formatSDKService = LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
            if (formatSDKService != null && formatSDKService.getTraceEnable()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ttlive_");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                String name = LiveTracingMonitor.EventModule.FORMAT_LIVE.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                C929660aBt c929660aBtLIZ = C929670aBu.LIZ(strRelease, name);
                c929660aBtLIZ.LIZLLL = jSONObject3.optString("logid");
                c929660aBtLIZ.LJ = "webcast_client_format_live";
                c929660aBtLIZ.LJIIIIZZ = AccountService.LIZLLL().userService().getCurUser().getUid();
                c929660aBtLIZ.LJII = str3;
                c929660aBtLIZ.LJI = str4;
                c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
                c929660aBtLIZ.LJIIJ = str2;
                TraceMonitor.LJI(c929660aBtLIZ.LIZ(), jSONObject, jSONObject2, jSONObject3);
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.rou.FormatLiveDeeplinkRoute", "commonTrace", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
