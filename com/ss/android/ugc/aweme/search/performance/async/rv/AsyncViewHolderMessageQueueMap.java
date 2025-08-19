package com.ss.android.ugc.aweme.search.performance.async.rv;

import X.C778160UXr;
import X.C787790UoY;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AsyncViewHolderMessageQueueMap {
    public static final AsyncViewHolderMessageQueueMap INSTANCE = new AsyncViewHolderMessageQueueMap();

    public final List<Runnable> removeRunnableQueue(IAsyncViewHolder viewHolder) {
        HashMap<IAsyncViewHolder, ArrayList<Runnable>> map;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        C778160UXr c778160UXrLIZ = C787790UoY.LIZ();
        if (c778160UXrLIZ != null && (map = c778160UXrLIZ.a) != null) {
            return map.remove(viewHolder);
        }
        return null;
    }

    public final void addRunnable(IAsyncViewHolder viewHolder, Runnable runnable) {
        HashMap<IAsyncViewHolder, ArrayList<Runnable>> map;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        C778160UXr c778160UXrLIZ = C787790UoY.LIZ();
        if (c778160UXrLIZ != null && (map = c778160UXrLIZ.a) != null) {
            if (!map.containsKey(viewHolder)) {
                map.put(viewHolder, new ArrayList<>());
            }
            ArrayList<Runnable> arrayList = map.get(viewHolder);
            if (arrayList != null) {
                arrayList.add(runnable);
            }
        }
    }
}
