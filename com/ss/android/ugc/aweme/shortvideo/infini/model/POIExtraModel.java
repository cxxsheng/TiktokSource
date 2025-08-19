package com.ss.android.ugc.aweme.shortvideo.infini.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.shortvideo.edit.model.PoiIndirect;
import com.ss.ugc.aweme.poi.POIModel;
import java.io.Serializable;
import kotlin.Deprecated;

/* loaded from: classes11.dex */
public final class POIExtraModel implements Serializable {
    public DefaultSelectStickerPoi defaultSelectStickerPoi;

    @SerializedName("poi_aweme_tag")
    public String poiAwemeTag;

    @SerializedName("poi_data_string")
    public String poiDataString;

    @SerializedName("poi_ids_from_zip_uri")
    public String poiIdsFromZipUri;

    @SerializedName("poi_indirect_model")
    public PoiIndirect poiIndirectModel;

    @SerializedName("poi_model")
    public POIModel poiModel;

    @Deprecated(message = "这字段貌似没人用啊")
    public static /* synthetic */ void getPoiDataString$annotations() {
    }

    public final DefaultSelectStickerPoi getDefaultSelectStickerPoi() {
        return this.defaultSelectStickerPoi;
    }

    public final String getPoiAwemeTag() {
        return this.poiAwemeTag;
    }

    public final String getPoiDataString() {
        return this.poiDataString;
    }

    public final String getPoiIdsFromZipUri() {
        return this.poiIdsFromZipUri;
    }

    public final PoiIndirect getPoiIndirectModel() {
        return this.poiIndirectModel;
    }

    public final POIModel getPoiModel() {
        return this.poiModel;
    }

    public POIExtraModel() {
        this(null, null, null, null, null);
    }

    public final void setDefaultSelectStickerPoi(DefaultSelectStickerPoi defaultSelectStickerPoi) {
        this.defaultSelectStickerPoi = defaultSelectStickerPoi;
    }

    public final void setPoiAwemeTag(String str) {
        this.poiAwemeTag = str;
    }

    public final void setPoiDataString(String str) {
        this.poiDataString = str;
    }

    public final void setPoiIdsFromZipUri(String str) {
        this.poiIdsFromZipUri = str;
    }

    public final void setPoiIndirectModel(PoiIndirect poiIndirect) {
        this.poiIndirectModel = poiIndirect;
    }

    public final void setPoiModel(POIModel pOIModel) {
        this.poiModel = pOIModel;
    }

    public POIExtraModel(String str, String str2, PoiIndirect poiIndirect, String str3, POIModel pOIModel) {
        this.poiIdsFromZipUri = str;
        this.poiAwemeTag = str2;
        this.poiIndirectModel = poiIndirect;
        this.poiDataString = str3;
        this.poiModel = pOIModel;
    }
}
