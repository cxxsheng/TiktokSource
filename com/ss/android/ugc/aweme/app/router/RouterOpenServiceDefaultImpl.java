package com.ss.android.ugc.aweme.app.router;

import X.AbstractC1019690cX6;
import X.C1019670cX4;
import X.C1AVK;
import X.C21613419bV;
import X.C896100Yyr;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.campaign_api.api.IFlowerRouterOpenHelper;
import com.ss.android.ugc.aweme.campaign_impl.FlowerRouterOpenHelper;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.List;

/* loaded from: classes47.dex */
public class RouterOpenServiceDefaultImpl implements RouterOpenService {
    public static volatile RouterOpenServiceDefaultImpl j;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;

    public static RouterOpenServiceDefaultImpl LIZ() {
        if (j == null) {
            synchronized (RouterOpenServiceDefaultImpl.class) {
                if (j == null) {
                    j = new RouterOpenServiceDefaultImpl();
                }
            }
        }
        return j;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "RouterOpenServiceDefaultImpl";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    public static boolean LIZIZ(Uri uri) {
        if (uri != null && uri.isHierarchical()) {
            boolean zEquals = TextUtils.equals(uri.getQueryParameter("isAds"), ProfileManager.VERSION);
            if (!zEquals) {
                String queryParameter = uri.getQueryParameter("url");
                if ((queryParameter != null || (queryParameter = uri.getQueryParameter("surl")) != null) && !TextUtils.isEmpty(queryParameter)) {
                    return TextUtils.equals(Uri.parse(queryParameter).getQueryParameter("isAds"), ProfileManager.VERSION);
                }
                return zEquals;
            }
            return zEquals;
        }
        return false;
    }

    public static boolean LIZJ(Uri uri) {
        if (!TextUtils.equals(uri.getQueryParameter("hybrid_sdk_version"), "bullet")) {
            List<String> list = C896100Yyr.LIZ;
            if (!TextUtils.equals("bullet", SchemaUtilsKt.getQueryParameterSafely(uri, "hybrid_router")) || ABManager.getInstance().getIntValue(true, "bullet_router_experiment", 31744, -1) != 1) {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC2249151Ctq
    public final String redirect(String str) {
        if (!TextUtils.isEmpty(str) && (str.startsWith("aweme://webview/") || str.startsWith("aweme://ame/webview/"))) {
            Uri uri = Uri.parse(str);
            if (uri != null && uri.getQueryParameter("rn_schema") != null) {
                return Uri.parse(uri.getQueryParameter("rn_schema")).buildUpon().appendQueryParameter("fallback_url", uri.getQueryParameter("url")).appendQueryParameter("rn_schema", uri.getQueryParameter("rn_schema")).build().toString();
            }
        } else if (!TextUtils.isEmpty(str) && (str.startsWith("http://") || str.startsWith("https://"))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://webview/?url=");
            sb.append(Uri.encode(str));
            str = StringBuilderCache.release(sb);
        }
        if (C21613419bV.LIZ(null, str)) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        String strLIZIZ;
        if (routeIntent != null && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null) {
            iLiveOuterServiceLLLLLLIL.LJJZZIII();
            Uri uri = routeIntent.getUri();
            AbstractC1019690cX6 abstractC1019690cX6 = C1019670cX4.LIZIZ;
            if (abstractC1019690cX6 != null && (strLIZIZ = abstractC1019690cX6.LIZIZ(uri)) != null) {
                routeIntent.setUrl(strLIZIZ);
                return true;
            }
        }
        String url = routeIntent.getUrl();
        if (!TextUtils.isEmpty(url)) {
            Uri uri2 = Uri.parse(url);
            IFlowerRouterOpenHelper iFlowerRouterOpenHelperLJ = FlowerRouterOpenHelper.LJ();
            if (!url.startsWith("aweme://webview/") && !url.startsWith("aweme://webview") && !url.startsWith("aweme://ame/webview/")) {
                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    if (url.startsWith("aweme://reactnative/")) {
                        if (uri2 != null && LIZJ(uri2)) {
                            this.d = true;
                            return true;
                        }
                        this.e = true;
                        return true;
                    }
                    if (TextUtils.equals(uri2.getHost(), "lynxview") && LIZIZ(uri2)) {
                        this.b = true;
                        return true;
                    }
                    if (C1AVK.LIZJ(uri2)) {
                        this.c = true;
                        return true;
                    }
                    if (url.startsWith("aweme://lynxview")) {
                        this.d = true;
                        return true;
                    }
                    IFlowerRouterOpenHelper iFlowerRouterOpenHelperLJ2 = FlowerRouterOpenHelper.LJ();
                    if (iFlowerRouterOpenHelperLJ2 != null && iFlowerRouterOpenHelperLJ2.LIZJ(url)) {
                        this.f = true;
                        return true;
                    }
                    if (TextUtils.equals("checkAppStatus", Uri.parse(url).getAuthority())) {
                        this.g = true;
                        return true;
                    }
                    if (iFlowerRouterOpenHelperLJ != null && iFlowerRouterOpenHelperLJ.LIZIZ(url)) {
                        this.h = true;
                        return true;
                    }
                    if (!TextUtils.equals(ProfileManager.VERSION, uri2.getQueryParameter("caijing_disable_router_match")) && !TextUtils.equals(ProfileManager.VERSION, uri2.getQueryParameter("live_schema_support_activity_penetrate"))) {
                        if (uri2.getAuthority() != null && uri2.getAuthority().equals("webcast_redirect") && BulletService.createIBulletServicebyMonsterPlugin(false).fixWebcastRedirectSmartRouterIssue()) {
                            this.i = true;
                            return true;
                        }
                        if (url.startsWith("sslocal://webview_popup") && BulletService.createIBulletServicebyMonsterPlugin(false).fixOpenSSLocalWebViewPopupIssue()) {
                            this.d = true;
                            return true;
                        }
                        if (url.startsWith("sslocal://lynxview") && BulletService.createIBulletServicebyMonsterPlugin(false).fixOpenSSLocalLynxViewIssue()) {
                            this.d = true;
                            return true;
                        }
                    } else {
                        this.i = true;
                        return true;
                    }
                } else {
                    if (LIZIZ(Uri.parse(url))) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("aweme://webview/?isAds=1&url=");
                        sb.append(Uri.encode(url));
                        routeIntent.setUrl(StringBuilderCache.release(sb));
                        this.b = true;
                        return true;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("aweme://webview/?url=");
                    sb2.append(Uri.encode(url));
                    routeIntent.setUrl(StringBuilderCache.release(sb2));
                    this.e = true;
                    return true;
                }
            } else {
                if (LIZIZ(uri2)) {
                    this.b = true;
                    return true;
                }
                if (C1AVK.LIZJ(uri2)) {
                    this.c = true;
                    return true;
                }
                if (uri2 != null) {
                    if (LIZJ(uri2)) {
                        this.d = true;
                        return true;
                    }
                    if (uri2.getQueryParameter("rn_schema") != null) {
                        String queryParameter = uri2.getQueryParameter("url");
                        Uri.Builder builderBuildUpon = Uri.parse(uri2.getQueryParameter("rn_schema")).buildUpon();
                        builderBuildUpon.appendQueryParameter("fallback_url", queryParameter).appendQueryParameter("rn_schema", uri2.getQueryParameter("rn_schema"));
                        String queryParameter2 = uri2.getQueryParameter("request_page");
                        if (!TextUtils.isEmpty(queryParameter2)) {
                            builderBuildUpon.appendQueryParameter("request_page", queryParameter2);
                        }
                        routeIntent.setUrl(builderBuildUpon.build().toString());
                        return true;
                    }
                    if (uri2.getAuthority() != null && uri2.getAuthority().endsWith("_popup")) {
                        this.d = true;
                        return true;
                    }
                }
                this.e = true;
                return true;
            }
        }
        boolean zLIZ = C21613419bV.LIZ(null, url);
        this.a = zLIZ;
        if (!zLIZ) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e3, code lost:
    
        r7 = "";
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x020c  */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.util.HashMap, java.util.LinkedHashMap] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(android.content.Context r20, com.bytedance.router.RouteIntent r21) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.router.RouterOpenServiceDefaultImpl.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }
}
