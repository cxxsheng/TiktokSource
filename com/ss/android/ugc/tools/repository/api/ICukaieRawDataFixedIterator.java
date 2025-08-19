package com.ss.android.ugc.tools.repository.api;

import Y.AFunctionS462S0100000_29;
import io.reactivex.Single;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public interface ICukaieRawDataFixedIterator<DATA, EXTRA> {
    Single<Pair<List<DATA>, EXTRA>> LIZ();

    Single<List<DATA>> next();

    public static final class DefaultImpls {
        public static <DATA, EXTRA> Single<List<DATA>> LIZ(ICukaieRawDataFixedIterator<DATA, EXTRA> iCukaieRawDataFixedIterator) {
            Single<List<DATA>> single = (Single<List<DATA>>) iCukaieRawDataFixedIterator.LIZ().map(new AFunctionS462S0100000_29((Function1) AFLambdaS367S0000000_13.get$arr$(213), 37));
            Intrinsics.checkNotNullExpressionValue(single, "map(...)");
            return single;
        }
    }
}
