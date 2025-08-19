package com.ss.android.ugc.aweme.sticker.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class WelfareActivity implements Serializable, Parcelable {
    public static final Parcelable.Creator<WelfareActivity> CREATOR = new C445510HSg(WelfareActivity.class);

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String description;

    @SerializedName("match_donate_deadline")
    public final String donateDeadline;

    @SerializedName("match_donate_money")
    public final Long donateMoney;

    @SerializedName("match_donate_range")
    public final int[] donateRange;

    @SerializedName("match_donate_sponsor")
    public final String donateSponsor;

    @SerializedName("match_donate_user_cnt")
    public final Long donateUserCount;

    @SerializedName("match_donate_expired")
    public final Boolean expired;

    @SerializedName("new_match_donate_user")
    public final Boolean newMatchDonateUser;

    @SerializedName("org_aweme_user_id")
    public final Long organizationId;

    @SerializedName("org_short_name")
    public final String organizationName;

    @SerializedName("org_aweme_sec_user_id")
    public final String organizationSecId;

    @SerializedName("proj_id")
    public final long projectId;

    @SerializedName("proj_name")
    public final String projectName;

    @SerializedName("proj_schema_url")
    public final String projectSchema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("used_match_donate_money")
    public final Long usedDonateMoney;

    public WelfareActivity(Parcel parcel) {
        this.title = parcel.readString();
        this.description = parcel.readString();
        this.projectId = parcel.readLong();
        this.projectName = parcel.readString();
        this.projectSchema = parcel.readString();
        this.organizationName = parcel.readString();
        if (parcel.readByte() == 0) {
            this.organizationId = null;
        } else {
            this.organizationId = Long.valueOf(parcel.readLong());
        }
        this.organizationSecId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.donateMoney = null;
        } else {
            this.donateMoney = Long.valueOf(parcel.readLong());
        }
        this.donateSponsor = parcel.readString();
        this.donateRange = parcel.createIntArray();
        this.donateDeadline = parcel.readString();
        if (parcel.readByte() == 0) {
            this.usedDonateMoney = null;
        } else {
            this.usedDonateMoney = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.donateUserCount = null;
        } else {
            this.donateUserCount = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.newMatchDonateUser = null;
        } else {
            this.newMatchDonateUser = Boolean.valueOf(parcel.readByte() != 0);
        }
        if (parcel.readByte() == 0) {
            this.expired = null;
        } else {
            this.expired = Boolean.valueOf(parcel.readByte() != 0);
        }
    }

    public final WelfareActivity copy(String str, String str2, long j, String str3, String str4, String str5, Long l, String str6, Long l2, String str7, int[] iArr, String str8, Long l3, Long l4, Boolean bool, Boolean bool2) {
        return new WelfareActivity(str, str2, j, str3, str4, str5, l, str6, l2, str7, iArr, str8, l3, l4, bool, bool2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "WelfareActivity(title=" + this.title + ", description=" + this.description + ", projectId=" + this.projectId + ", projectName=" + this.projectName + ", projectSchema=" + this.projectSchema + ", organizationName=" + this.organizationName + ", organizationId=" + this.organizationId + ", organizationSecId=" + this.organizationSecId + ", donateMoney=" + this.donateMoney + ", donateSponsor=" + this.donateSponsor + ", donateRange=" + Arrays.toString(this.donateRange) + ", donateDeadline=" + this.donateDeadline + ", usedDonateMoney=" + this.usedDonateMoney + ", donateUserCount=" + this.donateUserCount + ", newMatchDonateUser=" + this.newMatchDonateUser + ", expired=" + this.expired + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.description);
        parcel.writeLong(this.projectId);
        parcel.writeString(this.projectName);
        parcel.writeString(this.projectSchema);
        parcel.writeString(this.organizationName);
        if (this.organizationId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.organizationId.longValue());
        }
        parcel.writeString(this.organizationSecId);
        if (this.donateMoney == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.donateMoney.longValue());
        }
        parcel.writeString(this.donateSponsor);
        parcel.writeIntArray(this.donateRange);
        parcel.writeString(this.donateDeadline);
        if (this.usedDonateMoney == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.usedDonateMoney.longValue());
        }
        if (this.donateUserCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.donateUserCount.longValue());
        }
        if (this.newMatchDonateUser == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.newMatchDonateUser.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.expired == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.expired.booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDonateDeadline() {
        return this.donateDeadline;
    }

    public final Long getDonateMoney() {
        return this.donateMoney;
    }

    public final int[] getDonateRange() {
        return this.donateRange;
    }

    public final String getDonateSponsor() {
        return this.donateSponsor;
    }

    public final Long getDonateUserCount() {
        return this.donateUserCount;
    }

    public final Boolean getExpired() {
        return this.expired;
    }

    public final Boolean getNewMatchDonateUser() {
        return this.newMatchDonateUser;
    }

    public final Long getOrganizationId() {
        return this.organizationId;
    }

    public final String getOrganizationName() {
        return this.organizationName;
    }

    public final String getOrganizationSecId() {
        return this.organizationSecId;
    }

    public final long getProjectId() {
        return this.projectId;
    }

    public final String getProjectName() {
        return this.projectName;
    }

    public final String getProjectSchema() {
        return this.projectSchema;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getUsedDonateMoney() {
        return this.usedDonateMoney;
    }

    public final boolean isMatchDonateEnable() {
        boolean z;
        String str = this.donateSponsor;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final boolean isWelfareActivityExpired() {
        return Intrinsics.areEqual(this.expired, Boolean.TRUE);
    }

    public final boolean isWelfareActivityFinish() {
        return Intrinsics.areEqual(this.usedDonateMoney, this.donateMoney);
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int iHashCode11;
        int iHashCode12;
        int iHashCode13;
        int iHashCode14;
        String str = this.title;
        int iHashCode15 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.description;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        long j = this.projectId;
        int i2 = (((i + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.projectName;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str4 = this.projectSchema;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str5 = this.organizationName;
        if (str5 != null) {
            iHashCode5 = str5.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        Long l = this.organizationId;
        if (l != null) {
            iHashCode6 = l.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i6 = (i5 + iHashCode6) * 31;
        String str6 = this.organizationSecId;
        if (str6 != null) {
            iHashCode7 = str6.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i7 = (i6 + iHashCode7) * 31;
        Long l2 = this.donateMoney;
        if (l2 != null) {
            iHashCode8 = l2.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i8 = (i7 + iHashCode8) * 31;
        String str7 = this.donateSponsor;
        if (str7 != null) {
            iHashCode9 = str7.hashCode();
        } else {
            iHashCode9 = 0;
        }
        int i9 = (i8 + iHashCode9) * 31;
        int[] iArr = this.donateRange;
        if (iArr != null) {
            iHashCode10 = Arrays.hashCode(iArr);
        } else {
            iHashCode10 = 0;
        }
        int i10 = (i9 + iHashCode10) * 31;
        String str8 = this.donateDeadline;
        if (str8 != null) {
            iHashCode11 = str8.hashCode();
        } else {
            iHashCode11 = 0;
        }
        int i11 = (i10 + iHashCode11) * 31;
        Long l3 = this.usedDonateMoney;
        if (l3 != null) {
            iHashCode12 = l3.hashCode();
        } else {
            iHashCode12 = 0;
        }
        int i12 = (i11 + iHashCode12) * 31;
        Long l4 = this.donateUserCount;
        if (l4 != null) {
            iHashCode13 = l4.hashCode();
        } else {
            iHashCode13 = 0;
        }
        int i13 = (i12 + iHashCode13) * 31;
        Boolean bool = this.newMatchDonateUser;
        if (bool != null) {
            iHashCode14 = bool.hashCode();
        } else {
            iHashCode14 = 0;
        }
        int i14 = (i13 + iHashCode14) * 31;
        Boolean bool2 = this.expired;
        if (bool2 != null) {
            iHashCode15 = bool2.hashCode();
        }
        return i14 + iHashCode15;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(WelfareActivity.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.model.WelfareActivity");
        WelfareActivity welfareActivity = (WelfareActivity) obj;
        if (!Intrinsics.areEqual(this.title, welfareActivity.title) || !Intrinsics.areEqual(this.description, welfareActivity.description) || this.projectId != welfareActivity.projectId || !Intrinsics.areEqual(this.projectName, welfareActivity.projectName) || !Intrinsics.areEqual(this.projectSchema, welfareActivity.projectSchema) || !Intrinsics.areEqual(this.organizationName, welfareActivity.organizationName) || !Intrinsics.areEqual(this.organizationId, welfareActivity.organizationId) || !Intrinsics.areEqual(this.organizationSecId, welfareActivity.organizationSecId) || !Intrinsics.areEqual(this.donateMoney, welfareActivity.donateMoney) || !Intrinsics.areEqual(this.donateSponsor, welfareActivity.donateSponsor)) {
            return false;
        }
        int[] iArr = this.donateRange;
        if (iArr != null) {
            int[] iArr2 = welfareActivity.donateRange;
            if (iArr2 == null || !Arrays.equals(iArr, iArr2)) {
                return false;
            }
        } else if (welfareActivity.donateRange != null) {
            return false;
        }
        if (Intrinsics.areEqual(this.donateDeadline, welfareActivity.donateDeadline) && Intrinsics.areEqual(this.usedDonateMoney, welfareActivity.usedDonateMoney) && Intrinsics.areEqual(this.donateUserCount, welfareActivity.donateUserCount) && Intrinsics.areEqual(this.newMatchDonateUser, welfareActivity.newMatchDonateUser) && Intrinsics.areEqual(this.expired, welfareActivity.expired)) {
            return true;
        }
        return false;
    }

    public WelfareActivity(String str, String str2, long j, String str3, String str4, String str5, Long l, String str6, Long l2, String str7, int[] iArr, String str8, Long l3, Long l4, Boolean bool, Boolean bool2) {
        this.title = str;
        this.description = str2;
        this.projectId = j;
        this.projectName = str3;
        this.projectSchema = str4;
        this.organizationName = str5;
        this.organizationId = l;
        this.organizationSecId = str6;
        this.donateMoney = l2;
        this.donateSponsor = str7;
        this.donateRange = iArr;
        this.donateDeadline = str8;
        this.usedDonateMoney = l3;
        this.donateUserCount = l4;
        this.newMatchDonateUser = bool;
        this.expired = bool2;
    }
}
