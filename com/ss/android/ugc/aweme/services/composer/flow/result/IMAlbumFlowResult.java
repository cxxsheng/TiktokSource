package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMAlbumFlowResult implements IFlowResult {
    public final List<AlbumFlowItem> result;

    public final List<AlbumFlowItem> getResult() {
        return this.result;
    }

    public IMAlbumFlowResult(List<AlbumFlowItem> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
    }
}
