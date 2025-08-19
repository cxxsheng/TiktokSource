package com.ss.ugc.aweme.importmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.importmodel.ImportModel;
import com.ss.ugc.aweme.importmodel.ImportType;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ImportModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<ImportModel> CREATOR = new Parcelable.Creator<ImportModel>() { // from class: X.0L7I
        @Override // android.os.Parcelable.Creator
        public final ImportModel[] newArray(int i) {
            return new ImportModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImportModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImportModel(ImportType.valueOf(parcel.readString()), parcel.readString());
        }
    };

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    @SerializedName("type")
    public ImportType type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type.name());
        dest.writeString(this.path);
    }

    public final String getPath() {
        return this.path;
    }

    public final ImportType getType() {
        return this.type;
    }

    public ImportModel() {
        this(ImportType.TYPE_VIDEO, "");
    }

    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    public final void setType(ImportType importType) {
        Intrinsics.checkNotNullParameter(importType, "<set-?>");
        this.type = importType;
    }

    public ImportModel(ImportType type, String path) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(path, "path");
        this.type = type;
        this.path = path;
    }
}
