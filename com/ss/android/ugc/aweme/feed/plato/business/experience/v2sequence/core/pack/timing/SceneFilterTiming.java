package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing;

import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;

/* loaded from: classes12.dex */
public abstract class SceneFilterTiming extends PacKTiming {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 235));

    public abstract List<String> LJ();

    public final HashSet<String> LJFF() {
        return (HashSet) this.LIZIZ.getValue();
    }
}
