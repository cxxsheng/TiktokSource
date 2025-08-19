package com.tt.miniapp.trade;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MicroAppCommentRatingModel {

    @SerializedName("score")
    public int score;

    @SerializedName("comment_tag")
    public MicroAppCommentTagModel tag;

    @SerializedName("total_count")
    public long totalCount;

    public final MicroAppCommentRatingModel copy(int i, long j, MicroAppCommentTagModel microAppCommentTagModel) {
        return new MicroAppCommentRatingModel(i, j, microAppCommentTagModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MicroAppCommentRatingModel)) {
            return false;
        }
        MicroAppCommentRatingModel microAppCommentRatingModel = (MicroAppCommentRatingModel) obj;
        return this.score == microAppCommentRatingModel.score && this.totalCount == microAppCommentRatingModel.totalCount && Intrinsics.areEqual(this.tag, microAppCommentRatingModel.tag);
    }

    public int hashCode() {
        int i = this.score * 31;
        long j = this.totalCount;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        MicroAppCommentTagModel microAppCommentTagModel = this.tag;
        return i2 + (microAppCommentTagModel == null ? 0 : microAppCommentTagModel.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MicroAppCommentRatingModel(score=");
        sb.append(this.score);
        sb.append(", totalCount=");
        sb.append(this.totalCount);
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getScore() {
        return this.score;
    }

    public final MicroAppCommentTagModel getTag() {
        return this.tag;
    }

    public final long getTotalCount() {
        return this.totalCount;
    }

    public MicroAppCommentRatingModel() {
        this(0, 0L, null);
    }

    public final void setScore(int i) {
        this.score = i;
    }

    public final void setTag(MicroAppCommentTagModel microAppCommentTagModel) {
        this.tag = microAppCommentTagModel;
    }

    public final void setTotalCount(long j) {
        this.totalCount = j;
    }

    public MicroAppCommentRatingModel(int i, long j, MicroAppCommentTagModel microAppCommentTagModel) {
        this.score = i;
        this.totalCount = j;
        this.tag = microAppCommentTagModel;
    }
}
