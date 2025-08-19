package com.bytedance.common.utility.collection;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes41.dex */
public class WeakValueMap<K, V> {
    public final HashMap<K, WeakValue<K, V>> mMap = new HashMap<>();
    public final ReferenceQueue<V> mRefrenceQueue = new ReferenceQueue<>();

    public void clear() {
        this.mMap.clear();
        poll();
    }

    public boolean isEmpty() {
        poll();
        return this.mMap.isEmpty();
    }

    public int size() {
        poll();
        return this.mMap.size();
    }

    private void poll() {
        while (true) {
            WeakValue weakValue = (WeakValue) this.mRefrenceQueue.poll();
            if (weakValue != null) {
                if (!this.mMap.isEmpty()) {
                    this.mMap.remove(weakValue.mKey);
                }
            } else {
                return;
            }
        }
    }

    public void remove(K k) {
        poll();
        if (k != null) {
            this.mMap.remove(k);
        }
    }

    public V get(K k) {
        WeakValue<K, V> weakValue;
        poll();
        if (k == null || (weakValue = this.mMap.get(k)) == null) {
            return null;
        }
        return weakValue.get();
    }

    public void put(K k, V v) {
        if (k != null && v != null) {
            this.mMap.remove(k);
            poll();
            this.mMap.put(k, new WeakValue<>(k, v, this.mRefrenceQueue));
        }
    }

    public static final class WeakValue<K, V> extends WeakReference<V> {
        public final K mKey;

        public WeakValue(K k, V v, ReferenceQueue<V> referenceQueue) {
            super(v, referenceQueue);
            this.mKey = k;
        }
    }
}
