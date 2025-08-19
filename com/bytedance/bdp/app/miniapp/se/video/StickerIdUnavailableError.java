package com.bytedance.bdp.app.miniapp.se.video;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class StickerIdUnavailableError extends VideoProcessError {
    public final String originStickerId;

    public final String getOriginStickerId() {
        return this.originStickerId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerIdUnavailableError(String originStickerId) {
        super("sticker id is unavailable");
        Intrinsics.checkNotNullParameter(originStickerId, "originStickerId");
        this.originStickerId = originStickerId;
    }
}
