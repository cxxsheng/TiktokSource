package com.ss.android.ugc.aweme.services.composer.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class YuandanBizData implements Parcelable, Serializable {
    public static final Parcelable.Creator<YuandanBizData> CREATOR = new Creator();

    @SerializedName("disable_edit_auto_music")
    public Boolean disableEditAutoMusic;

    @SerializedName("disable_edit_resource_add")
    public Boolean disableEditResourceAdd;

    @SerializedName("disable_edit_template")
    public Boolean disableEditTemplate;

    @SerializedName("display_red_packet")
    public Boolean displayRedPacket;

    @SerializedName("memory_type")
    public Integer memoryType;

    public static final class Creator implements Parcelable.Creator<YuandanBizData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final YuandanBizData createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf4 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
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
            if (parcel.readInt() != 0) {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new YuandanBizData(boolValueOf, numValueOf, boolValueOf2, boolValueOf3, boolValueOf4);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final YuandanBizData[] newArray(int i) {
            return new YuandanBizData[i];
        }
    }

    public final YuandanBizData copy(Boolean bool, Integer num, Boolean bool2, Boolean bool3, Boolean bool4) {
        return new YuandanBizData(bool, num, bool2, bool3, bool4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YuandanBizData)) {
            return false;
        }
        YuandanBizData yuandanBizData = (YuandanBizData) obj;
        return Intrinsics.areEqual(this.disableEditResourceAdd, yuandanBizData.disableEditResourceAdd) && Intrinsics.areEqual(this.memoryType, yuandanBizData.memoryType) && Intrinsics.areEqual(this.displayRedPacket, yuandanBizData.displayRedPacket) && Intrinsics.areEqual(this.disableEditTemplate, yuandanBizData.disableEditTemplate) && Intrinsics.areEqual(this.disableEditAutoMusic, yuandanBizData.disableEditAutoMusic);
    }

    public int hashCode() {
        Boolean bool = this.disableEditResourceAdd;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.memoryType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.displayRedPacket;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.disableEditTemplate;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.disableEditAutoMusic;
        return iHashCode4 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("YuandanBizData(disableEditResourceAdd=");
        sb.append(this.disableEditResourceAdd);
        sb.append(", memoryType=");
        sb.append(this.memoryType);
        sb.append(", displayRedPacket=");
        sb.append(this.displayRedPacket);
        sb.append(", disableEditTemplate=");
        sb.append(this.disableEditTemplate);
        sb.append(", disableEditAutoMusic=");
        sb.append(this.disableEditAutoMusic);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.disableEditResourceAdd;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num = this.memoryType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool2 = this.displayRedPacket;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.disableEditTemplate;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.disableEditAutoMusic;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
    }

    public final Boolean getDisableEditAutoMusic() {
        return this.disableEditAutoMusic;
    }

    public final Boolean getDisableEditResourceAdd() {
        return this.disableEditResourceAdd;
    }

    public final Boolean getDisableEditTemplate() {
        return this.disableEditTemplate;
    }

    public final Boolean getDisplayRedPacket() {
        return this.displayRedPacket;
    }

    public final Integer getMemoryType() {
        return this.memoryType;
    }

    public YuandanBizData() {
        this(null, null, null, null, null);
    }

    public final void setDisableEditAutoMusic(Boolean bool) {
        this.disableEditAutoMusic = bool;
    }

    public final void setDisableEditResourceAdd(Boolean bool) {
        this.disableEditResourceAdd = bool;
    }

    public final void setDisableEditTemplate(Boolean bool) {
        this.disableEditTemplate = bool;
    }

    public final void setDisplayRedPacket(Boolean bool) {
        this.displayRedPacket = bool;
    }

    public final void setMemoryType(Integer num) {
        this.memoryType = num;
    }

    public YuandanBizData(Boolean bool, Integer num, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.disableEditResourceAdd = bool;
        this.memoryType = num;
        this.displayRedPacket = bool2;
        this.disableEditTemplate = bool3;
        this.disableEditAutoMusic = bool4;
    }
}
