package com.tt.miniapp.report.pagetimeline.compoment.events;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class TERewardVideoADClose extends TERewardVideoADBase {
    public final int isEnd;
    public final int playTime;

    public final int getPlayTime() {
        return this.playTime;
    }

    public final int isEnd() {
        return this.isEnd;
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.events.TERewardVideoADBase, com.tt.miniapp.report.pagetimeline.compoment.BaseCompTEWithResult, com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineEvent
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append("(routeId=");
        sb.append(getRouteId());
        sb.append(", adUnitId=");
        sb.append(getAdUnitId());
        sb.append(", isEnd=");
        sb.append(this.isEnd);
        sb.append(", playTime=");
        sb.append(this.playTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TERewardVideoADClose(String routeId, String adUnitId, int i, int i2) {
        super(routeId, adUnitId, "", 0, "");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        this.isEnd = i;
        this.playTime = i2;
    }
}
