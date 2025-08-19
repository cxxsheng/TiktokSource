package com.ss.android.ugc.nimbleworker.core;

import com.ss.android.ugc.nimbleworker.NimbleConfig;
import java.util.concurrent.Executor;

/* loaded from: classes21.dex */
public final class ScheduleExecutorProvider implements NimbleConfig.ExecutorProvider {
    public volatile Executor cpuExecutor;
    public volatile Executor localIOExecutor;
    public final NimbleConfig.ExecutorProvider provider;
    public volatile Executor remoteIOExecutor;
    public volatile Executor threadHighExecutor;
    public volatile Executor threadLowExecutor;
    public volatile Executor threadNormalExecutor;
    public volatile Executor threadRealtimeExecutor;

    @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.ExecutorProvider
    public Executor getCpuExecutor() {
        if (this.cpuExecutor == null) {
            synchronized (this) {
                if (this.cpuExecutor == null) {
                    this.cpuExecutor = this.provider.getCpuExecutor();
                }
            }
        }
        return this.cpuExecutor;
    }

    @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.ExecutorProvider
    public Executor getLocalIOExecutor() {
        if (this.localIOExecutor == null) {
            synchronized (this) {
                if (this.localIOExecutor == null) {
                    this.localIOExecutor = this.provider.getLocalIOExecutor();
                }
            }
        }
        return this.localIOExecutor;
    }

    @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.ExecutorProvider
    public Executor getRemoteIOExecutor() {
        if (this.remoteIOExecutor == null) {
            synchronized (this) {
                if (this.remoteIOExecutor == null) {
                    this.remoteIOExecutor = this.provider.getRemoteIOExecutor();
                }
            }
        }
        return this.remoteIOExecutor;
    }

    @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.ExecutorProvider
    public Executor getThreadHighExecutor() {
        if (this.threadHighExecutor == null) {
            synchronized (this) {
                if (this.threadHighExecutor == null) {
                    this.threadHighExecutor = this.provider.getThreadHighExecutor();
                }
            }
        }
        return this.threadHighExecutor;
    }

    @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.ExecutorProvider
    public Executor getThreadLowExecutor() {
        if (this.threadLowExecutor == null) {
            synchronized (this) {
                if (this.threadLowExecutor == null) {
                    this.threadLowExecutor = this.provider.getThreadLowExecutor();
                }
            }
        }
        return this.threadLowExecutor;
    }

    @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.ExecutorProvider
    public Executor getThreadNormalExecutor() {
        if (this.threadNormalExecutor == null) {
            synchronized (this) {
                if (this.threadNormalExecutor == null) {
                    this.threadNormalExecutor = this.provider.getThreadNormalExecutor();
                }
            }
        }
        return this.threadNormalExecutor;
    }

    @Override // com.ss.android.ugc.nimbleworker.NimbleConfig.ExecutorProvider
    public Executor getThreadRealtimeExecutor() {
        if (this.threadRealtimeExecutor == null) {
            synchronized (this) {
                if (this.threadRealtimeExecutor == null) {
                    this.threadRealtimeExecutor = this.provider.getThreadRealtimeExecutor();
                }
            }
        }
        return this.threadRealtimeExecutor;
    }

    public ScheduleExecutorProvider(NimbleConfig.ExecutorProvider executorProvider) {
        this.provider = executorProvider;
    }
}
