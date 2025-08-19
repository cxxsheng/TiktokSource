package com.ss.android.ugc.aweme.userview;

import X.C19357310hU;
import X.C19368510jI;
import X.C19369810jV;
import X.InterfaceC19371610jn;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecommendNegativeComponentComposer {
    public final C19368510jI LIZ;
    public Function0<C19357310hU> LIZIZ;
    public Function1<? super C19369810jV, Unit> LIZJ;
    public Function1<? super UIComposer, Unit> LIZLLL;

    public final class UIComposer {
        public Function0<? extends View> LIZ;
        public final Function0<InterfaceC19371610jn> LIZIZ;

        public UIComposer(RecommendNegativeComponentComposer recommendNegativeComponentComposer) {
            this.LIZIZ = new ALambdaS563S0200000_38(recommendNegativeComponentComposer, this, 117);
        }
    }

    public RecommendNegativeComponentComposer(C19368510jI context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = AFLambdaS336S0000000_38.get$arr$(743);
        this.LIZJ = AFLambdaS396S0000000_38.get$arr$(846);
        this.LIZLLL = AFLambdaS396S0000000_38.get$arr$(847);
    }
}
