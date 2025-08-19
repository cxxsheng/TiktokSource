package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class QuickPublishConfig extends ButtonConfig {
    public final ActionHook actionHook(Function2<Object, Object, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ALambdaS937S0100000_53 aLambdaS937S0100000_53 = new ALambdaS937S0100000_53(init, (Function2<Object, Object, Unit>) 102);
        ActionHook actionHook = new ActionHook();
        initSlab(actionHook, aLambdaS937S0100000_53);
        return actionHook;
    }

    private final <T extends Slab> T initSlab(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        if (t2 instanceof ActionHook) {
            setActionHook((ActionHook) t2);
        }
        return t2;
    }
}
