package com.bytedance.bdp.app.miniapp.se.video;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PathVerifyError extends VideoProcessError {
    public final String anchorPath;

    public final String getAnchorPath() {
        return this.anchorPath;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathVerifyError(String anchorPath, String errorMsg) {
        super(errorMsg);
        Intrinsics.checkNotNullParameter(anchorPath, "anchorPath");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.anchorPath = anchorPath;
    }
}
