package com.bytedance.common.ultra.danmaku.core;

/* loaded from: classes14.dex */
public interface IDanmakuTimer {
    DanmakuTime getDanmakuTime();

    float getPlaySpeed();

    void reset(long j, boolean z);

    void setPlaySpeed(float f);

    public static final class DefaultImpls {
        public static /* synthetic */ void reset$default(IDanmakuTimer iDanmakuTimer, long j, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = true;
                }
                iDanmakuTimer.reset(j, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reset");
        }
    }
}
