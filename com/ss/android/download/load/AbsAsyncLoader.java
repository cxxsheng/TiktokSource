package com.ss.android.download.load;

import X.AbstractC2295941En7;
import X.C338000D6t;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes46.dex */
public abstract class AbsAsyncLoader<K, T, E, V, R, C, N extends AbstractC2295941En7<K, T, E, V, R, C, N>> implements WeakHandler.IHandler {
    public static final ExecutorService CACHED_EXECUTOR = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool(new SimpleThreadFactory("AsyncLoader-Worker", true));
    public static final AtomicInteger mInstCount = new AtomicInteger();
    public final int mCapacity;
    public final Handler mHandler;
    public N mHead;
    public volatile boolean mInited;
    public final Object mLock;
    public final HashMap<K, N> mMap;
    public final int mMaxWorker;
    public final AtomicBoolean mPaused;
    public ArrayList<N> mScrapNodes;
    public final LinkedList<AbsAsyncLoader<K, T, E, V, R, C, N>.a> mScrapTasks;
    public final AtomicBoolean mStoped;
    public N mTail;
    public volatile int mWorkTag;
    public final String mWorkerName;

    public abstract R doInBackground(K k, T t2, E e);

    public abstract N makeNode();

    public abstract void onLoaded(K k, T t2, E e, C c, R r);

    public boolean isStopped() {
        return this.mStoped.get();
    }

    public int getTaskCount() {
        int size;
        synchronized (this.mLock) {
            size = this.mMap.size();
        }
        return size;
    }

    public void pause() {
        synchronized (this.mLock) {
            this.mPaused.set(true);
        }
    }

    private boolean hasNodeInQueue() {
        if (!this.mStoped.get() && !this.mPaused.get() && this.mHead.LIZIZ != this.mTail) {
            return true;
        }
        return false;
    }

    private void tryInit() {
        if (!this.mInited) {
            this.mHead = (N) getNode();
            N n = (N) getNode();
            this.mTail = n;
            N n2 = this.mHead;
            n2.LIZIZ = n;
            n.LIZ = n2;
            this.mInited = true;
        }
    }

    public N getNode() {
        int size = this.mScrapNodes.size();
        if (size <= 0) {
            return (N) makeNode();
        }
        return this.mScrapNodes.remove(size - 1);
    }

    private N poll() {
        N n;
        if (this.mStoped.get() || this.mPaused.get() || (n = this.mHead.LIZIZ) == this.mTail) {
            return null;
        }
        detach(n);
        n.LIZIZ = null;
        n.LIZ = null;
        return n;
    }

    public void clearQueue() {
        N n;
        N n2;
        synchronized (this.mLock) {
            while (true) {
                n = this.mHead;
                N n3 = n.LIZIZ;
                n2 = this.mTail;
                if (n3 == n2 || n3 == null) {
                    break;
                }
                n3.LIZIZ();
                this.mMap.remove(this.mHead.LIZIZ.LIZJ);
                N n4 = this.mHead;
                n4.LIZIZ = n4.LIZIZ.LIZIZ;
            }
            n.LIZIZ = n2;
            n2.LIZ = n;
        }
    }

