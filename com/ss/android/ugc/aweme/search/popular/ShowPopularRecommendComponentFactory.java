package com.ss.android.ugc.aweme.search.popular;

import X.C1068860doP;
import X.InterfaceC1071960dtP;
import X.InterfaceC1071980dtR;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.PhotosPage;
import com.ss.android.ugc.aweme.search.popular.ShowPopularRecommendEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class ShowPopularRecommendComponentFactory implements IFlowPageComponentFactory {
    public static ShowPopularRecommendComponentFactory LIZLLL() {
        return new ShowPopularRecommendComponentFactory();
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final boolean LIZ(C1068860doP pageData) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final List<PhotosPage> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new PhotosPage[]{PhotosPage.DETAIL_NEW, PhotosPage.DETAIL_OLD});
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.IFlowPageComponentFactory
    public final InterfaceC1071980dtR LIZJ(final InterfaceC1071960dtP pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        return new AbsFlowPageComponent(pageContext) { // from class: X.0dtZ
            @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.page.extend.AbsFlowPageComponent, X.InterfaceC1072050dtY
            public final void onFinish() {
                String awemeId = LIZIZ().getAwemeId();
                if (LIZIZ().getPageType() == 9 && awemeId != null && !StringsKt__StringsKt.isBlank(awemeId)) {
                    EventBusWrapper.post(new ShowPopularRecommendEvent(awemeId));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(pageContext);
                Intrinsics.checkNotNullParameter(pageContext, "pageContext");
            }
        };
    }
}
