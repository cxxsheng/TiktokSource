package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C09P2;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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

@ProtoMessage("webcast.data.LinkmicProfitEggRewardInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicProfitEggRewardInfo extends FlexModelBase<ILinkmicProfitEggRewardInfo> implements ILinkmicProfitEggRewardInfo, InterfaceC2508409lX, C07WH {
    public static final C09P2 Companion = new C09P2();
    public static final InterfaceC21248117ym<LinkmicProfitEggRewardInfo> META;
    public static final InterfaceC21252217zR meta_reward_begin_relative_battle_end_time;
    public static final InterfaceC21252217zR meta_reward_buff_multiple;
    public static final InterfaceC21252217zR meta_reward_duration;
    public static final InterfaceC21252217zR meta_reward_start_time;
    public static final InterfaceC21252217zR meta_total_reward_score;

    @SerializedName("reward_begin_relative_battle_end_time")
    public int rewardBeginRelativeBattleEndTime;

    @SerializedName("reward_buff_multiple")
    public int rewardBuffMultiple;

    @SerializedName("reward_duration")
    public int rewardDuration;

    @SerializedName("reward_start_time")
    public long rewardStartTime;

    @SerializedName("total_reward_score")
    public int totalRewardScore;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicProfitEggRewardInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggRewardInfo
    public int getRewardBeginRelativeBattleEndTime() {
        Long l = (Long) getDataNode().get(meta_reward_begin_relative_battle_end_time, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggRewardInfo
    public int getRewardBuffMultiple() {
        Long l = (Long) getDataNode().get(meta_reward_buff_multiple, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggRewardInfo
    public int getRewardDuration() {
        Long l = (Long) getDataNode().get(meta_reward_duration, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggRewardInfo
    public long getRewardStartTime() {
        return ((Long) getDataNode().get(meta_reward_start_time, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggRewardInfo
    public int getTotalRewardScore() {
        Long l = (Long) getDataNode().get(meta_total_reward_score, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    public void setRewardBeginRelativeBattleEndTime(int i) {
        getDataNode().set(meta_reward_begin_relative_battle_end_time, Long.valueOf(i));
    }

    public void setRewardBuffMultiple(int i) {
        getDataNode().set(meta_reward_buff_multiple, Long.valueOf(i));
    }

    public void setRewardDuration(int i) {
        getDataNode().set(meta_reward_duration, Long.valueOf(i));
    }

    public void setRewardStartTime(long j) {
        getDataNode().set(meta_reward_start_time, Long.valueOf(j));
    }

    public void setTotalRewardScore(int i) {
        getDataNode().set(meta_total_reward_score, Long.valueOf(i));
    }

    public LinkmicProfitEggRewardInfo() {
        super(ILinkmicProfitEggRewardInfo.class);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("reward_buff_multiple", 1, c0a2z, null);
        meta_reward_buff_multiple = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("reward_duration", 2, c0a2z, null);
        meta_reward_duration = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("reward_begin_relative_battle_end_time", 3, c0a2z, null);
        meta_reward_begin_relative_battle_end_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("reward_start_time", 4, c0a2z, null);
        meta_reward_start_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("total_reward_score", 5, c0a2z, null);
        meta_total_reward_score = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk2, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicProfitEggRewardInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicProfitEggRewardInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkmicProfitEggRewardInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
