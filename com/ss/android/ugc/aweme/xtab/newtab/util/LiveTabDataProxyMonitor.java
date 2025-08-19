package com.ss.android.ugc.aweme.xtab.newtab.util;

import X.C933520aI7;
import X.InterfaceC933700aIP;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RequestSourceType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class LiveTabDataProxyMonitor {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1034));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1036));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1033));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1035));

    public final InterfaceC933700aIP LIZ(C933520aI7 c933520aI7) {
        RefreshType refreshType;
        RefreshType refreshType2;
        if (c933520aI7 != null) {
            refreshType = c933520aI7.LIZIZ;
        } else {
            refreshType = null;
        }
        if (refreshType == RefreshType.FULL) {
            RequestSourceType requestSourceType = c933520aI7.LJ;
            if (requestSourceType == RequestSourceType.SPLIT_FEED) {
                return (InterfaceC933700aIP) this.LIZJ.getValue();
            }
            if (requestSourceType == RequestSourceType.SPLIT_REVISIT) {
                return (InterfaceC933700aIP) this.LIZLLL.getValue();
            }
            return (InterfaceC933700aIP) this.LIZ.getValue();
        }
        if (c933520aI7 != null) {
            refreshType2 = c933520aI7.LIZIZ;
        } else {
            refreshType2 = null;
        }
        if (refreshType2 != RefreshType.REVISIT) {
            return null;
        }
        return (InterfaceC933700aIP) this.LIZIZ.getValue();
    }
}
