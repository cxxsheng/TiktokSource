package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2569109vK;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomBasisData extends FlexModelBase<IRoomBasisData> implements IRoomBasisData, InterfaceC2508409lX, C07WH {
    public static final C2569109vK Companion = new C2569109vK();
    public static final InterfaceC21248117ym<RoomBasisData> META;
    public static final InterfaceC21252217zR meta_is_customize_audio_room;
    public static final InterfaceC21252217zR meta_need_request_luckybox;
    public static final InterfaceC21252217zR meta_next_ping;

    @SerializedName("is_customize_audio_room")
    public Boolean isCustomizeAudioRoom;

    @SerializedName("need_request_luckybox")
    public Long needRequestLuckybox;

    @SerializedName("next_ping")
    public Long nextPing;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBasisData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomBasisData
    public Long getNeedRequestLuckybox() {
        return (Long) getDataNode().get(meta_need_request_luckybox, 0L);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomBasisData
    public Long getNextPing() {
        return (Long) getDataNode().get(meta_next_ping, 0L);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomBasisData
    public Boolean isCustomizeAudioRoom() {
        return (Boolean) getDataNode().get(meta_is_customize_audio_room, Boolean.FALSE);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomBasisData
    public void setCustomizeAudioRoom(Boolean bool) {
        getDataNode().set(meta_is_customize_audio_room, bool);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomBasisData
    public void setNeedRequestLuckybox(Long l) {
        getDataNode().set(meta_need_request_luckybox, l);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomBasisData
    public void setNextPing(Long l) {
        getDataNode().set(meta_next_ping, l);
    }

    public RoomBasisData() {
        super(IRoomBasisData.class);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("next_ping", 1, c0a2z, null);
        meta_next_ping = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("is_customize_audio_room", 2, C260360A2d.LIZJ, null);
        meta_is_customize_audio_room = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("need_request_luckybox", 3, c0a2z, null);
        meta_need_request_luckybox = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBasisData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomBasisData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(RoomBasisData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
