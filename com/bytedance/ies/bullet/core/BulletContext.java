package com.bytedance.ies.bullet.core;

import X.C1156580g5t;
import X.C1224980hsD;
import X.C1517240pTb;
import X.C1525920phb;
import X.C1526220pi5;
import X.C1546750qFC;
import X.C1555770qTk;
import X.InterfaceC1506120pBf;
import Y.ACallableS18S1100000_31;
import Y.ACallableS29S1200000_31;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.ies.argus.api.ArgusContainerDelegate;
import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.bullet.base.core.common.Components;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.kit.bridge.IBridge3Registry;
import com.bytedance.ies.bullet.secure.HybridSecureManager;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IReleasable;
import com.bytedance.ies.bullet.service.base.api.IServiceContext;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.monitor.BulletMonitor;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes26.dex */
public final class BulletContext implements IReleasable {
    public ArgusContainerDelegate argusContainerDelegate;
    public String bid;
    public IBridge3Registry bridge3Registry;
    public InterfaceC1506120pBf bridgeRegistry;
    public List<IBulletLoadLifeCycle> bulletGlobalLifeCycleListenerList;
    public IBulletLoadLifeCycle bulletLoadLifeCycleListener;
    public final C1156580g5t bulletPerfMetric;
    public final C1525920phb callStackContext;
    public Components clientComponent;
    public final BulletContainerContext containerContext;
    public Context context;
    public final Lazy iBulletAbility$delegate;
    public boolean ignoreOrientationChanged;
    public Boolean isRebuild;
    public boolean isSimpleCard;
    public Pair<? extends WeakReference<Activity>, ? extends DefaultLifecycleObserver> lastObserver;
    public Uri loadUri;
    public final Lazy logContext$delegate;
    public final C1526220pi5 lynxContext;
    public AbsBulletMonitorCallback monitorCallback;
    public C1546750qFC monitorContext;
    public final BulletOptContext optimizeContext;
    public Uri prefetchUri;
    public final BulletRLContext resourceContext;
    public Scenes scene;
    public volatile ISchemaData schemaData;
    public SchemaModelUnion schemaModelUnion;
    public final BulletSchemeContext schemeContext;
    public IServiceContext serviceContext;
    public String sessionId;
    public volatile C1224980hsD uriIdentifier;
    public boolean useCardMode;
    public IKitViewService viewService;
    public final BulletWebContext webContext;

    public final ArgusContainerDelegate getArgusContainerDelegate() {
        return this.argusContainerDelegate;
    }

    public final String getBid() {
        return this.bid;
    }

    public final IBridge3Registry getBridge3Registry() {
        return this.bridge3Registry;
    }

    public final InterfaceC1506120pBf getBridgeRegistry() {
        return this.bridgeRegistry;
    }

    public final List<IBulletLoadLifeCycle> getBulletGlobalLifeCycleListenerList() {
        return this.bulletGlobalLifeCycleListenerList;
    }

    public final IBulletLoadLifeCycle getBulletLoadLifeCycleListener() {
        return this.bulletLoadLifeCycleListener;
    }

    public final C1156580g5t getBulletPerfMetric() {
        return this.bulletPerfMetric;
    }

    public final C1525920phb getCallStackContext() {
        return this.callStackContext;
    }

    public final Components getClientComponent() {
        return this.clientComponent;
    }

