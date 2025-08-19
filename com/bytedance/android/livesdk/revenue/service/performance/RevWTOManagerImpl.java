package com.bytedance.android.livesdk.revenue.service.performance;

import X.C07VH;
import X.C1643370sl2;
import X.InterfaceC1643720slb;
import com.bytedance.android.live.initialize.IWTORepeatableTask;
import com.bytedance.android.live.initialize.WTOExecutePeriod;
import com.bytedance.android.live.initialize.WTOPriorityType;
import com.bytedance.android.live.initialize.WTOSceneType;
import com.bytedance.android.live.initialize.WTOThreadType;
import com.bytedance.android.live.initialize.WTOThreadWorkType;
import com.bytedance.android.livesdk.revenue.perf.wto.IRevWTORepeatableTask;
import com.bytedance.android.livesdkapi.wto.IWTOManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RevWTOManagerImpl implements InterfaceC1643720slb, C07VH {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(27));

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1643720slb
    public final void W80(final C1643370sl2 repeatableTask) {
        Intrinsics.checkNotNullParameter(repeatableTask, "repeatableTask");
        IWTOManager iWTOManager = (IWTOManager) this.a.getValue();
        if (iWTOManager != null) {
            iWTOManager.commitRepeatableTask(new IWTORepeatableTask(repeatableTask) { // from class: X.1IET
                public final IRevWTORepeatableTask LIZ;

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final boolean cancelable() {
                    return IWTORepeatableTask.DefaultImpls.cancelable(this);
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final boolean isEffective() {
                    return IWTORepeatableTask.DefaultImpls.isEffective(this);
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final void run() {
                    this.LIZ.run();
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final String taskBusinessInfo() {
                    return this.LIZ.taskBusinessInfo();
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final List<Integer> taskCategoryList() {
                    return this.LIZ.taskCategoryList();
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final int taskID() {
                    return this.LIZ.taskID();
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final WTOPriorityType taskPriorityType() {
                    String tag = this.LIZ.taskPriorityType().getTag();
                    WTOPriorityType wTOPriorityType = WTOPriorityType.NOW;
                    if (Intrinsics.areEqual(tag, wTOPriorityType.getTag())) {
                        return wTOPriorityType;
                    }
                    String tag2 = this.LIZ.taskPriorityType().getTag();
                    WTOPriorityType wTOPriorityType2 = WTOPriorityType.SCHEDULE;
                    if (Intrinsics.areEqual(tag2, wTOPriorityType2.getTag())) {
                        return wTOPriorityType2;
                    }
                    String tag3 = this.LIZ.taskPriorityType().getTag();
                    WTOPriorityType wTOPriorityType3 = WTOPriorityType.PARSE;
                    if (Intrinsics.areEqual(tag3, wTOPriorityType3.getTag())) {
                        return wTOPriorityType3;
                    }
                    String tag4 = this.LIZ.taskPriorityType().getTag();
                    WTOPriorityType wTOPriorityType4 = WTOPriorityType.BACKGROUND;
                    if (Intrinsics.areEqual(tag4, wTOPriorityType4.getTag())) {
                        return wTOPriorityType4;
                    }
                    return wTOPriorityType2;
                }

                @Override // com.bytedance.android.live.initialize.IWTORepeatableTask
                public final WTOSceneType taskSceneType() {
                    String tag = this.LIZ.taskSceneType().getTag();
                    WTOSceneType wTOSceneType = WTOSceneType.CURRENT;
                    if (Intrinsics.areEqual(tag, wTOSceneType.getTag())) {
                        return wTOSceneType;
                    }
                    String tag2 = this.LIZ.taskSceneType().getTag();
                    WTOSceneType wTOSceneType2 = WTOSceneType.PRELOAD;
                    if (Intrinsics.areEqual(tag2, wTOSceneType2.getTag())) {
                        return wTOSceneType2;
                    }
                    String tag3 = this.LIZ.taskSceneType().getTag();
                    WTOSceneType wTOSceneType3 = WTOSceneType.COMMON;
                    Intrinsics.areEqual(tag3, wTOSceneType3.getTag());
                    return wTOSceneType3;
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final WTOThreadType taskThreadType() {
                    String tag = this.LIZ.taskThreadType().getTag();
                    WTOThreadType wTOThreadType = WTOThreadType.UIThread;
                    if (Intrinsics.areEqual(tag, wTOThreadType.getTag())) {
                        return wTOThreadType;
                    }
                    String tag2 = this.LIZ.taskThreadType().getTag();
                    WTOThreadType wTOThreadType2 = WTOThreadType.PeriodThread;
                    if (Intrinsics.areEqual(tag2, wTOThreadType2.getTag())) {
                        return wTOThreadType2;
                    }
                    String tag3 = this.LIZ.taskThreadType().getTag();
                    WTOThreadType wTOThreadType3 = WTOThreadType.WorkerThread;
                    Intrinsics.areEqual(tag3, wTOThreadType3.getTag());
                    return wTOThreadType3;
                }

                @Override // com.bytedance.android.live.initialize.IWTORepeatableTask
                public final WTOThreadWorkType taskThreadWorkType() {
                    String tag = this.LIZ.taskThreadWorkType().getTag();
                    WTOThreadWorkType wTOThreadWorkType = WTOThreadWorkType.CPU_FIXED;
                    if (Intrinsics.areEqual(tag, wTOThreadWorkType.getTag())) {
                        return wTOThreadWorkType;
                    }
                    String tag2 = this.LIZ.taskThreadWorkType().getTag();
                    WTOThreadWorkType wTOThreadWorkType2 = WTOThreadWorkType.IO;
                    if (Intrinsics.areEqual(tag2, wTOThreadWorkType2.getTag())) {
                        return wTOThreadWorkType2;
                    }
                    String tag3 = this.LIZ.taskThreadWorkType().getTag();
                    WTOThreadWorkType wTOThreadWorkType3 = WTOThreadWorkType.TIME_CLOCK;
                    if (Intrinsics.areEqual(tag3, wTOThreadWorkType3.getTag())) {
                        return wTOThreadWorkType3;
                    }
                    return wTOThreadWorkType;
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final WTOExecutePeriod taskExecutePeriod() {
                    if (Intrinsics.areEqual(this.LIZ.taskExecutePeriod().LIZ, "COMPONENT_INJECT")) {
                        return WTOExecutePeriod.COMPONENT_INJECT.INSTANCE;
                    }
                    if (Intrinsics.areEqual(this.LIZ.taskExecutePeriod().LIZ, "LAUNCH")) {
                        return WTOExecutePeriod.LAUNCH.INSTANCE;
                    }
                    if (Intrinsics.areEqual(this.LIZ.taskExecutePeriod().LIZ, "BOOT_FINISH")) {
                        return WTOExecutePeriod.BOOT_FINISH.INSTANCE;
                    }
                    if (Intrinsics.areEqual(this.LIZ.taskExecutePeriod().LIZ, "ENTER_ROOM")) {
                        return WTOExecutePeriod.ENTER_ROOM_INTERFACE.INSTANCE;
                    }
                    if (Intrinsics.areEqual(this.LIZ.taskExecutePeriod().LIZ, "PRE_ENTER_ROOM")) {
                        return WTOExecutePeriod.PRE_ENTER_ROOM.INSTANCE;
                    }
                    if (Intrinsics.areEqual(this.LIZ.taskExecutePeriod().LIZ, "COMMON")) {
                        return WTOExecutePeriod.COMMON.INSTANCE;
                    }
                    if (Intrinsics.areEqual(this.LIZ.taskExecutePeriod().LIZ, "FIRST_FRAME")) {
                        return WTOExecutePeriod.FIRST_FRAME.INSTANCE;
                    }
                    if (Intrinsics.areEqual(this.LIZ.taskExecutePeriod().LIZ, "FIRST_SCREEN")) {
                        return WTOExecutePeriod.FIRST_SCREEN.INSTANCE;
                    }
                    if (Intrinsics.areEqual(this.LIZ.taskExecutePeriod().LIZ, "INTERACT_PREPARED")) {
                        return WTOExecutePeriod.INTERACT_PREPARED.INSTANCE;
                    }
                    if (Intrinsics.areEqual(this.LIZ.taskExecutePeriod().LIZ, "ROOM_CHANGE")) {
                        return WTOExecutePeriod.ROOM_CHANGE.INSTANCE;
                    }
                    if (Intrinsics.areEqual(this.LIZ.taskExecutePeriod().LIZ, "ROOM_EXIT")) {
                        return WTOExecutePeriod.ROOM_EXIT.INSTANCE;
                    }
                    return WTOExecutePeriod.COMMON.INSTANCE;
                }

                {
                    Intrinsics.checkNotNullParameter(repeatableTask, "origin");
                    this.LIZ = repeatableTask;
                }
            });
        }
    }
}
