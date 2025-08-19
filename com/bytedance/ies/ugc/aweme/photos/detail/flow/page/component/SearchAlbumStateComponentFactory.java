package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.component;

import X.C1068860doP;
import X.InterfaceC1071960dtP;
import X.InterfaceC1071980dtR;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.PhotosPage;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumJumpStyleAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumTitleAction;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.GeneralSearchColumnAutoPlayCardWhitelist;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchColumnAutoPlayExp;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SearchAlbumStateComponentFactory implements IFlowPageComponentFactory {
    public static SearchAlbumStateComponentFactory LIZLLL() {
        return new SearchAlbumStateComponentFactory();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final List<PhotosPage> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new PhotosPage[]{PhotosPage.DETAIL_NEW, PhotosPage.DETAIL_OLD});
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final InterfaceC1071980dtR LIZJ(InterfaceC1071960dtP pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        return new SearchAlbumStateComponent(pageContext);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final boolean LIZ(C1068860doP pageData) {
        boolean z;
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && iSearchServiceLIZIZ.M() != null && (((Boolean) SearchColumnAutoPlayExp.LIZ.getValue()).booleanValue() || GeneralSearchColumnAutoPlayCardWhitelist.LIZ(false))) {
            z = true;
        } else {
            z = false;
        }
        if (pageData.LIZ.getPageType() == 9) {
            if ((SearchAlbumJumpStyleAB.LIZ() && SearchAlbumTitleAction.LIZIZ()) || z) {
                return true;
            }
            return false;
        }
        return false;
    }
}