    public final BulletContainerContext getContainerContext() {
        return this.containerContext;
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean getIgnoreOrientationChanged() {
        return this.ignoreOrientationChanged;
    }

    public final Uri getLoadUri() {
        return this.loadUri;
    }

    public final C1526220pi5 getLynxContext() {
        return this.lynxContext;
    }

    public final AbsBulletMonitorCallback getMonitorCallback() {
        return this.monitorCallback;
    }

    public final C1546750qFC getMonitorContext() {
        return this.monitorContext;
    }

    public final BulletOptContext getOptimizeContext() {
        return this.optimizeContext;
    }

    public final Uri getPrefetchUri() {
        return this.prefetchUri;
    }

    public final BulletRLContext getResourceContext() {
        return this.resourceContext;
    }

    public final Scenes getScene() {
        return this.scene;
    }

    public final ISchemaData getSchemaData() {
        return this.schemaData;
    }

    public final SchemaModelUnion getSchemaModelUnion() {
        return this.schemaModelUnion;
    }

    public final BulletSchemeContext getSchemeContext() {
        return this.schemeContext;
    }

    public final IServiceContext getServiceContext() {
        return this.serviceContext;
    }

    public final C1224980hsD getUriIdentifier() {
        return this.uriIdentifier;
    }

    public final boolean getUseCardMode() {
        return this.useCardMode;
    }

    public final IKitViewService getViewService() {
        return this.viewService;
    }

    public final BulletWebContext getWebContext() {
        return this.webContext;
    }

    public final Boolean isRebuild() {
        return this.isRebuild;
    }

    public final boolean isSimpleCard() {
        return this.isSimpleCard;
    }

    public final IBulletAbility getIBulletAbility() {
        return (IBulletAbility) this.iBulletAbility$delegate.getValue();
    }

    public final LoggerContext getLogContext() {
        return (LoggerContext) this.logContext$delegate.getValue();
    }

    public final String getSessionId() {
        String str = this.sessionId;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sessionId");
        return null;
    }

    public final boolean isFallback() {
        if (this.containerContext.LJFF != null) {
            return true;
        }
        return false;
    }

    private final void removeOldObserver() {
        Pair<? extends WeakReference<Activity>, ? extends DefaultLifecycleObserver> pair = this.lastObserver;
        if (pair != null) {
            WeakReference<Activity> first = pair.getFirst();
            DefaultLifecycleObserver second = pair.getSecond();
            ComponentCallbacks2 componentCallbacks2 = (Activity) first.get();
            if (componentCallbacks2 instanceof LifecycleOwner) {
                ((LifecycleOwner) componentCallbacks2).getLifecycle().removeObserver(second);
            }
        }
        this.lastObserver = null;
    }

    @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public void release() {
        this.bulletLoadLifeCycleListener = null;
        this.bulletGlobalLifeCycleListenerList.clear();
        this.lynxContext.LIZ = null;
        this.webContext.LIZJ = null;
        this.serviceContext = null;
        this.viewService = null;
        setContext(null);
        this.bridgeRegistry = null;
        this.bridge3Registry = null;
        ArgusContainerDelegate argusContainerDelegate = this.argusContainerDelegate;
        if (argusContainerDelegate != null) {
            BaseEventCenter baseEventCenter = argusContainerDelegate.LIZ.LIZLLL;
            CoroutineScopeKt.cancel$default((CoroutineScope) baseEventCenter.LIZIZ.getValue(), null, 1, null);
            CoroutineScopeKt.cancel$default(baseEventCenter.LIZ(), null, 1, null);
        }
        this.argusContainerDelegate = null;
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.0phb] */
    public BulletContext() {
        this.logContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 181));
        BulletMonitor.INSTANCE.getClass();
        this.monitorCallback = BulletMonitor.LIZ.invoke();
        this.monitorContext = new C1546750qFC(0);
        this.bid = "default_bid";
        ISchemaData iSchemaDataGenerateSchemaData = this.schemaData;
        if (iSchemaDataGenerateSchemaData == null) {
            SchemaService companion = SchemaService.Companion.getInstance();
            String str = this.bid;
            Uri EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            iSchemaDataGenerateSchemaData = companion.generateSchemaData(str, EMPTY);
        }
        this.schemaModelUnion = new SchemaModelUnion(iSchemaDataGenerateSchemaData);
        this.scene = Scenes.Card;
        this.clientComponent = Components.View;
        this.bulletGlobalLifeCycleListenerList = new ArrayList();
        this.iBulletAbility$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 180));
        this.schemeContext = new BulletSchemeContext();
        this.lynxContext = new C1526220pi5();
        this.webContext = new BulletWebContext();
        this.containerContext = new BulletContainerContext();
        this.resourceContext = new BulletRLContext();
        this.bulletPerfMetric = new C1156580g5t(this);
        this.optimizeContext = new BulletOptContext();
        this.callStackContext = new Object() { // from class: X.0phb
        };
        Lazy<HybridSecureManager> lazy = HybridSecureManager.LIZJ;
        this.argusContainerDelegate = C1517240pTb.LIZ().LIZIZ();
    }

    public final void setArgusContainerDelegate(ArgusContainerDelegate argusContainerDelegate) {
        this.argusContainerDelegate = argusContainerDelegate;
    }

    public final void setBid(String str) {
        this.bid = str;
    }

    public final void setBridge3Registry(IBridge3Registry iBridge3Registry) {
        this.bridge3Registry = iBridge3Registry;
    }

    public final void setBridgeRegistry(InterfaceC1506120pBf interfaceC1506120pBf) {
        this.bridgeRegistry = interfaceC1506120pBf;
    }

    public final void setBulletLoadLifeCycleListener(IBulletLoadLifeCycle iBulletLoadLifeCycle) {
        this.bulletLoadLifeCycleListener = iBulletLoadLifeCycle;
    }

    public final void setIgnoreOrientationChanged(boolean z) {
        this.ignoreOrientationChanged = z;
    }

    public final void setLoadUri(Uri uri) {
        this.loadUri = uri;
    }

    public final void setPrefetchUri(Uri uri) {
        this.prefetchUri = uri;
    }

    public final void setRebuild(Boolean bool) {
        this.isRebuild = bool;
    }

    public final void setSchemaData(ISchemaData iSchemaData) {
        this.schemaData = iSchemaData;
    }

    public final void setServiceContext(IServiceContext iServiceContext) {
        this.serviceContext = iServiceContext;
    }

    public final void setSimpleCard(boolean z) {
        this.isSimpleCard = z;
    }

    public final void setUriIdentifier(C1224980hsD c1224980hsD) {
        this.uriIdentifier = c1224980hsD;
    }

    public final void setUseCardMode(boolean z) {
        this.useCardMode = z;
    }

    public final void setViewService(IKitViewService iKitViewService) {
        this.viewService = iKitViewService;
    }

    public final void setBulletGlobalLifeCycleListenerList(List<IBulletLoadLifeCycle> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bulletGlobalLifeCycleListenerList = list;
    }

    public final void setClientComponent(Components components) {
        Intrinsics.checkNotNullParameter(components, "<set-?>");
        this.clientComponent = components;
    }

    public final void setMonitorCallback(AbsBulletMonitorCallback absBulletMonitorCallback) {
        Intrinsics.checkNotNullParameter(absBulletMonitorCallback, "<set-?>");
        this.monitorCallback = absBulletMonitorCallback;
    }

    public final void setMonitorContext(C1546750qFC c1546750qFC) {
        Intrinsics.checkNotNullParameter(c1546750qFC, "<set-?>");
        this.monitorContext = c1546750qFC;
    }

    public final void setScene(Scenes scenes) {
        Intrinsics.checkNotNullParameter(scenes, "<set-?>");
        this.scene = scenes;
    }

    public final void setSchemaModelUnion(SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(schemaModelUnion, "<set-?>");
        this.schemaModelUnion = schemaModelUnion;
    }

    public final void setSessionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sessionId = str;
    }

    public final void attachCaller(Context caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        C1525920phb c1525920phb = this.callStackContext;
        String sessionId = getSessionId();
        c1525920phb.getClass();
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Task.callInBackground(new ACallableS18S1100000_31(caller, sessionId, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setContext(Context context) {
        if (IConditionCallKt.getBulletContextLeakFix()) {
            removeOldObserver();
        }
        this.context = context;
        if ((context instanceof Activity) && (context instanceof LifecycleOwner) && IConditionCallKt.getBulletContextLeakFix()) {
            WeakReference weakReference = new WeakReference(context);
            C1555770qTk c1555770qTk = new C1555770qTk(this);
            ((LifecycleOwner) context).getLifecycle().addObserver(c1555770qTk);
            this.lastObserver = TuplesKt.to(weakReference, c1555770qTk);
        }
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.0phb] */
    public BulletContext(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.logContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 181));
        BulletMonitor.INSTANCE.getClass();
        this.monitorCallback = BulletMonitor.LIZ.invoke();
        this.monitorContext = new C1546750qFC(0);
        this.bid = "default_bid";
        ISchemaData iSchemaDataGenerateSchemaData = this.schemaData;
        if (iSchemaDataGenerateSchemaData == null) {
            SchemaService companion = SchemaService.Companion.getInstance();
            String str = this.bid;
            Uri EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            iSchemaDataGenerateSchemaData = companion.generateSchemaData(str, EMPTY);
        }
        this.schemaModelUnion = new SchemaModelUnion(iSchemaDataGenerateSchemaData);
        this.scene = Scenes.Card;
        this.clientComponent = Components.View;
        this.bulletGlobalLifeCycleListenerList = new ArrayList();
        this.iBulletAbility$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 180));
        this.schemeContext = new BulletSchemeContext();
        this.lynxContext = new C1526220pi5();
        this.webContext = new BulletWebContext();
        this.containerContext = new BulletContainerContext();
        this.resourceContext = new BulletRLContext();
        this.bulletPerfMetric = new C1156580g5t(this);
        this.optimizeContext = new BulletOptContext();
        this.callStackContext = new Object() { // from class: X.0phb
        };
        Lazy<HybridSecureManager> lazy = HybridSecureManager.LIZJ;
        this.argusContainerDelegate = C1517240pTb.LIZ().LIZIZ();
        setSessionId(sessionId);
    }

    public final void attachCallee(Context callee, Scenes scenes) {
        Intrinsics.checkNotNullParameter(callee, "callee");
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        C1525920phb c1525920phb = this.callStackContext;
        String sessionId = getSessionId();
        c1525920phb.getClass();
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Task.callInBackground(new ACallableS29S1200000_31(callee, sessionId, scenes, 1));
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.0phb] */
    public BulletContext(String sessionId, ISchemaData iSchemaData) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.logContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 181));
        BulletMonitor.INSTANCE.getClass();
        this.monitorCallback = BulletMonitor.LIZ.invoke();
        this.monitorContext = new C1546750qFC(0);
        this.bid = "default_bid";
        ISchemaData iSchemaDataGenerateSchemaData = this.schemaData;
        if (iSchemaDataGenerateSchemaData == null) {
            SchemaService companion = SchemaService.Companion.getInstance();
            String str = this.bid;
            Uri EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            iSchemaDataGenerateSchemaData = companion.generateSchemaData(str, EMPTY);
        }
        this.schemaModelUnion = new SchemaModelUnion(iSchemaDataGenerateSchemaData);
        this.scene = Scenes.Card;
        this.clientComponent = Components.View;
        this.bulletGlobalLifeCycleListenerList = new ArrayList();
        this.iBulletAbility$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 180));
        this.schemeContext = new BulletSchemeContext();
        this.lynxContext = new C1526220pi5();
        this.webContext = new BulletWebContext();
        this.containerContext = new BulletContainerContext();
        this.resourceContext = new BulletRLContext();
        this.bulletPerfMetric = new C1156580g5t(this);
        this.optimizeContext = new BulletOptContext();
        this.callStackContext = new Object() { // from class: X.0phb
        };
        Lazy<HybridSecureManager> lazy = HybridSecureManager.LIZJ;
        this.argusContainerDelegate = C1517240pTb.LIZ().LIZIZ();
        setSessionId(sessionId);
        this.schemaData = iSchemaData;
    }
}
