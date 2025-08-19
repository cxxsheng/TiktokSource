package com.bytedance.oscar.common.net;

import X.C0G0J;
import X.InterfaceC856970Xcq;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class NetMgr {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final NetMgr LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NetMgr.class), "mNetChangeListeners", "getMNetChangeListeners()Ljava/util/Set;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(NetMgr.class), "connectivity", "getConnectivity()Lcom/bytedance/oscar/common/net/ConnectivityCompat;");
        Reflection.property1(propertyReference1Impl2);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        LIZLLL = new NetMgr();
        LIZIZ = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(111));
        LIZJ = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(110));
    }

    public final synchronized void LIZ(InterfaceC856970Xcq interfaceC856970Xcq) {
        Lazy lazy = LIZIZ;
        KProperty[] kPropertyArr = LIZ;
        ((Set) lazy.getValue()).add(interfaceC856970Xcq);
    }

    public final synchronized void LIZIZ(InterfaceC856970Xcq interfaceC856970Xcq) {
        Lazy lazy = LIZIZ;
        KProperty[] kPropertyArr = LIZ;
        ((Set) lazy.getValue()).remove(interfaceC856970Xcq);
    }
}
