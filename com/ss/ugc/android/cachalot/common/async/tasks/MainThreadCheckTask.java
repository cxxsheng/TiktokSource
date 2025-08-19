package com.ss.ugc.android.cachalot.common.async.tasks;

import X.C0Z4P;
import X.C437110GyI;
import X.CallableC2295521EmR;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import java.lang.reflect.Field;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class MainThreadCheckTask<T> extends CallableC2295521EmR<T> {
    public static final Field e;
    public final Function0<T> b;
    public final Function0<Unit> c;
    public final Function1<Exception, Unit> d;

    @Override // X.CallableC2295521EmR
    public final void LIZJ() {
        C437110GyI.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    @Override // X.CallableC2295521EmR
    public final T LJFF() {
        return this.b.invoke();
    }

    static {
        Field declaredField = Looper.class.getDeclaredField("sThreadLocal");
        Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
        e = declaredField;
    }

    @Override // X.CallableC2295521EmR
    public final void LIZ() {
        C437110GyI.LIZ(null);
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS880S0100000_49(this, 279));
    }

    @Override // X.CallableC2295521EmR
    public final void LIZLLL(Exception e2) {
        Intrinsics.checkNotNullParameter(e2, "e");
        C437110GyI.LIZ(null);
        this.d.invoke(e2);
        C0Z4P.LJ(e2);
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS880S0100000_49(this, 280));
    }

    public MainThreadCheckTask(Function0 task, Function0 onComplete, int i) {
        String name;
        if ((i & 2) != 0) {
            name = "";
        } else {
            name = null;
        }
        onComplete = (i & 4) != 0 ? AFLambdaS347S0000000_49.get$arr$(192) : onComplete;
        AFLambdaS387S0000000_29 onError = (i & 8) != 0 ? AFLambdaS387S0000000_29.get$arr$(454) : null;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.b = task;
        this.c = onComplete;
        this.d = onError;
        this.a = name;
    }
}
