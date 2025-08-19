package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2561109u2;
import X.C2561309u4;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.link.IRoomBattleProcessSelectGuestsContent;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomBattleProcessSelectGuestsContent extends FlexModelBase<IRoomBattleProcessSelectGuestsContent> implements IRoomBattleProcessSelectGuestsContent, InterfaceC2508409lX, C07WH {
    public static final C2561109u2 Companion = new C2561109u2();
    public static final InterfaceC21248117ym<RoomBattleProcessSelectGuestsContent> META;
    public static final InterfaceC21252217zR meta_guest_infos;

    @SerializedName("guest_infos")
    public List<? extends LinkRoomFightReplyGuestInfo> guestInfos;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleProcessSelectGuestsContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.link.IRoomBattleProcessSelectGuestsContent
    public List<LinkRoomFightReplyGuestInfo> getGuestInfos() {
        return (List) getDataNode().get(meta_guest_infos, new ArrayList());
    }

    public void setGuestInfos(List<? extends LinkRoomFightReplyGuestInfo> list) {
        getDataNode().set(meta_guest_infos, list);
    }

    public RoomBattleProcessSelectGuestsContent() {
        super(IRoomBattleProcessSelectGuestsContent.class);
    }

    public static final Type meta_guest_infos$_anonymous_() {
        LinkRoomFightReplyGuestInfo.Companion.getClass();
        return C2561309u4.LJI;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("guest_infos", 1, new C1607280rop(new C21247617yh("webcast.data.CrossRoomLinkReplyGuestInfo")), new AObjectS15S0000000_5(398));
        meta_guest_infos = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleProcessSelectGuestsContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomBattleProcessSelectGuestsContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(RoomBattleProcessSelectGuestsContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
