package com.bytedance.locallife.tempo2.vmruntime.impl;

import X.C1516910pT4;
import X.C1516920pT5;
import X.C1869390yda;
import X.C1869490ydk;
import X.C1874110ylC;
import X.C1874120ylD;
import X.C1874130ylE;
import X.InterfaceC1521090pZo;
import X.InterfaceC1869540ydp;
import X.InterfaceC1869550ydq;
import X.InterfaceC1869560ydr;
import X.InterfaceC1869570yds;
import X.InterfaceC1874140ylF;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray;
import com.bytedance.vmsdk.worker.IWorkerCallback;
import com.bytedance.vmsdk.worker.InitParams;
import com.bytedance.vmsdk.worker.JsWorker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class VMRuntimeInstanceImpl implements InterfaceC1869540ydp {
    public JsWorker LIZ;
    public JSModuleManager LIZIZ;
    public InterfaceC1869550ydq LIZLLL;
    public InterfaceC1869570yds LJFF;
    public String LJIIIZ;
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final AtomicInteger LJ = new AtomicInteger(0);
    public final CopyOnWriteArrayList<C1874130ylE> LJI = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<Function0<Unit>> LJII = new CopyOnWriteArrayList<>();
    public final Map<String, InterfaceC1521090pZo> LJIIIIZZ = new ConcurrentHashMap();

    public enum ItemType {
        METHOD,
        MSG
    }

    @Override // X.InterfaceC1869540ydp
    public final String getContainerID() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1869540ydp
    public final boolean LJFF() {
        return this.LIZJ.get();
    }

    public final boolean LJIILIIL() {
        if (this.LJ.get() != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1869540ydp
    public final void destroy() {
        if (this.LJ.compareAndSet(0, 1)) {
            InterfaceC1869550ydq interfaceC1869550ydq = this.LIZLLL;
            if (interfaceC1869550ydq != null) {
                List<C1874110ylC> listLIZ = interfaceC1869550ydq.LIZ();
                if (listLIZ == null) {
                    listLIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                if (!LJIIIZ(listLIZ, new ALambdaS868S0100000_37(this, 262), false)) {
                    LJIIIIZZ();
                    return;
                }
                return;
            }
            LJIIIIZZ();
        }
    }

    public final void LJIIIIZZ() {
        this.LJ.set(2);
        Iterator<Function0<Unit>> it = this.LJII.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        this.LJII.clear();
        Iterator it2 = ((ConcurrentHashMap) this.LJIIIIZZ).entrySet().iterator();
        while (it2.hasNext()) {
            ((InterfaceC1521090pZo) ((Map.Entry) it2.next()).getValue()).release();
        }
        ((ConcurrentHashMap) this.LJIIIIZZ).clear();
        this.LJI.clear();
        this.LIZJ.set(false);
        JsWorker jsWorker = this.LIZ;
        if (jsWorker != null) {
            jsWorker.terminate();
        }
        this.LIZ = null;
        this.LJFF = null;
    }

    @Override // X.InterfaceC1869540ydp
    public final void LJ(C1869490ydk errorMsgCallback) {
        Intrinsics.checkNotNullParameter(errorMsgCallback, "errorMsgCallback");
        this.LJFF = errorMsgCallback;
    }

    @Override // X.InterfaceC1869540ydp
    public final void LIZIZ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LJII.contains(callback)) {
            this.LJII.add(callback);
        }
    }

    @Override // X.InterfaceC1869540ydp
    public final boolean LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!this.LIZJ.get()) {
            this.LJI.add(new C1874130ylE(ItemType.MSG, msg, null, null));
            return false;
        }
        return LJIIJ(msg, false);
    }

    @Override // X.InterfaceC1869540ydp
    public final boolean LJII(C1874110ylC function) {
        Intrinsics.checkNotNullParameter(function, "function");
        if (LJIILIIL()) {
            return false;
        }
        if (!this.LIZJ.get()) {
            this.LJI.add(new C1874130ylE(ItemType.METHOD, function.LIZIZ, function.LIZJ, function.LIZ));
            return false;
        }
        return LJIIIZ(CollectionsKt__CollectionsJVMKt.listOf(function), null, true);
    }

    public final void LJIILJJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZ != null) {
            return;
        }
        JSModuleManager jSModuleManager = new JSModuleManager(context);
        InitParams.Builder builder = new InitParams.Builder();
        builder.withEngineType(JsWorker.EngineType.QUICKJS);
        builder.withJSModuleManager(jSModuleManager);
        builder.withBizName("tempo2");
        JsWorker jsWorker = new JsWorker(builder.build());
        jsWorker.setOnErrorCallback(new IWorkerCallback() { // from class: com.bytedance.locallife.tempo2.vmruntime.impl.VMRuntimeInstanceImpl$init$jSWorker$1$1
            @Override // com.bytedance.vmsdk.worker.IWorkerCallback
            public final void execute(String str) {
                this.LIZ.LJIIL(100, str);
            }
        });
        this.LIZ = jsWorker;
        this.LIZIZ = jSModuleManager;
        this.LJ.set(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIJJI(java.util.List r12) {
        /*
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r12, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r12.iterator()
        Lf:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L3c
            java.lang.Object r2 = r3.next()
            X.0ylC r2 = (X.C1874110ylC) r2
            java.lang.String r0 = r2.LIZ
            if (r0 == 0) goto L36
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            r0 = 95
            r1.append(r0)
            java.lang.String r0 = r2.LIZIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r0 != 0) goto L38
        L36:
            java.lang.String r0 = r2.LIZIZ
        L38:
            r4.add(r0)
            goto Lf
        L3c:
            java.lang.String r5 = ","
            r6 = 0
            r8 = 0
            r11 = 62
            r7 = r6
            r9 = r6
            r10 = r6
            r12 = r6
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.vmruntime.impl.VMRuntimeInstanceImpl.LJIIJJI(java.util.List):java.lang.String");
    }

    public final void LJIILL(InterfaceC1874140ylF bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        if (this.LIZIZ == null || LJIILIIL()) {
            return;
        }
        String strLIZIZ = bridge.LIZIZ();
        InterfaceC1521090pZo interfaceC1521090pZo = (InterfaceC1521090pZo) ((ConcurrentHashMap) this.LJIIIIZZ).get(strLIZIZ);
        if (interfaceC1521090pZo != null) {
            interfaceC1521090pZo.release();
        }
        JSModuleManager jSModuleManager = null;
        if (bridge instanceof InterfaceC1521090pZo) {
            ((ConcurrentHashMap) this.LJIIIIZZ).put(strLIZIZ, bridge);
            JSModuleManager jSModuleManager2 = this.LIZIZ;
            if (jSModuleManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("jSModuleManager");
            } else {
                jSModuleManager = jSModuleManager2;
            }
            Class<? extends JSModule> clsLIZ = bridge.LIZ();
            Intrinsics.checkNotNull(clsLIZ, "null cannot be cast to non-null type java.lang.Class<out com.bytedance.vmsdk.jsbridge.JSModule>");
            jSModuleManager.registerModule(strLIZIZ, clsLIZ, bridge.getParams());
            return;
        }
        JSModuleManager jSModuleManager3 = this.LIZIZ;
        if (jSModuleManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jSModuleManager");
        } else {
            jSModuleManager = jSModuleManager3;
        }
        Class<? extends JSModule> clsLIZ2 = bridge.LIZ();
        Intrinsics.checkNotNull(clsLIZ2, "null cannot be cast to non-null type java.lang.Class<out com.bytedance.vmsdk.jsbridge.JSModule>");
        jSModuleManager.registerModule(strLIZIZ, clsLIZ2, bridge.getParams());
    }

    public final JavaOnlyArray LJIILLIIL(List<? extends Object> list) {
        if (list == null) {
            return new JavaOnlyArray();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Object objLJ : list) {
            if (!(objLJ instanceof Number) && !(objLJ instanceof String) && !(objLJ instanceof Boolean) && !(objLJ instanceof byte[])) {
                if (objLJ instanceof Map) {
                    C1516920pT5.LIZ.getClass();
                    objLJ = C1516910pT4.LJFF((Map) objLJ);
                } else if (objLJ instanceof List) {
                    C1516920pT5.LIZ.getClass();
                    objLJ = C1516910pT4.LJ((List) objLJ);
                } else {
                    if (objLJ != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("UnSupport type params:");
                        sb.append(objLJ);
                        LJIIL(101, StringBuilderCache.release(sb));
                    }
                    objLJ = null;
                }
            }
            arrayList.add(objLJ);
        }
        return JavaOnlyArray.from(arrayList);
    }

    public final void LJIIL(int i, String str) {
        InterfaceC1869570yds interfaceC1869570yds = this.LJFF;
        if (interfaceC1869570yds != null) {
            if (str == null) {
                str = "unknown error";
            }
            interfaceC1869570yds.LIZ(i, str);
        }
    }

    @Override // X.InterfaceC1869540ydp
    public final boolean LIZJ(Map<String, ? extends Object> propertiesMap, InterfaceC1869560ydr interfaceC1869560ydr) {
        Intrinsics.checkNotNullParameter(propertiesMap, "propertiesMap");
        if (LJIILIIL()) {
            return false;
        }
        JsWorker jsWorker = this.LIZ;
        if (jsWorker != null && jsWorker.isRunning()) {
            C1516920pT5.LIZ.getClass();
            jsWorker.setGlobalProperties(C1516910pT4.LJFF(propertiesMap));
            if (interfaceC1869560ydr != null) {
                interfaceC1869560ydr.LIZ(null);
            }
            return true;
        }
        if (interfaceC1869560ydr == null) {
            return false;
        }
        interfaceC1869560ydr.LIZ(new IllegalStateException("not init or in running state"));
        return false;
    }

    public final boolean LJIIJ(String str, boolean z) {
        if (LJIILIIL()) {
            return false;
        }
        JsWorker jsWorker = this.LIZ;
        if (jsWorker != null && jsWorker.isRunning()) {
            jsWorker.postMessage(str);
            return true;
        }
        if (z) {
            LJIIL(104, "not init or running");
        }
        return false;
    }

    @Override // X.InterfaceC1869540ydp
    public final void LJI(List<C1874110ylC> function, Function1<? super Throwable, Unit> finishCallback) {
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(finishCallback, "finishCallback");
        if (LJIILIIL()) {
            finishCallback.invoke(new IllegalStateException("vm has been destroyed"));
        } else if (!this.LIZJ.get()) {
            finishCallback.invoke(new IllegalStateException("in wrong state,method not register"));
        } else if (!LJIIIZ(function, new ALambdaS835S0100000_4(finishCallback, (Function1<? super Throwable, Unit>) 98), false)) {
            finishCallback.invoke(new IllegalStateException("js worker not running!"));
        }
    }

    public final boolean LJIIIZ(final List list, Function0 function0, boolean z) {
        final JsWorker jsWorker = this.LIZ;
        if (jsWorker != null) {
            if (!jsWorker.isRunning()) {
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("worker not running,methods:");
                    sb.append(LJIIJJI(list));
                    LJIIL(101, StringBuilderCache.release(sb));
                }
                return false;
            }
            jsWorker.postOnJSRunner(new Runnable() { // from class: com.bytedance.locallife.tempo2.vmruntime.impl.VMRuntimeInstanceImpl$doInvokeJSFunctions$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z2;
                    List<C1874110ylC> list2 = list;
                    JsWorker jsWorker2 = jsWorker;
                    VMRuntimeInstanceImpl vMRuntimeInstanceImpl = this;
                    for (C1874110ylC c1874110ylC : list2) {
                        C1869390yda.LIZ("VMRuntimeLog", new ALambdaS868S0100000_37(c1874110ylC, 263));
                        String str = c1874110ylC.LIZ;
                        if (str != null && str.length() != 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            jsWorker2.invokeJavaScriptFunction(c1874110ylC.LIZIZ, vMRuntimeInstanceImpl.LJIILLIIL(c1874110ylC.LIZJ), 'v', false);
                        } else {
                            jsWorker2.invokeJavaScriptModule(c1874110ylC.LIZ, c1874110ylC.LIZIZ, vMRuntimeInstanceImpl.LJIILLIIL(c1874110ylC.LIZJ), 'v');
                        }
                    }
                }
            });
            if (function0 != null) {
                function0.invoke();
                return true;
            }
            return true;
        }
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("jsWorker not init,methodName:");
            sb2.append(LJIIJJI(list));
            LJIIL(101, StringBuilderCache.release(sb2));
        }
        return false;
    }

    @Override // X.InterfaceC1869540ydp
    public final boolean LIZLLL(String jsRawStr, String containerId, String str, Map<String, ? extends Object> map, List<C1874110ylC> list, InterfaceC1869550ydq interfaceC1869550ydq) {
        String str2;
        Intrinsics.checkNotNullParameter(jsRawStr, "jsRawStr");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        boolean z = false;
        if (LJIILIIL() || this.LIZJ.get()) {
            return false;
        }
        this.LJIIIZ = containerId;
        JsWorker jsWorker = this.LIZ;
        if (jsWorker == null || !jsWorker.isRunning()) {
            return false;
        }
        if (map != null && (!map.isEmpty())) {
            z = true;
        }
        if (z) {
            LIZJ(map, null);
        }
        jsWorker.evaluateJavaScript(jsRawStr, str);
        this.LIZLLL = interfaceC1869550ydq;
        if (list != null) {
            LJIIIZ(list, null, true);
        }
        this.LIZJ.set(true);
        JsWorker jsWorker2 = this.LIZ;
        if (jsWorker2 != null && jsWorker2.isRunning()) {
            Iterator<C1874130ylE> it = this.LJI.iterator();
            while (it.hasNext()) {
                C1874130ylE next = it.next();
                int i = C1874120ylD.LIZ[next.LIZ.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        LJIIJ(next.LIZIZ, true);
                    }
                } else {
                    Object obj = next.LIZLLL;
                    if (obj instanceof String) {
                        str2 = (String) obj;
                    } else {
                        str2 = null;
                    }
                    LJIIIZ(CollectionsKt__CollectionsJVMKt.listOf(new C1874110ylC(str2, next.LIZIZ, next.LIZJ)), null, true);
                }
            }
        }
        return true;
    }
}
