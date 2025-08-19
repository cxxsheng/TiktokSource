package com.ss.ugc.android.editor.components.album.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.android.editor.base.data.Media;
import com.ss.ugc.android.editor.components.album.data.Folder;
import java.util.ArrayList;

/* loaded from: classes22.dex */
public class Folder implements Parcelable {
    public static final Parcelable.Creator<Folder> CREATOR = new Parcelable.Creator<Folder>() { // from class: X.0kPD
        @Override // android.os.Parcelable.Creator
        public final Folder[] newArray(int i) {
            return new Folder[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Folder createFromParcel(Parcel parcel) {
            return new Folder(parcel);
        }
    };
    public int count;
    public ArrayList<Media> medias;
    public String name;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ArrayList<Media> getMedias() {
        return this.medias;
    }

    public void addMedias(Media media) {
        this.medias.add(media);
    }

    public Folder(String str) {
        this.medias = new ArrayList<>();
        this.name = str;
    }

    public Folder(Parcel parcel) {
        this.medias = new ArrayList<>();
        this.name = parcel.readString();
        this.count = parcel.readInt();
        this.medias = parcel.createTypedArrayList(Media.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeInt(this.count);
        parcel.writeTypedList(this.medias);
    }
}
