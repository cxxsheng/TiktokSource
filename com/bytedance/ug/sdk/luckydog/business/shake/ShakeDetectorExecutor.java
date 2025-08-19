package com.bytedance.ug.sdk.luckydog.business.shake;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes3.dex */
public final class ShakeDetectorExecutor {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static final TransmitHandler LIZJ;
    public static final ShakeDetectorExecutor LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ShakeDetectorExecutor.class), "WORKER", "getWORKER()Landroid/os/Handler;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LIZLLL = new ShakeDetectorExecutor();
        LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS306S0000000_10.get$arr$(107));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ShakeDetectorExecutor_<clinit>_MAIN");
        LIZJ = transmitHandler;
    }
}
