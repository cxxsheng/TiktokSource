package com.ss.android.ugc.aweme.friends.friendlist.repository;

import X.AnonymousClass1137;
import X.C19343610fH;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FamiliarListFetcher extends AbstractFetcher<Integer, List<? extends User>, AnonymousClass1137, FamiliarUserList> {
    public static final FamiliarListFetcher LIZ = new FamiliarListFetcher();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(326));

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertKeyActual(Object obj) {
        AnonymousClass1137 req = (AnonymousClass1137) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        return Integer.valueOf(req.LIZIZ);
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable<FamiliarUserList> requestActual(AnonymousClass1137 anonymousClass1137) {
        AnonymousClass1137 req = anonymousClass1137;
        Intrinsics.checkNotNullParameter(req, "req");
        Observable<FamiliarUserList> observableSubscribeOn = ((QueryFriendListApi) LIZIZ.getValue()).getFamiliarList(req.LIZ, req.LIZIZ, req.LIZJ, req.LIZLLL, req.LJ, C19343610fH.LIZIZ.LIZIZ().LIZIZ(), req.LJFF, req.LJI, req.LJII, req.LJIIIIZZ, req.LJIIIZ, req.LJIIJ).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertValActual(Object req, Object obj) {
        FamiliarUserList resp = (FamiliarUserList) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (resp.status_code == 0) {
            return resp.getUserList();
        }
        return null;
    }
}
