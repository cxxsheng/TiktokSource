package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2555309t6;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.data.ILinkRoomFightCancelInviteContent;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.CrossRoomLinkCancelInviteContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkRoomFightCancelInviteContent extends FlexModelBase<ILinkRoomFightCancelInviteContent> implements ILinkRoomFightCancelInviteContent, InterfaceC2508409lX, C07WH {
    public static final C2555309t6 Companion = new C2555309t6();
    public static final InterfaceC21248117ym<LinkRoomFightCancelInviteContent> META;
    public static final InterfaceC21252217zR meta_canceller_room_id;

    @SerializedName("canceller_room_id")
    public long cancellerRoomId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkRoomFightCancelInviteContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.live.base.model.data.ILinkRoomFightCancelInviteContent
    public long getCancellerRoomId() {
        return ((Long) getDataNode().get(meta_canceller_room_id, 0L)).longValue();
    }

    public void setCancellerRoomId(long j) {
        getDataNode().set(meta_canceller_room_id, Long.valueOf(j));
    }

    public LinkRoomFightCancelInviteContent() {
        super(ILinkRoomFightCancelInviteContent.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("canceller_room_id", 1, C0A2Z.LIZJ, null);
        meta_canceller_room_id = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkRoomFightCancelInviteContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CrossRoomLinkCancelInviteContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkRoomFightCancelInviteContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
