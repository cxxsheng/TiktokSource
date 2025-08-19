package com.ss.android.ugc.aweme.services.external.poi.content;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PoiCreationDSLKt {
    public static final PoiCreation poiCreation(Function1<? super PoiCreation, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PoiCreation poiCreation = new PoiCreation(null, null);
        init.invoke(poiCreation);
        return poiCreation;
    }

    public static final PoiImageEditDSL poiImageEdit(Function1<? super PoiImageEditDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PoiImageEditDSL poiImageEditDSL = new PoiImageEditDSL();
        init.invoke(poiImageEditDSL);
        return poiImageEditDSL;
    }

    public static final PoiRecordDSL poiRecord(Function1<? super PoiRecordDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PoiRecordDSL poiRecordDSL = new PoiRecordDSL();
        init.invoke(poiRecordDSL);
        return poiRecordDSL;
    }
}
