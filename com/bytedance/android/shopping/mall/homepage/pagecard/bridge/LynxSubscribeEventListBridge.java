package com.bytedance.android.shopping.mall.homepage.pagecard.bridge;

import X.C0JY7;
import X.C0N0V;
import X.C588240MvT;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LynxSubscribeEventListBridge implements IDLXBridgeMethod, StatefulMethod {
    public final C0JY7 a;
    public final String b;
    public final String c;
    public final Function1<List<String>, Unit> d;
    public final String e;
    public final IDLXBridgeMethod.Access f;
    public final IDLXBridgeMethod.Compatibility g;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Access getAccess() {
        return this.f;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final IDLXBridgeMethod.Compatibility getCompatibility() {
        return this.g;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.e;
    }

    static {
        new Object() { // from class: X.0N0P
        };
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        ECEventCenter.LIZ(new Function1<C0N0V, Boolean>() { // from class: com.bytedance.android.shopping.mall.homepage.pagecard.bridge.LynxSubscribeEventListBridge.release.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(C0N0V c0n0v) {
                C0N0V it = c0n0v;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it.LIZIZ, LynxSubscribeEventListBridge.this.c));
            }
        });
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService == null || !iHybridHostServiceObtainECHostService.enableJsbAsync()) {
            return false;
        }
        return true;
    }

    public final void LIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
        List<String> list;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = params.get("eventList");
        if (obj != null && (obj instanceof List) && (list = (List) obj) != null) {
            for (String str : list) {
                String str2 = this.b;
                String str3 = this.c;
                Object obj2 = params.get("timestamp");
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Number");
                C0N0V c0n0v = new C0N0V(str2, str3, ((Number) obj2).longValue(), this.a);
                Object obj3 = params.get("clearExistEvent");
                if (!(obj3 instanceof Boolean)) {
                    obj3 = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(obj3, Boolean.TRUE);
                ECEventCenter.LIZ.getClass();
                ECEventCenter.LIZIZ().LJ(c0n0v, str, zAreEqual);
            }
            Function1<List<String>, Unit> function1 = this.d;
            if (function1 != null) {
                function1.invoke(list);
            }
        }
        callback.invoke(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1)));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, java.util.Map r12, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback r13) {
        /*
            r10 = this;
            java.lang.String r7 = ""
            com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
            java.lang.String r8 = r0.getMethodName()
            com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r2 = com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl.LIZ()
            com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
            java.lang.String r1 = r0.LIZLLL()
            r0 = 0
            r2.setCurrentJsbUrl(r8, r1, r0)
            com.bytedance.timon.douyin.IUITrackerService r5 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
            boolean r0 = r5.enableJsbHook()
            if (r0 != 0) goto L28
            r10.LIZ(r11, r12, r13)
        L27:
            return
        L28:
            java.lang.Class<com.bytedance.android.shopping.mall.homepage.pagecard.bridge.LynxSubscribeEventListBridge> r0 = com.bytedance.android.shopping.mall.homepage.pagecard.bridge.LynxSubscribeEventListBridge.class
            java.lang.String r6 = r0.getName()
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
            boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L60
            if (r0 == 0) goto L46
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
            android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L60
            java.lang.String r9 = r0.getUrl()     // Catch: java.lang.Exception -> L60
            if (r9 != 0) goto L43
            r9 = r7
        L43:
            java.lang.String r7 = "webview"
            goto L6f
        L46:
            com.bytedance.sdk.xbridge.cn.PlatformType r1 = r11.getPlatformType()     // Catch: java.lang.Exception -> L60
            com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L60
            if (r1 != r0) goto L5e
            android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
            com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L60
            java.lang.String r9 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L60
            if (r9 != 0) goto L5b
            r9 = r7
        L5b:
            java.lang.String r7 = "lynx"
            goto L6f
        L5e:
            r1 = r7
            goto L71
        L60:
            r4 = move-exception
            r9 = r7
            goto L64
        L63:
            r4 = move-exception
        L64:
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.ma.ho.pag1.br.LynxSubscribeEventListBridge"
            java.lang.String r0 = "com_bytedance_android_shopping_mall_homepage_pagecard_bridge_LynxSubscribeEventListBridge_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L6f:
            r1 = r7
            r7 = r9
        L71:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L7a
            r5.collectJSBInfo(r7, r1, r8, r6)
        L7a:
            r10.LIZ(r11, r12, r13)     // Catch: java.lang.Throwable -> L87
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L27
            r5.removeJSBInfo()
            return
        L87:
            r1 = move-exception
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L91
            r5.removeJSBInfo()
        L91:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.pagecard.bridge.LynxSubscribeEventListBridge.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
    }

    public LynxSubscribeEventListBridge(C588240MvT jsEventDelegate, String sceneID, String containerID, Function1 function1) {
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        this.a = jsEventDelegate;
        this.b = sceneID;
        this.c = containerID;
        this.d = function1;
        this.e = "ec.subscribeEventList";
        this.f = IDLXBridgeMethod.Access.PUBLIC;
        this.g = IDLXBridgeMethod.Compatibility.Compatible;
    }
}
