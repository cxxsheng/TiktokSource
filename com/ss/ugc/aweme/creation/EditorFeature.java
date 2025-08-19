package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.EditorFeature;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class EditorFeature implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditorFeature> CREATOR = new Parcelable.Creator<EditorFeature>() { // from class: X.0L8M
        @Override // android.os.Parcelable.Creator
        public final EditorFeature[] newArray(int i) {
            return new EditorFeature[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditorFeature createFromParcel(Parcel parcel) {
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
            return new EditorFeature(boolValueOf);
        }
    };

    @SerializedName("auto_display_editor_preview")
    public Boolean autoDisplayEditorPreview;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.autoDisplayEditorPreview;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final Boolean getAutoDisplayEditorPreview() {
        return this.autoDisplayEditorPreview;
    }

    public EditorFeature() {
        this(null);
    }

    public final void setAutoDisplayEditorPreview(Boolean bool) {
        this.autoDisplayEditorPreview = bool;
    }

    public EditorFeature(Boolean bool) {
        this.autoDisplayEditorPreview = bool;
    }
}
