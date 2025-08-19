package com.ss.android.ugc.aweme.changemusic;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EditOriginalAudioStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<EditOriginalAudioStruct> CREATOR = new Parcelable.Creator<EditOriginalAudioStruct>() { // from class: X.0Kib
        @Override // android.os.Parcelable.Creator
        public final EditOriginalAudioStruct[] newArray(int i) {
            return new EditOriginalAudioStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditOriginalAudioStruct createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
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
            return new EditOriginalAudioStruct(string, string2, boolValueOf);
        }
    };

    @SerializedName("is_update_slides_vid")
    public final Boolean isUpdateSlidesVid;

    @SerializedName("vid")
    public final String vid;

    @SerializedName("volume")
    public final String volume;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.vid);
        dest.writeString(this.volume);
        Boolean bool = this.isUpdateSlidesVid;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final String getVid() {
        return this.vid;
    }

    public final String getVolume() {
        return this.volume;
    }

    public final Boolean isUpdateSlidesVid() {
        return this.isUpdateSlidesVid;
    }

    public EditOriginalAudioStruct() {
        this("", "", Boolean.FALSE);
    }

    public EditOriginalAudioStruct(String str, String str2, Boolean bool) {
        this.vid = str;
        this.volume = str2;
        this.isUpdateSlidesVid = bool;
    }
}
