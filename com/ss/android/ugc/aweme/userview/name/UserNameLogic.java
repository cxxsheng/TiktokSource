package com.ss.android.ugc.aweme.userview.name;

import X.AbstractC19374310kE;
import X.C08CP;
import X.C08CQ;
import X.C19368510jI;
import X.C19370010jX;
import X.C19371210jj;
import X.C19374410kF;
import X.C556160Lkp;
import X.InterfaceC1406270mac;
import X.InterfaceC19370810jf;
import X.InterfaceC19371310jk;
import Y.AObjectS175S0100000_38;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UserNameLogic extends AbstractC19374310kE<C19371210jj, InterfaceC19371310jk, C19370010jX> implements InterfaceC19370810jf {
    public final Function1<C19374410kF<C19371210jj, InterfaceC19371310jk, C19370010jX>, Unit> LJFF;
    public final AObjectS175S0100000_38 LJI;
    public final AObjectS175S0100000_38 LJII;

    @Override // X.InterfaceC19370810jf
    public final Function1<C19374410kF<C19371210jj, InterfaceC19371310jk, C19370010jX>, Unit> LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC19374610kH
    public final void onCreate() {
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(this, 979));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(c08cqLIZ, this.LJI);
        iUserService.LJJIIJ(c08cqLIZ, this.LJII);
    }

    @Override // X.InterfaceC19374610kH
    public final void LIZIZ(InterfaceC1406270mac interfaceC1406270mac) {
        LJIIIIZZ(new ALambdaS922S0100000_38((InterfaceC19371310jk) interfaceC1406270mac, 978));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UserNameLogic(C19368510jI context, C19370010jX initConfig, Function1<? super C19374410kF<C19371210jj, InterfaceC19371310jk, C19370010jX>, Unit> function1) {
        super(context, new C19371210jj(null), initConfig);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        this.LJFF = function1;
        this.LJI = new AObjectS175S0100000_38(this, 236);
        this.LJII = new AObjectS175S0100000_38(this, 237);
    }
}
