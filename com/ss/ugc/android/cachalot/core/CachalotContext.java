package com.ss.ugc.android.cachalot.core;

import X.C0Z77;
import X.C0Z7H;
import X.C0Z99;
import X.C0Z9A;
import X.C0Z9E;
import X.C0ZET;
import X.InterfaceC894400Yw7;
import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.ugc.android.cachalot.core.ab.CachalotEventPostConcurrentExp;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CachalotContext {
    public final C0ZET LIZ;
    public final String LIZIZ;
    public final Context LIZJ;
    public final String LIZLLL;
    public final RenderPipelineManager.IContext LJ;
    public C0Z7H LJFF;
    public final C0Z99 LJI;
    public final C0Z9A LJII;
    public Function1<? super Runnable, Unit> LJIIIIZZ;
    public boolean LJIIIZ;
    public C0Z77 LJIIJ;

    public final <T> T LIZLLL(Class<T> providerClass) {
        Intrinsics.checkNotNullParameter(providerClass, "providerClass");
        C0Z99 c0z99 = this.LJI;
        c0z99.getClass();
        C0Z9E c0z9e = (C0Z9E) ((LinkedHashMap) c0z99.LIZ).get(providerClass);
        if (c0z9e == null) {
            return null;
        }
        return (T) c0z9e.provideInstance();
    }

    public final Object LJFF(String paramKey) {
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        C0Z99 c0z99 = this.LJI;
        c0z99.getClass();
        return ((LinkedHashMap) c0z99.LIZJ).get(paramKey);
    }

    public final void LJI(Object event) {
        Set set;
        Intrinsics.checkNotNullParameter(event, "event");
        C0Z9A c0z9a = this.LJII;
        c0z9a.getClass();
        Class<?> cls = event.getClass();
        if (((Boolean) CachalotEventPostConcurrentExp.LIZ.getValue()).booleanValue()) {
            try {
                Set set2 = (Set) ((HashMap) c0z9a.LIZ).get(cls);
                if (set2 != null && (set = CollectionsKt___CollectionsKt.toSet(set2)) != null) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC894400Yw7) it.next()).onEvent(event);
                    }
                    return;
                }
                return;
            } catch (ConcurrentModificationException e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.cac.co.CachalotEventBus", "po", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
                if (!((Boolean) CachalotALog.LIZ.getValue()).booleanValue()) {
                    EnsureManager.ensureNotReachHere(e);
                    return;
                }
                throw e;
            }
        }
        Set set3 = (Set) ((HashMap) c0z9a.LIZ).get(cls);
        if (set3 != null) {
            Iterator it2 = set3.iterator();
            while (it2.hasNext()) {
                ((InterfaceC894400Yw7) it2.next()).onEvent(event);
            }
        }
    }

    public final void LIZJ(String paramKey, Object obj) {
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        if (obj == null) {
            return;
        }
        C0Z99 c0z99 = this.LJI;
        c0z99.getClass();
        c0z99.LIZJ.put(paramKey, obj);
    }

    @Deprecated(message = "Add params with key is recommended.")
    public final <T> void LIZIZ(Class<T> clazz, final Function0<? extends T> provider) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(provider, "provider");
        C0Z99 c0z99 = this.LJI;
        c0z99.getClass();
        C0Z9E c0z9e = (C0Z9E) ((LinkedHashMap) c0z99.LIZ).get(clazz);
        if (c0z9e != null) {
            c0z9e.release();
        }
        c0z99.LIZ.put(clazz, new C0Z9E<Object>() { // from class: X.0Z9C
            @Override // X.C0Z9E
            public final void release() {
            }

            @Override // X.C0Z9E
            public final Object provideInstance() {
                return provider.invoke();
            }
        });
    }

    public final <T> T LJ(Class<T> providerClass, String paramKey) {
        C0Z9E c0z9e;
        Intrinsics.checkNotNullParameter(providerClass, "providerClass");
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        C0Z99 c0z99 = this.LJI;
        c0z99.getClass();
        Map map = (Map) ((LinkedHashMap) c0z99.LIZIZ).get(providerClass);
        if (map == null || (c0z9e = (C0Z9E) map.get(paramKey)) == null) {
            return null;
        }
        return (T) c0z9e.provideInstance();
    }

    public final <T> void LJII(Class<T> clazz, InterfaceC894400Yw7<T> callback) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0Z9A c0z9a = this.LJII;
        c0z9a.getClass();
        Set linkedHashSet = (Set) ((HashMap) c0z9a.LIZ).get(clazz);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            ((HashMap) c0z9a.LIZ).put(clazz, linkedHashSet);
        }
        linkedHashSet.add(callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Add params with key is recommended.")
    public final <T> void LIZ(Class<T> clazz, String paramKey, final Function0<? extends T> provider) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        Intrinsics.checkNotNullParameter(provider, "provider");
        C0Z99 c0z99 = this.LJI;
        c0z99.getClass();
        Object linkedHashMap = ((LinkedHashMap) c0z99.LIZIZ).get(clazz);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            c0z99.LIZIZ.put(clazz, linkedHashMap);
        }
        Map map = (Map) linkedHashMap;
        C0Z9E c0z9e = (C0Z9E) map.get(paramKey);
        if (c0z9e != null) {
            c0z9e.release();
        }
        map.put(paramKey, new C0Z9E<Object>() { // from class: X.0Z9D
            @Override // X.C0Z9E
            public final void release() {
            }

            @Override // X.C0Z9E
            public final Object provideInstance() {
                return provider.invoke();
            }
        });
    }

    public CachalotContext(C0ZET cachalot, String containerName, Context context) {
        Intrinsics.checkNotNullParameter(cachalot, "cachalot");
        Intrinsics.checkNotNullParameter(containerName, "containerName");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = cachalot;
        this.LIZIZ = containerName;
        this.LIZJ = context;
        String str = cachalot.LIZ;
        this.LIZLLL = str;
        this.LJ = RenderPipelineManager.INSTANCE.build(str, containerName);
        this.LJFF = new C0Z7H() { // from class: X.0Z9F
            @Override // X.C0Z7H
            public final boolean isViewValid() {
                return true;
            }
        };
        this.LJI = new C0Z99();
        this.LJII = new C0Z9A();
        this.LJIIIIZZ = AFLambdaS369S0000000_15.get$arr$(272);
        this.LJIIJ = new C0Z77() { // from class: X.0Z9B
            @Override // X.C0Z77
            public final C0Z7B VS() {
                return null;
            }

            @Override // X.C0Z77
            public final void WG(DmtStatusView dmtStatusView) {
            }

            @Override // X.C0Z77
            public final CachalotAsyncConfig<FeedStructModel> Xg() {
                return null;
            }

            @Override // X.C0Z77
            public final int tQ() {
                return 0;
            }

            @Override // X.C0Z77
            public final int vL() {
                return 1;
            }

            @Override // X.C0Z77
            public final int eu(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                return -1;
            }
        };
    }
}
