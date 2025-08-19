package com.bytedance.libcore.context;

import X.InterfaceC1273350j8E;
import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class SAppContext implements InterfaceC1273350j8E {
    public static InterfaceC1273350j8E LIZIZ;
    public static final SAppContext LIZ = new SAppContext();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(135));

    @Override // X.InterfaceC1273350j8E
    public final long LIZ() {
        InterfaceC1273350j8E interfaceC1273350j8E = LIZIZ;
        if (interfaceC1273350j8E == null) {
            return 0L;
        }
        return interfaceC1273350j8E.LIZ();
    }

    @Override // X.InterfaceC1273350j8E
    public final boolean LIZIZ() {
        InterfaceC1273350j8E interfaceC1273350j8E = LIZIZ;
        if (interfaceC1273350j8E == null) {
            return false;
        }
        return interfaceC1273350j8E.LIZIZ();
    }

    @Override // X.InterfaceC1273350j8E
    public final boolean LIZJ() {
        InterfaceC1273350j8E interfaceC1273350j8E = LIZIZ;
        if (interfaceC1273350j8E == null) {
            return false;
        }
        return interfaceC1273350j8E.LIZJ();
    }

    @Override // X.InterfaceC1273350j8E
    public final long LIZLLL() {
        InterfaceC1273350j8E interfaceC1273350j8E = LIZIZ;
        if (interfaceC1273350j8E == null) {
            return 0L;
        }
        return interfaceC1273350j8E.LIZLLL();
    }

    @Override // X.InterfaceC1273350j8E
    public final boolean LJ() {
        InterfaceC1273350j8E interfaceC1273350j8E = LIZIZ;
        if (interfaceC1273350j8E == null) {
            return false;
        }
        return interfaceC1273350j8E.LJ();
    }

    @Override // X.InterfaceC1273350j8E
    public final Context context() {
        InterfaceC1273350j8E interfaceC1273350j8E = LIZIZ;
        if (interfaceC1273350j8E == null) {
            return null;
        }
        return interfaceC1273350j8E.context();
    }

    @Override // X.InterfaceC1273350j8E
    public final String deviceId() {
        InterfaceC1273350j8E interfaceC1273350j8E = LIZIZ;
        if (interfaceC1273350j8E == null) {
            return "";
        }
        return interfaceC1273350j8E.deviceId();
    }

    @Override // X.InterfaceC1273350j8E
    public final boolean isDebug() {
        InterfaceC1273350j8E interfaceC1273350j8E = LIZIZ;
        if (interfaceC1273350j8E == null) {
            return false;
        }
        return interfaceC1273350j8E.isDebug();
    }

    @Override // X.InterfaceC1273350j8E
    public final boolean isMainProcess() {
        InterfaceC1273350j8E interfaceC1273350j8E = LIZIZ;
        if (interfaceC1273350j8E == null) {
            return false;
        }
        return interfaceC1273350j8E.isMainProcess();
    }

    @Override // X.InterfaceC1273350j8E
    public final long launchTime() {
        InterfaceC1273350j8E interfaceC1273350j8E = LIZIZ;
        if (interfaceC1273350j8E == null) {
            return 0L;
        }
        return interfaceC1273350j8E.launchTime();
    }
}
