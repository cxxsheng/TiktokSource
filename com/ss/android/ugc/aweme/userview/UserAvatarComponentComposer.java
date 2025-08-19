package com.ss.android.ugc.aweme.userview;

import X.C19368510jI;
import X.C19369610jT;
import X.C19373010k1;
import X.InterfaceC19372810jz;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UserAvatarComponentComposer {
    public final C19368510jI LIZ;
    public Function0<C19373010k1> LIZIZ;
    public Function1<? super C19369610jT, Unit> LIZJ;
    public Function1<? super UIComposer, Unit> LIZLLL;

    public final class UIComposer {
        public Function0<? extends InterfaceC19372810jz> LIZ;

        public UIComposer(UserAvatarComponentComposer userAvatarComponentComposer) {
            this.LIZ = new ALambdaS869S0100000_38(userAvatarComponentComposer, 1022);
        }
    }

    public UserAvatarComponentComposer(C19368510jI context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = AFLambdaS336S0000000_38.get$arr$(744);
        this.LIZJ = AFLambdaS396S0000000_38.get$arr$(848);
        this.LIZLLL = AFLambdaS396S0000000_38.get$arr$(849);
    }
}
