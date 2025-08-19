package kotlinx.coroutines;

/* loaded from: classes6.dex */
public final class BlockingEventLoop extends EventLoopImplBase {
    public final Thread thread;

    @Override // kotlinx.coroutines.EventLoopImplPlatform
    public Thread getThread() {
        return this.thread;
    }

    public BlockingEventLoop(Thread thread) {
        this.thread = thread;
    }
}
