package com.lynx.tasm.service.async;

import com.lynx.tasm.core.LynxThreadPool;
import com.lynx.tasm.service.async.LynxAsyncManager;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes48.dex */
public class LynxAsyncService {
    public ExecutorService mGlobalDefaultExecutor;

    public static class SingletonHolder {
        public static final LynxAsyncService INSTANCE = new LynxAsyncService();
    }

    public static LynxAsyncService getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public LynxAsyncService() {
    }

    public synchronized ExecutorService getGlobalDefaultExecutor() {
        if (this.mGlobalDefaultExecutor == null) {
            Executor asyncServiceExecutor = LynxThreadPool.getAsyncServiceExecutor();
            if (asyncServiceExecutor instanceof ExecutorService) {
                this.mGlobalDefaultExecutor = (ExecutorService) asyncServiceExecutor;
            }
        }
        return this.mGlobalDefaultExecutor;
    }

    public synchronized void setGlobalDefaultExecutor(ExecutorService executorService) {
        this.mGlobalDefaultExecutor = executorService;
    }

    public <T extends IPreLayoutContainer> LynxAsyncManager<T> generateLynxAsyncManager(LynxAsyncManager.Builder<T> builder) {
        LynxAsyncManager<T> lynxAsyncManagerBuild = builder.build();
        lynxAsyncManagerBuild.setLoadExecutor(getGlobalDefaultExecutor());
        return lynxAsyncManagerBuild;
    }
}
