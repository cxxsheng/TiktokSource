package com.ss.android.ugc.aweme.album.als.search;

import X.C0QUG;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class AlbumSearchComponent$sceneActions$1$12 extends FunctionReferenceImpl implements Function3<String, C0QUG, Integer, Unit> {
    public AlbumSearchComponent$sceneActions$1$12(Object obj) {
        super(3, obj, AlbumSearchComponent.class, "recSearchCategoryTagClick", "recSearchCategoryTagClick(Ljava/lang/String;Lcom/ss/android/ugc/aweme/album/als/search/holder/AlbumSearchRecData;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(String str, C0QUG c0qug, Integer num) {
        invoke(str, c0qug, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(String p0, C0QUG p1, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        AlbumSearchComponent albumSearchComponent = (AlbumSearchComponent) this.receiver;
        albumSearchComponent.D0();
        if (albumSearchComponent.t0(p0)) {
            AvAlbumMobUtilsKt.LJIILLIIL(albumSearchComponent.z0(), p0, i, "search_middle_page", p1.LIZ);
            AvAlbumMobUtilsKt.LJIIL(albumSearchComponent.z0(), p0, "recommend_related_picture_middle_page");
        }
    }
}
