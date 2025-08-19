package com.ss.ugc.aweme.images;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.images.ImageAlbum;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ImageAlbum implements Parcelable, Serializable {
    public static final Parcelable.Creator<ImageAlbum> CREATOR = new Parcelable.Creator<ImageAlbum>() { // from class: X.0Fg1
        @Override // android.os.Parcelable.Creator
        public final ImageAlbum[] newArray(int i) {
            return new ImageAlbum[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImageAlbum createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            boolean z2 = false;
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(ImageAlbum.class.getClassLoader()));
            }
            Boolean boolValueOf2 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z2 = true;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            return new ImageAlbum(arrayList, boolValueOf, numValueOf, boolValueOf2);
        }
    };

    @SerializedName("auto_play")
    public Boolean autoPlay;

    @SerializedName("contents")
    public List<Image> contents;

    @SerializedName("current_index")
    public Integer currentIndex;

    @SerializedName("should_force_recode_image")
    public Boolean shouldForceRecodeImage;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<Image> list = this.contents;
        dest.writeInt(list.size());
        Iterator<Image> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        Boolean bool = this.autoPlay;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num = this.currentIndex;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool2 = this.shouldForceRecodeImage;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final List<Image> getContents() {
        return this.contents;
    }

    public final Integer getCurrentIndex() {
        return this.currentIndex;
    }

    public final Boolean getShouldForceRecodeImage() {
        return this.shouldForceRecodeImage;
    }

    public ImageAlbum() {
        this(new ArrayList(), null, null, null);
    }

    public final void setAutoPlay(Boolean bool) {
        this.autoPlay = bool;
    }

    public final void setCurrentIndex(Integer num) {
        this.currentIndex = num;
    }

    public final void setShouldForceRecodeImage(Boolean bool) {
        this.shouldForceRecodeImage = bool;
    }

    public final void setContents(List<Image> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.contents = list;
    }

    public ImageAlbum(List<Image> contents, Boolean bool, Integer num, Boolean bool2) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        this.contents = contents;
        this.autoPlay = bool;
        this.currentIndex = num;
        this.shouldForceRecodeImage = bool2;
    }
}
