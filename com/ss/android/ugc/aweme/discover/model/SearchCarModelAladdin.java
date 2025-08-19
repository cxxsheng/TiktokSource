package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchCarModelAladdin {

    @SerializedName("car_info")
    public Car carInfo;

    @SerializedName("doc_id")
    public String docId;

    @SerializedName("micro_app_schema_video")
    public String microAppSchemaVideo;

    @SerializedName("src")
    public String src;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        Car car = this.carInfo;
        int iHashCode3 = 0;
        if (car != null) {
            iHashCode = car.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.src;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str2 = this.microAppSchemaVideo;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        }
        return i2 + iHashCode3;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchCarModelAladdin(carInfo=");
        sb.append(this.carInfo);
        sb.append(", src=");
        sb.append(this.src);
        sb.append(", microAppSchemaVideo=");
        sb.append(this.microAppSchemaVideo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchCarModelAladdin)) {
            return false;
        }
        SearchCarModelAladdin searchCarModelAladdin = (SearchCarModelAladdin) obj;
        if (Intrinsics.areEqual(this.carInfo, searchCarModelAladdin.carInfo) && Intrinsics.areEqual(this.src, searchCarModelAladdin.src) && Intrinsics.areEqual(this.microAppSchemaVideo, searchCarModelAladdin.microAppSchemaVideo)) {
            return true;
        }
        return false;
    }
}
