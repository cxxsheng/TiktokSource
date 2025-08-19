package com.tt.miniapp.trade;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MicroAppCommentOverviewModel {
    public static final Companion Companion = new Companion();

    @SerializedName("choose_comment_list")
    public List<MicroAppChooseCommentModel> chooseCommentList;

    @SerializedName("rating")
    public MicroAppCommentRatingModel rating;

    @SerializedName("show_type")
    public int showType;

    public static final class Companion {
    }

    public final MicroAppCommentOverviewModel copy(int i, MicroAppCommentRatingModel microAppCommentRatingModel, List<MicroAppChooseCommentModel> list) {
        return new MicroAppCommentOverviewModel(i, microAppCommentRatingModel, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MicroAppCommentOverviewModel)) {
            return false;
        }
        MicroAppCommentOverviewModel microAppCommentOverviewModel = (MicroAppCommentOverviewModel) obj;
        return this.showType == microAppCommentOverviewModel.showType && Intrinsics.areEqual(this.rating, microAppCommentOverviewModel.rating) && Intrinsics.areEqual(this.chooseCommentList, microAppCommentOverviewModel.chooseCommentList);
    }

    public int hashCode() {
        int i = this.showType * 31;
        MicroAppCommentRatingModel microAppCommentRatingModel = this.rating;
        int iHashCode = (i + (microAppCommentRatingModel == null ? 0 : microAppCommentRatingModel.hashCode())) * 31;
        List<MicroAppChooseCommentModel> list = this.chooseCommentList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MicroAppCommentOverviewModel(showType=");
        sb.append(this.showType);
        sb.append(", rating=");
        sb.append(this.rating);
        sb.append(", chooseCommentList=");
        sb.append(this.chooseCommentList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<MicroAppChooseCommentModel> getChooseCommentList() {
        return this.chooseCommentList;
    }

    public final MicroAppCommentRatingModel getRating() {
        return this.rating;
    }

    public final int getShowType() {
        return this.showType;
    }

    public MicroAppCommentOverviewModel() {
        this(0, null, null);
    }

    public final void setChooseCommentList(List<MicroAppChooseCommentModel> list) {
        this.chooseCommentList = list;
    }

    public final void setRating(MicroAppCommentRatingModel microAppCommentRatingModel) {
        this.rating = microAppCommentRatingModel;
    }

    public final void setShowType(int i) {
        this.showType = i;
    }

    public MicroAppCommentOverviewModel(int i, MicroAppCommentRatingModel microAppCommentRatingModel, List<MicroAppChooseCommentModel> list) {
        this.showType = i;
        this.rating = microAppCommentRatingModel;
        this.chooseCommentList = list;
    }
}
