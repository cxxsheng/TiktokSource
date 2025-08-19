package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import com.ss.ugc.aweme.sticker.BasicConfig;
import com.ss.ugc.aweme.sticker.NormalizedLocation;
import com.ss.ugc.aweme.sticker.NormalizedSize;
import com.ss.ugc.aweme.sticker.StickerOffsetFromCanvas;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class BasicConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<BasicConfig> CREATOR = new Parcelable.Creator<BasicConfig>() { // from class: X.0LDa
        @Override // android.os.Parcelable.Creator
        public final BasicConfig[] newArray(int i) {
            return new BasicConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final BasicConfig createFromParcel(Parcel parcel) {
            boolean z;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            NormalizedLocation normalizedLocation = (NormalizedLocation) parcel.readParcelable(BasicConfig.class.getClassLoader());
            GestureSupport gestureSupport = (GestureSupport) parcel.readParcelable(BasicConfig.class.getClassLoader());
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            String string = parcel.readString();
            float f = parcel.readFloat();
            int i = parcel.readInt();
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new BasicConfig(normalizedLocation, gestureSupport, z, z2, string, f, i, numValueOf, numValueOf2, (StickerOffsetFromCanvas) parcel.readParcelable(BasicConfig.class.getClassLoader()), (NormalizedSize) parcel.readParcelable(BasicConfig.class.getClassLoader()));
        }
    };

    @SerializedName("deletable")
    public boolean deletable;

    @SerializedName("editable")
    public boolean editable;

    @SerializedName("end_time")
    public Integer endTime;

    @SerializedName("gesture_support")
    public GestureSupport gestureSupport;

    @SerializedName("group")
    public String group;

    @SerializedName("layer_index")
    public int layerIndex;

    @SerializedName("location")
    public NormalizedLocation location;

    @SerializedName("minimum_scale")
    public float minimumScale;

    @SerializedName("normalized_size")
    public NormalizedSize normalizedSize;

    @SerializedName("start_time")
    public Integer startTime;

    @SerializedName("stickerOffsetFromCanvas")
    public StickerOffsetFromCanvas stickeroffsetfromcanvas;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.location, i);
        dest.writeParcelable(this.gestureSupport, i);
        dest.writeInt(this.deletable ? 1 : 0);
        dest.writeInt(this.editable ? 1 : 0);
        dest.writeString(this.group);
        dest.writeFloat(this.minimumScale);
        dest.writeInt(this.layerIndex);
        Integer num = this.startTime;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.endTime;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeParcelable(this.stickeroffsetfromcanvas, i);
        dest.writeParcelable(this.normalizedSize, i);
    }

    public final boolean getDeletable() {
        return this.deletable;
    }

    public final boolean getEditable() {
        return this.editable;
    }

    public final Integer getEndTime() {
        return this.endTime;
    }

    public final GestureSupport getGestureSupport() {
        return this.gestureSupport;
    }

    public final String getGroup() {
        return this.group;
    }

    public final int getLayerIndex() {
        return this.layerIndex;
    }

    public final NormalizedLocation getLocation() {
        return this.location;
    }

    public final float getMinimumScale() {
        return this.minimumScale;
    }

    public final NormalizedSize getNormalizedSize() {
        return this.normalizedSize;
    }

    public final Integer getStartTime() {
        return this.startTime;
    }

    public final StickerOffsetFromCanvas getStickeroffsetfromcanvas() {
        return this.stickeroffsetfromcanvas;
    }

    public final void setDeletable(boolean z) {
        this.deletable = z;
    }

    public final void setEditable(boolean z) {
        this.editable = z;
    }

    public final void setEndTime(Integer num) {
        this.endTime = num;
    }

    public final void setLayerIndex(int i) {
        this.layerIndex = i;
    }

    public final void setMinimumScale(float f) {
        this.minimumScale = f;
    }

    public final void setNormalizedSize(NormalizedSize normalizedSize) {
        this.normalizedSize = normalizedSize;
    }

    public final void setStartTime(Integer num) {
        this.startTime = num;
    }

    public final void setStickeroffsetfromcanvas(StickerOffsetFromCanvas stickerOffsetFromCanvas) {
        this.stickeroffsetfromcanvas = stickerOffsetFromCanvas;
    }

    public final void setGestureSupport(GestureSupport gestureSupport) {
        Intrinsics.checkNotNullParameter(gestureSupport, "<set-?>");
        this.gestureSupport = gestureSupport;
    }

    public final void setGroup(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.group = str;
    }

    public final void setLocation(NormalizedLocation normalizedLocation) {
        Intrinsics.checkNotNullParameter(normalizedLocation, "<set-?>");
        this.location = normalizedLocation;
    }

    public BasicConfig(NormalizedLocation location, GestureSupport gestureSupport, boolean z, boolean z2, String group, float f, int i, Integer num, Integer num2, StickerOffsetFromCanvas stickerOffsetFromCanvas, NormalizedSize normalizedSize) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(gestureSupport, "gestureSupport");
        Intrinsics.checkNotNullParameter(group, "group");
        this.location = location;
        this.gestureSupport = gestureSupport;
        this.deletable = z;
        this.editable = z2;
        this.group = group;
        this.minimumScale = f;
        this.layerIndex = i;
        this.startTime = num;
        this.endTime = num2;
        this.stickeroffsetfromcanvas = stickerOffsetFromCanvas;
        this.normalizedSize = normalizedSize;
    }
}
