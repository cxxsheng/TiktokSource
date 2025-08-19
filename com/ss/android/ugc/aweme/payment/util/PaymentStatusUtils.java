package com.ss.android.ugc.aweme.payment.util;

import X.C1692550u2M;
import X.C1692800u2l;
import X.C1693080u3D;
import X.C1693090u3E;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentSegmentDistributeExperiment;
import com.ss.android.ugc.aweme.payment.experiment.PaymentRePurchaseExperiment;
import com.ss.android.ugc.aweme.playlet.SeriesAwemePaymentStatusType;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.MarketingHint;
import com.ss.ugc.aweme.MarketingInfo;
import com.ss.ugc.aweme.PreviewConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public final class PaymentStatusUtils {
    public static final PaymentStatusUtils INSTANCE = new PaymentStatusUtils();

    public final boolean hasAwemePaid(Aweme aweme) {
        return C1693090u3E.LJIIJ(aweme);
    }

    public final boolean isAwemeChargeContent(Aweme aweme) {
        return C1693080u3D.LIZLLL(aweme);
    }

    public final boolean isAwemeInLimitedFree(Aweme aweme) {
        return C1693080u3D.LJIIIZ(aweme);
    }

    public final boolean isAwemePreview(Aweme aweme) {
        return C1693090u3E.LJIIIZ(aweme);
    }

    public final boolean isChargeAwemeAndNotLimitedFree(Aweme aweme) {
        return C1693090u3E.LJIIIIZZ(aweme);
    }

    public static boolean LIZIZ(EntertainmentProductStruct entertainmentProductStruct) {
        MarketingHint marketingHint;
        String str;
        MarketingInfo marketingInfo = entertainmentProductStruct.marketInfo;
        if (marketingInfo != null && (marketingHint = marketingInfo.marketingHint) != null && (str = marketingHint.hintText) != null && !TextUtils.isEmpty(str)) {
            return true;
        }
        return false;
    }

    public final boolean isPaymentDisable(Aweme aweme) {
        ContentChargeStruct contentChargeStruct;
        if (aweme == null || !aweme.isCopyRightLongVideo() || (contentChargeStruct = aweme.chargeInfo) == null || !contentChargeStruct.useDemotion) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(C1692550u2M c1692550u2M) {
        MarketingHint marketingHint;
        String str;
        MarketingHint marketingHint2;
        MarketingInfo marketingInfoLJFF = c1692550u2M.LJFF();
        if (marketingInfoLJFF != null && (marketingHint = marketingInfoLJFF.marketingHint) != null && marketingHint.hintText != null) {
            MarketingInfo marketingInfoLJFF2 = c1692550u2M.LJFF();
            if (marketingInfoLJFF2 != null && (marketingHint2 = marketingInfoLJFF2.marketingHint) != null) {
                str = marketingHint2.hintText;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZJ(Aweme aweme) {
        Integer numValueOf;
        EntertainmentProductStruct entertainmentProductStruct;
        if (aweme != null && (entertainmentProductStruct = aweme.entertainmentProductInfo) != null) {
            numValueOf = Integer.valueOf(entertainmentProductStruct.hasRePurchase);
        } else {
            numValueOf = null;
        }
        if (Intrinsics.areEqual((Object) numValueOf, (Object) 1) && PaymentRePurchaseExperiment.LIZ() && !C1692800u2l.LJFF(aweme)) {
            return true;
        }
        return false;
    }

    public final boolean LJ(Aweme aweme) {
        if (aweme == null || !FeedPaymentSegmentDistributeExperiment.LIZ()) {
            return false;
        }
        if (C1693080u3D.LJIIJJI(aweme)) {
            return isChargeAwemeAndNotLimitedFree(aweme);
        }
        if (isPaymentDisable(aweme)) {
            if (aweme.getSeriesPaidStatus() == SeriesAwemePaymentStatusType.LIMITED_FREE_SERIES_AWEME.getValue() || aweme.getSeriesPaidStatus() == SeriesAwemePaymentStatusType.NONE.getValue()) {
                return false;
            }
            return true;
        }
        return isChargeAwemeAndNotLimitedFree(aweme);
    }

    public final boolean LIZLLL(Aweme aweme, Integer num) {
        PreviewConfig previewConfigLIZIZ;
        if (aweme != null && num != null) {
            num.intValue();
            if (LJ(aweme) && isAwemePreview(aweme) && (previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme)) != null) {
                long j = previewConfigLIZIZ.startTime;
                long j2 = previewConfigLIZIZ.endTime;
                if (num.intValue() >= 0 && j >= 0 && j2 >= 0) {
                    if (!RangesKt___RangesKt.longRangeContains((ClosedRange<Long>) new LongRange(j, j2), num.intValue())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
