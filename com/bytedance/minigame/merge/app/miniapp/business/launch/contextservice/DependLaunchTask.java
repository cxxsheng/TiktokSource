package com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class DependLaunchTask implements Runnable {
    public static final Companion Companion = new Companion();
    public CallbackRunnable _d_p;
    public Condition condition;
    public final AtomicInteger counter;
    public final List<String> dependencies;
    public final String tag;

    public static final class Companion {
    }

    public final Condition getCondition() {
        return this.condition;
    }

    public final AtomicInteger getCounter() {
        return this.counter;
    }

    public final List<String> getDependencies() {
        return this.dependencies;
    }

    public final String getTag() {
        return this.tag;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tag: ");
        sb.append(this.tag);
        sb.append(", depend: ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.dependencies, null, null, null, 0, null, null, 63, null));
        sb.append(", current: ");
        sb.append(this.counter);
        sb.append(", sync: ");
        if (this.condition != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        return StringBuilderCache.release(sb);
    }

    public final void setCondition(Condition condition) {
        this.condition = condition;
    }

    public DependLaunchTask(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.counter = new AtomicInteger(0);
        this.tag = tag;
        this.dependencies = CollectionsKt__CollectionsKt.emptyList();
    }

    public DependLaunchTask(String tag, String dependency) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        this.counter = new AtomicInteger(0);
        this.tag = tag;
        this.dependencies = CollectionsKt__CollectionsJVMKt.listOf(dependency);
    }

    public DependLaunchTask(String tag, List<String> dependencies) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        this.counter = new AtomicInteger(0);
        this.tag = tag;
        this.dependencies = dependencies;
    }
}
