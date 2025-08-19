package com.bytedance.ies.xelement.defaultimpl.player.engine.api.common;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public interface ITransformer<Origin, Target> {
    void transformAsync(Origin origin, Function1<? super Target, Unit> function1);

    Target transformer(Origin origin);
}
