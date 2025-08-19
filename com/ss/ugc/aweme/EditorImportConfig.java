package com.ss.ugc.aweme;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.EditorImportConfig;
import com.ss.ugc.aweme.EditorImportConfigType;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class EditorImportConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditorImportConfig> CREATOR = new Parcelable.Creator<EditorImportConfig>() { // from class: X.0eXj
        @Override // android.os.Parcelable.Creator
        public final EditorImportConfig[] newArray(int i) {
            return new EditorImportConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditorImportConfig createFromParcel(Parcel parcel) {
            EditorImportConfigType editorImportConfigTypeValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                editorImportConfigTypeValueOf = null;
            } else {
                editorImportConfigTypeValueOf = EditorImportConfigType.valueOf(parcel.readString());
            }
            return new EditorImportConfig(editorImportConfigTypeValueOf);
        }
    };

    @SerializedName("type")
    public EditorImportConfigType type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        EditorImportConfigType editorImportConfigType = this.type;
        if (editorImportConfigType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(editorImportConfigType.name());
        }
    }

    public final EditorImportConfigType getType() {
        return this.type;
    }

    public EditorImportConfig() {
        this(null);
    }

    public final void setType(EditorImportConfigType editorImportConfigType) {
        this.type = editorImportConfigType;
    }

    public EditorImportConfig(EditorImportConfigType editorImportConfigType) {
        this.type = editorImportConfigType;
    }
}
