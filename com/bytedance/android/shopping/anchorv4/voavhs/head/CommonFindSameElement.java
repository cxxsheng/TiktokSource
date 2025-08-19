package com.bytedance.android.shopping.anchorv4.voavhs.head;

import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CommonFindSameElement implements Serializable {

    @SerializedName("default_image")
    public final ImageModel defaultImage;

    @SerializedName("request_params")
    public final Map<String, Object> requestParams;
    public final String schema;

    @SerializedName("type")
    public final Integer type;

    public final CommonFindSameElement copy(String str, Map<String, ? extends Object> map, ImageModel imageModel, Integer num) {
        return new CommonFindSameElement(str, map, imageModel, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonFindSameElement)) {
            return false;
        }
        CommonFindSameElement commonFindSameElement = (CommonFindSameElement) obj;
        return Intrinsics.areEqual(this.schema, commonFindSameElement.schema) && Intrinsics.areEqual(this.requestParams, commonFindSameElement.requestParams) && Intrinsics.areEqual(this.defaultImage, commonFindSameElement.defaultImage) && Intrinsics.areEqual(this.type, commonFindSameElement.type);
    }

    public int hashCode() {
        String str = this.schema;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.requestParams;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        ImageModel imageModel = this.defaultImage;
        int iHashCode3 = (iHashCode2 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        Integer num = this.type;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonFindSameElement(schema=");
        sb.append(this.schema);
        sb.append(", requestParams=");
        sb.append(this.requestParams);
        sb.append(", defaultImage=");
        sb.append(this.defaultImage);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImageModel getDefaultImage() {
        return this.defaultImage;
    }

    public final Map<String, Object> getRequestParams() {
        return this.requestParams;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Integer getType() {
        return this.type;
    }

    public CommonFindSameElement() {
        this(null, null, null, null);
    }

    public CommonFindSameElement(String str, Map<String, ? extends Object> map, ImageModel imageModel, Integer num) {
        this.schema = str;
        this.requestParams = map;
        this.defaultImage = imageModel;
        this.type = num;
    }
}
