package com.ss.android.ugc.aweme.pad_impl.detail_feed;

import X.C1BTL;
import X.C787602vf;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PadDetailPageAutoPlayComponentFactory implements IDetailComponentFactory {
    public static PadDetailPageAutoPlayComponentFactory LIZLLL() {
        return new PadDetailPageAutoPlayComponentFactory();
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
    public final IDetailFeedComponent LIZJ(DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        return new PadDetailPageAutoPlayComponent(detailFeedContext);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            C1BTL c1btl = C1BTL.LIZIZ;
            if (c1btl.LJ()) {
                String eventType = feedParam.getEventType();
                if (eventType != null && eventType.equals("compilation_play") && !c1btl.LIZLLL()) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
}
