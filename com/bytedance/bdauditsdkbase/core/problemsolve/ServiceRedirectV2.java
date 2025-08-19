package com.bytedance.bdauditsdkbase.core.problemsolve;

import X.C832730Weq;
import X.InterfaceC832530WeW;
import X.InterfaceC832540WeX;
import android.app.Application;
import android.content.pm.ServiceInfo;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.bdauditsdkbase.TMProcessKillerConfigCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ServiceRedirectV2 implements InterfaceC832530WeW, InterfaceC832540WeX {
    public final Map<String, String> a = MapsKt__MapsKt.mapOf(TuplesKt.to(":main.StubService", "com.bytedance.bdauditsdkbase.stub.p0.StubService"), TuplesKt.to(":main.StubService1", "com.bytedance.bdauditsdkbase.stub.p0.StubService1"), TuplesKt.to(":main.StubService2", "com.bytedance.bdauditsdkbase.stub.p0.StubService2"), TuplesKt.to(":main.StubService3", "com.bytedance.bdauditsdkbase.stub.p0.StubService3"), TuplesKt.to(":main.StubService4", "com.bytedance.bdauditsdkbase.stub.p0.StubService4"), TuplesKt.to(":main.StubService5", "com.bytedance.bdauditsdkbase.stub.p0.StubService5"), TuplesKt.to(":main.StubService6", "com.bytedance.bdauditsdkbase.stub.p0.StubService6"), TuplesKt.to(":main.StubService7", "com.bytedance.bdauditsdkbase.stub.p0.StubService7"), TuplesKt.to(":main.StubService8", "com.bytedance.bdauditsdkbase.stub.p0.StubService8"), TuplesKt.to(":main.StubService9", "com.bytedance.bdauditsdkbase.stub.p0.StubService9"), TuplesKt.to(":main.StubService10", "com.bytedance.bdauditsdkbase.stub.p0.StubService10"), TuplesKt.to(":main.StubService11", "com.bytedance.bdauditsdkbase.stub.p0.StubService11"), TuplesKt.to(":main.StubService12", "com.bytedance.bdauditsdkbase.stub.p0.StubService12"), TuplesKt.to(":main.StubService13", "com.bytedance.bdauditsdkbase.stub.p0.StubService13"), TuplesKt.to(":main.StubService14", "com.bytedance.bdauditsdkbase.stub.p0.StubService14"), TuplesKt.to(":main.StubService15", "com.bytedance.bdauditsdkbase.stub.p0.StubService15"), TuplesKt.to(":main.StubService16", "com.bytedance.bdauditsdkbase.stub.p0.StubService16"), TuplesKt.to(":main.StubService17", "com.bytedance.bdauditsdkbase.stub.p0.StubService17"), TuplesKt.to(":main.StubService18", "com.bytedance.bdauditsdkbase.stub.p0.StubService18"), TuplesKt.to(":main.StubService19", "com.bytedance.bdauditsdkbase.stub.p0.StubService19"), TuplesKt.to(":push.StubService", "com.bytedance.bdauditsdkbase.stub.p1.StubService"), TuplesKt.to(":push.StubService1", "com.bytedance.bdauditsdkbase.stub.p1.StubService1"), TuplesKt.to(":push.StubService2", "com.bytedance.bdauditsdkbase.stub.p1.StubService2"), TuplesKt.to(":push.StubService3", "com.bytedance.bdauditsdkbase.stub.p1.StubService3"), TuplesKt.to(":push.StubService4", "com.bytedance.bdauditsdkbase.stub.p1.StubService4"), TuplesKt.to(":push.StubService5", "com.bytedance.bdauditsdkbase.stub.p1.StubService5"), TuplesKt.to(":push.StubService6", "com.bytedance.bdauditsdkbase.stub.p1.StubService6"), TuplesKt.to(":push.StubService7", "com.bytedance.bdauditsdkbase.stub.p1.StubService7"), TuplesKt.to(":push.StubService8", "com.bytedance.bdauditsdkbase.stub.p1.StubService8"), TuplesKt.to(":push.StubService9", "com.bytedance.bdauditsdkbase.stub.p1.StubService9"), TuplesKt.to(":push.StubService10", "com.bytedance.bdauditsdkbase.stub.p1.StubService10"), TuplesKt.to(":pushservice.StubService", "com.bytedance.bdauditsdkbase.stub.p3.StubService"), TuplesKt.to(":pushservice.StubService1", "com.bytedance.bdauditsdkbase.stub.p3.StubService1"), TuplesKt.to(":miniapp0.StubService", "com.bytedance.bdauditsdkbase.stub.p4.StubService"), TuplesKt.to(":minigame0.StubService1", "com.bytedance.bdauditsdkbase.stub.p4.StubService1"), TuplesKt.to(":sandboxed_process0.StubService2", "com.bytedance.bdauditsdkbase.stub.p4.StubService2"), TuplesKt.to(":sync.StubService3", "com.bytedance.bdauditsdkbase.stub.p4.StubService3"));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, String>>() { // from class: com.bytedance.bdauditsdkbase.core.problemsolve.ServiceRedirectV2$mRedirectMap$2
        {
            super(0);
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.util.Map<java.lang.String, java.lang.String> invoke() {
            /*
                Method dump skipped, instructions count: 421
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdauditsdkbase.core.problemsolve.ServiceRedirectV2$mRedirectMap$2.invoke():java.lang.Object");
        }
    });
    public final Application c;
    public final TMProcessKillerConfigCache d;

    public final Map<String, String> LIZ() {
        return (Map) this.b.getValue();
    }

    public final String LIZJ(String str) {
        if (LIZ().containsValue(str)) {
            for (String str2 : LIZ().keySet()) {
                if (TextUtils.equals(LIZ().get(str2), str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("replace Stub(");
                    sb.append(str);
                    sb.append(") by ");
                    sb.append(str2);
                    C832730Weq.LIZ(StringBuilderCache.release(sb));
                    return str2;
                }
            }
        }
        return str;
    }

    @Override // X.InterfaceC832540WeX
    public final boolean handleMessage(Message message) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (message.what == 114) {
            try {
                Field infoField = message.obj.getClass().getDeclaredField("info");
                Intrinsics.checkExpressionValueIsNotNull(infoField, "infoField");
                infoField.setAccessible(true);
                Object obj = infoField.get(message.obj);
                if (obj != null) {
                    ServiceInfo serviceInfo = (ServiceInfo) obj;
                    String str = serviceInfo.name;
                    Intrinsics.checkExpressionValueIsNotNull(str, "serviceInfo.name");
                    serviceInfo.name = LIZJ(str);
                    return false;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.content.pm.ServiceInfo");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bda.co.problemsolve.ServiceRedirectV2", "hcser", "java/lang/Exception", ProfileManager.VERSION);
                C832730Weq.LIZIZ(e);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.content.Intent r14) {
        /*
            r13 = this;
            android.content.ComponentName r0 = r14.getComponent()
            if (r0 != 0) goto L7
            return
        L7:
            android.content.ComponentName r8 = r14.getComponent()
            if (r8 != 0) goto L10
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L10:
            java.lang.String r0 = "intent.component!!"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r8, r0)
            android.app.Application r2 = com.bytedance.timonbase.TMEnv.LJ
            r1 = 0
            if (r2 == 0) goto L1e
            java.lang.String r1 = r2.getPackageName()
        L1e:
            r4 = 101322(0x18bca, float:1.41982E-40)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            if (r2 != 0) goto L7c
            r3 = 0
            java.lang.Object[] r9 = new java.lang.Object[r3]
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r2 != 0) goto L7c
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r2 = "()Ljava/lang/String;"
            r11.<init>(r3, r2)
            r2 = 443097644(0x1a69222c, float:4.8210875E-23)
            r11.setHashTokenValue(r2)
            r2 = 1
            r11.psm = r2
            r5 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r6 = "android/content/ComponentName"
            java.lang.String r7 = "getPackageName"
            java.lang.String r10 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r3 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r2 = r3.isIntercept()
            if (r2 == 0) goto L6f
            java.lang.String r6 = "android/content/ComponentName"
            java.lang.String r7 = "getPackageName"
            java.lang.Object r10 = r3.getReturnValue()
            r12 = 0
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r10 = r3.getReturnValue()
        L68:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r10)
            if (r1 != 0) goto L81
            return
        L6f:
            java.lang.String r10 = r8.getPackageName()
            java.lang.String r6 = "android/content/ComponentName"
            java.lang.String r7 = "getPackageName"
            r12 = 1
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L68
        L7c:
            java.lang.String r10 = r8.getPackageName()
            goto L68
        L81:
            java.lang.String r4 = r8.getClassName()
            java.lang.String r1 = "componentName.className"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, r1)
            java.util.Map r1 = r13.LIZ()
            boolean r1 = r1.containsKey(r4)
            if (r1 == 0) goto Lea
            java.util.Map r1 = r13.LIZ()
            boolean r1 = r1.containsKey(r4)
            if (r1 == 0) goto Leb
            java.util.Map r1 = r13.LIZ()
            java.lang.Object r3 = r1.get(r4)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto Leb
            android.content.ComponentName r2 = new android.content.ComponentName
            android.app.Application r1 = r13.c
            r2.<init>(r1, r3)
            r14.setComponent(r2)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "redirect service "
            r2.append(r1)
            r2.append(r4)
            java.lang.String r1 = " to "
            r2.append(r1)
            android.content.ComponentName r1 = r14.getComponent()
            if (r1 != 0) goto Lce
            kotlin.jvm.internal.Intrinsics.throwNpe()
        Lce:
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            java.lang.String r0 = r1.getClassName()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            X.C832730Weq.LIZ(r0)
            kotlin.Lazy r0 = com.bytedance.timonbase.utils.TMThreadUtils.LIZ
            kotlin.jvm.internal.ALambdaS115S1000000_20 r1 = new kotlin.jvm.internal.ALambdaS115S1000000_20
            r0 = 0
            r1.<init>(r4, r0)
            com.bytedance.timonbase.utils.TMThreadUtils.LIZ(r1)
        Lea:
            return
        Leb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdauditsdkbase.core.problemsolve.ServiceRedirectV2.LIZLLL(android.content.Intent):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    @Override // X.InterfaceC832530WeW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair LIZIZ(java.lang.reflect.Method r7, java.lang.Object[] r8) {
        /*
            r6 = this;
            java.lang.String r1 = r7.getName()
            r3 = 0
            if (r1 == 0) goto L12
            int r0 = r1.hashCode()
            java.lang.String r2 = "null cannot be cast to non-null type android.content.Intent"
            r4 = 2
            r5 = 3
            switch(r0) {
                case -379822753: goto L5f;
                case 1342909549: goto L56;
                case 1418030008: goto L4d;
                case 1849706483: goto L1a;
                default: goto L12;
            }
        L12:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.<init>(r0, r3)
            return r1
        L1a:
            java.lang.String r0 = "startService"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L12
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 26
            if (r1 < r0) goto L4b
            int r1 = r8.length
            r0 = 4
            if (r1 <= r0) goto L4b
            r1 = r8[r5]
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 != 0) goto L33
            r1 = r3
        L33:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L4b
            boolean r1 = r1.booleanValue()
        L3b:
            int r0 = r8.length
            if (r0 < r4) goto L12
            r0 = 1
            r0 = r8[r0]
            if (r0 == 0) goto L74
            android.content.Intent r0 = (android.content.Intent) r0
            if (r1 != 0) goto L12
            r6.LIZLLL(r0)
            goto L12
        L4b:
            r1 = 0
            goto L3b
        L4d:
            java.lang.String r0 = "bindService"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L12
            goto L67
        L56:
            java.lang.String r0 = "bindServiceInstance"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L12
            goto L67
        L5f:
            java.lang.String r0 = "bindIsolatedService"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L12
        L67:
            int r0 = r8.length
            if (r0 < r5) goto L12
            r0 = r8[r4]
            if (r0 == 0) goto L7a
            android.content.Intent r0 = (android.content.Intent) r0
            r6.LIZLLL(r0)
            goto L12
        L74:
            kotlin.TypeCastException r0 = new kotlin.TypeCastException
            r0.<init>(r2)
            throw r0
        L7a:
            kotlin.TypeCastException r0 = new kotlin.TypeCastException
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdauditsdkbase.core.problemsolve.ServiceRedirectV2.LIZIZ(java.lang.reflect.Method, java.lang.Object[]):kotlin.Pair");
    }

    public ServiceRedirectV2(Application application, TMProcessKillerConfigCache tMProcessKillerConfigCache) {
        this.c = application;
        this.d = tMProcessKillerConfigCache;
    }
}
