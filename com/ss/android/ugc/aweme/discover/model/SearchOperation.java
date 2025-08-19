package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchOperation implements Serializable {

    @SerializedName("banner")
    public UrlModel banner;

    @SerializedName("activity_id")
    public String cardId;

    @SerializedName("link_desc")
    public String desc;

    @SerializedName("doc_id")
    public String docId;

    @SerializedName("hide_appointment_avatar")
    public Integer hideAvatar;
    public boolean isLive;

    @SerializedName("link_url")
    public String link;

    @SerializedName("reservation_users")
    public List<LiveReservationUser> liveReservations;

    @SerializedName("live_type")
    public Integer liveType;
    public boolean recorded;

    @SerializedName("related_users")
    public List<? extends User> relatedUsers;

    @SerializedName("scale")
    public Integer scale;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public static final class LiveTypeConstants {
        public static final LiveTypeConstants INSTANCE = new LiveTypeConstants();
    }

    public final SearchOperation copy(String str, String str2, String str3, UrlModel urlModel, String str4, List<? extends User> list, Integer num, Integer num2, boolean z, boolean z2, String str5, List<LiveReservationUser> list2, Integer num3) {
        return new SearchOperation(str, str2, str3, urlModel, str4, list, num, num2, z, z2, str5, list2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchOperation)) {
            return false;
        }
        SearchOperation searchOperation = (SearchOperation) obj;
        return Intrinsics.areEqual(this.title, searchOperation.title) && Intrinsics.areEqual(this.desc, searchOperation.desc) && Intrinsics.areEqual(this.link, searchOperation.link) && Intrinsics.areEqual(this.banner, searchOperation.banner) && Intrinsics.areEqual(this.cardId, searchOperation.cardId) && Intrinsics.areEqual(this.relatedUsers, searchOperation.relatedUsers) && Intrinsics.areEqual(this.scale, searchOperation.scale) && Intrinsics.areEqual(this.liveType, searchOperation.liveType) && this.recorded == searchOperation.recorded && this.isLive == searchOperation.isLive && Intrinsics.areEqual(this.docId, searchOperation.docId) && Intrinsics.areEqual(this.liveReservations, searchOperation.liveReservations) && Intrinsics.areEqual(this.hideAvatar, searchOperation.hideAvatar);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.desc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.link;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.banner;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str4 = this.cardId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<? extends User> list = this.relatedUsers;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.scale;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.liveType;
        int iHashCode8 = (((((iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.recorded ? 1231 : 1237)) * 31) + (this.isLive ? 1231 : 1237)) * 31;
        String str5 = this.docId;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<LiveReservationUser> list2 = this.liveReservations;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num3 = this.hideAvatar;
        return iHashCode10 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "SearchOperation(title=" + this.title + ", desc=" + this.desc + ", link=" + this.link + ", banner=" + this.banner + ", cardId=" + this.cardId + ", relatedUsers=" + this.relatedUsers + ", scale=" + this.scale + ", liveType=" + this.liveType + ", recorded=" + this.recorded + ", isLive=" + this.isLive + ", docId=" + this.docId + ", liveReservations=" + this.liveReservations + ", hideAvatar=" + this.hideAvatar + ')';
    }

    public final UrlModel getBanner() {
        return this.banner;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDocId() {
        return this.docId;
    }

    public final Integer getHideAvatar() {
        return this.hideAvatar;
    }

    public final String getLink() {
        return this.link;
    }

    public final List<LiveReservationUser> getLiveReservations() {
        return this.liveReservations;
    }

    public final Integer getLiveType() {
        return this.liveType;
    }

    public final boolean getRecorded() {
        return this.recorded;
    }

    public final List<User> getRelatedUsers() {
        return this.relatedUsers;
    }

    public final Integer getScale() {
        return this.scale;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isLive() {
        return this.isLive;
    }

    public SearchOperation() {
        this("", "", "", null, "", null, 0, 0, false, false, "", null, 0);
    }

    public final void setBanner(UrlModel urlModel) {
        this.banner = urlModel;
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setDocId(String str) {
        this.docId = str;
    }

    public final void setHideAvatar(Integer num) {
        this.hideAvatar = num;
    }

    public final void setLink(String str) {
        this.link = str;
    }

    public final void setLive(boolean z) {
        this.isLive = z;
    }

    public final void setLiveReservations(List<LiveReservationUser> list) {
        this.liveReservations = list;
    }

    public final void setLiveType(Integer num) {
        this.liveType = num;
    }

    public final void setRecorded(boolean z) {
        this.recorded = z;
    }

    public final void setRelatedUsers(List<? extends User> list) {
        this.relatedUsers = list;
    }

    public final void setScale(Integer num) {
        this.scale = num;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public SearchOperation(String str, String str2, String str3, UrlModel urlModel, String str4, List<? extends User> list, Integer num, Integer num2, boolean z, boolean z2, String str5, List<LiveReservationUser> list2, Integer num3) {
        this.title = str;
        this.desc = str2;
        this.link = str3;
        this.banner = urlModel;
        this.cardId = str4;
        this.relatedUsers = list;
        this.scale = num;
        this.liveType = num2;
        this.recorded = z;
        this.isLive = z2;
        this.docId = str5;
        this.liveReservations = list2;
        this.hideAvatar = num3;
    }
}
