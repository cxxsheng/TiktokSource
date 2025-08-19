package com.ss.ugc.aweme;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.EditorCanvasConfig;
import com.ss.ugc.aweme.EditorCanvasType;
import com.ss.ugc.aweme.creation.base.Point;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class EditorCanvasConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditorCanvasConfig> CREATOR = new Parcelable.Creator<EditorCanvasConfig>() { // from class: X.0L7b
        @Override // android.os.Parcelable.Creator
        public final EditorCanvasConfig[] newArray(int i) {
            return new EditorCanvasConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditorCanvasConfig createFromParcel(Parcel parcel) {
            EditorCanvasType editorCanvasTypeValueOf;
            Float fValueOf;
            Float fValueOf2;
            Float fValueOf3;
            Float fValueOf4;
            Float fValueOf5;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Float fValueOf6 = null;
            if (parcel.readInt() == 0) {
                editorCanvasTypeValueOf = null;
            } else {
                editorCanvasTypeValueOf = EditorCanvasType.valueOf(parcel.readString());
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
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
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                fValueOf5 = null;
            } else {
                fValueOf5 = Float.valueOf(parcel.readFloat());
            }
            Point point = (Point) parcel.readParcelable(EditorCanvasConfig.class.getClassLoader());
            if (parcel.readInt() != 0) {
                fValueOf6 = Float.valueOf(parcel.readFloat());
            }
            return new EditorCanvasConfig(editorCanvasTypeValueOf, string, string2, fValueOf, fValueOf2, fValueOf3, fValueOf4, string3, fValueOf5, point, fValueOf6);
        }
    };

    @SerializedName("blur_raidus")
    public Float blurRaidus;

    @SerializedName("border_color")
    public String borderColor;

    @SerializedName("border_size")
    public Float borderSize;

    @SerializedName("bottom_color")
    public String bottomColor;

    @SerializedName("canvas_type")
    public EditorCanvasType canvasType;

    @SerializedName("location")
    public Point location;

    @SerializedName("max_scale")
    public Float maxScale;

    @SerializedName("min_scale")
    public Float minScale;

    @SerializedName("rotation")
    public Float rotation;

    @SerializedName("scale")
    public Float scale;

    @SerializedName("top_color")
    public String topColor;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        EditorCanvasType editorCanvasType = this.canvasType;
        if (editorCanvasType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(editorCanvasType.name());
        }
        dest.writeString(this.topColor);
        dest.writeString(this.bottomColor);
        Float f = this.rotation;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        Float f2 = this.scale;
        if (f2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f2.floatValue());
        }
        Float f3 = this.minScale;
        if (f3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f3.floatValue());
        }
        Float f4 = this.maxScale;
        if (f4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f4.floatValue());
        }
        dest.writeString(this.borderColor);
        Float f5 = this.borderSize;
        if (f5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f5.floatValue());
        }
        dest.writeParcelable(this.location, i);
        Float f6 = this.blurRaidus;
        if (f6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f6.floatValue());
        }
    }

    public final Float getBlurRaidus() {
        return this.blurRaidus;
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final Float getBorderSize() {
        return this.borderSize;
    }

    public final String getBottomColor() {
        return this.bottomColor;
    }

    public final EditorCanvasType getCanvasType() {
        return this.canvasType;
    }

    public final Point getLocation() {
        return this.location;
    }

    public final Float getMaxScale() {
        return this.maxScale;
    }

    public final Float getMinScale() {
        return this.minScale;
    }

    public final Float getRotation() {
        return this.rotation;
    }

    public final Float getScale() {
        return this.scale;
    }

    public final String getTopColor() {
        return this.topColor;
    }

    public EditorCanvasConfig() {
        this(EditorCanvasType.EDITOR_CANVAS_TYPE_PURE_COLOR, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setBlurRaidus(Float f) {
        this.blurRaidus = f;
    }

    public final void setBorderColor(String str) {
        this.borderColor = str;
    }

    public final void setBorderSize(Float f) {
        this.borderSize = f;
    }

    public final void setBottomColor(String str) {
        this.bottomColor = str;
    }

    public final void setCanvasType(EditorCanvasType editorCanvasType) {
        this.canvasType = editorCanvasType;
    }

    public final void setLocation(Point point) {
        this.location = point;
    }

    public final void setMaxScale(Float f) {
        this.maxScale = f;
    }

    public final void setMinScale(Float f) {
        this.minScale = f;
    }

    public final void setRotation(Float f) {
        this.rotation = f;
    }

    public final void setScale(Float f) {
        this.scale = f;
    }

    public final void setTopColor(String str) {
        this.topColor = str;
    }

    public EditorCanvasConfig(EditorCanvasType editorCanvasType, String str, String str2, Float f, Float f2, Float f3, Float f4, String str3, Float f5, Point point, Float f6) {
        this.canvasType = editorCanvasType;
        this.topColor = str;
        this.bottomColor = str2;
        this.rotation = f;
        this.scale = f2;
        this.minScale = f3;
        this.maxScale = f4;
        this.borderColor = str3;
        this.borderSize = f5;
        this.location = point;
        this.blurRaidus = f6;
    }
}
