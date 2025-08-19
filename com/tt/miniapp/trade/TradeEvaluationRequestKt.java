package com.tt.miniapp.trade;

import java.util.List;

/* loaded from: classes53.dex */
public final class TradeEvaluationRequestKt {
    public static final boolean canShow(MicroAppCommentOverviewModel microAppCommentOverviewModel) {
        if (getShowType(microAppCommentOverviewModel) != 0) {
            return true;
        }
        return false;
    }

    public static final int getShowType(MicroAppCommentOverviewModel microAppCommentOverviewModel) {
        if (microAppCommentOverviewModel != null) {
            return microAppCommentOverviewModel.getShowType();
        }
        return 0;
    }

    public static final boolean canShowChooseComment(MicroAppCommentOverviewModel microAppCommentOverviewModel) {
        List<MicroAppChooseCommentModel> chooseCommentList;
        if (getShowType(microAppCommentOverviewModel) != 1 || microAppCommentOverviewModel == null || (chooseCommentList = microAppCommentOverviewModel.getChooseCommentList()) == null || !(!chooseCommentList.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final double getFormattedScore(MicroAppCommentOverviewModel microAppCommentOverviewModel) {
        int score;
        MicroAppCommentRatingModel rating;
        if (microAppCommentOverviewModel != null && (rating = microAppCommentOverviewModel.getRating()) != null) {
            score = rating.getScore();
        } else {
            score = 0;
        }
        return (score / 10) / 10.0d;
    }
}
