package com.bytedance.bdp.appbase.base.bdptask;

import X.BlockingQueueC2357861HBl;
import X.C1HBW;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes48.dex */
public final class GroupConfig {
    public static final AtomicInteger LJ = new AtomicInteger(0);
    public final ConcurrentHashMap<Integer, BdpTask> LIZ;
    public final AtomicInteger LIZIZ;
    public final BlockingQueueC2357861HBl<C1HBW<?>> LIZJ;
    public final ReentrantLock LIZLLL;
    public final int concurrent;
    public final int groupId;

    public GroupConfig() {
        this(UserPublishActiveness.INVALID_VALUE);
    }

    public final int getTaskCount() {
        return this.LIZ.size();
    }

    public final BdpTask LIZ() {
        this.LIZLLL.lock();
        try {
            BdpTask bdpTask = null;
            if (this.LIZIZ.get() >= this.concurrent) {
                return null;
            }
            C1HBW c1hbwLJI = this.LIZJ.poll();
            if (c1hbwLJI != null) {
                this.LIZIZ.incrementAndGet();
                bdpTask = c1hbwLJI.a;
            }
            return bdpTask;
        } finally {
            this.LIZLLL.unlock();
        }
    }

    public GroupConfig(int i) {
        this.concurrent = Math.max(i, 1);
        this.groupId = LJ.incrementAndGet();
        this.LIZ = new ConcurrentHashMap<>();
        this.LIZIZ = new AtomicInteger(0);
        this.LIZJ = new BlockingQueueC2357861HBl<>();
        this.LIZLLL = new ReentrantLock();
    }
}
