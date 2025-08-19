package com.bytedance.creativex.mediaimport.repository.api;

import Y.AFunctionS446S0100000_13;
import io.reactivex.Single;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public interface IDataIterator<DATA, EXTRA> {
    boolean hasNext();

    Single<List<DATA>> next(int i);

    Single<Pair<List<DATA>, EXTRA>> nextWithExtra(int i);

    public static final class DefaultImpls {
        public static <DATA, EXTRA> Single<List<DATA>> LIZ(IDataIterator<DATA, EXTRA> iDataIterator, int i) {
            Single<List<DATA>> single = (Single<List<DATA>>) iDataIterator.nextWithExtra(i).map(new AFunctionS446S0100000_13(AFLambdaS367S0000000_13.get$arr$(19), 2));
            Intrinsics.checkNotNullExpressionValue(single, "map(...)");
            return single;
        }
    }
}
