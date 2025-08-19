package com.bytedance.locallife.model.poi.resp;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.HeadVideoStrict;
import com.ss.android.ugc.aweme.poi.model.PoiOverseasStruct;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public class PoiExtension implements Serializable {

    @SerializedName("gallery_bottom_lynx_schema")
    public String galleryBottomLynx;

    @SerializedName("gallery_header_lynx_schema")
    public String galleryHeaderLynx;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public HeadVideoStrict headVideo;

    @SerializedName("overseas")
    public PoiOverseasStruct overseasStruct;

    @SerializedName("photos")
    public List<PoiPhoto> photos;

    @SerializedName("photos_report_schema")
    public String photosReportSchema;

    @SerializedName("pic_total_count")
    public int picTotalCount;
}
