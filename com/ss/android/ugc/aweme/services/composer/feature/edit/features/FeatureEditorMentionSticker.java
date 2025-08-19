package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorMentionSticker implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorMentionSticker> CREATOR = new Creator();

    @SerializedName("enable")
    public Boolean enable;

    public static final class Creator implements Parcelable.Creator<FeatureEditorMentionSticker> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorMentionSticker createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureEditorMentionSticker(boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorMentionSticker[] newArray(int i) {
            return new FeatureEditorMentionSticker[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.enable;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public FeatureEditorMentionSticker() {
        this(null);
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public FeatureEditorMentionSticker(Boolean bool) {
        this.enable = bool;
    }
}
