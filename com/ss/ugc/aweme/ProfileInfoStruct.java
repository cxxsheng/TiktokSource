package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.profile.model.PersonalTagStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ProfileInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProfileInfoStruct> CREATOR = new C445510HSg(ProfileInfoStruct.class);

    @SerializedName("ip_location_v2")
    public final String ipLocationV2;

    @SerializedName("offline_info_list_v2")
    public final List<OfflineInfo> offlineInfoListV2;

    @SerializedName("personal_center")
    public final PersonalCenterStruct personalCenterStruct;

    @SerializedName("personal_tag_list_v2")
    public final List<PersonalTagStruct> personalTagListV2;

    @SerializedName("service_card_info")
    public final ServiceCardList serviceCardInfo;

    public final ProfileInfoStruct copy(PersonalCenterStruct personalCenterStruct, ServiceCardList serviceCardList, List<? extends PersonalTagStruct> list, List<? extends OfflineInfo> list2, String str) {
        return new ProfileInfoStruct(personalCenterStruct, serviceCardList, list, list2, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileInfoStruct)) {
            return false;
        }
        ProfileInfoStruct profileInfoStruct = (ProfileInfoStruct) obj;
        return Intrinsics.areEqual(this.personalCenterStruct, profileInfoStruct.personalCenterStruct) && Intrinsics.areEqual(this.serviceCardInfo, profileInfoStruct.serviceCardInfo) && Intrinsics.areEqual(this.personalTagListV2, profileInfoStruct.personalTagListV2) && Intrinsics.areEqual(this.offlineInfoListV2, profileInfoStruct.offlineInfoListV2) && Intrinsics.areEqual(this.ipLocationV2, profileInfoStruct.ipLocationV2);
    }

    public int hashCode() {
        PersonalCenterStruct personalCenterStruct = this.personalCenterStruct;
        int iHashCode = (personalCenterStruct == null ? 0 : personalCenterStruct.hashCode()) * 31;
        ServiceCardList serviceCardList = this.serviceCardInfo;
        int iHashCode2 = (iHashCode + (serviceCardList == null ? 0 : serviceCardList.hashCode())) * 31;
        List<PersonalTagStruct> list = this.personalTagListV2;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<OfflineInfo> list2 = this.offlineInfoListV2;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.ipLocationV2;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileInfoStruct(personalCenterStruct=");
        sb.append(this.personalCenterStruct);
        sb.append(", serviceCardInfo=");
        sb.append(this.serviceCardInfo);
        sb.append(", personalTagListV2=");
        sb.append(this.personalTagListV2);
        sb.append(", offlineInfoListV2=");
        sb.append(this.offlineInfoListV2);
        sb.append(", ipLocationV2=");
        sb.append(this.ipLocationV2);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.personalCenterStruct, i);
        parcel.writeParcelable(this.serviceCardInfo, i);
        parcel.writeTypedList(this.personalTagListV2);
        parcel.writeTypedList(this.offlineInfoListV2);
        parcel.writeString(this.ipLocationV2);
    }

    public final String getIpLocationV2() {
        return this.ipLocationV2;
    }

    public final List<OfflineInfo> getOfflineInfoListV2() {
        return this.offlineInfoListV2;
    }

    public final PersonalCenterStruct getPersonalCenterStruct() {
        return this.personalCenterStruct;
    }

    public final List<PersonalTagStruct> getPersonalTagListV2() {
        return this.personalTagListV2;
    }

    public final ServiceCardList getServiceCardInfo() {
        return this.serviceCardInfo;
    }

    public ProfileInfoStruct() {
        this(null, null, null, null, null);
    }

    public ProfileInfoStruct(Parcel parcel) {
        this(null, null, null, null, null);
        this.personalCenterStruct = (PersonalCenterStruct) parcel.readParcelable(PersonalCenterStruct.class.getClassLoader());
        this.serviceCardInfo = (ServiceCardList) parcel.readParcelable(ServiceCardList.class.getClassLoader());
        this.personalTagListV2 = parcel.createTypedArrayList(PersonalTagStruct.CREATOR);
        this.offlineInfoListV2 = parcel.createTypedArrayList(OfflineInfo.CREATOR);
        this.ipLocationV2 = parcel.readString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProfileInfoStruct(PersonalCenterStruct personalCenterStruct, ServiceCardList serviceCardList, List<? extends PersonalTagStruct> list, List<? extends OfflineInfo> list2, String str) {
        this.personalCenterStruct = personalCenterStruct;
        this.serviceCardInfo = serviceCardList;
        this.personalTagListV2 = list;
        this.offlineInfoListV2 = list2;
        this.ipLocationV2 = str;
    }
}
