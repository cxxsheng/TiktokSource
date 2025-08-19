package com.ss.android.ugc.aweme.friends.friendlist.repository;

import X.C01FF;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.story.shootvideo.friends.model.KnowFriendList;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FriendListFetcher extends AbstractFetcher<Integer, List<? extends User>, C01FF, KnowFriendList> {
    public static final Lazy LIZ;

    static {
        new FriendListFetcher();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(327));
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertKeyActual(Object req) {
        Intrinsics.checkNotNullParameter(req, "req");
        req.getClass();
        return 0;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable<KnowFriendList> requestActual(C01FF req) {
        Intrinsics.checkNotNullParameter(req, "req");
        QueryFriendListApi queryFriendListApi = (QueryFriendListApi) LIZ.getValue();
        req.getClass();
        Observable<KnowFriendList> observableSubscribeOn = queryFriendListApi.getFriendList(0, 0, 0).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertValActual(Object req, Object obj) {
        KnowFriendList resp = (KnowFriendList) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (resp.status_code == 0) {
            return resp.getUserList();
        }
        return null;
    }
}
