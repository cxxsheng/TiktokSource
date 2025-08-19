package com.ttnet.org.chromium.net;

/* loaded from: classes49.dex */
public abstract class TTThreadConfigInfoProvider {

    public enum BindCore {
        DEFAULT,
        BIG_CORE,
        LITTLE_CORE,
        CANCEL_BIND
    }

    public interface Callback {
        void bindBigCore(int i);

        void bindLittleCore(int i);

        void resetCoreBind(int i);
    }

    /* loaded from: classes36.dex */
    public enum ThreadType {
        INIT_THREAD,
        NETWORK_THREAD,
        FILE_THREAD,
        THREAD_POOL_SERVICE_THREAD,
        WORKER_THREAD
    }

    public static class ThreadConfigInfo {
        public BindCore mBindCore;
        public int mThreadPriority = 20;
        public int mThreadStackSize;
        public ThreadType mThreadType;

        public int getThreadPriority() {
            return this.mThreadPriority;
        }

        public int getThreadStackSize() {
            return this.mThreadStackSize;
        }

        public int getThreadType() {
            return this.mThreadType.ordinal();
        }

        public void setThreadPriority(int i) {
            this.mThreadPriority = i;
        }

        public void setThreadStackSize(int i) {
            this.mThreadStackSize = i;
        }

        public void setThreadType(ThreadType threadType) {
            this.mThreadType = threadType;
        }
    }
}
