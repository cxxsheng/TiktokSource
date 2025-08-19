package com.ss.android.ugc.aweme.socialnotice.jedi;

import X.C15F6;
import X.C194832114h;
import X.C194833114i;
import X.C346040Dah;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.fetcher.IFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.api.QueryLikeUserListApi;
import com.ss.android.ugc.aweme.socialnotice.bean.LikeUserList;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LikeUserListRepository extends Repository {
    public final C194832114h a;

    /* JADX WARN: Type inference failed for: r2v0, types: [X.114h, com.bytedance.jedi.model.fetcher.IFetcher] */
    public LikeUserListRepository() {
        ?? r2 = new AbstractFetcher<Long, List<? extends User>, C194833114i, LikeUserList>() { // from class: X.114h
            public final QueryLikeUserListApi LIZ;

            {
                QueryLikeUserListApi.LIZ.getClass();
                this.LIZ = C114T.LIZ();
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object obj) {
                C194833114i req = (C194833114i) obj;
                Intrinsics.checkNotNullParameter(req, "req");
                return Long.valueOf(req.LIZ);
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable<LikeUserList> requestActual(C194833114i c194833114i) {
                C194833114i req = c194833114i;
                Intrinsics.checkNotNullParameter(req, "req");
                Logger.getLogger(C194832114h.class.getName()).warning(req.toString());
                Observable<LikeUserList> observableSubscribeOn = this.LIZ.obtainLikeUserList(req.LIZ, req.LIZIZ, req.LIZJ, req.LIZLLL, req.LJ, req.LJFF).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                return observableSubscribeOn;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object obj) {
                LikeUserList resp = (LikeUserList) obj;
                Intrinsics.checkNotNullParameter(req, "req");
                Intrinsics.checkNotNullParameter(resp, "resp");
                if (resp.status_code == 0) {
                    List<User> userList = resp.getUserList();
                    if (userList != null && userList.size() == 0) {
                        return null;
                    }
                    return resp.getUserList();
                }
                return null;
            }
        };
        this.a = r2;
        keySyncTo((IFetcher) r2, new C346040Dah<User>() { // from class: X.1131
        }, new Function1<C15F6<Long, List<? extends User>, Unit, List<? extends User>>, Unit>() { // from class: com.ss.android.ugc.aweme.socialnotice.jedi.LikeUserListRepository$special$$inlined$syncAppendedListTo$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C15F6<Long, List<? extends User>, Unit, List<? extends User>> c15f6) {
                C15F6<Long, List<? extends User>, Unit, List<? extends User>> keySyncTo = c15f6;
                Intrinsics.checkNotNullParameter(keySyncTo, "$this$keySyncTo");
                Function2<Long, List<? extends User>, Unit> function2 = new Function2<Long, List<? extends User>, Unit>() { // from class: com.ss.android.ugc.aweme.socialnotice.jedi.LikeUserListRepository$special$$inlined$syncAppendedListTo$default$1.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Long l, List<? extends User> list) {
                        if (Intrinsics.areEqual(Long.class, Unit.class)) {
                            if (l == 0) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Unit");
                            }
                            return l;
                        }
                        if (Intrinsics.areEqual(Unit.class, Unit.class)) {
                            return Unit.INSTANCE;
                        }
                        throw new RuntimeException();
                    }
                };
                keySyncTo.getClass();
                keySyncTo.LIZIZ = function2;
                keySyncTo.LIZJ = new Function3<Long, List<? extends User>, List<? extends User>, List<? extends User>>() { // from class: com.ss.android.ugc.aweme.socialnotice.jedi.LikeUserListRepository$special$$inlined$syncAppendedListTo$default$1.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ List<? extends User> invoke(Long l, List<? extends User> list, List<? extends User> list2) {
                        List<? extends User> listEmptyList = list;
                        List<? extends User> listEmptyList2 = list2;
                        if (l.longValue() == 0) {
                            if (listEmptyList == null) {
                                return null;
                            }
                            return listEmptyList;
                        }
                        if (listEmptyList2 == null) {
                            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        if (listEmptyList != null) {
                            return CollectionsKt___CollectionsKt.plus((Collection) listEmptyList2, (Iterable) listEmptyList);
                        }
                        throw new RuntimeException();
                    }
                };
                return Unit.INSTANCE;
            }
        });
    }

    public final Observable LJJ(long j, int i, long j2, int i2, long j3) {
        Observable<LikeUserList> observableObserveOn = request(new C194833114i(j, i, j2, i2, j3)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
