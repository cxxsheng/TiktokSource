package com.bytedance.forest.utils;

import X.C1529630pna;
import X.C1530940pph;
import X.C1530960ppj;
import X.InterfaceC1530650ppE;
import android.util.LruCache;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes26.dex */
public final class ResourcePool implements InterfaceC1530650ppE {
    public final C1530960ppj LIZ;
    public final PoolType LIZIZ;

    @Override // X.InterfaceC1530650ppE
    public final PoolType getType() {
        return this.LIZIZ;
    }

    public final C1530940pph LIZIZ(C1529630pna c1529630pna) {
        C1530940pph c1530940pphRemove;
        if (c1529630pna == null || (c1530940pphRemove = remove(c1529630pna)) == null) {
            return null;
        }
        c1530940pphRemove.close();
        return c1530940pphRemove;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f4  */
    @Override // X.InterfaceC1530650ppE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C1530940pph r20) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.utils.ResourcePool.LIZ(X.0pph):void");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ppj] */
    public ResourcePool(final int i, PoolType poolType) {
        this.LIZIZ = poolType;
        this.LIZ = new LruCache<C1529630pna, C1530940pph>(i) { // from class: X.0ppj
            @Override // android.util.LruCache
            public final int sizeOf(C1529630pna c1529630pna, C1530940pph c1530940pph) {
                C1530940pph c1530940pph2 = c1530940pph;
                if (c1530940pph2 != null) {
                    return c1530940pph2.b;
                }
                return 1;
            }

            @Override // android.util.LruCache
            public final void entryRemoved(boolean z, C1529630pna c1529630pna, C1530940pph c1530940pph, C1530940pph c1530940pph2) {
                String str;
                C1530940pph c1530940pph3 = c1530940pph;
                super.entryRemoved(z, c1529630pna, c1530940pph3, c1530940pph2);
                if (c1530940pph3 != null) {
                    c1530940pph3.close();
                }
                LogUtils logUtils = LogUtils.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(this.LIZ.LIZIZ);
                sb.append(']');
                if (z) {
                    str = "evicted";
                } else {
                    str = "remove";
                }
                sb.append(str);
                sb.append(' ');
                sb.append(c1530940pph3);
                sb.append(", key=");
                sb.append(c1529630pna);
                String strRelease = StringBuilderCache.release(sb);
                logUtils.getClass();
                LogUtils.LJFF("MemoryManager", strRelease, false, null, "", null);
            }
        };
    }
}
