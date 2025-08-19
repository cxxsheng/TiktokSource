package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationMultipleStylesSlotModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationMultipleStylesSlotModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AICreationMultipleStylesSlotModel> CREATOR = new Parcelable.Creator<AICreationMultipleStylesSlotModel>() { // from class: X.0FnV
        @Override // android.os.Parcelable.Creator
        public final AICreationMultipleStylesSlotModel[] newArray(int i) {
            return new AICreationMultipleStylesSlotModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationMultipleStylesSlotModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AICreationMultipleStylesSlotModel((Effect) parcel.readParcelable(AICreationMultipleStylesSlotModel.class.getClassLoader()), parcel.createStringArrayList(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("keywords")
    public List<String> customizedKeywords;

    @SerializedName("effect")
    public Effect effect;

    @SerializedName("cache_path")
    public String effectCachePath;

    @SerializedName("result_image_path")
    public String resultImagePath;

    public final AICreationMultipleStylesSlotModel copy(Effect effect, List<String> list, String str, String str2) {
        return new AICreationMultipleStylesSlotModel(effect, list, str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationMultipleStylesSlotModel)) {
            return false;
        }
        AICreationMultipleStylesSlotModel aICreationMultipleStylesSlotModel = (AICreationMultipleStylesSlotModel) obj;
        return Intrinsics.areEqual(this.effect, aICreationMultipleStylesSlotModel.effect) && Intrinsics.areEqual(this.customizedKeywords, aICreationMultipleStylesSlotModel.customizedKeywords) && Intrinsics.areEqual(this.effectCachePath, aICreationMultipleStylesSlotModel.effectCachePath) && Intrinsics.areEqual(this.resultImagePath, aICreationMultipleStylesSlotModel.resultImagePath);
    }

    public int hashCode() {
        Effect effect = this.effect;
        int iHashCode = (effect == null ? 0 : effect.hashCode()) * 31;
        List<String> list = this.customizedKeywords;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.effectCachePath;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.resultImagePath;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationMultipleStylesSlotModel(effect=");
        sb.append(this.effect);
        sb.append(", customizedKeywords=");
        sb.append(this.customizedKeywords);
        sb.append(", effectCachePath=");
        sb.append(this.effectCachePath);
        sb.append(", resultImagePath=");
        sb.append(this.resultImagePath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.effect, i);
        dest.writeStringList(this.customizedKeywords);
        dest.writeString(this.effectCachePath);
        dest.writeString(this.resultImagePath);
    }

    public final List<String> getCustomizedKeywords() {
        return this.customizedKeywords;
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final String getEffectCachePath() {
        return this.effectCachePath;
    }

    public final String getResultImagePath() {
        return this.resultImagePath;
    }

    public AICreationMultipleStylesSlotModel() {
        this(null, null, null, null);
    }

    public final void setCustomizedKeywords(List<String> list) {
        this.customizedKeywords = list;
    }

    public final void setEffect(Effect effect) {
        this.effect = effect;
    }

    public final void setEffectCachePath(String str) {
        this.effectCachePath = str;
    }

    public final void setResultImagePath(String str) {
        this.resultImagePath = str;
    }

    public AICreationMultipleStylesSlotModel(Effect effect, List<String> list, String str, String str2) {
        this.effect = effect;
        this.customizedKeywords = list;
        this.effectCachePath = str;
        this.resultImagePath = str2;
    }
}
