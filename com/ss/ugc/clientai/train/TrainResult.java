package com.ss.ugc.clientai.train;

import com.ss.ugc.clientai.common.AIModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class TrainResult {
    public Object LIZ;
    public final TrainStatus LIZIZ;

    public TrainResult(TrainStatus status, AIModel aIModel, byte[] bArr, byte[] bArr2) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZIZ = status;
    }
}
