package com.ss.android.ugc.aweme.publish;

import X.C545560LLb;
import X.RunnableC751470TTa;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class SerialTaskExecutor implements Executor {
    public final Executor a;
    public final ArrayDeque<RunnableC751470TTa> b;
    public volatile RunnableC751470TTa c;

    public SerialTaskExecutor() {
        this(0);
    }

    public synchronized void LIZIZ() {
        if (this.c == null) {
            RunnableC751470TTa runnableC751470TTaPoll = this.b.poll();
            this.c = runnableC751470TTaPoll;
            if (runnableC751470TTaPoll != null) {
                C545560LLb c545560LLb = C545560LLb.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("task polled: ");
                sb.append(this.c);
                c545560LLb.LJIIJJI("SerialTaskExecutor", StringBuilderCache.release(sb));
                LIZ();
                this.a.execute(this.c);
            }
        }
    }

    public final void LIZ() {
        ArrayList arrayList;
        Runnable runnable;
        synchronized (this) {
            arrayList = new ArrayList();
            RunnableC751470TTa runnableC751470TTa = this.c;
            if (runnableC751470TTa != null && (runnable = runnableC751470TTa.a) != null) {
                arrayList.add(runnable);
            }
            Iterator<RunnableC751470TTa> it = this.b.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().a);
            }
        }
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" \n************** Task Queue size: ");
        sb.append(arrayList.size());
        sb.append(" **************\n\t");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.withIndex(arrayList), "\n\t", null, null, 0, null, (SerialTaskExecutor$logQueue$1) new Function1<IndexedValue<? extends Runnable>, CharSequence>() { // from class: com.ss.android.ugc.aweme.publish.SerialTaskExecutor$logQueue$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(IndexedValue<? extends Runnable> indexedValue) {
                IndexedValue<? extends Runnable> it2 = indexedValue;
                Intrinsics.checkNotNullParameter(it2, "it");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(it2.getIndex());
                sb2.append(": ");
                sb2.append(it2.getValue());
                return StringBuilderCache.release(sb2);
            }
        }, 30, null));
        sb.append("\n*************************************************");
        c545560LLb.LJIIJJI("SerialTaskExecutor", StringBuilderCache.release(sb));
    }

    public SerialTaskExecutor(int i) {
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL);
        builderNewBuilder.LIZIZ = "SerialTaskExecutor";
        ExecutorService executor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.a = executor;
        this.b = new ArrayDeque<>();
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("execute task: ");
        sb.append(task);
        c545560LLb.LJIIJJI("SerialTaskExecutor", StringBuilderCache.release(sb));
        this.b.offer(new RunnableC751470TTa(task, new ALambdaS849S0100000_18(this, 31)));
        LIZIZ();
    }
}
