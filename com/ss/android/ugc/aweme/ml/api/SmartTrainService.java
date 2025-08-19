package com.ss.android.ugc.aweme.ml.api;

import X.C13A5;
import X.C500510JdG;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public interface SmartTrainService {

    public static final class Holder {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(646));
    }

    void addTrainTask(String str, List<C500510JdG> list, List<C500510JdG> list2, C13A5 c13a5);

    boolean getEnabled();
}
