package com.ss.android.ugc.aweme.search.mob;

import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAdFeedbackMobEvent extends BaseSearchMobEvent<SearchAdFeedbackMobEvent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdFeedbackMobEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void LJLJL(Aweme aweme, ItemMobParam itemMobParam) {
        String string;
        Integer num;
        String logExtra;
        Long creativeId;
        AdEventData adEventData;
        String tokenType;
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId2;
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        LJJLIIIJL(itemMobParam.LJIILLIIL);
        LJJIJIIJI(itemMobParam.LJII);
        LJJLIIIJ(itemMobParam.LJIILJJIL);
        LJJLL(itemMobParam.LJIIL);
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId2 = awemeRawAdLIZIZ.getCreativeId()) != null) {
            string = creativeId2.toString();
        } else {
            string = null;
        }
        LJLI(string);
        LJJZ(itemMobParam.LJFF);
        LJJI("search_content_type", "single_content");
        LJJI("result_source", "ad");
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && (adEventData = awemeRawAdLIZIZ2.getAdEventData()) != null && (tokenType = adEventData.getTokenType()) != null) {
                LJJI("token_type", tokenType);
            }
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null && (creativeId = awemeRawAdLIZIZ3.getCreativeId()) != null) {
                LJJI("value", String.valueOf(creativeId.longValue()));
            }
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ4 != null && (logExtra = awemeRawAdLIZIZ4.getLogExtra()) != null) {
                LJJI("log_extra", logExtra);
            }
        }
        if (this.LIZ.equals("search_feedback_click") && (num = itemMobParam.LJJLIIIJLLLLLLLZ) != null) {
            LJJI("doc_type", String.valueOf(num.intValue()));
        }
    }
}
