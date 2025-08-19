package com.ss.android.ugc.aweme.shortvideo.changeface;

import X.C400230Ffu;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.changeface.ZaoFaceParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ZaoFaceParams implements Serializable, Parcelable {
    public static final C400230Ffu CREATOR = new Parcelable.Creator<ZaoFaceParams>() { // from class: X.0Ffu
        @Override // android.os.Parcelable.Creator
        public final ZaoFaceParams[] newArray(int i) {
            return new ZaoFaceParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ZaoFaceParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ZaoFaceParams(parcel);
        }
    };

    @SerializedName("footage_id")
    public String footageId;

    @SerializedName("footage_name")
    public String footageName;

    @SerializedName("music_id")
    public String musicId;

    @SerializedName("zaorole_cnt")
    public int zaoRoleCnt;

    @SerializedName("zaorole_id")
    public String zaoRoleId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ZaoFaceParams() {
    }

    public final String getFootageId() {
        return this.footageId;
    }

    public final String getFootageName() {
        return this.footageName;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final int getZaoRoleCnt() {
        return this.zaoRoleCnt;
    }

    public final String getZaoRoleId() {
        return this.zaoRoleId;
    }

    public final void setFootageId(String str) {
        this.footageId = str;
    }

    public final void setFootageName(String str) {
        this.footageName = str;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setZaoRoleCnt(int i) {
        this.zaoRoleCnt = i;
    }

    public final void setZaoRoleId(String str) {
        this.zaoRoleId = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ZaoFaceParams(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.footageId = parcel.readString();
        this.footageName = parcel.readString();
        this.zaoRoleCnt = parcel.readInt();
        this.zaoRoleId = parcel.readString();
        this.musicId = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.footageId);
        parcel.writeString(this.footageName);
        parcel.writeInt(this.zaoRoleCnt);
        parcel.writeString(this.zaoRoleId);
        parcel.writeString(this.musicId);
    }
}
