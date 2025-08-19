package com.ss.android.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.PlDataBean;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PlDataBean implements Parcelable, Serializable {
    public static final Parcelable.Creator<PlDataBean> CREATOR = new Parcelable.Creator<PlDataBean>() { // from class: X.0zxu
        @Override // android.os.Parcelable.Creator
        public final PlDataBean[] newArray(int i) {
            return new PlDataBean[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PlDataBean createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            return new PlDataBean(arrayListCreateStringArrayList, string, string2, z, z2, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }
    };

    @SerializedName("albumFilter")
    public int albumFilter;

    @SerializedName("alg")
    public ArrayList<String> alg;

    @SerializedName("defaultHeight")
    public int defaultHeight;

    @SerializedName("defaultWidth")
    public int defaultWidth;

    @SerializedName("face_count_max")
    public int faceCountMax;

    @SerializedName("face_count_min")
    public int faceCountMin;

    @SerializedName("guide")
    public boolean guide;

    @SerializedName("imgK")
    public String imgK;

    @SerializedName("loading")
    public boolean loading;

    @SerializedName("max_count")
    public int maxCount;

    @SerializedName("min_count")
    public int minCount;

    @SerializedName("minFilterHeight")
    public int minFilterHeight;

    @SerializedName("minFilterWidth")
    public int minFilterWidth;

    @SerializedName("relation")
    public String relation;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.alg);
        dest.writeString(this.relation);
        dest.writeString(this.imgK);
        dest.writeInt(this.loading ? 1 : 0);
        dest.writeInt(this.guide ? 1 : 0);
        dest.writeInt(this.albumFilter);
        dest.writeInt(this.faceCountMin);
        dest.writeInt(this.faceCountMax);
        dest.writeInt(this.minCount);
        dest.writeInt(this.maxCount);
        dest.writeInt(this.defaultHeight);
        dest.writeInt(this.defaultWidth);
        dest.writeInt(this.minFilterHeight);
        dest.writeInt(this.minFilterWidth);
    }

    public final int getAlbumFilter() {
        return this.albumFilter;
    }

    public final ArrayList<String> getAlg() {
        return this.alg;
    }

    public final int getDefaultHeight() {
        return this.defaultHeight;
    }

    public final int getDefaultWidth() {
        return this.defaultWidth;
    }

    public final int getFaceCountMax() {
        return this.faceCountMax;
    }

    public final int getFaceCountMin() {
        return this.faceCountMin;
    }

    public final boolean getGuide() {
        return this.guide;
    }

    public final String getImgK() {
        return this.imgK;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    public final int getMinCount() {
        return this.minCount;
    }

    public final int getMinFilterHeight() {
        return this.minFilterHeight;
    }

    public final int getMinFilterWidth() {
        return this.minFilterWidth;
    }

    public final String getRelation() {
        return this.relation;
    }

    public PlDataBean() {
        this(new ArrayList(), null, null, true, true, 0, 2, 5, -1, -1, -1, -1, 0, 0);
    }

    public final void setAlbumFilter(int i) {
        this.albumFilter = i;
    }

    public final void setDefaultHeight(int i) {
        this.defaultHeight = i;
    }

    public final void setDefaultWidth(int i) {
        this.defaultWidth = i;
    }

    public final void setFaceCountMax(int i) {
        this.faceCountMax = i;
    }

    public final void setFaceCountMin(int i) {
        this.faceCountMin = i;
    }

    public final void setGuide(boolean z) {
        this.guide = z;
    }

    public final void setImgK(String str) {
        this.imgK = str;
    }

    public final void setLoading(boolean z) {
        this.loading = z;
    }

    public final void setMaxCount(int i) {
        this.maxCount = i;
    }

    public final void setMinCount(int i) {
        this.minCount = i;
    }

    public final void setMinFilterHeight(int i) {
        this.minFilterHeight = i;
    }

    public final void setMinFilterWidth(int i) {
        this.minFilterWidth = i;
    }

    public final void setRelation(String str) {
        this.relation = str;
    }

    public final void setAlg(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.alg = arrayList;
    }

    public PlDataBean(ArrayList<String> alg, String str, String str2, boolean z, boolean z2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        Intrinsics.checkNotNullParameter(alg, "alg");
        this.alg = alg;
        this.relation = str;
        this.imgK = str2;
        this.loading = z;
        this.guide = z2;
        this.albumFilter = i;
        this.faceCountMin = i2;
        this.faceCountMax = i3;
        this.minCount = i4;
        this.maxCount = i5;
        this.defaultHeight = i6;
        this.defaultWidth = i7;
        this.minFilterHeight = i8;
        this.minFilterWidth = i9;
    }
}
