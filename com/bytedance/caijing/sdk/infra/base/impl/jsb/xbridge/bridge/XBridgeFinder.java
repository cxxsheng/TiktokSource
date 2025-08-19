package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.platform.web.Utils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XBridgeFinder extends MethodFinder {
    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final String getPrefix() {
        return "xbridge";
    }

    public static class OriginXBridge2XBridge3 implements IDLXBridgeMethod {
        public final XBridgeMethod a;

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] LIZ;

            static {
                int[] iArr = new int[XBridgeMethod.Access.values().length];
                try {
                    iArr[XBridgeMethod.Access.PUBLIC.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                    CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.xb.br.XBridgeFinder$OriginXBridge2XBridge3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[XBridgeMethod.Access.PRIVATE.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.cai.sd.inf1.ba.im.js.xb.br.XBridgeFinder$OriginXBridge2XBridge3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[XBridgeMethod.Access.PROTECT.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.cai.sd.inf1.ba.im.js.xb.br.XBridgeFinder$OriginXBridge2XBridge3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[XBridgeMethod.Access.SECURE.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.cai.sd.inf1.ba.im.js.xb.br.XBridgeFinder$OriginXBridge2XBridge3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                LIZ = iArr;
            }
        }

        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
        public final IDLXBridgeMethod.Compatibility getCompatibility() {
            return IDLXBridgeMethod.Compatibility.Compatible;
        }

        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
        public final String getName() {
            return this.a.getName();
        }

        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
        public final boolean canRunInBackground() {
            XBridgeMethod xBridgeMethod = this.a;
            if (xBridgeMethod instanceof XCoreBridgeMethod) {
                return ((XCoreBridgeMethod) xBridgeMethod).canRunInBackground();
            }
            return false;
        }

        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
        public final IDLXBridgeMethod.Access getAccess() {
            IDLXBridgeMethod.Access access;
            int i = WhenMappings.LIZ[this.a.getAccess().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            access = IDLXBridgeMethod.Access.SECURE;
                        }
                        return IDLXBridgeMethod.DefaultImpls.getAccess(this);
                    }
                    access = IDLXBridgeMethod.Access.PROTECT;
                } else {
                    access = IDLXBridgeMethod.Access.PRIVATE;
                }
            } else {
                access = IDLXBridgeMethod.Access.PUBLIC;
            }
            if (access != null) {
                return access;
            }
            return IDLXBridgeMethod.DefaultImpls.getAccess(this);
        }

        public OriginXBridge2XBridge3(XBridgeMethod method) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.a = method;
        }

        public final void LIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, final IDLXBridgeMethod.Callback callback) {
            Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(callback, "callback");
            try {
                this.a.handle(Utils.INSTANCE.mapToXReadableMap(params), new XBridgeMethod.Callback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XBridgeFinder$OriginXBridge2XBridge3$realHandle$originCallback$1
                    @Override // com.bytedance.ies.xbridge.XBridgeMethod.Callback
                    public final void invoke(Map<String, Object> data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        callback.invoke(data);
                    }
                }, XBridgePlatformType.ALL);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.js.xb.br.xbr19", "com_bytedance_caijing_sdk_infra_base_impl_jsb_xbridge_bridge_XBridgeFinder$OriginXBridge2XBridge3__realHandle$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0085 A[DONT_GENERATE] */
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
                java.lang.Class r0 = r10.getClass()
                java.lang.String r6 = r0.getName()
                android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L62
                boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L62
                if (r0 == 0) goto L48
                android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L62
                android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L62
                java.lang.String r9 = r0.getUrl()     // Catch: java.lang.Exception -> L62
                if (r9 != 0) goto L45
                r9 = r7
            L45:
                java.lang.String r7 = "webview"
                goto L71
            L48:
                com.bytedance.sdk.xbridge.cn.PlatformType r1 = r11.getPlatformType()     // Catch: java.lang.Exception -> L62
                com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L62
                if (r1 != r0) goto L60
                android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L62
                com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L62
                java.lang.String r9 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L62
                if (r9 != 0) goto L5d
                r9 = r7
            L5d:
                java.lang.String r7 = "lynx"
                goto L71
            L60:
                r1 = r7
                goto L73
            L62:
                r4 = move-exception
                r9 = r7
                goto L66
            L65:
                r4 = move-exception
            L66:
                java.lang.String r3 = "java/lang/Exception"
                java.lang.String r2 = "1"
                java.lang.String r1 = "c.b.cai.sd.inf1.ba.im.js.xb.br.xbr19"
                java.lang.String r0 = "com_bytedance_caijing_sdk_infra_base_impl_jsb_xbridge_bridge_XBridgeFinder$OriginXBridge2XBridge3_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            L71:
                r1 = r7
                r7 = r9
            L73:
                boolean r0 = android.text.TextUtils.isEmpty(r7)
                if (r0 != 0) goto L7c
                r5.collectJSBInfo(r7, r1, r8, r6)
            L7c:
                r10.LIZ(r11, r12, r13)     // Catch: java.lang.Throwable -> L89
                boolean r0 = android.text.TextUtils.isEmpty(r7)
                if (r0 != 0) goto L27
                r5.removeJSBInfo()
                return
            L89:
                r1 = move-exception
                boolean r0 = android.text.TextUtils.isEmpty(r7)
                if (r0 != 0) goto L93
                r5.removeJSBInfo()
            L93:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XBridgeFinder.OriginXBridge2XBridge3.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod loadMethod(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        try {
            Class<?> clsFindCreatorClass = findCreatorClass(methodName);
            if (clsFindCreatorClass == null) {
                return null;
            }
            Method declaredMethod = clsFindCreatorClass.getDeclaredMethod("create", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type com.bytedance.ies.xbridge.XBridgeMethod");
            return new XBridgeFinder$originXBridge2Xbridge3$1((XBridgeMethod) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.js.xb.br.xbr15", "lomet", "java/lang/Throwable", ProfileManager.VERSION);
            ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
            if (aLogService != null) {
                aLogService.e("XBridgeFinder", O.C("### Load method by reflect failed, method name: ", methodName, ", error_info: ", th.getMessage(), '\"'));
            }
            return null;
        }
    }
}
