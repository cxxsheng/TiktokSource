package com.ss.android.ugc.aweme.search.videoabstract.fullsummary;

import X.InterfaceC1211230hW2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.Prefix;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.feed.model.search.VideoFullSummary;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FullSummaryDataProtocol implements InterfaceC1211230hW2 {
    @Override // X.InterfaceC1211230hW2
    public final boolean LIZ(VideoItemParams videoItemParams) {
        SearchExtraStruct searchExtraStruct;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && searchExtraStruct.getVideoFullSummary() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1211230hW2
    public final Prefix LIZJ(VideoItemParams videoItemParams) {
        SearchExtraStruct searchExtraStruct;
        VideoFullSummary videoFullSummary;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (videoFullSummary = searchExtraStruct.getVideoFullSummary()) != null) {
            return videoFullSummary.getPrefix();
        }
        return null;
    }

    @Override // X.InterfaceC1211230hW2
    public final CharSequence LIZIZ(VideoItemParams videoItemParams) {
        SearchExtraStruct searchExtraStruct;
        VideoFullSummary videoFullSummary;
        String answerText;
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (videoFullSummary = searchExtraStruct.getVideoFullSummary()) != null) {
            ShortAnswer shortAnswer = videoFullSummary.getShortAnswer();
            String str = "";
            if (shortAnswer == null || (answerText = shortAnswer.getAnswerText()) == null) {
                answerText = "";
            }
            String contentText = videoFullSummary.getContentText();
            if (contentText == null) {
                contentText = "";
            }
            List<VideoAbstractSections> sections = videoFullSummary.getSections();
            if (sections != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(sections, "", null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(561), 30, null)) != null) {
                str = strJoinToString$default;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(answerText);
            sb.append(contentText);
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return null;
    }
}
