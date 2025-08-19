package com.ss.android.ugc.aweme.feed.model;

import com.ss.android.ugc.aweme.feed.model.coupon.QCPXApplyData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AwemeRawAdDataSyncExtKt {
    public static final Integer LIZ(AwemeRawAd awemeRawAd) {
        Intrinsics.checkNotNullParameter(awemeRawAd, "<this>");
        AwemeAdData awemeAdData = awemeRawAd.adData;
        if (awemeAdData != null) {
            return awemeAdData.getAdBlockTime();
        }
        return null;
    }

    public static final String LIZIZ(AwemeRawAd awemeRawAd) {
        Intrinsics.checkNotNullParameter(awemeRawAd, "<this>");
        AwemeAdData awemeAdData = awemeRawAd.adData;
        if (awemeAdData != null) {
            return awemeAdData.getConvertSkuSchema();
        }
        return null;
    }

    public static final List<AdFeedbackTag> LIZJ(AwemeRawAd awemeRawAd) {
        Intrinsics.checkNotNullParameter(awemeRawAd, "<this>");
        AwemeAdData awemeAdData = awemeRawAd.adData;
        if (awemeAdData != null) {
            return awemeAdData.getFilterWordsRepeatDetails();
        }
        return null;
    }

    public static final QCPXApplyData LIZLLL(AwemeRawAd awemeRawAd) {
        Intrinsics.checkNotNullParameter(awemeRawAd, "<this>");
        AwemeAdData awemeAdData = awemeRawAd.adData;
        if (awemeAdData != null) {
            return awemeAdData.getQcpxApplyData();
        }
        return null;
    }
}
