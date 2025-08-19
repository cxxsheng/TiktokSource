package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.TextModeModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class TextModeModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<TextModeModel> CREATOR = new Parcelable.Creator<TextModeModel>() { // from class: X.0TPF
        @Override // android.os.Parcelable.Creator
        public final TextModeModel[] newArray(int i) {
            return new TextModeModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextModeModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new TextModeModel(z);
        }
    };

    @SerializedName("is_text_mode")
    public boolean isTextMode;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isTextMode ? 1 : 0);
    }

    public final boolean isTextMode() {
        return this.isTextMode;
    }

    public TextModeModel() {
        this(false);
    }

    public final void setTextMode(boolean z) {
        this.isTextMode = z;
    }

    public TextModeModel(boolean z) {
        this.isTextMode = z;
    }
}
