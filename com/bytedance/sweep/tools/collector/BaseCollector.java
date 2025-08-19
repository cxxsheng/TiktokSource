package com.bytedance.sweep.tools.collector;

import X.C1261800ipb;
import X.C1262700ir3;
import X.InterfaceC1262660iqz;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public abstract class BaseCollector implements InterfaceC1262660iqz {
    public boolean LIZ;
    public C1261800ipb LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(283));

    @Override // X.InterfaceC1262660iqz
    public void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1262660iqz
    public void LIZJ(Context context, Map map, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void LJFF() {
    }

    @Override // X.InterfaceC1262660iqz
    public void start(String str) {
    }

    @Override // X.InterfaceC1262660iqz
    public void stop(String str) {
    }

    @Override // X.InterfaceC1262660iqz
    public final boolean isOpen() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1262660iqz
    public List<C1262700ir3> LIZLLL() {
        return new ArrayList();
    }

    @Override // X.InterfaceC1262660iqz
    public void LIZ(C1261800ipb config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
        LJFF();
    }

    public void LJ(C1261800ipb config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
        LJFF();
    }
}
