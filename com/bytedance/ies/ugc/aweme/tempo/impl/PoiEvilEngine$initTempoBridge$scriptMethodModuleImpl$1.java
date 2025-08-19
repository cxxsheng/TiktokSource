package com.bytedance.ies.ugc.aweme.tempo.impl;

import X.AbstractC1869050yd2;
import X.C1868210ybg;
import X.C1869060yd3;
import X.InterfaceC1869070yd4;
import android.view.View;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker;
import com.bytedance.ies.ugc.aweme.script.core.method.buildin.AbsScriptMethodModule;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiEvilEngine$initTempoBridge$scriptMethodModuleImpl$1 extends AbsScriptMethodModule {
    public final /* synthetic */ Class<? extends AbstractC1869050yd2> $clazz;
    public final /* synthetic */ Object[] $initParams;
    public final /* synthetic */ LogMonitor $logMonitor;
    public AbstractC1869050yd2 delegate;

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public String name() {
        String strName;
        AbstractC1869050yd2 abstractC1869050yd2 = this.delegate;
        if (abstractC1869050yd2 == null || (strName = abstractC1869050yd2.name()) == null) {
            return "";
        }
        return strName;
    }

    @Override // com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule
    public void loadModule() {
        Map<String, InterfaceC1869070yd4> methods;
        initDelegate();
        AbstractC1869050yd2 abstractC1869050yd2 = this.delegate;
        if (abstractC1869050yd2 != null && (methods = abstractC1869050yd2.getMethods()) != null && (r3 = methods.entrySet().iterator()) != null) {
            for (final Map.Entry<String, InterfaceC1869070yd4> entry : methods.entrySet()) {
                registerMethod(entry.getKey(), new AbsScriptModuleMethodInvoker() { // from class: com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilEngine$initTempoBridge$scriptMethodModuleImpl$1$loadModule$1$1
                    @Override // com.bytedance.ies.ugc.aweme.script.core.method.AbsScriptModuleMethodInvoker
                    public Object invoke(List<?> list) {
                        Map<String, ? extends Object> mapEmptyMap;
                        View view;
                        AbstractC1869050yd2 abstractC1869050yd22 = this.this$0.delegate;
                        if (abstractC1869050yd22 != null) {
                            C1869060yd3 c1869060yd3 = new C1869060yd3();
                            PoiEvilEngine$initTempoBridge$scriptMethodModuleImpl$1 poiEvilEngine$initTempoBridge$scriptMethodModuleImpl$1 = this.this$0;
                            C1868210ybg c1868210ybg = poiEvilEngine$initTempoBridge$scriptMethodModuleImpl$1.hostInfo;
                            if (c1868210ybg == null || (mapEmptyMap = c1868210ybg.LJ) == null) {
                                mapEmptyMap = MapsKt__MapsKt.emptyMap();
                            }
                            Intrinsics.checkNotNullParameter(mapEmptyMap, "<set-?>");
                            c1869060yd3.LIZ = mapEmptyMap;
                            C1868210ybg c1868210ybg2 = poiEvilEngine$initTempoBridge$scriptMethodModuleImpl$1.hostInfo;
                            if (c1868210ybg2 != null) {
                                view = c1868210ybg2.LIZIZ;
                            } else {
                                view = null;
                            }
                            c1869060yd3.LIZIZ = view;
                            abstractC1869050yd22.setHostInfo(c1869060yd3);
                        }
                        Object objLIZ = entry.getValue().LIZ(list);
                        Intrinsics.checkNotNullExpressionValue(objLIZ, "invoke(...)");
                        return objLIZ;
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:4:0x0008, B:6:0x000b, B:8:0x0014, B:10:0x0018, B:11:0x001f, B:13:0x0029, B:14:0x0047, B:12:0x0022), top: B:22:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initDelegate() {
        /*
            r10 = this;
            java.lang.Object[] r4 = r10.$initParams
            java.lang.Class<? extends X.0yd2> r5 = r10.$clazz
            r9 = 1
            r8 = 0
            if (r4 == 0) goto L22
            int r0 = r4.length     // Catch: java.lang.Throwable -> L52
            if (r0 == 0) goto L22
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L52
            r3.<init>()     // Catch: java.lang.Throwable -> L52
            int r2 = r4.length     // Catch: java.lang.Throwable -> L52
            r1 = 0
        L12:
            if (r1 >= r2) goto L29
            r0 = r4[r1]     // Catch: java.lang.Throwable -> L52
            if (r0 == 0) goto L1f
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> L52
            r3.add(r0)     // Catch: java.lang.Throwable -> L52
        L1f:
            int r1 = r1 + 1
            goto L12
        L22:
            java.lang.Object r0 = r5.newInstance()     // Catch: java.lang.Throwable -> L52
            X.0yd2 r0 = (X.AbstractC1869050yd2) r0     // Catch: java.lang.Throwable -> L52
            goto L47
        L29:
            java.lang.Class[] r0 = new java.lang.Class[r8]     // Catch: java.lang.Throwable -> L52
            java.lang.Object[] r1 = r3.toArray(r0)     // Catch: java.lang.Throwable -> L52
            java.lang.Class[] r1 = (java.lang.Class[]) r1     // Catch: java.lang.Throwable -> L52
            int r0 = r1.length     // Catch: java.lang.Throwable -> L52
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)     // Catch: java.lang.Throwable -> L52
            java.lang.Class[] r0 = (java.lang.Class[]) r0     // Catch: java.lang.Throwable -> L52
            java.lang.reflect.Constructor r1 = r5.getDeclaredConstructor(r0)     // Catch: java.lang.Throwable -> L52
            int r0 = r4.length     // Catch: java.lang.Throwable -> L52
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r4, r0)     // Catch: java.lang.Throwable -> L52
            java.lang.Object r0 = r1.newInstance(r0)     // Catch: java.lang.Throwable -> L52
            X.0yd2 r0 = (X.AbstractC1869050yd2) r0     // Catch: java.lang.Throwable -> L52
        L47:
            r0.loadModule()     // Catch: java.lang.Throwable -> L52
            r10.delegate = r0     // Catch: java.lang.Throwable -> L52
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L52
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L52
            goto L65
        L52:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.u.aw.tem1.im.PoiEvilEngine$initTempoBridge$scriptMethodModuleImpl$1"
            java.lang.String r0 = "initDelegate"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L65:
            com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor r5 = r10.$logMonitor
            java.lang.Class<? extends X.0yd2> r7 = r10.$clazz
            java.lang.Throwable r6 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r6 == 0) goto Laf
            if (r5 == 0) goto Laf
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Bridge["
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = "]实例化失败，原因是："
            r1.append(r0)
            java.lang.String r0 = android.util.Log.getStackTraceString(r6)
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 2
            android.util.Pair[] r3 = new android.util.Pair[r0]
            android.util.Pair r2 = new android.util.Pair
            java.lang.String r1 = r7.getName()
            java.lang.String r0 = "name"
            r2.<init>(r0, r1)
            r3[r8] = r2
            android.util.Pair r2 = new android.util.Pair
            java.lang.String r1 = "reason"
            java.lang.String r0 = android.util.Log.getStackTraceString(r6)
            r2.<init>(r1, r0)
            r3[r9] = r2
            r0 = -600(0xfffffffffffffda8, float:NaN)
            r5.logTempoBridgeError(r0, r4, r3)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilEngine$initTempoBridge$scriptMethodModuleImpl$1.initDelegate():void");
    }

    public PoiEvilEngine$initTempoBridge$scriptMethodModuleImpl$1(Object[] objArr, Class<? extends AbstractC1869050yd2> cls, LogMonitor logMonitor) {
        this.$initParams = objArr;
        this.$clazz = cls;
        this.$logMonitor = logMonitor;
    }
}
