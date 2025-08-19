package com.ss.android.ugc.aweme.closefriends.runtime.util;

import Y.AFunctionS467S0100000_35;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentCameraEventBus {
    public static final BehaviorSubject<List<Integer>> LIZ;

    static {
        BehaviorSubject<List<Integer>> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        LIZ = behaviorSubjectCreateDefault;
    }

    public static void LIZIZ(int i) {
        BehaviorSubject<List<Integer>> behaviorSubject = LIZ;
        List<Integer> value = behaviorSubject.getValue();
        if (value == null) {
            value = CollectionsKt__CollectionsKt.emptyList();
        }
        behaviorSubject.onNext(CollectionsKt___CollectionsKt.plus((Collection<? extends Integer>) value, Integer.valueOf(i)));
    }

    public static Observable LIZ(final int i) {
        BehaviorSubject<List<Integer>> behaviorSubject = LIZ;
        final Function1<List<? extends Integer>, Boolean> function1 = new Function1<List<? extends Integer>, Boolean>() { // from class: com.ss.android.ugc.aweme.closefriends.runtime.util.MomentCameraEventBus$observeEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(List<? extends Integer> list) {
                List<? extends Integer> it = list;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(it.contains(Integer.valueOf(i)));
            }
        };
        Observable observableObserveOn = behaviorSubject.filter(new Predicate(function1) { // from class: X.0w9f
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(function1, "function");
                this.a = function1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS467S0100000_35(AFLambdaS356S0000000_4.get$arr$(204), 2)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
