package com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SubscriptionCard implements Serializable {

    @SerializedName("article_list")
    public List<SubscriptionArticle> articleList;

    @SerializedName("avatar")
    public UrlModel avatar;

    @SerializedName("card_id")
    public long cardId;

    @SerializedName("nick_name")
    public String nickName;

    @SerializedName("receive_time")
    public long receiveTime;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("user_id")
    public long userId;

    public final SubscriptionCard copy(long j, String str, long j2, String str2, UrlModel urlModel, long j3, List<SubscriptionArticle> list) {
        return new SubscriptionCard(j, str, j2, str2, urlModel, j3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscriptionCard)) {
            return false;
        }
        SubscriptionCard subscriptionCard = (SubscriptionCard) obj;
        return this.cardId == subscriptionCard.cardId && Intrinsics.areEqual(this.secUid, subscriptionCard.secUid) && this.userId == subscriptionCard.userId && Intrinsics.areEqual(this.nickName, subscriptionCard.nickName) && Intrinsics.areEqual(this.avatar, subscriptionCard.avatar) && this.receiveTime == subscriptionCard.receiveTime && Intrinsics.areEqual(this.articleList, subscriptionCard.articleList);
    }

    public int hashCode() {
        long j = this.cardId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.secUid;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j2 = this.userId;
        int i2 = (((i + iHashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.nickName;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.avatar;
        int iHashCode3 = urlModel == null ? 0 : urlModel.hashCode();
        long j3 = this.receiveTime;
        int i3 = (((iHashCode2 + iHashCode3) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        List<SubscriptionArticle> list = this.articleList;
        return i3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscriptionCard(cardId=");
        sb.append(this.cardId);
        sb.append(", secUid=");
        sb.append(this.secUid);
        sb.append(", userId=");
        sb.append(this.userId);
        sb.append(", nickName=");
        sb.append(this.nickName);
        sb.append(", avatar=");
        sb.append(this.avatar);
        sb.append(", receiveTime=");
        sb.append(this.receiveTime);
        sb.append(", articleList=");
        sb.append(this.articleList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<SubscriptionArticle> getArticleList() {
        return this.articleList;
    }

    public final UrlModel getAvatar() {
        return this.avatar;
    }

    public final long getCardId() {
        return this.cardId;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final long getReceiveTime() {
        return this.receiveTime;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final long getUserId() {
        return this.userId;
    }

    public SubscriptionCard() {
        this(0L, "", 0L, "", null, 0L, null);
    }

    public final void setArticleList(List<SubscriptionArticle> list) {
        this.articleList = list;
    }

    public final void setAvatar(UrlModel urlModel) {
        this.avatar = urlModel;
    }

    public final void setCardId(long j) {
        this.cardId = j;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setReceiveTime(long j) {
        this.receiveTime = j;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setUserId(long j) {
        this.userId = j;
    }

    public SubscriptionCard(long j, String str, long j2, String str2, UrlModel urlModel, long j3, List<SubscriptionArticle> list) {
        this.cardId = j;
        this.secUid = str;
        this.userId = j2;
        this.nickName = str2;
        this.avatar = urlModel;
        this.receiveTime = j3;
        this.articleList = list;
    }
}
