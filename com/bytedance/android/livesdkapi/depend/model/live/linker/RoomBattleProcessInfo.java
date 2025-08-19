package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2561009u1;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.link.IRoomBattleProcessInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomBattleProcessInfo extends FlexModelBase<IRoomBattleProcessInfo> implements IRoomBattleProcessInfo, InterfaceC2508409lX, C07WH {
    public static final C2561009u1 Companion = new C2561009u1();
    public static final InterfaceC21248117ym<RoomBattleProcessInfo> META;
    public static final InterfaceC21252217zR meta_select_guests_content;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_waiting_battle_content;

    @SerializedName("status")
    public int processStatus;

    @SerializedName("select_guests_content")
    public RoomBattleProcessSelectGuestsContent selectGuestsContent;
    public NullableCachedModelProperty<RoomBattleProcessSelectGuestsContent> selectGuestsContentDelegate;

    @SerializedName("waiting_battle_content")
    public RoomBattleProcessWaitingBattleContent waitingBattleContent;
    public NullableCachedModelProperty<RoomBattleProcessWaitingBattleContent> waitingBattleContentDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.link.IRoomBattleProcessInfo
    public int getProcessStatus() {
        return ((Integer) getDataNode().get(meta_status, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.link.IRoomBattleProcessInfo
    public RoomBattleProcessSelectGuestsContent getSelectGuestsContent() {
        return this.selectGuestsContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.link.IRoomBattleProcessInfo
    public RoomBattleProcessWaitingBattleContent getWaitingBattleContent() {
        return this.waitingBattleContentDelegate.getValue();
    }

    public void setProcessStatus(int i) {
        getDataNode().set(meta_status, Integer.valueOf(i));
    }

    public void setSelectGuestsContent(RoomBattleProcessSelectGuestsContent roomBattleProcessSelectGuestsContent) {
        this.selectGuestsContentDelegate.setValue(roomBattleProcessSelectGuestsContent);
    }

    public void setWaitingBattleContent(RoomBattleProcessWaitingBattleContent roomBattleProcessWaitingBattleContent) {
        this.waitingBattleContentDelegate.setValue(roomBattleProcessWaitingBattleContent);
    }

    public static final Type meta_select_guests_content$_anonymous_$0() {
        RoomBattleProcessSelectGuestsContent.Companion.getClass();
        return RoomBattleProcessSelectGuestsContent.META;
    }

    public static final Type meta_waiting_battle_content$_anonymous_() {
        RoomBattleProcessWaitingBattleContent.Companion.getClass();
        return RoomBattleProcessWaitingBattleContent.META;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("status", 1, C260330A2a.LIZJ, null);
        meta_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("waiting_battle_content", 3, new C21247617yh("webcast.data.RoomBattleProcessWaitingBattleContent"), new AObjectS15S0000000_5(394));
        meta_waiting_battle_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("select_guests_content", 2, new C21247617yh("webcast.data.RoomBattleProcessSelectGuestsContent"), new AObjectS15S0000000_5(396));
        meta_select_guests_content = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleProcessInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomBattleProcessInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(RoomBattleProcessInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public RoomBattleProcessInfo() {
        super(IRoomBattleProcessInfo.class);
        this.waitingBattleContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_waiting_battle_content, null);
        this.selectGuestsContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_select_guests_content, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleProcessInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.waitingBattleContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_waiting_battle_content, null);
        this.selectGuestsContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_select_guests_content, null);
        getDataNode().initWith(reader, META);
    }
}
