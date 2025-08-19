package com.bytedance.timon_monitor_api;

import com.bytedance.timon.permission_keeper.timon_system.PermissionStatusSystem;
import com.bytedance.timonbase.ITMBusinessService;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public interface IMonitorBusinessService extends ITMBusinessService {
    void LJIIL(boolean z);

    void LJIJI(Function1<? super TimonPipeline, Unit> function1);

    void LJIL();

    void LJJJ(Function1<? super TimonPipeline, Unit> function1);

    void LJJJI(PermissionStatusSystem permissionStatusSystem, boolean z);

    void execute();
}
