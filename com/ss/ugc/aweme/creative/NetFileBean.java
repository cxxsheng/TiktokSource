package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.NetFileBean;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class NetFileBean implements Parcelable, Serializable {
    public static final Parcelable.Creator<NetFileBean> CREATOR = new Parcelable.Creator<NetFileBean>() { // from class: X.0TWl
        @Override // android.os.Parcelable.Creator
        public final NetFileBean[] newArray(int i) {
            return new NetFileBean[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NetFileBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NetFileBean(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("algorithm")
    public String algorithm;

    @SerializedName("json_params")
    public String jsonParams;

    @SerializedName("server_material_path")
    public String serverMaterialPath;

    @SerializedName("source_material_path")
    public String sourceMaterialPath;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.sourceMaterialPath);
        dest.writeString(this.algorithm);
        dest.writeString(this.serverMaterialPath);
        dest.writeString(this.jsonParams);
    }

    public final String getAlgorithm() {
        return this.algorithm;
    }

    public final String getJsonParams() {
        return this.jsonParams;
    }

    public final String getServerMaterialPath() {
        return this.serverMaterialPath;
    }

    public final String getSourceMaterialPath() {
        return this.sourceMaterialPath;
    }

    public NetFileBean() {
        this(null, null, null, null);
    }

    public final void setAlgorithm(String str) {
        this.algorithm = str;
    }

    public final void setJsonParams(String str) {
        this.jsonParams = str;
    }

    public final void setServerMaterialPath(String str) {
        this.serverMaterialPath = str;
    }

    public final void setSourceMaterialPath(String str) {
        this.sourceMaterialPath = str;
    }

    public NetFileBean(String str, String str2, String str3, String str4) {
        this.sourceMaterialPath = str;
        this.algorithm = str2;
        this.serverMaterialPath = str3;
        this.jsonParams = str4;
    }
}
