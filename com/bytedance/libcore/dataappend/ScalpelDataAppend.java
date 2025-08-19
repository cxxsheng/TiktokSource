package com.bytedance.libcore.dataappend;

import X.C1272650j76;
import Y.ARunnableS363S0100000_27;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes21.dex */
public final class ScalpelDataAppend {
    public static final C1272650j76 LJII = new Object() { // from class: X.0j76
        public static final /* synthetic */ KProperty<Object>[] LIZ;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1272650j76.class), "instance", "getInstance()Lcom/bytedance/libcore/dataappend/ScalpelDataAppend;");
            Reflection.property1(propertyReference1Impl);
            LIZ = new KProperty[]{propertyReference1Impl};
        }
    };
    public static final Lazy<ScalpelDataAppend> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(136));
    public String LIZ;
    public final TransmitHandler LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final ARunnableS363S0100000_27 LJFF = new ARunnableS363S0100000_27(this, 79);
    public final ARunnableS363S0100000_27 LJI = new ARunnableS363S0100000_27(this, 80);
    public final Keva LIZIZ = Keva.getRepo("__scalpel");

    public ScalpelDataAppend() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ScalpelDataAppend_<init>_mainHandler");
        this.LIZJ = transmitHandler;
    }
}
