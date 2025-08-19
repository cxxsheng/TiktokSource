package com.ss.android.ugc.aweme.shortvideo.recordsticker;

import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordGrootModel extends RecordInteractBaseModel {
    public final GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct;

    public final GrootModelResultStruct<GrootDetailInfoStruct> getGrootModelResultStruct() {
        return this.grootModelResultStruct;
    }

    public RecordGrootModel(GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct) {
        Intrinsics.checkNotNullParameter(grootModelResultStruct, "grootModelResultStruct");
        this.grootModelResultStruct = grootModelResultStruct;
    }
}
