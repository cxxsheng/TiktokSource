package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.ComposerFeature;
import com.ss.ugc.aweme.creation.EditorFeature;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ComposerFeature implements Parcelable, Serializable {
    public static final Parcelable.Creator<ComposerFeature> CREATOR = new Parcelable.Creator<ComposerFeature>() { // from class: X.0L8L
        @Override // android.os.Parcelable.Creator
        public final ComposerFeature[] newArray(int i) {
            return new ComposerFeature[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ComposerFeature createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ComposerFeature((EditorFeature) parcel.readParcelable(ComposerFeature.class.getClassLoader()));
        }
    };

    @SerializedName("editor_feature")
    public EditorFeature editorFeature;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.editorFeature, i);
    }

    public final EditorFeature getEditorFeature() {
        return this.editorFeature;
    }

    public ComposerFeature() {
        this(null);
    }

    public final void setEditorFeature(EditorFeature editorFeature) {
        this.editorFeature = editorFeature;
    }

    public ComposerFeature(EditorFeature editorFeature) {
        this.editorFeature = editorFeature;
    }
}
