package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcUgcFusionPreloadPostFirstProcessEffect;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcUgcFusionPreloadPostFirstProcessEffect implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcUgcFusionPreloadPostFirstProcessEffect> CREATOR = new Parcelable.Creator<AigcUgcFusionPreloadPostFirstProcessEffect>() { // from class: X.0GJJ
        @Override // android.os.Parcelable.Creator
        public final AigcUgcFusionPreloadPostFirstProcessEffect[] newArray(int i) {
            return new AigcUgcFusionPreloadPostFirstProcessEffect[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcUgcFusionPreloadPostFirstProcessEffect createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AigcUgcFusionPreloadPostFirstProcessEffect(parcel.readString(), parcel.readString(), (Effect) parcel.readParcelable(AigcUgcFusionPreloadPostFirstProcessEffect.class.getClassLoader()));
        }
    };

    @SerializedName("effect_data")
    public final Effect effectModel;

    @SerializedName("template_str")
    public final String templateStr;

    @SerializedName("type")
    public final String type;

    public final AigcUgcFusionPreloadPostFirstProcessEffect copy(String str, String str2, Effect effect) {
        return new AigcUgcFusionPreloadPostFirstProcessEffect(str, str2, effect);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcUgcFusionPreloadPostFirstProcessEffect)) {
            return false;
        }
        AigcUgcFusionPreloadPostFirstProcessEffect aigcUgcFusionPreloadPostFirstProcessEffect = (AigcUgcFusionPreloadPostFirstProcessEffect) obj;
        return Intrinsics.areEqual(this.type, aigcUgcFusionPreloadPostFirstProcessEffect.type) && Intrinsics.areEqual(this.templateStr, aigcUgcFusionPreloadPostFirstProcessEffect.templateStr) && Intrinsics.areEqual(this.effectModel, aigcUgcFusionPreloadPostFirstProcessEffect.effectModel);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.templateStr;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Effect effect = this.effectModel;
        return iHashCode2 + (effect != null ? effect.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcUgcFusionPreloadPostFirstProcessEffect(type=");
        sb.append(this.type);
        sb.append(", templateStr=");
        sb.append(this.templateStr);
        sb.append(", effectModel=");
        sb.append(this.effectModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type);
        dest.writeString(this.templateStr);
        dest.writeParcelable(this.effectModel, i);
    }

    public final Effect getEffectModel() {
        return this.effectModel;
    }

    public final String getTemplateStr() {
        return this.templateStr;
    }

    public final String getType() {
        return this.type;
    }

    public AigcUgcFusionPreloadPostFirstProcessEffect() {
        this(null, null, null);
    }

    public AigcUgcFusionPreloadPostFirstProcessEffect(String str, String str2, Effect effect) {
        this.type = str;
        this.templateStr = str2;
        this.effectModel = effect;
    }
}
