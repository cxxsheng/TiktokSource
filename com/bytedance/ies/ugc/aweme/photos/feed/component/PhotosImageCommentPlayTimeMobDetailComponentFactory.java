package com.bytedance.ies.ugc.aweme.photos.feed.component;

import X.C787602vf;
import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.FlowPageActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PhotosImageCommentPlayTimeMobDetailComponentFactory implements IDetailComponentFactory {
    public static PhotosImageCommentPlayTimeMobDetailComponentFactory LIZLLL() {
        return new PhotosImageCommentPlayTimeMobDetailComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf("comment_board");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final String getId() {
        return C787602vf.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final IDetailFeedComponent LIZJ(final DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        return new AbsDetailFeedComponent<FeedParam>(detailFeedContext) { // from class: X.0dv6
            public Reference<FlowPageActivity> b;
            public Long c;

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onActivityResume() {
                String commentFeedFromAid = getDetailFeedContext().LJJIL().getCommentFeedFromAid();
                if (commentFeedFromAid != null && commentFeedFromAid.length() != 0) {
                    this.c = Long.valueOf(System.currentTimeMillis());
                }
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onActivityPause() {
                FlowPageActivity flowPageActivity;
                Long l = this.c;
                if (l != null) {
                    long jLongValue = l.longValue();
                    this.c = null;
                    long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                    Reference<FlowPageActivity> reference = this.b;
                    if (reference != null && (flowPageActivity = reference.get()) != null) {
                        C1068860doP c1068860doP = ((C1071660dsv) ViewModelProviders.of(flowPageActivity).get(C1071660dsv.class)).a;
                        if (Intrinsics.areEqual(c1068860doP.LIZIZ.getAid(), getDetailFeedContext().LJJIL().getCommentFeedFromAid())) {
                            C1070740drR c1070740drR = new C1070740drR(c1068860doP);
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
                            C1068800doJ.LJFF(eventMapBuilderNewBuilder, c1070740drR, CollectionsKt__CollectionsKt.emptyList());
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("graphic_detail_playtime_comment", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.feed.component.PhotosImageCommentPlayTimeMobDetailComponent", "com.bytedance.ies.ugc.aweme.photos.feed.component.PhotosImageCommentPlayTimeMobDetailComponent", "mobPlayTime", "(J)V", "0");
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onActivityCreate(Bundle bundle) {
                super.onActivityCreate(bundle);
                Activity previousActivity = ActivityStack.getPreviousActivity();
                if (!(previousActivity instanceof FlowPageActivity)) {
                    previousActivity = null;
                }
                this.b = new WeakReference(previousActivity);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (Intrinsics.areEqual(feedParam.getFrom(), "from_comment_feed") && Intrinsics.areEqual(feedParam.getCommentFeedFromPage(), "graphic_minidetail")) {
            return true;
        }
        return false;
    }
}
