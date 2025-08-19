package org.greenrobot.eventbus;

import java.util.concurrent.ExecutorService;

/* loaded from: classes46.dex */
public class EventBusHelper {
    public static ExecutorService getPreloadService(EventBus eventBus) {
        return eventBus.preloadService;
    }

    public static void setPreloadService(EventBus eventBus, ExecutorService executorService) {
        eventBus.preloadService = executorService;
    }
}
