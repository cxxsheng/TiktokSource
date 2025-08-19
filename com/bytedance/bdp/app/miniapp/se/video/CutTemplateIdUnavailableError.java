package com.bytedance.bdp.app.miniapp.se.video;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CutTemplateIdUnavailableError extends VideoProcessError {
    public final String originCutTemplateId;

    public final String getOriginCutTemplateId() {
        return this.originCutTemplateId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutTemplateIdUnavailableError(String originCutTemplateId, String errorMsg) {
        super(errorMsg);
        Intrinsics.checkNotNullParameter(originCutTemplateId, "originCutTemplateId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.originCutTemplateId = originCutTemplateId;
    }
}
