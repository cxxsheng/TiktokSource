package com.bytedance.user.engagement.hw.search.donate.service.impl;

import X.C440780HAb;
import X.C463080Hz5;
import X.C463520Hzn;
import X.C463580Hzt;
import Y.ARunnableS38S1000000_10;
import Y.ARunnableS8S1110000_10;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.common.settings.LocalSettings;
import com.bytedance.user.engagement.common.settings.OnlineSettings;
import com.bytedance.user.engagement.common.utils.GsonUtils;
import com.bytedance.user.engagement.hw.search.DonationBatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class SearchIndexDataRequestServiceImpl$requestSearchDonationData$3 extends Lambda implements Function1<C463520Hzn, Unit> {
    public final /* synthetic */ boolean $forceRequest;
    public final /* synthetic */ LocalSettings $localSettings;
    public final /* synthetic */ OnlineSettings $onlineSettings;
    public final /* synthetic */ Ref.LongRef $requestIntervalInMill;
    public final /* synthetic */ int $requestIntervalInSecond;
    public final /* synthetic */ String $requestSource;
    public final /* synthetic */ Ref.ObjectRef<DonationBatch> $responseDonationBatch;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchIndexDataRequestServiceImpl$requestSearchDonationData$3(Ref.ObjectRef<DonationBatch> objectRef, OnlineSettings onlineSettings, Ref.LongRef longRef, LocalSettings localSettings, int i, boolean z, String str) {
        super(1);
        this.$responseDonationBatch = objectRef;
        this.$onlineSettings = onlineSettings;
        this.$requestIntervalInMill = longRef;
        this.$localSettings = localSettings;
        this.$requestIntervalInSecond = i;
        this.$forceRequest = z;
        this.$requestSource = str;
    }

    /* renamed from: lambda$semisugar$invoke$lambda-1$0, reason: not valid java name */
    public static void m645lambda$semisugar$invoke$lambda1$0(String requestSource) {
        Intrinsics.checkNotNullParameter(requestSource, "$requestSource");
        SearchIndexDataRequestServiceImpl.LIZ.LIZIZ(false, null, requestSource);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C463520Hzn c463520Hzn) {
        C463520Hzn batchDonationResult = c463520Hzn;
        Intrinsics.checkNotNullParameter(batchDonationResult, "batchDonationResult");
        int iLJFF = C463580Hzt.LJFF(this.$responseDonationBatch.element);
        float f = iLJFF;
        float f2 = 0.0f;
        if (f > 0.0f) {
            f2 = batchDonationResult.LJFF / f;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[requestSearchDonationData]failureRate:");
        sb.append(f2);
        sb.append(" donationResult:");
        sb.append(batchDonationResult);
        C463080Hz5.LIZ("SearchIndexDataRequestServiceImpl", StringBuilderCache.release(sb));
        if (C463580Hzt.LJ(this.$responseDonationBatch.element) || (iLJFF > 0 && f2 >= this.$onlineSettings.LJJ())) {
            SearchIndexDataRequestServiceImpl.LIZIZ++;
        } else {
            SearchIndexDataRequestServiceImpl.LIZIZ = 0;
        }
        int iLJJLJ = this.$onlineSettings.LJJLJ();
        if (iLJJLJ > 1 && SearchIndexDataRequestServiceImpl.LIZIZ >= iLJJLJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[requestSearchDonationData]Failed ");
            sb2.append(SearchIndexDataRequestServiceImpl.LIZIZ);
            sb2.append(" times in a row, stop cur request,request after ");
            sb2.append(this.$requestIntervalInMill.element);
            sb2.append(" mill");
            C463080Hz5.LIZ("SearchIndexDataRequestServiceImpl", StringBuilderCache.release(sb2));
            C440780HAb.LIZIZ().LIZJ(new ARunnableS8S1110000_10(this.$requestSource, batchDonationResult, this.$forceRequest, 1), this.$requestIntervalInMill.element);
        } else {
            String str = this.$responseDonationBatch.element.extra;
            Intrinsics.checkNotNullExpressionValue(str, "responseDonationBatch.extra");
            batchDonationResult.getClass();
            batchDonationResult.LIZLLL = str;
            String strLIZIZ = GsonUtils.LIZIZ(batchDonationResult);
            Intrinsics.checkNotNull(strLIZIZ);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "toJson(batchDonationResult)!!");
            this.$localSettings.LLJILLL(strLIZIZ);
            DonationBatch donationBatch = this.$responseDonationBatch.element;
            Intrinsics.checkNotNullParameter(donationBatch, "<this>");
            Boolean bool = donationBatch.has_more;
            if (bool != null && bool.booleanValue()) {
                C440780HAb.LIZIZ().LIZJ(new ARunnableS8S1110000_10(this.$requestSource, batchDonationResult, this.$forceRequest, 2), 0L);
            } else {
                C463080Hz5.LIZ("SearchIndexDataRequestServiceImpl", "[requestSearchDonationData]cur is last batch because has_more is false,finish request");
                this.$localSettings.LJJLIIIJJI(System.currentTimeMillis());
                this.$localSettings.LJJLIIJ(this.$requestIntervalInSecond);
                C440780HAb.LIZIZ().LIZJ(new ARunnableS38S1000000_10(this.$requestSource, 4), this.$requestIntervalInMill.element);
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0, reason: not valid java name */
    public static void m644lambda$semisugar$invoke$lambda0$0(boolean z, C463520Hzn batchDonationResult, String requestSource) {
        Intrinsics.checkNotNullParameter(batchDonationResult, "$batchDonationResult");
        Intrinsics.checkNotNullParameter(requestSource, "$requestSource");
        SearchIndexDataRequestServiceImpl.LIZ.LIZIZ(z, batchDonationResult, requestSource);
    }

    /* renamed from: lambda$semisugar$invoke$lambda-2$0, reason: not valid java name */
    public static void m646lambda$semisugar$invoke$lambda2$0(boolean z, C463520Hzn batchDonationResult, String requestSource) {
        Intrinsics.checkNotNullParameter(batchDonationResult, "$batchDonationResult");
        Intrinsics.checkNotNullParameter(requestSource, "$requestSource");
        SearchIndexDataRequestServiceImpl.LIZ.LIZIZ(z, batchDonationResult, requestSource);
    }
}
