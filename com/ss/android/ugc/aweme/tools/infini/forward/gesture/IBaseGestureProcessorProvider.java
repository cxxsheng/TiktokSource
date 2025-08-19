package com.ss.android.ugc.aweme.tools.infini.forward.gesture;

import X.AbstractC762950Tpa;
import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes11.dex */
public interface IBaseGestureProcessorProvider {
    public static final Companion LIZ = Companion.LIZ;

    /* loaded from: classes12.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<List<IBaseGestureProcessorProvider>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(888));
    }

    AbstractC762950Tpa LIZ(Context context, CreationData creationData, Pair<Integer, Integer> pair);

    boolean LIZIZ(String str);
}
