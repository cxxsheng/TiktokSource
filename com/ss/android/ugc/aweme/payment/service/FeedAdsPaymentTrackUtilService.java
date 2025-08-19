package com.ss.android.ugc.aweme.payment.service;

import X.C1692950u30;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IFeedAdsPaymentTrackUtilService;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FeedAdsPaymentTrackUtilService implements IFeedAdsPaymentTrackUtilService {
    public static volatile FeedAdsPaymentTrackUtilService LIZ;

    public static FeedAdsPaymentTrackUtilService LIZJ() {
        if (LIZ == null) {
            synchronized (FeedAdsPaymentTrackUtilService.class) {
                if (LIZ == null) {
                    LIZ = new FeedAdsPaymentTrackUtilService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedAdsPaymentTrackUtilService
    public final Map<String, String> LIZIZ(Aweme aweme, String str) {
        return C1692950u30.LIZ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedAdsPaymentTrackUtilService
    public final void LIZ(String label, List<String> linkList) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(linkList, "linkList");
        C1692950u30.LIZJ(label, linkList);
    }
}
