package com.ss.android.ugc.aweme.feed.bottominput;

import X.C787602vf;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.experiment.CommentDetectorExp;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFinishType;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.FilterDetail;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommentBottomInputDetailComponentFactory implements IDetailComponentFactory {
    public static CommentBottomInputDetailComponentFactory LIZLLL() {
        return new CommentBottomInputDetailComponentFactory();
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
        return new AbsDetailFeedComponent<FeedParam>(detailFeedContext) { // from class: X.0dv7
            public final Fragment b;
            public final FeedParam c;

            public final void LIZ() {
                if (CommentDetectorExp.LIZ()) {
                    CommentService.LIZ.getClass();
                    CommentServiceImpl.LLLL().LJJLIIIJLLLLLLLZ();
                    C1067000dlP.LIZ.LIZ(this.c.getAid());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                Fragment fragmentP;
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
                detailFeedContext.getActivity();
                InterfaceC1659530tB6 interfaceC1659530tB6 = detailFeedContext.a;
                if (interfaceC1659530tB6 != null) {
                    fragmentP = interfaceC1659530tB6.getFragmentP();
                } else {
                    fragmentP = null;
                }
                this.b = fragmentP;
                this.c = detailFeedContext.LJJIL();
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onDetailFinish(DetailFinishType finishType) {
                Aweme currentItem;
                IFeedDataContext iFeedDataContextFeedDataContext;
                Intrinsics.checkNotNullParameter(finishType, "finishType");
                if (finishType == DetailFinishType.CLICK_BACK) {
                    String strLIZIZ = C0O3W.LIZIZ(this.b);
                    InterfaceC1659530tB6 feedContextNullable = getDetailFeedContext().getFeedContextNullable();
                    if (feedContextNullable != null && (iFeedDataContextFeedDataContext = feedContextNullable.feedDataContext()) != null) {
                        currentItem = iFeedDataContextFeedDataContext.getCurrentItem();
                    } else {
                        currentItem = null;
                    }
                    C1041840d6p.LIZ(new C1041850d6q("commentfeed_backbutton_tap", strLIZIZ, C1050820dLJ.LIZ(currentItem), null, false, 0, null), null);
                }
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onDetailSuccess(Aweme aweme) {
                FilterDetail filterDetail;
                if (aweme == null) {
                    LIZ();
                }
                FilterDetail filterDetail2 = null;
                if (aweme != null) {
                    filterDetail2 = aweme.filterDetail;
                }
                if (filterDetail2 != null && ((filterDetail = aweme.filterDetail) == null || filterDetail.authorSecretInfo == null || !Intrinsics.areEqual("author_secret", filterDetail.filterReason))) {
                    LIZ();
                }
                if (C21629219e3.LIZ(this.c.getFrom())) {
                    if (aweme != null) {
                        if (aweme.isForwardAweme() && aweme.getForwardItem() == null) {
                            LIZ();
                        }
                    } else {
                        return;
                    }
                } else if (aweme == null) {
                    return;
                }
                AwemeStatus status = aweme.getStatus();
                if (status != null && status.isDelete()) {
                    LIZ();
                }
            }
        };
    }
}
