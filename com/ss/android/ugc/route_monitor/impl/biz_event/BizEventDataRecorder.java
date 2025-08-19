package com.ss.android.ugc.route_monitor.impl.biz_event;

import X.C1251250iYa;
import X.C1253450ic8;
import X.C1253500icD;
import X.C1255330ifA;
import X.InterfaceC1253410ic4;
import java.util.LinkedList;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes21.dex */
public final class BizEventDataRecorder extends C1251250iYa<InterfaceC1253410ic4> {
    public static final /* synthetic */ KProperty[] LIZIZ;
    public static final C1255330ifA LIZJ;
    public static final LinkedList<C1253500icD> LIZLLL;
    public static final BizEventDataRecorder LJ;

    public final C1253450ic8 LIZLLL() {
        return (C1253450ic8) LIZJ.getValue(this, LIZIZ[0]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(BizEventDataRecorder.class), "combineBizEventConfig", "getCombineBizEventConfig()Lcom/ss/android/ugc/route_monitor/impl/biz_event/CombineBizEventConfig;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LJ = new BizEventDataRecorder();
        LIZJ = new C1255330ifA(AFLambdaS325S0000000_27.get$arr$(1437));
        LIZLLL = new LinkedList<>();
    }
}
