package com.ss.android.ugc.aweme.services.external;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanResultCrop implements Parcelable, Serializable {
    public static final Parcelable.Creator<ScanResultCrop> CREATOR = new Creator();

    @SerializedName("box")
    public ScanBox box;

    @SerializedName("center")
    public ScanCenter center;

    @SerializedName("crop_index")
    public int cropIndex;

    @SerializedName("id")
    public String id;

    @SerializedName("label")
    public String label;

    @SerializedName("label_id")
    public String labelId;

    @SerializedName("prob")
    public double prob;

    @SerializedName("species")
    public String species;

    @SerializedName("track_id")
    public final int track_id;

    @SerializedName("wiki_id")
    public String wikiId;

    public static final class Creator implements Parcelable.Creator<ScanResultCrop> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ScanResultCrop createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ScanResultCrop(parcel.readString(), parcel.readInt(), parcel.readInt() == 0 ? null : ScanBox.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? ScanCenter.CREATOR.createFromParcel(parcel) : null, parcel.readDouble(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ScanResultCrop[] newArray(int i) {
            return new ScanResultCrop[i];
        }
    }

    public final ScanResultCrop copy(String str, int i, ScanBox scanBox, ScanCenter scanCenter, double d, String str2, String str3, int i2, String str4, String str5) {
        return new ScanResultCrop(str, i, scanBox, scanCenter, d, str2, str3, i2, str4, str5);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScanResultCrop)) {
            return false;
        }
        ScanResultCrop scanResultCrop = (ScanResultCrop) obj;
        return Intrinsics.areEqual(this.id, scanResultCrop.id) && this.track_id == scanResultCrop.track_id && Intrinsics.areEqual(this.box, scanResultCrop.box) && Intrinsics.areEqual(this.center, scanResultCrop.center) && Double.compare(this.prob, scanResultCrop.prob) == 0 && Intrinsics.areEqual(this.label, scanResultCrop.label) && Intrinsics.areEqual(this.species, scanResultCrop.species) && this.cropIndex == scanResultCrop.cropIndex && Intrinsics.areEqual(this.labelId, scanResultCrop.labelId) && Intrinsics.areEqual(this.wikiId, scanResultCrop.wikiId);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.track_id) * 31;
        ScanBox scanBox = this.box;
        int iHashCode2 = (iHashCode + (scanBox == null ? 0 : scanBox.hashCode())) * 31;
        ScanCenter scanCenter = this.center;
        int iHashCode3 = (iHashCode2 + (scanCenter == null ? 0 : scanCenter.hashCode())) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.prob);
        int i = (iHashCode3 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        String str2 = this.label;
        int iHashCode4 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.species;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.cropIndex) * 31;
        String str4 = this.labelId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.wikiId;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanResultCrop(id=");
        sb.append(this.id);
        sb.append(", track_id=");
        sb.append(this.track_id);
        sb.append(", box=");
        sb.append(this.box);
        sb.append(", center=");
        sb.append(this.center);
        sb.append(", prob=");
        sb.append(this.prob);
        sb.append(", label=");
        sb.append(this.label);
        sb.append(", species=");
        sb.append(this.species);
        sb.append(", cropIndex=");
        sb.append(this.cropIndex);
        sb.append(", labelId=");
        sb.append(this.labelId);
        sb.append(", wikiId=");
        sb.append(this.wikiId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeInt(this.track_id);
        ScanBox scanBox = this.box;
        if (scanBox == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            scanBox.writeToParcel(dest, i);
        }
        ScanCenter scanCenter = this.center;
        if (scanCenter == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            scanCenter.writeToParcel(dest, i);
        }
        dest.writeDouble(this.prob);
        dest.writeString(this.label);
        dest.writeString(this.species);
        dest.writeInt(this.cropIndex);
        dest.writeString(this.labelId);
        dest.writeString(this.wikiId);
    }

    public final ScanBox getBox() {
        return this.box;
    }

    public final ScanCenter getCenter() {
        return this.center;
    }

    public final int getCropIndex() {
        return this.cropIndex;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLabelId() {
        return this.labelId;
    }

    public final double getProb() {
        return this.prob;
    }

    public final String getSpecies() {
        return this.species;
    }

    public final int getTrack_id() {
        return this.track_id;
    }

    public final String getWikiId() {
        return this.wikiId;
    }

    public ScanResultCrop() {
        this("", 0, null, null, 0.0d, "", "", 0, "", "");
    }

    public final void setBox(ScanBox scanBox) {
        this.box = scanBox;
    }

    public final void setCenter(ScanCenter scanCenter) {
        this.center = scanCenter;
    }

    public final void setCropIndex(int i) {
        this.cropIndex = i;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setLabelId(String str) {
        this.labelId = str;
    }

    public final void setProb(double d) {
        this.prob = d;
    }

    public final void setSpecies(String str) {
        this.species = str;
    }

    public final void setWikiId(String str) {
        this.wikiId = str;
    }

    public ScanResultCrop(String str, int i, ScanBox scanBox, ScanCenter scanCenter, double d, String str2, String str3, int i2, String str4, String str5) {
        this.id = str;
        this.track_id = i;
        this.box = scanBox;
        this.center = scanCenter;
        this.prob = d;
        this.label = str2;
        this.species = str3;
        this.cropIndex = i2;
        this.labelId = str4;
        this.wikiId = str5;
    }
}
