package com.bytedance.common.jato.view;

import android.os.Process;
import android.view.View;
import androidx.core.util.Pools;
import com.bytedance.common.jato.view.ViewDestroyMonitor;
import com.bytedance.common.jato.view.ViewInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes49.dex */
public class ViewInfoManager<T extends ViewInfo> implements ViewDestroyMonitor.ViewDestroyListener, ViewDestroyMonitor.InflateInfoProvider {
    public static ViewInfoManager<ViewInfo> instance;
    public final MergedViewInfoListener<T> infoListener = new MergedViewInfoListener<>();
    public final ConcurrentHashMap<Long, ViewInfoManager<T>.InfoItem> allInfo = new ConcurrentHashMap<>();
    public final Pools.SynchronizedPool<T> viewInfoPool = new Pools.SynchronizedPool<>(1000);
    public final Pools.SynchronizedPool<Stack<InflateInfo>> inflateInfoStackPool = new Pools.SynchronizedPool<>(10);
    public final ConcurrentHashMap<Thread, Stack<InflateInfo>> currentInflateInfo = new ConcurrentHashMap<>();
    public volatile boolean enable = false;
    public final AtomicLong activeCreatedCount = new AtomicLong();
    public final AtomicLong activeAttachedCount = new AtomicLong();
    public final AtomicLong activeDetachedCount = new AtomicLong();
    public final AtomicLong createdCount = new AtomicLong();
    public final AtomicLong destroyedCount = new AtomicLong();
    public final AtomicLong destroyedOnAttachedCount = new AtomicLong();
    public final AtomicLong destroyedOnDetachedCount = new AtomicLong();
    public final AtomicLong destroyedOnCreateCount = new AtomicLong();
    public final AtomicLong destroyedOnDetachedOnceCount = new AtomicLong();
    public final AtomicLong destroyedOnAttachedOnceCount = new AtomicLong();
    public final AtomicLong attachedCount = new AtomicLong();
    public final AtomicLong detachedCount = new AtomicLong();
    public final AtomicLong attachedOnceCount = new AtomicLong();
    public final AtomicLong detachedOnceCount = new AtomicLong();
    public final ViewInfoManager<T>.AttachStateChangeListener attachStateChangeListener = new AttachStateChangeListener(this, null);
    public final ViewDestroyMonitor destroyManager = ViewDestroyMonitor.getInstance();

    public interface ViewInfoStatistics<T extends ViewInfo> {
        void onViewInfo(T t2);
    }

    /* loaded from: classes47.dex */
    public class InfoItem extends WeakReference<View> {
        public T viewInfo;

