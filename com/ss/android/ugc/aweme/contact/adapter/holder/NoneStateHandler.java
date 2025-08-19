package com.ss.android.ugc.aweme.contact.adapter.holder;

import X.C1918500zun;
import X.C19318010b9;
import X.C19318310bC;
import X.C19318410bD;
import X.InterfaceC19318110bA;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NoneStateHandler implements InterfaceC19318110bA {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(161));

    @Override // X.InterfaceC19318110bA
    public final void LIZ(C19318410bD param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.InterfaceC19318110bA
    public final void LIZIZ(User user) {
    }

    @Override // X.InterfaceC19318110bA
    public final void onCreate() {
    }

    @Override // X.InterfaceC19318110bA
    public final void onDestroy() {
    }

    @Override // X.InterfaceC19318110bA
    public final C19318010b9 LJ() {
        return (C19318010b9) this.LIZ.getValue();
    }

    @Override // X.InterfaceC19318110bA
    public final boolean LIZJ(User user) {
        C19318310bC.LIZJ(user, "判断是否满足 「空」 Handler: 所有条件检查通过，return true");
        return true;
    }

    @Override // X.InterfaceC19318110bA
    public final void LIZLLL(C1918500zun param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }
}
