package kotlin.jvm.internal;

import com.bytedance.forest.model.GeckoModel;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.crossplatform.platform.webview.SingleWebView;
import com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveRecGroupLogic;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.interceptor.PrefetchInterceptorServiceImpl;
import com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenConfigMethod;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class ALambdaS1016S0100000_31 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1016S0100000_31(IncentiveRecGroupLogic incentiveRecGroupLogic, int i) {
        super(3);
        this.$t = i;
        this.l0 = incentiveRecGroupLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1016S0100000_31(OpenConfigMethod openConfigMethod, int i) {
        super(3);
        this.$t = i;
        this.l0 = openConfigMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1016S0100000_31(PrefetchInterceptorServiceImpl prefetchInterceptorServiceImpl, int i) {
        super(3);
        this.$t = i;
        this.l0 = prefetchInterceptorServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1016S0100000_31(SingleWebView singleWebView, int i) {
        super(3);
        this.$t = i;
        this.l0 = singleWebView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1016S0100000_31 aLambdaS1016S0100000_31, Object obj, Object obj2, Object obj3) throws JSONException {
        String methodName = (String) obj;
        DMTJsBridge.BridgeAccess bridgeAccess = (DMTJsBridge.BridgeAccess) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(bridgeAccess, "bridgeAccess");
        ((SingleWebView) aLambdaS1016S0100000_31.l0).reportOnJsbReject(methodName, bridgeAccess, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1016S0100000_31 aLambdaS1016S0100000_31, Object obj, Object obj2, Object obj3) {
        GeckoModel geckoModel;
        String schema = (String) obj;
        Map<String, String> map = (Map) obj3;
        Intrinsics.checkNotNullParameter(schema, "schema");
        PrefetchInterceptorServiceImpl prefetchInterceptorServiceImpl = (PrefetchInterceptorServiceImpl) aLambdaS1016S0100000_31.l0;
        if (obj2 instanceof GeckoModel) {
            geckoModel = (GeckoModel) obj2;
        } else {
            geckoModel = null;
        }
        return Boolean.valueOf(prefetchInterceptorServiceImpl.LIZ(schema, geckoModel, map));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1016S0100000_31 aLambdaS1016S0100000_31, Object obj, Object obj2, Object obj3) {
        List<String> list;
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Map<String, List<String>> recommendReasonUserMap = ((IncentiveRecGroupLogic) aLambdaS1016S0100000_31.l0).LIZ.LJI().getRecommendReasonUserMap();
        if (recommendReasonUserMap == null || !recommendReasonUserMap.keySet().contains(it.getSingleId()) || (list = recommendReasonUserMap.get(it.getSingleId())) == null) {
            return null;
        }
        return list.get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS1016S0100000_31 r14, java.lang.Object r15, java.lang.Object r16, java.lang.Object r17) throws org.json.JSONException {
        /*
            r0 = r16
            r8 = r15
            r7 = r17
            java.util.HashMap r8 = (java.util.HashMap) r8
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            org.json.JSONObject r7 = (org.json.JSONObject) r7
            r0 = r14
            java.lang.Object r5 = r0.l0
            com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenConfigMethod r5 = (com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenConfigMethod) r5
            if (r8 == 0) goto Lbb
            com.bytedance.ies.bullet.core.container.IBulletContainer r1 = r5.getKitContainerApi()
            if (r1 == 0) goto L6e
            java.lang.Class<com.bytedance.ies.bullet.service.base.IMonitorReportService> r0 = com.bytedance.ies.bullet.service.base.IMonitorReportService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r2 = r1.getBulletService(r0)
            com.bytedance.ies.bullet.service.base.IMonitorReportService r2 = (com.bytedance.ies.bullet.service.base.IMonitorReportService) r2
            if (r2 == 0) goto L6e
            com.bytedance.ies.bullet.service.base.ReportInfo r9 = new com.bytedance.ies.bullet.service.base.ReportInfo
            java.lang.String r10 = "open_jsb_monitor"
            r11 = 0
            java.lang.Boolean r15 = java.lang.Boolean.FALSE
            r12 = r11
            r13 = r11
            r14 = r11
            r16 = r11
            r17 = r11
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r1 = "trigger"
            java.lang.String r0 = "open_jsb_list"
            r3.put(r1, r0)
            java.lang.String r1 = "type"
            java.lang.String r0 = "jsb_bullet"
            r3.put(r1, r0)
            java.lang.String r1 = "bridge_name"
            java.lang.String r0 = "openConfig"
            r3.put(r1, r0)
            java.lang.String r1 = "bridge_access"
            java.lang.String r0 = "true"
            r3.put(r1, r0)
            java.lang.String r1 = "bridge_list"
            java.lang.String r0 = r8.toString()
            r3.put(r1, r0)
            java.lang.String r1 = "stage"
            java.lang.String r0 = "open_jsb_auth"
            r3.put(r1, r0)
            r9.setCategory(r3)
            r2.report(r9)
        L6e:
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r5.getContextProviderFactory()
            java.lang.Class<com.bytedance.ies.bullet.service.base.utils.Identifier> r0 = com.bytedance.ies.bullet.service.base.utils.Identifier.class
            java.lang.Object r0 = r1.provideInstance(r0)
            com.bytedance.ies.bullet.service.base.utils.Identifier r0 = (com.bytedance.ies.bullet.service.base.utils.Identifier) r0
            r9 = 0
            if (r0 == 0) goto L80
            android.net.Uri r10 = r0.LIZ
            goto L81
        L80:
            r10 = r9
        L81:
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r5.getContextProviderFactory()     // Catch: java.lang.Exception -> Lca
            java.lang.Class<com.bytedance.ies.bullet.service.base.BulletPageUrl> r0 = com.bytedance.ies.bullet.service.base.BulletPageUrl.class
            java.lang.Object r0 = r1.provideInstance(r0)     // Catch: java.lang.Exception -> Lca
            com.bytedance.ies.bullet.service.base.BulletPageUrl r0 = (com.bytedance.ies.bullet.service.base.BulletPageUrl) r0     // Catch: java.lang.Exception -> Lca
            if (r0 == 0) goto L98
            java.lang.String r0 = r0.getUrl()     // Catch: java.lang.Exception -> Lca
        L93:
            android.net.Uri r2 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> Lca
            goto L9a
        L98:
            r0 = r9
            goto L93
        L9a:
            if (r2 == 0) goto Ld6
            java.lang.String r1 = r2.getHost()
            if (r10 == 0) goto Lc8
            java.lang.String r0 = r10.getHost()
        La6:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Ld6
            java.lang.String r9 = r2.getHost()
        Lb0:
            X.0pYu r0 = X.C1520520pYt.LIZ
            java.util.HashMap<java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>> r0 = r0.LIZ
            if (r9 != 0) goto Lb8
            java.lang.String r9 = ""
        Lb8:
            r0.put(r9, r8)
        Lbb:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r5.d
            X.0paK r0 = new X.0paK
            r0.<init>()
            r1.post(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc8:
            r0 = r9
            goto La6
        Lca:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.o.bulletjsb.OpenConfigMethod$handle$2"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Ld6:
            if (r10 == 0) goto Lb0
            java.lang.String r9 = r10.getHost()
            goto Lb0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1016S0100000_31.invoke$3(kotlin.jvm.internal.ALambdaS1016S0100000_31, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
