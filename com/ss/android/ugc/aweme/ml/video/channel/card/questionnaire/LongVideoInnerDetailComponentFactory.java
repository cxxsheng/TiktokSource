package com.ss.android.ugc.aweme.ml.video.channel.card.questionnaire;

import X.C787602vf;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.InnerDetailUISettings;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.QuestionnaireStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LongVideoInnerDetailComponentFactory implements IDetailComponentFactory {
    public static LongVideoInnerDetailComponentFactory LIZLLL() {
        return new LongVideoInnerDetailComponentFactory();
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
    public final IDetailFeedComponent LIZJ(final DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        return new AbsDetailFeedComponent<FeedParam>(detailFeedContext) { // from class: X.13s2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final boolean shouldHideComment(Aweme aweme) {
                String str;
                if (aweme == null) {
                    return false;
                }
                FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                String str2 = null;
                if (feedEventCardInfo != null) {
                    str2 = feedEventCardInfo.schema;
                }
                if (!StringExtKt.isNotNullOrEmpty(str2)) {
                    return false;
                }
                QuestionnaireStruct questionnaireStruct = aweme.questionnaire;
                if (questionnaireStruct != null && (str = questionnaireStruct.schema) != null && str.length() != 0) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return ((Boolean) InnerDetailUISettings.LIZ.getValue()).booleanValue();
    }
}
