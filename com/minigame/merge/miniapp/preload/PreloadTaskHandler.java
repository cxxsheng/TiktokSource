package com.minigame.merge.miniapp.preload;

import X.AbstractRunnableC484800It1;
import X.C484670Iso;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.tt.miniapphost.AppBrandLogger;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PreloadTaskHandler {
    public final C484670Iso LIZ;
    public volatile boolean LIZIZ;
    public Integer LIZJ;
    public final ConcurrentHashMap<String, Boolean> LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final LinkedList<AbstractRunnableC484800It1> LJII;
    public final GroupConfig LJIIIIZZ;
    public final BdpTask LJIIIZ;

    public final void LIZJ() {
        AppBrandLogger.i("PreloadTaskHandler", "start");
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            LIZIZ(((Number) this.LJ.getValue()).longValue());
        }
    }

    public final void LIZIZ(long j) {
        BdpTask.Builder builderNewBuilder = this.LJIIIZ.newBuilder();
        builderNewBuilder.delayedMillis(j);
        builderNewBuilder.runnable(new ALambdaS842S0100000_11(this, 444));
        builderNewBuilder.start();
    }

    public final void LIZ(AbstractRunnableC484800It1 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        AppBrandLogger.i("PreloadTaskHandler", "post", task.a);
        if (this.LIZIZ) {
            this.LJII.offer(task);
            if (this.LJIIIIZZ.getTaskCount() == 0) {
                LIZIZ(((Number) this.LJFF.getValue()).longValue());
                return;
            }
            return;
        }
        this.LJII.offer(task);
    }

    public PreloadTaskHandler(C484670Iso appContext, boolean z) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 442));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 445));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 443));
        this.LJII = new LinkedList<>();
        GroupConfig groupConfigProduceGroup = BdpTask.Companion.produceGroup(1);
        this.LJIIIIZZ = groupConfigProduceGroup;
        BdpTask.Builder builder = new BdpTask.Builder();
        if (z) {
            builder.onMain();
        }
        builder.syncSubmit();
        builder.group(groupConfigProduceGroup);
        this.LJIIIZ = builder.build();
    }
}
