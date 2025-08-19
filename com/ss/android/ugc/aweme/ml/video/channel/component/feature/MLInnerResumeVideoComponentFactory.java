package com.ss.android.ugc.aweme.ml.video.channel.component.feature;

import X.C0M1O;
import X.C787602vf;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.InnerDetailUISettings;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MLInnerResumeVideoComponentFactory implements IDetailComponentFactory {
    public static MLInnerResumeVideoComponentFactory LIZLLL() {
        return new MLInnerResumeVideoComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf("homepage_mediumvideo");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final String getId() {
        return C787602vf.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final IDetailFeedComponent LIZJ(DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        return new C0M1O(detailFeedContext);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return ((Boolean) InnerDetailUISettings.LIZ.getValue()).booleanValue();
    }
}
