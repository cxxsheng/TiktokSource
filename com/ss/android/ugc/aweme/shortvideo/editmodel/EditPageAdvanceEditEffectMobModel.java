package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageAdvanceEditEffectMobModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditPageAdvanceEditEffectMobModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditPageAdvanceEditEffectMobModel> CREATOR = new Parcelable.Creator<EditPageAdvanceEditEffectMobModel>() { // from class: X.0SwL
        @Override // android.os.Parcelable.Creator
        public final EditPageAdvanceEditEffectMobModel[] newArray(int i) {
            return new EditPageAdvanceEditEffectMobModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditPageAdvanceEditEffectMobModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EditPageAdvanceEditEffectMobModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
        }
    };

    @SerializedName("category_name")
    public String categoryName;

    @SerializedName("effect_id")
    public String effectId;

    @SerializedName("effect_name")
    public String effectName;

    @SerializedName("tab_index")
    public int tabIndex;

    @SerializedName("tab_name")
    public String tabName;

    public final EditPageAdvanceEditEffectMobModel copy(String str, String str2, String str3, String str4, int i) {
        return new EditPageAdvanceEditEffectMobModel(str, str2, str3, str4, i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditPageAdvanceEditEffectMobModel)) {
            return false;
        }
        EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModel = (EditPageAdvanceEditEffectMobModel) obj;
        return Intrinsics.areEqual(this.effectId, editPageAdvanceEditEffectMobModel.effectId) && Intrinsics.areEqual(this.effectName, editPageAdvanceEditEffectMobModel.effectName) && Intrinsics.areEqual(this.tabName, editPageAdvanceEditEffectMobModel.tabName) && Intrinsics.areEqual(this.categoryName, editPageAdvanceEditEffectMobModel.categoryName) && this.tabIndex == editPageAdvanceEditEffectMobModel.tabIndex;
    }

    public int hashCode() {
        String str = this.effectId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.effectName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tabName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.categoryName;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.tabIndex;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPageAdvanceEditEffectMobModel(effectId=");
        sb.append(this.effectId);
        sb.append(", effectName=");
        sb.append(this.effectName);
        sb.append(", tabName=");
        sb.append(this.tabName);
        sb.append(", categoryName=");
        sb.append(this.categoryName);
        sb.append(", tabIndex=");
        sb.append(this.tabIndex);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.effectId);
        dest.writeString(this.effectName);
        dest.writeString(this.tabName);
        dest.writeString(this.categoryName);
        dest.writeInt(this.tabIndex);
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getEffectName() {
        return this.effectName;
    }

    public final int getTabIndex() {
        return this.tabIndex;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public EditPageAdvanceEditEffectMobModel() {
        this(null, null, null, null, -1);
    }

    public final void setCategoryName(String str) {
        this.categoryName = str;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setEffectName(String str) {
        this.effectName = str;
    }

    public final void setTabIndex(int i) {
        this.tabIndex = i;
    }

    public final void setTabName(String str) {
        this.tabName = str;
    }

    public EditPageAdvanceEditEffectMobModel(String str, String str2, String str3, String str4, int i) {
        this.effectId = str;
        this.effectName = str2;
        this.tabName = str3;
        this.categoryName = str4;
        this.tabIndex = i;
    }
}
