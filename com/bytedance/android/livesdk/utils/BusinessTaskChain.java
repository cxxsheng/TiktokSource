package com.bytedance.android.livesdk.utils;

import X.C0BUR;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class BusinessTaskChain {
    public static final Companion Companion = new Companion();
    public static final HashMap<Object, ArrayList<WeakReference<C0BUR<?>>>> LIZ = new HashMap<>();

    @JvmStatic
    public static final void clear() {
        Companion.clear();
    }

    public static final class TaskChain<T> implements C0BUR<T> {
        public final T LIZ;
        public ArrayList<WeakReference<C0BUR<T>>> LIZIZ;
        public Object LIZJ;

        public final Object getParam() {
            return this.LIZJ;
        }

        public final boolean process() {
            return LIZ(this.LIZ, this);
        }

        public final void setParam(Object obj) {
            this.LIZJ = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public TaskChain(Object obj, ArrayList arrayList) {
            this.LIZ = obj;
            this.LIZIZ = arrayList;
        }

        @Override // X.C0BUR
        public final boolean LIZ(T t2, TaskChain<T> taskChain) {
            Intrinsics.checkNotNullParameter(taskChain, "taskChain");
            ArrayList<WeakReference<C0BUR<T>>> arrayList = this.LIZIZ;
            boolean z = false;
            if (arrayList != null && !arrayList.isEmpty()) {
                ArrayList<WeakReference<C0BUR<T>>> arrayList2 = this.LIZIZ;
                if (arrayList2 == null) {
                    return false;
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator<WeakReference<C0BUR<T>>> it = arrayList2.iterator();
                while (it.hasNext()) {
                    WeakReference<C0BUR<T>> next = it.next();
                    if (next.get() != null) {
                        arrayList3.add(next);
                    }
                }
                if (arrayList3.isEmpty()) {
                    return false;
                }
                arrayList2.clear();
                arrayList2.addAll(arrayList3);
                this.LIZIZ = arrayList2;
                Iterator<WeakReference<C0BUR<T>>> it2 = arrayList2.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    C0BUR c0bur = (C0BUR) it2.next().get();
                    if (c0bur != null) {
                        if (!c0bur.LIZ(t2, this)) {
                            it2.remove();
                        } else {
                            z = true;
                        }
                    }
                }
            }
            return z;
        }
    }

    public static final class Companion {
        @JvmStatic
        public final void clear() {
            BusinessTaskChain.LIZ.clear();
        }

        public final <T> TaskChain<T> postTask(T key, Function1<? super T, Unit> function1) {
            Intrinsics.checkNotNullParameter(key, "key");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("postTask：");
            sb.append(key);
            ALogger.i("BusinessTaskChain", StringBuilderCache.release(sb));
            HashMap<Object, ArrayList<WeakReference<C0BUR<?>>>> map = BusinessTaskChain.LIZ;
            ArrayList<WeakReference<C0BUR<?>>> arrayList = map.get(key);
            if (arrayList == null) {
                arrayList = map.get(key.getClass());
            }
            if (!(arrayList instanceof ArrayList) || arrayList == null || arrayList.isEmpty()) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("postTask：");
            sb2.append(key);
            sb2.append(",has handlers:");
            sb2.append(arrayList.size());
            ALogger.i("BusinessTaskChain", StringBuilderCache.release(sb2));
            if (function1 != null) {
                new WeakReference(function1);
            }
            return new TaskChain<>(key, arrayList2);
        }
    }
}
