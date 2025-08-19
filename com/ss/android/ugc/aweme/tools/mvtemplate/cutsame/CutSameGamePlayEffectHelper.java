package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame;

import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlinx.coroutines.Deferred;

/* loaded from: classes19.dex */
public final class CutSameGamePlayEffectHelper {
    public PthreadTimer LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(526));
    public final List<Deferred<Unit>> LJ = new ArrayList();
    public final Map<String, String> LJFF = new LinkedHashMap();

    public final int LIZ() {
        return (int) ((this.LIZJ * 0.3d) + (this.LIZLLL * 0.7d));
    }
}
