package com.ss.android.ugc.aweme.deeplink.route;

import X.C1251120iYN;
import X.C1251150iYQ;
import X.C1271800j5j;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS94S1300000_27;

/* loaded from: classes21.dex */
public final class ShareCommandRoute extends BaseDeeplinkRouter {
    public static final C1271800j5j Companion = new Object() { // from class: X.0j5j
    };

    private final Bundle generateBackFlowParams() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("backflow_check_isdeeplink", false);
        bundle.putBoolean("backflow_check_iscanshow", false);
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parseParamsFromUri uri --------------------");
        sb.append(uri);
        CrashlyticsWrapper.log("ShareCommandRoute", StringBuilderCache.release(sb));
        if (uri == null) {
            return super.parseParamsFromUri(uri);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        safelyPutValue(linkedHashMap, MiPushCommandMessage.KEY_COMMAND, uri.getQueryParameter(MiPushCommandMessage.KEY_COMMAND));
        String queryParameter = uri.getQueryParameter("enter_from");
        String str = "";
        if (queryParameter == null) {
            queryParameter = "";
        }
        safelyPutValue(linkedHashMap, "enter_from", queryParameter);
        String queryParameter2 = uri.getQueryParameter("startfrom");
        if (queryParameter2 != null) {
            str = queryParameter2;
        }
        safelyPutValue(linkedHashMap, "startfrom", str);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.ICustomIntentRoute
    public Intent getIntent(Context context, String str, Bundle bundle) {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("----------------------getIntent url,LaunchInfoManager.currentLaunchInfo?.isColdLaunch() ");
        C1251120iYN c1251120iYN = C1251150iYQ.LIZLLL;
        if (c1251120iYN != null) {
            boolValueOf = Boolean.valueOf(c1251120iYN.LIZJ);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        CrashlyticsWrapper.log("ShareCommandRoute", StringBuilderCache.release(sb));
        C1251120iYN c1251120iYN2 = C1251150iYQ.LIZLLL;
        if (c1251120iYN2 != null && !c1251120iYN2.LIZJ) {
            open(context, str, bundle);
            return null;
        }
        BizDegradeStrategy.LIZLLL("share_command_route", new ALambdaS94S1300000_27(this, context, str, bundle, 2));
        return null;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open url----------------------- ");
        sb.append(str);
        CrashlyticsWrapper.log("ShareCommandRoute", StringBuilderCache.release(sb));
        if (StringExtKt.isNotNullOrEmpty(str)) {
            try {
                Map<String, Object> paramsFromUri = parseParamsFromUri(Uri.parse(str));
                Object obj = paramsFromUri.get(MiPushCommandMessage.KEY_COMMAND);
                if (obj == null) {
                    obj = "";
                }
                Object obj2 = paramsFromUri.get("startfrom");
                if (obj2 == null) {
                    obj2 = paramsFromUri.get("enter_from");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("open command ");
                sb2.append(obj);
                sb2.append(" enterFrom ");
                sb2.append(obj2);
                CrashlyticsWrapper.log("ShareCommandRoute", StringBuilderCache.release(sb2));
                Bundle bundleGenerateBackFlowParams = generateBackFlowParams();
                bundleGenerateBackFlowParams.putBoolean("support_read_clipboard", false);
                bundleGenerateBackFlowParams.putString("backflow_check_clipmassage", obj.toString());
                bundleGenerateBackFlowParams.putString("enter_from", String.valueOf(obj2));
                ShareProxyService.shareService().runBackFlow(bundleGenerateBackFlowParams, null);
                return Boolean.TRUE;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.sha148", "op", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return Boolean.FALSE;
    }
}
