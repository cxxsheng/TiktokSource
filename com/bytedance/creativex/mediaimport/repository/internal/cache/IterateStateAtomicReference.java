package com.bytedance.creativex.mediaimport.repository.internal.cache;

import X.InterfaceC567540M7p;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes13.dex */
public final class IterateStateAtomicReference extends AtomicReference<Enum<IterateState>> implements InterfaceC567540M7p {
    public IterateStateAtomicReference() {
        super(IterateState.IDLE);
    }

    @Override // X.InterfaceC567540M7p
    public boolean cacheIdleToCacheRequesting() {
        return compareAndSet(IterateState.CACHE_IDLE, IterateState.CACHE_REQUESTING);
    }

    @Override // X.InterfaceC567540M7p
    public boolean cacheRequestingToRequesting() {
        return compareAndSet(IterateState.CACHE_REQUESTING, IterateState.REQUESTING);
    }

    @Override // X.InterfaceC567540M7p
    public boolean idleToCacheIdle() {
        return compareAndSet(IterateState.IDLE, IterateState.CACHE_IDLE);
    }

    @Override // X.InterfaceC567540M7p
    public boolean idleToRequesting() {
        return compareAndSet(IterateState.IDLE, IterateState.REQUESTING);
    }

    @Override // X.InterfaceC567540M7p
    public boolean isCacheIdle() {
        if (get() == IterateState.CACHE_IDLE) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC567540M7p
    public boolean isRequestingOrCacheRequesting() {
        if (get() != IterateState.REQUESTING && get() != IterateState.CACHE_REQUESTING) {
            return false;
        }
        return true;
    }
}
