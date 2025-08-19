package com.ss.android.ugc.aweme.userview.remarkeditview;

import X.AbstractC19374310kE;
import X.C08CP;
import X.C19368510jI;
import X.C19372010jr;
import X.C19372310ju;
import X.C19374410kF;
import X.C556160Lkp;
import X.InterfaceC1406270mac;
import X.InterfaceC19371910jq;
import X.InterfaceC19372210jt;
import Y.AObjectS175S0100000_38;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class UserRemarkEditLogic extends AbstractC19374310kE<C19372310ju, InterfaceC19372210jt, C19372010jr> implements InterfaceC19371910jq {
    public final Function1<C19374410kF<C19372310ju, InterfaceC19372210jt, C19372010jr>, Unit> LJFF;
    public final AObjectS175S0100000_38 LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC19371910jq
    public final Function1<C19374410kF<C19372310ju, InterfaceC19372210jt, C19372010jr>, Unit> LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC19374610kH
    public final void onCreate() {
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 982)), this.LJI);
    }

    @Override // X.InterfaceC19374610kH
    public final void LIZIZ(InterfaceC1406270mac interfaceC1406270mac) {
        Map map;
        InterfaceC19372210jt interfaceC19372210jt = (InterfaceC19372210jt) interfaceC1406270mac;
        String uid = interfaceC19372210jt.getUid();
        if (uid != null && !StringsKt__StringsKt.isBlank(uid) && (map = (Map) this.LJII.getValue()) != null) {
            map.put(uid, Integer.valueOf(interfaceC19372210jt.getFollowStatus()));
        }
        LJIIIIZZ(new ALambdaS922S0100000_38(interfaceC19372210jt, 981));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UserRemarkEditLogic(C19368510jI context, C19372010jr initConfig, Function1<? super C19374410kF<C19372310ju, InterfaceC19372210jt, C19372010jr>, Unit> function1) {
        super(context, new C19372310ju(null), initConfig);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        this.LJFF = function1;
        this.LJI = new AObjectS175S0100000_38(this, 238);
        this.LJII = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(context, 1031));
    }
}
