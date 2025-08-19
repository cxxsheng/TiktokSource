package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AlbumEditFlowResult implements IFlowResult {
    public final Serializable actionParams;
    public final List<AlbumEditFlowItem> result;
    public final boolean useOrigin;

    public final Serializable getActionParams() {
        return this.actionParams;
    }

    public final List<AlbumEditFlowItem> getResult() {
        return this.result;
    }

    public final boolean getUseOrigin() {
        return this.useOrigin;
    }

    public AlbumEditFlowResult(List<AlbumEditFlowItem> result, Serializable serializable, boolean z) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
        this.actionParams = serializable;
        this.useOrigin = z;
    }
}