        public T getViewInfo() {
            return this.viewInfo;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InfoItem{referent=");
            sb.append(get());
            sb.append("viewInfo=");
            sb.append(this.viewInfo);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public InfoItem(View view, T t2) {
            super(view);
            this.viewInfo = t2;
        }

        public InfoItem(View view, ReferenceQueue<? super View> referenceQueue, T t2) {
            super(view, referenceQueue);
            this.viewInfo = t2;
        }
    }

    public InflateInfo createInflateInfo() {
        return new InflateInfo();
    }

    public long getActiveAttachedViewCount() {
        return this.activeAttachedCount.get();
    }

    public long getActiveDetachedViewCount() {
        return this.activeDetachedCount.get();
    }

    public long getActiveNotAttachedViewCount() {
        return this.activeCreatedCount.get();
    }

    public long getAttachedHistoryViewCount() {
        return this.attachedCount.get();
    }

    public long getAttachedOnceHistoryViewCount() {
        return this.attachedOnceCount.get();
    }

    public long getCreatedHistoryViewCount() {
        return this.createdCount.get();
    }

    public long getCreatedRenderNodeCountCurrentThread() {
        return ViewNative.nativeGetCurrentThreadRenderNodeCount();
    }

    public long getDestroyedHistoryViewCount() {
        return this.destroyedCount.get();
    }

    public long getDetachedHistoryViewCount() {
        return this.detachedCount.get();
    }

    public long getDetachedOnceHistoryViewCount() {
        return this.detachedOnceCount.get();
    }

    public long getMainThreadCreatedRenderNodeCount() {
        return ViewNative.nativeGetMainThreadRenderNodeCount();
    }

    public long getRenderNodeCreatedCount() {
        return ViewNative.nativeGetRenderNodeCreatedCount();
    }

    public long getRenderNodeDestroyedCount() {
        return ViewNative.nativeGetRenderNodeDestroyedCount();
    }

    public T newViewInfoInner() {
        return (T) new ViewInfo();
    }

    private Stack<InflateInfo> getInflateInfoStack() {
        Stack<InflateInfo> stackAcquire = this.inflateInfoStackPool.acquire();
        if (stackAcquire == null) {
            return new Stack<>();
        }
        return stackAcquire;
    }

    private T newViewInfo() {
        T tAcquire = this.viewInfoPool.acquire();
        if (tAcquire == null) {
            return (T) newViewInfoInner();
        }
        return tAcquire;
    }

    public long getActiveRenderNodeCount() {
        return ViewNative.nativeGetRenderNodeCreatedCount() - ViewNative.nativeGetRenderNodeDestroyedCount();
    }

    public long getActiveViewCount() {
        return this.createdCount.get() - this.destroyedCount.get();
    }

    @Override // com.bytedance.common.jato.view.ViewDestroyMonitor.InflateInfoProvider
    public InflateInfo getInflateInfo() {
        return getCurrentInflateInfo(ThreadMethodProxy.currentThread());
    }

    public long getLeakedViewCount() {
        return (getCreatedHistoryViewCount() - getDestroyedHistoryViewCount()) - getAttachedViewCount();
    }

    public static ViewInfoManager<ViewInfo> getInstance() {
        if (instance == null) {
            synchronized (ViewInfoManager.class) {
                if (instance == null) {
                    instance = new ViewInfoManager<>();
                }
            }
        }
        return instance;
    }

    public long getAttachedViewCount() {
        return (this.attachedCount.get() - this.detachedCount.get()) - this.destroyedOnAttachedCount.get();
    }

    /* renamed from: com.bytedance.common.jato.view.ViewInfoManager$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$common$jato$view$ViewState;

        static {
            int[] iArr = new int[ViewState.values().length];
            $SwitchMap$com$bytedance$common$jato$view$ViewState = iArr;
            try {
                iArr[ViewState.Created.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.v.ViewInfoManager$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$common$jato$view$ViewState[ViewState.Detached.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.jat5.v.ViewInfoManager$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$common$jato$view$ViewState[ViewState.Attached.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.com.jat5.v.ViewInfoManager$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public void markInflateEnd() {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Stack<InflateInfo> stack = this.currentInflateInfo.get(threadCurrentThread);
        if (stack != null && !stack.isEmpty()) {
            stack.pop().setEnd(TimeUtils.getNow());
            if (stack.isEmpty()) {
                this.currentInflateInfo.remove(threadCurrentThread, stack);
                releaseInflateInfoStack(stack);
            }
        }
    }

    public boolean startMonitor() {
        if (this.enable) {
            return true;
        }
        synchronized (this) {
            if (!this.enable) {
                this.destroyManager.addViewDestroyListener(this);
                this.destroyManager.setProvider(this);
                this.destroyManager.enableMonitor();
                this.enable = this.destroyManager.checkInit();
                return this.enable;
            }
            return this.enable;
        }
    }

    public class AttachStateChangeListener implements View.OnAttachStateChangeListener {
        public AttachStateChangeListener() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            ViewInfoManager<T>.InfoItem infoItem;
            long renderNodePtr = ViewUtils.getRenderNodePtr(view);
            if (renderNodePtr != 0 && (infoItem = ViewInfoManager.this.allInfo.get(Long.valueOf(renderNodePtr))) != null) {
                ViewInfoManager.this.notifyViewAttached(view, infoItem.viewInfo, TimeUtils.getNow());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewInfoManager<T>.InfoItem infoItem;
            long renderNodePtr = ViewUtils.getRenderNodePtr(view);
            if (renderNodePtr != 0 && (infoItem = ViewInfoManager.this.allInfo.get(Long.valueOf(renderNodePtr))) != null) {
                ViewInfoManager.this.notifyViewDetached(view, infoItem.getViewInfo(), TimeUtils.getNow());
            }
        }

        public /* synthetic */ AttachStateChangeListener(ViewInfoManager viewInfoManager, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    public void addInfoListener(ViewInfoListener<T> viewInfoListener) {
        this.infoListener.add(viewInfoListener);
    }

    public void removeInfoListener(ViewInfoListener<T> viewInfoListener) {
        this.infoListener.remove(viewInfoListener);
    }

    private void releaseInflateInfoStack(Stack<InflateInfo> stack) {
        if (stack != null) {
            stack.clear();
            this.inflateInfoStackPool.release(stack);
        }
    }

    public void setSampleRate(int i) {
        if (this.destroyManager.checkInit()) {
            this.destroyManager.setSampleRate(i);
        }
    }

    public InflateInfo getCurrentInflateInfo(Thread thread) {
        Stack<InflateInfo> stack = this.currentInflateInfo.get(thread);
        if (stack != null && !stack.isEmpty()) {
            return stack.peek();
        }
        return null;
    }

    public void markInflateStart(InflateInfo inflateInfo) {
        Stack<InflateInfo> stackPutIfAbsent;
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        inflateInfo.setThreadName(threadCurrentThread.getName());
        Stack<InflateInfo> inflateInfoStack = this.currentInflateInfo.get(threadCurrentThread);
        if (inflateInfoStack == null && (stackPutIfAbsent = this.currentInflateInfo.putIfAbsent(threadCurrentThread, (inflateInfoStack = getInflateInfoStack()))) != null) {
            releaseInflateInfoStack(inflateInfoStack);
            inflateInfoStack = stackPutIfAbsent;
        }
        inflateInfo.setStart(TimeUtils.getNow());
        inflateInfoStack.push(inflateInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void statistics(ViewInfoStatistics viewInfoStatistics) {
        if (viewInfoStatistics == 0) {
            return;
        }
        Iterator<Map.Entry<Long, ViewInfoManager<T>.InfoItem>> it = this.allInfo.entrySet().iterator();
        while (it.hasNext()) {
            viewInfoStatistics.onViewInfo(it.next().getValue().getViewInfo());
        }
    }

    public ViewInfoManager<T>.InfoItem createInfoItem(View view, T t2) {
        return new InfoItem(view, t2);
    }

    public void addView(View view, T t2) {
        addView(view, t2, ThreadMethodProxy.currentThread().getName(), Process.myTid(), getCurrentInflateInfo(ThreadMethodProxy.currentThread()));
    }

    @Override // com.bytedance.common.jato.view.ViewDestroyMonitor.ViewDestroyListener
    public void onViewDestroy(long j, long j2) {
        ViewInfoManager<T>.InfoItem infoItemRemove = this.allInfo.remove(Long.valueOf(j));
        if (infoItemRemove != null) {
            notifyViewDestroyed(infoItemRemove.viewInfo, j2);
            infoItemRemove.viewInfo.release();
            this.viewInfoPool.release(infoItemRemove.viewInfo);
        }
    }

    public ViewInfo getViewInfo(View view, long j) {
        ViewInfoManager<T>.InfoItem infoItem;
        if (j == 0) {
            j = ViewUtils.getRenderNodePtr(view);
        }
        if (j == 0 || (infoItem = this.allInfo.get(Long.valueOf(j))) == null) {
            return null;
        }
        return infoItem.viewInfo;
    }

    public void notifyViewDestroyed(T t2, long j) {
        ViewState state = t2.getState();
        if (t2.setState(ViewState.Destroyed, j)) {
            this.destroyedCount.incrementAndGet();
            int i = AnonymousClass1.$SwitchMap$com$bytedance$common$jato$view$ViewState[state.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.activeAttachedCount.decrementAndGet();
                        this.destroyedOnAttachedCount.incrementAndGet();
                    }
                } else {
                    this.activeDetachedCount.decrementAndGet();
                    this.destroyedOnDetachedCount.incrementAndGet();
                }
            } else {
                this.activeCreatedCount.decrementAndGet();
                this.destroyedOnCreateCount.incrementAndGet();
            }
            if (t2.isNotified(ViewState.Detached)) {
                this.destroyedOnDetachedOnceCount.incrementAndGet();
            }
            if (t2.isNotified(ViewState.Attached)) {
                this.destroyedOnAttachedOnceCount.incrementAndGet();
            }
            this.infoListener.onViewDestroy(t2);
        }
    }

    public void notifyViewCreated(View view, T t2, long j) {
        if (t2.setState(ViewState.Created, j)) {
            this.createdCount.incrementAndGet();
            this.activeCreatedCount.incrementAndGet();
            this.infoListener.onViewCreated(view, t2);
        }
    }

    public ViewInfo newViewInfo(View view, long j, long j2) {
        ViewInfo viewInfoNewViewInfo = newViewInfo();
        if (j == 0) {
            j = ViewUtils.getRenderNodePtr(view);
        }
        viewInfoNewViewInfo.setPtr(j);
        viewInfoNewViewInfo.setName(view.getClass().getName());
        if (j2 == 0) {
            j2 = TimeUtils.getNow();
        }
        viewInfoNewViewInfo.setId(view.getId());
        viewInfoNewViewInfo.setCreateTime(j2);
        return viewInfoNewViewInfo;
    }

    public void notifyViewAttached(View view, T t2, long j) {
        this.attachedCount.incrementAndGet();
        ViewState state = t2.getState();
        ViewState viewState = ViewState.Attached;
        if (t2.setState(viewState, j)) {
            this.attachedOnceCount.incrementAndGet();
            this.infoListener.onViewAttached(view, t2);
        }
        if (state != viewState) {
            int i = AnonymousClass1.$SwitchMap$com$bytedance$common$jato$view$ViewState[state.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.activeDetachedCount.decrementAndGet();
                }
            } else {
                this.activeCreatedCount.decrementAndGet();
            }
            this.activeAttachedCount.incrementAndGet();
        }
    }

    public void notifyViewDetached(View view, T t2, long j) {
        this.detachedCount.incrementAndGet();
        ViewState state = t2.getState();
        ViewState viewState = ViewState.Detached;
        if (t2.setState(viewState, j)) {
            this.detachedOnceCount.incrementAndGet();
            this.infoListener.onViewDetached(view, t2);
        }
        if (state != viewState) {
            int i = AnonymousClass1.$SwitchMap$com$bytedance$common$jato$view$ViewState[state.ordinal()];
            if (i != 1) {
                if (i == 3) {
                    this.activeAttachedCount.decrementAndGet();
                }
            } else {
                this.activeCreatedCount.decrementAndGet();
            }
            this.activeDetachedCount.incrementAndGet();
        }
    }

    public void addView(View view, T t2, String str, int i, InflateInfo inflateInfo) {
        long renderNodePtr;
        long createTime;
        if (t2 != null && this.enable) {
            if (t2.getPtr() != 0) {
                renderNodePtr = t2.getPtr();
            } else {
                renderNodePtr = ViewUtils.getRenderNodePtr(view);
            }
            if (renderNodePtr != 0) {
                Long lValueOf = Long.valueOf(renderNodePtr);
                t2.setPtr(renderNodePtr);
                t2.setThreadName(str);
                t2.setThreadId(i);
                ViewInfoManager<T>.InfoItem infoItemCreateInfoItem = createInfoItem(view, t2);
                if (this.allInfo.putIfAbsent(lValueOf, infoItemCreateInfoItem) != null) {
                    return;
                }
                t2.setViewRef(infoItemCreateInfoItem);
                if (inflateInfo != null) {
                    t2.setInflateInfo(inflateInfo);
                    inflateInfo.addViewRef(infoItemCreateInfoItem);
                }
                if (t2.getCreateTime() == 0) {
                    createTime = TimeUtils.getNow();
                } else {
                    createTime = t2.getCreateTime();
                }
                notifyViewCreated(view, t2, createTime);
                if (view != null) {
                    view.removeOnAttachStateChangeListener(this.attachStateChangeListener);
                    view.addOnAttachStateChangeListener(this.attachStateChangeListener);
                    if (view.isAttachedToWindow()) {
                        notifyViewAttached(view, t2, TimeUtils.getNow());
                    }
                }
            }
        }
    }

    @Override // com.bytedance.common.jato.view.ViewDestroyMonitor.ViewDestroyListener
    public void onViewCreated(View view, long j, long j2, String str, int i, InflateInfo inflateInfo) {
        addView(view, newViewInfo(view, j, j2), str, i, inflateInfo);
    }

    public void markInflateStart(String str, String str2, String str3, InflateType inflateType, int i, Object obj) {
        InflateInfo inflateInfoCreateInflateInfo = createInflateInfo();
        inflateInfoCreateInflateInfo.setScene(str);
        inflateInfoCreateInflateInfo.setName(str3);
        inflateInfoCreateInflateInfo.setActivityName(str2);
        inflateInfoCreateInflateInfo.setType(inflateType);
        inflateInfoCreateInflateInfo.setId(i);
        inflateInfoCreateInflateInfo.setThreadId(Process.myTid());
        inflateInfoCreateInflateInfo.setThreadName(ThreadMethodProxy.currentThread().getName());
        inflateInfoCreateInflateInfo.setExtraInfo(obj);
        markInflateStart(inflateInfoCreateInflateInfo);
    }
}
