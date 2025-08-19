package com.bytedance.im.core.internal.task.db;

import X.InterfaceC20424114pA;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.utils.TraceLogParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DbTask<T> extends MultiInstanceBaseObject implements Runnable, Comparable<DbTask<?>> {
    public static final Companion j = new Companion();
    public static final ThreadLocal<String> k = new ThreadLocal<>();
    public static final ThreadLocal<Boolean> l = new ThreadLocal<>();

    /* renamed from: m, reason: collision with root package name */
    public static final ThreadLocal<Boolean> f7856m = new ThreadLocal<>();
    public CallbackRunnable _d_p;
    public final DbExePriority a;
    public final String b;
    public final long c;
    public final InterfaceC20424114pA d;
    public final T e;
    public final ITaskRunnable<T> f;
    public final ITaskCallback<T> g;
    public final TraceLogParams h;
    public final String i;

    @JvmStatic
    public static final void i3() {
        j.getClass();
        Companion.LIZ();
    }

    public static final class Companion {
        @JvmStatic
        public static void LIZ() {
            DbTask.f7856m.remove();
        }
    }

    @JvmStatic
    public static final void g3() {
        j.getClass();
        l.set(Boolean.TRUE);
    }

    @JvmStatic
    public static final void h3() {
        j.getClass();
        l.remove();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DbTask[");
        sb.append(this.i);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((ThreadControlExecutor) this.d).e) {
            logw("DbTask " + this.b + " executor released " + this.d);
        }
        TraceLogParams.LIZLLL.getClass();
        TraceLogParams.Companion.LIZ().set(this.h);
        T tLJLJLLL = this.e;
        try {
            tLJLJLLL = this.f.LJLJLLL();
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(DbTask<?> dbTask) {
        DbTask<?> dbTask2 = dbTask;
        if (dbTask2 == null) {
            return -1;
        }
        int index = this.a.getIndex() - dbTask2.a.getIndex();
        if (index != 0) {
            return index;
        }
        return (int) (this.c - dbTask2.c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DbTask(IMSdkContext context, DbExePriority priority, String name, long j2, InterfaceC20424114pA executor, T t2, ITaskRunnable<T> runnable, ITaskCallback<T> callback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = priority;
        this.b = name;
        this.c = j2;
        this.d = executor;
        this.e = t2;
        this.f = runnable;
        this.g = callback;
        TraceLogParams.LIZLLL.getClass();
        this.h = (TraceLogParams) TraceLogParams.Companion.LIZ().get();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name);
        sb.append('_');
        sb.append(j2);
        sb.append('_');
        sb.append(priority);
        this.i = StringBuilderCache.release(sb);
    }
}
