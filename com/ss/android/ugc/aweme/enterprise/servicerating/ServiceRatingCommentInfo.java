package com.ss.android.ugc.aweme.enterprise.servicerating;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ServiceRatingCommentInfo implements Serializable {

    @SerializedName("comment_id")
    public final String commentId;

    @SerializedName("create_time")
    public final long createTime;

    @SerializedName("digg_count")
    public final long diggCount;

    @SerializedName("pic_url_list")
    public final List<String> picUrlList;

    @SerializedName("rate")
    public final Double rate;

    @SerializedName("reply_comment")
    public final List<ServiceRatingCommentInfo> replyComment;

    @SerializedName("tags")
    public final List<String> tags;

    @SerializedName("text")
    public final String text;

    @SerializedName("user")
    public final ServiceRatingCommentUser user;

    @SerializedName("user_digged")
    public final Boolean userDigged;

    public final ServiceRatingCommentInfo copy(String str, ServiceRatingCommentUser serviceRatingCommentUser, Double d, Boolean bool, long j, List<String> list, String str2, long j2, List<String> list2, List<ServiceRatingCommentInfo> list3) {
        return new ServiceRatingCommentInfo(str, serviceRatingCommentUser, d, bool, j, list, str2, j2, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceRatingCommentInfo)) {
            return false;
        }
        ServiceRatingCommentInfo serviceRatingCommentInfo = (ServiceRatingCommentInfo) obj;
        return Intrinsics.areEqual(this.commentId, serviceRatingCommentInfo.commentId) && Intrinsics.areEqual(this.user, serviceRatingCommentInfo.user) && Intrinsics.areEqual((Object) this.rate, (Object) serviceRatingCommentInfo.rate) && Intrinsics.areEqual(this.userDigged, serviceRatingCommentInfo.userDigged) && this.diggCount == serviceRatingCommentInfo.diggCount && Intrinsics.areEqual(this.tags, serviceRatingCommentInfo.tags) && Intrinsics.areEqual(this.text, serviceRatingCommentInfo.text) && this.createTime == serviceRatingCommentInfo.createTime && Intrinsics.areEqual(this.picUrlList, serviceRatingCommentInfo.picUrlList) && Intrinsics.areEqual(this.replyComment, serviceRatingCommentInfo.replyComment);
    }

    public int hashCode() {
        String str = this.commentId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ServiceRatingCommentUser serviceRatingCommentUser = this.user;
        int iHashCode2 = (iHashCode + (serviceRatingCommentUser == null ? 0 : serviceRatingCommentUser.hashCode())) * 31;
        Double d = this.rate;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Boolean bool = this.userDigged;
        int iHashCode4 = bool == null ? 0 : bool.hashCode();
        long j = this.diggCount;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.tags;
        int iHashCode5 = (i + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.text;
        int iHashCode6 = str2 == null ? 0 : str2.hashCode();
        long j2 = this.createTime;
        int i2 = (((iHashCode5 + iHashCode6) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        List<String> list2 = this.picUrlList;
        int iHashCode7 = (i2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ServiceRatingCommentInfo> list3 = this.replyComment;
        return iHashCode7 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceRatingCommentInfo(commentId=");
        sb.append(this.commentId);
        sb.append(", user=");
        sb.append(this.user);
        sb.append(", rate=");
        sb.append(this.rate);
        sb.append(", userDigged=");
        sb.append(this.userDigged);
        sb.append(", diggCount=");
        sb.append(this.diggCount);
        sb.append(", tags=");
        sb.append(this.tags);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", createTime=");
        sb.append(this.createTime);
        sb.append(", picUrlList=");
        sb.append(this.picUrlList);
        sb.append(", replyComment=");
        sb.append(this.replyComment);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final long getDiggCount() {
        return this.diggCount;
    }

    public final List<String> getPicUrlList() {
        return this.picUrlList;
    }

    public final Double getRate() {
        return this.rate;
    }

    public final List<ServiceRatingCommentInfo> getReplyComment() {
        return this.replyComment;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final String getText() {
        return this.text;
    }

    public final ServiceRatingCommentUser getUser() {
        return this.user;
    }

    public final Boolean getUserDigged() {
        return this.userDigged;
    }

    public ServiceRatingCommentInfo() {
        this("", null, null, Boolean.FALSE, 0L, null, "", 0L, null, null);
    }

    public ServiceRatingCommentInfo(String str, ServiceRatingCommentUser serviceRatingCommentUser, Double d, Boolean bool, long j, List<String> list, String str2, long j2, List<String> list2, List<ServiceRatingCommentInfo> list3) {
        this.commentId = str;
        this.user = serviceRatingCommentUser;
        this.rate = d;
        this.userDigged = bool;
        this.diggCount = j;
        this.tags = list;
        this.text = str2;
        this.createTime = j2;
        this.picUrlList = list2;
        this.replyComment = list3;
    }
}
