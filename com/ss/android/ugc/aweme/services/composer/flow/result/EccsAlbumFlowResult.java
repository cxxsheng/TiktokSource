package com.ss.android.ugc.aweme.services.composer.flow.result;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EccsAlbumFlowResult extends EccsAlbumCameraBaseFlowResult {
    public final List<EccsAlbumFlowItem> result;
    public final boolean useOrigin;

    public final List<EccsAlbumFlowItem> getResult() {
        return this.result;
    }

    public final boolean getUseOrigin() {
        return this.useOrigin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EccsAlbumFlowResult(boolean z, List<EccsAlbumFlowItem> result, Serializable serializable) {
        super(serializable);
        Intrinsics.checkNotNullParameter(result, "result");
        this.useOrigin = z;
        this.result = result;
    }
}
