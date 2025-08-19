package com.ss.android.ugc.aweme.lego.preload;

import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.nimbleworker.NimbleWorker;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LegoPreloadManager {
    public static final LegoPreloadManager INSTANCE = new LegoPreloadManager();
    public static final ConcurrentHashMap<String, Boolean> preloadStatusMap = new ConcurrentHashMap<>();

    @JvmStatic
    public static final void handlePreload(final String timingType) {
        Intrinsics.checkNotNullParameter(timingType, "timingType");
        ConcurrentHashMap<String, Boolean> concurrentHashMap = preloadStatusMap;
        Boolean bool = concurrentHashMap.get(timingType);
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2) || !ProcessUtils.isMainProcess(Lego.INSTANCE.getContext())) {
            return;
        }
        NimbleWorker.executeInBackground((Worker<?>) new Worker() { // from class: com.ss.android.ugc.aweme.lego.preload.LegoPreloadManager.handlePreload.1
            @Override // com.ss.android.ugc.nimbleworker.Worker
            public final Worker.Result<Boolean> doWork() {
                boolean z;
                LinkedHashSet<String> preloadBusinesses = LegoPreloadConfigManager.INSTANCE.getPreloadBusinesses(timingType);
                if (preloadBusinesses != null && !preloadBusinesses.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return null;
                }
                Lego.Transaction transaction = Lego.INSTANCE.transaction();
                Iterator<String> it = preloadBusinesses.iterator();
                while (it.hasNext()) {
                    LegoComponent preloadTaskInst = LegoPreloadCollector.getPreloadTaskInst(it.next());
                    if (preloadTaskInst != null) {
                        transaction.add(preloadTaskInst);
                    }
                }
                transaction.commit();
                return null;
            }
        }, ResourceType.LOCAL_IO);
        concurrentHashMap.put(timingType, bool2);
    }
}
