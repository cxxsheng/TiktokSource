package com.ss.ugc.aweme.effect;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.effect.EditorAIGCEffect;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class EditorAIGCEffect implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditorAIGCEffect> CREATOR = new Parcelable.Creator<EditorAIGCEffect>() { // from class: X.0KKZ
        @Override // android.os.Parcelable.Creator
        public final EditorAIGCEffect[] newArray(int i) {
            return new EditorAIGCEffect[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditorAIGCEffect createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EditorAIGCEffect(parcel.readString());
        }
    };

    @SerializedName("effect_id")
    public String effectId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.effectId);
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public EditorAIGCEffect() {
        this("");
    }

    public final void setEffectId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectId = str;
    }

    public EditorAIGCEffect(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        this.effectId = effectId;
    }
}
