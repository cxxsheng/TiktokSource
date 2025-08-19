package com.ss.android.ugc.aweme.friends.friendlist.repository;

import X.AnonymousClass1134;
import X.AnonymousClass1137;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.repository.Repository;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FriendListRepository extends Repository {
    public static final FriendListRepository a = new FriendListRepository();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(328));
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(329));

    public static Observable LJJ(AnonymousClass1137 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return ((AbstractFetcher) b.getValue()).request(params);
    }

    public static Observable LJJI(String relationTypeList) {
        Intrinsics.checkNotNullParameter(relationTypeList, "relationTypeList");
        Observable observableObserveOn = ((AbstractFetcher) c.getValue()).request(new AnonymousClass1134(relationTypeList)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
