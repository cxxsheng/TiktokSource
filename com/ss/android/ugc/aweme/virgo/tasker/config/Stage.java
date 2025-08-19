package com.ss.android.ugc.aweme.virgo.tasker.config;

import X.C2336801GSl;
import X.InterfaceC2336721GSd;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.virgo.tasker.utils.TaskerTrackManager;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class Stage {
    public final ConcurrentLinkedQueue<InterfaceC2336721GSd> LIZ = new ConcurrentLinkedQueue<>();

    public final List<InterfaceC2336721GSd> LIZ() {
        ConcurrentLinkedQueue<InterfaceC2336721GSd> concurrentLinkedQueue = this.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC2336721GSd> it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            InterfaceC2336721GSd next = it.next();
            InterfaceC2336721GSd interfaceC2336721GSd = next;
            Intrinsics.checkNotNull(interfaceC2336721GSd);
            if (C2336801GSl.LIZ(interfaceC2336721GSd)) {
                arrayList.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(arrayList), ComparisonsKt__ComparisonsKt.compareBy(AFLambdaS411S0000000_51.get$arr$(120), AFLambdaS411S0000000_51.get$arr$(BuildConfig.VERSION_CODE)));
    }

    public final boolean LIZIZ(InterfaceC2336721GSd task) {
        InterfaceC2336721GSd next;
        boolean zRemove;
        Intrinsics.checkNotNullParameter(task, "task");
        Iterator<InterfaceC2336721GSd> it = this.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.key(), task.key())) {
                    if (next != null) {
                        zRemove = this.LIZ.remove(next);
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        zRemove = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove: ");
        sb.append(task);
        sb.append(" --- ");
        sb.append(next);
        sb.append(" ---- ");
        sb.append(zRemove);
        TaskerTrackManager.LIZ("tasker_module", StringBuilderCache.release(sb), null);
        return zRemove;
    }
}
