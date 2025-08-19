package com.ss.android.ugc.aweme.album.repo.compat;

import X.C099G;
import X.C0M8W;
import X.InterfaceC546960LQl;
import X.InterfaceC567540M7p;
import X.InterfaceC567560M7r;
import X.InterfaceC567750M8k;
import X.InterfaceC568000M9j;
import Y.AFunctionS446S0100000_13;
import io.reactivex.Single;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultAlbumModelPublisher$createOuterIterator$1 implements InterfaceC567560M7r {
    public final /* synthetic */ InterfaceC567560M7r a;
    public final /* synthetic */ DefaultAlbumModelPublisher b;

    @Override // X.C0M8W
    public final Single<? extends List<C099G>> LIZIZ(List<? extends InterfaceC568000M9j> materialList) {
        Intrinsics.checkNotNullParameter(materialList, "materialList");
        return this.a.LIZIZ(materialList);
    }

    @Override // X.C0M8W
    public final InterfaceC567540M7p LIZJ() {
        return this.a.LIZJ();
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
    public final Single<List<C099G>> next(int i) {
        return this.a.next(i);
    }

    public DefaultAlbumModelPublisher$createOuterIterator$1(DefaultAlbumModelPublisher defaultAlbumModelPublisher) {
        this.b = defaultAlbumModelPublisher;
        C0M8W<C099G, Map<InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>>> c0m8wLJI = defaultAlbumModelPublisher.LJI();
        Intrinsics.checkNotNull(c0m8wLJI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.repo.compat.IAlbumModelIterator");
        this.a = (InterfaceC567560M7r) c0m8wLJI;
    }

    @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
    public final Single<Pair<List<C099G>, Unit>> nextWithExtra(int i) {
        if (this.b.LJIIIZ.get()) {
            Single<Pair<List<C099G>, Unit>> singleJust = Single.just(TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), Unit.INSTANCE));
            Intrinsics.checkNotNull(singleJust);
            return singleJust;
        }
        Single map = this.b.LJI().nextWithExtra(i).map(new AFunctionS446S0100000_13(new ALambdaS897S0100000_13(this.b, 68), 11));
        Intrinsics.checkNotNull(map);
        return map;
    }
}
