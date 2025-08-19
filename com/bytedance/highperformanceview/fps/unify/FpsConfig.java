package com.bytedance.highperformanceview.fps.unify;

import X.C01C9;
import X.InterfaceC2234551CRe;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public enum FpsConfig {
    FPS_30(2, 30, "每两帧一次，预期30帧"),
    FPS_15(4, 15, "每四帧绘制一次，预期15帧"),
    FPS_10(6, 10, "每六帧绘制一次，预期10帧"),
    FPS_0(-1, 0, "过滤Invalidate操作，预期0帧"),
    FPS_FULL(-1, -1, "不过滤Invalidate操作，满帧");

    public final String desc;
    public final long durationMillis;
    public final long durationNanos;
    public final int fps;
    public long lastDrawTimeNanos;
    public final int step;
    public volatile List<InterfaceC2234551CRe> unifyList;
    public static final C01C9 Companion = new Object() { // from class: X.01C9
    };
    public static final Pools.SynchronizedPool<List<InterfaceC2234551CRe>> sExecutorPool = new Pools.SynchronizedPool<>(10);
    public static final FpsConfig[] _VALUES = values();

    public final String getDesc() {
        return this.desc;
    }

    public final long getDurationMillis() {
        return this.durationMillis;
    }

    public final long getDurationNanos() {
        return this.durationNanos;
    }

    public final int getFps() {
        return this.fps;
    }

    public final long getLastDrawTimeNanos() {
        return this.lastDrawTimeNanos;
    }

    public final int getStep() {
        return this.step;
    }

    public final void append(InterfaceC2234551CRe executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        if (this.unifyList == null && this.fps >= 0) {
            List<InterfaceC2234551CRe> listAcquire = sExecutorPool.acquire();
            if (listAcquire == null) {
                listAcquire = new ArrayList<>();
            }
            this.unifyList = listAcquire;
        }
        List<InterfaceC2234551CRe> list = this.unifyList;
        if (list != null) {
            list.add(executor);
        }
    }

    public final boolean drawFrameStart$library_release(long j) {
        this.lastDrawTimeNanos = j;
        List<InterfaceC2234551CRe> list = this.unifyList;
        if (list != null && (!list.isEmpty())) {
            this.unifyList = null;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC2234551CRe) it.next()).LIZ(this);
            }
            list.clear();
            sExecutorPool.release(list);
            return true;
        }
        return false;
    }

    FpsConfig(int i, int i2, String str) {
        this.step = i;
        this.fps = i2;
        this.desc = str;
        long j = (long) (16667000 * (i - 0.2d));
        this.durationNanos = j;
        this.durationMillis = j / 1000000;
    }
}
