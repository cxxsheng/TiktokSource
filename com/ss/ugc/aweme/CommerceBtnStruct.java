package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class CommerceBtnStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommerceBtnStruct> CREATOR = new C445510HSg(CommerceBtnStruct.class);
    public static final long serialVersionUID = 0;

    @SerializedName("animation_delay")
    public long animationDelay;

    @SerializedName("final_areas")
    public List<AreaElement> finalAreas;

    @SerializedName("height")
    public int height;

    @SerializedName("init_areas")
    public List<AreaElement> initAreas;

    @SerializedName("schema")
    public String schema;

    @SerializedName("width")
    public int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.schema);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeLong(this.animationDelay);
        parcel.writeTypedList(this.initAreas);
        parcel.writeTypedList(this.finalAreas);
    }

    public static class AreaElement implements Serializable, Parcelable {
        public static final Parcelable.Creator<AreaElement> CREATOR = new C445510HSg(AreaElement.class);
        public static String POSITION_LEFT = "left";
        public static String POSITION_MIDDLE = "middle";
        public static String POSITION_RIGHT = "right";

        @SerializedName("cover_img")
        public ECUrlModel coverImage;

        @SerializedName("icon_img")
        public ECUrlModel iconImage;

        @SerializedName("key")
        public String key;

        @SerializedName("padding_left")
        public int paddingLeft;

        @SerializedName("padding_right")
        public int paddingRight;

        @SerializedName("position")
        public String position;

        @SerializedName("text")
        public String text;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.key);
            parcel.writeString(this.position);
            parcel.writeInt(this.paddingLeft);
            parcel.writeInt(this.paddingRight);
            parcel.writeParcelable(this.iconImage, i);
            parcel.writeParcelable(this.coverImage, i);
            parcel.writeString(this.text);
        }

        public AreaElement() {
        }

        public AreaElement(Parcel parcel) {
            this.key = parcel.readString();
            this.position = parcel.readString();
            this.paddingLeft = parcel.readInt();
            this.paddingRight = parcel.readInt();
            this.iconImage = (ECUrlModel) parcel.readParcelable(ECUrlModel.class.getClassLoader());
            this.coverImage = (ECUrlModel) parcel.readParcelable(ECUrlModel.class.getClassLoader());
            this.text = parcel.readString();
        }
    }

    public CommerceBtnStruct() {
    }

    public CommerceBtnStruct(Parcel parcel) {
        this.schema = parcel.readString();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.animationDelay = parcel.readLong();
        Parcelable.Creator<AreaElement> creator = AreaElement.CREATOR;
        this.initAreas = parcel.createTypedArrayList(creator);
        this.finalAreas = parcel.createTypedArrayList(creator);
    }
}
