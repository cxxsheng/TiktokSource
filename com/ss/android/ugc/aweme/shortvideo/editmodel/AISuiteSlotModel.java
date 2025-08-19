package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AISuiteSlotModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AISuiteSlotModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AISuiteSlotModel> CREATOR = new Parcelable.Creator<AISuiteSlotModel>() { // from class: X.0GJV
        @Override // android.os.Parcelable.Creator
        public final AISuiteSlotModel[] newArray(int i) {
            return new AISuiteSlotModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AISuiteSlotModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AISuiteSlotModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readString());
        }
    };

    @SerializedName("challenge")
    public List<String> challenge;

    @SerializedName("effect_id")
    public String effectId;

    @SerializedName("effect_name")
    public String effectName;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("icon_url_list")
    public List<String> iconUrlList;

    @SerializedName("music")
    public List<String> music;

    @SerializedName("sdk_extra")
    public String sdkExtra;

    public final AISuiteSlotModel copy(String str, String str2, String str3, List<String> list, List<String> list2, List<String> list3, String str4) {
        return new AISuiteSlotModel(str, str2, str3, list, list2, list3, str4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AISuiteSlotModel)) {
            return false;
        }
        AISuiteSlotModel aISuiteSlotModel = (AISuiteSlotModel) obj;
        return Intrinsics.areEqual(this.effectId, aISuiteSlotModel.effectId) && Intrinsics.areEqual(this.effectName, aISuiteSlotModel.effectName) && Intrinsics.areEqual(this.sdkExtra, aISuiteSlotModel.sdkExtra) && Intrinsics.areEqual(this.challenge, aISuiteSlotModel.challenge) && Intrinsics.areEqual(this.music, aISuiteSlotModel.music) && Intrinsics.areEqual(this.iconUrlList, aISuiteSlotModel.iconUrlList) && Intrinsics.areEqual(this.extra, aISuiteSlotModel.extra);
    }

    public int hashCode() {
        String str = this.effectId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.effectName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sdkExtra;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.challenge;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.music;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.iconUrlList;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str4 = this.extra;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AISuiteSlotModel(effectId=");
        sb.append(this.effectId);
        sb.append(", effectName=");
        sb.append(this.effectName);
        sb.append(", sdkExtra=");
        sb.append(this.sdkExtra);
        sb.append(", challenge=");
        sb.append(this.challenge);
        sb.append(", music=");
        sb.append(this.music);
        sb.append(", iconUrlList=");
        sb.append(this.iconUrlList);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.effectId);
        dest.writeString(this.effectName);
        dest.writeString(this.sdkExtra);
        dest.writeStringList(this.challenge);
        dest.writeStringList(this.music);
        dest.writeStringList(this.iconUrlList);
        dest.writeString(this.extra);
    }

    public final List<String> getChallenge() {
        return this.challenge;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getEffectName() {
        return this.effectName;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final List<String> getIconUrlList() {
        return this.iconUrlList;
    }

    public final List<String> getMusic() {
        return this.music;
    }

    public final String getSdkExtra() {
        return this.sdkExtra;
    }

    public AISuiteSlotModel() {
        this(null, null, null, null, null, null, null);
    }

    public final void setChallenge(List<String> list) {
        this.challenge = list;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setEffectName(String str) {
        this.effectName = str;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setIconUrlList(List<String> list) {
        this.iconUrlList = list;
    }

    public final void setMusic(List<String> list) {
        this.music = list;
    }

    public final void setSdkExtra(String str) {
        this.sdkExtra = str;
    }

    public AISuiteSlotModel(String str, String str2, String str3, List<String> list, List<String> list2, List<String> list3, String str4) {
        this.effectId = str;
        this.effectName = str2;
        this.sdkExtra = str3;
        this.challenge = list;
        this.music = list2;
        this.iconUrlList = list3;
        this.extra = str4;
    }
}
