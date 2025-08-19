package com.ss.android.ugc.aweme.tools.cutsamemv.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.TemplateResponseItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class TemplateResponseItem implements Parcelable {
    public static final Parcelable.Creator<TemplateResponseItem> CREATOR = new Parcelable.Creator<TemplateResponseItem>() { // from class: X.0Fl1
        @Override // android.os.Parcelable.Creator
        public final TemplateResponseItem[] newArray(int i) {
            return new TemplateResponseItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TemplateResponseItem createFromParcel(Parcel parcel) {
            boolean z;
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
            return new TemplateResponseItem(j, user, music, video, string, string2, string3, i, j2, string4, z, parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString());
        }
    };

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

    @SerializedName("free_paid_template")
    public final int freePaidTemplate;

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

    @SerializedName("paid_template_tips")
    public final String paidTemplateTips;

    @SerializedName("paid_template_tips_style")
    public final String paidTemplateTipsColor;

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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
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

    public final int getFreePaidTemplate() {
        return this.freePaidTemplate;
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

    public final String getPaidTemplateTips() {
        return this.paidTemplateTips;
    }

    public final String getPaidTemplateTipsColor() {
        return this.paidTemplateTipsColor;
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
        this(-1L, null, null, null, "not_set", "not_set", "not_set", 0, 0L, "not_set", false, "not_set", -1, "not_set", null, null, new ArrayList(), "not_set", "not_set", -1, null, null);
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
            String str12 = str;
            String str13 = str3;
            String str14 = str4;
            CutsameDataItem cutsameDataItem = new CutsameDataItem(user, music, str12, str13, str14, i2, j2, str6, str5, i3, str8, str9, str10, str2, this.nleTemplateMd5, this.freePaidTemplate, this.paidTemplateTips, this.paidTemplateTipsColor, null);
            ArrayList<String> arrayList = this.challengeIds;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            return new NewMvItem(i, j, video, z, null, cutsameDataItem, arrayList, mvRequestId, false, null, null, null);
        }
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ NewMvItem toNewMvItem$default(TemplateResponseItem templateResponseItem, int i, String str, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                i = 1;
            }
            if ((i2 & 2) != 0) {
                str = "";
            }
            return templateResponseItem.toNewMvItem(i, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toNewMvItem");
    }

    public TemplateResponseItem(long j, User user, Music music, Video video, String str, String str2, String str3, int i, long j2, String str4, boolean z, String str5, int i2, String str6, String str7, String str8, ArrayList<String> arrayList, String str9, String str10, int i3, String str11, String str12) {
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
    }
}
