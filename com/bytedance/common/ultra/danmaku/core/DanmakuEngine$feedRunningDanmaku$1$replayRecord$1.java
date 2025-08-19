package com.bytedance.common.ultra.danmaku.core;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes14.dex */
public /* synthetic */ class DanmakuEngine$feedRunningDanmaku$1$replayRecord$1 extends FunctionReferenceImpl implements Function2<Integer, Long, Long> {
    public DanmakuEngine$feedRunningDanmaku$1$replayRecord$1(Object obj) {
        super(2, obj, DanmakuEngine.class, "calculateReplayTime", "calculateReplayTime(IJ)J", 0);
    }

    public final Long invoke(int i, long j) {
        return Long.valueOf(((DanmakuEngine) this.receiver).calculateReplayTime(i, j));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Long invoke(Integer num, Long l) {
        return invoke(num.intValue(), l.longValue());
    }
}
