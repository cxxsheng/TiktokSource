package com.ss.android.ugc.aweme.deeplink;

import X.C1BQP;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.ICustomIntentRoute;
import com.bytedance.router.route.IRouteAction;
import com.bytedance.router.route.ISafeRoute;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class BaseDeeplinkRouter implements IRouteAction, ICustomIntentRoute, ISafeRoute {
    public String getDefaultTag() {
        return "";
    }

    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return null;
    }

    public Map<String, String> getAllTags() {
        return MapsKt__MapsKt.emptyMap();
    }

    public List<String> requiredParameterNames() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public Map<String, Object> parseParamsFromUri(Uri uri) {
        return new LinkedHashMap();
    }

    private final boolean checkRequireParameter(Uri uri) {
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

    private final void mergeExtraBundle(Bundle bundle, Map<String, Object> map) {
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

    public final void safelyPutValue(Map<String, Object> map, String key, Object obj) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj == null) {
            return;
        }
        map.put(key, obj);
    }

    public Intent getIntent(Context context, String str, Bundle bundle) {
        if (str == null) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            if (!checkRequireParameter(uri)) {
                return null;
            }
            Map<String, Object> paramsFromUri = parseParamsFromUri(uri);
            mergeExtraBundle(bundle, paramsFromUri);
            DeeplinkHandlerV2 deeplinkHandlerV2Mo820getHandler = mo820getHandler();
            if (deeplinkHandlerV2Mo820getHandler != null) {
                Intrinsics.checkNotNull(uri);
                if (!deeplinkHandlerV2Mo820getHandler.checkSafety(uri, paramsFromUri)) {
                    return null;
                }
            }
            return INVOKEVIRTUAL_com_ss_android_ugc_aweme_deeplink_BaseDeeplinkRouter_com_ss_android_ugc_aweme_lancet_BaseDeeplinkRouterLancet_buildIntentLancet(this, str, paramsFromUri, context);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.bas30", "gint2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public Intent buildIntent(String url, Map<String, ? extends Object> paramsMap, Context context) {
        String defaultTag;
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Context applicationContext;
        Bundle bundleBuildExtra;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        DeeplinkHandlerV2 deeplinkHandlerV2Mo820getHandler = mo820getHandler();
        if (deeplinkHandlerV2Mo820getHandler == null || (defaultTag = deeplinkHandlerV2Mo820getHandler.selectTag(context, paramsMap)) == null) {
            defaultTag = getDefaultTag();
        }
        String str = getAllTags().get(defaultTag);
        if (str == null) {
            return new Intent();
        }
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.bas30", "buint2", "java/lang/Exception", ProfileManager.VERSION);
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
        if (deeplinkHandlerV2Mo820getHandler2 != null && (bundleBuildExtra = deeplinkHandlerV2Mo820getHandler2.buildExtra(context, paramsMap, defaultTag, new IntentWriteProxy(intent))) != null) {
            intent.putExtras(bundleBuildExtra);
        }
        return intent;
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        if (str == null) {
            return Boolean.FALSE;
        }
        try {
            Uri uri = Uri.parse(str);
            if (!checkRequireParameter(uri)) {
                return Boolean.FALSE;
            }
            Map<String, Object> paramsFromUri = parseParamsFromUri(uri);
            mergeExtraBundle(bundle, paramsFromUri);
            DeeplinkHandlerV2 deeplinkHandlerV2Mo820getHandler = mo820getHandler();
            if (deeplinkHandlerV2Mo820getHandler != null) {
                Intrinsics.checkNotNull(uri);
                if (!deeplinkHandlerV2Mo820getHandler.checkSafety(uri, paramsFromUri)) {
                    return Boolean.FALSE;
                }
            }
            Intent intentINVOKEVIRTUAL_com_ss_android_ugc_aweme_deeplink_BaseDeeplinkRouter_com_ss_android_ugc_aweme_lancet_BaseDeeplinkRouterLancet_buildIntentLancet = INVOKEVIRTUAL_com_ss_android_ugc_aweme_deeplink_BaseDeeplinkRouter_com_ss_android_ugc_aweme_lancet_BaseDeeplinkRouterLancet_buildIntentLancet(this, str, paramsFromUri, context);
            if (context != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentINVOKEVIRTUAL_com_ss_android_ugc_aweme_deeplink_BaseDeeplinkRouter_com_ss_android_ugc_aweme_lancet_BaseDeeplinkRouterLancet_buildIntentLancet);
                } catch (ActivityNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.bas30", "op", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return Boolean.FALSE;
                }
            }
            return Boolean.TRUE;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dee.bas30", "op", "java/lang/Exception", ProfileManager.VERSION);
            return Boolean.FALSE;
        }
    }

    public static Intent INVOKEVIRTUAL_com_ss_android_ugc_aweme_deeplink_BaseDeeplinkRouter_com_ss_android_ugc_aweme_lancet_BaseDeeplinkRouterLancet_buildIntentLancet(BaseDeeplinkRouter baseDeeplinkRouter, String str, Map map, Context context) {
        Intent intentBuildIntent = baseDeeplinkRouter.buildIntent(str, map, context);
        try {
            C1BQP.LJIIJ(intentBuildIntent, Uri.parse(str), "BaseDeeplinkRouter_");
            return intentBuildIntent;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.bas30", "INVOKEVIRTUAL_com_ss_android_ugc_aweme_deeplink_BaseDeeplinkRouter_com_ss_android_ugc_aweme_lancet_BaseDeeplinkRouterLancet_buildIntentLancet", "java/lang/Throwable", ProfileManager.VERSION);
            return intentBuildIntent;
        }
    }
}
