package com.tt.miniapp.report.pagetimeline.compoment.events;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TEDrawADPlayResult extends TEDrawADBase {
    public final long duration;
    public final String playType;

    public final long getDuration() {
        return this.duration;
    }

    public final String getPlayType() {
        return this.playType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TEDrawADPlayResult(String routeId, String adUnitId, int i, String resultType, int i2, String errorMsg, long j, String playType) {
        super(routeId, adUnitId, i, resultType, i2, errorMsg);
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(playType, "playType");
        this.duration = j;
        this.playType = playType;
    }
}
