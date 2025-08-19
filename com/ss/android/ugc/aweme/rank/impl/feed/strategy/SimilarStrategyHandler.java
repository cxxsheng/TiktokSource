package com.ss.android.ugc.aweme.rank.impl.feed.strategy;

import X.C13FZ;
import X.C13GX;
import X.C13HS;
import com.ss.android.ugc.aweme.commercialize.model.AdDislikeModel;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAb;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.SimilarAdInfo;
import com.ss.android.ugc.aweme.feed.model.SimilarAdModel;
import com.ss.android.ugc.aweme.rank.api.feed.FeedAsyncFetchConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public final class SimilarStrategyHandler extends C13GX<C13FZ> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(810));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(809));
    public final FeedAsyncFetchConfig LIZJ = AdPitayaReRankClientAb.LIZ().LIZ();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0281  */
    @Override // X.C13GX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C13GY r27, X.C13GW r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.rank.impl.feed.strategy.SimilarStrategyHandler.LIZ(X.13GY, X.13GW):void");
    }

    public final List<Aweme> LIZIZ(Aweme aweme, String str, SimilarAdModel similarAdModel, long j) {
        Object next;
        List<String> listListOf;
        List<String> lokiComponents;
        AdDislikeModel adDislikeModel;
        int adFeedbackPanelStyle;
        String logExtra;
        List<String> lokiComponents2;
        SimilarAdInfo similarAdInfo;
        String str2 = "";
        List<AdFeedbackTag> adFeedbackTags = null;
        if (this.LIZJ.LJIILL()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null || (similarAdInfo = awemeRawAdLIZIZ.getSimilarAdInfo()) == null || (listListOf = similarAdInfo.getSimilarLokiComponent()) == null) {
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null && (lokiComponents2 = awemeRawAdLIZIZ2.getLokiComponents()) != null) {
                    Iterator<T> it = lokiComponents2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next2 = it.next();
                        if (C13HS.LIZJ((String) next2)) {
                            if (next2 != null) {
                                listListOf = CollectionsKt__CollectionsJVMKt.listOf(next2);
                            }
                        }
                    }
                    listListOf = CollectionsKt__CollectionsKt.emptyList();
                } else {
                    listListOf = CollectionsKt__CollectionsKt.emptyList();
                }
            }
        } else {
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 == null || (lokiComponents = awemeRawAdLIZIZ3.getLokiComponents()) == null) {
                next = "";
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(next);
            } else {
                Iterator<T> it2 = lokiComponents.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    next = it2.next();
                    if (C13HS.LIZJ((String) next)) {
                        if (next == null) {
                            break;
                        }
                    }
                }
                next = "";
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(next);
            }
        }
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ4 != null) {
            adDislikeModel = awemeRawAdLIZIZ4.getAdDislikeModel();
        } else {
            adDislikeModel = null;
        }
        AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ5 != null) {
            adFeedbackPanelStyle = awemeRawAdLIZIZ5.getAdFeedbackPanelStyle();
        } else {
            adFeedbackPanelStyle = 1;
        }
        AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ6 != null) {
            adFeedbackTags = awemeRawAdLIZIZ6.getAdFeedbackTags();
        }
        AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ7 != null && (logExtra = awemeRawAdLIZIZ7.getLogExtra()) != null) {
            str2 = logExtra;
        }
        return CollectionsKt__CollectionsKt.mutableListOf(C13HS.LIZ(adDislikeModel, adFeedbackPanelStyle, adFeedbackTags, str2, listListOf, j, str, similarAdModel));
    }
}
