package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model;

import com.bytedance.android.ec.hybrid.list.entity.dto.ECExposureDataDTO;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class TrackerData implements Serializable {

    @SerializedName("exposure_data")
    public List<ECExposureDataDTO> exposureData;

    @SerializedName("track_common_data")
    public TrackerCommonData trackCommonData;

    public final List<ECExposureDataDTO> getExposureData() {
        return this.exposureData;
    }

    public final TrackerCommonData getTrackCommonData() {
        return this.trackCommonData;
    }

    public final void setExposureData(List<ECExposureDataDTO> list) {
        this.exposureData = list;
    }

    public final void setTrackCommonData(TrackerCommonData trackerCommonData) {
        this.trackCommonData = trackerCommonData;
    }
}
