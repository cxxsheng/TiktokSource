package com.bytedance.common.ultra.danmaku.render;

import android.graphics.PointF;
import com.bytedance.common.ultra.danmaku.core.DanmakuTime;
import com.bytedance.common.ultra.danmaku.core.ReplayRecord;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public interface ILocator {
    public static final Companion Companion = Companion.$$INSTANCE;

    long beginTime();

    boolean fullVisible(DanmakuTime danmakuTime);

    boolean isLate(DanmakuTime danmakuTime);

    boolean isOut(DanmakuTime danmakuTime);

    PointF locate(DanmakuTime danmakuTime, PointF pointF);

    void pause(DanmakuTime danmakuTime);

    void resume(DanmakuTime danmakuTime);

    void setReplayRecord(ReplayRecord replayRecord);

    int showLine();

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final ILocator Empty = new ILocator() { // from class: com.bytedance.common.ultra.danmaku.render.ILocator$Companion$Empty$1
            @Override // com.bytedance.common.ultra.danmaku.render.ILocator
            public long beginTime() {
                return 0L;
            }

            @Override // com.bytedance.common.ultra.danmaku.render.ILocator
            public boolean fullVisible(DanmakuTime danmakuTime) {
                Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
                return false;
            }

            @Override // com.bytedance.common.ultra.danmaku.render.ILocator
            public boolean isLate(DanmakuTime danmakuTime) {
                Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
                return false;
            }

            @Override // com.bytedance.common.ultra.danmaku.render.ILocator
            public boolean isOut(DanmakuTime danmakuTime) {
                Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
                return false;
            }

            @Override // com.bytedance.common.ultra.danmaku.render.ILocator
            public PointF locate(DanmakuTime danmakuTime, PointF pointF) {
                Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
                Intrinsics.checkNotNullParameter(pointF, "pointF");
                return pointF;
            }

            @Override // com.bytedance.common.ultra.danmaku.render.ILocator
            public void pause(DanmakuTime danmakuTime) {
                Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
            }

            @Override // com.bytedance.common.ultra.danmaku.render.ILocator
            public void resume(DanmakuTime danmakuTime) {
                Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
            }

            @Override // com.bytedance.common.ultra.danmaku.render.ILocator
            public void setReplayRecord(ReplayRecord replayRecord) {
            }

            @Override // com.bytedance.common.ultra.danmaku.render.ILocator
            public int showLine() {
                return 0;
            }
        };

        public final ILocator getEmpty() {
            return Empty;
        }
    }
}
