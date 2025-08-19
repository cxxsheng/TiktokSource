package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C09P3;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.LinkmicProfitEggTaskInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicProfitEggTaskInfo extends FlexModelBase<ILinkmicProfitEggTaskInfo> implements ILinkmicProfitEggTaskInfo, InterfaceC2508409lX, C07WH {
    public static final C09P3 Companion = new C09P3();
    public static final InterfaceC21248117ym<LinkmicProfitEggTaskInfo> META;
    public static final InterfaceC21252217zR meta_current_score;
    public static final InterfaceC21252217zR meta_target_score;
    public static final InterfaceC21252217zR meta_task_begin_relative_battle_end_time;
    public static final InterfaceC21252217zR meta_task_duration;
    public static final InterfaceC21252217zR meta_task_start_time;
    public static final InterfaceC21252217zR meta_task_status;

    @SerializedName("current_score")
    public int currentScore;

    @SerializedName("target_score")
    public int targetScore;

    @SerializedName("task_begin_relative_battle_end_time")
    public int taskBeginRelativeBattleEndTime;

    @SerializedName("task_duration")
    public int taskDuration;

    @SerializedName("task_start_time")
    public long taskStartTime;

    @SerializedName("task_status")
    public int taskStatus;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicProfitEggTaskInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggTaskInfo
    public int getCurrentScore() {
        Long l = (Long) getDataNode().get(meta_current_score, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggTaskInfo
    public int getTargetScore() {
        Long l = (Long) getDataNode().get(meta_target_score, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggTaskInfo
    public int getTaskBeginRelativeBattleEndTime() {
        Long l = (Long) getDataNode().get(meta_task_begin_relative_battle_end_time, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggTaskInfo
    public int getTaskDuration() {
        Long l = (Long) getDataNode().get(meta_task_duration, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggTaskInfo
    public long getTaskStartTime() {
        return ((Long) getDataNode().get(meta_task_start_time, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggTaskInfo
    public int getTaskStatus() {
        return ((Integer) getDataNode().get(meta_task_status, 0)).intValue();
    }

    public void setCurrentScore(int i) {
        getDataNode().set(meta_current_score, Long.valueOf(i));
    }

    public void setTargetScore(int i) {
        getDataNode().set(meta_target_score, Long.valueOf(i));
    }

    public void setTaskBeginRelativeBattleEndTime(int i) {
        getDataNode().set(meta_task_begin_relative_battle_end_time, Long.valueOf(i));
    }

    public void setTaskDuration(int i) {
        getDataNode().set(meta_task_duration, Long.valueOf(i));
    }

    public void setTaskStartTime(long j) {
        getDataNode().set(meta_task_start_time, Long.valueOf(j));
    }

    public void setTaskStatus(int i) {
        getDataNode().set(meta_task_status, Integer.valueOf(i));
    }

    public LinkmicProfitEggTaskInfo() {
        super(ILinkmicProfitEggTaskInfo.class);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("target_score", 1, c0a2z, null);
        meta_target_score = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("task_duration", 2, c0a2z, null);
        meta_task_duration = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("task_begin_relative_battle_end_time", 3, c0a2z, null);
        meta_task_begin_relative_battle_end_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("current_score", 4, c0a2z, null);
        meta_current_score = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("task_start_time", 5, c0a2z, null);
        meta_task_start_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("task_status", 6, C260330A2a.LIZJ, null);
        meta_task_status = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk4, c21247917yk, c21247917yk2, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicProfitEggTaskInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicProfitEggTaskInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LinkmicProfitEggTaskInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
