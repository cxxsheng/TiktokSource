package com.ss.android.ugc.aweme.commerce.sdk.markanchor.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SpuCommentsResponse extends CommerceBaseResponse implements Serializable {

    @SerializedName("aggregated_terms")
    public final List<AggregatedTerm> aggregatedTerms;

    @SerializedName("comment_list")
    public final CommentList commentList;

    @SerializedName("header_label")
    public final HeaderLabel headerLabel;

    @SerializedName("participant_count")
    public final Long participantCount;

    @SerializedName("pass_through")
    public final String passThrough;

    @SerializedName("spu_id")
    public final Long spuID;

    @SerializedName("tabs")
    public final List<AnchorTab> tabs;

    public final SpuCommentsResponse copy(Long l, CommentList commentList, List<AggregatedTerm> list, List<AnchorTab> list2, Long l2, HeaderLabel headerLabel, String str) {
        return new SpuCommentsResponse(l, commentList, list, list2, l2, headerLabel, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpuCommentsResponse)) {
            return false;
        }
        SpuCommentsResponse spuCommentsResponse = (SpuCommentsResponse) obj;
        return Intrinsics.areEqual(this.spuID, spuCommentsResponse.spuID) && Intrinsics.areEqual(this.commentList, spuCommentsResponse.commentList) && Intrinsics.areEqual(this.aggregatedTerms, spuCommentsResponse.aggregatedTerms) && Intrinsics.areEqual(this.tabs, spuCommentsResponse.tabs) && Intrinsics.areEqual(this.participantCount, spuCommentsResponse.participantCount) && Intrinsics.areEqual(this.headerLabel, spuCommentsResponse.headerLabel) && Intrinsics.areEqual(this.passThrough, spuCommentsResponse.passThrough);
    }

    public int hashCode() {
        Long l = this.spuID;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        CommentList commentList = this.commentList;
        int iHashCode2 = (iHashCode + (commentList == null ? 0 : commentList.hashCode())) * 31;
        List<AggregatedTerm> list = this.aggregatedTerms;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<AnchorTab> list2 = this.tabs;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Long l2 = this.participantCount;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        HeaderLabel headerLabel = this.headerLabel;
        int iHashCode6 = (iHashCode5 + (headerLabel == null ? 0 : headerLabel.hashCode())) * 31;
        String str = this.passThrough;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpuCommentsResponse(spuID=");
        sb.append(this.spuID);
        sb.append(", commentList=");
        sb.append(this.commentList);
        sb.append(", aggregatedTerms=");
        sb.append(this.aggregatedTerms);
        sb.append(", tabs=");
        sb.append(this.tabs);
        sb.append(", participantCount=");
        sb.append(this.participantCount);
        sb.append(", headerLabel=");
        sb.append(this.headerLabel);
        sb.append(", passThrough=");
        sb.append(this.passThrough);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<AggregatedTerm> getAggregatedTerms() {
        return this.aggregatedTerms;
    }

    public final CommentList getCommentList() {
        return this.commentList;
    }

    public final HeaderLabel getHeaderLabel() {
        return this.headerLabel;
    }

    public final Long getParticipantCount() {
        return this.participantCount;
    }

    public final String getPassThrough() {
        return this.passThrough;
    }

    public final Long getSpuID() {
        return this.spuID;
    }

    public final List<AnchorTab> getTabs() {
        return this.tabs;
    }

    public SpuCommentsResponse() {
        this(null, null, null, null, null, null, null);
    }

    public SpuCommentsResponse(Long l, CommentList commentList, List<AggregatedTerm> list, List<AnchorTab> list2, Long l2, HeaderLabel headerLabel, String str) {
        this.spuID = l;
        this.commentList = commentList;
        this.aggregatedTerms = list;
        this.tabs = list2;
        this.participantCount = l2;
        this.headerLabel = headerLabel;
        this.passThrough = str;
    }
}
