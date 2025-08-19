package com.ss.android.ugc.aweme.homepage.tab;

import X.AbstractC21647719h2;
import Y.AObjectS182S0100000_46;
import Y.AObserverS273S0100000_46;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class BaseTabVisibilityManager {
    public final FragmentActivity LIZ;
    public final Lazy LIZIZ;

    public abstract void LIZLLL(String str);

    public abstract void LJ(String str);

    public final AbstractC21647719h2 LIZJ() {
        return (AbstractC21647719h2) this.LIZIZ.getValue();
    }

    public BaseTabVisibilityManager(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 766));
        LIZJ().rl1(activity, new AObserverS273S0100000_46(this, 24));
        CleanModeExecutor.INSTANCE.observeNonHolderClean(activity, new AObjectS182S0100000_46(this, 140));
    }
}
