package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImageTemplateModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EditImageTemplateModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditImageTemplateModel> CREATOR = new Parcelable.Creator<EditImageTemplateModel>() { // from class: X.0Gm7
        @Override // android.os.Parcelable.Creator
        public final EditImageTemplateModel[] newArray(int i) {
            return new EditImageTemplateModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditImageTemplateModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Effect effect = (Effect) parcel.readParcelable(EditImageTemplateModel.class.getClassLoader());
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new EditImageTemplateModel(string, effect, z, parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("category_id")
    public String categoryId;

    @SerializedName("category_name")
    public String categoryName;

    @SerializedName("effect")
    public Effect effect;

    @SerializedName("effect_uuid_in_nle")
    public String effectUUidInNle;

    @SerializedName("is_recommend")
    public boolean isRecommend;
    public transient String preCategoryId;
    public transient Effect preEffect;

    public final EditImageTemplateModel copy(String str, Effect effect, boolean z, String str2, String str3) {
        return new EditImageTemplateModel(str, effect, z, str2, str3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditImageTemplateModel)) {
            return false;
        }
        EditImageTemplateModel editImageTemplateModel = (EditImageTemplateModel) obj;
        return Intrinsics.areEqual(this.effectUUidInNle, editImageTemplateModel.effectUUidInNle) && Intrinsics.areEqual(this.effect, editImageTemplateModel.effect) && this.isRecommend == editImageTemplateModel.isRecommend && Intrinsics.areEqual(this.categoryId, editImageTemplateModel.categoryId) && Intrinsics.areEqual(this.categoryName, editImageTemplateModel.categoryName);
    }

    public int hashCode() {
        String str = this.effectUUidInNle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Effect effect = this.effect;
        int iHashCode2 = (((iHashCode + (effect == null ? 0 : effect.hashCode())) * 31) + (this.isRecommend ? 1231 : 1237)) * 31;
        String str2 = this.categoryId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.categoryName;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditImageTemplateModel(effectUUidInNle=");
        sb.append(this.effectUUidInNle);
        sb.append(", effect=");
        sb.append(this.effect);
        sb.append(", isRecommend=");
        sb.append(this.isRecommend);
        sb.append(", categoryId=");
        sb.append(this.categoryId);
        sb.append(", categoryName=");
        sb.append(this.categoryName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.effectUUidInNle);
        dest.writeParcelable(this.effect, i);
        dest.writeInt(this.isRecommend ? 1 : 0);
        dest.writeString(this.categoryId);
        dest.writeString(this.categoryName);
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final String getEffectUUidInNle() {
        return this.effectUUidInNle;
    }

    public final String getPreCategoryId() {
        return this.preCategoryId;
    }

    public final Effect getPreEffect() {
        return this.preEffect;
    }

    public final boolean isRecommend() {
        return this.isRecommend;
    }

    public EditImageTemplateModel() {
        this("", null, false, null, null);
    }

    public final void setCategoryId(String str) {
        this.categoryId = str;
    }

    public final void setCategoryName(String str) {
        this.categoryName = str;
    }

    public final void setEffect(Effect effect) {
        this.effect = effect;
    }

    public final void setEffectUUidInNle(String str) {
        this.effectUUidInNle = str;
    }

    public final void setPreCategoryId(String str) {
        this.preCategoryId = str;
    }

    public final void setPreEffect(Effect effect) {
        this.preEffect = effect;
    }

    public final void setRecommend(boolean z) {
        this.isRecommend = z;
    }

    public EditImageTemplateModel(String str, Effect effect, boolean z, String str2, String str3) {
        this.effectUUidInNle = str;
        this.effect = effect;
        this.isRecommend = z;
        this.categoryId = str2;
        this.categoryName = str3;
    }
}
