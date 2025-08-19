package com.ss.ugc.aweme.importmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.importmodel.Import;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class Import implements Parcelable, Serializable {
    public static final Parcelable.Creator<Import> CREATOR = new Parcelable.Creator<Import>() { // from class: X.0Fl3
        @Override // android.os.Parcelable.Creator
        public final Import[] newArray(int i) {
            return new Import[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Import createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            boolean z = false;
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(Import.class.getClassLoader()));
            }
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new Import(arrayList, boolValueOf);
        }
    };

    @SerializedName("contents")
    public List<ImportModel> contents;

    @SerializedName("enable_music_sync")
    public Boolean enableMusicSync;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<ImportModel> list = this.contents;
        dest.writeInt(list.size());
        Iterator<ImportModel> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        Boolean bool = this.enableMusicSync;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final List<ImportModel> getContents() {
        return this.contents;
    }

    public final Boolean getEnableMusicSync() {
        return this.enableMusicSync;
    }

    public Import() {
        this(new ArrayList(), null);
    }

    public final void setEnableMusicSync(Boolean bool) {
        this.enableMusicSync = bool;
    }

    public final void setContents(List<ImportModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.contents = list;
    }

    public Import(List<ImportModel> contents, Boolean bool) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        this.contents = contents;
        this.enableMusicSync = bool;
    }
}
