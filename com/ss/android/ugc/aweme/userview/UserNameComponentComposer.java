package com.ss.android.ugc.aweme.userview;

import X.C19368510jI;
import X.C19369710jU;
import X.C19370010jX;
import X.InterfaceC19371510jm;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UserNameComponentComposer {
    public final C19368510jI LIZ;
    public final Function0<C19370010jX> LIZIZ;
    public Function1<? super C19369710jU, Unit> LIZJ;
    public final Function1<? super UIComposer, Unit> LIZLLL;

    public final class UIComposer {
        public final Function0<? extends InterfaceC19371510jm> LIZ;

        public UIComposer(UserNameComponentComposer userNameComponentComposer) {
            this.LIZ = new ALambdaS869S0100000_38(userNameComponentComposer, 1023);
        }
    }

    public UserNameComponentComposer(C19368510jI context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = AFLambdaS336S0000000_38.get$arr$(745);
        this.LIZJ = AFLambdaS396S0000000_38.get$arr$(850);
        this.LIZLLL = AFLambdaS396S0000000_38.get$arr$(851);
    }
}
