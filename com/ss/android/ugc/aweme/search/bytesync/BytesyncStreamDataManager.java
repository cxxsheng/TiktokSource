package com.ss.android.ugc.aweme.search.bytesync;

import X.C0IPQ;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BytesyncStreamDataManager {
    public static final TransmitHandler LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BytesyncStreamDataManager_<clinit>_handler");
        LIZ = transmitHandler;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(456));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(457));
    }

    public static void LIZ(C0IPQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator it = ((List) LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(listener, ((Reference) it.next()).get())) {
                return;
            }
        }
        ((List) LIZIZ.getValue()).add(new WeakReference(listener));
    }

    public static void LIZIZ(C0IPQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator it = ((List) LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (listener == reference.get() || reference.get() == null) {
                it.remove();
            }
        }
    }
}
