package com.ss.android.ugc.aweme.friends.friendlist.repository;

import X.AnonymousClass1134;
import X.C382960Et9;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.ss.android.ugc.aweme.friends.friendlist.RelationList;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RelationListFetcher extends AbstractFetcher<String, List<C382960Et9>, AnonymousClass1134, RelationList> {
    public static final RelationListFetcher LIZ = new RelationListFetcher();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(331));

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertKeyActual(Object obj) {
        AnonymousClass1134 req = (AnonymousClass1134) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        return req.LIZIZ;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable<RelationList> requestActual(AnonymousClass1134 anonymousClass1134) {
        AnonymousClass1134 req = anonymousClass1134;
        Intrinsics.checkNotNullParameter(req, "req");
        Observable<RelationList> observableSubscribeOn = ((QueryFriendListApi) LIZIZ.getValue()).getRelationList(req.LIZ, req.LIZIZ).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertValActual(Object req, Object obj) {
        RelationList relationList = (RelationList) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        if (relationList != null && relationList.status_code == 0) {
            return relationList.LJJLIIIJLJLI();
        }
        return null;
    }
}
