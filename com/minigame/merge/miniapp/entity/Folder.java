package com.minigame.merge.miniapp.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.minigame.merge.miniapp.entity.Folder;
import com.minigame.merge.miniapphost.entity.MediaEntity;
import java.util.ArrayList;

/* loaded from: classes30.dex */
public class Folder implements Parcelable {
    public static final Parcelable.Creator<Folder> CREATOR = new Parcelable.Creator<Folder>() { // from class: X.0wMm
        @Override // android.os.Parcelable.Creator
        public final Folder[] newArray(int i) {
            return new Folder[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Folder createFromParcel(Parcel parcel) {
            return new Folder(parcel);
        }
    };
    public final String a;
    public final int b;
    public final ArrayList<MediaEntity> c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void LIZ(MediaEntity mediaEntity) {
        this.c.add(mediaEntity);
    }

    public Folder(String str) {
        this.c = new ArrayList<>();
        this.a = str;
    }

    public Folder(Parcel parcel) {
        this.c = new ArrayList<>();
        this.a = parcel.readString();
        this.b = parcel.readInt();
        this.c = parcel.createTypedArrayList(MediaEntity.CREATOR);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeTypedList(this.c);
    }
}
