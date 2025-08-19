package com.ss.android.ugc.playerkit.radar;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PlayFailed extends RadarException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayFailed(String errorMsg) {
        super(errorMsg, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }
}
