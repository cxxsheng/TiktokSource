package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class RecordPhotoResult implements IFlowResult {
    public final String localPath;
    public final String secureFramePath;

    public final String getLocalPath() {
        return this.localPath;
    }

    public final String getSecureFramePath() {
        return this.secureFramePath;
    }

    public RecordPhotoResult(String localPath, String secureFramePath) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(secureFramePath, "secureFramePath");
        this.localPath = localPath;
        this.secureFramePath = secureFramePath;
    }
}
