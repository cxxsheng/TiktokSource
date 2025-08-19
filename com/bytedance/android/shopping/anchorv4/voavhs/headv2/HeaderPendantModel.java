package com.bytedance.android.shopping.anchorv4.voavhs.headv2;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HeaderPendantModel implements Serializable {

    @SerializedName("config")
    public final ConfigMode config;

    @SerializedName("id")
    public final String id;

    @SerializedName("lynx")
    public final HeaderPendantLynx lynx;

    /* renamed from: native, reason: not valid java name */
    @SerializedName("native")
    public final HeaderPendantNative f7native;

    @SerializedName("pendant_type")
    public final Integer pendantType;

    @SerializedName("slice")
    public final HeaderSliceModel slice;

    public final HeaderPendantModel copy(Integer num, String str, ConfigMode configMode, HeaderSliceModel headerSliceModel, HeaderPendantNative headerPendantNative, HeaderPendantLynx headerPendantLynx) {
        return new HeaderPendantModel(num, str, configMode, headerSliceModel, headerPendantNative, headerPendantLynx);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderPendantModel)) {
            return false;
        }
        HeaderPendantModel headerPendantModel = (HeaderPendantModel) obj;
        return Intrinsics.areEqual(this.pendantType, headerPendantModel.pendantType) && Intrinsics.areEqual(this.id, headerPendantModel.id) && Intrinsics.areEqual(this.config, headerPendantModel.config) && Intrinsics.areEqual(this.slice, headerPendantModel.slice) && Intrinsics.areEqual(this.f7native, headerPendantModel.f7native) && Intrinsics.areEqual(this.lynx, headerPendantModel.lynx);
    }

    public int hashCode() {
        Integer num = this.pendantType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.id;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ConfigMode configMode = this.config;
        int iHashCode3 = (iHashCode2 + (configMode == null ? 0 : configMode.hashCode())) * 31;
        HeaderSliceModel headerSliceModel = this.slice;
        int iHashCode4 = (iHashCode3 + (headerSliceModel == null ? 0 : headerSliceModel.hashCode())) * 31;
        HeaderPendantNative headerPendantNative = this.f7native;
        int iHashCode5 = (iHashCode4 + (headerPendantNative == null ? 0 : headerPendantNative.hashCode())) * 31;
        HeaderPendantLynx headerPendantLynx = this.lynx;
        return iHashCode5 + (headerPendantLynx != null ? headerPendantLynx.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderPendantModel(pendantType=");
        sb.append(this.pendantType);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", config=");
        sb.append(this.config);
        sb.append(", slice=");
        sb.append(this.slice);
        sb.append(", native=");
        sb.append(this.f7native);
        sb.append(", lynx=");
        sb.append(this.lynx);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ConfigMode getConfig() {
        return this.config;
    }

    public final String getId() {
        return this.id;
    }

    public final HeaderPendantLynx getLynx() {
        return this.lynx;
    }

    public final HeaderPendantNative getNative() {
        return this.f7native;
    }

    public final Integer getPendantType() {
        return this.pendantType;
    }

    public final HeaderSliceModel getSlice() {
        return this.slice;
    }

    public HeaderPendantModel() {
        this(null, null, null, null, null, null);
    }

    public HeaderPendantModel(Integer num, String str, ConfigMode configMode, HeaderSliceModel headerSliceModel, HeaderPendantNative headerPendantNative, HeaderPendantLynx headerPendantLynx) {
        this.pendantType = num;
        this.id = str;
        this.config = configMode;
        this.slice = headerSliceModel;
        this.f7native = headerPendantNative;
        this.lynx = headerPendantLynx;
    }
}
