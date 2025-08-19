package com.ss.android.ugc.aweme.miniluna.util.lunaactivitytracker;

import X.C2192451Aka;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

/* loaded from: classes42.dex */
public final class MiniLunaSceneTracker {
    public static final Lazy<MiniLunaSceneTracker> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(387));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(324));

    public final synchronized void LIZ(int i) {
        ((Set) this.LIZ.getValue()).remove(Integer.valueOf(i));
        if (((Set) this.LIZ.getValue()).isEmpty()) {
            EventBusWrapper.post(new C2192451Aka() { // from class: X.1AsY
            });
        }
    }
}
