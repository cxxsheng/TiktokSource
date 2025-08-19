package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base;

import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod;
import com.bytedance.caijing.sdk.infra.base.api.container.annie_container.IPageConfig;
import com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.ContainerName;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.ContainerType;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerUIDepend;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IEvent;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.webview.IWebView;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.utils.ContainerUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.model.context.IXContextProvider;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class IXPayBaseMethod$getIJSBCallback$1 implements IJSBCallback {
    public final /* synthetic */ IXPayBaseMethod LIZ;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ IXPayBaseMethod.ICJPayXBridgeCallback LIZJ;

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
    public final void onSuccess(JSONObject result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.LIZIZ) {
            JSONObject jSONObject = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject, "data", result);
            result = jSONObject;
        }
        IXPayBaseMethod.ICJPayXBridgeCallback iCJPayXBridgeCallback = this.LIZJ;
        if (iCJPayXBridgeCallback != null) {
            ContainerUtils.LIZ.getClass();
            iCJPayXBridgeCallback.success(ContainerUtils.LIZJ(result));
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
    public final void onStart(IJSBMethod iJSBMethod) {
        IPageConfig pageConfig;
        IContainerUIDepend containerUIDepend;
        ICJContextProvider cJContextProvider;
        final IXPayBaseMethod iXPayBaseMethod = this.LIZ;
        iXPayBaseMethod.c = iJSBMethod;
        if (iJSBMethod != null) {
            iXPayBaseMethod.getClass();
            iJSBMethod.putDependency(IEvent.class, new IEvent() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod$putDependency$1$1
                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IEvent
                public final void publishEvent(String eventName, Object obj) {
                    IEvent event;
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    IBulletHelper iBulletHelperLIZIZ = iXPayBaseMethod.LIZIZ();
                    if (iBulletHelperLIZIZ != null && (event = iBulletHelperLIZIZ.getEvent()) != null) {
                        event.publishEvent(eventName, obj);
                    }
                }
            });
            iJSBMethod.putDependency(IContainerContext.class, new IContainerContext() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod$putDependency$1$2

                /* loaded from: classes19.dex */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] LIZ;

                    static {
                        int[] iArr = new int[XBridgePlatformType.values().length];
                        try {
                            iArr[XBridgePlatformType.WEB.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.xb.ba.IXPayBaseMethod$putDependency$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        try {
                            iArr[XBridgePlatformType.LYNX.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.cai.sd.inf1.ba.im.js.xb.ba.IXPayBaseMethod$putDependency$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                        }
                        LIZ = iArr;
                    }
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                public final Map<String, String> getReportParams() {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("context_fallback_source", iXPayBaseMethod.e));
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                public final Map<String, String> getSecurityHeader() {
                    IContainerContext containerContext;
                    IBulletHelper iBulletHelperLIZIZ = iXPayBaseMethod.LIZIZ();
                    if (iBulletHelperLIZIZ != null && (containerContext = iBulletHelperLIZIZ.getContainerContext()) != null) {
                        return containerContext.getSecurityHeader();
                    }
                    return null;
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                public final ContainerType getContainerType() {
                    int i;
                    ContainerType containerType;
                    IBulletHelper iBulletHelperLIZIZ;
                    IContainerContext containerContext;
                    ContainerType containerType2;
                    XBridgePlatformType xBridgePlatformType = iXPayBaseMethod.b;
                    if (xBridgePlatformType == null) {
                        i = -1;
                    } else {
                        i = WhenMappings.LIZ[xBridgePlatformType.ordinal()];
                    }
                    if (i != 1) {
                        if (i == 2) {
                            containerType = ContainerType.LYNX;
                        }
                        iBulletHelperLIZIZ = iXPayBaseMethod.LIZIZ();
                        if (iBulletHelperLIZIZ != null || (containerContext = iBulletHelperLIZIZ.getContainerContext()) == null || (containerType2 = containerContext.getContainerType()) == null) {
                            return ContainerType.UNKNOWN;
                        }
                        return containerType2;
                    }
                    containerType = ContainerType.H5;
                    if (containerType != null) {
                        return containerType;
                    }
                    iBulletHelperLIZIZ = iXPayBaseMethod.LIZIZ();
                    if (iBulletHelperLIZIZ != null) {
                    }
                    return ContainerType.UNKNOWN;
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                public final ContainerName getContaierName() {
                    ContainerName contaierName;
                    IXContextProvider provider;
                    CallContext callContext;
                    IContainerContext containerContext;
                    IBulletHelper iBulletHelperLIZIZ = iXPayBaseMethod.LIZIZ();
                    String bizKey = null;
                    if (iBulletHelperLIZIZ != null && (containerContext = iBulletHelperLIZIZ.getContainerContext()) != null) {
                        contaierName = containerContext.getContaierName();
                    } else {
                        contaierName = null;
                    }
                    ContainerName containerName = ContainerName.BULLET;
                    if (contaierName == containerName) {
                        return containerName;
                    }
                    XContextProviderFactory contextProviderFactory = iXPayBaseMethod.getContextProviderFactory();
                    if (contextProviderFactory != null && (provider = contextProviderFactory.getProvider(CallContext.class)) != null && (callContext = (CallContext) provider.provideInstance()) != null) {
                        bizKey = callContext.getBizKey();
                    }
                    if (Intrinsics.areEqual("webcast", bizKey)) {
                        return ContainerName.WEBCAST;
                    }
                    return ContainerName.UNKNOWN;
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                public final String getContainerId() {
                    String strProvideContainerID;
                    IContainerContext containerContext;
                    String containerId;
                    String strProvideContainerID2;
                    IBulletHelper iBulletHelperLIZIZ = iXPayBaseMethod.LIZIZ();
                    if (iBulletHelperLIZIZ != null && (containerContext = iBulletHelperLIZIZ.getContainerContext()) != null && (containerId = containerContext.getContainerId()) != null) {
                        IXPayBaseMethod iXPayBaseMethod2 = iXPayBaseMethod;
                        if (StringsKt__StringsKt.isBlank(containerId)) {
                            IContainerIDProvider iContainerIDProvider = (IContainerIDProvider) iXPayBaseMethod2.provideContext(IContainerIDProvider.class);
                            if (iContainerIDProvider != null && (strProvideContainerID2 = iContainerIDProvider.provideContainerID()) != null) {
                                return strProvideContainerID2;
                            }
                        } else {
                            return containerId;
                        }
                    }
                    IContainerIDProvider iContainerIDProvider2 = (IContainerIDProvider) iXPayBaseMethod.provideContext(IContainerIDProvider.class);
                    if (iContainerIDProvider2 == null || (strProvideContainerID = iContainerIDProvider2.provideContainerID()) == null) {
                        return "";
                    }
                    return strProvideContainerID;
                }

                /* JADX WARN: Removed duplicated region for block: B:21:0x0043 A[PHI: r0
                  0x0043: PHI (r0v6 java.lang.String) = (r0v5 java.lang.String), (r0v12 java.lang.String) binds: [B:18:0x003f, B:13:0x002c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.String getSchema() {
                    /*
                        r4 = this;
                        com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod r0 = r1
                        com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper r0 = r0.LIZIZ()
                        java.lang.String r3 = ""
                        if (r0 == 0) goto L2f
                        com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext r0 = r0.getContainerContext()
                        if (r0 == 0) goto L2f
                        java.lang.String r2 = r0.getSchema()
                        if (r2 == 0) goto L2f
                        com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod r1 = r1
                        boolean r0 = kotlin.text.StringsKt.isBlank(r2)
                        if (r0 == 0) goto L42
                        java.lang.Class<com.bytedance.ies.web.jsbridge2.CallContext> r0 = com.bytedance.ies.web.jsbridge2.CallContext.class
                        java.lang.Object r0 = r1.provideContext(r0)
                        com.bytedance.ies.web.jsbridge2.CallContext r0 = (com.bytedance.ies.web.jsbridge2.CallContext) r0
                        if (r0 == 0) goto L2e
                        java.lang.String r0 = r0.getUrl()
                        if (r0 != 0) goto L43
                    L2e:
                        return r3
                    L2f:
                        com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod r1 = r1
                        java.lang.Class<com.bytedance.ies.web.jsbridge2.CallContext> r0 = com.bytedance.ies.web.jsbridge2.CallContext.class
                        java.lang.Object r0 = r1.provideContext(r0)
                        com.bytedance.ies.web.jsbridge2.CallContext r0 = (com.bytedance.ies.web.jsbridge2.CallContext) r0
                        if (r0 == 0) goto L2e
                        java.lang.String r0 = r0.getUrl()
                        if (r0 != 0) goto L43
                        return r3
                    L42:
                        return r2
                    L43:
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod$putDependency$1$2.getSchema():java.lang.String");
                }
            });
            IBulletHelper iBulletHelperLIZIZ = iXPayBaseMethod.LIZIZ();
            IWebView webView = null;
            if (iBulletHelperLIZIZ != null) {
                pageConfig = iBulletHelperLIZIZ.getPageConfig();
            } else {
                pageConfig = null;
            }
            iJSBMethod.putDependency(IPageConfig.class, pageConfig);
            IBulletHelper iBulletHelperLIZIZ2 = iXPayBaseMethod.LIZIZ();
            if (iBulletHelperLIZIZ2 != null) {
                containerUIDepend = iBulletHelperLIZIZ2.getContainerUIDepend();
            } else {
                containerUIDepend = null;
            }
            iJSBMethod.putDependency(IContainerUIDepend.class, containerUIDepend);
            IBulletHelper iBulletHelperLIZIZ3 = iXPayBaseMethod.LIZIZ();
            if (iBulletHelperLIZIZ3 != null) {
                webView = iBulletHelperLIZIZ3.getWebView();
            }
            iJSBMethod.putDependency(IWebView.class, webView);
            IBulletHelper iBulletHelperLIZIZ4 = iXPayBaseMethod.LIZIZ();
            if (iBulletHelperLIZIZ4 != null && (cJContextProvider = iBulletHelperLIZIZ4.getCJContextProvider()) != null) {
                iJSBMethod.putDependency(ICJContextProvider.class, cJContextProvider);
            }
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
    public final void onFailed(String errorMsg, JSONObject result) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(result, "result");
        IXPayBaseMethod.ICJPayXBridgeCallback iCJPayXBridgeCallback = this.LIZJ;
        if (iCJPayXBridgeCallback != null) {
            ContainerUtils.LIZ.getClass();
            iCJPayXBridgeCallback.fail(ContainerUtils.LIZJ(result));
        }
    }

    public IXPayBaseMethod$getIJSBCallback$1(IXPayBaseMethod iXPayBaseMethod, boolean z, IXPayBaseMethod.ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        this.LIZ = iXPayBaseMethod;
        this.LIZIZ = z;
        this.LIZJ = iCJPayXBridgeCallback;
    }
}
