package com.ss.android.ugc.aweme.tetris.page.manager;

import X.C2209401BSl;
import android.os.Bundle;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS19S0600000_46;
import kotlin.jvm.internal.ALambdaS647S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RouteManager {
    public final ObserveManager LIZ;
    public C2209401BSl LIZIZ;

    public RouteManager(ObserveManager observeManager) {
        Intrinsics.checkNotNullParameter(observeManager, "observeManager");
        this.LIZ = observeManager;
    }

    public final void LIZ(Bundle args, String toNode) {
        Intrinsics.checkNotNullParameter(toNode, "toNode");
        Intrinsics.checkNotNullParameter(args, "args");
        C2209401BSl c2209401BSl = this.LIZIZ;
        if (c2209401BSl != null) {
            c2209401BSl.LIZIZ(toNode, args, new ALambdaS647S0200000_46(this, args, 4));
        }
    }

    public final boolean LIZIZ(int i, Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        C2209401BSl c2209401BSl = this.LIZIZ;
        if (c2209401BSl == null) {
            return false;
        }
        return c2209401BSl.LIZ(i, args, new ALambdaS647S0200000_46(this, args, 5));
    }

    public final boolean LIZJ(String toNode, final Bundle args, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(toNode, "toNode");
        Intrinsics.checkNotNullParameter(args, "args");
        C2209401BSl c2209401BSl = this.LIZIZ;
        if (c2209401BSl == null) {
            return false;
        }
        return c2209401BSl.LIZIZ(toNode, args, new Function3<C2209401BSl, C2209401BSl, C2209401BSl, Unit>() { // from class: com.ss.android.ugc.aweme.tetris.page.manager.RouteManager$switchToNode$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C2209401BSl c2209401BSl2, C2209401BSl c2209401BSl3, C2209401BSl c2209401BSl4) {
                C2209401BSl toNode2 = c2209401BSl4;
                Intrinsics.checkNotNullParameter(toNode2, "toNode");
                ALambdaS19S0600000_46 aLambdaS19S0600000_46 = new ALambdaS19S0600000_46((Function0) function0, (Function0<Unit>) this, (RouteManager) c2209401BSl2, c2209401BSl3, toNode2, (C2209401BSl) args, (Bundle) 2);
                if (args.getBoolean("isDelayCallback")) {
                    TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
                    ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(aLambdaS19S0600000_46, (Function0<Unit>) 989);
                    tetrisExecutor.getClass();
                    TetrisExecutor.LIZJ("land_default_component", aLambdaS877S0100000_46, false);
                } else {
                    aLambdaS19S0600000_46.invoke();
                }
                return Unit.INSTANCE;
            }
        });
    }
}
