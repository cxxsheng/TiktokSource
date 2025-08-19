package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.VideoTransNoteModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class VideoTransNoteModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<VideoTransNoteModel> CREATOR = new Parcelable.Creator<VideoTransNoteModel>() { // from class: X.0TA4
        @Override // android.os.Parcelable.Creator
        public final VideoTransNoteModel[] newArray(int i) {
            return new VideoTransNoteModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoTransNoteModel createFromParcel(Parcel parcel) {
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
            return new VideoTransNoteModel(boolValueOf);
        }
    };

    @SerializedName("publish_video_trans_note")
    public Boolean publishVideoTransNote;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.publishVideoTransNote;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final Boolean getPublishVideoTransNote() {
        return this.publishVideoTransNote;
    }

    public VideoTransNoteModel() {
        this(null);
    }

    public final void setPublishVideoTransNote(Boolean bool) {
        this.publishVideoTransNote = bool;
    }

    public VideoTransNoteModel(Boolean bool) {
        this.publishVideoTransNote = bool;
    }
}
