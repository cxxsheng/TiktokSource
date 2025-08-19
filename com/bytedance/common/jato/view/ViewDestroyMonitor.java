package com.bytedance.common.jato.view;

import android.os.Build;
import android.os.Process;
import android.view.View;
import androidx.core.util.Pools;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import libcore.util.NativeAllocationRegistry;

/* loaded from: classes49.dex */
public class ViewDestroyMonitor {
    public static volatile ViewDestroyMonitor instance;
    public InflateInfoProvider provider;
    public final SecureRandom random = new SecureRandom();
    public final CopyOnWriteArrayList<ViewDestroyListener> viewDestroyListeners = new CopyOnWriteArrayList<>();
    public final Pools.Pool<Task> sTaskPool = new Pools.SynchronizedPool(1000);
    public final AtomicInteger inflateCount = new AtomicInteger(0);
    public int sampleRate = 10000;
    public boolean ignoreInflate = true;
    public int delay = 100;
    public volatile int inited = -1;
    public boolean enableMonitor = false;

    public interface InflateInfoProvider {
        InflateInfo getInflateInfo();
    }

    public interface ViewDestroyListener {
        void onViewCreated(View view, long j, long j2, String str, int i, InflateInfo inflateInfo);

        void onViewDestroy(long j, long j2);
    }

    public void markInflateEnd() {
        this.inflateCount.decrementAndGet();
    }

    public void markInflateStart() {
        this.inflateCount.incrementAndGet();
    }

    private boolean javaInited() {
        if (ViewUtils.checkInit() && replaceRegistry()) {
            return true;
        }
        return false;
    }

    public void enableMonitor() {
        if (!this.enableMonitor) {
            this.enableMonitor = true;
            if (this.inited == 1) {
                ViewNative.nativeSetEnableMonitor(true);
            }
        }
    }

    public InflateInfo getExtraInfo() {
        InflateInfoProvider inflateInfoProvider = this.provider;
        if (inflateInfoProvider != null) {
            return inflateInfoProvider.getInflateInfo();
        }
        return null;
    }

    public static ViewDestroyMonitor getInstance() {
        if (instance == null) {
            synchronized (ViewDestroyMonitor.class) {
                if (instance == null) {
                    instance = new ViewDestroyMonitor();
                }
            }
        }
        return instance;
    }

    public class Task implements Runnable {
        public CallbackRunnable _d_p;
        public InflateInfo inflateInfo;
        public long renderNodePtr;
        public WeakReference<Object> renderNodeRef;
        public int threadId;
        public String threadName;
        public long timestamp;

        @Override // java.lang.Runnable
        public void run() {
            View viewFromRenderNode;
            WeakReference<Object> weakReference = this.renderNodeRef;
            if (weakReference == null) {
                ViewDestroyMonitor.this.onViewDestroyInner(this.renderNodePtr, this.timestamp);
            } else {
                Object obj = weakReference.get();
                if (obj != null && (viewFromRenderNode = ViewUtils.getViewFromRenderNode(obj)) != null && this.renderNodePtr == ViewUtils.getRenderNodePtr(viewFromRenderNode)) {
                    ViewDestroyMonitor.this.registerRenderNode(this.renderNodePtr);
                    ViewDestroyMonitor.this.onViewCreatedInner(viewFromRenderNode, this.renderNodePtr, this.timestamp, this.threadName, this.threadId, this.inflateInfo);
                }
            }
            ViewDestroyMonitor.this.recycleTask(this);
        }

        public Task() {
        }
    }

    public boolean checkInit() {
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        if (this.inited == -1) {
            if (JatoNativeLoader.loadLibrary() && ViewNative.init() && javaInited()) {
                ViewNative.nativeSetEnableMonitor(this.enableMonitor);
                this.inited = 1;
            } else {
                this.inited = 0;
            }
        }
        if (this.inited != 1) {
            return false;
        }
        return true;
    }

