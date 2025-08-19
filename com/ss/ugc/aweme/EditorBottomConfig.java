package com.ss.ugc.aweme;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.EditorBottomConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class EditorBottomConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditorBottomConfig> CREATOR = new Parcelable.Creator<EditorBottomConfig>() { // from class: X.0L4I
        @Override // android.os.Parcelable.Creator
        public final EditorBottomConfig[] newArray(int i) {
            return new EditorBottomConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditorBottomConfig createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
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
            return new EditorBottomConfig(boolValueOf);
        }
    };

    @SerializedName("disable_quick_publish")
    public Boolean disableQuickPublish;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.disableQuickPublish;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final Boolean getDisableQuickPublish() {
        return this.disableQuickPublish;
    }

    public EditorBottomConfig() {
        this(null);
    }

    public final void setDisableQuickPublish(Boolean bool) {
        this.disableQuickPublish = bool;
    }

    public EditorBottomConfig(Boolean bool) {
        this.disableQuickPublish = bool;
    }
}
