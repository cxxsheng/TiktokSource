package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;

/* loaded from: classes5.dex */
public final class ImEditFlowResult implements IFlowResult {
    public final boolean fromBackClick;
    public final ImEditOutData imEditOutData;

    public final boolean getFromBackClick() {
        return this.fromBackClick;
    }

    public final ImEditOutData getImEditOutData() {
        return this.imEditOutData;
    }

    public ImEditFlowResult(ImEditOutData imEditOutData, boolean z) {
        this.imEditOutData = imEditOutData;
        this.fromBackClick = z;
    }
}
