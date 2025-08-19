package com.ss.ugc.android.editor.track.utils;

import X.C0SYJ;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

/* loaded from: classes10.dex */
public final class OrientationManager {
    public static final OrientationManager LIZ = new OrientationManager();
    public static int LIZIZ = 1;
    public static final LinkedList<C0SYJ> LIZJ = new LinkedList<>();
    public static final TransmitHandler LIZLLL;
    public static final Lazy LJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OrientationManager_<clinit>_uiHandler");
        LIZLLL = transmitHandler;
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(451));
    }
}
