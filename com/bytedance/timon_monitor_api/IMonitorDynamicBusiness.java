package com.bytedance.timon_monitor_api;

import com.bytedance.timonbase.ITMBusinessService;
import com.bytedance.timonbase.pipeline.TimonPipeline;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public interface IMonitorDynamicBusiness extends ITMBusinessService {
    void LJFF(Function1<? super TimonPipeline, Unit> function1);

    void LJIILLIIL();

    void LJJII();

    void LJJIII(Function1<? super TimonPipeline, Unit> function1);
}
