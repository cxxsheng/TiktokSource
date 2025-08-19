package com.bytedance.common.ultra.danmaku.core;

import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;

/* loaded from: classes14.dex */
public final class ReplayRecordKt {
    public static final long fixPlayTime(ReplayRecord replayRecord, long j) {
        long delayDuration;
        if (DanmakuGlobalConfig.Companion.getInstance().getUseDanmakuTime()) {
            if (replayRecord != null) {
                delayDuration = replayRecord.getDelayDuration();
            } else {
                delayDuration = 0;
            }
            return j - delayDuration;
        }
        if (replayRecord != null) {
            return j + replayRecord.getCalculator().invoke(Integer.valueOf(replayRecord.getStartValue()), Long.valueOf(replayRecord.getDelayDuration())).longValue();
        }
        return j;
    }
}
