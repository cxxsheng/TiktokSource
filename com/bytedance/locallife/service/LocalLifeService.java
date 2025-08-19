package com.bytedance.locallife.service;

import X.C1030250co8;
import X.C1095550eVS;
import X.C1334300kiX;
import X.C1489230okQ;
import X.C1494140osL;
import X.C1494405mN;
import X.C16BG;
import X.C1916870zsA;
import X.C207672168d;
import X.C20781716Ds;
import X.C412020Fyv;
import X.C412030Fyw;
import X.C979730bUe;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.AwemeLocalLifeSdk;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.interceptor.GoodsDetailRouterInterceptor;
import com.bytedance.locallife.interceptor.PoiQuickPageRouterInterceptor;
import com.bytedance.locallife.sdk.LocalLifeSdk;
import com.bytedance.locallife.service.ILocalLifeService;
import com.bytedance.locallife.service.LocalLifeRateService;
import com.bytedance.locallife.service.LocalLifeService;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.screenshot.PoiScreenshotType;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class LocalLifeService implements ILocalLifeService {
    public static volatile LocalLifeService LIZ;

    public static LocalLifeService LIZJ() {
        if (LIZ == null) {
            synchronized (LocalLifeService.class) {
                if (LIZ == null) {
                    LIZ = new LocalLifeService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.locallife.service.ILocalLifeService
    public final void LJIIIIZZ() {
        AwemeLocalLifeSdk.LIZ();
    }

    @Override // com.bytedance.locallife.service.ILocalLifeService
    public final void LJIIJJI() {
        AwemeLocalLifeSdk.LIZ();
    }

    @Override // com.bytedance.locallife.service.ILocalLifeService
    public final void LJIIL() {
        AwemeLocalLifeSdk.LIZ();
    }

    @Override // com.bytedance.locallife.service.ILocalLifeService
    public final void LJIILIIL() {
        AwemeLocalLifeSdk.LIZ();
    }

    @Override // com.bytedance.locallife.service.ILocalLifeService
    public final void getCommonService() {
        AwemeLocalLifeSdk.LIZ();
    }

    @Override // com.bytedance.locallife.service.ILocalLifeService
    public final boolean isInitialized() {
        boolean z = LocalLifeSdk.LIZ;
        return LocalLifeSdk.LIZIZ;
    }

    @Override // com.bytedance.locallife.service.ILocalLifeService
    public final void init() {
        if (C1489230okQ.LIZ()) {
            AwemeLocalLifeSdk.LIZ();
        }
    }

    public static ILocalLifeService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocalLifeService.class, false);
        if (serviceFromMap != null) {
            return (ILocalLifeService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.bytedance.locallife.service.ILocalLifeService
    public final List<IInterceptor> LJIILJJIL() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new IInterceptor[]{new IInterceptor() { // from class: X.1685
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "PoiBackToPageInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            /* JADX WARN: Removed duplicated region for block: B:5:0x0004  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0008 A[PHI: r3
              0x0008: PHI (r3v5 java.lang.String) = (r3v1 java.lang.String), (r3v6 java.lang.String) binds: [B:15:0x001c, B:6:0x0005] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.router.interceptor.IInterceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean matchInterceptRules(com.bytedance.router.RouteIntent r6) {
                /*
                    r5 = this;
                    r4 = 0
                    if (r6 == 0) goto L4
                    goto Lc
                L4:
                    r3 = r4
                    if (r6 == 0) goto L8
                    goto L18
                L8:
                    r2 = r4
                    if (r6 == 0) goto L36
                    goto L24
                Lc:
                    android.net.Uri r1 = r6.getUri()     // Catch: java.lang.Exception -> L4c
                    if (r1 == 0) goto L4
                    java.lang.String r0 = "life_launch_mode"
                    java.lang.String r3 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L4c
                L18:
                    android.net.Uri r1 = r6.getUri()     // Catch: java.lang.Exception -> L4c
                    if (r1 == 0) goto L8
                    java.lang.String r0 = "life_bdx_tag"
                    java.lang.String r2 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L4c
                L24:
                    android.net.Uri r1 = r6.getUri()     // Catch: java.lang.Exception -> L4c
                    if (r1 == 0) goto L36
                    java.lang.String r0 = "fun_go_back"
                    java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L4c
                    if (r0 == 0) goto L36
                    java.lang.Integer r4 = kotlin.text.StringsKt.toIntOrNull(r0)     // Catch: java.lang.Exception -> L4c
                L36:
                    boolean r0 = X.C028N.LIZ(r3)     // Catch: java.lang.Exception -> L4c
                    if (r0 == 0) goto L5b
                    boolean r0 = X.C028N.LIZ(r2)     // Catch: java.lang.Exception -> L4c
                    if (r0 == 0) goto L5b
                    if (r4 == 0) goto L5b
                    int r1 = r4.intValue()     // Catch: java.lang.Exception -> L4c
                    r0 = 1
                    if (r0 != r1) goto L5b
                    return r0
                L4c:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.lo.int2.poi101"
                    java.lang.String r2 = "matintrul1"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r4)
                L5b:
                    r0 = 0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1685.matchInterceptRules(com.bytedance.router.RouteIntent):boolean");
            }

            /* JADX WARN: Removed duplicated region for block: B:5:0x0004  */
            @Override // com.bytedance.router.interceptor.IInterceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onInterceptRoute(android.content.Context r6, com.bytedance.router.RouteIntent r7) {
                /*
                    r5 = this;
                    r3 = 0
                    if (r7 == 0) goto L4
                    goto L8
                L4:
                    r2 = r3
                    if (r7 == 0) goto L20
                    goto L14
                L8:
                    android.net.Uri r1 = r7.getUri()     // Catch: java.lang.Exception -> L2e
                    if (r1 == 0) goto L4
                    java.lang.String r0 = "life_launch_mode"
                    java.lang.String r2 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L2e
                L14:
                    android.net.Uri r1 = r7.getUri()     // Catch: java.lang.Exception -> L2e
                    if (r1 == 0) goto L20
                    java.lang.String r0 = "life_bdx_tag"
                    java.lang.String r3 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L2e
                L20:
                    com.bytedance.locallife.service.ILocalLifeService r0 = com.bytedance.locallife.service.LocalLifeService.LIZIZ()     // Catch: java.lang.Exception -> L2e
                    r0.LJIIIIZZ()     // Catch: java.lang.Exception -> L2e
                    X.0zVk r0 = X.C1902970zVk.LIZ
                    r0.LIZLLL(r3, r2)     // Catch: java.lang.Exception -> L2e
                    r0 = 1
                    return r0
                L2e:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.lo.int2.poi101"
                    java.lang.String r2 = "ointrou"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r4)
                    r0 = 0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1685.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
            }
        }, new PoiQuickPageRouterInterceptor(), new IInterceptor() { // from class: X.0zeA
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "PoiDetailInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r1
              0x000d: PHI (r1v4 java.lang.String) = (r1v0 java.lang.String), (r1v5 java.lang.String) binds: [B:7:0x000b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.router.interceptor.IInterceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean matchInterceptRules(com.bytedance.router.RouteIntent r6) {
                /*
                    r5 = this;
                    java.lang.String r4 = ""
                    if (r6 == 0) goto La
                    java.lang.String r1 = r6.getHost()
                    if (r1 != 0) goto Ld
                La:
                    r1 = r4
                    if (r6 == 0) goto L14
                Ld:
                    java.lang.String r0 = r6.getPath()
                    if (r0 == 0) goto L14
                    r4 = r0
                L14:
                    java.lang.String r0 = "poi"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    r3 = 0
                    if (r0 == 0) goto L3a
                    r2 = 2
                    r1 = 0
                    java.lang.String r0 = "/detail"
                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r4, r0, r3, r2, r1)
                    if (r0 == 0) goto L3a
                    long r2 = android.os.SystemClock.elapsedRealtime()
                    if (r6 == 0) goto L38
                    android.content.Intent r1 = r6.getExtra()
                    if (r1 == 0) goto L38
                    java.lang.String r0 = "activity_create_timestamp"
                    r1.putExtra(r0, r2)
                L38:
                    r0 = 1
                    return r0
                L3a:
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1908190zeA.matchInterceptRules(com.bytedance.router.RouteIntent):boolean");
            }

            /* JADX WARN: Code restructure failed: missing block: B:134:0x00d1, code lost:
            
                continue;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:114:0x0287  */
            /* JADX WARN: Removed duplicated region for block: B:117:0x029b  */
            /* JADX WARN: Removed duplicated region for block: B:85:0x018e  */
            /* JADX WARN: Type inference failed for: r2v4, types: [T, com.ss.android.ugc.aweme.poi.model.PoiBundle] */
            @Override // com.bytedance.router.interceptor.IInterceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onInterceptRoute(android.content.Context r21, com.bytedance.router.RouteIntent r22) {
                /*
                    Method dump skipped, instructions count: 669
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1908190zeA.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
            }
        }, new C979730bUe(), new C16BG(), new C1494405mN(), new C207672168d(), new C1334300kiX(), new GoodsDetailRouterInterceptor(), new C1916870zsA(), new IInterceptor() { // from class: X.0zs2
            public Long a;

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "UgcRateListInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x000d A[PHI: r1
              0x000d: PHI (r1v4 java.lang.String) = (r1v0 java.lang.String), (r1v5 java.lang.String) binds: [B:7:0x000b, B:5:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.router.interceptor.IInterceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean matchInterceptRules(com.bytedance.router.RouteIntent r6) {
                /*
                    r5 = this;
                    java.lang.String r4 = ""
                    if (r6 == 0) goto La
                    java.lang.String r1 = r6.getHost()
                    if (r1 != 0) goto Ld
                La:
                    r1 = r4
                    if (r6 == 0) goto L14
                Ld:
                    java.lang.String r0 = r6.getPath()
                    if (r0 == 0) goto L14
                    r4 = r0
                L14:
                    java.lang.String r0 = "poi"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    r3 = 0
                    if (r0 == 0) goto L4a
                    java.lang.String r0 = "/ugc/rate/list"
                    r2 = 2
                    r1 = 0
                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r4, r0, r3, r2, r1)
                    if (r0 != 0) goto L2f
                    java.lang.String r0 = "/extra/ugc"
                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r4, r0, r3, r2, r1)
                    if (r0 == 0) goto L4a
                L2f:
                    long r0 = android.os.SystemClock.elapsedRealtime()
                    java.lang.Long r0 = java.lang.Long.valueOf(r0)
                    r5.a = r0
                    if (r6 == 0) goto L48
                    android.content.Intent r2 = r6.getExtra()
                    if (r2 == 0) goto L48
                    java.lang.String r1 = "activity_create_timestamp"
                    java.lang.Long r0 = r5.a
                    r2.putExtra(r1, r0)
                L48:
                    r0 = 1
                    return r0
                L4a:
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1916790zs2.matchInterceptRules(com.bytedance.router.RouteIntent):boolean");
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                String originUrl;
                int value;
                String string;
                Intent extra;
                Bundle extras;
                HashMap<String, String> map;
                String strReplace;
                String str;
                String host;
                String path;
                String originUrl2;
                String strReplace2;
                Integer intOrNull;
                if (context == null) {
                    return false;
                }
                C1916800zs3.LJ();
                C1916800zs3.LIZJ();
                C1916800zs3.LIZ();
                if (routeIntent != null) {
                    originUrl = routeIntent.getOriginUrl();
                } else {
                    originUrl = null;
                }
                Uri uri = Uri.parse(originUrl);
                String queryParameter = uri.getQueryParameter("scene_type");
                if (queryParameter != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null) {
                    value = intOrNull.intValue();
                } else {
                    value = UgcSceneType.POI_UGC_LIST.getValue();
                }
                if (!C1490410omK.LIZ(Integer.valueOf(value)) && !C1490380omH.LIZ(Integer.valueOf(value)) && !C1490400omJ.LIZ(Integer.valueOf(value))) {
                    return false;
                }
                if (C028N.LIZ(uri.getQueryParameter("ugc_mob_params"))) {
                    string = uri.getQueryParameter("ugc_mob_params");
                } else if (routeIntent == null || (extra = routeIntent.getExtra()) == null || (extras = extra.getExtras()) == null || (string = extras.getString("ugc_mob_params")) == null) {
                    string = "";
                }
                try {
                    map = (HashMap) C01ZP.LIZIZ(new JSONObject(string));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.int2.ugc1", "ointrou", "java/lang/Exception", ProfileManager.VERSION);
                    map = new HashMap<>();
                }
                map.put("page_name", "poi_comment_list_page");
                if (value == UgcSceneType.STAFF.getValue()) {
                    map.put("page_name", "personal_comment_list_page");
                }
                String queryParameter2 = uri.getQueryParameter("enter_from");
                if (C028N.LIZ(queryParameter2)) {
                    map.put("enter_from", String.valueOf(queryParameter2));
                }
                String string2 = "0";
                if (routeIntent != null && (originUrl2 = routeIntent.getOriginUrl()) != null && (strReplace2 = StringsKt__StringsJVMKt.replace(originUrl2, "true", ProfileManager.VERSION, true)) != null) {
                    strReplace = StringsKt__StringsJVMKt.replace(strReplace2, "false", "0", true);
                } else {
                    strReplace = null;
                }
                Uri uri2 = Uri.parse(strReplace);
                Uri.Builder builderBuildUpon = uri2.buildUpon();
                builderBuildUpon.clearQuery();
                if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                builderBuildUpon.appendQueryParameter("location_permission", str);
                try {
                    Keva repo = Keva.getRepo("poi_keva_native_module");
                    if (C028N.LIZ(repo.getString("poi-rate-show-rate-digg-hint", ""))) {
                        string2 = repo.getString("poi-rate-show-rate-digg-hint", ProfileManager.VERSION);
                    } else if (!HostServiceUtilsKt.LJJJJZ().getBoolean("poi_repo", "has_show_digg_tip", false)) {
                        string2 = ProfileManager.VERSION;
                    }
                    builderBuildUpon.appendQueryParameter("show_rate_digg_hint", string2);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.lo.int2.ugc1", "ointrou", "java/lang/Exception", ProfileManager.VERSION);
                }
                builderBuildUpon.appendQueryParameter("need_show_tags", ProfileManager.VERSION);
                if (routeIntent != null) {
                    host = routeIntent.getHost();
                } else {
                    host = null;
                }
                if (Intrinsics.areEqual(host, "poi") && (path = routeIntent.getPath()) != null && StringsKt__StringsJVMKt.startsWith$default(path, "/extra/ugc", false, 2, null)) {
                    builderBuildUpon.appendQueryParameter("highlight_top_rate", ProfileManager.VERSION);
                    builderBuildUpon.appendQueryParameter("scene_type", String.valueOf(UgcSceneType.POI_UGC_LIST.getValue()));
                }
                Set<String> queryParameterNames = uri2.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str2 : queryParameterNames) {
                    if (Intrinsics.areEqual(str2, "id")) {
                        builderBuildUpon.appendQueryParameter("poi_id", uri2.getQueryParameter("id"));
                    } else if (Intrinsics.areEqual(str2, "ugc_mob_params")) {
                        builderBuildUpon.appendQueryParameter("ugc_mob_params", GsonProtectorUtils.toJson(GsonUtil.getGson(), map));
                    } else {
                        builderBuildUpon.appendQueryParameter(str2, uri2.getQueryParameter(str2));
                    }
                }
                String string3 = builderBuildUpon.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                ILocalLifeService iLocalLifeServiceLIZIZ = LocalLifeService.LIZIZ();
                if (iLocalLifeServiceLIZIZ != null) {
                    iLocalLifeServiceLIZIZ.LJIIJJI();
                    LocalLifeRateService.LIZ.LIZ(context, string3, this.a, map, value);
                    return true;
                }
                return true;
            }
        }, new C1030250co8()});
    }

    @Override // com.bytedance.locallife.service.ILocalLifeService
    public final boolean LJII(PoiScreenshotType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C1494140osL.LIZ[type.ordinal()];
        if ((i != 1 && i != 2) || ((ArrayList) C1095550eVS.LIZ).isEmpty()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    @Override // com.bytedance.locallife.service.ILocalLifeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(boolean r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L74
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r2 = r0.getCurrentActivity()
            boolean r0 = r2 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L62
            androidx.fragment.app.FragmentActivity r2 = (androidx.fragment.app.FragmentActivity) r2
        Le:
            if (r2 == 0) goto L62
            androidx.fragment.app.FragmentManager r0 = r2.getSupportFragmentManager()
            java.util.List r0 = r0.getFragments()
            int r1 = r0.size()
            r0 = 1
            if (r1 <= r0) goto L6e
            androidx.fragment.app.FragmentManager r0 = r2.getSupportFragmentManager()
            java.util.List r0 = r0.getFragments()
            java.lang.String r1 = "getFragments(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            boolean r0 = r0 instanceof X.DialogInterfaceOnCancelListenerC1334380kif
            if (r0 == 0) goto L6e
            androidx.fragment.app.FragmentManager r0 = r2.getSupportFragmentManager()
            java.util.List r0 = r0.getFragments()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Object r1 = kotlin.collections.CollectionsKt.lastOrNull(r0)
            boolean r0 = r1 instanceof X.DialogInterfaceOnCancelListenerC1334380kif
            if (r0 == 0) goto L62
            X.0kif r1 = (X.DialogInterfaceOnCancelListenerC1334380kif) r1
            if (r1 == 0) goto L62
            com.bytedance.locallife.dito.core.DialogWithWindowVisibility r3 = r1.getDialog()
            if (r3 == 0) goto L62
            android.view.KeyEvent r2 = new android.view.KeyEvent
            r1 = 0
            r0 = 4
            r2.<init>(r1, r0)
            boolean r0 = r3.dispatchKeyEvent(r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L60:
            if (r0 != 0) goto L6d
        L62:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r0.getCurrentActivity()
            if (r0 == 0) goto L6d
            r0.onBackPressed()
        L6d:
            return
        L6e:
            r2.onBackPressed()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L60
        L74:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r2 = r0.getCurrentActivity()
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.base.activity.AmeSSActivity
            if (r0 == 0) goto L62
            androidx.fragment.app.FragmentActivity r2 = (androidx.fragment.app.FragmentActivity) r2
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.service.LocalLifeService.LJI(boolean):void");
    }

    @Override // com.bytedance.locallife.service.ILocalLifeService
    public final String LIZ(String str, String paramsValue) {
        Intrinsics.checkNotNullParameter(paramsValue, "paramsValue");
        return C20781716Ds.LIZ(str, paramsValue);
    }

    @Override // com.bytedance.locallife.service.ILocalLifeService
    public final void LJIIJ(String sessionId, ConcurrentHashMap concurrentHashMap) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C412020Fyv c412020FyvLIZ = C412030Fyw.LIZ(sessionId);
        if (c412020FyvLIZ != null) {
            c412020FyvLIZ.LIZIZ(null, concurrentHashMap);
        }
    }

    @Override // com.bytedance.locallife.service.ILocalLifeService
    public final void LJIIIZ(Uri uri, String str, Function1<? super String, Unit> saveKey) {
        Intrinsics.checkNotNullParameter(saveKey, "saveKey");
        C20781716Ds.LIZIZ(uri, str, saveKey);
    }
}
