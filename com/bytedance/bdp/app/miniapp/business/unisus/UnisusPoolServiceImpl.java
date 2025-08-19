package com.bytedance.bdp.app.miniapp.business.unisus;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.unisus.uniservice.task.UnisusPoolService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnisusPoolServiceImpl extends UnisusPoolService {
    @Override // com.bytedance.unisus.uniservice.task.UnisusPoolService
    public void execute(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(block);
        builder.start();
    }

    @Override // com.bytedance.unisus.uniservice.task.UnisusPoolService
    public void execute(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    @Override // com.bytedance.unisus.uniservice.task.UnisusPoolService
    public void postLogic(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onLogic();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.start();
    }

    @Override // com.bytedance.unisus.uniservice.task.UnisusPoolService
    public void postLogic(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onLogic();
        builder.nonCancel();
        builder.runnable(block);
        builder.start();
    }

    @Override // com.bytedance.unisus.uniservice.task.UnisusPoolService
    public void postLogic(Function0<Unit> block, long j) {
        Intrinsics.checkNotNullParameter(block, "block");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onLogic();
        builder.nonCancel();
        builder.runnable(block);
        builder.delayedMillis(j);
        builder.start();
    }

    @Override // com.bytedance.unisus.uniservice.task.UnisusPoolService
    public void postLogic(Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onLogic();
        builder.nonCancel();
        builder.runnable(runnable);
        builder.delayedMillis(j);
        builder.start();
    }
}
