package com.bytedance.ies.ugc.aweme.photos.feed.component;

import X.C787602vf;
import com.bytedance.ies.ugc.aweme.horizon.mob.PhotosStatistics;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils;
import com.bytedance.ies.ugc.aweme.photos.mob.EndMultiPhotoConsumeEvent$Params;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFinishType;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EndMultiPhotoConsumeDetailComponentFactory implements IDetailComponentFactory {
    public static EndMultiPhotoConsumeDetailComponentFactory LIZLLL() {
        return new EndMultiPhotoConsumeDetailComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf("all");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final String getId() {
        return C787602vf.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final IDetailFeedComponent LIZJ(final DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        return new AbsDetailFeedComponent<FeedParam>(detailFeedContext) { // from class: X.0dv8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onDetailFinish(DetailFinishType finishType) {
                IFeedDataContext iFeedDataContextFeedDataContext;
                Aweme currentItem;
                Boolean boolValueOf;
                IFeedViewHolder currentViewHolderP;
                IFeedSlidesPhotosVM feedSlidesPhotosVM;
                IFeedViewHolder currentViewHolderP2;
                IFeedSlidesPhotosVM feedSlidesPhotosVM2;
                Intrinsics.checkNotNullParameter(finishType, "finishType");
                super.onDetailFinish(finishType);
                InterfaceC1659530tB6 feedContextNullable = getDetailFeedContext().getFeedContextNullable();
                Boolean boolValueOf2 = null;
                if (feedContextNullable == null || (iFeedDataContextFeedDataContext = feedContextNullable.feedDataContext()) == null || (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) == null || !C21629519e6.LJJJIL(currentItem)) {
                    return;
                }
                String eventType = getDetailFeedContext().LJJIL().getEventType();
                int iLJI = C0G0D.LJI(SlidesUtils.LIZLLL(currentItem, getDetailFeedContext().LJJIL().getEventType()));
                int iLJI2 = C0G0D.LJI(Integer.valueOf(currentItem.photosCurPos)) + 1;
                InterfaceC1659530tB6 feedContextNullable2 = getDetailFeedContext().getFeedContextNullable();
                if (feedContextNullable2 != null && (currentViewHolderP2 = feedContextNullable2.getCurrentViewHolderP()) != null && (feedSlidesPhotosVM2 = currentViewHolderP2.getFeedSlidesPhotosVM()) != null) {
                    boolValueOf = Boolean.valueOf(feedSlidesPhotosVM2.gb1());
                } else {
                    boolValueOf = null;
                }
                boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf);
                InterfaceC1659530tB6 feedContextNullable3 = getDetailFeedContext().getFeedContextNullable();
                if (feedContextNullable3 != null && (currentViewHolderP = feedContextNullable3.getCurrentViewHolderP()) != null && (feedSlidesPhotosVM = currentViewHolderP.getFeedSlidesPhotosVM()) != null) {
                    boolValueOf2 = Boolean.valueOf(feedSlidesPhotosVM.X71());
                }
                PhotosStatistics.LIZ(new EndMultiPhotoConsumeEvent$Params(currentItem, eventType, iLJI, iLJI2, zLIZLLL, C0G0D.LIZLLL(boolValueOf2), null, 0, 448));
            }
        };
    }
}