    public boolean replaceRegistry() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        try {
            ClassLoader classLoader = View.class.getClassLoader();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ViewUtils.getRenderNodeClassName());
            sb.append("$NoImagePreloadHolder");
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(classLoader, StringBuilderCache.release(sb)).getDeclaredField("sRegistry");
            declaredField.setAccessible(true);
            declaredField.set(null, new RenderNodeNativeAllocationRegistryProxy((NativeAllocationRegistry) declaredField.get(null), View.class.getClassLoader(), 0L, 0L));
            return true;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.v.ViewDestroyMonitor", "replaceRegistry", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            return false;
        }
    }

    public void setDelay(int i) {
        this.delay = i;
    }

    public void setIgnoreInflate(boolean z) {
        this.ignoreInflate = z;
    }

    public void setProvider(InflateInfoProvider inflateInfoProvider) {
        this.provider = inflateInfoProvider;
    }

    public void setSampleRate(int i) {
        this.sampleRate = i;
    }

    public static void onViewDestroy(long j) {
        getInstance().onViewDestroyAsync(j);
    }

    public void addViewDestroyListener(ViewDestroyListener viewDestroyListener) {
        if (viewDestroyListener == null) {
            return;
        }
        this.viewDestroyListeners.add(viewDestroyListener);
        checkInit();
    }

    public void recycleTask(Task task) {
        task.renderNodeRef = null;
        task.inflateInfo = null;
        this.sTaskPool.release(task);
    }

    public void removeViewDestroyListener(ViewDestroyListener viewDestroyListener) {
        if (viewDestroyListener == null) {
            return;
        }
        this.viewDestroyListeners.remove(viewDestroyListener);
    }

    private void onViewDestroyAsync(long j) {
        ViewHandler.getHandler().post(newTask(null, j, TimeUtils.getNow(), null));
    }

    public long registerRenderNode(long j) {
        if (j == 0 || !checkInit() || !ViewNative.nativeRegister(j)) {
            return 0L;
        }
        return j;
    }

    public long registerView(View view) {
        if (view != null && checkInit()) {
            return registerRenderNode(ViewUtils.getRenderNodePtr(view));
        }
        return 0L;
    }

    public void unregisterView(long j) {
        if (j != 0 && checkInit()) {
            ViewNative.nativeUnregister(j);
        }
    }

    public class RenderNodeNativeAllocationRegistryProxy extends NativeAllocationRegistry {
        public final NativeAllocationRegistry impl;

        public Runnable registerNativeAllocation(Object obj, long j) {
            ViewDestroyMonitor.this.notifyViewCreatedAsync(obj, j);
            return this.impl.registerNativeAllocation(obj, j);
        }

        public RenderNodeNativeAllocationRegistryProxy(NativeAllocationRegistry nativeAllocationRegistry, ClassLoader classLoader, long j, long j2) {
            super(classLoader, j, j2);
            this.impl = nativeAllocationRegistry;
        }
    }

    public void onViewDestroyInner(long j, long j2) {
        Iterator<ViewDestroyListener> it = this.viewDestroyListeners.iterator();
        while (it.hasNext()) {
            it.next().onViewDestroy(j, j2);
        }
    }

    public void notifyViewCreatedAsync(Object obj, long j) {
        if (this.ignoreInflate || this.inflateCount.get() == 0) {
            if (this.sampleRate >= 10000 || this.random.nextInt(10000) < this.sampleRate) {
                ViewHandler.getHandler().postDelayed(newTask(obj, j, TimeUtils.getNow(), getExtraInfo()), this.delay);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Task newTask(Object obj, long j, long j2, InflateInfo inflateInfo) {
        Task taskAcquire = this.sTaskPool.acquire();
        WeakReference<Object> weakReference = null;
        Object[] objArr = 0;
        if (taskAcquire == null) {
            taskAcquire = new Task();
        }
        if (obj != null) {
            weakReference = new WeakReference<>(obj);
        }
        taskAcquire.renderNodeRef = weakReference;
        taskAcquire.renderNodePtr = j;
        taskAcquire.timestamp = j2;
        taskAcquire.threadName = ThreadMethodProxy.currentThread().getName();
        taskAcquire.threadId = Process.myTid();
        taskAcquire.inflateInfo = inflateInfo;
        return taskAcquire;
    }

    public void onViewCreatedInner(View view, long j, long j2, String str, int i, InflateInfo inflateInfo) {
        Iterator<ViewDestroyListener> it = this.viewDestroyListeners.iterator();
        while (it.hasNext()) {
            it.next().onViewCreated(view, j, j2, str, i, inflateInfo);
        }
    }
}
