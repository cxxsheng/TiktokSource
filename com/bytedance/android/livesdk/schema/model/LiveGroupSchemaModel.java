package com.bytedance.android.livesdk.schema.model;

import X.C1470710oGY;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdk.schema.model.LiveGroupSchemaModel;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveGroupSchemaModel extends BaseSchemaModel implements Parcelable {

    @SerializedName("group_Id")
    public final String group_Id;

    @SerializedName("method")
    public final String method;
    public static final C1470710oGY Companion = new Object() { // from class: X.0oGY
    };
    public static final Parcelable.Creator<LiveGroupSchemaModel> CREATOR = new Parcelable.Creator<LiveGroupSchemaModel>() { // from class: X.0oGV
        @Override // android.os.Parcelable.Creator
        public final LiveGroupSchemaModel[] newArray(int i) {
            return new LiveGroupSchemaModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LiveGroupSchemaModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LiveGroupSchemaModel(parcel.readString(), parcel.readString());
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_group";
    }

    public final String getGroup_Id() {
        return this.group_Id;
    }

    public final String getMethod() {
        return this.method;
    }

    public LiveGroupSchemaModel(String str, String str2) {
        this.group_Id = str;
        this.method = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.group_Id);
        out.writeString(this.method);
    }
}
