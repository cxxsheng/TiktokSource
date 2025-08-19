package com.ss.android.ugc.aweme.services.composer.feature.edit.features;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureEditorStickerCommon implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureEditorStickerCommon> CREATOR = new Creator();

    @SerializedName("enabel_drag_feed_component")
    public Boolean enabelDragFeedComponent;

    @SerializedName("enable_pin")
    public Boolean enablePin;

    @SerializedName("enable_set_duration")
    public Boolean enableSetDuration;

    @SerializedName("init_attach_timing")
    public Integer initAttachTiming;

    public static final class Creator implements Parcelable.Creator<FeatureEditorStickerCommon> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorStickerCommon createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new FeatureEditorStickerCommon(boolValueOf, boolValueOf2, boolValueOf3, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureEditorStickerCommon[] newArray(int i) {
            return new FeatureEditorStickerCommon[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.enablePin;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.enableSetDuration;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.enabelDragFeedComponent;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Integer num = this.initAttachTiming;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public final Boolean getEnabelDragFeedComponent() {
        return this.enabelDragFeedComponent;
    }

    public final Boolean getEnablePin() {
        return this.enablePin;
    }

    public final Boolean getEnableSetDuration() {
        return this.enableSetDuration;
    }

    public final Integer getInitAttachTiming() {
        return this.initAttachTiming;
    }

    public FeatureEditorStickerCommon() {
        this(null, null, null, null);
    }

    public final void setEnabelDragFeedComponent(Boolean bool) {
        this.enabelDragFeedComponent = bool;
    }

    public final void setEnablePin(Boolean bool) {
        this.enablePin = bool;
    }

    public final void setEnableSetDuration(Boolean bool) {
        this.enableSetDuration = bool;
    }

    public final void setInitAttachTiming(Integer num) {
        this.initAttachTiming = num;
    }

    public FeatureEditorStickerCommon(Boolean bool, Boolean bool2, Boolean bool3, Integer num) {
        this.enablePin = bool;
        this.enableSetDuration = bool2;
        this.enabelDragFeedComponent = bool3;
        this.initAttachTiming = num;
    }
}
