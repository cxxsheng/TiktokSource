package com.bytedance.ies.hunter.cache;

import X.C028Q;
import android.net.Uri;
import androidx.collection.RenamedLruCache;
import com.bytedance.ies.hunter.base.IHunterView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class HunterCachePool {
    public final int LIZ;
    public final int LIZIZ;
    public final Lazy LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public HunterCachePool() {
        int i = 0;
        this(i, 3, i);
    }

    public final IHunterView LIZ(String str) {
        IHunterView iHunterView;
        if (str == null) {
            return null;
        }
        ArrayBlockingQueue<WeakReference<IHunterView>> arrayBlockingQueueLIZIZ = LIZIZ(str);
        Iterator<WeakReference<IHunterView>> it = arrayBlockingQueueLIZIZ.iterator();
        while (it.hasNext()) {
            WeakReference<IHunterView> next = it.next();
            if (next != null && (iHunterView = next.get()) != null && iHunterView.LIZ()) {
                IHunterView iHunterView2 = next.get();
                arrayBlockingQueueLIZIZ.remove();
                if (iHunterView2 != null) {
                    return iHunterView2;
                }
            }
        }
        return null;
    }

    public final ArrayBlockingQueue<WeakReference<IHunterView>> LIZIZ(String str) {
        if (((RenamedLruCache) this.LIZJ.getValue()).get(str) == null) {
            ArrayBlockingQueue<WeakReference<IHunterView>> arrayBlockingQueue = new ArrayBlockingQueue<>(this.LIZIZ);
            ((RenamedLruCache) this.LIZJ.getValue()).put(str, arrayBlockingQueue);
            return arrayBlockingQueue;
        }
        Object obj = ((RenamedLruCache) this.LIZJ.getValue()).get(str);
        Intrinsics.checkNotNull(obj);
        return (ArrayBlockingQueue) obj;
    }

    public HunterCachePool(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 94));
    }

    public final void LIZJ(Uri uri, IHunterView iHunterView) {
        String strLIZ;
        if (uri != null && iHunterView != null && (strLIZ = C028Q.LIZ(uri)) != null && !LIZIZ(strLIZ).offer(new WeakReference<>(iHunterView))) {
            String strLIZ2 = C028Q.LIZ(uri);
            if (strLIZ2 != null) {
                LIZIZ(strLIZ2).poll();
            }
            LIZIZ(strLIZ).offer(new WeakReference<>(iHunterView));
        }
    }

    public final void LIZLLL(String str, IHunterView iHunterView) {
        if (str == null || str.length() == 0 || iHunterView == null) {
            return;
        }
        ArrayBlockingQueue<WeakReference<IHunterView>> arrayBlockingQueueLIZIZ = LIZIZ(str);
        if (!arrayBlockingQueueLIZIZ.isEmpty()) {
            arrayBlockingQueueLIZIZ.clear();
        }
        arrayBlockingQueueLIZIZ.offer(new WeakReference<>(iHunterView));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HunterCachePool(int i, int i2, int i3) {
        int i4;
        i = (i2 & 1) != 0 ? 10 : i;
        if ((i2 & 2) != 0) {
            i4 = 5;
        } else {
            i4 = 0;
        }
        this(i, i4);
    }
}
