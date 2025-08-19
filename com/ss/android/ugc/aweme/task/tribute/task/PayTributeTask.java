package com.ss.android.ugc.aweme.task.tribute.task;

import X.C1127440fKt;
import X.C1139610feW;
import X.InterfaceC1127520fL1;
import X.InterfaceC1139630feY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeAckData;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTaskConfData;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTimerConfig;
import com.ss.android.ugc.aweme.task.tribute.report.PayTributeReportManager;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PayTributeTask implements InterfaceC1127520fL1 {
    public final String LIZ;
    public final PayTributeTaskConfData LIZIZ;
    public volatile int LIZJ;
    public volatile int LIZLLL;
    public final String LJ;

    @Override // X.InterfaceC1127520fL1
    public final void LIZ() {
        int reportIntervalTs;
        this.LIZLLL++;
        C1127440fKt c1127440fKt = C1127440fKt.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTick timerTaskKey:");
        sb.append(this.LJ);
        sb.append(" token:");
        sb.append(this.LIZ);
        sb.append(" currentIncreaseTime:");
        sb.append(this.LIZLLL);
        sb.append(" nextLoopTim:");
        sb.append(this.LIZJ);
        c1127440fKt.LIZIZ("PayTributeTask", StringBuilderCache.release(sb));
        String timerTaskKey = this.LJ;
        Intrinsics.checkNotNullParameter(timerTaskKey, "timerTaskKey");
        final int iLIZIZ = C1139610feW.LIZIZ(timerTaskKey) + 1;
        C1139610feW.LJI(iLIZIZ, timerTaskKey);
        int i = this.LIZLLL;
        int i2 = this.LIZJ;
        if (1 <= i2 && i2 <= i && iLIZIZ > 0) {
            C1139610feW.LJI(0, this.LJ);
            PayTributeReportManager.LIZ(this.LIZ, iLIZIZ, System.currentTimeMillis(), new InterfaceC1139630feY() { // from class: com.ss.android.ugc.aweme.task.tribute.task.PayTributeTask$onTick$1
                @Override // X.InterfaceC1139630feY
                public final void onFail(String errMsg) {
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    C1127440fKt c1127440fKt2 = C1127440fKt.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onTick report fail failProgress:");
                    sb2.append(iLIZIZ);
                    c1127440fKt2.LIZIZ("PayTributeTask", StringBuilderCache.release(sb2));
                    String timerTaskKey2 = this.LIZ.LJ;
                    int i3 = iLIZIZ;
                    Intrinsics.checkNotNullParameter(timerTaskKey2, "timerTaskKey");
                    C1139610feW.LJI(C1139610feW.LIZIZ(timerTaskKey2) + i3, timerTaskKey2);
                }

                @Override // X.InterfaceC1139630feY
                public final void LIZ(PayTributeAckData data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    C1127440fKt c1127440fKt2 = C1127440fKt.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onTick report success expire:");
                    sb2.append(data.getExpire());
                    c1127440fKt2.LIZIZ("PayTributeTask", StringBuilderCache.release(sb2));
                    if (data.getExpire()) {
                        ThreadUtilsKt.runOnMainThread(new ALambdaS856S0100000_25(this.LIZ, 371));
                        return;
                    }
                    int ackedTs = data.getAckedTs();
                    if (ackedTs <= C1139610feW.LIZLLL(this.LIZ.LJ)) {
                        return;
                    }
                    C1139610feW.LJII(ackedTs, this.LIZ.LJ);
                }
            }, false);
            PayTributeTimerConfig timerConfig = this.LIZIZ.getTimerConfig();
            if (timerConfig != null) {
                reportIntervalTs = timerConfig.getReportIntervalTs();
            } else {
                reportIntervalTs = 60;
            }
            this.LIZJ = reportIntervalTs;
            this.LIZLLL = 0;
        }
    }

    public PayTributeTask(String token, PayTributeTaskConfData conf) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(conf, "conf");
        this.LIZ = token;
        this.LIZIZ = conf;
        this.LIZJ = UserPublishActiveness.INVALID_VALUE;
        String timerTaskKey = conf.getTimerTaskKey();
        this.LJ = timerTaskKey == null ? "" : timerTaskKey;
    }
}
