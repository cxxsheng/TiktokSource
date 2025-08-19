package com.minigame.merge.miniapp.game.more.common.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.minigame.merge.miniapp.game.more.common.entity.MGMetaInfoDataEntity;

/* loaded from: classes4.dex */
public class MGMetaInfoDataEntity implements Parcelable {
    public static final Parcelable.Creator<MGMetaInfoDataEntity> CREATOR = new Parcelable.Creator<MGMetaInfoDataEntity>() { // from class: X.0Iz7
        @Override // android.os.Parcelable.Creator
        public final MGMetaInfoDataEntity[] newArray(int i) {
            return new MGMetaInfoDataEntity[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MGMetaInfoDataEntity createFromParcel(Parcel parcel) {
            return new MGMetaInfoDataEntity(parcel);
        }
    };
    public String a;
    public String b;
    public String c;
    public boolean d;
    public boolean e;
    public boolean f;
    public String g;
    public String h;
    public String i;
    public String j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public MGMetaInfoDataEntity() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.g = SchemaInfo.VersionType.current.name();
        this.h = "";
        this.i = "";
        this.j = "";
    }

    public MGMetaInfoDataEntity(Parcel parcel) {
        boolean z;
        boolean z2;
        this.a = "";
        this.b = "";
        this.c = "";
        this.g = SchemaInfo.VersionType.current.name();
        this.h = "";
        this.i = "";
        this.j = "";
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.e = z2;
        this.f = parcel.readByte() != 0;
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
    }
}
