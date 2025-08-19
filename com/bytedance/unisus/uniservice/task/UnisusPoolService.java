package com.bytedance.unisus.uniservice.task;

import com.bytedance.unisus.uniservice.IUnisusService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public abstract class UnisusPoolService implements IUnisusService {
    public abstract void execute(Runnable runnable);

    public abstract void execute(Function0<Unit> function0);

    public abstract void postLogic(Runnable runnable);

    public abstract void postLogic(Runnable runnable, long j);

    public abstract void postLogic(Function0<Unit> function0);

    public abstract void postLogic(Function0<Unit> function0, long j);
}
