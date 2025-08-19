package com.bytedance.frameworks.baselib.network.http.util;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class LRUCache<K, V> {
    public final Map<K, V> LIZ;
    public int LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public int LJ;

    public final synchronized int LJ() {
        return this.LIZIZ;
    }

    public synchronized Map<K, V> map() {
        return this.LIZ;
    }

    public final synchronized void LIZ() {
        LJFF(-1);
    }

    public final synchronized String toString() {
        int i;
        int i2 = this.LIZLLL;
        int i3 = this.LJ + i2;
        if (i3 != 0) {
            i = (i2 * 100) / i3;
        } else {
            i = 0;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(i));
    }

    public LRUCache(int i) {
        if (i > 0) {
            this.LIZJ = i;
            this.LIZ = Collections.synchronizedMap(new LinkedHashMap(0, 0.75f, true));
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final synchronized V LIZLLL(K k) {
        V vRemove;
        if (k != null) {
            vRemove = this.LIZ.remove(k);
            if (vRemove != null) {
                this.LIZIZ--;
            }
        } else {
            throw new NullPointerException("key == null");
        }
        return vRemove;
    }

    public final synchronized V LIZIZ(K k) {
        if (k != null) {
            V v = this.LIZ.get(k);
            if (v != null) {
                this.LIZLLL++;
                return v;
            }
            this.LJ++;
            return null;
        }
        throw new NullPointerException("key == null");
    }

    public final void LJFF(int i) {
        Map.Entry<K, V> next;
        while (this.LIZIZ > i && !this.LIZ.isEmpty() && (next = this.LIZ.entrySet().iterator().next()) != null) {
            K key = next.getKey();
            next.getValue();
            this.LIZ.remove(key);
            this.LIZIZ--;
        }
        if (this.LIZIZ >= 0 && (!this.LIZ.isEmpty() || this.LIZIZ == 0)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append(".sizeOf() is reporting inconsistent results!");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final synchronized V LIZJ(K k, V v) {
        V vPut;
        if (k != null && v != null) {
            this.LIZIZ++;
            vPut = this.LIZ.put(k, v);
            if (vPut != null) {
                this.LIZIZ--;
            }
            LJFF(this.LIZJ);
        } else {
            throw new NullPointerException("key == null || value == null");
        }
        return vPut;
    }
}
