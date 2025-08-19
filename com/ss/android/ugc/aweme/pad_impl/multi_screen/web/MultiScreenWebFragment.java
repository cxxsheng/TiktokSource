package com.ss.android.ugc.aweme.pad_impl.multi_screen.web;

import X.C1537690q0a;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.business.AnnieBusinessUtil;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.anniex.web.api.AnnieXWebApi;
import com.bytedance.android.anniex.web.api.AnnieXWebModelBuilder;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class MultiScreenWebFragment extends Fragment implements SceneInterface {
    public final C1537690q0a c;
    public final Lazy d;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pad_impl/multi_screen/web/MultiScreenWebFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MultiScreenWebFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.d.getValue().getClass();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.d.getValue().getClass();
    }

    public MultiScreenWebFragment(C1537690q0a webData) {
        Intrinsics.checkNotNullParameter(webData, "webData");
        this.c = webData;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 400));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d.getValue().getClass();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        String str2;
        String str3;
        String queryParameter;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        MultiScreenWebHelper multiScreenWebHelper = (MultiScreenWebHelper) this.d.getValue();
        C1537690q0a c1537690q0a = multiScreenWebHelper.LIZ;
        String str4 = "";
        if (c1537690q0a == null || (str = c1537690q0a.LIZ) == null) {
            str = "";
        }
        Uri uri = Uri.parse(str);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str5 : queryParameterNames) {
            String str6 = (String) multiScreenWebHelper.LIZJ.getValue();
            Intrinsics.checkNotNull(str5);
            if (!StringsKt__StringsKt.contains$default((CharSequence) str6, (CharSequence) str5, false, 2, (Object) null) && (queryParameter = uri.getQueryParameter(str5)) != null) {
                builderBuildUpon.appendQueryParameter(str5, queryParameter);
            }
        }
        Uri uriBuild = builderBuildUpon.build();
        multiScreenWebHelper.LIZ.LIZ = uriBuild.toString();
        if (Intrinsics.areEqual(multiScreenWebHelper.LIZ.LIZIZ, "webcast")) {
            try {
                Object liveSettingValue = LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("live_cooperation_partner_center_ad_id_config", Boolean.TRUE);
                Intrinsics.checkNotNullExpressionValue(liveSettingValue, "getLiveSettingValue(...)");
                ((Boolean) liveSettingValue).booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.mul2.web.MultiScreenWebHelper", "gapro6adidsw", "java/lang/Exception", ProfileManager.VERSION);
            }
            IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
            if (iExternalBrowserService != null || ((iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && ((!iLiveOuterServiceLLLLLLIL.LIZIZ() || iLiveOuterServiceLLLLLLIL.LJLLLL()) && (iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class)) != null))) {
                iExternalBrowserService.initAnnie();
                iExternalBrowserService.initAnnieXCardLiveEnv();
            }
        }
        BulletService.createIBulletServicebyMonsterPlugin(false).ensureInitialized(IWebKitService.class);
        FragmentActivity fragmentActivity = multiScreenWebHelper.LIZIZ;
        if (fragmentActivity != null) {
            BulletSdk.INSTANCE.ensureDefaultBidReady(fragmentActivity);
            AnnieBusinessUtil annieBusinessUtil = AnnieBusinessUtil.INSTANCE;
            Intrinsics.checkNotNull(uriBuild);
            annieBusinessUtil.initBulletSDK(fragmentActivity, uriBuild, "card");
            if (!multiScreenWebHelper.LIZ()) {
                AnnieX.INSTANCE.ensureLynxInitialized(fragmentActivity);
            }
        }
        MultiScreenWebHelper multiScreenWebHelper2 = (MultiScreenWebHelper) this.d.getValue();
        multiScreenWebHelper2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_split", Boolean.TRUE);
        if (multiScreenWebHelper2.LIZ()) {
            FragmentActivity fragmentActivity2 = multiScreenWebHelper2.LIZIZ;
            if (fragmentActivity2 == null) {
                return null;
            }
            C1537690q0a c1537690q0a2 = multiScreenWebHelper2.LIZ;
            if (c1537690q0a2 != null && (str3 = c1537690q0a2.LIZ) != null) {
                str4 = str3;
            }
            AnnieXWebModel annieXWebModelLIZIZ = AnnieXWebModelBuilder.LIZIZ(new AnnieXWebModelBuilder(null, multiScreenWebHelper2.LIZ.LIZIZ, null, 5, null), str4, linkedHashMap, 112);
            AnnieXWebKit annieXWebKitCreateWebView = AnnieXWebApi.INSTANCE.createWebView(fragmentActivity2, multiScreenWebHelper2.LIZ.LIZIZ);
            annieXWebKitCreateWebView.loadUri(fragmentActivity2, null, annieXWebModelLIZIZ, new ContextProviderFactory());
            WebBDXBridge webBdxBridge = annieXWebKitCreateWebView.getWebBdxBridge();
            if (webBdxBridge != null) {
                webBdxBridge.addCustomMethodFinder(new MethodFinder() { // from class: X.0N0i
                    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
                    public final String getPrefix() {
                        return "bullet";
                    }

                    {
                        new HashMap();
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
                    public final IDLXBridgeMethod loadMethod(String methodName) {
                        Intrinsics.checkNotNullParameter(methodName, "methodName");
                        if (Intrinsics.areEqual(methodName, "close")) {
                            return new IDLXBridgeMethod() { // from class: X.0N0g
                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                                public final boolean canRunInBackground() {
                                    return true;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                                public final String getName() {
                                    return "close";
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                                public final IDLXBridgeMethod.Access getAccess() {
                                    return IDLXBridgeMethod.Access.PUBLIC;
                                }

                                @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                                public final IDLXBridgeMethod.Compatibility getCompatibility() {
                                    return IDLXBridgeMethod.Compatibility.Compatible;
                                }

                                public static void LIZ(IBDXBridgeContext bridgeContext, Map params, IDLXBridgeMethod.Callback callback) {
                                    FragmentActivity fragmentActivity3;
                                    Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(callback, "callback");
                                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                                    if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity3 = (FragmentActivity) ownerActivity) != null) {
                                        IPadMultiScreenDelegate.INSTANCE.LIZJ(fragmentActivity3, true, null, null);
                                    }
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
                                        LIZ(r11, r12, r13)
                                    L27:
                                        return
                                    L28:
                                        java.lang.Class<X.0N0g> r0 = X.C591110N0g.class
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
                                        java.lang.String r1 = "c.s.a.u.aw.pad.mul2.web.MultiScreenCloseMethod"
                                        java.lang.String r0 = "com_ss_android_ugc_aweme_pad_impl_multi_screen_web_MultiScreenCloseMethod_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
                                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                                    L6f:
                                        r1 = r7
                                        r7 = r9
                                    L71:
                                        boolean r0 = android.text.TextUtils.isEmpty(r7)
                                        if (r0 != 0) goto L7a
                                        r5.collectJSBInfo(r7, r1, r8, r6)
                                    L7a:
                                        LIZ(r11, r12, r13)     // Catch: java.lang.Throwable -> L87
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
                                    throw new UnsupportedOperationException("Method not decompiled: X.C591110N0g.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
                                }
                            };
                        }
                        if (Intrinsics.areEqual(methodName, "pad.closeSplitContainer")) {
                            return new C591120N0h();
                        }
                        return null;
                    }
                }, 0);
            }
            return annieXWebKitCreateWebView.getWebView();
        }
        FragmentActivity fragmentActivity3 = multiScreenWebHelper2.LIZIZ;
        if (fragmentActivity3 == null) {
            return null;
        }
        C1537690q0a c1537690q0a3 = multiScreenWebHelper2.LIZ;
        if (c1537690q0a3 != null && (str2 = c1537690q0a3.LIZ) != null) {
            str4 = str2;
        }
        Uri uri2 = Uri.parse(str4);
        LynxViewBuilderParams.Companion companion = LynxViewBuilderParams.Companion;
        Intrinsics.checkNotNull(uri2);
        AnnieXLynxModel annieXLynxModelBuild = new AnnieXLynxModelBuilder("default_bid", linkedHashMap, companion.parseUri(uri2), false).build(uri2, true, null, linkedHashMap, "annieXCard");
        AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, fragmentActivity3, annieXLynxModelBuild);
        annieXLynxViewCreateLynxView.addCustomMethodFinder(new MethodFinder() { // from class: X.0N0i
            @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
            public final String getPrefix() {
                return "bullet";
            }

            {
                new HashMap();
            }

            @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
            public final IDLXBridgeMethod loadMethod(String methodName) {
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                if (Intrinsics.areEqual(methodName, "close")) {
                    return new IDLXBridgeMethod() { // from class: X.0N0g
                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                        public final boolean canRunInBackground() {
                            return true;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                        public final String getName() {
                            return "close";
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                        public final IDLXBridgeMethod.Access getAccess() {
                            return IDLXBridgeMethod.Access.PUBLIC;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                        public final IDLXBridgeMethod.Compatibility getCompatibility() {
                            return IDLXBridgeMethod.Compatibility.Compatible;
                        }

                        public static void LIZ(IBDXBridgeContext bridgeContext, Map params, IDLXBridgeMethod.Callback callback) {
                            FragmentActivity fragmentActivity32;
                            Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(callback, "callback");
                            Activity ownerActivity = bridgeContext.getOwnerActivity();
                            if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity32 = (FragmentActivity) ownerActivity) != null) {
                                IPadMultiScreenDelegate.INSTANCE.LIZJ(fragmentActivity32, true, null, null);
                            }
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                        public final void realHandle(IBDXBridgeContext v, Map v2, IDLXBridgeMethod.Callback v3) {
                            /*
                                this = this;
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
                                LIZ(r11, r12, r13)
                            L27:
                                return
                            L28:
                                java.lang.Class<X.0N0g> r0 = X.C591110N0g.class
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
                                java.lang.String r1 = "c.s.a.u.aw.pad.mul2.web.MultiScreenCloseMethod"
                                java.lang.String r0 = "com_ss_android_ugc_aweme_pad_impl_multi_screen_web_MultiScreenCloseMethod_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                            L6f:
                                r1 = r7
                                r7 = r9
                            L71:
                                boolean r0 = android.text.TextUtils.isEmpty(r7)
                                if (r0 != 0) goto L7a
                                r5.collectJSBInfo(r7, r1, r8, r6)
                            L7a:
                                LIZ(r11, r12, r13)     // Catch: java.lang.Throwable -> L87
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
                            throw new UnsupportedOperationException("Method not decompiled: X.C591110N0g.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
                        }
                    };
                }
                if (Intrinsics.areEqual(methodName, "pad.closeSplitContainer")) {
                    return new C591120N0h();
                }
                return null;
            }
        }, 0);
        annieXLynxViewCreateLynxView.load(annieXLynxModelBuild, null, null);
        return annieXLynxViewCreateLynxView;
    }
}
