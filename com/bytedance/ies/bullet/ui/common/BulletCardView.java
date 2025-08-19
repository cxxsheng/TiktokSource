package com.bytedance.ies.bullet.ui.common;

import X.AbstractC1528910pmQ;
import X.C0HDP;
import X.C0HE3;
import X.C0XNL;
import X.C10MN;
import X.C1157500g7N;
import X.C1226520huh;
import X.C1509930pHo;
import X.C1526220pi5;
import X.C1528960pmV;
import X.C1528970pmW;
import X.C1529020pmb;
import X.C1534950pwA;
import X.C523520KYh;
import X.C840940Ws5;
import X.InterfaceC1506120pBf;
import X.InterfaceC1529060pmf;
import Y.ACallableS108S0200000_10;
import Y.ACallableS397S0100000_10;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.android.anniex.base.depend.DeviceDepend;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.core.common.Components;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.BulletLifeCycleManager;
import com.bytedance.ies.bullet.core.BulletSchemeContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLifeCycleV2;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.OnGlobalLifeCycleListener;
import com.bytedance.ies.bullet.core.PoolBulletLifeCycle;
import com.bytedance.ies.bullet.core.common.DebugConfig;
import com.bytedance.ies.bullet.core.common.DebugInfo;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.device.BulletDeviceUtils;
import com.bytedance.ies.bullet.core.event.KitActionType;
import com.bytedance.ies.bullet.core.event.MiddlewareEvent;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.YieldError;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceContext;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.monitor.deviceperf.ScrollInfo;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.interceptor.BundleInterceptor;
import com.bytedance.ies.bullet.service.sdk.SchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.Orientation;
import com.bytedance.ies.bullet.ui.common.container.IBulletEventInterceptor;
import com.bytedance.ies.bullet.ui.common.loader.BulletContainerLoader;
import com.bytedance.ies.bullet.ui.common.utils.ScreenInfo;
import com.bytedance.ies.bullet.ui.common.utils.ViewUtil;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.coremedia.iso.boxes.PerformerBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.xml.transform.Transformer;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS13S2300000_31;
import kotlin.jvm.internal.ALambdaS25S2200000_31;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public class BulletCardView extends FrameLayout implements IBulletContainer, IBulletLifeCycle, IServiceToken {
    public static final C1529020pmb Companion = new Object() { // from class: X.0pmb
    };
    public static volatile boolean initializeDefaultBid;
    public final String ON_USER_CAPTURE_SCREEN;
    public Map<Integer, View> _$_findViewCache;
    public IBulletActivityWrapper activityWrapper;
    public C1528960pmV bulletActivityDelegate;
    public BulletContainerLoader bulletContainerLoader;
    public BulletContext bulletContext;
    public boolean changeOrientationEventToLayoutChange;
    public long createViewTime;
    public Integer curHorizontalBreakPoint;
    public Integer curVerticalBreakPoint;
    public IKitViewService currentKitView;
    public DebugInfo debugInfo;
    public final Lazy decorView$delegate;
    public IBulletEventInterceptor eventInterceptor;
    public List<InterfaceC1529060pmf> eventListeners;
    public String foldStatus;
    public AtomicBoolean hasKitView;
    public boolean isAutoReleasableWhenDetached;
    public AtomicBoolean isJsRuntimeReady;
    public boolean isReleased;
    public AtomicBoolean isResuming;
    public boolean isRootViewFirstLayout;
    public Orientation lastOrientation;
    public ConcurrentLinkedQueue<IBulletLifeCycle> lifeCycleListeners;
    public final AtomicInteger loadStatus;
    public ContextProviderFactory localContextProviderFactory;
    public ILynxClientDelegate lynxClient;
    public String mBid;
    public Scenes mCurrentScene;
    public final List<MiddlewareEvent> middlewareEvents;
    public Integer padAdapterHeight;
    public Integer padAdapterWidth;
    public final ContextProviderFactory providerFactory;
    public View.OnLayoutChangeListener rootViewLayoutListener;
    public C0HE3 screenCaptureListener;
    public Map<String, ? extends Object> screenProps;
    public final Lazy serviceContext$delegate;
    public Uri uri;

    public boolean com_bytedance_ies_bullet_ui_common_BulletCardView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public boolean hasErrorView() {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_bullet_ui_common_BulletCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setLoadingView(View loadingView, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
    }

    public IBulletActivityWrapper getActivityWrapper() {
        return this.activityWrapper;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
    public String getBid() {
        return this.mBid;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public BulletContext getBulletContext() {
        return this.bulletContext;
    }

    public final IBulletEventInterceptor getEventInterceptor() {
        return this.eventInterceptor;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public IKitViewService getKitView() {
        return this.currentKitView;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public ILynxClientDelegate getLynxClient() {
        return this.lynxClient;
    }

    public final Scenes getMCurrentScene() {
        return this.mCurrentScene;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public ContextProviderFactory getProviderFactory() {
        return this.providerFactory;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final boolean isAutoReleasableWhenDetached() {
        return this.isAutoReleasableWhenDetached;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
    public Map<Class<?>, Object> getAllDependency() {
        return IServiceToken.DefaultImpls.getAllDependency(this);
    }

    public final boolean hasKitView() {
        return this.hasKitView.get();
    }

    private final View getDecorView() {
        return (View) this.decorView$delegate.getValue();
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public Uri getCurrentUri() {
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null) {
            return bulletContext.getLoadUri();
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public Uri getProcessingUri() {
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null) {
            return bulletContext.getLoadUri();
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public SchemaModelUnion getSchemaModelUnion() {
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            return bulletContext.getSchemaModelUnion();
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
    public IServiceContext getServiceContext() {
        return (IServiceContext) this.serviceContext$delegate.getValue();
    }

    public final void removePoolBulletLifeCycle() {
        IBulletLifeCycle poolBulletLifeCycle = getPoolBulletLifeCycle();
        if ((poolBulletLifeCycle instanceof PoolBulletLifeCycle) && poolBulletLifeCycle != null) {
            removeLifeCycleListener(poolBulletLifeCycle);
        }
    }

    public final IBulletLifeCycle getPoolBulletLifeCycle() {
        Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
        while (it.hasNext()) {
            IBulletLifeCycle next = it.next();
            if (next instanceof PoolBulletLifeCycle) {
                return next;
            }
        }
        return null;
    }

    public final boolean isLoadFail() {
        if (this.loadStatus.get() == LoadStatus.FAIL.ordinal()) {
            return true;
        }
        return false;
    }

    public final boolean isLoadSuccess() {
        if (this.loadStatus.get() == LoadStatus.SUCCESS.ordinal()) {
            return true;
        }
        return false;
    }

    public final boolean isLoading() {
        if (this.loadStatus.get() == LoadStatus.LOADING.ordinal()) {
            return true;
        }
        return false;
    }

    public final void onPopupDestroy$anniex_release() {
        dealWithAction(KitActionType.Closed);
        IKitViewService iKitViewService = this.currentKitView;
        if (iKitViewService != null) {
            iKitViewService.destroy(true);
        }
        this.currentKitView = null;
        this.bulletContainerLoader.d = null;
    }

    private final void markScene() {
        Components components;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            bulletContext.setScene(this.mCurrentScene);
        }
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null) {
            int i = C1157500g7N.LIZ[this.mCurrentScene.ordinal()];
            if (i != 2) {
                if (i != 4) {
                    components = Components.View;
                } else {
                    components = Components.DialogFragment;
                }
            } else {
                components = Components.Activity;
            }
            bulletContext2.setClientComponent(components);
        }
    }

    private final void observerKitViewLayoutChanged() {
        IKitViewService iKitViewService;
        View viewRealView;
        if (!IConditionCallKt.enableAnnieXPadGPContainerMigration()) {
            return;
        }
        Scenes scenes = this.mCurrentScene;
        if ((scenes == Scenes.PopupFragment || scenes == Scenes.AbsActivity) && (iKitViewService = this.currentKitView) != null && (viewRealView = iKitViewService.realView()) != null) {
            viewRealView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0hWV
                /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
                @Override // android.view.View.OnLayoutChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onLayoutChange(android.view.View r10, int r11, int r12, int r13, int r14, int r15, int r16, int r17, int r18) {
                    /*
                        r9 = this;
                        int r13 = r13 - r11
                        if (r13 <= 0) goto L6d
                        int r14 = r14 - r12
                        if (r14 <= 0) goto L6d
                        com.bytedance.ies.bullet.core.device.BulletDeviceUtils r4 = com.bytedance.ies.bullet.core.device.BulletDeviceUtils.INSTANCE
                        double r1 = (double) r13
                        com.bytedance.ies.bullet.ui.common.BulletCardView r0 = r9.a
                        android.content.Context r0 = r0.getContext()
                        java.lang.String r3 = "context"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
                        r4.getClass()
                        int r5 = com.bytedance.ies.bullet.core.device.BulletDeviceUtils.LJIIIZ(r0, r1)
                        double r1 = (double) r14
                        com.bytedance.ies.bullet.ui.common.BulletCardView r0 = r9.a
                        android.content.Context r0 = r0.getContext()
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
                        int r4 = com.bytedance.ies.bullet.core.device.BulletDeviceUtils.LJIIIZ(r0, r1)
                        com.bytedance.ies.bullet.ui.common.BulletCardView r0 = r9.a
                        java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r0.screenProps
                        if (r0 == 0) goto L5e
                        java.lang.String r3 = "containerWidth"
                        java.lang.Object r1 = r0.get(r3)
                        boolean r0 = r1 instanceof java.lang.Integer
                        r8 = 1
                        r7 = 0
                        if (r0 == 0) goto Lad
                        java.lang.Number r1 = (java.lang.Number) r1
                        int r0 = r1.intValue()
                        if (r5 != r0) goto Lad
                        r0 = 1
                    L44:
                        java.lang.String r2 = "containerHeight"
                        if (r0 == 0) goto L6e
                        com.bytedance.ies.bullet.ui.common.BulletCardView r0 = r9.a
                        java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r0.screenProps
                        if (r0 == 0) goto L6e
                        java.lang.Object r1 = r0.get(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L6e
                        java.lang.Number r1 = (java.lang.Number) r1
                        int r0 = r1.intValue()
                        if (r4 != r0) goto L6e
                    L5e:
                        com.bytedance.ies.bullet.ui.common.BulletCardView r0 = r9.a
                        com.bytedance.ies.bullet.service.base.IKitViewService r0 = r0.currentKitView
                        if (r0 == 0) goto L6d
                        android.view.View r0 = r0.realView()
                        if (r0 == 0) goto L6d
                        r0.removeOnLayoutChangeListener(r9)
                    L6d:
                        return
                    L6e:
                        com.bytedance.ies.bullet.ui.common.BulletCardView r0 = r9.a
                        com.bytedance.ies.bullet.service.base.IKitViewService r6 = r0.currentKitView
                        if (r6 == 0) goto L92
                        r0 = 2
                        kotlin.Pair[] r1 = new kotlin.Pair[r0]
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
                        r1[r7] = r0
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
                        r1[r8] = r0
                        java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r1)
                        r6.updateGlobalProps(r0)
                    L92:
                        com.bytedance.ies.bullet.ui.common.BulletCardView r0 = r9.a
                        java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r0.screenProps
                        boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableMap(r1)
                        if (r0 == 0) goto L5e
                        if (r1 == 0) goto L5e
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
                        r1.put(r3, r0)
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                        r1.put(r2, r0)
                        goto L5e
                    Lad:
                        r0 = 0
                        goto L44
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnLayoutChangeListenerC1211520hWV.onLayoutChange(android.view.View, int, int, int, int, int, int, int, int):void");
                }
            });
        }
    }

    private final void removeManagerWithSessionId() {
        String sessionId;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null && (sessionId = bulletContext.getSessionId()) != null) {
            BulletContext bulletContext2 = this.bulletContext;
            Intrinsics.checkNotNull(bulletContext2);
            removeLifeCycleListener(bulletContext2.getMonitorCallback().LIZIZ());
            BulletContextManager.Companion.getInstance().removeContext(sessionId);
            C1509930pHo.LIZJ(sessionId);
            C523520KYh.LIZ.remove(sessionId);
        }
    }

    private final void removeScreenCaptureListener() {
        String sessionId;
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        } else {
            sessionId = null;
        }
        bulletLogger.printTridentLog("onUserCaptureScreen removeScreenCaptureListener", null, LogLevel.I, "", sessionId, "", "");
        C0HE3 c0he3 = this.screenCaptureListener;
        if (c0he3 != null) {
            Task.callInBackground(new ACallableS108S0200000_10(this, c0he3, 0));
            this.screenCaptureListener = null;
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public String getSessionId() {
        String sessionId;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext == null || (sessionId = bulletContext.getSessionId()) == null) {
            sessionId = "";
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSessionId:");
        sb.append(sessionId);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XView");
        return sessionId;
    }

    public void onBulletViewCreate() {
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                it2.onBulletViewCreate();
            }
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "obulvc", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
    }

    public void onBulletViewRelease() {
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                it2.onBulletViewRelease();
            }
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "obulvrel", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
        removeScreenCaptureListener();
    }

    public void onClose() {
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                it2.onClose();
            }
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "oclo", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
        removeScreenCaptureListener();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        AbsBulletMonitorCallback monitorCallback;
        super.onDetachedFromWindow();
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null && (monitorCallback = bulletContext.getMonitorCallback()) != null) {
            monitorCallback.LJIIIIZZ();
        }
        IBulletActivityWrapper activityWrapper = getActivityWrapper();
        if (activityWrapper != null) {
            activityWrapper.LJ(this.bulletActivityDelegate);
        }
        C1528970pmW.LIZIZ.LIZIZ(this, getBid());
        if (this.isAutoReleasableWhenDetached) {
            release();
        }
        removeManagerWithSessionId();
    }

    public void onOpen() {
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                it2.onOpen();
            }
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "oop", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
        addScreenCaptureListener();
    }

    private final void addScreenCaptureListener() {
        String sessionId;
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserCaptureScreen addScreenCaptureListener， isBaseMode：");
        sb.append(AnnieXRuntime.LIZ().LJI());
        sb.append("isPrivacyDialogShow：");
        sb.append(AnnieXRuntime.LIZ().LJIIIZ());
        String strRelease = StringBuilderCache.release(sb);
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        } else {
            sessionId = null;
        }
        bulletLogger.printTridentLog(strRelease, null, LogLevel.I, "", sessionId, "", "");
        if (!AnnieXRuntime.LIZ().LJI() && !AnnieXRuntime.LIZ().LJIIIZ() && this.screenCaptureListener == null) {
            this.screenCaptureListener = new C0HE3() { // from class: X.0pTc
                @Override // X.C0HE3
                public final void LIZ(int i) {
                    String sessionId2;
                    BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onUserCaptureScreen onCapture, responseType=");
                    sb2.append(i);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    BulletContext bulletContext2 = this.LIZ.bulletContext;
                    if (bulletContext2 != null) {
                        sessionId2 = bulletContext2.getSessionId();
                    } else {
                        sessionId2 = null;
                    }
                    bulletLogger2.printTridentLog(strRelease2, null, LogLevel.I, "", sessionId2, "", "");
                    if (i == 0) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "BulletCardView$addScreenCaptureListener$1_onCapture");
                        final BulletCardView bulletCardView = this.LIZ;
                        transmitHandler.post(new Runnable() { // from class: X.0pTd
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                final BulletCardView bulletCardView2 = bulletCardView;
                                bulletCardView2.onEvent(new IEvent(bulletCardView2) { // from class: X.0pTe
                                    public final String LIZ;

                                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                    public final Object getParams() {
                                        return null;
                                    }

                                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                    public final String getName() {
                                        return this.LIZ;
                                    }

                                    {
                                        this.LIZ = bulletCardView2.ON_USER_CAPTURE_SCREEN;
                                    }
                                });
                            }
                        });
                    }
                }
            };
            Task.callInBackground(new ACallableS397S0100000_10(this, 12));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        AbsBulletMonitorCallback monitorCallback;
        AbsBulletMonitorCallback monitorCallback2;
        super.onAttachedToWindow();
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null && (monitorCallback2 = bulletContext.getMonitorCallback()) != null) {
            Uri uri = this.uri;
            if (uri != null) {
                uri.getPath();
            }
            monitorCallback2.LJJII();
        }
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null && (monitorCallback = bulletContext2.getMonitorCallback()) != null) {
            monitorCallback.LJII(this);
        }
        if (this.bulletContext != null) {
            BulletContextManager companion = BulletContextManager.Companion.getInstance();
            BulletContext bulletContext3 = this.bulletContext;
            Intrinsics.checkNotNull(bulletContext3);
            companion.addContext(bulletContext3);
            C1509930pHo.LIZIZ(this.localContextProviderFactory, getSessionId());
        }
        IBulletActivityWrapper activityWrapper = getActivityWrapper();
        if (activityWrapper != null) {
            activityWrapper.LJI(this.bulletActivityDelegate);
        }
        C1528970pmW c1528970pmW = C1528970pmW.LIZIZ;
        String bid = getBid();
        c1528970pmW.getClass();
        if (bid != null) {
            if (c1528970pmW.LIZ(bid) == null) {
                c1528970pmW.LIZ.put(bid, new LinkedHashMap());
            }
            Map<String, IBulletContainer> mapLIZ = c1528970pmW.LIZ(bid);
            if (mapLIZ != null) {
                mapLIZ.put(String.valueOf(hashCode()), this);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public void reLoadUri() {
        String sessionId;
        Bundle bundle;
        BulletSchemeContext schemeContext;
        AbsBulletMonitorCallback monitorCallback;
        BulletContainerContext containerContext;
        if (isLoading()) {
            return;
        }
        if (this.uri != null) {
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null && (containerContext = bulletContext.getContainerContext()) != null) {
                containerContext.LIZ = true;
            }
            BulletContext bulletContext2 = this.bulletContext;
            if (bulletContext2 != null && (monitorCallback = bulletContext2.getMonitorCallback()) != null) {
                monitorCallback.LJJI(this);
            }
            Uri uri = this.uri;
            Intrinsics.checkNotNull(uri);
            BulletContext bulletContext3 = this.bulletContext;
            if (bulletContext3 != null && (schemeContext = bulletContext3.getSchemeContext()) != null) {
                bundle = schemeContext.getBundle();
            } else {
                bundle = null;
            }
            loadUriInner(uri, bundle, this.localContextProviderFactory);
        }
        BulletContext bulletContext4 = this.bulletContext;
        if (bulletContext4 != null && (sessionId = bulletContext4.getSessionId()) != null) {
            SLMonitorCompat.LJIIJJI(SLMonitorCompat.LIZ, sessionId, null, null, 6);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        r0 = r7.bulletContext;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
    
        if (r0 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
    
        r0 = r0.getScene();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
    
        if (r0 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0047, code lost:
    
        r6 = r0.getTag();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        r0 = r5.getDebugTagPrefix();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004f, code lost:
    
        if (r0 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        if (r0.length() == 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
    
        new java.lang.StringBuilder();
        r5 = O.O.C(r5.getDebugTagPrefix(), " - ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        r0 = r7.bulletContext;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        if (r0 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        r0 = r0.getContainerContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006e, code lost:
    
        if (r0 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0070, code lost:
    
        r0 = r0.getCacheType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0074, code lost:
    
        r2 = com.bytedance.ies.bullet.service.base.IPreRenderServiceKt.provideSuffix(r0);
        new java.lang.StringBuilder();
        r0 = r7.currentKitView;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0085, code lost:
    
        if (r0 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0087, code lost:
    
        r4 = r0.getViewTag();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008b, code lost:
    
        r3.setText(O.O.C(r6, '_', r5, r4, r2));
        com.bytedance.ies.bullet.core.BulletEnv.Companion.getInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0097, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0098, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009a, code lost:
    
        r5 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        r6 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void addTagView() throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            java.lang.String r0 = r7.getBid()
            com.bytedance.ies.bullet.core.common.DebugInfo r5 = com.bytedance.ies.bullet.core.common.DebugConfig.LIZ(r0)
            r7.debugInfo = r5
            com.bytedance.ies.bullet.core.BulletEnv$Companion r1 = com.bytedance.ies.bullet.core.BulletEnv.Companion
            com.bytedance.ies.bullet.core.BulletEnv r0 = r1.getInstance()
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L97
            com.bytedance.ies.bullet.core.BulletEnv r0 = r1.getInstance()
            boolean r0 = r0.LIZIZ
            if (r0 == 0) goto L97
            boolean r0 = r5.getShowDebugTagView()
            if (r0 == 0) goto L97
            r0 = 1
            r4 = 0
            if (r0 == 0) goto L97
            if (r5 == 0) goto L97
            int r2 = r7.getChildCount()
            r1 = 1
        L2d:
            if (r1 >= r2) goto La4
            android.view.View r3 = r7.getChildAt(r1)
            if (r3 == 0) goto La1
            boolean r0 = r3 instanceof com.bytedance.ies.bullet.ui.common.DebugTagTextView
            if (r0 == 0) goto L9f
            android.widget.TextView r3 = (android.widget.TextView) r3
        L3b:
            if (r3 == 0) goto La1
        L3d:
            com.bytedance.ies.bullet.core.BulletContext r0 = r7.bulletContext
            if (r0 == 0) goto L9d
            com.bytedance.ies.bullet.core.common.Scenes r0 = r0.getScene()
            if (r0 == 0) goto L9d
            java.lang.String r6 = r0.getTag()
        L4b:
            java.lang.String r0 = r5.getDebugTagPrefix()
            if (r0 == 0) goto L9a
            int r0 = r0.length()
            if (r0 == 0) goto L9a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r5.getDebugTagPrefix()
            java.lang.String r0 = " - "
            java.lang.String r5 = O.O.C(r1, r0)
        L66:
            com.bytedance.ies.bullet.core.BulletContext r0 = r7.bulletContext
            if (r0 == 0) goto L98
            com.bytedance.ies.bullet.core.BulletContainerContext r0 = r0.getContainerContext()
            if (r0 == 0) goto L98
            com.bytedance.ies.bullet.service.base.CacheType r0 = r0.getCacheType()
        L74:
            java.lang.String r2 = com.bytedance.ies.bullet.service.base.IPreRenderServiceKt.provideSuffix(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0 = 95
            java.lang.Character r1 = java.lang.Character.valueOf(r0)
            com.bytedance.ies.bullet.service.base.IKitViewService r0 = r7.currentKitView
            if (r0 == 0) goto L8b
            java.lang.String r4 = r0.getViewTag()
        L8b:
            java.lang.String r0 = O.O.C(r6, r1, r5, r4, r2)
            r3.setText(r0)
            com.bytedance.ies.bullet.core.BulletEnv$Companion r0 = com.bytedance.ies.bullet.core.BulletEnv.Companion
            r0.getInstance()
        L97:
            return
        L98:
            r0 = r4
            goto L74
        L9a:
            java.lang.String r5 = ""
            goto L66
        L9d:
            r6 = r4
            goto L4b
        L9f:
            r3 = r4
            goto L3b
        La1:
            int r1 = r1 + 1
            goto L2d
        La4:
            android.content.Context r0 = r7.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131559870(0x7f0d05be, float:1.8745096E38)
            android.view.View r3 = r1.inflate(r0, r4)
            boolean r0 = r3 instanceof com.bytedance.ies.bullet.ui.common.DebugTagTextView
            if (r0 == 0) goto Lda
            android.widget.TextView r3 = (android.widget.TextView) r3
        Lb9:
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r0 = -2
            r2.<init>(r0, r0)
            r0 = 8388691(0x800053, float:1.175506E-38)
            r2.gravity = r0
            android.content.res.Resources r1 = r7.getResources()
            r0 = 2131165762(0x7f070242, float:1.794575E38)
            int r0 = r1.getDimensionPixelSize(r0)
            r2.leftMargin = r0
            r2.bottomMargin = r0
            r7.addView(r3, r2)
            if (r3 == 0) goto L97
            goto L3d
        Lda:
            r3 = r4
            goto Lb9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.ui.common.BulletCardView.addTagView():void");
    }

    private final void sendWindowSizeEvent() {
        Display display;
        if ((!AnnieXRuntime.LIZIZ().LJ() && !AnnieXRuntime.LIZIZ().LJFF()) || this.mCurrentScene == Scenes.PopupFragment) {
            return;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        if (Build.VERSION.SDK_INT >= 30) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            Activity activityLIZ = C1226520huh.LIZ(context);
            if (activityLIZ != null && (display = activityLIZ.getDisplay()) != null) {
                intRef2.element = display.getMode().getPhysicalHeight();
                intRef.element = display.getMode().getPhysicalWidth();
            }
        } else {
            ViewUtil viewUtil = ViewUtil.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            ScreenInfo screenInfo = viewUtil.getScreenInfo(context2);
            if (screenInfo != null) {
                intRef.element = screenInfo.LIZ;
                intRef2.element = screenInfo.getHeight();
            }
        }
        try {
            onEvent(new IEvent(this, intRef, intRef2) { // from class: X.0gSd
                public final Object LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "windowResize";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    int iPx2dip;
                    int iPx2dip2;
                    JSONObject jSONObject = new JSONObject();
                    if (this.getContext().getResources().getConfiguration().orientation == 2) {
                        jSONObject.put("screenHeight", UIUtils.px2dip(this.getContext(), Math.min(intRef.element, intRef2.element)));
                        jSONObject.put("screenWidth", UIUtils.px2dip(this.getContext(), Math.max(intRef.element, intRef2.element)));
                    } else {
                        jSONObject.put("screenHeight", UIUtils.px2dip(this.getContext(), Math.max(intRef.element, intRef2.element)));
                        jSONObject.put("screenWidth", UIUtils.px2dip(this.getContext(), Math.min(intRef.element, intRef2.element)));
                    }
                    if (this.padAdapterHeight != null) {
                        iPx2dip = UIUtils.px2dip(this.getContext(), r0.intValue());
                    } else {
                        iPx2dip = this.getContext().getResources().getConfiguration().screenHeightDp;
                    }
                    jSONObject.put("contentHeight", iPx2dip);
                    if (this.padAdapterWidth != null) {
                        iPx2dip2 = UIUtils.px2dip(this.getContext(), r0.intValue());
                    } else {
                        iPx2dip2 = this.getContext().getResources().getConfiguration().screenWidthDp;
                    }
                    jSONObject.put("contentWidth", iPx2dip2);
                    this.LIZ = jSONObject;
                }
            });
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ui.com.bul1", "senwisie", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void updateLynxScreenMetrics() {
        ILynxKitViewService iLynxKitViewService;
        SchemaModelUnion schemaModelUnion;
        IKitViewService kitView = getKitView();
        if (kitView != null) {
            Boolean boolValueOf = null;
            if ((kitView instanceof ILynxKitViewService) && (iLynxKitViewService = (ILynxKitViewService) kitView) != null) {
                BulletContext bulletContext = this.bulletContext;
                if (bulletContext != null && (schemaModelUnion = bulletContext.getSchemaModelUnion()) != null) {
                    boolValueOf = Boolean.valueOf(C1534950pwA.LIZLLL(schemaModelUnion, this.mCurrentScene, false));
                }
                Integer num = this.padAdapterWidth;
                Integer num2 = this.padAdapterHeight;
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && num != null && num2 != null) {
                    iLynxKitViewService.updateScreenMetrics(num.intValue(), num2.intValue());
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("BulletCardView updateLynxScreenMetrics : enableIpadAdapter ");
                    sb.append(boolValueOf);
                    sb.append(" , width ");
                    sb.append(num);
                    sb.append(" , height ");
                    sb.append(num2);
                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                    return;
                }
                ViewUtil viewUtil = ViewUtil.INSTANCE;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext()");
                ScreenInfo screenInfo = viewUtil.getScreenInfo(context);
                if (screenInfo == null) {
                    return;
                }
                iLynxKitViewService.updateScreenMetrics(screenInfo.LIZ, screenInfo.getHeight());
                BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BulletCardView updateLynxScreenMetrics : enableIpadAdapter ");
                sb2.append(boolValueOf);
                sb2.append(" , width ");
                sb2.append(screenInfo.LIZ);
                sb2.append(" , height ");
                sb2.append(screenInfo.getHeight());
                bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "");
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public void onEnterBackground() {
        List<IBulletLoadLifeCycle> bulletGlobalLifeCycleListenerList;
        BulletContainerContext containerContext;
        IBulletContainer.DefaultImpls.onEnterBackground(this);
        BulletContext bulletContext = this.bulletContext;
        String sessionId = null;
        if (bulletContext != null && (containerContext = bulletContext.getContainerContext()) != null) {
            containerContext.LJI = "0";
        }
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                if (it2 instanceof IBulletLifeCycleV2) {
                    ((IBulletLifeCycleV2) it2).onEnterBackground(this.uri, this.currentKitView);
                }
            }
            BulletContext bulletContext2 = this.bulletContext;
            if (bulletContext2 != null && (bulletGlobalLifeCycleListenerList = bulletContext2.getBulletGlobalLifeCycleListenerList()) != null) {
                for (IBulletLoadLifeCycle iBulletLoadLifeCycle : bulletGlobalLifeCycleListenerList) {
                    if (iBulletLoadLifeCycle instanceof IBulletLifeCycleV2) {
                        ((IBulletLifeCycleV2) iBulletLoadLifeCycle).onEnterBackground(this.uri, this.currentKitView);
                    }
                }
            }
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "oenba", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
        IBulletEventInterceptor iBulletEventInterceptor = this.eventInterceptor;
        if (iBulletEventInterceptor != null && iBulletEventInterceptor.shouldInterceptForegroundEvent()) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            BulletContext bulletContext3 = this.bulletContext;
            if (bulletContext3 != null) {
                sessionId = bulletContext3.getSessionId();
            }
            bulletLogger.printCoreLog(sessionId, "onEnterBackground is intercepted", "XView", LogLevel.W);
            return;
        }
        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
        BulletContext bulletContext4 = this.bulletContext;
        if (bulletContext4 != null) {
            sessionId = bulletContext4.getSessionId();
        }
        bulletLogger2.printCoreLog(sessionId, "onEnterBackground", "XView", LogLevel.I);
        IKitViewService iKitViewService = this.currentKitView;
        if (iKitViewService != null) {
            iKitViewService.onHide();
        }
        C0HDP.LJ.set(true);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public void onEnterForeground() {
        BulletContainerContext containerContext;
        List<IBulletLoadLifeCycle> bulletGlobalLifeCycleListenerList;
        IBulletContainer.DefaultImpls.onEnterForeground(this);
        BulletContext bulletContext = this.bulletContext;
        String sessionId = null;
        if (bulletContext != null) {
            containerContext = bulletContext.getContainerContext();
        } else {
            containerContext = null;
        }
        if (containerContext != null) {
            containerContext.LJI = ProfileManager.VERSION;
        }
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                if (it2 instanceof IBulletLifeCycleV2) {
                    ((IBulletLifeCycleV2) it2).onEnterForeground(this.uri, this.currentKitView);
                }
            }
            BulletContext bulletContext2 = this.bulletContext;
            if (bulletContext2 != null && (bulletGlobalLifeCycleListenerList = bulletContext2.getBulletGlobalLifeCycleListenerList()) != null) {
                for (IBulletLoadLifeCycle iBulletLoadLifeCycle : bulletGlobalLifeCycleListenerList) {
                    if (iBulletLoadLifeCycle instanceof IBulletLifeCycleV2) {
                        ((IBulletLifeCycleV2) iBulletLoadLifeCycle).onEnterForeground(this.uri, this.currentKitView);
                    }
                }
            }
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "oenfor3", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
        IBulletEventInterceptor iBulletEventInterceptor = this.eventInterceptor;
        if (iBulletEventInterceptor != null && iBulletEventInterceptor.shouldInterceptBackgroundEvent()) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            BulletContext bulletContext3 = this.bulletContext;
            if (bulletContext3 != null) {
                sessionId = bulletContext3.getSessionId();
            }
            bulletLogger.printCoreLog(sessionId, "onEnterForeground is intercepted", "XView", LogLevel.W);
            return;
        }
        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
        BulletContext bulletContext4 = this.bulletContext;
        if (bulletContext4 != null) {
            sessionId = bulletContext4.getSessionId();
        }
        bulletLogger2.printCoreLog(sessionId, "onEnterForeground", "XView", LogLevel.I);
        IKitViewService iKitViewService = this.currentKitView;
        if (iKitViewService != null) {
            iKitViewService.onShow();
        }
        C0HDP.LJ.set(false);
    }

    public void release() {
        String sessionId;
        String sessionId2;
        String sessionId3;
        BulletSettings bulletSettingsProvideBulletSettings;
        BulletContainerContext containerContext;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        } else {
            sessionId = null;
        }
        C1509930pHo.LIZ(sessionId).removeProvider(IBulletActivityWrapper.class);
        onBulletViewRelease();
        IKitViewService iKitViewService = this.currentKitView;
        if (iKitViewService != null) {
            iKitViewService.destroy(true);
        }
        this.currentKitView = null;
        if (IConditionCallKt.enableBulletContextRelease()) {
            BulletContext bulletContext2 = this.bulletContext;
            if (bulletContext2 != null) {
                bulletContext2.release();
            }
        } else {
            BulletContext bulletContext3 = this.bulletContext;
            if (bulletContext3 != null) {
                bulletContext3.setContext(null);
            }
        }
        View.OnLayoutChangeListener onLayoutChangeListener = this.rootViewLayoutListener;
        if (onLayoutChangeListener != null) {
            View decorView = getDecorView();
            if (decorView != null) {
                decorView.removeOnLayoutChangeListener(onLayoutChangeListener);
            }
            this.rootViewLayoutListener = null;
        }
        C1528970pmW.LIZIZ.LIZIZ(this, getBid());
        this.eventListeners = null;
        this.isReleased = true;
        BulletContext bulletContext4 = this.bulletContext;
        if (bulletContext4 != null && (containerContext = bulletContext4.getContainerContext()) != null) {
            containerContext.LJIILJJIL = true;
        }
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null && bulletSettingsProvideBulletSettings.getEnableMemLeakExperiment()) {
            removeManagerWithSessionId();
            if (this.bulletContext != null) {
                getProviderFactory().removeProvider(IBulletContainer.class);
                getProviderFactory().removeProvider(Context.class);
            }
        } else {
            if (this.bulletContext != null) {
                getProviderFactory().removeAll();
                BulletContext bulletContext5 = this.bulletContext;
                if (bulletContext5 != null) {
                    sessionId2 = bulletContext5.getSessionId();
                } else {
                    sessionId2 = null;
                }
                C1509930pHo.LIZ(sessionId2).removeAll();
            }
            removeManagerWithSessionId();
        }
        BulletContext bulletContext6 = this.bulletContext;
        if (bulletContext6 != null && (sessionId3 = bulletContext6.getSessionId()) != null) {
            SLMonitorCompat.LIZ.getClass();
            SLMonitorCompat.LJIIIIZZ(sessionId3);
        }
        this.bulletContainerLoader.d = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void removeKitView() {
        /*
            r6 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r6.hasKitView
            boolean r0 = r0.get()
            if (r0 != 0) goto L24
            com.bytedance.ies.bullet.service.base.BulletLogger r3 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "kit view has been removed: "
            r1.append(r0)
            android.net.Uri r0 = r6.uri
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "XView"
            com.bytedance.ies.bullet.service.base.api.LogLevel r0 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            r3.printLog(r2, r0, r1)
            return
        L24:
            com.bytedance.ies.bullet.service.base.BulletLogger r3 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "remove kit view: "
            r1.append(r0)
            android.net.Uri r0 = r6.uri
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4 = 0
            java.lang.String r1 = "XView"
            com.bytedance.ies.bullet.service.base.api.LogLevel r0 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            r3.printLog(r2, r0, r1)
            com.bytedance.ies.bullet.service.base.IKitViewService r1 = r6.currentKitView     // Catch: java.lang.Throwable -> L69
            if (r1 == 0) goto L48
            r0 = 1
            r1.destroy(r0)     // Catch: java.lang.Throwable -> L69
        L48:
            com.bytedance.ies.bullet.service.base.IKitViewService r0 = r6.currentKitView     // Catch: java.lang.Throwable -> L69
            if (r0 == 0) goto L67
            android.view.View r2 = r0.realView()     // Catch: java.lang.Throwable -> L69
            if (r2 == 0) goto L67
            android.view.ViewParent r1 = r2.getParent()     // Catch: java.lang.Throwable -> L69
            boolean r0 = r1 instanceof android.view.ViewGroup     // Catch: java.lang.Throwable -> L69
            if (r0 == 0) goto L67
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1     // Catch: java.lang.Throwable -> L69
            if (r1 == 0) goto L67
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r2)     // Catch: java.lang.Throwable -> L69
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L69
        L63:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L69
            goto L7c
        L67:
            r0 = r4
            goto L63
        L69:
            r5 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.bul.ui.com.bul1"
            java.lang.String r0 = "remkiv"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r0)
        L7c:
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r3 == 0) goto La0
            com.bytedance.ies.bullet.service.base.BulletLogger r2 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "remove kit view for "
            r1.append(r0)
            android.net.Uri r0 = r6.uri
            r1.append(r0)
            java.lang.String r0 = " failed."
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "XView"
            r2.printReject(r3, r1, r0)
        La0:
            r6.currentKitView = r4
            com.bytedance.ies.bullet.ui.common.loader.BulletContainerLoader r0 = r6.bulletContainerLoader
            r0.d = r4
            boolean r0 = com.bytedance.ies.bullet.service.base.IConditionCallKt.fixLynxKitViewLeak()
            if (r0 == 0) goto Lc1
            com.bytedance.ies.bullet.core.BulletContext r0 = r6.bulletContext
            if (r0 == 0) goto Lb3
            r0.setViewService(r4)
        Lb3:
            com.bytedance.ies.bullet.core.BulletContext r0 = r6.bulletContext
            if (r0 == 0) goto Lba
            r0.setBridgeRegistry(r4)
        Lba:
            com.bytedance.ies.bullet.core.BulletContext r0 = r6.bulletContext
            if (r0 == 0) goto Lc1
            r0.setBridge3Registry(r4)
        Lc1:
            java.util.concurrent.atomic.AtomicBoolean r1 = r6.hasKitView
            r0 = 0
            r1.set(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.ui.common.BulletCardView.removeKitView():void");
    }

    public final void onFetchFromPreRenderPool() {
        PoolBulletLifeCycle poolBulletLifeCycle;
        AbstractC1528910pmQ abstractC1528910pmQ;
        IBulletLifeCycle poolBulletLifeCycle2 = getPoolBulletLifeCycle();
        if ((poolBulletLifeCycle2 instanceof PoolBulletLifeCycle) && (poolBulletLifeCycle = (PoolBulletLifeCycle) poolBulletLifeCycle2) != null) {
            if (poolBulletLifeCycle.getHasCallback().get()) {
                removePoolBulletLifeCycle();
            }
            ConcurrentLinkedQueue<IBulletLifeCycle> lifeCycles = this.lifeCycleListeners;
            Intrinsics.checkNotNullParameter(lifeCycles, "lifeCycles");
            BulletLogger.INSTANCE.printLog("onFetchFromPreRenderPool", LogLevel.I, "XView");
            if (poolBulletLifeCycle.c) {
                Iterator<IBulletLifeCycle> it = lifeCycles.iterator();
                while (it.hasNext()) {
                    IBulletLifeCycle it2 = it.next();
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    if (!(it2 instanceof PoolBulletLifeCycle)) {
                        it2.onBulletViewCreate();
                    }
                }
            }
            if (poolBulletLifeCycle.d && poolBulletLifeCycle.e != null) {
                Iterator<IBulletLifeCycle> it3 = lifeCycles.iterator();
                while (it3.hasNext()) {
                    IBulletLifeCycle it4 = it3.next();
                    Intrinsics.checkNotNullExpressionValue(it4, "it");
                    if (!(it4 instanceof PoolBulletLifeCycle)) {
                        Uri uri = poolBulletLifeCycle.e;
                        Intrinsics.checkNotNull(uri);
                        it4.onLoadStart(uri, poolBulletLifeCycle.f);
                    }
                }
                poolBulletLifeCycle.f = null;
            }
            if (poolBulletLifeCycle.g && poolBulletLifeCycle.e != null && poolBulletLifeCycle.h != null) {
                Iterator<IBulletLifeCycle> it5 = lifeCycles.iterator();
                while (it5.hasNext()) {
                    IBulletLifeCycle it6 = it5.next();
                    Intrinsics.checkNotNullExpressionValue(it6, "it");
                    if (!(it6 instanceof PoolBulletLifeCycle)) {
                        Uri uri2 = poolBulletLifeCycle.e;
                        Intrinsics.checkNotNull(uri2);
                        SchemaModelUnion schemaModelUnion = poolBulletLifeCycle.h;
                        Intrinsics.checkNotNull(schemaModelUnion);
                        it6.onLoadModelSuccess(uri2, null, schemaModelUnion);
                    }
                }
                poolBulletLifeCycle.h = null;
            }
            if (poolBulletLifeCycle.i && poolBulletLifeCycle.e != null) {
                Iterator<IBulletLifeCycle> it7 = lifeCycles.iterator();
                while (it7.hasNext()) {
                    IBulletLifeCycle it8 = it7.next();
                    Intrinsics.checkNotNullExpressionValue(it8, "it");
                    if (!(it8 instanceof PoolBulletLifeCycle)) {
                        Uri uri3 = poolBulletLifeCycle.e;
                        Intrinsics.checkNotNull(uri3);
                        it8.onKitViewCreate(uri3, null);
                    }
                }
            }
            if (poolBulletLifeCycle.j) {
                Iterator<IBulletLifeCycle> it9 = lifeCycles.iterator();
                while (it9.hasNext()) {
                    IBulletLifeCycle it10 = it9.next();
                    Intrinsics.checkNotNullExpressionValue(it10, "it");
                    if (!(it10 instanceof PoolBulletLifeCycle)) {
                        it10.onOpen();
                    }
                }
            }
            if (poolBulletLifeCycle.k && poolBulletLifeCycle.e != null) {
                Iterator<IBulletLifeCycle> it11 = lifeCycles.iterator();
                while (it11.hasNext()) {
                    IBulletLifeCycle it12 = it11.next();
                    Intrinsics.checkNotNullExpressionValue(it12, "it");
                    if (!(it12 instanceof PoolBulletLifeCycle)) {
                        Uri uri4 = poolBulletLifeCycle.e;
                        Intrinsics.checkNotNull(uri4);
                        it12.onRuntimeReady(uri4, null);
                    }
                }
            }
            if (poolBulletLifeCycle.l && poolBulletLifeCycle.e != null) {
                Iterator<IBulletLifeCycle> it13 = lifeCycles.iterator();
                while (it13.hasNext()) {
                    IBulletLifeCycle it14 = it13.next();
                    Intrinsics.checkNotNullExpressionValue(it14, "it");
                    if (!(it14 instanceof PoolBulletLifeCycle)) {
                        Uri uri5 = poolBulletLifeCycle.e;
                        Intrinsics.checkNotNull(uri5);
                        it14.onLoadUriSuccess(uri5, null);
                    }
                }
            }
            if (poolBulletLifeCycle.f7569m && poolBulletLifeCycle.e != null && poolBulletLifeCycle.n != null) {
                Iterator<IBulletLifeCycle> it15 = lifeCycles.iterator();
                while (it15.hasNext()) {
                    IBulletLifeCycle it16 = it15.next();
                    Intrinsics.checkNotNullExpressionValue(it16, "it");
                    if (!(it16 instanceof PoolBulletLifeCycle)) {
                        Uri uri6 = poolBulletLifeCycle.e;
                        Intrinsics.checkNotNull(uri6);
                        Throwable th = poolBulletLifeCycle.n;
                        Intrinsics.checkNotNull(th);
                        it16.onLoadFail(uri6, th);
                    }
                }
            }
            if (poolBulletLifeCycle.o && poolBulletLifeCycle.e != null && poolBulletLifeCycle.p != null) {
                Iterator<IBulletLifeCycle> it17 = lifeCycles.iterator();
                while (it17.hasNext()) {
                    IBulletLifeCycle it18 = it17.next();
                    Intrinsics.checkNotNullExpressionValue(it18, "it");
                    if (!(it18 instanceof PoolBulletLifeCycle)) {
                        Uri uri7 = poolBulletLifeCycle.e;
                        Intrinsics.checkNotNull(uri7);
                        Throwable th2 = poolBulletLifeCycle.p;
                        Intrinsics.checkNotNull(th2);
                        it18.onLoadFail(uri7, th2);
                    }
                }
            }
            poolBulletLifeCycle.e = null;
            ILynxClientDelegate lynxClient = poolBulletLifeCycle.getLynxClient();
            if (lynxClient != null && (lynxClient instanceof AbstractC1528910pmQ) && (abstractC1528910pmQ = (AbstractC1528910pmQ) lynxClient) != null) {
                abstractC1528910pmQ.LIZ(lifeCycles);
            }
        }
    }

    public final void setAutoReleasableWhenDetached(boolean z) {
        this.isAutoReleasableWhenDetached = z;
    }

    public final void setEventInterceptor(IBulletEventInterceptor iBulletEventInterceptor) {
        this.eventInterceptor = iBulletEventInterceptor;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.lynxClient = iLynxClientDelegate;
    }

    public final void setUri(Uri uri) {
        this.uri = uri;
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
    public <T> T getDependency(Class<T> cls) {
        return (T) IServiceToken.DefaultImpls.getDependency(this, cls);
    }

    @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
    public <T extends IBulletService> T getService(Class<T> cls) {
        return (T) IServiceToken.DefaultImpls.getService(this, cls);
    }

    public final void removeLifeCycleListener(IBulletLifeCycle iBulletLifeCycle) {
        this.lifeCycleListeners.remove(iBulletLifeCycle);
    }

    public final void setMCurrentScene(Scenes scenes) {
        Intrinsics.checkNotNullParameter(scenes, "<set-?>");
        this.mCurrentScene = scenes;
    }

    @Deprecated(message = "unused, to be deleted")
    public final void setSessionId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            bulletContext.setSessionId(id);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BulletCardView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void addEventListener(InterfaceC1529060pmf listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.eventListeners == null) {
            this.eventListeners = new ArrayList();
        }
        List<InterfaceC1529060pmf> list = this.eventListeners;
        if (list != null) {
            list.add(listener);
        }
    }

    public final void addLifeCycleListener(IBulletLifeCycle iBulletLifeCycle) {
        if (iBulletLifeCycle != null && !this.lifeCycleListeners.contains(iBulletLifeCycle) && !Intrinsics.areEqual(this, iBulletLifeCycle)) {
            this.lifeCycleListeners.add(iBulletLifeCycle);
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public <T extends IBulletService> T getBulletService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) ServiceCenter.Companion.instance().get(getBid(), clazz);
    }

    private final void bulletLifeCycleRun(Function1<? super IBulletLifeCycle, Unit> function1) {
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                function1.invoke(it2);
            }
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "bullifcyru", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
    }

    public View _$_findCachedViewByID(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public void bind(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.isReleased = false;
        this.mBid = bid;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            bulletContext.setBid(bid);
        }
        BulletContainerLoader bulletContainerLoader = this.bulletContainerLoader;
        bulletContainerLoader.getClass();
        bulletContainerLoader.c = bid;
        DebugConfig.INSTANCE.getClass();
        this.debugInfo = DebugConfig.LIZ(bid);
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public <T extends ISchemaModel> T extraSchemaModelOfType(Class<T> type) {
        BulletSchemeContext schemeContext;
        List<ISchemaModel> list;
        Object next;
        Intrinsics.checkNotNullParameter(type, "type");
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null && (schemeContext = bulletContext.getSchemeContext()) != null && (list = schemeContext.LIZJ) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (type.isAssignableFrom(next.getClass())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            T t2 = (T) next;
            if (t2 != null) {
                return t2;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public void onEvent(IEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IKitViewService iKitViewService = this.currentKitView;
        if (iKitViewService != null) {
            iKitViewService.sendEvent(event.getName(), event.getParams());
        }
        List<InterfaceC1529060pmf> list = this.eventListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1529060pmf) it.next()).LIZ();
            }
        }
    }

    public void setActivityWrapper(IBulletActivityWrapper iBulletActivityWrapper) {
        String sessionId;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        } else {
            sessionId = null;
        }
        C1509930pHo.LIZ(sessionId).registerHolder(IBulletActivityWrapper.class, iBulletActivityWrapper);
        if (iBulletActivityWrapper != null) {
            iBulletActivityWrapper.LJ(this.bulletActivityDelegate);
            iBulletActivityWrapper.LJI(this.bulletActivityDelegate);
        }
        this.activityWrapper = iBulletActivityWrapper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bulletLoadLifeCycleRun(Function1<? super IBulletLoadLifeCycle, Unit> function1) {
        List<IBulletLoadLifeCycle> bulletGlobalLifeCycleListenerList;
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                function1.invoke(it2);
            }
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null && (bulletGlobalLifeCycleListenerList = bulletContext.getBulletGlobalLifeCycleListenerList()) != null) {
                Iterator<T> it3 = bulletGlobalLifeCycleListenerList.iterator();
                while (it3.hasNext()) {
                    function1.invoke(it3.next());
                }
            }
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "bullolifcyru", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
    }

    private final boolean isBreakPointChange(Map<String, Object> map) {
        Object obj;
        Map map2;
        Integer num;
        Integer num2 = null;
        if (map != null) {
            obj = map.get("aweBreakPoint");
        } else {
            obj = null;
        }
        if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
            Object obj2 = map2.get("horizontal");
            if (obj2 instanceof Integer) {
                num = (Integer) obj2;
            } else {
                num = null;
            }
            Object obj3 = map2.get("vertical");
            if (obj3 instanceof Integer) {
                num2 = (Integer) obj3;
            }
            if (num != null && num2 != null) {
                if (!Intrinsics.areEqual(num, this.curHorizontalBreakPoint) || !Intrinsics.areEqual(num2, this.curVerticalBreakPoint)) {
                    this.curHorizontalBreakPoint = num;
                    this.curVerticalBreakPoint = num2;
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void dealWithAction(KitActionType kitActionType) {
        InterfaceC1506120pBf bridgeRegistry;
        List<MiddlewareEvent> list = this.middlewareEvents;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((MiddlewareEvent) obj).LIZ, kitActionType.getActionType())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MiddlewareEvent middlewareEvent = (MiddlewareEvent) it.next();
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null) {
                bridgeRegistry = bulletContext.getBridgeRegistry();
            } else {
                bridgeRegistry = null;
            }
            middlewareEvent.onEvent(bridgeRegistry);
        }
        this.middlewareEvents.clear();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        BulletContext bulletContext;
        SchemaModelUnion schemaModelUnion;
        ISchemaData iSchemaData;
        SchemaModelUnion schemaModelUnion2;
        super.onConfigurationChanged(configuration);
        if (configuration == null) {
            return;
        }
        if (getActivityWrapper() == null && (bulletContext = this.bulletContext) != null && (schemaModelUnion = bulletContext.getSchemaModelUnion()) != null && C1534950pwA.LIZLLL(schemaModelUnion, this.mCurrentScene, false)) {
            BulletContext bulletContext2 = this.bulletContext;
            if (bulletContext2 != null && (schemaModelUnion2 = bulletContext2.getSchemaModelUnion()) != null) {
                iSchemaData = schemaModelUnion2.LIZ;
            } else {
                iSchemaData = null;
            }
            if (C1534950pwA.LJ(iSchemaData, this.mCurrentScene)) {
                padAdaptation$default(this, this.currentKitView, configuration, false, 4, null);
            }
        }
        if (!this.changeOrientationEventToLayoutChange) {
            sendOrientationEvent$default(this, configuration.orientation, null, 2, null);
        }
        sendWindowSizeEvent();
        BulletContext bulletContext3 = this.bulletContext;
        if (bulletContext3 != null && bulletContext3.getIgnoreOrientationChanged()) {
            return;
        }
        updateLynxScreenMetrics();
    }

    private final void observerRootViewLayoutChanged(Uri uri) {
        int width;
        int height;
        Context context;
        Configuration configuration;
        Scenes scenes = this.mCurrentScene;
        if ((scenes != Scenes.PopupFragment && scenes != Scenes.AbsActivity) || getDecorView() == null) {
            return;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        View decorView = getDecorView();
        int i = 0;
        if (decorView != null) {
            width = decorView.getWidth();
        } else {
            width = 0;
        }
        intRef.element = width;
        final Ref.IntRef intRef2 = new Ref.IntRef();
        View decorView2 = getDecorView();
        if (decorView2 != null) {
            height = decorView2.getHeight();
        } else {
            height = 0;
        }
        intRef2.element = height;
        this.changeOrientationEventToLayoutChange = IConditionCallKt.enableOrientationOnLayoutChange(uri);
        if (AnnieXRuntime.LIZIZ().LJ()) {
            this.foldStatus = AnnieXRuntime.LIZIZ().LIZJ();
        }
        BulletDeviceUtils bulletDeviceUtils = BulletDeviceUtils.INSTANCE;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            context = bulletContext.getContext();
        } else {
            context = null;
        }
        Resources resources = getContext().getResources();
        if (resources != null && (configuration = resources.getConfiguration()) != null) {
            i = configuration.orientation;
        }
        bulletDeviceUtils.getClass();
        this.screenProps = BulletDeviceUtils.LJI(i, context);
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener(this) { // from class: X.0pma
            public final /* synthetic */ BulletCardView c;

            {
                this.c = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                int i10;
                int i11 = i4 - i2;
                if (i11 > 0 && (i10 = i5 - i3) > 0) {
                    Ref.IntRef intRef3 = intRef;
                    if (intRef3.element == i11 && intRef2.element == i10) {
                        return;
                    }
                    intRef3.element = i11;
                    intRef2.element = i10;
                    this.c.onRootViewLayoutChanged(i2, i3, i4, i5, i6, i7, i8, i9);
                }
            }
        };
        this.rootViewLayoutListener = onLayoutChangeListener;
        View decorView3 = getDecorView();
        if (decorView3 != null) {
            decorView3.addOnLayoutChangeListener(onLayoutChangeListener);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BulletCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void onFoldStatusChanged(String str, final Map<String, Object> map) {
        this.foldStatus = str;
        if (map != null) {
            onEvent(new IEvent(map) { // from class: X.0pmZ
                public final Object LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "screenFoldStateChange";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    this.LIZ = new JSONObject(map);
                }
            });
        }
    }

    public static boolean com_bytedance_ies_bullet_ui_common_BulletCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BulletCardView bulletCardView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(bulletCardView.com_bytedance_ies_bullet_ui_common_BulletCardView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, bulletCardView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "com_bytedance_ies_bullet_ui_common_BulletCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void sendOrientationEvent(int i, final Map<String, ? extends Object> map) {
        final Orientation orientation;
        Orientation[] orientationArrValues = Orientation.values();
        int length = orientationArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                orientation = orientationArrValues[i2];
                if (orientation.ordinal() == i) {
                    break;
                } else {
                    i2++;
                }
            } else {
                orientation = Orientation.UNKNOWN;
                break;
            }
        }
        if (orientation != this.lastOrientation) {
            onEvent(new IEvent(map, orientation, this) { // from class: X.0pkm
                public final Object LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "screenOrientationChange";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    JSONObject jSONObject;
                    Integer numValueOf;
                    if (map != null) {
                        jSONObject = new JSONObject(map);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    String strName = orientation.name();
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = strName.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    jSONObject.put("screenOrientation", lowerCase);
                    ViewUtil viewUtil = ViewUtil.INSTANCE;
                    Context context = this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    if (viewUtil.getScreenInfo(context) != null) {
                        int iPx2dip = UIUtils.px2dip(this.getContext(), r3.getHeight());
                        int iPx2dip2 = UIUtils.px2dip(this.getContext(), r3.LIZ);
                        if (orientation == Orientation.LANDSCAPE) {
                            jSONObject.put("screenHeight", Math.min(iPx2dip2, iPx2dip));
                            jSONObject.put("screenWidth", Math.max(iPx2dip2, iPx2dip));
                        } else {
                            jSONObject.put("screenHeight", Math.max(iPx2dip2, iPx2dip));
                            jSONObject.put("screenWidth", Math.min(iPx2dip2, iPx2dip));
                        }
                        Integer numValueOf2 = null;
                        if (this.padAdapterHeight != null) {
                            numValueOf = Integer.valueOf(UIUtils.px2dip(this.getContext(), r0.intValue()));
                        } else {
                            numValueOf = null;
                        }
                        jSONObject.put("kitViewHeight", numValueOf);
                        if (this.padAdapterWidth != null) {
                            numValueOf2 = Integer.valueOf(UIUtils.px2dip(this.getContext(), r0.intValue()));
                        }
                        jSONObject.put("kitViewWidth", numValueOf2);
                    }
                    this.LIZ = jSONObject;
                }
            });
            this.lastOrientation = orientation;
        }
    }

    public void onFallback(Uri uri, Throwable e) {
        List<IBulletLoadLifeCycle> bulletGlobalLifeCycleListenerList;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                it2.onFallback(uri, e);
            }
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null && (bulletGlobalLifeCycleListenerList = bulletContext.getBulletGlobalLifeCycleListenerList()) != null) {
                Iterator<T> it3 = bulletGlobalLifeCycleListenerList.iterator();
                while (it3.hasNext()) {
                    ((IBulletLoadLifeCycle) it3.next()).onFallback(uri, e);
                }
            }
        } catch (YieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ui.com.bul1", "ofal", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
    }

    public void onLoadFail(Uri uri, Throwable e) {
        List<IBulletLoadLifeCycle> bulletGlobalLifeCycleListenerList;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                it2.onLoadFail(uri, e);
            }
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null && (bulletGlobalLifeCycleListenerList = bulletContext.getBulletGlobalLifeCycleListenerList()) != null) {
                Iterator<T> it3 = bulletGlobalLifeCycleListenerList.iterator();
                while (it3.hasNext()) {
                    ((IBulletLoadLifeCycle) it3.next()).onLoadFail(uri, e);
                }
            }
        } catch (YieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ui.com.bul1", "olofa", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
        this.loadStatus.getAndSet(LoadStatus.FAIL.ordinal());
        removeScreenCaptureListener();
        BulletLifeCycleManager.INSTANCE.getClass();
        CopyOnWriteArrayList<OnGlobalLifeCycleListener> copyOnWriteArrayList = BulletLifeCycleManager.LIZ;
        if (copyOnWriteArrayList.size() > 0) {
            Iterator<OnGlobalLifeCycleListener> it4 = copyOnWriteArrayList.iterator();
            while (it4.hasNext()) {
                it4.next().onLoadUriFail(uri, this);
            }
        }
    }

    public void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Uri originUrl;
        String sessionId;
        ISchemaData schemaData;
        Intrinsics.checkNotNullParameter(uri, "uri");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null) {
            originUrl = schemaData.getOriginUrl();
        } else {
            originUrl = null;
        }
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", String.valueOf(originUrl)));
        LoggerContext loggerContext = new LoggerContext();
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 == null || (sessionId = bulletContext2.getSessionId()) == null) {
            sessionId = "";
        }
        loggerContext.pushStage("session_id", sessionId);
        hybridLogger.i("XView", "tridentMsg onLoadStart", mapMapOf, loggerContext);
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                Uri uri2 = this.uri;
                Intrinsics.checkNotNull(uri2);
                it2.onLoadStart(uri2, this);
            }
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "olost", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
    }

    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws Resources.NotFoundException {
        List<IBulletLoadLifeCycle> bulletGlobalLifeCycleListenerList;
        Intrinsics.checkNotNullParameter(uri, "uri");
        sendWindowSizeEvent();
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                it2.onLoadUriSuccess(uri, iKitViewService);
            }
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null && (bulletGlobalLifeCycleListenerList = bulletContext.getBulletGlobalLifeCycleListenerList()) != null) {
                Iterator<T> it3 = bulletGlobalLifeCycleListenerList.iterator();
                while (it3.hasNext()) {
                    ((IBulletLoadLifeCycle) it3.next()).onLoadUriSuccess(uri, iKitViewService);
                }
            }
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "olourisu", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
        this.loadStatus.getAndSet(LoadStatus.SUCCESS.ordinal());
        addTagView();
        BulletLifeCycleManager.INSTANCE.getClass();
        CopyOnWriteArrayList<OnGlobalLifeCycleListener> copyOnWriteArrayList = BulletLifeCycleManager.LIZ;
        if (copyOnWriteArrayList.size() > 0) {
            Iterator<OnGlobalLifeCycleListener> it4 = copyOnWriteArrayList.iterator();
            while (it4.hasNext()) {
                it4.next().onLoadUriSuccess(uri, this);
            }
        }
    }

    public void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        String sessionId;
        List<IBulletLoadLifeCycle> bulletGlobalLifeCycleListenerList;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                it2.onRuntimeReady(uri, iKitViewService);
            }
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null && (bulletGlobalLifeCycleListenerList = bulletContext.getBulletGlobalLifeCycleListenerList()) != null) {
                Iterator<T> it3 = bulletGlobalLifeCycleListenerList.iterator();
                while (it3.hasNext()) {
                    ((IBulletLoadLifeCycle) it3.next()).onRuntimeReady(uri, iKitViewService);
                }
            }
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "orunrea2", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
        this.isJsRuntimeReady.getAndSet(true);
        if (this.isResuming.get()) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            LogLevel logLevel = LogLevel.I;
            BulletContext bulletContext2 = getBulletContext();
            if (bulletContext2 != null) {
                sessionId = bulletContext2.getSessionId();
            } else {
                sessionId = null;
            }
            bulletLogger.printTridentLog("BulletCardView.onRuntimeReady: call onEnterForeground", null, logLevel, "XPopup", sessionId, "", "");
            onEnterForeground();
        }
    }

    public final void sendEvents(Map<String, Object> map, int i) {
        IKitViewService iKitViewService;
        if (!Intrinsics.areEqual(map, this.screenProps)) {
            this.screenProps = map;
            if (map != null && (iKitViewService = this.currentKitView) != null) {
                iKitViewService.updateGlobalProps(map);
            }
            if (this.changeOrientationEventToLayoutChange) {
                sendOrientationEvent(i, map);
            }
            if (AnnieXRuntime.LIZIZ().LJ()) {
                String strLIZJ = AnnieXRuntime.LIZIZ().LIZJ();
                if (!Intrinsics.areEqual(strLIZJ, this.foldStatus) && strLIZJ.length() > 0) {
                    onFoldStatusChanged(strLIZJ, map);
                }
            }
            DeviceDepend deviceDependLIZIZ = AnnieXRuntime.LIZIZ();
            deviceDependLIZIZ.getClass();
            if ((deviceDependLIZIZ instanceof C10MN) && isBreakPointChange(map)) {
                AnnieXRuntime.LIZIZ().LJI(null, this, map);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public void reload(ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle) {
        String sessionId;
        C1526220pi5 lynxContext;
        LynxInitDataWrapper lynxInitDataWrapper;
        String sessionId2;
        BulletSettings bulletSettingsProvideBulletSettings;
        if (this.uri != null && iBulletLifeCycle != null) {
            ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
            if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
                bulletSettingsProvideBulletSettings.setReloadWithReset(false);
                if (contextProviderFactory != null) {
                    contextProviderFactory.registerHolder(BulletSettings.class, bulletSettingsProvideBulletSettings);
                }
            }
            addLifeCycleListener(iBulletLifeCycle);
            try {
                Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    IBulletLifeCycle it2 = it.next();
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    Uri uri = this.uri;
                    Intrinsics.checkNotNull(uri);
                    it2.onLoadStart(uri, this);
                }
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "rel2", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
            if (contextProviderFactory != null) {
                BulletContext bulletContext = this.bulletContext;
                if (bulletContext != null) {
                    sessionId2 = bulletContext.getSessionId();
                } else {
                    sessionId2 = null;
                }
                C1509930pHo.LIZ(sessionId2).merge(contextProviderFactory);
            }
            BulletContextManager companion = BulletContextManager.Companion.getInstance();
            BulletContext bulletContext2 = this.bulletContext;
            Intrinsics.checkNotNull(bulletContext2);
            BulletContext context = companion.getContext(bulletContext2.getSessionId());
            if (context != null && !Intrinsics.areEqual(context, this.bulletContext)) {
                this.bulletContext = context;
            }
            BulletContext bulletContext3 = this.bulletContext;
            if (bulletContext3 != null && (lynxContext = bulletContext3.getLynxContext()) != null) {
                if (contextProviderFactory != null) {
                    lynxInitDataWrapper = (LynxInitDataWrapper) contextProviderFactory.provideInstance(LynxInitDataWrapper.class);
                } else {
                    lynxInitDataWrapper = null;
                }
                lynxContext.LIZIZ = lynxInitDataWrapper;
            }
            IKitViewService iKitViewService = this.currentKitView;
            Intrinsics.checkNotNull(iKitViewService);
            iKitViewService.reload();
            BulletContext bulletContext4 = this.bulletContext;
            if (bulletContext4 != null && (sessionId = bulletContext4.getSessionId()) != null) {
                SLMonitorCompat.LJIIJJI(SLMonitorCompat.LIZ, sessionId, null, null, 6);
            }
        }
    }

    public final void reloadWithReset(ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle) {
        C1526220pi5 lynxContext;
        BulletSettings bulletSettingsProvideBulletSettings;
        BulletSettings bulletSettingsProvideBulletSettings2;
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reload with reset ");
        sb.append(this.uri);
        String sessionId = null;
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XView");
        ServiceCenter.Companion companion = ServiceCenter.Companion;
        ISettingService iSettingService = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings2 = iSettingService.provideBulletSettings()) != null) {
            bulletSettingsProvideBulletSettings2.setReloadWithReset(false);
            if (contextProviderFactory != null) {
                contextProviderFactory.registerHolder(BulletSettings.class, bulletSettingsProvideBulletSettings2);
            }
        }
        addLifeCycleListener(iBulletLifeCycle);
        ISettingService iSettingService2 = (ISettingService) companion.instance().get(ISettingService.class);
        if (iSettingService2 != null && (bulletSettingsProvideBulletSettings = iSettingService2.provideBulletSettings()) != null) {
            bulletSettingsProvideBulletSettings.setReloadWithReset(true);
            if (contextProviderFactory != null) {
                contextProviderFactory.registerHolder(BulletSettings.class, bulletSettingsProvideBulletSettings);
            }
        }
        LynxInitDataWrapper lynxInitDataWrapper = null;
        if (contextProviderFactory != null) {
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null) {
                sessionId = bulletContext.getSessionId();
            }
            C1509930pHo.LIZ(sessionId).merge(contextProviderFactory);
        }
        BulletContextManager companion2 = BulletContextManager.Companion.getInstance();
        BulletContext bulletContext2 = this.bulletContext;
        Intrinsics.checkNotNull(bulletContext2);
        BulletContext context = companion2.getContext(bulletContext2.getSessionId());
        if (context != null && !Intrinsics.areEqual(context, this.bulletContext)) {
            this.bulletContext = context;
        }
        BulletContext bulletContext3 = this.bulletContext;
        if (bulletContext3 != null && (lynxContext = bulletContext3.getLynxContext()) != null) {
            if (contextProviderFactory != null) {
                lynxInitDataWrapper = (LynxInitDataWrapper) contextProviderFactory.provideInstance(LynxInitDataWrapper.class);
            }
            lynxContext.LIZIZ = lynxInitDataWrapper;
        }
        IKitViewService iKitViewService = this.currentKitView;
        if (iKitViewService instanceof ILynxKitViewService) {
            Intrinsics.checkNotNull(iKitViewService, "null cannot be cast to non-null type com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService");
            ((ILynxKitViewService) iKitViewService).resetData();
        }
    }

    public void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        String sessionId;
        KitType kitType;
        List<IBulletLoadLifeCycle> bulletGlobalLifeCycleListenerList;
        SchemaModelUnion schemaModelUnion;
        Integer value;
        ContextProviderFactory contextProviderFactory;
        C840940Ws5 c840940Ws5;
        Intrinsics.checkNotNullParameter(uri, "uri");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        } else {
            sessionId = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("kitView create kitType: ");
        if (iKitViewService != null) {
            kitType = iKitViewService.getKitType();
        } else {
            kitType = null;
        }
        sb.append(kitType);
        bulletLogger.printCoreLog(sessionId, StringBuilderCache.release(sb), "XView", LogLevel.I);
        this.currentKitView = iKitViewService;
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null) {
            bulletContext2.setViewService(iKitViewService);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) _$_findCachedViewByID(R.id.b_p_res_0x7f0a12b7));
        if (IConditionCallKt.enableThirdPartyWebUi(this.bulletContext) && (contextProviderFactory = this.localContextProviderFactory) != null && (c840940Ws5 = (C840940Ws5) contextProviderFactory.provideInstance(C840940Ws5.class)) != null) {
            ViewGroup frameLayout = (ViewGroup) _$_findCachedViewByID(R.id.b_p_res_0x7f0a12b7);
            Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
            c840940Ws5.setVisibility(4);
            c840940Ws5.setGravity(17);
            c840940Ws5.setTextSize(1, 15.0f);
            c840940Ws5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c840940Ws5.getResources(), R.color.__res_0x7f060387));
            c840940Ws5.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c840940Ws5.getResources(), R.color.__res_0x7f060386));
            frameLayout.addView(c840940Ws5, new FrameLayout.LayoutParams(-1, c840940Ws5.a));
        }
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewByID(R.id.b_p_res_0x7f0a12b7);
        Intrinsics.checkNotNull(iKitViewService);
        viewGroup.addView(iKitViewService.realView());
        Configuration configuration = getContext().getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, "context.resources.configuration");
        padAdaptation(iKitViewService, configuration, true);
        BulletContext bulletContext3 = this.bulletContext;
        if (bulletContext3 != null && (schemaModelUnion = bulletContext3.getSchemaModelUnion()) != null && (value = new UIColorParam(schemaModelUnion.LIZ, "content_bg_color", null).getValue()) != null) {
            int iIntValue = value.intValue();
            View viewRealView = iKitViewService.realView();
            if (viewRealView != null) {
                viewRealView.setBackgroundColor(iIntValue);
            }
        }
        this.hasKitView.set(true);
        observerRootViewLayoutChanged(uri);
        observerKitViewLayoutChanged();
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                it2.onKitViewCreate(uri, iKitViewService);
            }
            BulletContext bulletContext4 = this.bulletContext;
            if (bulletContext4 != null && (bulletGlobalLifeCycleListenerList = bulletContext4.getBulletGlobalLifeCycleListenerList()) != null) {
                Iterator<T> it3 = bulletGlobalLifeCycleListenerList.iterator();
                while (it3.hasNext()) {
                    ((IBulletLoadLifeCycle) it3.next()).onKitViewCreate(uri, iKitViewService);
                }
            }
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "okivc", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public void loadUri(Uri uri, Bundle bundle, IBulletLifeCycle iBulletLifeCycle) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        loadUri(uri, bundle, null, iBulletLifeCycle);
    }

    public final void renderSSRHydrate(byte[] templateArray, String baseUrl, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(templateArray, "templateArray");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(data, "data");
        IKitViewService iKitViewService = this.currentKitView;
        if (iKitViewService != null) {
            iKitViewService.renderSSRHydrate(templateArray, baseUrl, data);
        }
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public <T extends ISchemaModel> SchemaModelUnion getSchemaModelUnionBeforeLoad(Uri uri, Bundle bundle, Class<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (uri != null) {
            if (bundle != null) {
                SchemaConfig schemaConfig = new SchemaConfig();
                schemaConfig.addInterceptor(new BundleInterceptor(bundle));
                SchemaService.Companion.getInstance().bindConfig(uri, schemaConfig);
            }
            return new SchemaModelUnion(SchemaService.Companion.getInstance().generateSchemaData(this.mBid, uri));
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.core.container.IBulletContainer
    public void addEventObserver(String actionType, List<String> name, List<? extends JSONObject> params) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        this.middlewareEvents.clear();
        Iterator<T> it = name.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            this.middlewareEvents.add(new MiddlewareEvent(actionType, name.get(i), params.get(i), this.bulletContext));
            i = i2;
        }
    }

    public void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        List<IBulletLoadLifeCycle> bulletGlobalLifeCycleListenerList;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                it2.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
            }
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null && (bulletGlobalLifeCycleListenerList = bulletContext.getBulletGlobalLifeCycleListenerList()) != null) {
                Iterator<T> it3 = bulletGlobalLifeCycleListenerList.iterator();
                while (it3.hasNext()) {
                    ((IBulletLoadLifeCycle) it3.next()).onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
                }
            }
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "olomodsu", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.0pmV] */
    public BulletCardView(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this._$_findViewCache = new LinkedHashMap();
        if (!initializeDefaultBid) {
            try {
                BulletSdk.INSTANCE.ensureDefaultBidReady(context);
                initializeDefaultBid = true;
                BulletLogger.INSTANCE.printLog("BulletCardView call BulletSdk.ensureDefaultBidReady success", LogLevel.I, "XView");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ui.com.bul1", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BulletCardView call BulletSdk.ensureDefaultBidReady failed, message = ");
                sb.append(th.getMessage());
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XView");
            }
        }
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(Context.class, context);
        this.providerFactory = contextProviderFactory;
        this.createViewTime = System.currentTimeMillis();
        this.mCurrentScene = Scenes.Card;
        this.mBid = "default_bid";
        this.middlewareEvents = new ArrayList();
        this.lastOrientation = Orientation.UNKNOWN;
        this.ON_USER_CAPTURE_SCREEN = "onUserCaptureScreen";
        this.lynxClient = new ILynxClientDelegate() { // from class: X.0pmN
            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onDataUpdated(IKitViewService iKitViewService) {
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.onDataUpdated(iKitViewService);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstScreen(IKitViewService iKitViewService) {
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.onFirstScreen(iKitViewService);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadSuccess(IKitViewService iKitViewService) {
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.onLoadSuccess(iKitViewService);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageUpdate(IKitViewService iKitViewService) {
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.onPageUpdate(iKitViewService);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onRuntimeReady(IKitViewService iKitViewService) {
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.onRuntimeReady(iKitViewService);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onScrollStart(ScrollInfo scrollInfo) {
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.onScrollStart(scrollInfo);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onScrollStop(ScrollInfo scrollInfo) {
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.onScrollStop(scrollInfo);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onTimingSetup(Map<String, Object> map) {
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.onTimingSetup(map);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final String shouldRedirectImageUrl(String str) {
                String strShouldRedirectImageUrl;
                ILynxClientDelegate lynxClient;
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (true) {
                    strShouldRedirectImageUrl = null;
                    if (!it.hasNext() || ((lynxClient = it.next().getLynxClient()) != null && (strShouldRedirectImageUrl = lynxClient.shouldRedirectImageUrl(str)) != null)) {
                        break;
                    }
                }
                return strShouldRedirectImageUrl;
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadFailed(IKitViewService iKitViewService, String str) {
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.onLoadFailed(iKitViewService, str);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageStart(IKitViewService iKitViewService, String str) {
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.onPageStart(iKitViewService, str);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.onReceivedError(iKitViewService, lynxError);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onUpdatePerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.onUpdatePerfReady(iKitViewService, jSONObject);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstLoadPerfReady(IKitViewService iKitViewService, final JSONObject jSONObject) {
                this.a.onEvent(new IEvent(jSONObject) { // from class: X.0pmR
                    public final Object LIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return PerformerBox.TYPE;
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZ;
                    }

                    {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("perfBaseTimeStamp", String.valueOf(System.currentTimeMillis()));
                        jSONObject2.put(PerformerBox.TYPE, jSONObject);
                        this.LIZ = jSONObject2;
                    }
                });
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.onFirstLoadPerfReady(iKitViewService, jSONObject);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, String str) {
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.onReceivedError(iKitViewService, str);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.onTimingUpdate(map, map2, str);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void loadImage(IKitViewService iKitViewService, Context context2, String str, String str2, float f, float f2, Transformer transformer, Function2<Object, ? super Throwable, Unit> handler) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(handler, "handler");
                Iterator<IBulletLifeCycle> it = this.a.lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    ILynxClientDelegate lynxClient = it.next().getLynxClient();
                    if (lynxClient != null) {
                        lynxClient.loadImage(iKitViewService, context2, str, str2, f, f2, transformer, handler);
                    }
                }
            }
        };
        this.hasKitView = new AtomicBoolean(false);
        this.isRootViewFirstLayout = true;
        this.foldStatus = "";
        this.decorView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(context, 4));
        try {
            addView(new FrameLayout(context) { // from class: X.03vf
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, null, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
                    FrameLayout frameLayout = new FrameLayout(getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
                    frameLayout.setId(R.id.b_p_res_0x7f0a12b7);
                    SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.ies.bullet.container.view.BulletBaseContainer.initView()");
                    addView(frameLayout);
                }

                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.bul.con.v.BulletBaseContainer", "com_bytedance_ies_bullet_container_view_BulletBaseContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.bul.ui.com.bul1", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        this.loadStatus = new AtomicInteger(LoadStatus.INIT.ordinal());
        this.isResuming = new AtomicBoolean(false);
        this.isJsRuntimeReady = new AtomicBoolean(false);
        this.serviceContext$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS862S0100000_31(context, 208));
        this.lifeCycleListeners = new ConcurrentLinkedQueue<>();
        this.bulletContainerLoader = new BulletContainerLoader(getServiceContext(), this.mBid);
        this.bulletActivityDelegate = new BaseBulletActivityDelegate() { // from class: X.0pmV
            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public final void onPause(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.a.isResuming.getAndSet(false);
                if (this.a.isJsRuntimeReady.compareAndSet(true, true)) {
                    this.a.onEnterBackground();
                }
            }

            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public final boolean shouldInterceptBackPressedEvent(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                IKitViewService iKitViewService = this.a.currentKitView;
                if (iKitViewService != null) {
                    return iKitViewService.onBackPressed();
                }
                return false;
            }

            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public final void onDestroy(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.a.dealWithAction(KitActionType.Closed);
                IKitViewService iKitViewService = this.a.currentKitView;
                if (iKitViewService != null) {
                    iKitViewService.destroy(true);
                }
                BulletCardView bulletCardView = this.a;
                String sessionId = null;
                bulletCardView.currentKitView = null;
                bulletCardView.bulletContainerLoader.d = null;
                BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                BulletContext bulletContext = bulletCardView.bulletContext;
                if (bulletContext != null) {
                    sessionId = bulletContext.getSessionId();
                }
                bulletLogger2.printCoreLog(sessionId, "onDestroy", "XView", LogLevel.I);
            }

            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public final void onResume(Activity activity) {
                String sessionId;
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.a.isResuming.getAndSet(true);
                if (this.a.isJsRuntimeReady.compareAndSet(true, true)) {
                    BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                    LogLevel logLevel = LogLevel.I;
                    BulletContext bulletContext = this.a.getBulletContext();
                    if (bulletContext != null) {
                        sessionId = bulletContext.getSessionId();
                    } else {
                        sessionId = null;
                    }
                    bulletLogger2.printTridentLog("BulletCardView.bulletActivityDelegate.onResume: call onEnterForeground", null, logLevel, "XPopup", sessionId, "", "");
                    this.a.onEnterForeground();
                }
            }

            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public final void onConfigurationChanged(Activity activity, Configuration configuration) {
                BulletContext bulletContext;
                SchemaModelUnion schemaModelUnion;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (configuration != null && (bulletContext = this.a.bulletContext) != null && (schemaModelUnion = bulletContext.getSchemaModelUnion()) != null && C1534950pwA.LIZLLL(schemaModelUnion, this.a.getMCurrentScene(), false)) {
                    BulletCardView bulletCardView = this.a;
                    BulletCardView.padAdaptation$default(bulletCardView, bulletCardView.currentKitView, configuration, false, 4, null);
                }
                super.onConfigurationChanged(activity, configuration);
                throw null;
            }
        };
    }

    private final void loadUriInner(Uri uri, Bundle bundle, ContextProviderFactory contextProviderFactory) {
        String sessionId;
        AbsBulletMonitorCallback monitorCallback;
        markScene();
        onLoadStart(uri, this);
        if (contextProviderFactory == null) {
            contextProviderFactory = new ContextProviderFactory();
        }
        contextProviderFactory.merge(getProviderFactory());
        contextProviderFactory.registerWeakHolder(BulletContext.class, this.bulletContext);
        this.localContextProviderFactory = contextProviderFactory;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            sessionId = bulletContext.getSessionId();
        } else {
            sessionId = null;
        }
        C1509930pHo.LIZIZ(this.localContextProviderFactory, sessionId);
        getServiceContext().putDependency(BulletContext.class, this.bulletContext);
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 != null) {
            bulletContext2.setContext(getContext());
            bulletContext2.setLoadUri(uri);
            bulletContext2.getSchemeContext().LIZ = bundle;
            bulletContext2.setBulletLoadLifeCycleListener(this);
            CustomLoaderConfig customLoaderConfig = (CustomLoaderConfig) contextProviderFactory.provideInstance(CustomLoaderConfig.class);
            if (customLoaderConfig != null) {
                bulletContext2.getResourceContext().LIZ(customLoaderConfig);
            }
            CacheType cacheType = (CacheType) contextProviderFactory.provideInstance(CacheType.class);
            if (cacheType != null) {
                bulletContext2.getContainerContext().setCacheType(cacheType);
            }
            LynxInitDataWrapper lynxInitDataWrapper = (LynxInitDataWrapper) contextProviderFactory.provideInstance(LynxInitDataWrapper.class);
            if (lynxInitDataWrapper != null) {
                bulletContext2.getLynxContext().LIZIZ = lynxInitDataWrapper;
            }
            bulletContext2.setServiceContext(getServiceContext());
        }
        if (bundle != null) {
            contextProviderFactory.registerHolder(Bundle.class, bundle);
        }
        contextProviderFactory.registerHolder(Context.class, getContext());
        contextProviderFactory.registerHolder(IBulletContainer.class, this);
        IBulletActivityWrapper activityWrapper = getActivityWrapper();
        if (activityWrapper != null) {
            contextProviderFactory.registerHolder(IBulletActivityWrapper.class, activityWrapper);
        }
        this.loadStatus.getAndSet(LoadStatus.LOADING.ordinal());
        this.middlewareEvents.clear();
        contextProviderFactory.registerHolder(Uri.class, uri);
        contextProviderFactory.registerWeakHolder(BulletCardView.class, this);
        this.eventInterceptor = (IBulletEventInterceptor) contextProviderFactory.provideInstance(IBulletEventInterceptor.class);
        BulletContext bulletContext3 = this.bulletContext;
        if (bulletContext3 != null && (monitorCallback = bulletContext3.getMonitorCallback()) != null) {
            monitorCallback.LJIIJ();
        }
        getServiceContext().putDependency(BulletContext.class, this.bulletContext);
        removeKitView();
        BulletContainerLoader bulletContainerLoader = this.bulletContainerLoader;
        BulletContext bulletContext4 = this.bulletContext;
        Intrinsics.checkNotNull(bulletContext4);
        bulletContainerLoader.LJFF(bulletContext4, uri, bundle, this);
    }

    public void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Uri originUrl;
        String sessionId;
        List<IBulletLoadLifeCycle> bulletGlobalLifeCycleListenerList;
        ISchemaData schemaData;
        Intrinsics.checkNotNullParameter(uri, "uri");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null) {
            originUrl = schemaData.getOriginUrl();
        } else {
            originUrl = null;
        }
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", String.valueOf(originUrl)));
        LoggerContext loggerContext = new LoggerContext();
        BulletContext bulletContext2 = this.bulletContext;
        if (bulletContext2 == null || (sessionId = bulletContext2.getSessionId()) == null) {
            sessionId = "";
        }
        loggerContext.pushStage("session_id", sessionId);
        hybridLogger.i("XView", "tridentMsg onKitViewDestroy", mapMapOf, loggerContext);
        try {
            Iterator<IBulletLifeCycle> it = this.lifeCycleListeners.iterator();
            while (it.hasNext()) {
                IBulletLifeCycle it2 = it.next();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                it2.onKitViewDestroy(uri, iKitViewService, th);
            }
            BulletContext bulletContext3 = this.bulletContext;
            if (bulletContext3 != null && (bulletGlobalLifeCycleListenerList = bulletContext3.getBulletGlobalLifeCycleListenerList()) != null) {
                Iterator<T> it3 = bulletGlobalLifeCycleListenerList.iterator();
                while (it3.hasNext()) {
                    ((IBulletLoadLifeCycle) it3.next()).onKitViewDestroy(uri, iKitViewService, th);
                }
            }
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ui.com.bul1", "okivdes", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
        }
        this.isJsRuntimeReady.getAndSet(false);
    }

    public final void reloadTemplate(ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle, boolean z) {
        String sessionId;
        C1526220pi5 lynxContext;
        LynxInitDataWrapper lynxInitDataWrapper;
        BulletSettings bulletSettingsProvideBulletSettings;
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reloadTemplate ");
        sb.append(this.uri);
        String sessionId2 = null;
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XView");
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            bulletSettingsProvideBulletSettings.setReloadWithReset(false);
            if (contextProviderFactory != null) {
                contextProviderFactory.registerHolder(BulletSettings.class, bulletSettingsProvideBulletSettings);
            }
        }
        addLifeCycleListener(iBulletLifeCycle);
        if (contextProviderFactory != null) {
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null) {
                sessionId2 = bulletContext.getSessionId();
            }
            C1509930pHo.LIZ(sessionId2).merge(contextProviderFactory);
            if (IConditionCallKt.enableReloadContextMerge()) {
                HybridLogger.INSTANCE.i("XView", "merge context when reload", null, null);
                ContextProviderFactory contextProviderFactory2 = this.localContextProviderFactory;
                if (contextProviderFactory2 != null) {
                    contextProviderFactory2.merge(contextProviderFactory);
                }
            }
        }
        BulletContextManager companion = BulletContextManager.Companion.getInstance();
        BulletContext bulletContext2 = this.bulletContext;
        Intrinsics.checkNotNull(bulletContext2);
        BulletContext context = companion.getContext(bulletContext2.getSessionId());
        if (context != null && !Intrinsics.areEqual(context, this.bulletContext)) {
            this.bulletContext = context;
        }
        BulletContext bulletContext3 = this.bulletContext;
        if (bulletContext3 != null && (lynxContext = bulletContext3.getLynxContext()) != null) {
            if (contextProviderFactory != null) {
                lynxInitDataWrapper = (LynxInitDataWrapper) contextProviderFactory.provideInstance(LynxInitDataWrapper.class);
            } else {
                lynxInitDataWrapper = null;
            }
            lynxContext.LIZIZ = lynxInitDataWrapper;
        }
        IKitViewService iKitViewService = this.currentKitView;
        if (iKitViewService instanceof ILynxKitViewService) {
            Intrinsics.checkNotNull(iKitViewService, "null cannot be cast to non-null type com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService");
            ILynxKitViewService iLynxKitViewService = (ILynxKitViewService) iKitViewService;
            if (z) {
                iLynxKitViewService.reloadTemplateWithGlobalProps();
            } else {
                iLynxKitViewService.reloadTemplate();
            }
            BulletContext bulletContext4 = this.bulletContext;
            if (bulletContext4 != null && (sessionId = bulletContext4.getSessionId()) != null) {
                SLMonitorCompat.LJIIJJI(SLMonitorCompat.LIZ, sessionId, null, null, 6);
            }
        }
    }

    public final void reloadTemplateWithGlobalProps(ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle, Map<String, ? extends Object> globalProps) {
        String sessionId;
        ILynxKitViewService iLynxKitViewService;
        C1526220pi5 lynxContext;
        LynxInitDataWrapper lynxInitDataWrapper;
        String sessionId2;
        BulletSettings bulletSettingsProvideBulletSettings;
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reloadTemplateWithGlobalProps ");
        sb.append(this.uri);
        hybridLogger.i("XView", StringBuilderCache.release(sb), null, null);
        ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            bulletSettingsProvideBulletSettings.setReloadWithReset(false);
            if (contextProviderFactory != null) {
                contextProviderFactory.registerHolder(BulletSettings.class, bulletSettingsProvideBulletSettings);
            }
        }
        addLifeCycleListener(iBulletLifeCycle);
        if (contextProviderFactory != null) {
            BulletContext bulletContext = this.bulletContext;
            if (bulletContext != null) {
                sessionId2 = bulletContext.getSessionId();
            } else {
                sessionId2 = null;
            }
            C1509930pHo.LIZ(sessionId2).merge(contextProviderFactory);
            if (IConditionCallKt.enableReloadContextMerge()) {
                hybridLogger.i("XView", "merge context when reload", null, null);
                ContextProviderFactory contextProviderFactory2 = this.localContextProviderFactory;
                if (contextProviderFactory2 != null) {
                    contextProviderFactory2.merge(contextProviderFactory);
                }
            }
        }
        BulletContextManager companion = BulletContextManager.Companion.getInstance();
        BulletContext bulletContext2 = this.bulletContext;
        Intrinsics.checkNotNull(bulletContext2);
        BulletContext context = companion.getContext(bulletContext2.getSessionId());
        if (context != null && !Intrinsics.areEqual(context, this.bulletContext)) {
            this.bulletContext = context;
        }
        BulletContext bulletContext3 = this.bulletContext;
        if (bulletContext3 != null && (lynxContext = bulletContext3.getLynxContext()) != null) {
            if (contextProviderFactory != null) {
                lynxInitDataWrapper = (LynxInitDataWrapper) contextProviderFactory.provideInstance(LynxInitDataWrapper.class);
            } else {
                lynxInitDataWrapper = null;
            }
            lynxContext.LIZIZ = lynxInitDataWrapper;
        }
        IKitViewService iKitViewService = this.currentKitView;
        if ((iKitViewService instanceof ILynxKitViewService) && (iLynxKitViewService = (ILynxKitViewService) iKitViewService) != null) {
            iLynxKitViewService.reloadTemplateWithGlobalProps(globalProps);
        }
        BulletContext bulletContext4 = this.bulletContext;
        if (bulletContext4 != null && (sessionId = bulletContext4.getSessionId()) != null) {
            SLMonitorCompat.LJIIJJI(SLMonitorCompat.LIZ, sessionId, null, null, 6);
        }
    }

    public final void renderSSRHydrate(String url, Map<String, ? extends Object> data, IBulletLifeCycle iBulletLifeCycle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(data, "data");
        TaskConfig taskConfig = new TaskConfig("");
        taskConfig.setBid(getBid());
        taskConfig.setResTag("template");
        try {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            String cdn = ExtKt.getCDN(uri, getBid());
            if (cdn != null) {
                taskConfig.setCdnUrl(cdn);
            }
            String queryParameter = uri.getQueryParameter("channel");
            if (queryParameter != null) {
                taskConfig.setChannel(queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("bundle");
            if (queryParameter2 != null) {
                taskConfig.setBundle(queryParameter2);
            }
            taskConfig.setDynamic(1);
            String queryParameter3 = uri.getQueryParameter("dynamic");
            if (queryParameter3 != null) {
                taskConfig.setDynamic(Integer.valueOf(Integer.parseInt(queryParameter3)));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ui.com.bul1", "renssrhyd", "java/lang/Throwable", ProfileManager.VERSION);
            BulletLogger.INSTANCE.printReject(th, "lynxkit.load parse url error", "XLynxKit");
        }
        String sessionId = getSessionId();
        ResourceLoader.INSTANCE.with(getBid(), "default_bid").loadAsync(url, taskConfig, new ALambdaS13S2300000_31(sessionId, (String) this, (BulletCardView) iBulletLifeCycle, (IBulletLifeCycle) url, (String) data, (Map<String, ? extends Object>) 1), new ALambdaS25S2200000_31(sessionId, this, iBulletLifeCycle, url, 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void padAdaptation(com.bytedance.ies.bullet.service.base.IKitViewService r12, android.content.res.Configuration r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.ui.common.BulletCardView.padAdaptation(com.bytedance.ies.bullet.service.base.IKitViewService, android.content.res.Configuration, boolean):void");
    }

    public final void loadUri(Uri uri, Bundle bundle, ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        loadUri(uri, bundle, null, contextProviderFactory, iBulletLifeCycle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendOrientationEvent$default(BulletCardView bulletCardView, int i, Map map, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                map = null;
            }
            bulletCardView.sendOrientationEvent(i, map);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendOrientationEvent");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void loadUri(android.net.Uri r22, android.os.Bundle r23, com.bytedance.ies.bullet.core.BulletContext r24, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r25, com.bytedance.ies.bullet.core.IBulletLifeCycle r26) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.ui.common.BulletCardView.loadUri(android.net.Uri, android.os.Bundle, com.bytedance.ies.bullet.core.BulletContext, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, com.bytedance.ies.bullet.core.IBulletLifeCycle):void");
    }

    public static /* synthetic */ void padAdaptation$default(BulletCardView bulletCardView, IKitViewService iKitViewService, Configuration configuration, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                z = false;
            }
            bulletCardView.padAdaptation(iKitViewService, configuration, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: padAdaptation");
    }

    public static /* synthetic */ void reloadTemplate$default(BulletCardView bulletCardView, ContextProviderFactory contextProviderFactory, IBulletLifeCycle iBulletLifeCycle, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                z = false;
            }
            bulletCardView.reloadTemplate(contextProviderFactory, iBulletLifeCycle, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reloadTemplate");
    }

    public static /* synthetic */ void renderSSRHydrate$default(BulletCardView bulletCardView, String str, Map map, IBulletLifeCycle iBulletLifeCycle, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                iBulletLifeCycle = null;
            }
            bulletCardView.renderSSRHydrate(str, (Map<String, ? extends Object>) map, iBulletLifeCycle);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderSSRHydrate");
    }

    public final void onRootViewLayoutChanged(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        boolean z;
        Context context;
        View viewRealView;
        Configuration configuration;
        final Ref.IntRef intRef = new Ref.IntRef();
        Resources resources = getContext().getResources();
        int i10 = 0;
        if (resources != null && (configuration = resources.getConfiguration()) != null) {
            i9 = configuration.orientation;
        } else {
            i9 = 0;
        }
        intRef.element = i9;
        if ((AnnieXRuntime.LIZIZ().LJFF() || AnnieXRuntime.LIZIZ().LJ()) && IConditionCallKt.enableOrientationGPFix()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i11 = intRef.element;
            if (i11 == 1) {
                if (i3 - i > i4 - i2) {
                    intRef.element = 2;
                }
            } else if (i11 == 2 && i3 - i < i4 - i2) {
                intRef.element = 1;
            }
        }
        BulletDeviceUtils bulletDeviceUtils = BulletDeviceUtils.INSTANCE;
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            context = bulletContext.getContext();
        } else {
            context = null;
        }
        int i12 = intRef.element;
        bulletDeviceUtils.getClass();
        final Map<String, Object> mapLJI = BulletDeviceUtils.LJI(i12, context);
        if (z && mapLJI != null) {
            if (intRef.element == 2) {
                i10 = 1;
            }
            mapLJI.put("isLandscape", Integer.valueOf(i10));
        }
        if (IConditionCallKt.enableAnnieXPadGPContainerMigration()) {
            IKitViewService iKitViewService = this.currentKitView;
            if (iKitViewService != null && (viewRealView = iKitViewService.realView()) != null) {
                TimonTransmit.android_view_View_post(viewRealView, new Runnable() { // from class: X.0hWU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View viewRealView2;
                        IKitViewService iKitViewService2 = this.a.currentKitView;
                        if (iKitViewService2 != null && (viewRealView2 = iKitViewService2.realView()) != null) {
                            Map<String, Object> map = mapLJI;
                            BulletCardView bulletCardView = this.a;
                            if (viewRealView2.getWidth() > 0 && viewRealView2.getHeight() > 0 && map != null) {
                                BulletDeviceUtils bulletDeviceUtils2 = BulletDeviceUtils.INSTANCE;
                                double width = viewRealView2.getWidth();
                                Context context2 = bulletCardView.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "context");
                                bulletDeviceUtils2.getClass();
                                map.put("containerWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context2, width)));
                                double height = viewRealView2.getHeight();
                                Context context3 = bulletCardView.getContext();
                                Intrinsics.checkNotNullExpressionValue(context3, "context");
                                map.put("containerHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context3, height)));
                            }
                        }
                        this.a.sendEvents(mapLJI, intRef.element);
                    }
                });
                return;
            }
            return;
        }
        sendEvents(mapLJI, intRef.element);
    }
}
