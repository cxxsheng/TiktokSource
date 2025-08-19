package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RecordVideoResult implements IFlowResult {
    public final String localPath;

    public final String getLocalPath() {
        return this.localPath;
    }

    public RecordVideoResult(String localPath) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        this.localPath = localPath;
    }
}
