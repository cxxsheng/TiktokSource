package com.bytedance.bdp.app.miniapp.lynx.bdpservice.imp;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.bdp.app.miniapp.lynx.OneBullet;
import com.bytedance.bdp.app.miniapp.lynx.env.BdpAnnieXIniter;
import com.bytedance.bdp.app.miniapp.lynx.optimize.DynamicContainerOptimizer;
import com.bytedance.bdp.app.miniapp.lynx.view.ui.MiniAppBulletContainerActivity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.dynamic_container.BdpDynamicContainerService;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.Behavior;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.lynx.EventSubscriber;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.StartUpParam;
import com.tt.miniapp.trust.BdpDynamicContainerSettingsHelper;
import com.tt.miniapp.util.ProcessUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS1S2310000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class BdpBulletServiceImpl implements BdpBulletService {
    public final String a = "BdpLynxServiceImpl";
    public final String b = "36723dc3e85a23e701d1697d57de07ed";
    public final String c = "5fb33cde3ebff01c8433ddc22aac0816";
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, JsEventSubscriber>> d = new ConcurrentHashMap<>();
    public volatile boolean e;

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public Class<? extends Activity> getBulletContainerActivityClass() {
        return null;
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public void handleBulletCardTagClick(ViewGroup containerView, View view) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public final boolean supportBullet() {
        return true;
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public final Class<? extends Activity> getMiniAppBulletActivityClass() {
        return MiniAppBulletContainerActivity.class;
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public List<Behavior> getLynxBehaviors() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public String getGeckoAccessKey() {
        if (DebugUtil.isLocalTest()) {
            return this.b;
        }
        return this.c;
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public final String closeMiniAppDynamicContainer(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        return OneBullet.LIZ(containerId);
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public final void triggerStrategos(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        DynamicContainerOptimizer.LIZ(appContext);
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public void ensureEnvInit(Application applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        if (this.e) {
            return;
        }
        synchronized (this) {
            if (this.e) {
                return;
            }
            BdpAnnieXIniter.LIZ.LIZ(applicationContext, ProcessUtils.isMainProcess(), getLynxBehaviors());
            this.e = true;
        }
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public final boolean unregisterEventSubscriber(String str, String eventName) {
        JsEventSubscriber jsEventSubscriberRemove;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ConcurrentHashMap<String, JsEventSubscriber> concurrentHashMap = this.d.get(str);
        if (concurrentHashMap != null && (jsEventSubscriberRemove = concurrentHashMap.remove(eventName)) != null) {
            EventCenter.unregisterJsEventSubscriber(eventName, jsEventSubscriberRemove);
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public final void openCommonBulletContainer(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        BulletSdk bulletSdk = BulletSdk.INSTANCE;
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
        routerOpenConfig.setGlobalProps(routerOpenConfig.getGlobalProps());
        bulletSdk.open(context, uri, routerOpenConfig, "default_bid");
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public final void registerDynamicContainerEvent(String eventName, EventSubscriber listener) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        boolean z = OneBullet.LIZ;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) OneBullet.LIZIZ().get(eventName);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            OneBullet.LIZIZ().put(eventName, copyOnWriteArrayList);
        }
        if (copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.set(copyOnWriteArrayList.indexOf(listener), listener);
        } else {
            copyOnWriteArrayList.add(listener);
        }
        OneBullet.LIZIZ().put(eventName, copyOnWriteArrayList);
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public final void openMiniAppDynamicContainer(BdpAppContext context, StartUpParam startUpParam, IBulletLifecycleListener iBulletLifecycleListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
        OneBullet.LIZJ(context, startUpParam, iBulletLifecycleListener);
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public final void publishBulletEvent(final boolean z, final String eventName, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        BdpPool.runOnAsyncIfMain(new Function0<Unit>() { // from class: com.bytedance.bdp.app.miniapp.lynx.bdpservice.imp.BdpBulletServiceImpl.publishBulletEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0053 A[Catch: Exception -> 0x00c9, TryCatch #0 {Exception -> 0x00c9, blocks: (B:20:0x004f, B:22:0x0053, B:23:0x0058, B:26:0x007b, B:28:0x0087, B:29:0x00a8), top: B:32:0x004f }] */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00a8 A[Catch: Exception -> 0x00c9, TRY_LEAVE, TryCatch #0 {Exception -> 0x00c9, blocks: (B:20:0x004f, B:22:0x0053, B:23:0x0058, B:26:0x007b, B:28:0x0087, B:29:0x00a8), top: B:32:0x004f }] */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    r10 = this;
                    boolean r0 = r2
                    if (r0 != 0) goto L15
                    com.tt.miniapp.trust.BdpDynamicContainerSettingsHelper r0 = com.tt.miniapp.trust.BdpDynamicContainerSettingsHelper.INSTANCE
                    java.util.ArrayList r1 = r0.getEnableEvents()
                    java.lang.String r0 = r3
                    boolean r0 = r1.contains(r0)
                    if (r0 != 0) goto L15
                L12:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L15:
                    java.lang.String r0 = r3
                    java.lang.String r4 = "ma_on_page_resize"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
                    r9 = 0
                    r5 = 1
                    if (r0 == 0) goto L4f
                    org.json.JSONObject r2 = r4
                    if (r2 == 0) goto L4f
                    java.lang.String r1 = "mpId"
                    r0 = 0
                    java.lang.String r3 = r2.optString(r1, r0)
                    if (r3 == 0) goto L4f
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r0 = X.C2226341By9.LIZIZ
                    java.util.Collection r1 = r0.values()
                    java.lang.String r0 = "containerIdMap.values"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    java.util.Iterator r2 = r1.iterator()
                L3d:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L12
                    java.lang.Object r1 = r2.next()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                    if (r0 == 0) goto L3d
                    if (r1 == 0) goto L12
                L4f:
                    org.json.JSONObject r7 = r4     // Catch: java.lang.Exception -> Lc9
                    if (r7 != 0) goto L58
                    org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lc9
                    r7.<init>()     // Catch: java.lang.Exception -> Lc9
                L58:
                    java.lang.String r3 = r3     // Catch: java.lang.Exception -> Lc9
                    com.bytedance.ies.xbridge.event.Event r8 = new com.bytedance.ies.xbridge.event.Event     // Catch: java.lang.Exception -> Lc9
                    long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lc9
                    com.bytedance.ies.xbridge.ReadableMapImpl r2 = new com.bytedance.ies.xbridge.ReadableMapImpl     // Catch: java.lang.Exception -> Lc9
                    r2.<init>(r7)     // Catch: java.lang.Exception -> Lc9
                    r8.<init>(r3, r0, r2)     // Catch: java.lang.Exception -> Lc9
                    com.bytedance.ies.xbridge.event.EventCenter.enqueueEvent(r8)     // Catch: java.lang.Exception -> Lc9
                    java.lang.String r0 = r8.getEventName()     // Catch: java.lang.Exception -> Lc9
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)     // Catch: java.lang.Exception -> Lc9
                    java.lang.String r6 = " param="
                    java.lang.String r4 = "event_name="
                    java.lang.String r3 = "OneBullet_EVENT"
                    if (r0 != 0) goto La8
                    java.lang.String r1 = r8.getEventName()     // Catch: java.lang.Exception -> Lc9
                    java.lang.String r0 = "ma_containers_info_change"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> Lc9
                    if (r0 != 0) goto La8
                    java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> Lc9
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lc9
                    r1.append(r4)     // Catch: java.lang.Exception -> Lc9
                    java.lang.String r0 = r8.getEventName()     // Catch: java.lang.Exception -> Lc9
                    r1.append(r0)     // Catch: java.lang.Exception -> Lc9
                    r1.append(r6)     // Catch: java.lang.Exception -> Lc9
                    r1.append(r7)     // Catch: java.lang.Exception -> Lc9
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lc9
                    r2[r9] = r0     // Catch: java.lang.Exception -> Lc9
                    com.bytedance.bdp.appbase.base.log.BdpLogger.i(r3, r2)     // Catch: java.lang.Exception -> Lc9
                    goto L12
                La8:
                    java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> Lc9
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lc9
                    r1.append(r4)     // Catch: java.lang.Exception -> Lc9
                    java.lang.String r0 = r8.getEventName()     // Catch: java.lang.Exception -> Lc9
                    r1.append(r0)     // Catch: java.lang.Exception -> Lc9
                    r1.append(r6)     // Catch: java.lang.Exception -> Lc9
                    r1.append(r7)     // Catch: java.lang.Exception -> Lc9
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lc9
                    r2[r9] = r0     // Catch: java.lang.Exception -> Lc9
                    com.bytedance.bdp.appbase.base.log.BdpLogger.d(r3, r2)     // Catch: java.lang.Exception -> Lc9
                    goto L12
                Lc9:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.bd.ap.m.ly.bdp26.imp30.BdpBulletServiceImpl$publishBulletEvent$1"
                    java.lang.String r0 = "inv1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    com.bytedance.bdp.app.miniapp.lynx.bdpservice.imp.BdpBulletServiceImpl r0 = r5
                    java.lang.String r1 = r0.a
                    java.lang.Object[] r0 = new java.lang.Object[r5]
                    r0[r9] = r4
                    com.bytedance.bdp.appbase.base.log.BdpLogger.e(r1, r0)
                    goto L12
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.lynx.bdpservice.imp.BdpBulletServiceImpl.AnonymousClass1.invoke():java.lang.Object");
            }
        });
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public final void registerEventSubscriber(String str, String eventName, final EventSubscriber listener) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (str == null) {
            return;
        }
        JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.0esg
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, ? extends Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                EventSubscriber eventSubscriber = listener;
                String eventName2 = jsEvent.getEventName();
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                eventSubscriber.onReceiveEvent(eventName2, map);
            }
        };
        ConcurrentHashMap<String, JsEventSubscriber> concurrentHashMap = this.d.get(str);
        if (concurrentHashMap == null) {
            ConcurrentHashMap<String, ConcurrentHashMap<String, JsEventSubscriber>> concurrentHashMap2 = this.d;
            ConcurrentHashMap<String, JsEventSubscriber> concurrentHashMap3 = new ConcurrentHashMap<>();
            concurrentHashMap3.put(eventName, jsEventSubscriber);
            concurrentHashMap2.put(str, concurrentHashMap3);
        } else {
            concurrentHashMap.put(eventName, jsEventSubscriber);
        }
        EventCenter.registerJsEventSubscriber(eventName, jsEventSubscriber);
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public final void preloadAndPrefetch(String condition, int i, String schema, Boolean bool) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if ((i & 1) == 1) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE) || (bool == null && BdpDynamicContainerSettingsHelper.INSTANCE.getPreloadInMainProcess())) {
                ((BdpBulletIpcProvider) HostProcessHelper.getProvider(BdpBulletIpcProvider.class)).preload(schema);
            } else {
                new BdpBulletIpcProviderImpl().preload(schema);
            }
        }
        if ((i & 2) == 2) {
            BdpDynamicContainerService bdpDynamicContainerService = (BdpDynamicContainerService) BdpManager.getInst().getService(BdpDynamicContainerService.class);
            Uri uri = Uri.parse(schema);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(schema)");
            bdpDynamicContainerService.prefetch(uri, "default_bid");
        }
    }

    @Override // com.tt.miniapp.lynx.BdpBulletService
    public final void transmitNative2TmaEvent(BdpAppContext bdpAppContext, String eventName, Lazy<String> data, boolean z, String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        BdpDynamicContainerSettingsHelper bdpDynamicContainerSettingsHelper = BdpDynamicContainerSettingsHelper.INSTANCE;
        ArrayList<String> enableEvents = bdpDynamicContainerSettingsHelper.getEnableEvents();
        if (!enableEvents.isEmpty() && !enableEvents.contains(eventName) && enableEvents.contains("*")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("size:");
            sb.append(enableEvents.size());
            sb.append(",event:");
            sb.append(eventName);
            bdpDynamicContainerSettingsHelper.mpDynamicContainerError(null, StringBuilderCache.release(sb));
            String str2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inValidEvents:");
            sb2.append(eventName);
            BdpLogger.d(str2, StringBuilderCache.release(sb2));
            return;
        }
        BdpPool.runOnAsyncIfMain(new ALambdaS1S2310000_44(bdpAppContext, (BdpAppContext) eventName, (String) this, (BdpBulletServiceImpl) z, (boolean) str, (String) data, (Lazy<String>) 0));
    }
}
