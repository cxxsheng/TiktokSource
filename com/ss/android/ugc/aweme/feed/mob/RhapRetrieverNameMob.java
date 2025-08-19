package com.ss.android.ugc.aweme.feed.mob;

import X.C03B7;
import X.C1068800doJ;
import X.C787702vg;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class RhapRetrieverNameMob implements TrackNodeExtension {
    public static volatile RhapRetrieverNameMob a;

    public static RhapRetrieverNameMob LJJIIJ() {
        if (a == null) {
            synchronized (RhapRetrieverNameMob.class) {
                if (a == null) {
                    a = new RhapRetrieverNameMob();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.trackevent.TrackNodeExtension
    public final void LJIILL(C03B7 params, Aweme aweme, IFeedViewHolder viewHolder) {
        String eventType;
        String rhapRetrieverNames;
        String gRecallReason;
        String searchQuery;
        Float simScoreDev;
        String tagRecallDslKeyphrase;
        String tagRecRelMatchedKp;
        Float tagRecRelMatchedScore;
        String ugcQ2iRelMatchedQuery;
        Float ugcQ2iRelMatchedScore;
        String ugcRecallKpTriggers;
        String ugcRecallQueryTriggers;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        String ugcRecallI2iTriggers = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual(eventType, "homepage_hot") || Intrinsics.areEqual(eventType, "homepage_square")) {
            ExtraInfoModel extraInfoModel = aweme.getExtraInfoModel();
            if (extraInfoModel != null) {
                rhapRetrieverNames = extraInfoModel.getRhapRetrieverNames();
            } else {
                rhapRetrieverNames = null;
            }
            C1068800doJ.LIZ(params, "rhap_retriever_names", rhapRetrieverNames, InterfaceC1992507kW.LIZ);
            ExtraInfoModel extraInfoModel2 = aweme.getExtraInfoModel();
            if (extraInfoModel2 != null) {
                gRecallReason = extraInfoModel2.getGRecallReason();
            } else {
                gRecallReason = null;
            }
            C1068800doJ.LIZ(params, "g_recall_reason", gRecallReason, InterfaceC1992507kW.LIZ);
            ExtraInfoModel extraInfoModel3 = aweme.getExtraInfoModel();
            if (extraInfoModel3 != null) {
                searchQuery = extraInfoModel3.getSearchQuery();
            } else {
                searchQuery = null;
            }
            C1068800doJ.LJ(params, "search_query_all", searchQuery);
            ExtraInfoModel extraInfoModel4 = aweme.getExtraInfoModel();
            if (extraInfoModel4 != null) {
                simScoreDev = extraInfoModel4.getSimScoreDev();
            } else {
                simScoreDev = null;
            }
            C1068800doJ.LJ(params, "sim_score_dev", simScoreDev);
            ExtraInfoModel extraInfoModel5 = aweme.getExtraInfoModel();
            if (extraInfoModel5 != null) {
                tagRecallDslKeyphrase = extraInfoModel5.getTagRecallDslKeyphrase();
            } else {
                tagRecallDslKeyphrase = null;
            }
            C1068800doJ.LJ(params, "tag_recall_dsl_keyphrase", tagRecallDslKeyphrase);
            ExtraInfoModel extraInfoModel6 = aweme.getExtraInfoModel();
            if (extraInfoModel6 != null) {
                tagRecRelMatchedKp = extraInfoModel6.getTagRecRelMatchedKp();
            } else {
                tagRecRelMatchedKp = null;
            }
            C1068800doJ.LJ(params, "tag_rec_rel_matched_kp", tagRecRelMatchedKp);
            ExtraInfoModel extraInfoModel7 = aweme.getExtraInfoModel();
            if (extraInfoModel7 != null) {
                tagRecRelMatchedScore = extraInfoModel7.getTagRecRelMatchedScore();
            } else {
                tagRecRelMatchedScore = null;
            }
            C1068800doJ.LJ(params, "tag_rec_rel_matched_score", tagRecRelMatchedScore);
            ExtraInfoModel extraInfoModel8 = aweme.getExtraInfoModel();
            if (extraInfoModel8 != null) {
                ugcQ2iRelMatchedQuery = extraInfoModel8.getUgcQ2iRelMatchedQuery();
            } else {
                ugcQ2iRelMatchedQuery = null;
            }
            C1068800doJ.LJ(params, "ugc_q2i_rel_matched_query", ugcQ2iRelMatchedQuery);
            ExtraInfoModel extraInfoModel9 = aweme.getExtraInfoModel();
            if (extraInfoModel9 != null) {
                ugcQ2iRelMatchedScore = extraInfoModel9.getUgcQ2iRelMatchedScore();
            } else {
                ugcQ2iRelMatchedScore = null;
            }
            C1068800doJ.LJ(params, "ugc_q2i_rel_matched_score", ugcQ2iRelMatchedScore);
            ExtraInfoModel extraInfoModel10 = aweme.getExtraInfoModel();
            if (extraInfoModel10 != null) {
                ugcRecallKpTriggers = extraInfoModel10.getUgcRecallKpTriggers();
            } else {
                ugcRecallKpTriggers = null;
            }
            C1068800doJ.LJ(params, "ugc_recall_kp_triggers", ugcRecallKpTriggers);
            ExtraInfoModel extraInfoModel11 = aweme.getExtraInfoModel();
            if (extraInfoModel11 != null) {
                ugcRecallQueryTriggers = extraInfoModel11.getUgcRecallQueryTriggers();
            } else {
                ugcRecallQueryTriggers = null;
            }
            C1068800doJ.LJ(params, "ugc_recall_query_triggers", ugcRecallQueryTriggers);
            ExtraInfoModel extraInfoModel12 = aweme.getExtraInfoModel();
            if (extraInfoModel12 != null) {
                ugcRecallI2iTriggers = extraInfoModel12.getUgcRecallI2iTriggers();
            }
            C1068800doJ.LJ(params, "ugc_recall_i2i_triggers", ugcRecallI2iTriggers);
        }
    }
}
