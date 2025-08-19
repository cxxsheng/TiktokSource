package com.bytedance.bdp.app.miniapp.ttwebview;

import X.C1CCE;
import X.C1CCF;
import X.C1CCH;
import X.C1CCK;
import X.C1CCM;
import X.C1CCN;
import X.C967550bB0;
import X.C967560bB1;
import X.InterfaceC1796710wkM;
import X.InterfaceC2230551CBu;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebNativeComponentPluginManager;
import com.bytedance.bdp.app.miniapp.ttwebview.TTWebPluginHolderMap;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.lynx.webview.glue.ITTWebPluginManager;
import com.bytedance.lynx.webview.glue.TTWebViewPlugin;
import com.bytedance.lynx.webview.glue.TTWebViewPluginFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapp.component.nativeview.map.EmbedMap;
import com.tt.miniapp.component.nativeview.video.EmbedVideoView;
import com.tt.miniapp.video.precreate.TTVideoPreCreateSurface;
import com.tt.miniapp.video.prerender.TTVideoPrerenderConfig;
import com.tt.miniapp.video.report.VideoReporter;
import com.tt.miniapphost.EventHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS519S0200000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BdpTTWebNativeComponentPluginManager implements IBdpTTWebComponentPluginManager, TTWebViewPluginFactory {
    public static volatile int LJIIL;
    public final String LIZ;
    public final HashSet<String> LIZIZ;
    public BdpAppContext LIZJ;
    public boolean LIZLLL;
    public final ITTWebPluginManager LJ;
    public final ConcurrentLinkedQueue<Integer> LJFF;
    public final HashMap<String, Boolean> LJI;
    public final HashMap<String, String> LJII;
    public final HashMap<String, InterfaceC2230551CBu> LJIIIIZZ;
    public final TTWebPluginHolderMap LJIIIZ;
    public static final C967560bB1 LJIIJ = new Object() { // from class: X.0bB1
    };
    public static final ArrayList<WeakReference<BdpTTWebNativeComponentPluginManager>> LJIIJJI = new ArrayList<>();
    public static volatile int LJIILIIL = TTVideoPrerenderConfig.INSTANCE.getBean().getMaxSurfaceCreationCount();
    public static final ConcurrentLinkedQueue<C967550bB0> LJIILJJIL = new ConcurrentLinkedQueue<>();
    public static final ConcurrentHashMap<String, String> LJIILL = new ConcurrentHashMap<>();

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
    public final String name() {
        return "ttplugin/stub";
    }

    public final int LJIIL() {
        Integer numPeek = this.LJFF.peek();
        if (numPeek == null) {
            return 0;
        }
        return numPeek.intValue();
    }

    public final void LJIIJ() {
        C967550bB0 c967550bB0Poll = LJIILJJIL.poll();
        if (c967550bB0Poll != null) {
            int i = c967550bB0Poll.LIZ;
            BdpTTWebNativeComponentPluginManager bdpTTWebNativeComponentPluginManager = c967550bB0Poll.LIZIZ.get();
            if (bdpTTWebNativeComponentPluginManager != null) {
                bdpTTWebNativeComponentPluginManager.LJIILLIIL(i);
                bdpTTWebNativeComponentPluginManager.LJIIJJI(i, "destroyOldestPreCreatePlugin");
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            BdpLogger.w(this.LIZ, "destroyOldestPreCreatePlugin, manager is null");
            LJIIJJI(i, "destroyOldestPreCreatePlugin");
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager
    public final void onWebDestroy() {
        synchronized (LJIIJ) {
            int iLJIIL = LJIIL();
            String str = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onWebDestroy, ");
            sb.append(iLJIIL);
            BdpLogger.i(str, StringBuilderCache.release(sb));
            this.LIZLLL = true;
            if (iLJIIL > 0) {
                LJIIJJI(iLJIIL, "onWebDestroy");
                LJIILLIIL(iLJIIL);
            }
            Collection<TTWebPluginHolderMap.PluginHolder> collectionValues = this.LJIIIZ.LIZIZ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "pluginHolders.values");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                C1CCH c1cch = ((TTWebPluginHolderMap.PluginHolder) it.next()).LJIIL;
                c1cch.c = true;
                BdpPool.cancelRunnable(c1cch);
            }
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager
    public final void bindAppContext(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZJ = appContext;
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager
    public final void LIZLLL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LJIIIIZZ.remove(id);
    }

    public final void LJIIIZ(String str) {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            String str2 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkThread, tag: ");
            sb.append(str);
            sb.append(", not main thread");
            BdpLogger.e(str2, StringBuilderCache.release(sb));
        }
    }

    public final void LJIILLIIL(int i) {
        this.LJFF.remove(Integer.valueOf(i));
        Iterator<C967550bB0> it = LJIILJJIL.iterator();
        while (it.hasNext()) {
            C967550bB0 next = it.next();
            if (next.LIZ == i) {
                LJIILJJIL.remove(next);
                return;
            }
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager
    public final String LJI(EmbedVideoView.C2434761 surfaceCallback) {
        Intrinsics.checkNotNullParameter(surfaceCallback, "surfaceCallback");
        int iLIZJ = LIZJ(UGCMonitor.TYPE_VIDEO);
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PreCreatePlugin] pre create and bind, request id: ");
        sb.append(iLIZJ);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        VideoReporter.Companion.reportPreCreateSurfaceSyncResult(iLIZJ, null);
        if (iLIZJ > 0) {
            String pluginId = TTVideoPreCreateSurface.INSTANCE.getPluginId(iLIZJ);
            this.LJIIIZ.LIZ(pluginId).LIZLLL(surfaceCallback, null, true);
            return pluginId;
        }
        return "";
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager
    public final void unbindSurfaceView(String id) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(id, "id");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BindSurface] unbind, id：");
        sb.append(id);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        Integer requestId = TTVideoPreCreateSurface.INSTANCE.getRequestId(id);
        if (requestId != null && (iIntValue = requestId.intValue()) > 0) {
            VideoReporter.Companion.reportPreCreateSurfaceCanceled(iIntValue, null);
            ITTWebPluginManager iTTWebPluginManager = this.LJ;
            if (iTTWebPluginManager != null) {
                iTTWebPluginManager.destroyPreCreatePlugin(iIntValue);
            }
        }
        TTWebPluginHolderMap tTWebPluginHolderMap = this.LJIIIZ;
        tTWebPluginHolderMap.getClass();
        TTWebPluginHolderMap.PluginHolder pluginHolderRemove = tTWebPluginHolderMap.LIZIZ.remove(id);
        if (pluginHolderRemove != null) {
            pluginHolderRemove.LJI();
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1CCJ] */
    public BdpTTWebNativeComponentPluginManager(TTWebViewExtension realExt) {
        Intrinsics.checkNotNullParameter(realExt, "realExt");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(hashCode());
        sb.append("]BdpTTWebNativeComponentPluginFactory");
        this.LIZ = StringBuilderCache.release(sb);
        this.LIZIZ = new HashSet<>();
        this.LJFF = new ConcurrentLinkedQueue<>();
        this.LJI = new HashMap<>();
        this.LJII = new HashMap<>();
        this.LJIIIIZZ = new HashMap<>();
        this.LJIIIZ = new TTWebPluginHolderMap(new C1CCM() { // from class: X.1CCJ
            @Override // X.C1CCM
            public final void onError(String componentName, int i, String msg) {
                Intrinsics.checkNotNullParameter(componentName, "componentName");
                Intrinsics.checkNotNullParameter(msg, "msg");
                BdpTTWebNativeComponentPluginManager bdpTTWebNativeComponentPluginManager = this.LIZ;
                if (!bdpTTWebNativeComponentPluginManager.LIZLLL) {
                    BdpAppContext bdpAppContext = bdpTTWebNativeComponentPluginManager.LIZJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("code: ");
                    sb2.append(i);
                    sb2.append(", msg:");
                    sb2.append(msg);
                    EventHelper.reportSurfaceComponentError(bdpAppContext, StringBuilderCache.release(sb2), componentName);
                }
            }
        });
        LJIIJJI.add(new WeakReference<>(this));
        if (TTVideoPreCreateSurface.INSTANCE.isEnable()) {
            ITTWebPluginManager tTWebPluginManager = realExt.getTTWebPluginManager();
            this.LJ = tTWebPluginManager;
            if (tTWebPluginManager != null) {
                tTWebPluginManager.setMaxAllowPreCreate(TTVideoPrerenderConfig.INSTANCE.getBean().getMaxSurfaceCreationCount());
                tTWebPluginManager.registerListener(new ITTWebPluginManager.Listener() { // from class: X.1CCG
                    @Override // com.bytedance.lynx.webview.glue.sdk113.ITTWebPluginManagersdk113.Listenersdk113
                    public final boolean onInfo(int i, String str, Bundle bundle) {
                        int i2;
                        int i3;
                        String str2 = this.LIZ.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onInfo, requestId: ");
                        sb2.append(i);
                        sb2.append(", type: ");
                        sb2.append(str);
                        sb2.append(", obj: ");
                        sb2.append(bundle);
                        int iIntValue = 0;
                        BdpLogger.i(str2, StringBuilderCache.release(sb2));
                        this.LIZ.LJIIIZ("onPluginInfo");
                        if (!Intrinsics.areEqual(str, "preCreateStateChange")) {
                            return true;
                        }
                        int i4 = -1;
                        if (bundle != null) {
                            i4 = bundle.getInt("state", -1);
                        }
                        VideoReporter.Companion.reportPreCreateSurfaceAsyncResult(i, i4, null);
                        if (i4 != 0) {
                            BdpTTWebNativeComponentPluginManager bdpTTWebNativeComponentPluginManager = this.LIZ;
                            Integer num = (Integer) CollectionsKt___CollectionsKt.last(bdpTTWebNativeComponentPluginManager.LJFF);
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                            bdpTTWebNativeComponentPluginManager.LJIILLIIL(iIntValue);
                        }
                        synchronized (BdpTTWebNativeComponentPluginManager.LJIIJ) {
                            if (bundle == null) {
                                i2 = BdpTTWebNativeComponentPluginManager.LJIIL;
                            } else {
                                i2 = bundle.getInt("current_size", BdpTTWebNativeComponentPluginManager.LJIIL);
                            }
                            BdpTTWebNativeComponentPluginManager.LJIIL = i2;
                            if (bundle == null) {
                                i3 = BdpTTWebNativeComponentPluginManager.LJIILIIL;
                            } else {
                                i3 = bundle.getInt("max_allow", BdpTTWebNativeComponentPluginManager.LJIILIIL);
                            }
                            BdpTTWebNativeComponentPluginManager.LJIILIIL = i3;
                        }
                        return true;
                    }
                });
            }
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager
    public final int LIZJ(String embedType) {
        int iPreCreatePlugin;
        Intrinsics.checkNotNullParameter(embedType, "embedType");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PreCreatePlugin] embedType: ");
        sb.append(embedType);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("unused plugin size: ");
        sb2.append(this.LJFF.size());
        sb2.append(", unused global plugin size: ");
        ConcurrentLinkedQueue<C967550bB0> concurrentLinkedQueue = LJIILJJIL;
        sb2.append(concurrentLinkedQueue.size());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("current plugin size: ");
        sb3.append(LJIIL);
        sb3.append(", max allow size: ");
        sb3.append(LJIILIIL);
        BdpLogger.i(str, StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3));
        LJIIIZ("preCreatePlugin");
        synchronized (LJIIJ) {
            if (LJIIL >= LJIILIIL - 2) {
                LJIIJ();
            }
            if (LJIIL() > 0) {
                iPreCreatePlugin = LJIIL();
            } else if (TTVideoPreCreateSurface.INSTANCE.isEnable()) {
                if (LJIIL >= LJIILIIL - 1) {
                    BdpLogger.w(this.LIZ, "[PreCreatePlugin] reach global limited");
                    iPreCreatePlugin = Integer.MIN_VALUE;
                } else {
                    ITTWebPluginManager iTTWebPluginManager = this.LJ;
                    if (iTTWebPluginManager != null) {
                        iPreCreatePlugin = iTTWebPluginManager.preCreatePlugin("ttplugin/stub", "embed-type:video");
                    } else {
                        iPreCreatePlugin = Integer.MIN_VALUE;
                    }
                    String str2 = this.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[PreCreatePlugin] pre create plugin, id: ");
                    sb4.append(iPreCreatePlugin);
                    BdpLogger.i(str2, StringBuilderCache.release(sb4));
                    if (iPreCreatePlugin > 0) {
                        this.LJFF.offer(Integer.valueOf(iPreCreatePlugin));
                        concurrentLinkedQueue.offer(new C967550bB0(iPreCreatePlugin, new WeakReference(this)));
                    }
                }
            } else {
                iPreCreatePlugin = Integer.MIN_VALUE;
            }
        }
        return iPreCreatePlugin;
    }

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
    public final TTWebViewPlugin create(Object obj) {
        final C1CCF c1ccf = new C1CCF(obj);
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Lifecycle] create plugin：");
        sb.append(c1ccf.LIZIZ);
        sb.append(", type: ");
        sb.append(c1ccf.LIZLLL);
        sb.append(", isPreCreate: ");
        sb.append(c1ccf.LJ);
        sb.append(", isDomUsed: ");
        sb.append(c1ccf.LJI);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        LJIIIZ("onPluginCreate");
        TTWebPluginHolderMap.PluginHolder pluginHolderLIZ = this.LJIIIZ.LIZ(c1ccf.LIZIZ);
        pluginHolderLIZ.LIZJ = c1ccf;
        c1ccf.LJIIIIZZ = pluginHolderLIZ;
        Object objQuery = c1ccf.query("container");
        Intrinsics.checkNotNull(objQuery, "null cannot be cast to non-null type android.view.ViewGroup");
        pluginHolderLIZ.LIZIZ((ViewGroup) objQuery);
        c1ccf.LJIIJ = new ALambdaS519S0200000_47(this, c1ccf, 7);
        if (TTVideoPreCreateSurface.INSTANCE.isEnableOptBind()) {
            if (c1ccf.LJ) {
                C1CCN c1ccn = new C1CCN() { // from class: X.1CCI
                    @Override // X.C1CCN
                    public final void LIZ(String pluginId, String embedId, String embedType) {
                        Intrinsics.checkNotNullParameter(pluginId, "pluginId");
                        Intrinsics.checkNotNullParameter(embedId, "embedId");
                        Intrinsics.checkNotNullParameter(embedType, "embedType");
                        String str2 = this.LIZ.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[Lifecycle] on pre create plugin ready, plugin id：");
                        sb2.append(pluginId);
                        sb2.append(", embed id: ");
                        sb2.append(embedId);
                        sb2.append(", type: ");
                        sb2.append(embedType);
                        BdpLogger.i(str2, StringBuilderCache.release(sb2));
                        this.LIZ.LJIILJJIL(pluginId, c1ccf.LIZLLL(), embedId, embedType);
                    }
                };
                c1ccf.LJIIIZ = c1ccn;
                if (c1ccf.LJI) {
                    c1ccn.LIZ(c1ccf.LIZIZ, c1ccf.LIZJ, c1ccf.LIZLLL);
                }
            } else {
                LJIILJJIL(c1ccf.LIZIZ, c1ccf.LIZLLL(), c1ccf.LIZJ, c1ccf.LIZLLL);
            }
        }
        try {
            if (this.LIZIZ.contains(c1ccf.LIZIZ)) {
                VideoReporter.Companion companion = VideoReporter.Companion;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("embed-id error, ");
                sb2.append(c1ccf.LIZIZ);
                companion.reportSurfaceError(3, StringBuilderCache.release(sb2), this.LIZJ);
            }
            this.LIZIZ.add(c1ccf.LIZIZ);
            return c1ccf;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ttw.bdp63", "c", "java/lang/Throwable", ProfileManager.VERSION);
            return c1ccf;
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager
    public final void LIZIZ(String id, EmbedVideoView.C2434751 surfaceCallback) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(surfaceCallback, "surfaceCallback");
        LJIILL(id, surfaceCallback, UGCMonitor.TYPE_VIDEO, true);
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager
    public final void setSurfaceRotation(String id, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        C1CCF c1ccf = this.LJIIIZ.LIZ(id).LIZJ;
        if (c1ccf != null) {
            c1ccf.inform("setSurfaceRotation", Integer.valueOf(i));
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager
    public final void setTransformMatrix(String id, Matrix matrix) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        C1CCF c1ccf = this.LJIIIZ.LIZ(id).LIZJ;
        if (c1ccf != null) {
            c1ccf.inform("setTransformMatrix", matrix);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager
    public final void unbindComponent(String id, View component) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(component, "component");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unbindComponent：");
        sb.append(id);
        sb.append(" -> ");
        sb.append(component);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        TTWebPluginHolderMap tTWebPluginHolderMap = this.LJIIIZ;
        tTWebPluginHolderMap.getClass();
        TTWebPluginHolderMap.PluginHolder pluginHolderRemove = tTWebPluginHolderMap.LIZIZ.remove(id);
        if (pluginHolderRemove != null) {
            pluginHolderRemove.LJI();
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager
    public final void LIZ(String id, EmbedVideoView.AnonymousClass1 listener) {
        C1CCF c1ccf;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIIIZZ.put(id, listener);
        if (Intrinsics.areEqual(this.LJI.get(id), Boolean.TRUE)) {
            String str = this.LJII.get(id);
            String str2 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Bind] plugin is ready, id: ");
            sb.append(id);
            sb.append(", plugin id: ");
            sb.append(str);
            BdpLogger.i(str2, StringBuilderCache.release(sb));
            if (str != null && (c1ccf = this.LJIIIZ.LIZ(str).LIZJ) != null) {
                String str3 = c1ccf.LIZLLL;
                listener.onPluginReady(str, c1ccf.LIZLLL(), id, str3);
                LJIILIIL(str, id, str3);
                return;
            }
            return;
        }
        String str4 = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[Bind] plugin not ready, id: ");
        sb2.append(id);
        BdpLogger.i(str4, StringBuilderCache.release(sb2));
    }

    public final void LJIIJJI(int i, String str) {
        Boolean boolValueOf;
        ITTWebPluginManager iTTWebPluginManager;
        C1CCF c1ccf;
        TTWebPluginHolderMap tTWebPluginHolderMap = this.LJIIIZ;
        String id = TTVideoPreCreateSurface.INSTANCE.getPluginId(i);
        tTWebPluginHolderMap.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        TTWebPluginHolderMap.PluginHolder pluginHolderRemove = tTWebPluginHolderMap.LIZIZ.remove(id);
        String str2 = this.LIZ;
        Object[] objArr = new Object[3];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PreCreatePlugin] destroy plugin, requestId: ");
        sb.append(i);
        sb.append(", scene: ");
        sb.append(str);
        sb.append(", holder: ");
        sb.append(pluginHolderRemove);
        sb.append(", holder plugin used: ");
        if (pluginHolderRemove != null && (c1ccf = pluginHolderRemove.LIZJ) != null) {
            boolValueOf = Boolean.valueOf(c1ccf.LJI);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        objArr[0] = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("unused plugin size: ");
        sb2.append(this.LJFF.size());
        sb2.append(", unused global plugin size: ");
        sb2.append(LJIILJJIL.size());
        objArr[1] = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("current plugin size: ");
        sb3.append(LJIIL);
        sb3.append(", max allow size: ");
        sb3.append(LJIILIIL);
        objArr[2] = StringBuilderCache.release(sb3);
        BdpLogger.i(str2, objArr);
        LJIIIZ("destroyPreCreatePlugin");
        if (pluginHolderRemove != null) {
            pluginHolderRemove.LJI();
        }
        if (i > 0 && (iTTWebPluginManager = this.LJ) != null) {
            iTTWebPluginManager.destroyPreCreatePlugin(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0246 A[PHI: r13
      0x0246: PHI (r13v1 X.1CCE) = (r13v0 X.1CCE), (r13v3 X.1CCE) binds: [B:75:0x022e, B:77:0x0236] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0262  */
    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIIIZZ(java.lang.String r16, com.tt.miniapp.component.nativeview.api.VideoModelWrap r17) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebNativeComponentPluginManager.LJIIIIZZ(java.lang.String, com.tt.miniapp.component.nativeview.api.VideoModelWrap):java.lang.String");
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager
    public final void LJFF(String id, C1CCK surfaceCallback, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(surfaceCallback, "surfaceCallback");
        LJIILL(id, surfaceCallback, str, false);
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager
    public final void LJII(String id, View gestureView, EmbedMap.AnonymousClass2 surfaceCallback) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(gestureView, "gestureView");
        Intrinsics.checkNotNullParameter(surfaceCallback, "surfaceCallback");
        this.LJIIIZ.LIZ(id).LIZLLL(surfaceCallback, gestureView, false);
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager
    public final void LJ(String id, View component, InterfaceC1796710wkM interfaceC1796710wkM) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(component, "component");
        TTWebPluginHolderMap.PluginHolder pluginHolderLIZ = this.LJIIIZ.LIZ(id);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindView, id:");
        sb.append(pluginHolderLIZ.LIZ);
        BdpLogger.i("TTWebPluginHolderMap", StringBuilderCache.release(sb));
        pluginHolderLIZ.LJI = component;
        pluginHolderLIZ.LJIIIZ = interfaceC1796710wkM;
        pluginHolderLIZ.LJ();
    }

    public final void LJIILIIL(String id, String str, String str2) {
        int iIntValue;
        C1CCF c1ccf;
        C1CCF c1ccf2;
        C1CCF c1ccf3;
        if (!Intrinsics.areEqual(id, str)) {
            Integer requestId = TTVideoPreCreateSurface.INSTANCE.getRequestId(id);
            if (requestId != null) {
                iIntValue = requestId.intValue();
            } else {
                iIntValue = -1;
            }
            String str3 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[PreCreatePlugin] remove used pre create plugin, request id: ");
            sb.append(iIntValue);
            sb.append(',');
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("is in unused queue: ");
            sb2.append(this.LJFF.contains(Integer.valueOf(iIntValue)));
            sb2.append(", queue size: ");
            sb2.append(this.LJFF.size());
            BdpLogger.i(str3, StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
            LJIILLIIL(iIntValue);
            HashMap<String, TTWebPluginHolderMap.PluginHolder> map = this.LJIIIZ.LIZIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, TTWebPluginHolderMap.PluginHolder> entry : map.entrySet()) {
                C1CCF c1ccf4 = entry.getValue().LIZJ;
                if (c1ccf4 != null && c1ccf4.LJ && (c1ccf2 = entry.getValue().LIZJ) != null && !c1ccf2.LJFF && (c1ccf3 = entry.getValue().LIZJ) != null && !c1ccf3.LJIIL) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Set setEntrySet = linkedHashMap.entrySet();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((Map.Entry) it.next()).getValue());
            }
            if (arrayList.size() > 1) {
                VideoReporter.Companion.reportSurfaceError(7, String.valueOf(arrayList.size()), null);
            }
            TTWebPluginHolderMap tTWebPluginHolderMap = this.LJIIIZ;
            tTWebPluginHolderMap.getClass();
            Intrinsics.checkNotNullParameter(id, "id");
            TTWebPluginHolderMap.PluginHolder pluginHolder = tTWebPluginHolderMap.LIZIZ.get(id);
            if (pluginHolder != null && (c1ccf = pluginHolder.LIZJ) != null) {
                c1ccf.LJFF = true;
            }
            LIZJ(str2);
        }
    }

    public final void LJIILJJIL(String str, C1CCE c1cce, String str2, String str3) {
        this.LJI.put(str2, Boolean.TRUE);
        this.LJII.put(str2, str);
        InterfaceC2230551CBu interfaceC2230551CBu = this.LJIIIIZZ.get(str2);
        if (interfaceC2230551CBu != null) {
            interfaceC2230551CBu.onPluginReady(str, c1cce, str2, str3);
            LJIILIIL(str, str2, str3);
        }
    }

    public final void LJIILL(String str, C1CCK c1cck, String str2, boolean z) {
        String str3;
        Boolean boolValueOf;
        HashSet<String> hashSet;
        TTWebPluginHolderMap.PluginHolder pluginHolderLIZ = this.LJIIIZ.LIZ(str);
        String str4 = this.LIZ;
        Object[] objArr = new Object[2];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BindSurface] id: ");
        sb.append(str);
        sb.append(", type: ");
        sb.append(str2);
        sb.append(", notifyDestroy: ");
        sb.append(z);
        objArr[0] = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("plugin id: ");
        C1CCF c1ccf = pluginHolderLIZ.LIZJ;
        if (c1ccf != null) {
            str3 = c1ccf.LIZIZ;
        } else {
            str3 = null;
        }
        sb2.append(str3);
        sb2.append(", isPreCreate: ");
        C1CCF c1ccf2 = pluginHolderLIZ.LIZJ;
        if (c1ccf2 != null) {
            boolValueOf = Boolean.valueOf(c1ccf2.LJ);
        } else {
            boolValueOf = null;
        }
        sb2.append(boolValueOf);
        objArr[1] = StringBuilderCache.release(sb2);
        BdpLogger.i(str4, objArr);
        pluginHolderLIZ.LIZLLL(c1cck, null, z);
        try {
            if (Intrinsics.areEqual(str2, UGCMonitor.TYPE_VIDEO) && !this.LIZIZ.contains(str)) {
                Iterator<WeakReference<BdpTTWebNativeComponentPluginManager>> it = LJIIJJI.iterator();
                while (it.hasNext()) {
                    BdpTTWebNativeComponentPluginManager bdpTTWebNativeComponentPluginManager = it.next().get();
                    if (bdpTTWebNativeComponentPluginManager != null && (hashSet = bdpTTWebNativeComponentPluginManager.LIZIZ) != null && hashSet.contains(str)) {
                        VideoReporter.Companion.reportSurfaceError(5, "plugin error", this.LIZJ);
                    }
                }
                VideoReporter.Companion.reportSurfaceError(4, "embed-id is not exist", this.LIZJ);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ttw.bdp63", "per1bisurv", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
