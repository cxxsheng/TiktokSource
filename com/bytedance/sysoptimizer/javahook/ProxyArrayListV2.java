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
import com.bytedance.sysoptimizer.javahook.ProxyArrayListV2;
import com.bytedance.sysoptimizer.perflock.DoubleReflectUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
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
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

/* loaded from: classes21.dex */
public class ProxyArrayListV2<E> extends ArrayList<E> {
    public static final ArrayDeque<RemoveInfo> infos = new ArrayDeque<>(8);
    public static final ConcurrentHashMap<Object, Thread> sObjTouchThreadMap = new ConcurrentHashMap<>();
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

    public void finalize() throws Throwable {
        super.finalize();
    }

    public static void init() {
        System.out.println("");
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        checkThread();
        super.clear();
    }

    @Override // java.util.ArrayList
    public Object clone() {
        checkThread();
        return super.clone();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        checkThread();
        return super.isEmpty();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator() {
        checkThread();
        return super.listIterator();
    }

    @Override // java.util.Collection
    public Stream<E> parallelStream() {
        checkThread();
        return super.parallelStream();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        checkThread();
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.Collection, java.lang.Iterable, java.util.List
    public Spliterator<E> spliterator() {
        checkThread();
        return super.spliterator();
    }

    @Override // java.util.Collection
    public Stream<E> stream() {
        checkThread();
        return super.stream();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        checkThread();
        return super.toArray();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        checkThread();
        return super.toString();
    }

    @Override // java.util.ArrayList
    public void trimToSize() {
        checkThread();
        super.trimToSize();
    }

    private void checkThread() {
        sObjTouchThreadMap.get(this);
        ThreadMethodProxy.currentThread();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        checkThread();
        return new ProxyIterator(super.iterator());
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
            ICrashCallback iCrashCallback = new ICrashCallback() { // from class: X.0jFD
                @Override // com.bytedance.crash.ICrashCallback
                public final void onCrash(CrashType crashType, String str, Thread thread) {
                    ProxyArrayListV2.lambda$initHook$1(crashType, str, thread);
                }
            };
            Npth.registerCrashCallback(iCrashCallback, CrashType.JAVA);
            Npth.registerCrashCallback(iCrashCallback, CrashType.LAUNCH);
            HashMap map = new HashMap();
            map.put("ProxyArrayListV2Remove", ProfileManager.VERSION);
            Npth.addTags(map);
            AHook.getCallback().e("ProxyArrayListV2", "initHook");
        }
    }

    public static class RemoveInfo {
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
            sb.append("\ndesc: ");
            sb.append(this.desc);
            sb.append("\nstack: ");
            sb.append(Log.getStackTraceString(this.stack));
            return StringBuilderCache.release(sb);
        }

        public static String format(long j) {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(Long.valueOf(j));
        }
    }

    public void ProxyArrayListV2Constructor() throws Throwable {
        Class<?> cls = getClass();
        Field field = DoubleReflectUtils.getField(Class.class, "accessFlags");
        field.setAccessible(true);
        int iIntValue = ((Integer) field.get(cls)).intValue();
        AHook.nDumpClz(cls);
        if ((iIntValue & Integer.MIN_VALUE) != 0) {
            AHook.ICallback callback = AHook.getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isFinalizable Class 1 ");
            sb.append(cls);
            callback.e("ProxyArrayListV2", StringBuilderCache.release(sb));
        }
        field.set(cls, Integer.valueOf(iIntValue | Integer.MIN_VALUE));
        int iIntValue2 = ((Integer) field.get(cls)).intValue();
        AHook.nDumpClz(cls);
        if ((iIntValue2 & Integer.MIN_VALUE) != 0) {
            AHook.ICallback callback2 = AHook.getCallback();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isFinalizable Class 2 ");
            sb2.append(cls);
            callback2.e("ProxyArrayListV2", StringBuilderCache.release(sb2));
        }
        Field field2 = DoubleReflectUtils.getField(Object.class, "shadow$_klass_");
        field2.setAccessible(true);
        field2.set(this, ProxyArrayListV2.class);
        AHook.callOrigin("java.util.ArrayList()V", this, new Object[0]);
        sObjTouchThreadMap.put(this, ThreadMethodProxy.currentThread());
    }

