package com.bytedance.sysoptimizer.javahook;

import android.os.Process;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sysoptimizer.javahook.AHook;
import com.bytedance.sysoptimizer.javahook.ProxyArrayListV3;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Spliterator;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

/* loaded from: classes21.dex */
public class ProxyArrayListV3<E> extends ArrayList<E> {
    public static final ArrayDeque<RemoveInfo> infos = new ArrayDeque<>(8);
    public static final ConcurrentHashMap<Integer, ThreadInfo> sObjTouchThreadMap = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, Vector<RemoveInfo>> sObjTouchThreadMap2 = new ConcurrentHashMap<>();
    public static volatile Thread sLogThread = null;
    public static final AtomicBoolean needRegisterHook = new AtomicBoolean(true);

    public class ProxyIterator implements Iterator<E> {
        public final Iterator<E> origin;

        public void finalize() throws Throwable {
            super.finalize();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.origin.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            return this.origin.next();
        }

        public ProxyIterator(Iterator<E> it) {
            this.origin = it;
        }
    }

    public static class ThreadInfo {
        public Thread readThread;
        public Throwable writeStack;
        public Thread writeThread;
        public long writeTime;

        public ThreadInfo() {
        }

        public synchronized Thread getReadThread() {
            return this.readThread;
        }

        public synchronized Throwable getWriteStack() {
            return this.writeStack;
        }

        public synchronized Thread getWriteThread() {
            return this.writeThread;
        }

        public synchronized long getWriteTime() {
            return this.writeTime;
        }

        public synchronized void setReadThread(Thread thread) {
            this.readThread = thread;
        }

        public synchronized void setWriteStack(Throwable th) {
            this.writeStack = th;
        }

        public synchronized void setWriteThread(Thread thread) {
            this.writeThread = thread;
        }

        public synchronized void setWriteTime(long j) {
            this.writeTime = j;
        }
    }

    private int key() {
        return System.identityHashCode(this);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        checkThread(true);
        super.clear();
    }

    @Override // java.util.ArrayList
    public void trimToSize() {
        checkThread(true);
        super.trimToSize();
    }

