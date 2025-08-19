package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.creative.InteractionStickerInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class InteractionStickerInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<InteractionStickerInfo> CREATOR = new Parcelable.Creator<InteractionStickerInfo>() { // from class: X.0Fkw
        @Override // android.os.Parcelable.Creator
        public final InteractionStickerInfo[] newArray(int i) {
            return new InteractionStickerInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InteractionStickerInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InteractionStickerInfo(parcel.readInt(), (InteractStickerStruct) parcel.readSerializable());
        }
    };

    @SerializedName("struct")
    public InteractStickerStruct struct;

    @SerializedName("type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.type);
        dest.writeSerializable(this.struct);
    }

    public final InteractStickerStruct getStruct() {
        return this.struct;
    }

    public final int getType() {
        return this.type;
    }

    public InteractionStickerInfo() {
        this(0, null);
    }

    public final void setStruct(InteractStickerStruct interactStickerStruct) {
        this.struct = interactStickerStruct;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public InteractionStickerInfo(int i, InteractStickerStruct interactStickerStruct) {
        this.type = i;
        this.struct = interactStickerStruct;
    }
}