    public ProxyArrayListV2(int i) {
        super(i);
    }

    public ProxyArrayListV2(Collection<? extends E> collection) {
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> collection) {
        checkThread();
        return super.addAll(collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        checkThread();
        return super.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean containsAll(Collection<?> collection) {
        checkThread();
        return super.containsAll(collection);
    }

    @Override // java.util.ArrayList
    public void ensureCapacity(int i) {
        checkThread();
        super.ensureCapacity(i);
    }

    @Override // java.util.ArrayList, java.lang.Iterable
    public void forEach(Consumer<? super E> consumer) {
        checkThread();
        super.forEach(consumer);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public E get(int i) {
        checkThread();
        return (E) super.get(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        checkThread();
        return super.indexOf(obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        checkThread();
        return super.lastIndexOf(obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public E remove(int i) {
        checkThread();
        return (E) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        checkThread();
        return super.removeAll(collection);
    }

    @Override // java.util.ArrayList, java.util.Collection
    public boolean removeIf(Predicate<? super E> predicate) {
        checkThread();
        return super.removeIf(predicate);
    }

    @Override // java.util.ArrayList, java.util.List
    public void replaceAll(UnaryOperator<E> unaryOperator) {
        checkThread();
        super.replaceAll(unaryOperator);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> collection) {
        checkThread();
        return super.retainAll(collection);
    }

    @Override // java.util.ArrayList, java.util.List
    public void sort(Comparator<? super E> comparator) {
        checkThread();
        super.sort(comparator);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e) {
        checkThread();
        return super.add(e);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int i) {
        checkThread();
        return super.listIterator(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        checkThread();
        return (T[]) super.toArray(tArr);
    }

    public static /* synthetic */ Map lambda$null$0(CrashType crashType) {
        HashMap map = new HashMap();
        String info = getInfo();
        AHook.getCallback().e("ProxyArrayListV2", info);
        map.put("ProxyArrayListV2Remove", info);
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

    public static String toString1(Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj.getClass().getName());
        sb.append("@");
        sb.append(Integer.toHexString(obj.hashCode()));
        return StringBuilderCache.release(sb);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        checkThread();
        RemoveInfo removeInfo = new RemoveInfo();
        traceInfo(removeInfo);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(toString1(this));
        sb.append(" remove : o = [");
        sb.append(obj);
        sb.append("]");
        removeInfo.desc = StringBuilderCache.release(sb);
        return super.remove(obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i, E e) {
        checkThread();
        super.add(i, e);
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public void removeRange(int i, int i2) {
        checkThread();
        super.removeRange(i, i2);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public E set(int i, E e) {
        checkThread();
        return (E) super.set(i, e);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public List<E> subList(int i, int i2) {
        checkThread();
        return super.subList(i, i2);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends E> collection) {
        checkThread();
        return super.addAll(i, collection);
    }

    public static /* synthetic */ void lambda$initHook$1(CrashType crashType, String str, Thread thread) {
        if (str != null && str.contains("java.util.ConcurrentModificationException") && str.contains("java.util.ArrayList$Itr.next")) {
            AttachUserData attachUserData = new AttachUserData() { // from class: X.0jFC
                @Override // com.bytedance.crash.AttachUserData
                public final Map getUserData(CrashType crashType2) {
                    return ProxyArrayListV2.lambda$null$0(crashType2);
                }
            };
            Npth.addAttachLongUserData(attachUserData, CrashType.JAVA);
            Npth.addAttachLongUserData(attachUserData, CrashType.LAUNCH);
        }
    }
}
