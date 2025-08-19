package com.ss.android.ugc.aweme.socialnotice.bean;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class NoticeInfo implements Serializable {
    public final String accountType;
    public final String avatarMoreSchema;
    public final int awemeEnterpriseType;
    public final String awemeId;
    public int awemeType;
    public final String cid;
    public final String commentContent;
    public final Integer commentVisible;
    public final int diggType;
    public final int enterpriseType;
    public String forwardId;
    public final boolean isStory;
    public UrlModel labelThumb;
    public final String noticeId;
    public final int noticeType;
    public UrlModel originCover;
    public final String uniqType;

    public final NoticeInfo copy(int i, String str, int i2, String awemeId, int i3, String str2, UrlModel urlModel, UrlModel urlModel2, int i4, String str3, int i5, String str4, boolean z, Integer num, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        return new NoticeInfo(i, str, i2, awemeId, i3, str2, urlModel, urlModel2, i4, str3, i5, str4, z, num, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NoticeInfo)) {
            return false;
        }
        NoticeInfo noticeInfo = (NoticeInfo) obj;
        return this.noticeType == noticeInfo.noticeType && Intrinsics.areEqual(this.noticeId, noticeInfo.noticeId) && this.diggType == noticeInfo.diggType && Intrinsics.areEqual(this.awemeId, noticeInfo.awemeId) && this.enterpriseType == noticeInfo.enterpriseType && Intrinsics.areEqual(this.cid, noticeInfo.cid) && Intrinsics.areEqual(this.labelThumb, noticeInfo.labelThumb) && Intrinsics.areEqual(this.originCover, noticeInfo.originCover) && this.awemeType == noticeInfo.awemeType && Intrinsics.areEqual(this.forwardId, noticeInfo.forwardId) && this.awemeEnterpriseType == noticeInfo.awemeEnterpriseType && Intrinsics.areEqual(this.commentContent, noticeInfo.commentContent) && this.isStory == noticeInfo.isStory && Intrinsics.areEqual(this.commentVisible, noticeInfo.commentVisible) && Intrinsics.areEqual(this.avatarMoreSchema, noticeInfo.avatarMoreSchema) && Intrinsics.areEqual(this.uniqType, noticeInfo.uniqType) && Intrinsics.areEqual(this.accountType, noticeInfo.accountType);
    }

    public int hashCode() {
        int i = this.noticeType * 31;
        String str = this.noticeId;
        int iHashCode = (((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.diggType) * 31) + this.awemeId.hashCode()) * 31) + this.enterpriseType) * 31;
        String str2 = this.cid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.labelThumb;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.originCover;
        int iHashCode4 = (((iHashCode3 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31) + this.awemeType) * 31;
        String str3 = this.forwardId;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.awemeEnterpriseType) * 31;
        String str4 = this.commentContent;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.isStory ? 1231 : 1237)) * 31;
        Integer num = this.commentVisible;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.avatarMoreSchema;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.uniqType;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.accountType;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "NoticeInfo(noticeType=" + this.noticeType + ", noticeId=" + this.noticeId + ", diggType=" + this.diggType + ", awemeId=" + this.awemeId + ", enterpriseType=" + this.enterpriseType + ", cid=" + this.cid + ", labelThumb=" + this.labelThumb + ", originCover=" + this.originCover + ", awemeType=" + this.awemeType + ", forwardId=" + this.forwardId + ", awemeEnterpriseType=" + this.awemeEnterpriseType + ", commentContent=" + this.commentContent + ", isStory=" + this.isStory + ", commentVisible=" + this.commentVisible + ", avatarMoreSchema=" + this.avatarMoreSchema + ", uniqType=" + this.uniqType + ", accountType=" + this.accountType + ')';
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getAvatarMoreSchema() {
        return this.avatarMoreSchema;
    }

    public final int getAwemeEnterpriseType() {
        return this.awemeEnterpriseType;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final int getAwemeType() {
        return this.awemeType;
    }

    public final String getCid() {
        return this.cid;
    }

    public final String getCommentContent() {
        return this.commentContent;
    }

    public final Integer getCommentVisible() {
        return this.commentVisible;
    }

    public final int getDiggType() {
        return this.diggType;
    }

    public final int getEnterpriseType() {
        return this.enterpriseType;
    }

    public final String getForwardId() {
        return this.forwardId;
    }

    public final UrlModel getLabelThumb() {
        return this.labelThumb;
    }

    public final String getNoticeId() {
        return this.noticeId;
    }

    public final int getNoticeType() {
        return this.noticeType;
    }

    public final UrlModel getOriginCover() {
        return this.originCover;
    }

    public final String getUniqType() {
        return this.uniqType;
    }

    public final boolean isStory() {
        return this.isStory;
    }

    public final void setAwemeType(int i) {
        this.awemeType = i;
    }

    public final void setForwardId(String str) {
        this.forwardId = str;
    }

    public final void setLabelThumb(UrlModel urlModel) {
        this.labelThumb = urlModel;
    }

    public final void setOriginCover(UrlModel urlModel) {
        this.originCover = urlModel;
    }

    public NoticeInfo(int i, String str, int i2, String awemeId, int i3, String str2, UrlModel urlModel, UrlModel urlModel2, int i4, String str3, int i5, String str4, boolean z, Integer num, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.noticeType = i;
        this.noticeId = str;
        this.diggType = i2;
        this.awemeId = awemeId;
        this.enterpriseType = i3;
        this.cid = str2;
        this.labelThumb = urlModel;
        this.originCover = urlModel2;
        this.awemeType = i4;
        this.forwardId = str3;
        this.awemeEnterpriseType = i5;
        this.commentContent = str4;
        this.isStory = z;
        this.commentVisible = num;
        this.avatarMoreSchema = str5;
        this.uniqType = str6;
        this.accountType = str7;
    }
}
