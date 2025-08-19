package com.ss.android.ugc.pendant.atom.impl;

import X.AbstractC1127720fLL;
import X.C1102220egD;
import X.C1127460fKv;
import X.C1127670fLG;
import X.C1127740fLN;
import X.C1127760fLP;
import X.C1127910fLe;
import X.C1127960fLj;
import X.C1127970fLk;
import X.InterfaceC1126160fIp;
import X.InterfaceC1126520fJP;
import X.InterfaceC1127730fLM;
import Y.AObjectS81S0200000_25;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.event.TeenageModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes19.dex */
public final class BaseTriggerService implements InterfaceC1126520fJP {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(872));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(583));
    public final C1127740fLN LIZJ = new C1127740fLN(new HashMap());
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(584));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(947));

    @Override // X.InterfaceC1126520fJP
    public final C1127740fLN LIZJ() {
        return this.LIZJ;
    }

    public final HashMap<String, ArrayList<InterfaceC1126160fIp>> LJII() {
        return (HashMap) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1126520fJP
    public final Object LIZLLL() {
        HashMap<String, Object> map = this.LIZJ.LIZIZ;
        if (map.containsKey("SkylightEvent")) {
            return map.get("SkylightEvent");
        }
        return null;
    }

    public BaseTriggerService() {
        LJIIIIZZ(new AbstractC1127720fLL<Boolean>() { // from class: X.0fLH
            public final String c = "TeenagerMode";
            public final String d = "teenTrigger";

            @Override // X.InterfaceC1127730fLM
            public final String getKey() {
                return this.c;
            }

            @Override // X.AbstractC1127720fLL
            public final void LIZJ() {
                EventBusWrapper.register(this);
                Boolean boolValueOf = Boolean.valueOf(TeenModeServiceImpl.LIZ().isTeenModeON());
                boolean zBooleanValue = boolValueOf.booleanValue();
                String str = this.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init onTeenModeChange:");
                sb.append(zBooleanValue);
                C1102220egD.LIZJ(str, StringBuilderCache.release(sb));
                LIZ(boolValueOf);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onTeenModeChange(TeenageModeChangeEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                String str = this.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTeenModeChange:");
                sb.append(event.getStatus());
                C1102220egD.LIZJ(str, StringBuilderCache.release(sb));
                LIZ(Boolean.valueOf(event.getStatus()));
            }
        }, false);
        LJIIIIZZ(new C1127970fLk(), false);
        LJIIIIZZ(new C1127960fLj(), false);
        LJIIIIZZ(new C1127760fLP(), false);
        LJIIIIZZ(new AbstractC1127720fLL<C1127460fKv>() { // from class: X.0fLJ
            public final String c = "SceneEvent";

            @Override // X.InterfaceC1127730fLM
            public final String getKey() {
                return this.c;
            }

            @Override // X.AbstractC1127720fLL
            public final void LIZJ() {
                C1127460fKv currentScene;
                InterfaceC1128020fLp interfaceC1128020fLp = new InterfaceC1128020fLp() { // from class: X.0fLK
                    @Override // X.InterfaceC1128020fLp
                    public final void onActivityDestroyed(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // X.InterfaceC1128020fLp
                    public final void onActivityResume(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // X.InterfaceC1128020fLp
                    public final void onActivityStarted(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // X.InterfaceC1128020fLp
                    public final void LIZ(C1127460fKv c1127460fKv, C1127460fKv c1127460fKv2) {
                        Intrinsics.checkNotNullParameter(c1127460fKv, "new");
                        LIZ(c1127460fKv);
                    }
                };
                ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1101980efp.LIZ;
                Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class));
                if (obj == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getService not found: ");
                    sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class).getQualifiedName());
                    C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
                }
                Object obj2 = null;
                if (!(obj instanceof InterfaceC1128070fLu)) {
                    obj = null;
                }
                InterfaceC1128070fLu interfaceC1128070fLu = (InterfaceC1128070fLu) obj;
                if (interfaceC1128070fLu != null) {
                    interfaceC1128070fLu.LIZ(interfaceC1128020fLp);
                }
                Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class));
                if (obj3 == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getService not found: ");
                    sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class).getQualifiedName());
                    C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb2));
                }
                if (obj3 instanceof InterfaceC1128070fLu) {
                    obj2 = obj3;
                }
                InterfaceC1128070fLu interfaceC1128070fLu2 = (InterfaceC1128070fLu) obj2;
                if (interfaceC1128070fLu2 != null && (currentScene = interfaceC1128070fLu2.getCurrentScene()) != null) {
                    LIZ(currentScene);
                }
            }
        }, false);
        LJIIIIZZ(new C1127670fLG(), false);
        LJIIIIZZ(new AbstractC1127720fLL<C1127910fLe>() { // from class: X.0fLR
            public final String c = "LiveRoomEvent";

            @Override // X.InterfaceC1127730fLM
            public final String getKey() {
                return this.c;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v0, types: [X.0fLT] */
            @Override // X.AbstractC1127720fLL
            public final void LIZJ() {
                C1127910fLe c1127910fLeLIZ;
                ?? r7 = new InterfaceC1127810fLU() { // from class: X.0fLT
                    @Override // X.InterfaceC1127810fLU
                    public final void LIZ(C1127910fLe c1127910fLe) {
                        LIZ(c1127910fLe);
                    }
                };
                ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1101980efp.LIZ;
                Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1127790fLS.class));
                if (obj == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getService not found: ");
                    sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1127790fLS.class).getQualifiedName());
                    C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
                }
                Object obj2 = null;
                if (!(obj instanceof InterfaceC1127790fLS)) {
                    obj = null;
                }
                InterfaceC1127790fLS interfaceC1127790fLS = (InterfaceC1127790fLS) obj;
                if (interfaceC1127790fLS != 0) {
                    interfaceC1127790fLS.LIZIZ(r7);
                }
                Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1127790fLS.class));
                if (obj3 == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getService not found: ");
                    sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1127790fLS.class).getQualifiedName());
                    C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb2));
                }
                if (obj3 instanceof InterfaceC1127790fLS) {
                    obj2 = obj3;
                }
                InterfaceC1127790fLS interfaceC1127790fLS2 = (InterfaceC1127790fLS) obj2;
                if (interfaceC1127790fLS2 != null && (c1127910fLeLIZ = interfaceC1127790fLS2.LIZ()) != null) {
                    LIZ(c1127910fLeLIZ);
                }
            }
        }, true);
    }

    @Override // X.InterfaceC1126520fJP
    public final void LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator it = ((CopyOnWriteArrayList) this.LIZLLL.getValue()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1127730fLM<? extends Object> interfaceC1127730fLM = (InterfaceC1127730fLM) it.next();
            if (key.equals(interfaceC1127730fLM.getKey())) {
                Intrinsics.checkNotNull(interfaceC1127730fLM);
                LJI(interfaceC1127730fLM);
            }
        }
    }

    @Override // X.InterfaceC1126520fJP
    public final void LJ(InterfaceC1126160fIp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.LIZIZ.getValue()) {
            for (Map.Entry<String, ArrayList<InterfaceC1126160fIp>> entry : LJII().entrySet()) {
                if (entry.getValue().contains(listener)) {
                    entry.getValue().remove(listener);
                }
            }
        }
    }

    @Override // X.InterfaceC1126520fJP
    public final void LJFF(InterfaceC1126160fIp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.LIZIZ.getValue()) {
            ArrayList<InterfaceC1126160fIp> arrayList = LJII().get("NuLL_TaG");
            if (arrayList != null) {
                arrayList.add(listener);
            } else {
                ArrayList<InterfaceC1126160fIp> arrayList2 = new ArrayList<>();
                arrayList2.add(listener);
                LJII().put("NuLL_TaG", arrayList2);
            }
        }
    }

    public final void LJI(InterfaceC1127730fLM<? extends Object> trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (trigger.isActive().get()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activeTrigger:");
        sb.append(trigger.getKey());
        C1102220egD.LIZJ("BaseTriggerService", StringBuilderCache.release(sb));
        AObjectS81S0200000_25 aObjectS81S0200000_25 = new AObjectS81S0200000_25(this, trigger, 4);
        ((ConcurrentHashMap) this.LJ.getValue()).put(trigger.getKey(), aObjectS81S0200000_25);
        trigger.LJIIIIZZ(aObjectS81S0200000_25);
        trigger.LJ();
        trigger.isActive().set(true);
    }

    public final void LJIIIIZZ(AbstractC1127720fLL trigger, boolean z) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        ((CopyOnWriteArrayList) this.LIZLLL.getValue()).add(trigger);
        if (z) {
            LJI(trigger);
        }
    }

    @Override // X.InterfaceC1126520fJP
    public final void LIZIZ(List<String> keys, InterfaceC1126160fIp listener) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.LIZIZ.getValue()) {
            for (String str : keys) {
                LIZ(str);
                ArrayList<InterfaceC1126160fIp> arrayList = LJII().get(str);
                if (arrayList != null) {
                    arrayList.add(listener);
                } else {
                    ArrayList<InterfaceC1126160fIp> arrayList2 = new ArrayList<>();
                    arrayList2.add(listener);
                    LJII().put(str, arrayList2);
                }
            }
        }
    }
}
