package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C09P0;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.LinkmicProfitEggInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicProfitEggInfo extends FlexModelBase<ILinkmicProfitEggInfo> implements ILinkmicProfitEggInfo, InterfaceC2508409lX, C07WH {
    public static final C09P0 Companion = new C09P0();
    public static final InterfaceC21248117ym<LinkmicProfitEggInfo> META;
    public static final InterfaceC21252217zR meta_egg_id;
    public static final InterfaceC21252217zR meta_egg_type;
    public static final InterfaceC21252217zR meta_reward_info;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_task_info;

    @SerializedName("egg_id")
    public String eggId;

    @SerializedName("egg_type")
    public int eggType;

    @SerializedName("reward_info")
    public LinkmicProfitEggRewardInfo rewardInfo;
    public NullableCachedModelProperty<LinkmicProfitEggRewardInfo> rewardInfoDelegate;

    @SerializedName("status")
    public int status;

    @SerializedName("task_info")
    public LinkmicProfitEggTaskInfo taskInfo;
    public NullableCachedModelProperty<LinkmicProfitEggTaskInfo> taskInfoDelegate;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggInfo
    public String getEggId() {
        return (String) getDataNode().get(meta_egg_id, "");
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggInfo
    public int getEggType() {
        return ((Integer) getDataNode().get(meta_egg_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggInfo
    public LinkmicProfitEggRewardInfo getRewardInfo() {
        return this.rewardInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggInfo
    public int getStatus() {
        return ((Integer) getDataNode().get(meta_status, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitEggInfo
    public LinkmicProfitEggTaskInfo getTaskInfo() {
        return this.taskInfoDelegate.getValue();
    }

    public void setEggId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_egg_id, str);
    }

    public void setEggType(int i) {
        getDataNode().set(meta_egg_type, Integer.valueOf(i));
    }

    public void setRewardInfo(LinkmicProfitEggRewardInfo linkmicProfitEggRewardInfo) {
        this.rewardInfoDelegate.setValue(linkmicProfitEggRewardInfo);
    }

    public void setStatus(int i) {
        getDataNode().set(meta_status, Integer.valueOf(i));
    }

    public void setTaskInfo(LinkmicProfitEggTaskInfo linkmicProfitEggTaskInfo) {
        this.taskInfoDelegate.setValue(linkmicProfitEggTaskInfo);
    }

    public LinkmicProfitEggInfo() {
        super(ILinkmicProfitEggInfo.class);
        this.taskInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_task_info, null);
        this.rewardInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_reward_info, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("egg_id", 1, C260390A2g.LIZJ, null);
        meta_egg_id = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("egg_type", 2, c260330A2a, null);
        meta_egg_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("status", 3, c260330A2a, null);
        meta_status = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("task_info", 4, new C21247617yh("webcast.data.LinkmicProfitEggTaskInfo"), AFLambdaS301S0000000_5.get$arr$(1915));
        meta_task_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("reward_info", 5, new C21247617yh("webcast.data.LinkmicProfitEggRewardInfo"), AFLambdaS301S0000000_5.get$arr$(1914));
        meta_reward_info = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk2, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicProfitEggInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicProfitEggInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkmicProfitEggInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicProfitEggInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.taskInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_task_info, null);
        this.rewardInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_reward_info, null);
        getDataNode().initWith(reader, META);
    }
}