    public void invalidate() {
        synchronized (this.mLock) {
            if (!this.mStoped.get()) {
                this.mWorkTag++;
                Iterator<N> it = this.mMap.values().iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ();
                }
                this.mMap.clear();
                N n = this.mHead;
                N n2 = this.mTail;
                n.LIZIZ = n2;
                n2.LIZ = n;
            }
        }
    }

    public void resume() {
        synchronized (this.mLock) {
            if (this.mStoped.get()) {
                return;
            }
            if (this.mPaused.get()) {
                this.mPaused.set(false);
                trySubmitTask();
            }
        }
    }

    public class a implements Runnable {
        public CallbackRunnable _d_p;
        public N a;
        public int b;

        @Override // java.lang.Runnable
        public final void run() {
            R r;
            N n = this.a;
            if (n != null) {
                try {
                    r = (R) AbsAsyncLoader.this.doInBackground(n.LIZJ, n.LIZLLL, n.LJ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.do.loa6.AbsAsyncLoader$Task", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    r = null;
                }
                this.a.LJFF = r;
                Message messageObtainMessage = AbsAsyncLoader.this.mHandler.obtainMessage(1001);
                messageObtainMessage.obj = this;
                messageObtainMessage.arg1 = this.b;
                AbsAsyncLoader.this.mHandler.sendMessage(messageObtainMessage);
                return;
            }
            Message messageObtainMessage2 = AbsAsyncLoader.this.mHandler.obtainMessage(1002);
            messageObtainMessage2.obj = this;
            AbsAsyncLoader.this.mHandler.sendMessage(messageObtainMessage2);
        }

        public a() {
        }
    }

    private void trySubmitTask() {
        AbsAsyncLoader<K, T, E, V, R, C, N>.a aVarPoll;
        synchronized (this.mLock) {
            while (hasNodeInQueue()) {
                try {
                    aVarPoll = this.mScrapTasks.poll();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.do.loa6.AbsAsyncLoader", "trySubmitTask", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (aVarPoll != null) {
                    N n = (N) poll();
                    if (n == null) {
                        this.mScrapTasks.add(aVarPoll);
                        return;
                    } else {
                        aVarPoll.b = this.mWorkTag;
                        aVarPoll.a = n;
                        CACHED_EXECUTOR.submit(aVarPoll);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public void stop() {
        synchronized (this.mLock) {
            if (!this.mStoped.get()) {
                mInstCount.decrementAndGet();
                this.mStoped.set(true);
                Iterator<N> it = this.mMap.values().iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ();
                }
                this.mMap.clear();
                N n = this.mHead;
                N n2 = this.mTail;
                n.LIZIZ = n2;
                n2.LIZ = n;
            }
        }
        QmiHandler.removeMessages2(this.mHandler, 1001);
    }

    public void loadData(List<C338000D6t<K, T, E, V>> list) {
        loadData(list, false);
    }

    private void detach(N n) {
        N n2 = n.LIZ;
        n2.LIZIZ = n.LIZIZ;
        n.LIZIZ.LIZ = n2;
    }

    public boolean isInQueue(String str) {
        synchronized (this.mLock) {
            boolean z = true;
            if (this.mStoped.get()) {
                return true;
            }
            if (this.mMap.get(str) == null) {
                z = false;
            }
            return z;
        }
    }

    public void recycleNode(N n) {
        if (n != null) {
            n.LIZJ = null;
            n.LIZ = null;
            n.LIZIZ = null;
            n.LJ = null;
            n.LIZLLL = null;
            n.LJFF = null;
            n.LIZIZ();
            if (this.mScrapNodes.size() < 50) {
                this.mScrapNodes.add(n);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        AbsAsyncLoader<K, T, E, V, R, C, N>.a aVar;
        N n;
        int i = message.what;
        if ((i != 1001 && i != 1002) || (aVar = (a) message.obj) == null) {
            return;
        }
        synchronized (this.mLock) {
            if (message.what == 1001) {
                n = aVar.a;
            } else {
                n = null;
            }
            aVar.a = null;
            aVar.b = 0;
            this.mScrapTasks.add(aVar);
            if (n != null) {
                if (!this.mStoped.get() && message.arg1 == this.mWorkTag) {
                    this.mMap.remove(n.LIZJ);
                }
                onLoaded(n.LIZJ, n.LIZLLL, n.LJ, n.LIZJ(), n.LJFF);
                recycleNode(n);
            }
        }
        trySubmitTask();
    }

    private void attach(N n, N n2) {
        N n3 = n.LIZIZ;
        n2.LIZIZ = n3;
        n2.LIZ = n;
        n3.LIZ = n2;
        n.LIZIZ = n2;
    }

    public void cancelTask(K k, V v) {
        if (k == null) {
            return;
        }
        synchronized (this.mLock) {
            if (this.mStoped.get()) {
                return;
            }
            N n = this.mMap.get(k);
            if (n == null) {
                return;
            }
            n.LJ();
            if (!n.LIZLLL()) {
                return;
            }
            if (n.LIZIZ != null && n.LIZ != null) {
                detach(n);
                this.mMap.remove(k);
                recycleNode(n);
            }
        }
    }

    public void loadData(List<C338000D6t<K, T, E, V>> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            synchronized (this.mLock) {
                if (this.mStoped.get()) {
                    return;
                }
                if (z) {
                    for (C338000D6t<K, T, E, V> c338000D6t : list) {
                    }
                } else {
                    ListIterator<C338000D6t<K, T, E, V>> listIterator = list.listIterator(list.size());
                    while (listIterator.hasPrevious()) {
                        listIterator.previous();
                    }
                }
                trySubmitTask();
            }
        }
    }

    public AbsAsyncLoader(int i, int i2, String str) {
        this(i, i2, str, false);
    }

    private void addTask(K k, T t2, E e, V v) {
        addTask(k, t2, e, v, false);
    }

    public void loadData(K k, T t2, E e, V v) {
        if (k == null) {
            return;
        }
        synchronized (this.mLock) {
            if (this.mStoped.get()) {
                return;
            }
            addTask(k, t2, e, v);
            trySubmitTask();
        }
    }

    public AbsAsyncLoader(int i, int i2, String str, boolean z) {
        this.mLock = new Object();
        int i3 = 0;
        this.mInited = false;
        this.mScrapTasks = new LinkedList<>();
        this.mScrapNodes = new ArrayList<>();
        if (i2 >= 1) {
            this.mCapacity = i <= i2 ? i2 + 1 : i;
            this.mMaxWorker = i2;
            this.mWorkerName = str;
            this.mWorkTag = 1;
            this.mStoped = new AtomicBoolean();
            this.mPaused = new AtomicBoolean();
            this.mMap = new HashMap<>();
            tryInit();
            if (z) {
                WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
                QmiHandler.setName2(weakHandler, "AbsAsyncLoader_<init>_mHandler");
                this.mHandler = weakHandler;
            } else {
                WeakHandler weakHandler2 = new WeakHandler(this);
                QmiHandler.setName2(weakHandler2, "AbsAsyncLoader_<init>_mHandler");
                this.mHandler = weakHandler2;
            }
            do {
                this.mScrapTasks.add(new a());
                i3++;
            } while (i3 < i2);
            return;
        }
        throw new IllegalArgumentException("maxWorker must be great than 1");
    }

    private void addTask(K k, T t2, E e, V v, boolean z) {
        N n;
        N n2 = this.mMap.get(k);
        if (n2 != null) {
            if (v != null) {
                n2.LIZ();
            }
            if (n2.LIZIZ != null && (n = n2.LIZ) != null && !z && n != this.mHead) {
                detach(n2);
                attach(this.mHead, n2);
                return;
            }
            return;
        }
        if (z && this.mMap.size() > this.mCapacity) {
            return;
        }
        AbstractC2295941En7 node = getNode();
        node.LIZJ = k;
        node.LIZLLL = t2;
        if (v != null) {
            node.LIZ();
        }
        node.LJ = e;
        if (z) {
            attach(this.mTail.LIZ, node);
        } else {
            attach(this.mHead, node);
        }
        this.mMap.put(k, node);
        if (this.mMap.size() <= this.mCapacity) {
            return;
        }
        this.mMap.remove(this.mTail.LIZ.LIZJ);
        N n3 = this.mTail.LIZ;
        detach(n3);
        recycleNode(n3);
    }
}
