package com.ss.android.ugc.aweme.homepage.tab.monitor.stat;

import androidx.lifecycle.LifecycleOwner;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

/* loaded from: classes42.dex */
public interface IStateSeriesManager {
    public static final Companion k1 = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<WeakHashMap<LifecycleOwner, IStateSeriesManager>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(335));
    }

    void LIZ(String str, String str2, String str3, Map<String, String> map);

    void LIZIZ(long j, String str, String str2);

    void LIZJ(String str, String str2);
}
