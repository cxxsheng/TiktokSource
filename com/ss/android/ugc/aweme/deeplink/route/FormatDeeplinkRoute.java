package com.ss.android.ugc.aweme.deeplink.route;

import X.C1B2X;
import X.C1E0S;
import X.C1J3K;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.bytedance.sdk.xbridge.cn.storage.utils.UserDomainNativeProviderFactory;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes42.dex */
public final class FormatDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C1B2X Companion = new Object() { // from class: X.1B2X
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("format", "com.bytedance.android.formatimpl.enterroom.FormatPlayActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "format";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.1B2V
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "format";
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) {
                long jLongValue;
                String strValueOf;
                Long longOrNull;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                String strLIZ = DeeplinkUtilsKt.LIZ(params, "format_id");
                if (strLIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                Bundle bundle = new Bundle();
                String strLIZ2 = DeeplinkUtilsKt.LIZ(params, "enter_from");
                if (strLIZ2 == null) {
                    strLIZ2 = "";
                }
                bundle.putString("enter_from", strLIZ2);
                String strLIZ3 = DeeplinkUtilsKt.LIZ(params, "enter_method");
                if (strLIZ3 == null) {
                    strLIZ3 = "";
                }
                bundle.putString("enter_method", strLIZ3);
                Bundle bundle2 = new Bundle();
                String strLIZ4 = DeeplinkUtilsKt.LIZ(params, "search_id");
                if (strLIZ4 == null) {
                    strLIZ4 = "";
                }
                bundle2.putString("search_id", strLIZ4);
                String strLIZ5 = DeeplinkUtilsKt.LIZ(params, "pop_up_keyboard");
                if (strLIZ5 == null) {
                    strLIZ5 = "0";
                }
                bundle2.putString("pop_up_keyboard", strLIZ5);
                String strLIZ6 = DeeplinkUtilsKt.LIZ(params, "action_type");
                if (strLIZ6 == null) {
                    strLIZ6 = "";
                }
                bundle2.putString("action_type", strLIZ6);
                String strLIZ7 = DeeplinkUtilsKt.LIZ(params, "search_result_id");
                if (strLIZ7 == null) {
                    strLIZ7 = "";
                }
                bundle2.putString("search_result_id", strLIZ7);
                String strLIZ8 = DeeplinkUtilsKt.LIZ(params, "cache_key");
                if (strLIZ8 == null) {
                    strLIZ8 = "";
                }
                bundle2.putString("cache_key", strLIZ8);
                String strLIZ9 = DeeplinkUtilsKt.LIZ(params, "sayhi_data");
                if (strLIZ9 == null) {
                    strLIZ9 = "";
                }
                bundle2.putString("sayhi_data", strLIZ9);
                String strLIZ10 = DeeplinkUtilsKt.LIZ(params, "business_extra");
                if (strLIZ10 == null) {
                    strLIZ10 = "";
                }
                bundle2.putString("business_extra", strLIZ10);
                String strLIZ11 = DeeplinkUtilsKt.LIZ(params, "log_extra");
                if (strLIZ11 == null) {
                    strLIZ11 = "";
                }
                bundle2.putString("log_extra", strLIZ11);
                String strLIZ12 = DeeplinkUtilsKt.LIZ(params, "cache_key");
                if (strLIZ12 == null) {
                    strLIZ12 = "";
                }
                if (strLIZ12.length() != 0 && context != null) {
                    if (AccountProxyService.userService().isLogin()) {
                        IUserDomainNativeStorage iUserDomainNativeStorageProviderUserDomainNativeStorage = UserDomainNativeProviderFactory.providerUserDomainNativeStorage(context);
                        String curUserId = AccountProxyService.userService().getCurUserId();
                        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                        strValueOf = String.valueOf(iUserDomainNativeStorageProviderUserDomainNativeStorage.getUserDomainStorageItem(curUserId, strLIZ12, "x.getUserDomainStorageItem", "").getThird());
                    } else {
                        strValueOf = String.valueOf(NativeProviderFactory.providerNativeStorage(context).getStorageItem(strLIZ12, "x.getStorageItem", ""));
                    }
                    bundle2.putString("cache_data", strValueOf);
                }
                Bundle bundle3 = new Bundle();
                bundle3.putLong("format_id", jLongValue);
                bundle3.putBundle("format_mob_param", bundle);
                bundle3.putBundle("format_extra_param", bundle2);
                bundle3.putLong("enter_click_time", System.currentTimeMillis());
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

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        if (uri == null) {
            return super.parseParamsFromUri(uri);
        }
        Map<String, Object> linkedHashMap = new LinkedHashMap<>();
        String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "format_id");
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (loaderUtil.isNotNullOrEmpty(queryParameterSafely)) {
            safelyPutValue(linkedHashMap, "format_id", queryParameterSafely);
        }
        String queryParameterSafely2 = RouterServiceKt.getQueryParameterSafely(uri, "enter_from");
        if (loaderUtil.isNotNullOrEmpty(queryParameterSafely2)) {
            safelyPutValue(linkedHashMap, "enter_from", queryParameterSafely2);
        }
        String queryParameterSafely3 = RouterServiceKt.getQueryParameterSafely(uri, "enter_method");
        if (loaderUtil.isNotNullOrEmpty(queryParameterSafely3)) {
            safelyPutValue(linkedHashMap, "enter_method", queryParameterSafely3);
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.for8", "forbuint2", "java/lang/Exception", ProfileManager.VERSION);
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

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.IRouteAction
    public Object open(final Context context, String str, Bundle bundle) {
        if (str != null && context != null) {
            try {
                Uri uri = Uri.parse(str);
                if (!formatCheckRequireParameter(uri)) {
                    return Boolean.FALSE;
                }
                Map<String, Object> paramsFromUri = parseParamsFromUri(uri);
                formatMergeExtraBundle(bundle, paramsFromUri);
                DeeplinkHandlerV2 deeplinkHandlerV2Mo820getHandler = mo820getHandler();
                if (deeplinkHandlerV2Mo820getHandler != null) {
                    Intrinsics.checkNotNull(uri);
                    if (!deeplinkHandlerV2Mo820getHandler.checkSafety(uri, paramsFromUri)) {
                        return Boolean.FALSE;
                    }
                }
                final Intent buildIntent = formatBuildIntent(paramsFromUri, context);
                try {
                    if (AccountProxyService.userService().isLogin()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, buildIntent);
                        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(buildIntent, "format_extra_param");
                        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra == null) {
                            bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = new Bundle();
                        }
                        bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getLong("enter_click_time", -1L);
                        return Boolean.TRUE;
                    }
                    IFormatSDKService formatSDKService = LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
                    if (formatSDKService != null) {
                        formatSDKService.checkUserLogin(context, new C1E0S<C1J3K>() { // from class: X.1B2W
                            @Override // X.C1E0S
                            public final void onFailure(String exception) {
                                Intrinsics.checkNotNullParameter(exception, "exception");
                            }

                            @Override // X.C1E0S
                            public final void onResult(C1J3K c1j3k) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, buildIntent);
                            }
                        });
                    }
                    return Boolean.TRUE;
                } catch (ActivityNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.for8", "op", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return Boolean.FALSE;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dee.rou.for8", "op", "java/lang/Exception", ProfileManager.VERSION);
                return Boolean.FALSE;
            }
        }
        return Boolean.FALSE;
    }
}
