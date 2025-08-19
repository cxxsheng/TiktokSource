package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.handler;

import X.C889203St;
import X.InterfaceC888103Si;
import android.text.TextUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public abstract class CommonSequenceHandler<K extends C889203St> implements InterfaceC888103Si {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 228));

    public abstract List<K> LJII();

    public abstract CharSequence LJIIIZ();

    public final ConcurrentHashMap<String, K> LJIIIIZZ() {
        return (ConcurrentHashMap) this.LIZ.getValue();
    }

    public final boolean LJIIJ(C889203St config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return TextUtils.equals(config.LIZIZ(), LJIIIZ());
    }
}
