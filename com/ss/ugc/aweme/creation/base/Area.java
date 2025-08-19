package com.ss.ugc.aweme.creation.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.base.Area;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Area implements Parcelable, Serializable {
    public static final Parcelable.Creator<Area> CREATOR = new Parcelable.Creator<Area>() { // from class: X.0FtG
        @Override // android.os.Parcelable.Creator
        public final Area[] newArray(int i) {
            return new Area[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Area createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Float fValueOf;
            Float fValueOf2;
            Float fValueOf3;
            Float fValueOf4;
            Integer numValueOf2;
            Float fValueOf5;
            Float fValueOf6;
            Float fValueOf7;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Float fValueOf8 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() == 0) {
                fValueOf2 = null;
            } else {
                fValueOf2 = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() == 0) {
                fValueOf3 = null;
            } else {
                fValueOf3 = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() == 0) {
                fValueOf4 = null;
            } else {
                fValueOf4 = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                fValueOf5 = null;
            } else {
                fValueOf5 = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() == 0) {
                fValueOf6 = null;
            } else {
                fValueOf6 = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() == 0) {
                fValueOf7 = null;
            } else {
                fValueOf7 = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() != 0) {
                fValueOf8 = Float.valueOf(parcel.readFloat());
            }
            return new Area(numValueOf, fValueOf, fValueOf2, fValueOf3, fValueOf4, numValueOf2, fValueOf5, fValueOf6, fValueOf7, fValueOf8, parcel.readString());
        }
    };

    @SerializedName("attr")
    public String attr;

    @SerializedName("center_x")
    public Float centerX;

    @SerializedName("center_y")
    public Float centerY;

    @SerializedName("end_time")
    public Float endTime;

    @SerializedName("height")
    public Float height;

    @SerializedName("index")
    public Integer index;

    @SerializedName("rotation")
    public Float rotation;

    @SerializedName("scale")
    public Float scale;

    @SerializedName("start_time")
    public Float startTime;

    @SerializedName("type")
    public Integer type;

    @SerializedName("width")
    public Float width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.type;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Float f = this.centerX;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        Float f2 = this.centerY;
        if (f2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f2.floatValue());
        }
        Float f3 = this.width;
        if (f3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f3.floatValue());
        }
        Float f4 = this.height;
        if (f4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f4.floatValue());
        }
        Integer num2 = this.index;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Float f5 = this.rotation;
        if (f5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f5.floatValue());
        }
        Float f6 = this.scale;
        if (f6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f6.floatValue());
        }
        Float f7 = this.startTime;
        if (f7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f7.floatValue());
        }
        Float f8 = this.endTime;
        if (f8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f8.floatValue());
        }
        dest.writeString(this.attr);
    }

    public final String getAttr() {
        return this.attr;
    }

    public final Float getCenterX() {
        return this.centerX;
    }

    public final Float getCenterY() {
        return this.centerY;
    }

    public final Float getEndTime() {
        return this.endTime;
    }

    public final Float getHeight() {
        return this.height;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final Float getRotation() {
        return this.rotation;
    }

    public final Float getScale() {
        return this.scale;
    }

    public final Float getStartTime() {
        return this.startTime;
    }

    public final Integer getType() {
        return this.type;
    }

    public final Float getWidth() {
        return this.width;
    }

    public Area() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAttr(String str) {
        this.attr = str;
    }

    public final void setCenterX(Float f) {
        this.centerX = f;
    }

    public final void setCenterY(Float f) {
        this.centerY = f;
    }

    public final void setEndTime(Float f) {
        this.endTime = f;
    }

    public final void setHeight(Float f) {
        this.height = f;
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final void setRotation(Float f) {
        this.rotation = f;
    }

    public final void setScale(Float f) {
        this.scale = f;
    }

    public final void setStartTime(Float f) {
        this.startTime = f;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setWidth(Float f) {
        this.width = f;
    }

    public Area(Integer num, Float f, Float f2, Float f3, Float f4, Integer num2, Float f5, Float f6, Float f7, Float f8, String str) {
        this.type = num;
        this.centerX = f;
        this.centerY = f2;
        this.width = f3;
        this.height = f4;
        this.index = num2;
        this.rotation = f5;
        this.scale = f6;
        this.startTime = f7;
        this.endTime = f8;
        this.attr = str;
    }
}
