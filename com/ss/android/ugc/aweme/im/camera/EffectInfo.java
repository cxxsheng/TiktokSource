package com.ss.android.ugc.aweme.im.camera;

import X.C1738930vFA;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EffectInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<EffectInfo> CREATOR = new C445510HSg(EffectInfo.class);
    public static final C1738930vFA Companion = new Object() { // from class: X.0vFA
    };

    @SerializedName("duet_layout")
    public Integer duetLayout;

    @SerializedName("duet_role")
    public Integer duetRole;

    @SerializedName("duet_type")
    public int duetType;

    @SerializedName("effect_category")
    public Integer effectCategory;

    @SerializedName("effect_type")
    public Integer effectType;

    public final EffectInfo copy(int i, Integer num, Integer num2, Integer num3, Integer num4) {
        return new EffectInfo(i, num, num2, num3, num4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EffectInfo)) {
            return false;
        }
        EffectInfo effectInfo = (EffectInfo) obj;
        return this.duetType == effectInfo.duetType && Intrinsics.areEqual(this.effectCategory, effectInfo.effectCategory) && Intrinsics.areEqual(this.effectType, effectInfo.effectType) && Intrinsics.areEqual(this.duetLayout, effectInfo.duetLayout) && Intrinsics.areEqual(this.duetRole, effectInfo.duetRole);
    }

    public int hashCode() {
        int i = this.duetType * 31;
        Integer num = this.effectCategory;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.effectType;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.duetLayout;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.duetRole;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectInfo(duetType=");
        sb.append(this.duetType);
        sb.append(", effectCategory=");
        sb.append(this.effectCategory);
        sb.append(", effectType=");
        sb.append(this.effectType);
        sb.append(", duetLayout=");
        sb.append(this.duetLayout);
        sb.append(", duetRole=");
        sb.append(this.duetRole);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.duetType);
        if (this.effectCategory == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.effectCategory.intValue());
        }
        if (this.effectType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.effectType.intValue());
        }
        if (this.duetLayout == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.duetLayout.intValue());
        }
        if (this.duetRole == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.duetRole.intValue());
        }
    }

    public final Integer getDuetLayout() {
        return this.duetLayout;
    }

    public final Integer getDuetRole() {
        return this.duetRole;
    }

    public final int getDuetType() {
        return this.duetType;
    }

    public final Integer getEffectCategory() {
        return this.effectCategory;
    }

    public final Integer getEffectType() {
        return this.effectType;
    }

    public final boolean isDuetType() {
        if (this.duetType == 1) {
            return true;
        }
        return false;
    }

    public final boolean isSocialEffect() {
        Integer num = this.effectType;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public EffectInfo() {
        this(0, -1, 0, null, null);
    }

    public final void setDuetLayout(Integer num) {
        this.duetLayout = num;
    }

    public final void setDuetRole(Integer num) {
        this.duetRole = num;
    }

    public final void setDuetType(int i) {
        this.duetType = i;
    }

    public final void setEffectCategory(Integer num) {
        this.effectCategory = num;
    }

    public final void setEffectType(Integer num) {
        this.effectType = num;
    }

    public EffectInfo(Parcel parcel) {
        this(0, -1, 0, null, null);
        this.duetType = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.effectCategory = null;
        } else {
            this.effectCategory = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.effectType = null;
        } else {
            this.effectType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.duetLayout = null;
        } else {
            this.duetLayout = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.duetRole = null;
        } else {
            this.duetRole = Integer.valueOf(parcel.readInt());
        }
    }

    public EffectInfo(int i, Integer num, Integer num2, Integer num3, Integer num4) {
        this.duetType = i;
        this.effectCategory = num;
        this.effectType = num2;
        this.duetLayout = num3;
        this.duetRole = num4;
    }
}
