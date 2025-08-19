package com.ss.android.ugc.aweme.tools;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.ToolsUrlModel;
import java.util.List;

/* loaded from: classes24.dex */
public class ToolsUrlModel implements Parcelable {
    public static final Parcelable.Creator<ToolsUrlModel> CREATOR = new Parcelable.Creator<ToolsUrlModel>() { // from class: X.0lcA
        @Override // android.os.Parcelable.Creator
        public final ToolsUrlModel[] newArray(int i) {
            return new ToolsUrlModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ToolsUrlModel createFromParcel(Parcel parcel) {
            return new ToolsUrlModel(parcel);
        }
    };

    @SerializedName("uri")
    public String a;

    @SerializedName("url_list")
    public List<String> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public ToolsUrlModel() {
    }

    public final String LIZ() {
        return this.a;
    }

    public final List<String> LIZIZ() {
        return this.b;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolsUrlModel{uri='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", urlList=");
        sb.append(this.b);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZJ(String str) {
        this.a = str;
    }

    public final void LIZLLL(List<String> list) {
        this.b = list;
    }

    public ToolsUrlModel(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.createStringArrayList();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ToolsUrlModel toolsUrlModel = (ToolsUrlModel) obj;
        if (!this.a.equals(toolsUrlModel.a)) {
            return false;
        }
        return this.b.equals(toolsUrlModel.b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeStringList(this.b);
    }
}
