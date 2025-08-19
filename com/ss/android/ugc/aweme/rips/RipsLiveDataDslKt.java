package com.ss.android.ugc.aweme.rips;

import X.C294580BZt;
import Y.AObserverS384S0200000_4;
import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Transformations;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS91S0400000_13;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* loaded from: classes39.dex */
public final class RipsLiveDataDslKt {
    public static final <T> LiveData<T> LIZ(LiveData<T> distinctUntilChanged) {
        Intrinsics.checkNotNullParameter(distinctUntilChanged, "$this$distinctUntilChanged");
        LiveData<T> liveDataDistinctUntilChanged = Transformations.distinctUntilChanged(distinctUntilChanged);
        Intrinsics.checkNotNullExpressionValue(liveDataDistinctUntilChanged, "Transformations.distinctUntilChanged(this)");
        return liveDataDistinctUntilChanged;
    }

    public static final <T, U> LiveData<U> LIZIZ(LiveData<T> field, KProperty1<T, ? extends U> field2) {
        Intrinsics.checkNotNullParameter(field, "$this$field");
        Intrinsics.checkNotNullParameter(field2, "field");
        return LIZ(LJI(field, new ALambdaS927S0100000_43(field2, 405)));
    }

    public static final MediatorLiveData LJFF(LiveData filter, Function1 block) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        Intrinsics.checkNotNullParameter(block, "block");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(filter, new AObserverS384S0200000_4(block, mediatorLiveData, 6));
        return mediatorLiveData;
    }

    public static final <T, U> LiveData<U> LJI(LiveData<T> map, final Function1<? super T, ? extends U> mapper) {
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        LiveData<U> map2 = Transformations.map(map, new Function() { // from class: X.187H
            @Override // androidx.arch.core.util.Function
            public final /* synthetic */ Object apply(Object obj) {
                return mapper.invoke(obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "Transformations.map(this, mapper)");
        return map2;
    }

    public static final MediatorLiveData LJ(LiveData fields, KProperty1 field1, KProperty1 field2) {
        Intrinsics.checkNotNullParameter(fields, "$this$fields");
        Intrinsics.checkNotNullParameter(field1, "field1");
        Intrinsics.checkNotNullParameter(field2, "field2");
        LiveData distinctUntilChanged = LJI(fields, new ALambdaS481S0200000_8(field1, field2, 97));
        AFLambdaS415S0000000_2 compare = AFLambdaS415S0000000_2.get$arr$(35);
        Intrinsics.checkNotNullParameter(distinctUntilChanged, "$this$distinctUntilChanged");
        Intrinsics.checkNotNullParameter(compare, "compare");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(distinctUntilChanged, new C294580BZt(mediatorLiveData, compare));
        return mediatorLiveData;
    }

    public static final LiveData LIZJ(LiveData fields, PropertyReference1Impl field1, PropertyReference1Impl field2, Function2 combiner) {
        Intrinsics.checkNotNullParameter(fields, "$this$fields");
        Intrinsics.checkNotNullParameter(field1, "field1");
        Intrinsics.checkNotNullParameter(field2, "field2");
        Intrinsics.checkNotNullParameter(combiner, "combiner");
        return LIZ(LJI(fields, new ALambdaS236S0300000_13(combiner, field1, field2, 28)));
    }

    public static final LiveData LIZLLL(LiveData fields, PropertyReference1Impl field1, PropertyReference1Impl field2, PropertyReference1Impl field3, Function3 combiner) {
        Intrinsics.checkNotNullParameter(fields, "$this$fields");
        Intrinsics.checkNotNullParameter(field1, "field1");
        Intrinsics.checkNotNullParameter(field2, "field2");
        Intrinsics.checkNotNullParameter(field3, "field3");
        Intrinsics.checkNotNullParameter(combiner, "combiner");
        return LIZ(LJI(fields, new ALambdaS91S0400000_13(combiner, field1, field2, field3, 9)));
    }
}
