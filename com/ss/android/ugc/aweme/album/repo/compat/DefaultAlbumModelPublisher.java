package com.ss.android.ugc.aweme.album.repo.compat;

import X.C099G;
import X.C0M8U;
import X.C0M8W;
import X.C0M9T;
import X.C0M9W;
import X.InterfaceC546960LQl;
import X.InterfaceC567560M7r;
import X.InterfaceC567750M8k;
import com.bytedance.creativex.mediaimport.repository.internal.main.DefaultMaterialRepositoryReleaser;
import com.bytedance.creativex.mediaimport.repository.internal.publisher.DefaultMaterialPublisher;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.Single;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultAlbumModelPublisher extends DefaultMaterialPublisher<C099G, Map<InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>>> implements C0M8U {
    public final C0M9W LJIILIIL;
    public final DefaultMaterialRepositoryReleaser LJIILJJIL;

    @Override // com.bytedance.creativex.mediaimport.repository.internal.publisher.DefaultMaterialPublisher
    public final C0M9T<C099G, Map<InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>>> LIZLLL() {
        return new C0M9T<C099G, Map<InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>>>() { // from class: X.0M9N
            @Override // X.C0M9U
            public final Single<List<C099G>> next() {
                return C0M9S.LIZ(this);
            }

            @Override // X.C0M9U
            public final boolean hasNext() {
                return this.LIZ.LJI().hasNext();
            }

            @Override // X.C0M9U
            public final Single<Pair<List<C099G>, Unit>> LIZ() {
                C0M8W<C099G, Map<InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>>> c0m8wLJI = this.LIZ.LJI();
                Intrinsics.checkNotNull(c0m8wLJI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.repo.compat.IAlbumModelIterator");
                if (c0m8wLJI.LIZJ().isCacheIdle()) {
                    return this.LIZ.LJI().nextWithExtra(LivePhotoEditExperiments.DEFAULT);
                }
                return this.LIZ.LJI().nextWithExtra(this.LIZ.LJIILIIL.nextIndex());
            }

            @Override // X.C0M9T
            public final Single<? extends List<C099G>> LIZIZ(List<? extends InterfaceC568000M9j> materialList) {
                Intrinsics.checkNotNullParameter(materialList, "materialList");
                return this.LIZ.LJI().LIZIZ(materialList);
            }
        };
    }

    @Override // com.bytedance.creativex.mediaimport.repository.internal.publisher.DefaultMaterialPublisher
    public final C0M8W<C099G, Map<InterfaceC546960LQl, ? extends Class<? extends InterfaceC567750M8k>>> LJ() {
        return new DefaultAlbumModelPublisher$createOuterIterator$1(this);
    }

    @Override // X.C0M8U
    public final void release() {
        this.LJIILJJIL.release();
    }

    @Override // X.C0M8U
    public final InterfaceC567560M7r iterator() {
        LIZJ(false);
        if (this.LJ == null) {
            this.LJ = new DefaultAlbumModelPublisher$createOuterIterator$1(this);
        }
        Object obj = this.LJ;
        if (obj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("outerIterator");
            obj = null;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.repo.compat.IAlbumModelIterator");
        return (InterfaceC567560M7r) obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultAlbumModelPublisher(Function0<? extends InterfaceC567560M7r> albumModelIteratorProvider, C0M9W iteratorIndexer, DefaultMaterialRepositoryReleaser repositoryReleaser) {
        super(albumModelIteratorProvider, iteratorIndexer, repositoryReleaser);
        Intrinsics.checkNotNullParameter(albumModelIteratorProvider, "albumModelIteratorProvider");
        Intrinsics.checkNotNullParameter(iteratorIndexer, "iteratorIndexer");
        Intrinsics.checkNotNullParameter(repositoryReleaser, "repositoryReleaser");
        this.LJIILIIL = iteratorIndexer;
        this.LJIILJJIL = repositoryReleaser;
    }
}
