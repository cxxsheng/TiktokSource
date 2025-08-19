package com.bytedance.ies.bullet.kit.web;

import X.C1509930pHo;
import com.bytedance.ies.bullet.core.BaseEngineGlobalConfig;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.kit.service.IBulletGlobalConfigService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.service.base.ICommonConfigService;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate;
import com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate;
import com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class WebEngineGlobalConfig extends BaseEngineGlobalConfig {
    public IWebGlobalConfigService LIZ;
    public IWebViewLoadUrlInterceptorDelegate LJFF;
    public CustomWebSettings LJI;
    public Boolean LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public IBridgePermissionConfigurator.PermissionCheckingListener LJIILJJIL;
    public final List<IWebGlobalConfigService> LIZIZ = new ArrayList();
    public final List<WebViewClientDelegate> LIZJ = new ArrayList();
    public final List<WebChromeClientDelegate> LIZLLL = new ArrayList();
    public final List<IJavascriptInterfaceDelegate> LJ = new ArrayList();
    public final List<String> LJIIJ = new ArrayList();
    public final List<String> LJIIJJI = new ArrayList();
    public final List<String> LJIIL = new ArrayList();
    public final List<String> LJIILIIL = new ArrayList();
    public final Map<Authenticator, AuthPriority> LJIILL = new LinkedHashMap();

    @Override // com.bytedance.ies.bullet.core.BaseEngineGlobalConfig, com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public final void reset() {
        super.reset();
        this.LIZ = null;
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZJ).clear();
        ((ArrayList) this.LIZLLL).clear();
        ((ArrayList) this.LJ).clear();
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        ((ArrayList) this.LJIIJ).clear();
        ((ArrayList) this.LJIIJJI).clear();
        ((ArrayList) this.LJIIL).clear();
        ((ArrayList) this.LJIILIIL).clear();
    }

    @Override // com.bytedance.ies.bullet.core.BaseEngineGlobalConfig, com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public final void updateGlobalProps() {
        String sessionId;
        Map<String, Object> constants;
        super.updateGlobalProps();
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        } else {
            sessionId = null;
        }
        ContextProviderFactory contextProviderFactoryLIZ = C1509930pHo.LIZ(sessionId);
        Map<String, Object> globalProps = getGlobalProps();
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            Map<String, Object> constants2 = ((ICommonConfigService) it.next()).getConstants(contextProviderFactoryLIZ);
            if (constants2 != null) {
                globalProps.putAll(constants2);
            }
        }
        IWebGlobalConfigService iWebGlobalConfigService = this.LIZ;
        if (iWebGlobalConfigService != null && (constants = iWebGlobalConfigService.getConstants(contextProviderFactoryLIZ)) != null) {
            globalProps.putAll(constants);
        }
    }

    @Override // com.bytedance.ies.bullet.core.BaseEngineGlobalConfig, com.bytedance.ies.bullet.core.IEngineGlobalConfig
    public final void config(BulletContext bulletContext, List<String> packageNames) {
        IBulletLoadLifeCycle iBulletLoadLifeCycleCreateKitViewLifecycleDelegate;
        Intrinsics.checkNotNullParameter(bulletContext, "bulletContext");
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        super.config(bulletContext, packageNames);
        if (bulletContext.isSimpleCard()) {
            this.LIZ = (IWebGlobalConfigService) ServiceCenter.Companion.instance().get(getDefaultBid(), IWebGlobalConfigService.class);
            Iterator<T> it = packageNames.iterator();
            while (it.hasNext()) {
                IBulletService iBulletService = ServiceCenter.Companion.instance().get((String) it.next(), IWebGlobalConfigService.class);
                if (iBulletService != null && !Intrinsics.areEqual(iBulletService.getBid(), getDefaultBid())) {
                    ((ArrayList) this.LIZIZ).add(iBulletService);
                }
            }
            return;
        }
        this.LIZ = (IWebGlobalConfigService) ServiceCenter.Companion.instance().get(getDefaultBid(), IWebGlobalConfigService.class);
        Iterator<T> it2 = packageNames.iterator();
        while (it2.hasNext()) {
            IBulletService iBulletService2 = ServiceCenter.Companion.instance().get((String) it2.next(), IWebGlobalConfigService.class);
            if (iBulletService2 != null && !Intrinsics.areEqual(iBulletService2.getBid(), getDefaultBid())) {
                ((ArrayList) this.LIZIZ).add(iBulletService2);
            }
        }
        ContextProviderFactory contextProviderFactoryLIZ = C1509930pHo.LIZ(bulletContext.getSessionId());
        ALambdaS504S0200000_31 aLambdaS504S0200000_31 = new ALambdaS504S0200000_31(contextProviderFactoryLIZ, this, 31);
        Iterator it3 = ((ArrayList) this.LIZIZ).iterator();
        while (it3.hasNext()) {
            IBulletGlobalConfigService iBulletGlobalConfigService = (IBulletGlobalConfigService) it3.next();
            IBulletLoadLifeCycle iBulletLoadLifeCycleCreateKitViewLifecycleDelegate2 = iBulletGlobalConfigService.createKitViewLifecycleDelegate(contextProviderFactoryLIZ);
            if (iBulletLoadLifeCycleCreateKitViewLifecycleDelegate2 != null) {
                getBulletLifeCycleListenerList().add(iBulletLoadLifeCycleCreateKitViewLifecycleDelegate2);
            }
            aLambdaS504S0200000_31.invoke(iBulletGlobalConfigService);
        }
        IWebGlobalConfigService iWebGlobalConfigService = this.LIZ;
        if (iWebGlobalConfigService != null && (iBulletLoadLifeCycleCreateKitViewLifecycleDelegate = iWebGlobalConfigService.createKitViewLifecycleDelegate(contextProviderFactoryLIZ)) != null) {
            getBulletLifeCycleListenerList().add(iBulletLoadLifeCycleCreateKitViewLifecycleDelegate);
        }
        IWebGlobalConfigService iWebGlobalConfigService2 = this.LIZ;
        if (iWebGlobalConfigService2 != null) {
            aLambdaS504S0200000_31.invoke(iWebGlobalConfigService2);
        }
        Object objProvideInstance = contextProviderFactoryLIZ.provideInstance(BulletWebViewClient.class);
        if (objProvideInstance != null) {
            ((ArrayList) this.LIZJ).add(objProvideInstance);
        }
        Object objProvideInstance2 = contextProviderFactoryLIZ.provideInstance(BulletWebChromeClient.class);
        if (objProvideInstance2 != null) {
            ((ArrayList) this.LIZLLL).add(objProvideInstance2);
        }
        ALambdaS504S0200000_31 aLambdaS504S0200000_312 = new ALambdaS504S0200000_31(this, contextProviderFactoryLIZ, 32);
        Iterator it4 = ((ArrayList) this.LIZIZ).iterator();
        while (it4.hasNext()) {
            aLambdaS504S0200000_312.invoke(it4.next());
        }
        IWebGlobalConfigService iWebGlobalConfigService3 = this.LIZ;
        if (iWebGlobalConfigService3 != null) {
            aLambdaS504S0200000_312.invoke(iWebGlobalConfigService3);
        }
        bulletContext.setBridgeRegistry(getBridgeRegistry());
        bulletContext.getBulletGlobalLifeCycleListenerList().clear();
        bulletContext.setBulletGlobalLifeCycleListenerList(getBulletLifeCycleListenerList());
    }
}
