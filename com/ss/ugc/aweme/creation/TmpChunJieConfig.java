package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.TmpChunJieConfig;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class TmpChunJieConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<TmpChunJieConfig> CREATOR = new Parcelable.Creator<TmpChunJieConfig>() { // from class: X.0Fmj
        @Override // android.os.Parcelable.Creator
        public final TmpChunJieConfig[] newArray(int i) {
            return new TmpChunJieConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TmpChunJieConfig createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            boolean z3 = false;
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            Boolean boolValueOf3 = null;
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
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z3 = true;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            return new TmpChunJieConfig(string, linkedHashMap, boolValueOf, boolValueOf2, boolValueOf3, parcel.readString());
        }
    };

    @SerializedName("disable_resource_add")
    public Boolean disableResourceAdd;

    @SerializedName("disable_resource_remove")
    public Boolean disableResourceRemove;

    @SerializedName("disable_toast_after_publish")
    public Boolean disableToastAfterPublish;

    @SerializedName("effect_id")
    public String effectId;

    @SerializedName("exchange_red_packet")
    public Map<String, String> exchangeRedPacket;

    @SerializedName("original_effect_id")
    public String originalEffectId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.effectId);
        Map<String, String> map = this.exchangeRedPacket;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        Boolean bool = this.disableResourceAdd;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.disableResourceRemove;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.disableToastAfterPublish;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.originalEffectId);
    }

    public final Boolean getDisableResourceAdd() {
        return this.disableResourceAdd;
    }

    public final Boolean getDisableResourceRemove() {
        return this.disableResourceRemove;
    }

    public final Boolean getDisableToastAfterPublish() {
        return this.disableToastAfterPublish;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final Map<String, String> getExchangeRedPacket() {
        return this.exchangeRedPacket;
    }

    public final String getOriginalEffectId() {
        return this.originalEffectId;
    }

    public TmpChunJieConfig() {
        this(null, new LinkedHashMap(), null, null, null, null);
    }

    public final void setDisableResourceAdd(Boolean bool) {
        this.disableResourceAdd = bool;
    }

    public final void setDisableResourceRemove(Boolean bool) {
        this.disableResourceRemove = bool;
    }

    public final void setDisableToastAfterPublish(Boolean bool) {
        this.disableToastAfterPublish = bool;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setOriginalEffectId(String str) {
        this.originalEffectId = str;
    }

    public final void setExchangeRedPacket(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.exchangeRedPacket = map;
    }

    public TmpChunJieConfig(String str, Map<String, String> exchangeRedPacket, Boolean bool, Boolean bool2, Boolean bool3, String str2) {
        Intrinsics.checkNotNullParameter(exchangeRedPacket, "exchangeRedPacket");
        this.effectId = str;
        this.exchangeRedPacket = exchangeRedPacket;
        this.disableResourceAdd = bool;
        this.disableResourceRemove = bool2;
        this.disableToastAfterPublish = bool3;
        this.originalEffectId = str2;
    }
}
