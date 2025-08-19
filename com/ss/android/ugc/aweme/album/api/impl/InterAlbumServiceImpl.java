package com.ss.android.ugc.aweme.album.api.impl;

import X.C0M80;
import X.C1879610yu4;
import X.C418110GKw;
import X.C678150Qc6;
import X.C678160Qc7;
import X.C678200QcB;
import X.C679210Qdo;
import X.InterfaceC678110Qc2;
import X.InterfaceC678670Qcw;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.mediachoose.data.MediaRepository;
import com.ss.android.ugc.aweme.album.performance.AlbumMediaTypeNavigatorNitaView;
import com.ss.android.ugc.aweme.album.performance.AlbumMvImageChooseAdapterHeaderItemNitaView;
import com.ss.android.ugc.aweme.album.performance.AlbumMvImageChooseAdapterItemNitaView;
import com.ss.android.ugc.aweme.album.repo.MediaRepoManager;
import com.ss.android.ugc.aweme.album.repo.QueryMediaTypes;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.ToolsAlbumFirstFrameOptPreloadLayout;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class InterAlbumServiceImpl implements InterfaceC678670Qcw {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(71));

    @Override // X.InterfaceC678670Qcw
    public final void LJIIIIZZ() {
        QueryMediaTypes queryMediaTypes = MediaRepoManager.e;
        MediaRepoManager.Companion.LIZ();
    }

    @Override // X.InterfaceC678670Qcw
    public final void LIZ() {
        ((ArrayList) ((C678160Qc7) this.LIZ.getValue()).LIZIZ).clear();
    }

    @Override // X.InterfaceC678670Qcw
    public final void LJIIJ() {
        MediaRepository.e.getValue().d.clear();
    }

    @Override // X.InterfaceC678670Qcw
    public final List<MediaModel> LJII() {
        C678160Qc7 c678160Qc7 = (C678160Qc7) this.LIZ.getValue();
        c678160Qc7.getClass();
        return new ArrayList(c678160Qc7.LIZIZ);
    }

    @Override // X.InterfaceC678670Qcw
    public final void LIZLLL() {
        if (ToolsAlbumFirstFrameOptPreloadLayout.LIZ()) {
            Nita nita = Nita.INSTANCE;
            nita.getClass();
            if (!Nita.LJIIJJI(R.layout.__res_0x7f0d449f, null, "AlbumMediaTypeNavigator")) {
                ToolsLogUtil.i(C418110GKw.LIZIZ, "AlbumNitaViewUtils", "preCreateNitaView");
                Nita.LJ(null, "AlbumMediaTypeNavigator");
                nita.addNitaView(new AlbumMediaTypeNavigatorNitaView());
                nita.preCreateView("AlbumMediaTypeNavigator", 4, null);
                Nita.LJ(null, "AlbumMvImageChooseAdapterHeaderItem");
                nita.addNitaView(new AlbumMvImageChooseAdapterHeaderItemNitaView());
                nita.preCreateView("AlbumMvImageChooseAdapterHeaderItem", 1, null);
                Nita.LJ(null, "AlbumMvImageChooseAdapterItem");
                nita.addNitaView(new AlbumMvImageChooseAdapterItemNitaView());
                nita.preCreateView("AlbumMvImageChooseAdapterItem", ((Number) ToolsAlbumFirstFrameOptPreloadLayout.LIZJ.getValue()).intValue(), null);
            }
        }
    }

    @Override // X.InterfaceC678670Qcw
    public final void LJ(MediaModel mediaModel) {
        C678160Qc7 c678160Qc7 = (C678160Qc7) this.LIZ.getValue();
        if (mediaModel == null) {
            c678160Qc7.getClass();
        } else {
            if (((ArrayList) c678160Qc7.LIZIZ).contains(mediaModel)) {
                return;
            }
            ((ArrayList) c678160Qc7.LIZIZ).add(mediaModel);
        }
    }

    @Override // X.InterfaceC678670Qcw
    public final Observable LJFF(C678150Qc6 mediaRequestParam, C678200QcB mediaRequestType) {
        Intrinsics.checkNotNullParameter(mediaRequestParam, "mediaRequestParam");
        Intrinsics.checkNotNullParameter(mediaRequestType, "mediaRequestType");
        return MediaRepository.e.getValue().LJJ(mediaRequestParam, mediaRequestType, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0M81] */
    @Override // X.InterfaceC678670Qcw
    public final void LJI(LifecycleOwner lifecycleOwner, boolean z) {
        QueryMediaTypes queryMediaTypes;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (z) {
            queryMediaTypes = QueryMediaTypes.OnlyPhotos;
        } else {
            queryMediaTypes = QueryMediaTypes.All;
        }
        new MediaRepoManager(lifecycleOwner, queryMediaTypes, false).LIZJ(new C0M80() { // from class: X.0M81
            @Override // X.C0M80
            public final void onFailed(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // X.C0M80
            public final void LIZIZ(List<? extends C099G> albumModels) {
                Intrinsics.checkNotNullParameter(albumModels, "albumModels");
            }

            @Override // X.C0M80
            public final void LIZ(List<? extends C099G> albumModels) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(albumModels, "albumModels");
                C418110GKw c418110GKw = C418110GKw.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadMediaRepository onLoaded() finished with: albumModels = ");
                C099G c099g = (C099G) CollectionsKt___CollectionsKt.firstOrNull((List) albumModels);
                if (c099g != null) {
                    numValueOf = Integer.valueOf(c099g.LIZ());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C1G59.LIZLLL(c418110GKw, "MediaRepoManager", StringBuilderCache.release(sb));
            }
        });
    }

    @Override // X.InterfaceC678670Qcw
    public final void LJIIIZ(int i, InterfaceC678110Qc2 interfaceC678110Qc2) {
        ((C678160Qc7) this.LIZ.getValue()).LIZ.LIZJ(i, 10, 0, false, false, interfaceC678110Qc2, 5);
    }

    @Override // X.InterfaceC678670Qcw
    public final void LIZJ(boolean z, int i, int i2, String fileUriPath, C679210Qdo dataSubscriber) {
        Intrinsics.checkNotNullParameter(fileUriPath, "fileUriPath");
        Intrinsics.checkNotNullParameter(dataSubscriber, "dataSubscriber");
        C1879610yu4.LIZJ(z, i, i2, fileUriPath, dataSubscriber);
    }

    @Override // X.InterfaceC678670Qcw
    public final void LIZIZ(int i, int i2, int i3, InterfaceC678110Qc2 interfaceC678110Qc2, int i4) {
        ((C678160Qc7) this.LIZ.getValue()).LIZ.LIZJ(i, i2, i3, true, true, interfaceC678110Qc2, i4);
    }
}
