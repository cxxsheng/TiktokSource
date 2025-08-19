package com.ss.android.ugc.aweme.userview;

import X.C19368510jI;
import X.C19372010jr;
import X.C19372510jw;
import X.InterfaceC19372610jx;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UserRemarkEditComponentComposer {
    public final C19368510jI LIZ;
    public final Function0<C19372010jr> LIZIZ;
    public Function1<? super C19372510jw, Unit> LIZJ;
    public final Function1<? super UIComposer, Unit> LIZLLL;

    public final class UIComposer {
        public final Function0<? extends InterfaceC19372610jx> LIZ;

        public UIComposer(UserRemarkEditComponentComposer userRemarkEditComponentComposer) {
            this.LIZ = new ALambdaS869S0100000_38(userRemarkEditComponentComposer, 1024);
        }
    }

    public UserRemarkEditComponentComposer(C19368510jI context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = AFLambdaS336S0000000_38.get$arr$(746);
        this.LIZJ = AFLambdaS396S0000000_38.get$arr$(852);
        this.LIZLLL = AFLambdaS396S0000000_38.get$arr$(853);
    }
}
