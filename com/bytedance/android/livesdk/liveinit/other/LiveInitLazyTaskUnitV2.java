package com.bytedance.android.livesdk.liveinit.other;

import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.InitThread;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

/* loaded from: classes39.dex */
public final class LiveInitLazyTaskUnitV2 extends AbsLiveInitUnit {
    public static final LiveInitLazyTaskUnitV2 INSTANCE = new LiveInitLazyTaskUnitV2();
    public static final Lazy taskList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(237));

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LiveInitLazyTaskUnit_V2;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.ENTER_ROOM;
    }

    public final ArrayList<AbsTask> getTaskList() {
        return (ArrayList) taskList$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public long postDelayTime() {
        LiveInitAssistant.INSTANCE.getClass();
        return LiveInitAssistant.LJII.LIZLLL.LIZ();
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public void initialize() {
        Iterator<AbsTask> it = getTaskList().iterator();
        while (it.hasNext()) {
            it.next().start();
        }
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public InitThread lazyInitThread() {
        LiveInitAssistant.INSTANCE.getClass();
        return getInitThreadWithConfig(LiveInitAssistant.LJII.LIZJ.LIZJ());
    }
}
