package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.compat;

import X.C0M8W;
import X.C0M9T;
import X.C0M9W;
import X.InterfaceC546960LQl;
import X.InterfaceC567400M7b;
import X.InterfaceC567540M7p;
import X.InterfaceC567750M8k;
import X.InterfaceC568000M9j;
import Y.AFunctionS446S0100000_13;
import com.bytedance.creativex.mediaimport.repository.internal.main.DefaultMaterialRepositoryReleaser;
import com.bytedance.creativex.mediaimport.repository.internal.publisher.DefaultMaterialPublisher;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.Single;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultIMAlbumPublisher extends DefaultMaterialPublisher<Pair<? extends MediaAlbum2, ? extends List<MediaModel>>, Map<InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>>> {
    public final C0M9W LJIILIIL;

    @Override // com.bytedance.creativex.mediaimport.repository.internal.publisher.DefaultMaterialPublisher
    public final C0M9T<Pair<? extends MediaAlbum2, ? extends List<MediaModel>>, Map<InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>>> LIZLLL() {
        return new C0M9T<Pair<? extends MediaAlbum2, ? extends List<MediaModel>>, Map<InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>>>() { // from class: X.0M9O
            @Override // X.C0M9U
            public final Single<List<Pair<MediaAlbum2, List<MediaModel>>>> next() {
                return C0M9S.LIZ(this);
            }

            @Override // X.C0M9U
            public final boolean hasNext() {
                return this.LIZ.LJI().hasNext();
            }

            @Override // X.C0M9U
            public final Single<Pair<List<Pair<MediaAlbum2, List<MediaModel>>>, Unit>> LIZ() {
                C0M8W<Pair<? extends MediaAlbum2, ? extends List<MediaModel>>, Map<InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>>> c0m8wLJI = this.LIZ.LJI();
                Intrinsics.checkNotNull(c0m8wLJI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.compat.IAlbumModelIterator");
                if (c0m8wLJI.LIZJ().isCacheIdle()) {
                    return this.LIZ.LJI().nextWithExtra(LivePhotoEditExperiments.DEFAULT);
                }
                return this.LIZ.LJI().nextWithExtra(this.LIZ.LJIILIIL.nextIndex());
            }

            @Override // X.C0M9T
            public final Single<? extends List<Pair<? extends MediaAlbum2, ? extends List<MediaModel>>>> LIZIZ(List<? extends InterfaceC568000M9j> materialList) {
                Intrinsics.checkNotNullParameter(materialList, "materialList");
                return this.LIZ.LJI().LIZIZ(materialList);
            }
        };
    }

    @Override // com.bytedance.creativex.mediaimport.repository.internal.publisher.DefaultMaterialPublisher
    public final C0M8W<Pair<? extends MediaAlbum2, ? extends List<MediaModel>>, Map<InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>>> LJ() {
        return new InterfaceC567400M7b() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.compat.DefaultIMAlbumPublisher$createOuterIterator$1
            public final /* synthetic */ InterfaceC567400M7b a;

            @Override // X.C0M8W
            public final Single<? extends List<Pair<? extends MediaAlbum2, ? extends List<MediaModel>>>> LIZIZ(List<? extends InterfaceC568000M9j> materialList) {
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
            public final Single<List<Pair<MediaAlbum2, List<MediaModel>>>> next(int i) {
                return this.a.next(i);
            }

            {
                C0M8W<Pair<? extends MediaAlbum2, ? extends List<MediaModel>>, Map<InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>>> c0m8wLJI = this.b.LJI();
                Intrinsics.checkNotNull(c0m8wLJI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.compat.IAlbumModelIterator");
                this.a = (InterfaceC567400M7b) c0m8wLJI;
            }

            @Override // com.bytedance.creativex.mediaimport.repository.api.IDataIterator
            public final Single<Pair<List<Pair<MediaAlbum2, List<MediaModel>>>, Unit>> nextWithExtra(int i) {
                if (this.b.LJIIIZ.get()) {
                    Single<Pair<List<Pair<MediaAlbum2, List<MediaModel>>>, Unit>> singleJust = Single.just(TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), Unit.INSTANCE));
                    Intrinsics.checkNotNull(singleJust);
                    return singleJust;
                }
                Single map = this.b.LJI().nextWithExtra(i).map(new AFunctionS446S0100000_13(new ALambdaS897S0100000_13(this.b, 434), 21));
                Intrinsics.checkNotNull(map);
                return map;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultIMAlbumPublisher(Function0<? extends InterfaceC567400M7b> albumModelIteratorProvider, C0M9W iteratorIndexer, DefaultMaterialRepositoryReleaser repositoryReleaser) {
        super(albumModelIteratorProvider, iteratorIndexer, repositoryReleaser);
        Intrinsics.checkNotNullParameter(albumModelIteratorProvider, "albumModelIteratorProvider");
        Intrinsics.checkNotNullParameter(iteratorIndexer, "iteratorIndexer");
        Intrinsics.checkNotNullParameter(repositoryReleaser, "repositoryReleaser");
        this.LJIILIIL = iteratorIndexer;
    }
}
