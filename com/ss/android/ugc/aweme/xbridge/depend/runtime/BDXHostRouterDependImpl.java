package com.ss.android.ugc.aweme.xbridge.depend.runtime;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.runtime.depend.AbsRouteOpenHandler;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostRouterDepend;
import com.bytedance.sdk.xbridge.cn.utils.UGLogger;
import com.ss.android.ugc.aweme.app.IAdsUriJumperService;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.task.core.api.ITaskParser;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXHostRouterDependImpl;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes19.dex */
public class BDXHostRouterDependImpl implements IHostRouterDepend {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(991));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(533));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(534));
    public final List<String> LIZLLL = CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.main.MainActivity");

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostRouterDepend
    public final AbsRouteOpenHandler provideRouteOpenExceptionHandler(IBDXBridgeContext iBDXBridgeContext) {
        return new AbsRouteOpenHandler() { // from class: X.0fzT
            @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.AbsRouteOpenHandler
            public final boolean openSchema(String schema, Map<String, ? extends Object> extraInfo, Context context) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                return false;
            }
        };
    }

    public final boolean LIZ(Context context) {
        String name = context.getClass().getName();
        UGLogger uGLogger = UGLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check main activity, clsName = ");
        sb.append(name);
        uGLogger.i("BulletSdk", StringBuilderCache.release(sb), null, null, null);
        return this.LIZLLL.contains(name);
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostRouterDepend
    public final List<AbsRouteOpenHandler> provideRouteOpenHandlerList(final IBDXBridgeContext iBDXBridgeContext) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbsRouteOpenHandler[]{new AbsRouteOpenHandler(iBDXBridgeContext) { // from class: X.0fzJ
            public final IBDXBridgeContext LIZJ;

            {
                this.LIZJ = iBDXBridgeContext;
            }

            @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.AbsRouteOpenHandler
            public final boolean openSchema(String schema, Map<String, ? extends Object> extraInfo, Context context) {
                boolean z;
                String containerID;
                String callId;
                ITaskParser taskParser;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
                if (iTaskServiceLJJII != null && (taskParser = iTaskServiceLJJII.getTaskParser()) != null && ITaskParser.DefaultImpls.parseTask$default(taskParser, schema, null, null, 6, null)) {
                    z = true;
                } else {
                    z = false;
                }
                UGLogger uGLogger = UGLogger.INSTANCE;
                Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("isDouyinLite", Boolean.FALSE), TuplesKt.to("success", Boolean.valueOf(z)));
                UGLogger.Context context2 = new UGLogger.Context();
                IBDXBridgeContext iBDXBridgeContext2 = this.LIZJ;
                String str = "";
                if (iBDXBridgeContext2 == null || (containerID = iBDXBridgeContext2.getContainerID()) == null) {
                    containerID = "";
                }
                context2.pushStage("session_id", containerID);
                IBDXBridgeContext iBDXBridgeContext3 = this.LIZJ;
                if (iBDXBridgeContext3 != null && (callId = iBDXBridgeContext3.getCallId()) != null) {
                    str = callId;
                }
                context2.pushStage("callId", str);
                uGLogger.i("BulletSdk", "CampaignTaskServiceHandler result", "BridgeProcessing", mapMapOf, context2);
                return z;
            }
        }, new AbsRouteOpenHandler(iBDXBridgeContext) { // from class: X.0fzK
            public final IBDXBridgeContext LIZJ;

            {
                this.LIZJ = iBDXBridgeContext;
            }

            @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.AbsRouteOpenHandler
            public final boolean openSchema(String schema, Map<String, ? extends Object> extraInfo, Context context) throws JSONException {
                String containerID;
                String callId;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                boolean zLIZ = C1152690fzc.LIZ(schema, extraInfo, context);
                UGLogger uGLogger = UGLogger.INSTANCE;
                Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("success", Boolean.valueOf(zLIZ)));
                UGLogger.Context context2 = new UGLogger.Context();
                IBDXBridgeContext iBDXBridgeContext2 = this.LIZJ;
                String str = "";
                if (iBDXBridgeContext2 == null || (containerID = iBDXBridgeContext2.getContainerID()) == null) {
                    containerID = "";
                }
                context2.pushStage("session_id", containerID);
                IBDXBridgeContext iBDXBridgeContext3 = this.LIZJ;
                if (iBDXBridgeContext3 != null && (callId = iBDXBridgeContext3.getCallId()) != null) {
                    str = callId;
                }
                context2.pushStage("callId", str);
                uGLogger.i("BulletSdk", "BulletOptBDXRouterHandler result", "BridgeProcessing", mapMapOf, context2);
                return zLIZ;
            }
        }, new AbsRouteOpenHandler(iBDXBridgeContext) { // from class: X.0fzb
            public final IBDXBridgeContext LIZJ;

            {
                this.LIZJ = iBDXBridgeContext;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0179  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x01ac  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x01ba  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x01c1  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x01cb  */
            /* JADX WARN: Removed duplicated region for block: B:85:0x01d0  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x01ec  */
            /* JADX WARN: Removed duplicated region for block: B:96:0x01ff  */
            /* JADX WARN: Removed duplicated region for block: B:98:0x0215  */
            @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.AbsRouteOpenHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean openSchema(java.lang.String r21, java.util.Map<java.lang.String, ? extends java.lang.Object> r22, android.content.Context r23) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 642
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1152680fzb.openSchema(java.lang.String, java.util.Map, android.content.Context):boolean");
            }
        }, new AbsRouteOpenHandler(iBDXBridgeContext) { // from class: X.0fzU
            public final IBDXBridgeContext LIZJ;

            {
                this.LIZJ = iBDXBridgeContext;
            }

            @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.AbsRouteOpenHandler
            public final boolean openSchema(String schema, Map<String, ? extends Object> extraInfo, Context context) {
                String containerID;
                String callId;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                String strLIZ = C1481960oYh.LIZ(schema, "webcast", extraInfo);
                if (strLIZ != null) {
                    schema = strLIZ;
                }
                boolean zLIZ = C1566600qlD.LIZ(context, schema);
                UGLogger uGLogger = UGLogger.INSTANCE;
                Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("success", Boolean.valueOf(zLIZ)));
                UGLogger.Context context2 = new UGLogger.Context();
                IBDXBridgeContext iBDXBridgeContext2 = this.LIZJ;
                String str = "";
                if (iBDXBridgeContext2 == null || (containerID = iBDXBridgeContext2.getContainerID()) == null) {
                    containerID = "";
                }
                context2.pushStage("session_id", containerID);
                IBDXBridgeContext iBDXBridgeContext3 = this.LIZJ;
                if (iBDXBridgeContext3 != null && (callId = iBDXBridgeContext3.getCallId()) != null) {
                    str = callId;
                }
                context2.pushStage("callId", str);
                uGLogger.i("BulletSdk", "LiveRouteHandler result", "BridgeProcessing", mapMapOf, context2);
                if (zLIZ && schema.length() > 0) {
                    try {
                        DeepLinkServiceImpl.LIZ().reportChengfengSchema(Uri.parse(schema));
                        return zLIZ;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xb.dep.ru.bdx8", "opsc", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                return zLIZ;
            }
        }, new AbsRouteOpenHandler(iBDXBridgeContext) { // from class: X.0fzO
            public final IBDXBridgeContext LIZJ;

            {
                this.LIZJ = iBDXBridgeContext;
            }

            /* JADX WARN: Removed duplicated region for block: B:42:0x0113  */
            @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.AbsRouteOpenHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean openSchema(java.lang.String r19, java.util.Map<java.lang.String, ? extends java.lang.Object> r20, android.content.Context r21) {
                /*
                    Method dump skipped, instructions count: 280
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1152550fzO.openSchema(java.lang.String, java.util.Map, android.content.Context):boolean");
            }
        }, new AbsRouteOpenHandler(iBDXBridgeContext) { // from class: X.0fzZ
            public final IBDXBridgeContext LIZJ;

            {
                this.LIZJ = iBDXBridgeContext;
            }

            @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.AbsRouteOpenHandler
            public final boolean openSchema(String schema, Map<String, ? extends Object> extraInfo, Context context) {
                Activity ownerActivity;
                Uri originUrl;
                boolean zLIZIZ;
                String containerID;
                String callId;
                BulletContext bulletContext;
                SchemaModelUnion schemaModelUnion;
                ISchemaData iSchemaData;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                IBDXBridgeContext iBDXBridgeContext2 = this.LIZJ;
                PlatformType platformType = null;
                if (iBDXBridgeContext2 != null) {
                    ownerActivity = iBDXBridgeContext2.getOwnerActivity();
                } else {
                    ownerActivity = null;
                }
                IBDXBridgeContext iBDXBridgeContext3 = this.LIZJ;
                if (iBDXBridgeContext3 != null && (bulletContext = (BulletContext) iBDXBridgeContext3.getService(BulletContext.class)) != null && (schemaModelUnion = bulletContext.getSchemaModelUnion()) != null && (iSchemaData = schemaModelUnion.LIZ) != null) {
                    originUrl = iSchemaData.getOriginUrl();
                } else {
                    originUrl = null;
                }
                String strValueOf = String.valueOf(originUrl);
                if (ownerActivity != null) {
                    BDXHostRouterDependImpl bDXHostRouterDependImpl = this.LIZLLL;
                    IBDXBridgeContext iBDXBridgeContext4 = this.LIZJ;
                    if (iBDXBridgeContext4 != null) {
                        platformType = iBDXBridgeContext4.getPlatformType();
                    }
                    bDXHostRouterDependImpl.getClass();
                    zLIZIZ = BDXHostRouterDependImpl.LIZIZ(ownerActivity, schema, strValueOf, platformType, extraInfo);
                } else {
                    BDXHostRouterDependImpl bDXHostRouterDependImpl2 = this.LIZLLL;
                    IBDXBridgeContext iBDXBridgeContext5 = this.LIZJ;
                    if (iBDXBridgeContext5 != null) {
                        platformType = iBDXBridgeContext5.getPlatformType();
                    }
                    bDXHostRouterDependImpl2.getClass();
                    zLIZIZ = BDXHostRouterDependImpl.LIZIZ(null, schema, strValueOf, platformType, extraInfo);
                }
                UGLogger uGLogger = UGLogger.INSTANCE;
                Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("success", Boolean.valueOf(zLIZIZ)));
                UGLogger.Context context2 = new UGLogger.Context();
                IBDXBridgeContext iBDXBridgeContext6 = this.LIZJ;
                String str = "";
                if (iBDXBridgeContext6 == null || (containerID = iBDXBridgeContext6.getContainerID()) == null) {
                    containerID = "";
                }
                context2.pushStage("session_id", containerID);
                IBDXBridgeContext iBDXBridgeContext7 = this.LIZJ;
                if (iBDXBridgeContext7 != null && (callId = iBDXBridgeContext7.getCallId()) != null) {
                    str = callId;
                }
                context2.pushStage("callId", str);
                uGLogger.i("BulletSdk", "RouterHandler result", "BridgeProcessing", mapMapOf, context2);
                return zLIZIZ;
            }
        }, new AbsRouteOpenHandler(iBDXBridgeContext) { // from class: X.0fzP
            public final IBDXBridgeContext LIZJ;

            {
                this.LIZJ = iBDXBridgeContext;
            }

            @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.AbsRouteOpenHandler
            public final boolean openSchema(String str, Map<String, ? extends Object> extraInfo, Context context) {
                Activity ownerActivity;
                boolean zStartAdsAppActivity;
                String containerID;
                String callId;
                String schema = str;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                IBDXBridgeContext iBDXBridgeContext2 = this.LIZJ;
                if (iBDXBridgeContext2 != null) {
                    ownerActivity = iBDXBridgeContext2.getOwnerActivity();
                } else {
                    ownerActivity = null;
                }
                boolean z = false;
                if (ownerActivity != null) {
                    if (ABManager.getInstance().getBooleanValue(true, "bdx_bridge_fix_ads_router", 31744, true)) {
                        if (StringsKt__StringsJVMKt.startsWith$default(schema, "aweme://", false, 2, null)) {
                            schema = StringsKt__StringsJVMKt.replaceFirst$default(schema, "aweme", "sslocal", false, 4, (Object) null);
                        }
                    } else {
                        schema = StringsKt__StringsJVMKt.replace$default(schema, "aweme", "sslocal", false, 4, (Object) null);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("openUrl: ");
                    sb.append(schema);
                    C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
                    Object value = this.LIZLLL.LIZIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    zStartAdsAppActivity = ((IAdsUriJumperService) value).startAdsAppActivity(ownerActivity, schema, null);
                } else {
                    zStartAdsAppActivity = false;
                }
                UGLogger uGLogger = UGLogger.INSTANCE;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("success", Boolean.valueOf(zStartAdsAppActivity));
                if (ownerActivity != null) {
                    z = true;
                }
                pairArr[1] = TuplesKt.to("contextNotNull", Boolean.valueOf(z));
                Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                UGLogger.Context context2 = new UGLogger.Context();
                IBDXBridgeContext iBDXBridgeContext3 = this.LIZJ;
                String str2 = "";
                if (iBDXBridgeContext3 == null || (containerID = iBDXBridgeContext3.getContainerID()) == null) {
                    containerID = "";
                }
                context2.pushStage("session_id", containerID);
                IBDXBridgeContext iBDXBridgeContext4 = this.LIZJ;
                if (iBDXBridgeContext4 != null && (callId = iBDXBridgeContext4.getCallId()) != null) {
                    str2 = callId;
                }
                context2.pushStage("callId", str2);
                uGLogger.i("BulletSdk", "AdsRouteHandler result", "BridgeProcessing", mapMapOf, context2);
                return zStartAdsAppActivity;
            }
        }});
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostRouterDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean closeView(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r18, java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXHostRouterDependImpl.closeView(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.lang.String, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(android.content.Context r8, java.lang.String r9, java.lang.String r10, com.bytedance.sdk.xbridge.cn.PlatformType r11, java.util.Map r12) {
        /*
            r4 = 1
            java.lang.String r3 = "1"
            r2 = 0
            r6 = 0
            if (r9 == 0) goto L49
            android.net.Uri r1 = android.net.Uri.parse(r9)
            java.lang.String r0 = "aweme://aweme/detaillist/"
            r5 = 2
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r9, r0, r6, r5, r2)
            if (r0 == 0) goto L2d
            boolean r0 = r1.isHierarchical()
            if (r0 == 0) goto L2d
            java.lang.String r0 = "load_ecommerce_feed"
            java.lang.String r0 = r1.getQueryParameter(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto Lae
            com.ss.android.ugc.aweme.commerce.service.ICommerceService r0 = X.C1027220cjF.LIZIZ()
            r0.setECommerceListModel(r9)
        L2d:
            if (r11 == 0) goto Lab
            int[] r1 = X.C1152700fzd.LIZ
            int r0 = r11.ordinal()
            r0 = r1[r0]
            if (r0 == r4) goto La8
            if (r0 != r5) goto Lab
            com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType r5 = com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType.JSB_HYBRID
        L3d:
            java.lang.String r1 = X.C1481960oYh.LIZ(r9, r2, r12)
            com.ss.android.ugc.aweme.miniapp_distribute.service.IMiniAppDistributeService r0 = com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService.LJ()
            java.lang.String r9 = r0.LIZ(r1, r10, r5)
        L49:
            boolean r0 = r8 instanceof android.app.Activity
            if (r0 == 0) goto Lcd
            android.app.Activity r8 = (android.app.Activity) r8
            if (r9 == 0) goto Lc3
            android.net.Uri r1 = android.net.Uri.parse(r9)
            java.lang.String r0 = "enable_bullet_trace"
            java.lang.String r0 = r1.getQueryParameter(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto Lc3
            com.bytedance.ies.bullet.base.BulletSdk r0 = com.bytedance.ies.bullet.base.BulletSdk.INSTANCE
            r0.ensureDefaultBidReady(r8)
            android.net.Uri$Builder r3 = r1.buildUpon()
            java.lang.String r0 = "sdk_type"
            java.lang.String r2 = r1.getQueryParameter(r0)
            java.lang.String r1 = ""
            if (r2 != 0) goto L75
            r2 = r1
        L75:
            com.bytedance.ies.bullet.core.monitor.BulletTracert r0 = com.bytedance.ies.bullet.core.monitor.BulletTracert.INSTANCE
            java.lang.String r1 = r0.initTimeline(r9, r1, r2)
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.String r0 = "__x_session_id"
            android.net.Uri$Builder r0 = r3.appendQueryParameter(r0, r1)
            android.net.Uri r0 = r0.build()
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            X.C2249061Cth.LIZLLL()
            X.1Cth r0 = X.C2249061Cth.LJFF
            boolean r3 = r0.LJI(r8, r5)
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r6
            java.lang.String r0 = "open_schema_duration"
            com.bytedance.ies.bullet.core.monitor.BulletTracert.LIZJ(r1, r5, r0)
            if (r3 == 0) goto Lc3
            return r4
        La8:
            com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType r5 = com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType.JSB_LYNX
            goto L3d
        Lab:
            com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType r5 = com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType.UNKNOWN
            goto L3d
        Lae:
            java.lang.String r0 = "load_live_video_hybrid"
            java.lang.String r0 = r1.getQueryParameter(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.commerce.service.ICommerceService r0 = X.C1027220cjF.LIZIZ()
            r0.setCommerceHybridListModel(r9)
            goto L2d
        Lc3:
            X.C2249061Cth.LIZLLL()
            X.1Cth r0 = X.C2249061Cth.LJFF
            boolean r4 = r0.LJI(r8, r9)
            return r4
        Lcd:
            X.C2249061Cth.LIZLLL()
            X.1Cth r0 = X.C2249061Cth.LJFF
            boolean r4 = r0.LJIIJJI(r2, r9)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xbridge.depend.runtime.BDXHostRouterDependImpl.LIZIZ(android.content.Context, java.lang.String, java.lang.String, com.bytedance.sdk.xbridge.cn.PlatformType, java.util.Map):boolean");
    }
}
