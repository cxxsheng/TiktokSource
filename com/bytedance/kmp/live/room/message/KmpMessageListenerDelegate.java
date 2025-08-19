package com.bytedance.kmp.live.room.message;

import X.C0GAZ;
import X.C970920bGR;
import com.GlobalProxyLancet;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.ALambdaS960S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes17.dex */
public final class KmpMessageListenerDelegate {
    public final String LIZ;
    public final KType LIZIZ;
    public final CoroutineScope LIZJ;
    public final LinkedHashSet<C0GAZ> LIZLLL;
    public final C970920bGR LJ;

    public KmpMessageListenerDelegate(String method, KType type) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = method;
        this.LIZIZ = type;
        this.LIZJ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault());
        this.LIZLLL = new LinkedHashSet<>();
        this.LJ = new C970920bGR(new ALambdaS960S0100000_23(this, 4));
    }
}
