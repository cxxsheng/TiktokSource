package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.shortvideo.recordsticker.RecordGrootModel;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes10.dex */
public class StickersComposer implements Slab, Serializable {
    public GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStructFromSmartScan;
    public GrootStickerModel grootStickerModel;
    public RecordGrootModel recordGrootModel;
    public List<? extends StickerItemModel> stickerItems;
    public String workSpace;

    public final GrootModelResultStruct<GrootDetailInfoStruct> getGrootModelResultStructFromSmartScan() {
        return this.grootModelResultStructFromSmartScan;
    }

    public final GrootStickerModel getGrootStickerModel() {
        return this.grootStickerModel;
    }

    public final RecordGrootModel getRecordGrootModel() {
        return this.recordGrootModel;
    }

    public final List<StickerItemModel> getStickerItems() {
        return this.stickerItems;
    }

    public final String getWorkSpace() {
        return this.workSpace;
    }

    public final void setGrootModelResultStructFromSmartScan(GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct) {
        this.grootModelResultStructFromSmartScan = grootModelResultStruct;
    }

    public final void setGrootStickerModel(GrootStickerModel grootStickerModel) {
        this.grootStickerModel = grootStickerModel;
    }

    public final void setRecordGrootModel(RecordGrootModel recordGrootModel) {
        this.recordGrootModel = recordGrootModel;
    }

    public final void setStickerItems(List<? extends StickerItemModel> list) {
        this.stickerItems = list;
    }

    public final void setWorkSpace(String str) {
        this.workSpace = str;
    }
}
