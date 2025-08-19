package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlotInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SlotInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<SlotInfo> CREATOR = new Parcelable.Creator<SlotInfo>() { // from class: X.0GMp
        @Override // android.os.Parcelable.Creator
        public final SlotInfo[] newArray(int i) {
            return new SlotInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SlotInfo createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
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
            return new SlotInfo(string, boolValueOf, parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
        }
    };

    @SerializedName("fit_rotate")
    public float fitRotate;

    @SerializedName("fit_scale")
    public float fitScale;

    @SerializedName("fit_trans_x")
    public float fitTransX;

    @SerializedName("fit_trans_y")
    public float fitTransY;

    @SerializedName("initial_fit_canvas")
    public Boolean initialFitCanvas;

    @SerializedName(UserBox.TYPE)
    public String slotUuid;

    public final SlotInfo copy(String str, Boolean bool, float f, float f2, float f3, float f4) {
        return new SlotInfo(str, bool, f, f2, f3, f4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SlotInfo)) {
            return false;
        }
        SlotInfo slotInfo = (SlotInfo) obj;
        return Intrinsics.areEqual(this.slotUuid, slotInfo.slotUuid) && Intrinsics.areEqual(this.initialFitCanvas, slotInfo.initialFitCanvas) && Float.compare(this.fitScale, slotInfo.fitScale) == 0 && Float.compare(this.fitTransX, slotInfo.fitTransX) == 0 && Float.compare(this.fitTransY, slotInfo.fitTransY) == 0 && Float.compare(this.fitRotate, slotInfo.fitRotate) == 0;
    }

    public int hashCode() {
        String str = this.slotUuid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.initialFitCanvas;
        return ((((((((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31) + Float.floatToIntBits(this.fitScale)) * 31) + Float.floatToIntBits(this.fitTransX)) * 31) + Float.floatToIntBits(this.fitTransY)) * 31) + Float.floatToIntBits(this.fitRotate);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlotInfo(slotUuid=");
        sb.append(this.slotUuid);
        sb.append(", initialFitCanvas=");
        sb.append(this.initialFitCanvas);
        sb.append(", fitScale=");
        sb.append(this.fitScale);
        sb.append(", fitTransX=");
        sb.append(this.fitTransX);
        sb.append(", fitTransY=");
        sb.append(this.fitTransY);
        sb.append(", fitRotate=");
        sb.append(this.fitRotate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.slotUuid);
        Boolean bool = this.initialFitCanvas;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
        dest.writeFloat(this.fitScale);
        dest.writeFloat(this.fitTransX);
        dest.writeFloat(this.fitTransY);
        dest.writeFloat(this.fitRotate);
    }

    public final float getFitRotate() {
        return this.fitRotate;
    }

    public final float getFitScale() {
        return this.fitScale;
    }

    public final float getFitTransX() {
        return this.fitTransX;
    }

    public final float getFitTransY() {
        return this.fitTransY;
    }

    public final Boolean getInitialFitCanvas() {
        return this.initialFitCanvas;
    }

    public final String getSlotUuid() {
        return this.slotUuid;
    }

    public SlotInfo() {
        this(null, null, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    public final void setFitRotate(float f) {
        this.fitRotate = f;
    }

    public final void setFitScale(float f) {
        this.fitScale = f;
    }

    public final void setFitTransX(float f) {
        this.fitTransX = f;
    }

    public final void setFitTransY(float f) {
        this.fitTransY = f;
    }

    public final void setInitialFitCanvas(Boolean bool) {
        this.initialFitCanvas = bool;
    }

    public final void setSlotUuid(String str) {
        this.slotUuid = str;
    }

    public SlotInfo(String str, Boolean bool, float f, float f2, float f3, float f4) {
        this.slotUuid = str;
        this.initialFitCanvas = bool;
        this.fitScale = f;
        this.fitTransX = f2;
        this.fitTransY = f3;
        this.fitRotate = f4;
    }
}
