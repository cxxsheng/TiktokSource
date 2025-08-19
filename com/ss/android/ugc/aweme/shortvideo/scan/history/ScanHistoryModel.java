package com.ss.android.ugc.aweme.shortvideo.scan.history;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanHistoryModel implements Serializable {

    @SerializedName("crops")
    public final List<CommonScanItem> crops;

    @SerializedName("scan_id")
    public final String id;

    @SerializedName("src_image")
    public final String srcImage;

    @SerializedName("timestamp")
    public final long timestamp;

    public final ScanHistoryModel copy(String str, long j, String str2, List<CommonScanItem> list) {
        return new ScanHistoryModel(str, j, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScanHistoryModel)) {
            return false;
        }
        ScanHistoryModel scanHistoryModel = (ScanHistoryModel) obj;
        return Intrinsics.areEqual(this.id, scanHistoryModel.id) && this.timestamp == scanHistoryModel.timestamp && Intrinsics.areEqual(this.srcImage, scanHistoryModel.srcImage) && Intrinsics.areEqual(this.crops, scanHistoryModel.crops);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.timestamp;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.srcImage;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<CommonScanItem> list = this.crops;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanHistoryModel(id=");
        sb.append(this.id);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", srcImage=");
        sb.append(this.srcImage);
        sb.append(", crops=");
        sb.append(this.crops);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<CommonScanItem> getCrops() {
        return this.crops;
    }

    public final String getId() {
        return this.id;
    }

    public final String getSrcImage() {
        return this.srcImage;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public ScanHistoryModel() {
        this("", 0L, "", null);
    }

    public ScanHistoryModel(String str, long j, String str2, List<CommonScanItem> list) {
        this.id = str;
        this.timestamp = j;
        this.srcImage = str2;
        this.crops = list;
    }
}
