package com.ss.android.ugc.aweme.platform.collect.base.defaults;

import X.InterfaceC1340790kt0;
import X.InterfaceC1341270ktm;
import android.os.Looper;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class DefaultCollectRequester<T extends InterfaceC1340790kt0, R> implements InterfaceC1341270ktm<T, R> {
    public Function0<Unit> LIZ;
    public Boolean LIZIZ;
    public Boolean LIZJ;
    public Function2<? super Boolean, ? super R, Unit> LIZLLL;
    public Function2<? super Boolean, ? super Exception, Unit> LJ;

    public abstract Function0<Unit> LIZJ(T t2, boolean z, String str, Function2<? super Boolean, ? super R, Unit> function2, Function2<? super Boolean, ? super Exception, Unit> function22);

    @Override // X.InterfaceC1341270ktm
    public final Function0<Unit> LIZ(Function2<? super Boolean, ? super R, Unit> success, Function2<? super Boolean, ? super Exception, Unit> fail) {
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(fail, "fail");
        this.LIZLLL = success;
        this.LJ = fail;
        return new ALambdaS859S0100000_28(this, 542);
    }

    @Override // X.InterfaceC1341270ktm
    public final void LIZIZ(InterfaceC1340790kt0 collectData, String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper());
        if (this.LIZJ == null) {
            this.LIZJ = Boolean.valueOf(z);
            this.LIZ = LIZJ(collectData, z, enterFrom, new DefaultCollectRequester$request$1(this, collectData, enterFrom), new DefaultCollectRequester$request$2(this));
        } else {
            this.LIZIZ = Boolean.valueOf(z);
        }
    }
}
