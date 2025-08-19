package com.hihonor.mcs.system.diagnosis.core.resource;

import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.mcs.system.diagnosis.core.IDoQueryComplete;
import com.hihonor.mcs.system.diagnosis.core.resource.IPowerUsageCallback;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* loaded from: classes36.dex */
public class PowerUsageCallbackWrapper extends IPowerUsageCallback.Stub {
    public IDoQueryComplete completion;
    public Condition powerUsageCondition;
    public Lock powerUsageLock;
    public PowerUsageStats powerUsageStats = null;

    public PowerUsageCallbackWrapper(Lock lock, Condition condition) {
        this.powerUsageLock = lock;
        this.powerUsageCondition = condition;
    }

    public PowerUsageStats getPowerStats() {
        return this.powerUsageStats;
    }

    @Override // com.hihonor.mcs.system.diagnosis.core.resource.IPowerUsageCallback
    public void receiveQueryData(PowerUsageStats powerUsageStats, IDoQueryComplete iDoQueryComplete) {
        this.powerUsageStats = powerUsageStats;
        this.completion = iDoQueryComplete;
        Lock lock = this.powerUsageLock;
        if (lock != null && this.powerUsageCondition != null) {
            lock.lock();
            try {
                try {
                    try {
                        this.powerUsageCondition.signalAll();
                        this.powerUsageLock.unlock();
                    } catch (Throwable th) {
                        try {
                            this.powerUsageLock.unlock();
                        } catch (Exception unused) {
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("receiveQueryData signalAll Exception");
                    sb.append(e.getMessage());
                    StringBuilderCache.release(sb);
                    this.powerUsageLock.unlock();
                }
            } catch (Exception unused2) {
            }
        }
        try {
            IDoQueryComplete iDoQueryComplete2 = this.completion;
            if (iDoQueryComplete2 != null) {
                iDoQueryComplete2.doQueryComplete(this);
            }
        } catch (Exception unused3) {
        }
    }
}
