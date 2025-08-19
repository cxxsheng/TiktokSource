package com.ss.android.ugc.aweme.music.model.template;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TemplateResponseItem implements Serializable {

    @SerializedName("author")
    public final User author;

    @SerializedName("challenge")
    public final ArrayList<String> challengeIds;

    @SerializedName("client_key")
    public final String clientKey;

    @SerializedName("desc")
    public final String description;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("fragment_count")
    public final int fragmentCount;

    @SerializedName("template_id")
    public final long id;

    @SerializedName("is_collected")
    public final boolean isCollected;

    @SerializedName("item_type")
    public final int itemType;

    @SerializedName("md5")
    public final String md5;

    @SerializedName("music")
    public final Music music;

    @SerializedName("nle_template_md5")
    public final String nleTemplateMd5;

    @SerializedName("nle_template_url")
    public final String nleTemplateUrl;

    @SerializedName("sdk_version")
    public final String sdkVersion;

    @SerializedName("share_id")
    public final String shareId;

    @SerializedName("template_url")
    public final String templateUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("usage_amount")
    public final long usageAmount;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public Video video;

    public final TemplateResponseItem copy(long j, User user, Music music, Video video, String str, String str2, String str3, int i, long j2, String str4, boolean z, String str5, int i2, String str6, String str7, String str8, ArrayList<String> arrayList, String str9, String str10) {
        return new TemplateResponseItem(j, user, music, video, str, str2, str3, i, j2, str4, z, str5, i2, str6, str7, str8, arrayList, str9, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemplateResponseItem)) {
            return false;
        }
        TemplateResponseItem templateResponseItem = (TemplateResponseItem) obj;
        return this.id == templateResponseItem.id && Intrinsics.areEqual(this.author, templateResponseItem.author) && Intrinsics.areEqual(this.music, templateResponseItem.music) && Intrinsics.areEqual(this.video, templateResponseItem.video) && Intrinsics.areEqual(this.title, templateResponseItem.title) && Intrinsics.areEqual(this.description, templateResponseItem.description) && Intrinsics.areEqual(this.templateUrl, templateResponseItem.templateUrl) && this.fragmentCount == templateResponseItem.fragmentCount && this.usageAmount == templateResponseItem.usageAmount && Intrinsics.areEqual(this.extra, templateResponseItem.extra) && this.isCollected == templateResponseItem.isCollected && Intrinsics.areEqual(this.sdkVersion, templateResponseItem.sdkVersion) && this.itemType == templateResponseItem.itemType && Intrinsics.areEqual(this.md5, templateResponseItem.md5) && Intrinsics.areEqual(this.shareId, templateResponseItem.shareId) && Intrinsics.areEqual(this.clientKey, templateResponseItem.clientKey) && Intrinsics.areEqual(this.challengeIds, templateResponseItem.challengeIds) && Intrinsics.areEqual(this.nleTemplateUrl, templateResponseItem.nleTemplateUrl) && Intrinsics.areEqual(this.nleTemplateMd5, templateResponseItem.nleTemplateMd5);
    }

    public int hashCode() {
        long j = this.id;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        User user = this.author;
        int iHashCode = (i + (user == null ? 0 : user.hashCode())) * 31;
        Music music = this.music;
        int iHashCode2 = (iHashCode + (music == null ? 0 : music.hashCode())) * 31;
        Video video = this.video;
        int iHashCode3 = (iHashCode2 + (video == null ? 0 : video.hashCode())) * 31;
        String str = this.title;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.templateUrl;
        int iHashCode6 = (((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.fragmentCount) * 31;
        long j2 = this.usageAmount;
        int i2 = (iHashCode6 + ((int) ((j2 >>> 32) ^ j2))) * 31;
        String str4 = this.extra;
        int iHashCode7 = (((i2 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.isCollected ? 1231 : 1237)) * 31;
        String str5 = this.sdkVersion;
        int iHashCode8 = (((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.itemType) * 31;
        String str6 = this.md5;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.shareId;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.clientKey;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        ArrayList<String> arrayList = this.challengeIds;
        int iHashCode12 = (iHashCode11 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str9 = this.nleTemplateUrl;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.nleTemplateMd5;
        return iHashCode13 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "TemplateResponseItem(id=" + this.id + ", author=" + this.author + ", music=" + this.music + ", video=" + this.video + ", title=" + this.title + ", description=" + this.description + ", templateUrl=" + this.templateUrl + ", fragmentCount=" + this.fragmentCount + ", usageAmount=" + this.usageAmount + ", extra=" + this.extra + ", isCollected=" + this.isCollected + ", sdkVersion=" + this.sdkVersion + ", itemType=" + this.itemType + ", md5=" + this.md5 + ", shareId=" + this.shareId + ", clientKey=" + this.clientKey + ", challengeIds=" + this.challengeIds + ", nleTemplateUrl=" + this.nleTemplateUrl + ", nleTemplateMd5=" + this.nleTemplateMd5 + ')';
    }

    public final User getAuthor() {
        return this.author;
    }

    public final ArrayList<String> getChallengeIds() {
        return this.challengeIds;
    }

    public final String getClientKey() {
        return this.clientKey;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final int getFragmentCount() {
        return this.fragmentCount;
    }

    public final long getId() {
        return this.id;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final Music getMusic() {
        return this.music;
    }

    public final String getNleTemplateMd5() {
        return this.nleTemplateMd5;
    }

    public final String getNleTemplateUrl() {
        return this.nleTemplateUrl;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final String getShareId() {
        return this.shareId;
    }

    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getUsageAmount() {
        return this.usageAmount;
    }

    public final Video getVideo() {
        return this.video;
    }

    public final boolean isCollected() {
        return this.isCollected;
    }

    public TemplateResponseItem() {
        this(-1L, null, null, null, "not_set", "not_set", "not_set", 0, 0L, "not_set", false, "not_set", -1, "not_set", null, null, new ArrayList(), "not_set", "not_set");
    }

    public final void setVideo(Video video) {
        this.video = video;
    }

    public final NewMvItem toNewMvItem(int i, String mvRequestId) {
        Intrinsics.checkNotNullParameter(mvRequestId, "mvRequestId");
        if (this.video != null) {
            long j = this.id;
            Video video = this.video;
            Intrinsics.checkNotNull(video);
            boolean z = this.isCollected;
            User user = this.author;
            Music music = this.music;
            String str = this.title;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = this.description;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = this.templateUrl;
            String str5 = "not_set";
            if (str4 == null) {
                str4 = "not_set";
            }
            int i2 = this.fragmentCount;
            long j2 = this.usageAmount;
            String str6 = this.extra;
            if (str6 == null) {
                str6 = "not_set";
            }
            String str7 = this.sdkVersion;
            if (str7 != null) {
                str5 = str7;
            }
            int i3 = this.itemType;
            String str8 = this.md5;
            String str9 = this.shareId;
            String str10 = this.clientKey;
            String str11 = this.nleTemplateUrl;
            if (str11 != null) {
                str2 = str11;
            }
            String str12 = str3;
            String str13 = str4;
            String str14 = str;
            CutsameDataItem cutsameDataItem = new CutsameDataItem(user, music, str14, str12, str13, i2, j2, str6, str5, i3, str8, str9, str10, str2, this.nleTemplateMd5, -1, null, null, null);
            ArrayList<String> arrayList = this.challengeIds;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            return new NewMvItem(i, j, video, z, null, cutsameDataItem, arrayList, mvRequestId, false, null, null, null);
        }
        throw new IllegalArgumentException();
    }

    public TemplateResponseItem(long j, User user, Music music, Video video, String str, String str2, String str3, int i, long j2, String str4, boolean z, String str5, int i2, String str6, String str7, String str8, ArrayList<String> arrayList, String str9, String str10) {
        this.id = j;
        this.author = user;
        this.music = music;
        this.video = video;
        this.title = str;
        this.description = str2;
        this.templateUrl = str3;
        this.fragmentCount = i;
        this.usageAmount = j2;
        this.extra = str4;
        this.isCollected = z;
        this.sdkVersion = str5;
        this.itemType = i2;
        this.md5 = str6;
        this.shareId = str7;
        this.clientKey = str8;
        this.challengeIds = arrayList;
        this.nleTemplateUrl = str9;
        this.nleTemplateMd5 = str10;
    }
}
