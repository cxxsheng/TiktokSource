package com.ss.android.ugc.aweme.services.composer.flow.result;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class EccsAlbumFlowActionParams implements Serializable {
    public final String pigeonBizType;

    public final String getPigeonBizType() {
        return this.pigeonBizType;
    }

    public EccsAlbumFlowActionParams(String pigeonBizType) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        this.pigeonBizType = pigeonBizType;
    }
}
