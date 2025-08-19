package com.bytedance.ies.sve_core;

import X.InterfaceC19618211iT;
import X.InterfaceC19626311jm;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.reflect.KClass;

/* loaded from: classes35.dex */
public final class ReducerCombineContext<S extends InterfaceC19626311jm, A extends InterfaceC19618211iT> {
    public final Map<KClass<? extends A>, Function2<S, A, S>> LIZ = new LinkedHashMap();

    public final Function2<S, A, S> LIZ() {
        return new ALambdaS976S0100000_39(this, 44);
    }
}
