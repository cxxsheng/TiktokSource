package com.ss.android.ugc.aweme.ml.video.panel.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.ml.video.panel.model.AlbumQModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AlbumQModel implements Parcelable, QModel {
    public static final Parcelable.Creator<AlbumQModel> CREATOR = new Parcelable.Creator<AlbumQModel>() { // from class: X.0XI9
        @Override // android.os.Parcelable.Creator
        public final AlbumQModel[] newArray(int i) {
            return new AlbumQModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AlbumQModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new AlbumQModel(i, string, string2, z);
        }
    };
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeInt(this.c);
        dest.writeInt(this.d ? 1 : 0);
    }

    public AlbumQModel(int i, String enterAid, String albumId, boolean z) {
        Intrinsics.checkNotNullParameter(enterAid, "enterAid");
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        this.a = enterAid;
        this.b = albumId;
        this.c = i;
        this.d = z;
    }
}
