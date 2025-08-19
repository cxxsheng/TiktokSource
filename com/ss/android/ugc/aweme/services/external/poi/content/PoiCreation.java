package com.ss.android.ugc.aweme.services.external.poi.content;

import java.io.Serializable;

/* loaded from: classes5.dex */
public final class PoiCreation implements Serializable {
    public PoiImageEditConfig poiImageEditConfig;
    public PoiRecordConfig poiRecordConfig;

    public final PoiImageEditConfig getPoiImageEditConfig() {
        return this.poiImageEditConfig;
    }

    public final PoiRecordConfig getPoiRecordConfig() {
        return this.poiRecordConfig;
    }

    public PoiCreation() {
        this(null, null);
    }

    public final void setPoiImageEditConfig(PoiImageEditConfig poiImageEditConfig) {
        this.poiImageEditConfig = poiImageEditConfig;
    }

    public final void setPoiRecordConfig(PoiRecordConfig poiRecordConfig) {
        this.poiRecordConfig = poiRecordConfig;
    }

    public PoiCreation(PoiRecordConfig poiRecordConfig, PoiImageEditConfig poiImageEditConfig) {
        this.poiRecordConfig = poiRecordConfig;
        this.poiImageEditConfig = poiImageEditConfig;
    }
}
