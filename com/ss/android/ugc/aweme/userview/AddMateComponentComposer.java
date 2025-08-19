package com.ss.android.ugc.aweme.userview;

import X.C19345910fe;
import X.C19367510j8;
import X.C19368510jI;
import X.InterfaceC19370110jY;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes33.dex */
public final class AddMateComponentComposer {
    public final C19368510jI LIZ;
    public Function0<C19345910fe> LIZIZ;
    public Function1<? super C19367510j8, Unit> LIZJ;
    public Function1<? super UIComposer, Unit> LIZLLL;

    public final class UIComposer {
        public Lambda LIZ;
        public InterfaceC19370110jY LIZIZ = new InterfaceC19370110jY() { // from class: X.10jW
            @Override // X.InterfaceC19370110jY
            public final void LIZ(C19366110iu state, InterfaceC19367210j5 view) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(view, "view");
            }
        };

        public final void LIZ(View contentView) {
            Intrinsics.checkNotNullParameter(contentView, "contentView");
            this.LIZ = new ALambdaS869S0100000_38(contentView, 1020);
        }

        public UIComposer(AddMateComponentComposer addMateComponentComposer) {
            this.LIZ = new ALambdaS869S0100000_38(addMateComponentComposer, 1021);
        }
    }

    public AddMateComponentComposer(C19368510jI context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = AFLambdaS336S0000000_38.get$arr$(742);
        this.LIZJ = AFLambdaS396S0000000_38.get$arr$(843);
        this.LIZLLL = AFLambdaS396S0000000_38.get$arr$(844);
    }
}
