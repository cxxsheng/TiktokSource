package com.bytedance.sdk.xbridge.cn.platform.web;

import X.C1509930pHo;
import X.C1520770pZI;
import X.C1520830pZO;
import X.C1520960pZb;
import X.InterfaceC1520640pZ5;
import X.InterfaceC1520760pZH;
import android.content.Context;
import android.webkit.WebView;
import com.bytedance.ies.argus.api.ArgusWebDelegate;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.AbsBridgeLifecycleHandler;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.auth.WebAuthVerifierWrapper;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthErrorCode;
import com.bytedance.sdk.xbridge.cn.optimize.OptimizeConfigKt;
import com.bytedance.sdk.xbridge.cn.protocol.BDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.BaseBridgeHandler;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.BaseBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.BridgeCallContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class WebBDXBridge extends BDXBridge<JSONObject, JSONObject> implements JSEventDelegate {
    public final String LJIIJJI;
    public final WebView LJIIL;
    public final ArgusWebDelegate LJIILIIL;
    public final WebAuthVerifierWrapper LJIILJJIL;
    public final ContextProviderFactory LJIILL;
    public final C1520770pZI LJIILLIIL;
    public final CopyOnWriteArrayList<WebBridgeProtocol> LJIIZILJ;
    public final Lazy LJIJ;
    public List<C1520830pZO> LJIJI;
    public Boolean LJIJJ;

    public final String LIZJ() {
        return this.LJIIJJI;
    }

    public final WebAuthVerifierWrapper getWebAuthVerifierWrapper() {
        return this.LJIILJJIL;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final InterfaceC1520640pZ5<JSONObject, JSONObject> getBridgeCallInterceptor() {
        return new InterfaceC1520640pZ5<JSONObject, JSONObject>() { // from class: X.0pZD
            @Override // X.InterfaceC1520640pZ5
            public final boolean LIZ(InterfaceC1520580pYz interfaceC1520580pYz, BaseBridgeCall call, BridgeCallContext bridgeContext) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                InterfaceC1520640pZ5<Object, Object> interfaceC1520640pZ5 = XBridge.INSTANCE.getConfig().LIZJ;
                if (interfaceC1520640pZ5 != null) {
                    Intrinsics.checkNotNull(interfaceC1520580pYz, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.protocol.IBridgeInterceptorCallback<kotlin.Any>");
                    return interfaceC1520640pZ5.LIZ(interfaceC1520580pYz, call, bridgeContext);
                }
                return false;
            }
        };
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final BaseBridgeHandler<JSONObject, JSONObject> getBridgeHandler() {
        return (BaseBridgeHandler) this.LJIJ.getValue();
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final void onRelease() {
        release();
        Iterator<WebBridgeProtocol> it = this.LJIIZILJ.iterator();
        while (it.hasNext()) {
            it.next().LJ = true;
        }
        this.LJIIZILJ.clear();
    }

    public final void onLoadResource(String str) {
        String str2;
        Iterator<WebBridgeProtocol> it = this.LJIIZILJ.iterator();
        while (it.hasNext()) {
            WebBridgeProtocol next = it.next();
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            next.LJIIJ(str2);
        }
    }

    public final boolean shouldOverrideUrlLoading(String str) {
        Iterator<WebBridgeProtocol> it = this.LJIIZILJ.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().LJIILIIL(str)) {
                z = true;
            }
        }
        return z;
    }

    public final void LJ(final List<? extends InterfaceC1520760pZH> blockJsbCallListenerList) {
        Intrinsics.checkNotNullParameter(blockJsbCallListenerList, "blockJsbCallListenerList");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set custom block jsb call authenticator, listener: ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(blockJsbCallListenerList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS389S0000000_31.get$arr$(43), 30, null));
        hybridLogger.i("WebBDXBridge", StringBuilderCache.release(sb), null, null);
        final ContextProviderFactory contextProviderFactory = this.LJIILL;
        addAuthenticator(new Authenticator(contextProviderFactory, blockJsbCallListenerList) { // from class: X.0pZE
            public final ContextProviderFactory LIZ;
            public final List<InterfaceC1520760pZH> LIZIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(contextProviderFactory, "providerFactory");
                Intrinsics.checkNotNullParameter(blockJsbCallListenerList, "listener");
                this.LIZ = contextProviderFactory;
                this.LIZIZ = blockJsbCallListenerList;
            }

            @Override // com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator
            public final C1520960pZb doAuth(BaseBridgeCall<?> call, IDLXBridgeMethod method) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(method, "method");
                if (call.LIZJ() == PlatformType.WEB) {
                    for (InterfaceC1520760pZH interfaceC1520760pZH : this.LIZIZ) {
                        C779690UbU c779690UbULIZ = interfaceC1520760pZH.LIZ(call, method, this.LIZ);
                        if (c779690UbULIZ.LIZ) {
                            call.LJIIIZ = -1;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("blocked by biz service ");
                            interfaceC1520760pZH.name();
                            sb2.append("cjpay");
                            sb2.append(", msg: ");
                            sb2.append(c779690UbULIZ.LIZIZ);
                            String strRelease = StringBuilderCache.release(sb2);
                            Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                            call.LJIIJ = strRelease;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("blocked by biz service ");
                            interfaceC1520760pZH.name();
                            sb3.append("cjpay");
                            sb3.append(", msg: ");
                            sb3.append(c779690UbULIZ.LIZIZ);
                            return new C1520960pZb(false, false, StringBuilderCache.release(sb3), AuthErrorCode.BLOCK_BY_BIZ_SERVICE, null, 50);
                        }
                    }
                }
                return new C1520960pZb(true, false, null, null, null, 62);
            }
        }, AuthPriority.HIGH);
    }

    public final void LJFF(WebBridgeProtocol... protocols) {
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        initialize(this.LJIILLIIL);
        if (protocols.length == 0) {
            XBridge.LIZ("No Web Protocol provided");
            return;
        }
        this.LJIIZILJ.clear();
        CollectionsKt__MutableCollectionsKt.addAll(this.LJIIZILJ, protocols);
        for (WebBridgeProtocol webBridgeProtocol : protocols) {
            WebView view = this.LJIIL;
            webBridgeProtocol.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            webBridgeProtocol.LIZIZ = view;
            webBridgeProtocol.LIZJ = this;
            webBridgeProtocol.LJIIJJI(view);
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final IDLXBridgeMethod.XBridgeThreadType getThreadType(BaseBridgeCall<JSONObject> call) {
        List<C1520830pZO> list;
        Intrinsics.checkNotNullParameter(call, "call");
        if (call.LJJIJIIJIL) {
            return IDLXBridgeMethod.XBridgeThreadType.SYNC_THREAD;
        }
        if (!Intrinsics.areEqual(this.LJIJJ, Boolean.FALSE) && (list = this.LJIJI) != null) {
            return OptimizeConfigKt.LIZ(list, call);
        }
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.JSEventDelegate
    public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ConvertUtils convertUtils = ConvertUtils.INSTANCE;
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        convertUtils.getClass();
        LIZLLL(eventName, ConvertUtils.LIZJ(0, map));
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final void transmitJsbAuthResult$anniex_release(BaseBridgeCall<JSONObject> call, C1520960pZb authResult) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(authResult, "authResult");
        ArgusWebDelegate argusWebDelegate = this.LJIILIIL;
        if (argusWebDelegate != null) {
            argusWebDelegate.LJIIIZ(call, authResult);
        }
    }

    public final void LIZLLL(String name, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(name, "name");
        AbsBridgeLifecycleHandler bridgeLifecycle = XBridge.INSTANCE.getConfig().getBridgeLifecycle();
        if (bridgeLifecycle != null) {
            bridgeLifecycle.onSendEvent(name, jSONObject, this.LJIILLIIL);
        }
        Iterator<WebBridgeProtocol> it = this.LJIIZILJ.iterator();
        while (it.hasNext()) {
            it.next().LJIIL(name, jSONObject);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0pZI] */
    public WebBDXBridge(Context context, String containerID, WebView view, final String namespace, ArgusWebDelegate argusWebDelegate) {
        super(context, containerID);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        this.LJIIJJI = containerID;
        this.LJIIL = view;
        this.LJIILIIL = argusWebDelegate;
        final WebAuthVerifierWrapper webAuthVerifierWrapper = new WebAuthVerifierWrapper(argusWebDelegate);
        this.LJIILJJIL = webAuthVerifierWrapper;
        this.LJIILL = C1509930pHo.LIZ(containerID);
        addAuthenticator(new Authenticator(webAuthVerifierWrapper) { // from class: X.0pbi
            public final WebAuthVerifierWrapper LIZ;

            {
                Intrinsics.checkNotNullParameter(webAuthVerifierWrapper, "authVerifier");
                this.LIZ = webAuthVerifierWrapper;
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00e9 A[Catch: Exception -> 0x0100, TRY_LEAVE, TryCatch #0 {Exception -> 0x0100, blocks: (B:5:0x001c, B:7:0x0050, B:8:0x0052, B:10:0x0056, B:12:0x0065, B:24:0x0093, B:19:0x007f, B:21:0x0085, B:23:0x008d, B:25:0x009a, B:14:0x006f, B:16:0x0075, B:18:0x007b, B:26:0x00ae, B:28:0x00c2, B:30:0x00c8, B:32:0x00da, B:33:0x00e9), top: B:42:0x001c }] */
            @Override // com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C1520960pZb doAuth(com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall<?> r13, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod r14) {
                /*
                    Method dump skipped, instructions count: 371
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1522270pbi.doAuth(com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod):X.0pZb");
            }
        }, AuthPriority.LOW);
        final String str = this.LJIIJJI;
        final WebView webView = this.LJIIL;
        this.LJIILLIIL = new BaseBDXBridgeContext(str, webView, this, namespace) { // from class: X.0pZI
            public final JSEventDelegate LIZ;
            public final PlatformType LIZIZ;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
            public final JSEventDelegate getJsEventDelegate() {
                return this.LIZ;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
            public final PlatformType getPlatformType() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(str, webView, namespace);
                Intrinsics.checkNotNullParameter(str, "containerID");
                Intrinsics.checkNotNullParameter(webView, "view");
                Intrinsics.checkNotNullParameter(this, "jsEventDelegate");
                Intrinsics.checkNotNullParameter(namespace, "namespace");
                this.LIZ = this;
                this.LIZIZ = PlatformType.WEB;
            }
        };
        this.LJIIZILJ = new CopyOnWriteArrayList<>();
        this.LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(209));
        this.LJIJJ = Boolean.FALSE;
    }
}
