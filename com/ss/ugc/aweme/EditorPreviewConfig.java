package com.ss.ugc.aweme;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.EditorPreviewConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class EditorPreviewConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditorPreviewConfig> CREATOR = new Parcelable.Creator<EditorPreviewConfig>() { // from class: X.0eaR
        @Override // android.os.Parcelable.Creator
        public final EditorPreviewConfig[] newArray(int i) {
            return new EditorPreviewConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditorPreviewConfig createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = true;
            Boolean boolValueOf2 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            return new EditorPreviewConfig(boolValueOf, boolValueOf2);
        }
    };

    @SerializedName("auto_display")
    public Boolean autoDisplay;

    @SerializedName("disable_add_button")
    public Boolean disableAddButton;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.autoDisplay;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.disableAddButton;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getAutoDisplay() {
        return this.autoDisplay;
    }

    public final Boolean getDisableAddButton() {
        return this.disableAddButton;
    }

    public EditorPreviewConfig() {
        this(null, null);
    }

    public final void setAutoDisplay(Boolean bool) {
        this.autoDisplay = bool;
    }

    public final void setDisableAddButton(Boolean bool) {
        this.disableAddButton = bool;
    }

    public EditorPreviewConfig(Boolean bool, Boolean bool2) {
        this.autoDisplay = bool;
        this.disableAddButton = bool2;
    }
}
