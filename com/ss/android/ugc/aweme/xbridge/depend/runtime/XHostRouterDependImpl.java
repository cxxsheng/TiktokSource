package com.ss.android.ugc.aweme.xbridge.depend.runtime;

import X.AbstractC1152630fzW;
import X.C1027220cjF;
import X.C1481960oYh;
import X.C2249061Cth;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.monitor.BulletTracert;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostRouterDepend;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.IAdsUriJumperService;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.task.core.api.ITaskParser;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.xbridge.depend.runtime.XHostRouterDependImpl;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class XHostRouterDependImpl implements IHostRouterDepend {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(992));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(535));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(536));

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostRouterDepend
    public final AbstractC1152630fzW provideRouteOpenExceptionHandler(XContextProviderFactory xContextProviderFactory) {
        return new AbstractC1152630fzW() { // from class: X.0fzN
            @Override // X.AbstractC1152630fzW
            public final boolean LIZIZ(String schema, Map<String, ? extends Object> extraInfo, Context context) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                return false;
            }

            @Override // X.AbstractC1152630fzW
            public final List<XBridgePlatformType> LIZ() {
                return CollectionsKt__CollectionsJVMKt.listOf(XBridgePlatformType.ALL);
            }
        };
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostRouterDepend
    public final List<AbstractC1152630fzW> provideRouteOpenHandlerList(final XContextProviderFactory xContextProviderFactory) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1152630fzW[]{new AbstractC1152630fzW() { // from class: X.0fzM
            @Override // X.AbstractC1152630fzW
            public final List<XBridgePlatformType> LIZ() {
                return CollectionsKt__CollectionsKt.arrayListOf(XBridgePlatformType.ALL);
            }

            @Override // X.AbstractC1152630fzW
            public final boolean LIZIZ(String schema, Map<String, ? extends Object> extraInfo, Context context) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                return C1152690fzc.LIZ(schema, extraInfo, context);
            }
        }, new AbstractC1152630fzW() { // from class: X.0fzL
            @Override // X.AbstractC1152630fzW
            public final List<XBridgePlatformType> LIZ() {
                return CollectionsKt__CollectionsKt.arrayListOf(XBridgePlatformType.ALL);
            }

            @Override // X.AbstractC1152630fzW
            public final boolean LIZIZ(String schema, Map<String, ? extends Object> extraInfo, Context context) {
                ITaskParser taskParser;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
                if (iTaskServiceLJJII != null && (taskParser = iTaskServiceLJJII.getTaskParser()) != null && ITaskParser.DefaultImpls.parseTask$default(taskParser, schema, null, null, 6, null)) {
                    return true;
                }
                return false;
            }
        }, new AbstractC1152630fzW(xContextProviderFactory) { // from class: X.0fza
            public final XContextProviderFactory LIZJ;

            @Override // X.AbstractC1152630fzW
            public final List<XBridgePlatformType> LIZ() {
                return CollectionsKt__CollectionsJVMKt.listOf(XBridgePlatformType.ALL);
            }

            {
                this.LIZJ = xContextProviderFactory;
            }

            @Override // X.AbstractC1152630fzW
            public final boolean LIZIZ(String schema, Map<String, ? extends Object> extraInfo, Context context) throws JSONException {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                if (!Intrinsics.areEqual(extraInfo.get("useSysBrowser"), Boolean.TRUE) || TextUtils.isEmpty(schema)) {
                    return false;
                }
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = schema.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!StringsKt__StringsJVMKt.startsWith$default(lowerCase, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(lowerCase, "https://", false, 2, null)) {
                    if (context == null) {
                        return false;
                    }
                    Object value = this.LIZLLL.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    return ((IAdOpenUtilsService) value).openAdOpenUrl(context, schema, false);
                }
                Context context2 = (Context) C1152650fzY.LIZ(this.LIZJ, Context.class);
                if (context2 != null) {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(schema));
                    intent.addFlags(268435456);
                    intent.addCategory("android.intent.category.BROWSABLE");
                    ResolveInfo resolveInfoResolveActivity = context2.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                    if (resolveInfoResolveActivity != null) {
                        ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                        intent.setClassName(activityInfo.packageName, activityInfo.name);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent);
                        return true;
                    }
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "webview");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", schema);
                jSONObject.put("args", jSONObject2);
                C815780Vsb.LIZIZ(context2, jSONObject);
                return true;
            }
        }, new AbstractC1152630fzW() { // from class: X.0fzV
            @Override // X.AbstractC1152630fzW
            public final List<XBridgePlatformType> LIZ() {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new XBridgePlatformType[]{XBridgePlatformType.LYNX, XBridgePlatformType.WEB});
            }

            @Override // X.AbstractC1152630fzW
            public final boolean LIZIZ(String schema, Map<String, ? extends Object> extraInfo, Context context) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                String strLIZ = C1481960oYh.LIZ(schema, "webcast", extraInfo);
                if (strLIZ != null) {
                    schema = strLIZ;
                }
                boolean zLIZ = C1566600qlD.LIZ(context, schema);
                if (zLIZ && schema.length() > 0) {
                    try {
                        DeepLinkServiceImpl.LIZ().reportChengfengSchema(Uri.parse(schema));
                        return zLIZ;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xb.dep.ru.xho2", "opsc", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                return zLIZ;
            }
        }, new AbstractC1152630fzW(xContextProviderFactory) { // from class: X.0fzQ
            public final XContextProviderFactory LIZJ;

            @Override // X.AbstractC1152630fzW
            public final List<XBridgePlatformType> LIZ() {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new XBridgePlatformType[]{XBridgePlatformType.LYNX, XBridgePlatformType.WEB});
            }

            {
                this.LIZJ = xContextProviderFactory;
            }

            @Override // X.AbstractC1152630fzW
            public final boolean LIZIZ(String schema, Map<String, ? extends Object> extraInfo, Context context) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                if (schema.length() == 0) {
                    return false;
                }
                Uri uri = Uri.parse(schema);
                boolean zAreEqual = Intrinsics.areEqual(uri.getQueryParameter("is_external_router"), ProfileManager.VERSION);
                Context context2 = (Context) C1152650fzY.LIZ(this.LIZJ, Context.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uri:");
                sb.append(uri);
                sb.append(" enableDeeplink:");
                sb.append(zAreEqual);
                C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
                if (StringsKt__StringsJVMKt.startsWith$default(schema, "snssdk", false, 2, null) && (context2 instanceof Activity) && zAreEqual) {
                    Intent intent = new Intent();
                    intent.setData(uri);
                    Activity activity = (Activity) context2;
                    if (activity.getPackageManager().resolveActivity(intent, 0) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }, new AbstractC1152630fzW(xContextProviderFactory) { // from class: X.0fzS
            public final XContextProviderFactory LIZJ;

            @Override // X.AbstractC1152630fzW
            public final List<XBridgePlatformType> LIZ() {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new XBridgePlatformType[]{XBridgePlatformType.WEB, XBridgePlatformType.LYNX});
            }

            {
                this.LIZJ = xContextProviderFactory;
            }

            @Override // X.AbstractC1152630fzW
            public final boolean LIZIZ(String schema, Map<String, ? extends Object> extraInfo, Context context) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                Context context2 = (Context) C1152650fzY.LIZ(this.LIZJ, Context.class);
                if (context2 instanceof Activity) {
                    this.LIZLLL.getClass();
                    return XHostRouterDependImpl.LIZ(context2, schema, extraInfo);
                }
                this.LIZLLL.getClass();
                return XHostRouterDependImpl.LIZ(null, schema, extraInfo);
            }
        }, new AbstractC1152630fzW(xContextProviderFactory) { // from class: X.0fzR
            public final XContextProviderFactory LIZJ;

            @Override // X.AbstractC1152630fzW
            public final List<XBridgePlatformType> LIZ() {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new XBridgePlatformType[]{XBridgePlatformType.LYNX, XBridgePlatformType.WEB});
            }

            {
                this.LIZJ = xContextProviderFactory;
            }

            @Override // X.AbstractC1152630fzW
            public final boolean LIZIZ(String schema, Map<String, ? extends Object> extraInfo, Context context) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                Context context2 = (Context) C1152650fzY.LIZ(this.LIZJ, Context.class);
                if (context2 instanceof Activity) {
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(schema, "aweme", "sslocal", false, 4, (Object) null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("openUrl: ");
                    sb.append(strReplace$default);
                    C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
                    Object value = this.LIZLLL.LIZIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    return ((IAdsUriJumperService) value).startAdsAppActivity(context2, strReplace$default, null);
                }
                return false;
            }
        }});
    }

    public static boolean LIZ(Context context, String str, Map map) {
        if (str != null) {
            Uri uri = Uri.parse(str);
            if (StringsKt__StringsJVMKt.startsWith$default(str, "aweme://aweme/detaillist/", false, 2, null) && uri.isHierarchical()) {
                if (Intrinsics.areEqual(uri.getQueryParameter("load_ecommerce_feed"), ProfileManager.VERSION)) {
                    C1027220cjF.LIZIZ().setECommerceListModel(str);
                } else if (Intrinsics.areEqual(uri.getQueryParameter("load_live_video_hybrid"), ProfileManager.VERSION)) {
                    C1027220cjF.LIZIZ().setCommerceHybridListModel(str);
                }
            }
        }
        String strLIZ = C1481960oYh.LIZ(str, null, map);
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (strLIZ != null) {
                Uri uri2 = Uri.parse(strLIZ);
                if (Intrinsics.areEqual(uri2.getQueryParameter("enable_bullet_trace"), ProfileManager.VERSION)) {
                    BulletSdk.INSTANCE.ensureDefaultBidReady(activity);
                    Uri.Builder builderBuildUpon = uri2.buildUpon();
                    String queryParameter = uri2.getQueryParameter("sdk_type");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    String strInitTimeline = BulletTracert.INSTANCE.initTimeline(strLIZ, "", queryParameter);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String string = builderBuildUpon.appendQueryParameter("__x_session_id", strInitTimeline).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    C2249061Cth.LIZLLL();
                    boolean zLJI = C2249061Cth.LJFF.LJI(activity, string);
                    BulletTracert.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, string, "open_schema_duration");
                    if (zLJI) {
                        return true;
                    }
                }
            }
            C2249061Cth.LIZLLL();
            return C2249061Cth.LJFF.LJI(activity, strLIZ);
        }
        C2249061Cth.LIZLLL();
        return C2249061Cth.LJFF.LJIIJJI(null, strLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015 A[Catch: Exception -> 0x00b5, TryCatch #0 {Exception -> 0x00b5, blocks: (B:4:0x000d, B:12:0x0027, B:14:0x0031, B:19:0x004b, B:23:0x0055, B:25:0x005f, B:27:0x0065, B:29:0x006b, B:31:0x0071, B:33:0x0077, B:34:0x007b, B:36:0x0084, B:38:0x0089, B:39:0x008c, B:41:0x0094, B:43:0x0098, B:45:0x00a1, B:47:0x00a9, B:48:0x00ae, B:7:0x0015, B:9:0x001f), top: B:54:0x000d }] */
    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostRouterDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean closeView(com.bytedance.ies.xbridge.model.context.XContextProviderFactory r9, com.bytedance.ies.xbridge.XBridgePlatformType r10, java.lang.String r11, boolean r12) {
        /*
            r8 = this;
            java.lang.String r4 = "close target activity containerID:"
            java.lang.String r2 = "popup close: containerID："
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r7 = 1
            r6 = 0
            if (r11 == 0) goto L15
            int r0 = r11.length()     // Catch: java.lang.Exception -> Lb5
            if (r0 <= 0) goto L15
            r1 = r11
            goto L27
        L15:
            java.lang.Class<com.bytedance.ies.bullet.core.container.IBulletContainer> r0 = com.bytedance.ies.bullet.core.container.IBulletContainer.class
            java.lang.Object r0 = X.C1152650fzY.LIZ(r9, r0)     // Catch: java.lang.Exception -> Lb5
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = (com.bytedance.ies.bullet.core.container.IBulletContainer) r0     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto L25
            java.lang.String r1 = r0.getSessionId()     // Catch: java.lang.Exception -> Lb5
            if (r1 != 0) goto L27
        L25:
            java.lang.String r1 = ""
        L27:
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r5 = X.C1152650fzY.LIZ(r9, r0)     // Catch: java.lang.Exception -> Lb5
            android.content.Context r5 = (android.content.Context) r5     // Catch: java.lang.Exception -> Lb5
            if (r5 == 0) goto L43
            java.lang.String r0 = O.O.C(r2, r1)     // Catch: java.lang.Exception -> Lb5
            X.C1499270p0c.LIZIZ(r0)     // Catch: java.lang.Exception -> Lb5
            com.ss.android.ugc.aweme.bullet.api.IBulletService r0 = com.ss.android.ugc.aweme.bullet.impl.BulletService.createIBulletServicebyMonsterPlugin(r6)     // Catch: java.lang.Exception -> Lb5
            boolean r0 = r0.close(r5, r1)     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto L43
            return r7
        L43:
            r2 = 2130772683(0x7f0102cb, float:1.7148491E38)
            r1 = 2130772674(0x7f0102c2, float:1.7148473E38)
            if (r11 == 0) goto L94
            int r0 = r11.length()     // Catch: java.lang.Exception -> Lb5
            if (r0 <= 0) goto L94
            r0 = 1
            r3 = 0
            if (r0 == 0) goto L94
            java.lang.Class<com.bytedance.ies.bullet.core.container.IBulletContainer> r0 = com.bytedance.ies.bullet.core.container.IBulletContainer.class
            java.lang.Object r0 = X.C1152650fzY.LIZ(r9, r0)     // Catch: java.lang.Exception -> Lb5
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = (com.bytedance.ies.bullet.core.container.IBulletContainer) r0     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto L7b
            com.bytedance.ies.bullet.core.BulletContext r0 = r0.getBulletContext()     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto L7b
            com.bytedance.ies.bullet.core.IBulletAbility r0 = r0.getIBulletAbility()     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto L7b
            com.bytedance.ies.bullet.core.container.IBulletContainer r0 = r0.getIBulletContainer(r11)     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto L7b
            com.bytedance.ies.bullet.core.BulletContext r0 = r0.getBulletContext()     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto L7b
            android.content.Context r3 = r0.getContext()     // Catch: java.lang.Exception -> Lb5
        L7b:
            java.lang.String r0 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)     // Catch: java.lang.Exception -> Lb5
            android.app.Activity r3 = (android.app.Activity) r3     // Catch: java.lang.Exception -> Lb5
            if (r3 == 0) goto L93
            r3.finish()     // Catch: java.lang.Exception -> Lb5
            if (r12 == 0) goto L8c
            r3.overridePendingTransition(r1, r2)     // Catch: java.lang.Exception -> Lb5
        L8c:
            java.lang.String r0 = r4.concat(r11)     // Catch: java.lang.Exception -> Lb5
            X.C1499270p0c.LIZIZ(r0)     // Catch: java.lang.Exception -> Lb5
        L93:
            return r7
        L94:
            boolean r0 = r5 instanceof android.app.Activity     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto Lb4
            r0 = r5
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Exception -> Lb5
            boolean r0 = r0.isFinishing()     // Catch: java.lang.Exception -> Lb5
            if (r0 != 0) goto Lb3
            r0 = r5
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Exception -> Lb5
            r0.finish()     // Catch: java.lang.Exception -> Lb5
            if (r12 == 0) goto Lae
            android.app.Activity r5 = (android.app.Activity) r5     // Catch: java.lang.Exception -> Lb5
            r5.overridePendingTransition(r1, r2)     // Catch: java.lang.Exception -> Lb5
        Lae:
            java.lang.String r0 = "close current activity"
            X.C1499270p0c.LIZIZ(r0)     // Catch: java.lang.Exception -> Lb5
        Lb3:
            return r7
        Lb4:
            return r6
        Lb5:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.xb.dep.ru.xho1"
            java.lang.String r2 = "clov"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xbridge.depend.runtime.XHostRouterDependImpl.closeView(com.bytedance.ies.xbridge.model.context.XContextProviderFactory, com.bytedance.ies.xbridge.XBridgePlatformType, java.lang.String, boolean):boolean");
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostRouterDepend
    public boolean openSchema(XContextProviderFactory xContextProviderFactory, String schema, Map<String, ? extends Object> extraParams, XBridgePlatformType platformType, Context context) {
        Context context2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(platformType, "platformType");
        List<AbstractC1152630fzW> listProvideRouteOpenHandlerList = provideRouteOpenHandlerList(xContextProviderFactory);
        AbstractC1152630fzW abstractC1152630fzWProvideRouteOpenExceptionHandler = provideRouteOpenExceptionHandler(xContextProviderFactory);
        AbstractC1152630fzW abstractC1152630fzW = null;
        AbstractC1152630fzW abstractC1152630fzW2 = null;
        for (AbstractC1152630fzW abstractC1152630fzW3 : listProvideRouteOpenHandlerList) {
            if (abstractC1152630fzW2 == null) {
                abstractC1152630fzW = abstractC1152630fzW3;
            } else {
                abstractC1152630fzW2.LIZ = abstractC1152630fzW3;
            }
            abstractC1152630fzW3.LIZIZ = abstractC1152630fzWProvideRouteOpenExceptionHandler;
            abstractC1152630fzW2 = abstractC1152630fzW3;
        }
        boolean zLIZIZ = false;
        if (abstractC1152630fzW != null) {
            do {
                if (!abstractC1152630fzW.LIZ().contains(XBridgePlatformType.ALL) && !abstractC1152630fzW.LIZ().contains(platformType)) {
                    abstractC1152630fzW = abstractC1152630fzW.LIZ;
                } else {
                    if (xContextProviderFactory == null) {
                        context2 = null;
                    } else {
                        context2 = (Context) xContextProviderFactory.provideInstance(Context.class);
                    }
                    zLIZIZ = abstractC1152630fzW.LIZIZ(schema, extraParams, context2);
                    if (zLIZIZ) {
                        break;
                    }
                    try {
                        abstractC1152630fzW = abstractC1152630fzW.LIZ;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.xb.ba.ru.dep.ih", "opsc", "java/lang/Throwable", ProfileManager.VERSION);
                        abstractC1152630fzW = abstractC1152630fzW.LIZIZ;
                    }
                }
            } while (abstractC1152630fzW != null);
        }
        return zLIZIZ;
    }
}
