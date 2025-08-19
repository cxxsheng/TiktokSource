package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.InitialScene;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class CommonData implements Parcelable, Serializable {
    public static final Parcelable.Creator<CommonData> CREATOR = new Parcelable.Creator<CommonData>() { // from class: X.0K4O
        @Override // android.os.Parcelable.Creator
        public final CommonData[] newArray(int i) {
            return new CommonData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CommonData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CommonData(InitialScene.valueOf(parcel.readString()), parcel.readInt());
        }
    };

    @SerializedName("initial_scene")
    public InitialScene initialScene;

    @SerializedName("type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.initialScene.name());
        dest.writeInt(this.type);
    }

    public final InitialScene getInitialScene() {
        return this.initialScene;
    }

    public final int getType() {
        return this.type;
    }

    public CommonData() {
        this(InitialScene.INITIALSCENE_INVALID, 0);
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setInitialScene(InitialScene initialScene) {
        Intrinsics.checkNotNullParameter(initialScene, "<set-?>");
        this.initialScene = initialScene;
    }

    public CommonData(InitialScene initialScene, int i) {
        Intrinsics.checkNotNullParameter(initialScene, "initialScene");
        this.initialScene = initialScene;
        this.type = i;
    }
}
