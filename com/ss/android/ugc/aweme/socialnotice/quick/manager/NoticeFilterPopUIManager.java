package com.ss.android.ugc.aweme.socialnotice.quick.manager;

import X.C0BGE;
import X.C1364990lW2;
import X.C1365050lW8;
import X.C2241611Chg;
import X.C2241891Ci8;
import X.C2241931CiC;
import X.C512360JwN;
import X.C512380JwP;
import X.C788130Up6;
import X.InterfaceC2241951CiE;
import X.InterfaceC2241961CiF;
import Y.AObjectS183S0100000_48;
import Y.AObjectS97S0200000_48;
import android.app.Activity;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.GroupFilterListPopupWindow;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes44.dex */
public final class NoticeFilterPopUIManager {
    public GroupFilterListPopupWindow LIZ;
    public C2241611Chg LIZIZ;
    public InterfaceC2241951CiE LIZJ;
    public C2241931CiC LIZLLL;

    public static boolean LIZ(QContext qContext, View view) {
        Activity activityActivityNullable;
        Intrinsics.checkNotNullParameter(qContext, "<this>");
        Activity activityActivityNullable2 = qContext.activityNullable();
        if ((activityActivityNullable2 == null || !activityActivityNullable2.isFinishing()) && (((activityActivityNullable = qContext.activityNullable()) == null || !activityActivityNullable.isDestroyed()) && (view == null || view.getWindowToken() != null))) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(QContext qContext, InterfaceC2241951CiE listener) {
        C2241611Chg c2241611Chg;
        MutableLiveData mutableLiveData;
        String qualifiedName;
        MutableLiveData<?> mutableLiveDataPutIfAbsent;
        String qualifiedName2;
        MutableLiveData<?> mutableLiveDataPutIfAbsent2;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
        C2241931CiC c2241931CiCLIZ = C2241891Ci8.LIZ(qContext.activity());
        this.LIZLLL = c2241931CiCLIZ;
        if (c2241931CiCLIZ != null && c2241931CiCLIZ.a) {
            c2241611Chg = (C2241611Chg) C0BGE.LIZ(qContext.activity(), C2241611Chg.class);
        } else {
            c2241611Chg = (C2241611Chg) qContext.vmOfActivity(C2241611Chg.class);
        }
        this.LIZIZ = c2241611Chg;
        if (c2241611Chg != null) {
            LifecycleOwner lifecycleOwner = qContext.lifecycleOwner();
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C1365050lW8.class);
            AObjectS97S0200000_48 aObjectS97S0200000_48 = new AObjectS97S0200000_48(qContext, this, 2);
            if (lifecycleOwner != null && (qualifiedName2 = orCreateKotlinClass.getQualifiedName()) != null) {
                ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = c2241611Chg.Zk1();
                MutableLiveData<?> mutableLiveData2 = concurrentHashMapZk1.get(qualifiedName2);
                if (mutableLiveData2 == null && (mutableLiveDataPutIfAbsent2 = concurrentHashMapZk1.putIfAbsent(qualifiedName2, (mutableLiveData2 = new MutableLiveData<>()))) != null) {
                    mutableLiveData2 = mutableLiveDataPutIfAbsent2;
                }
                mutableLiveData2.observe(lifecycleOwner, new C512380JwP(new ALambdaS932S0100000_48(aObjectS97S0200000_48, 420)));
            }
        }
        C2241611Chg c2241611Chg2 = this.LIZIZ;
        if (c2241611Chg2 != null) {
            LifecycleOwner lifecycleOwner2 = qContext.lifecycleOwner();
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(C1364990lW2.class);
            AObjectS183S0100000_48 aObjectS183S0100000_48 = new AObjectS183S0100000_48(this, 78);
            if (lifecycleOwner2 != null && (qualifiedName = orCreateKotlinClass2.getQualifiedName()) != null) {
                ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk12 = c2241611Chg2.Zk1();
                MutableLiveData<?> mutableLiveData3 = concurrentHashMapZk12.get(qualifiedName);
                if (mutableLiveData3 == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk12.putIfAbsent(qualifiedName, (mutableLiveData3 = new MutableLiveData<>()))) != null) {
                    mutableLiveData3 = mutableLiveDataPutIfAbsent;
                }
                mutableLiveData3.observe(lifecycleOwner2, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_48, 421)));
            }
        }
        C2241931CiC c2241931CiC = this.LIZLLL;
        if (c2241931CiC != null && (mutableLiveData = c2241931CiC.c) != null) {
            mutableLiveData.observe(qContext.lifecycleOwner(), new C512360JwN(new ALambdaS932S0100000_48(this, 422)));
        }
        ComponentActivity componentActivity = (ComponentActivity) qContext.activityNullable();
        if (componentActivity != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC2241961CiF interfaceC2241961CiF = (InterfaceC2241961CiF) C788130Up6.LJFF(InterfaceC2241961CiF.class, componentActivity);
            if (interfaceC2241961CiF != null) {
                interfaceC2241961CiF.Uc1(new ALambdaS520S0200000_48(qContext, this, 119));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r10, int r11, android.view.View r12) {
        /*
            r9 = this;
            X.1Chg r4 = r9.LIZIZ
            if (r4 == 0) goto Le2
            if (r12 == 0) goto Le2
            r4.e = r10
            r0 = 3
            r6 = 0
            r1 = 0
            if (r10 == r0) goto L42
            r0 = 6
            if (r10 == r0) goto L3d
            r0 = 64
            if (r10 != r0) goto L6a
            java.util.List r2 = X.C15AW.LIZIZ(r1)
        L18:
            if (r2 == 0) goto L6a
        L1a:
            int r1 = r2.size()
            r0 = 1
            if (r1 <= r0) goto L6a
            if (r2 == 0) goto L6a
            java.util.Iterator r3 = r2.iterator()
        L27:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r1 = r3.next()
            X.1Ci5 r1 = (X.C2241861Ci5) r1
            int r0 = r1.LIZ
            if (r0 != r11) goto L3b
            r0 = 1
        L38:
            r1.LIZLLL = r0
            goto L27
        L3b:
            r0 = 0
            goto L38
        L3d:
            java.util.List r2 = X.C15AW.LIZ()
            goto L18
        L42:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            X.1Ci5 r5 = new X.1Ci5
            int r3 = com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper.LJFF()
            r1 = 2131846104(0x7f1163d8, float:1.9325648E38)
            r0 = 2131233110(0x7f080956, float:1.8082348E38)
            r5.<init>(r3, r1, r0)
            r2.add(r5)
            X.1Ci5 r5 = new X.1Ci5
            r3 = 2131846101(0x7f1163d5, float:1.9325642E38)
            r1 = 2131233109(0x7f080955, float:1.8082346E38)
            r0 = -101(0xffffffffffffff9b, float:NaN)
            r5.<init>(r0, r3, r1)
            r2.add(r5)
            goto L1a
        L6a:
            r2 = r6
        L6b:
            r4.g = r2
            if (r2 == 0) goto Le2
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Le2
            java.util.Map<java.lang.Integer, java.lang.Integer> r1 = r4.f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Ld9
            int r0 = r0.intValue()
        L89:
            X.0lW8 r3 = new X.0lW8
            r3.<init>(r10, r0, r12, r2)
            java.lang.Class<X.0lW8> r0 = X.C1365050lW8.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r2 = r0.getQualifiedName()
            if (r2 == 0) goto Lbb
            java.util.concurrent.ConcurrentHashMap r0 = r4.Zk1()
            java.lang.Object r1 = r0.get(r2)
            if (r1 != 0) goto Lb0
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            java.lang.Object r0 = r0.putIfAbsent(r2, r1)
            if (r0 == 0) goto Lb0
            r1 = r0
        Lb0:
            boolean r0 = r1 instanceof androidx.lifecycle.MutableLiveData
            if (r0 == 0) goto Lbb
            androidx.lifecycle.MutableLiveData r1 = (androidx.lifecycle.MutableLiveData) r1
            if (r1 == 0) goto Lbb
            X.C280560AsN.LIZIZ(r1, r3)
        Lbb:
            java.lang.String r2 = "all_message_show"
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r1 = X.C2241851Ci4.LIZ()
            java.lang.String r0 = "fans_num_5000"
            r3.put(r0, r1)
            java.lang.String r4 = "com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeFilterPopAVM"
            java.lang.String r5 = "com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeFilterPopAVM"
            java.lang.String r6 = "logClickFilterList"
            java.lang.String r7 = "()V"
            java.lang.String r8 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r2, r3, r4, r5, r6, r7, r8)
            return
        Ld9:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r2)
            X.1Ci5 r0 = (X.C2241861Ci5) r0
            int r0 = r0.LIZ
            goto L89
        Le2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.quick.manager.NoticeFilterPopUIManager.LIZJ(int, int, android.view.View):void");
    }
}
