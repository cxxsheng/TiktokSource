package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorSocialText implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorSocialText> CREATOR = new Creator();

    @SerializedName("enable_social_text_mode")
    public Boolean enableSocialTextMode;

    public static final class Creator implements Parcelable.Creator<FeatureEditorSocialText> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorSocialText createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureEditorSocialText(boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorSocialText[] newArray(int i) {
            return new FeatureEditorSocialText[i];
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
        Boolean bool = this.enableSocialTextMode;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final Boolean getEnableSocialTextMode() {
        return this.enableSocialTextMode;
    }

    public FeatureEditorSocialText() {
        this(null);
    }

    public final void setEnableSocialTextMode(Boolean bool) {
        this.enableSocialTextMode = bool;
    }

    public FeatureEditorSocialText(Boolean bool) {
        this.enableSocialTextMode = bool;
    }
}
