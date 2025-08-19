package com.ss.android.ugc.aweme.tools.cutsamemv.model;

import X.C432530Gqu;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class TemplateResponseItem implements Parcelable, Serializable {

    @SerializedName("author")
    public final User author;

    @SerializedName("biz_extra")
    public final String bizExtra;

    @SerializedName("challenge")
    public final ArrayList<String> challengeIds;

    @SerializedName("client_key")
    public final String clientKey;

    @SerializedName("desc")
    public final String description;

    @SerializedName("duration")
    public final int duration;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("feature_list")
    public final List<String> featureList;

    @SerializedName("fragment_count")
    public final int fragmentCount;

    @SerializedName("free_paid_template")
    public final int freePaidTemplate;

    @SerializedName("template_id")
    public final long id;

    @SerializedName("is_collected")
    public boolean isCollected;

    @SerializedName("item_type")
    public final int itemType;

    @SerializedName("loki_id")
    public final String lokiId;

    @SerializedName("md5")
    public final String md5;

    @SerializedName("music")
    public final Music music;

    @SerializedName("nle_template_md5")
    public final String nleTemplateMd5;

    @SerializedName("nle_template_url")
    public final String nleTemplateUrl;

    @SerializedName("paid_template_tips")
    public final String paidTemplateTips;

    @SerializedName("paid_template_tips_style")
    public final String paidTemplateTipsColor;

    @SerializedName("provider")
    public final Integer provider;

    @SerializedName("sdk_version")
    public final String sdkVersion;

    @SerializedName("share_id")
    public final String shareId;

    @SerializedName("share_info")
    public final ShareInfo shareInfo;

    @SerializedName("template_url")
    public final String templateUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("usage_amount")
    public final long usageAmount;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public Video video;
    public static final C432530Gqu Companion = new Object() { // from class: X.0Gqu
    };
    public static final Parcelable.Creator<TemplateResponseItem> CREATOR = new Parcelable.Creator<TemplateResponseItem>() { // from class: X.0Fm7
        @Override // android.os.Parcelable.Creator
        public final TemplateResponseItem[] newArray(int i) {
            return new TemplateResponseItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TemplateResponseItem createFromParcel(Parcel parcel) {
            boolean z;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            User user = (User) parcel.readSerializable();
            Music music = (Music) parcel.readSerializable();
            Video video = (Video) parcel.readSerializable();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i = parcel.readInt();
            long j2 = parcel.readLong();
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string5 = parcel.readString();
            int i2 = parcel.readInt();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            int i3 = parcel.readInt();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            int i4 = parcel.readInt();
            String string13 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new TemplateResponseItem(j, user, music, video, string, string2, string3, i, j2, string4, z, string5, i2, string6, string7, string8, arrayListCreateStringArrayList, string9, string10, i3, string11, string12, i4, string13, arrayListCreateStringArrayList2, numValueOf, parcel.readString(), (ShareInfo) parcel.readSerializable());
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.id);
        dest.writeSerializable(this.author);
        dest.writeSerializable(this.music);
        dest.writeSerializable(this.video);
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeString(this.templateUrl);
        dest.writeInt(this.fragmentCount);
        dest.writeLong(this.usageAmount);
        dest.writeString(this.extra);
        dest.writeInt(this.isCollected ? 1 : 0);
        dest.writeString(this.sdkVersion);
        dest.writeInt(this.itemType);
        dest.writeString(this.md5);
        dest.writeString(this.shareId);
        dest.writeString(this.clientKey);
        dest.writeStringList(this.challengeIds);
        dest.writeString(this.nleTemplateUrl);
        dest.writeString(this.nleTemplateMd5);
        dest.writeInt(this.freePaidTemplate);
        dest.writeString(this.paidTemplateTips);
        dest.writeString(this.paidTemplateTipsColor);
        dest.writeInt(this.duration);
        dest.writeString(this.lokiId);
        dest.writeStringList(this.featureList);
        Integer num = this.provider;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.bizExtra);
        dest.writeSerializable(this.shareInfo);
    }

    public final User getAuthor() {
        return this.author;
    }

    public final String getBizExtra() {
        return this.bizExtra;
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

    public final int getDuration() {
        return this.duration;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final List<String> getFeatureList() {
        return this.featureList;
    }

    public final int getFragmentCount() {
        return this.fragmentCount;
    }

    public final int getFreePaidTemplate() {
        return this.freePaidTemplate;
    }

    public final long getId() {
        return this.id;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final String getLokiId() {
        return this.lokiId;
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

    public final String getPaidTemplateTips() {
        return this.paidTemplateTips;
    }

    public final String getPaidTemplateTipsColor() {
        return this.paidTemplateTipsColor;
    }

    public final Integer getProvider() {
        return this.provider;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final String getShareId() {
        return this.shareId;
    }

    public final ShareInfo getShareInfo() {
        return this.shareInfo;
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
        this(-1L, null, null, null, null, null, null, 0, 0L, null, false, null, -1, null, null, null, new ArrayList(), null, null, -1, null, null, 0, null, null, null, null, new ShareInfo());
    }

    public final void setCollected(boolean z) {
        this.isCollected = z;
    }

    public final void setVideo(Video video) {
        this.video = video;
    }

    public TemplateResponseItem(long j, User user, Music music, Video video, String str, String str2, String str3, int i, long j2, String str4, boolean z, String str5, int i2, String str6, String str7, String str8, ArrayList<String> arrayList, String str9, String str10, int i3, String str11, String str12, int i4, String str13, List<String> list, Integer num, String str14, ShareInfo shareInfo) {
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
        this.freePaidTemplate = i3;
        this.paidTemplateTips = str11;
        this.paidTemplateTipsColor = str12;
        this.duration = i4;
        this.lokiId = str13;
        this.featureList = list;
        this.provider = num;
        this.bizExtra = str14;
        this.shareInfo = shareInfo;
    }
}
