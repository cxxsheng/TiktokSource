package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PoiSticker extends CommonSticker {
    public PoiStruct poiStruct;
    public String poiId = "";
    public String poiName = "";
    public List<String> styleEffectIds = new ArrayList();

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final PoiStruct getPoiStruct() {
        return this.poiStruct;
    }

    public final List<String> getStyleEffectIds() {
        return this.styleEffectIds;
    }

    public final void setPoiStruct(PoiStruct poiStruct) {
        this.poiStruct = poiStruct;
    }

    public final void setPoiId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poiId = str;
    }

    public final void setPoiName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poiName = str;
    }

    public final void setStyleEffectIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.styleEffectIds = list;
    }
}