    @Override // java.util.ArrayList
    public Object clone() {
        checkThread(false);
        return super.clone();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        checkThread(false);
        return super.isEmpty();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        checkThread(false);
        return new ProxyIterator(super.iterator());
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator() {
        checkThread(false);
        return super.listIterator();
    }

    @Override // java.util.Collection
    public Stream<E> parallelStream() {
        checkThread(false);
        return super.parallelStream();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        checkThread(false);
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.Collection, java.lang.Iterable, java.util.List
    public Spliterator<E> spliterator() {
        checkThread(false);
        return super.spliterator();
    }

    @Override // java.util.Collection
    public Stream<E> stream() {
        checkThread(false);
        return super.stream();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        checkThread(false);
        return super.toArray();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        checkThread(false);
        return super.toString();
    }

    public static String getInfo() {
        StringBuilder sb = new StringBuilder();
        synchronized (infos) {
            int i = 0;
            while (true) {
                RemoveInfo removeInfoPollLast = infos.pollLast();
                if (removeInfoPollLast != null) {
                    sb.append("#");
                    sb.append(i);
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(removeInfoPollLast);
                    sb.append("\n\n");
                    i++;
                }
            }
        }
        return sb.toString();
    }

    public static void initHook() {
        if (needRegisterHook.getAndSet(false)) {
            ICrashCallback iCrashCallback = new ICrashCallback() { // from class: X.0jFE
                @Override // com.bytedance.crash.ICrashCallback
                public final void onCrash(CrashType crashType, String str, Thread thread) {
                    ProxyArrayListV3.lambda$initHook$1(crashType, str, thread);
                }
            };
            Npth.registerCrashCallback(iCrashCallback, CrashType.JAVA);
            Npth.registerCrashCallback(iCrashCallback, CrashType.LAUNCH);
            HashMap map = new HashMap();
            map.put("ProxyArrayListV3Remove", ProfileManager.VERSION);
            Npth.addTags(map);
            AHook.getCallback().e("ProxyArrayListV3", "initHook");
        }
    }

    public static class RemoveInfo {
        public static final DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        public String desc;
        public final long time = System.currentTimeMillis();
        public final int tid = Process.myTid();
        public final String threadName = ThreadMethodProxy.currentThread().getName();
        public final Throwable stack = new Throwable();

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("time: ");
            sb.append(format(this.time));
            sb.append(", tid: ");
            sb.append(this.tid);
            sb.append(", thread: ");
            sb.append(this.threadName);
            sb.append(" desc: ");
            sb.append(this.desc);
            sb.append(" stack: ");
            sb.append(Log.getStackTraceString(this.stack));
            return StringBuilderCache.release(sb);
        }

        public static String format(long j) {
            return dateFormat.format(Long.valueOf(j));
        }
    }

    public void finalize() throws Throwable {
        int iKey = key();
        sObjTouchThreadMap.remove(Integer.valueOf(iKey));
        Vector<RemoveInfo> vectorRemove = sObjTouchThreadMap2.remove(Integer.valueOf(iKey));
        if (vectorRemove != null) {
            Iterator<RemoveInfo> it = vectorRemove.iterator();
            int i = 0;
            while (it.hasNext()) {
                RemoveInfo next = it.next();
                AHook.ICallback callback = AHook.getCallback();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("object ");
                sb.append(iKey);
                sb.append(" finalize() index ");
                sb.append(i);
                sb.append(", ");
                sb.append(next.toString());
                callback.d("ProxyArrayListV3", StringBuilderCache.release(sb));
                i++;
            }
        }
        super.finalize();
    }

    @Override // java.util.ArrayList
    public void ensureCapacity(int i) {
        checkThread(true);
        super.ensureCapacity(i);
    }

    @Override // java.util.ArrayList, java.lang.Iterable
    public void forEach(Consumer<? super E> consumer) {
        checkThread(false);
        super.forEach(consumer);
    }

    @Override // java.util.ArrayList, java.util.List
    public void replaceAll(UnaryOperator<E> unaryOperator) {
        checkThread(true);
        super.replaceAll(unaryOperator);
    }

    @Override // java.util.ArrayList, java.util.List
    public void sort(Comparator<? super E> comparator) {
        checkThread(true);
        super.sort(comparator);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        checkThread(false);
        return super.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean containsAll(Collection<?> collection) {
        checkThread(false);
        return super.containsAll(collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public E get(int i) {
        checkThread(false);
        return (E) super.get(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        checkThread(false);
        return super.indexOf(obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        checkThread(false);
        return super.lastIndexOf(obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public E remove(int i) {
        checkThread(true);
        return (E) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        checkThread(true);
        return super.removeAll(collection);
    }

    @Override // java.util.ArrayList, java.util.Collection
    public boolean removeIf(Predicate<? super E> predicate) {
        checkThread(true);
        return super.removeIf(predicate);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> collection) {
        checkThread(false);
        return super.retainAll(collection);
    }

    public static /* synthetic */ Map lambda$null$0(CrashType crashType) {
        HashMap map = new HashMap();
        String info = getInfo();
        AHook.getCallback().e("ProxyArrayListV3", info);
        map.put("ProxyArrayListV3Remove", info);
        return map;
    }

    public static void traceInfo(RemoveInfo removeInfo) {
        ArrayDeque<RemoveInfo> arrayDeque = infos;
        synchronized (arrayDeque) {
            if (arrayDeque.size() >= 8) {
                arrayDeque.pollFirst();
            }
            arrayDeque.addLast(removeInfo);
        }
        initHook();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> collection) {
        checkThread(true);
        return super.addAll(collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int i) {
        checkThread(false);
        return super.listIterator(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        checkThread(true);
        return super.remove(obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        checkThread(false);
        return (T[]) super.toArray(tArr);
    }

    public static String toString1(Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj.getClass().getName());
        sb.append("@");
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        return StringBuilderCache.release(sb);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e) {
        if (sLogThread != null && sLogThread == ThreadMethodProxy.currentThread()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(key());
            sb.append(" add() called with: e = [");
            sb.append(e);
            sb.append("]");
            AHook.getCallback().e("ProxyArrayListV3", StringBuilderCache.release(sb), new Throwable());
        }
        checkThread(true);
        return super.add(e);
    }

    private void checkThread(boolean z) {
        String str;
        int iKey = key();
        ConcurrentHashMap<Integer, ThreadInfo> concurrentHashMap = sObjTouchThreadMap;
        ThreadInfo threadInfo = concurrentHashMap.get(Integer.valueOf(iKey));
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        if (threadInfo == null) {
            ThreadInfo threadInfo2 = new ThreadInfo();
            if (z) {
                threadInfo2.setWriteTime(System.currentTimeMillis());
                threadInfo2.setWriteThread(threadCurrentThread);
                threadInfo2.setWriteStack(new Throwable());
            } else {
                threadInfo2.setReadThread(threadCurrentThread);
            }
            concurrentHashMap.put(Integer.valueOf(iKey), threadInfo2);
        } else {
            Thread writeThread = threadInfo.getWriteThread();
            Thread readThread = threadInfo.getReadThread();
            if (z) {
                if (writeThread != null && threadCurrentThread != writeThread) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iKey);
                    sb.append(" expect ");
                    sb.append(RemoveInfo.format(threadInfo.getWriteTime()));
                    sb.append(" writeThread ");
                    sb.append(writeThread);
                    sb.append(",but actual currentThread ");
                    sb.append(threadCurrentThread);
                    AHook.getCallback().e("ProxyArrayListV3", "checkThread", new IllegalStateException(StringBuilderCache.release(sb), threadInfo.getWriteStack()));
                }
                if (readThread != null && threadCurrentThread != readThread) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(iKey);
                    sb2.append(" expect readThread ");
                    sb2.append(readThread);
                    sb2.append(",but actual currentThread ");
                    sb2.append(threadCurrentThread);
                    AHook.getCallback().e("ProxyArrayListV3", "checkThread", new IllegalStateException(StringBuilderCache.release(sb2)));
                }
                threadInfo.setWriteTime(System.currentTimeMillis());
                threadInfo.setWriteThread(threadCurrentThread);
                threadInfo.setWriteStack(new Throwable());
            } else {
                if (writeThread != null && threadCurrentThread != writeThread) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(iKey);
                    sb3.append(" expect ");
                    sb3.append(RemoveInfo.format(threadInfo.getWriteTime()));
                    sb3.append(" writeThread ");
                    sb3.append(writeThread);
                    sb3.append(",but actual currentThread ");
                    sb3.append(threadCurrentThread);
                    AHook.getCallback().e("ProxyArrayListV3", "checkThread", new IllegalStateException(StringBuilderCache.release(sb3), threadInfo.getWriteStack()));
                }
                threadInfo.setReadThread(threadCurrentThread);
            }
        }
        ConcurrentHashMap<Integer, Vector<RemoveInfo>> concurrentHashMap2 = sObjTouchThreadMap2;
        Vector<RemoveInfo> vector = concurrentHashMap2.get(Integer.valueOf(iKey));
        if (vector == null) {
            vector = new Vector<>();
            concurrentHashMap2.put(Integer.valueOf(iKey), vector);
        }
        RemoveInfo removeInfo = new RemoveInfo();
        vector.add(removeInfo);
        if (z) {
            str = " write ";
        } else {
            str = " read ";
        }
        removeInfo.desc = str;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i, E e) {
        checkThread(true);
        super.add(i, e);
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public void removeRange(int i, int i2) {
        checkThread(true);
        super.removeRange(i, i2);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends E> collection) {
        checkThread(true);
        return super.addAll(i, collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public E set(int i, E e) {
        checkThread(true);
        return (E) super.set(i, e);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public List<E> subList(int i, int i2) {
        checkThread(false);
        return super.subList(i, i2);
    }

    public static /* synthetic */ void lambda$initHook$1(CrashType crashType, String str, Thread thread) {
        if (str != null && str.contains("java.util.ConcurrentModificationException") && str.contains("java.util.ArrayList$Itr.next")) {
            AttachUserData attachUserData = new AttachUserData() { // from class: X.0jFF
                @Override // com.bytedance.crash.AttachUserData
                public final Map getUserData(CrashType crashType2) {
                    return ProxyArrayListV3.lambda$null$0(crashType2);
                }
            };
            Npth.addAttachLongUserData(attachUserData, CrashType.JAVA);
            Npth.addAttachLongUserData(attachUserData, CrashType.LAUNCH);
        }
    }
}
