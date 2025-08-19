package com.bytedance.android.livesdk.room.api;

import X.AbstractC904960ZVj;
import com.bytedance.android.live.base.IService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes16.dex */
public interface IRoomEngineHookService extends IService {
    void addReadOnlyHook(Function2<? super IRoomEngine, ? super AbstractC904960ZVj, Unit> function2);
}
