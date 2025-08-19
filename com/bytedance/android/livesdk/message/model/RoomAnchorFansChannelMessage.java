package com.bytedance.android.livesdk.message.model;

import X.C09PJ;
import X.C0A2Z;
import X.C1579700r6L;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.RoomAnchorFansChannelMessage")
/* loaded from: classes51.dex */
public final class RoomAnchorFansChannelMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C09PJ Companion = new C09PJ();
    public static final InterfaceC21248117ym<RoomAnchorFansChannelMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_fans_club_channel;
    public static final InterfaceC21252217zR meta_fans_group_channel_map;
    public static final InterfaceC21252217zR meta_subscribe_channel;

    @SerializedName("fans_club_channel")
    public C1579700r6L _fansClubChannel;

    @SerializedName("fans_group_channel_map")
    public Map<Long, ? extends C1579700r6L> _fansGroupChannelMap;

    @SerializedName("subscribe_channel")
    public C1579700r6L _subscribeChannel;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final C1579700r6L getFansClubChannel() {
        return this._fansClubChannel;
    }

    public final Map<Long, C1579700r6L> getFansGroupChannelMap() {
        return this._fansGroupChannelMap;
    }

    public final C1579700r6L getSubscribeChannel() {
        return this._subscribeChannel;
    }

    public final C1579700r6L get_fansClubChannel() {
        return this._fansClubChannel;
    }

    public final Map<Long, C1579700r6L> get_fansGroupChannelMap() {
        return this._fansGroupChannelMap;
    }

    public final C1579700r6L get_subscribeChannel() {
        return this._subscribeChannel;
    }

    public final void set_fansClubChannel(C1579700r6L c1579700r6L) {
        this._fansClubChannel = c1579700r6L;
    }

    public final void set_fansGroupChannelMap(Map<Long, ? extends C1579700r6L> map) {
        this._fansGroupChannelMap = map;
    }

    public final void set_subscribeChannel(C1579700r6L c1579700r6L) {
        this._subscribeChannel = c1579700r6L;
    }

    public RoomAnchorFansChannelMessage() {
        this.type = MessageType.ANCHOR_CHANNEL_SYNC;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("fans_club_channel", 2, new C21247617yh("webcast.data.RoomChannelInfo"), AFLambdaS301S0000000_5.get$arr$(2108));
        meta_fans_club_channel = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("subscribe_channel", 3, new C21247617yh("webcast.data.RoomChannelInfo"), AFLambdaS301S0000000_5.get$arr$(2110));
        meta_subscribe_channel = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("fans_group_channel_map", 4, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.RoomChannelInfo")), AFLambdaS301S0000000_5.get$arr$(2109));
        meta_fans_group_channel_map = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2107));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomAnchorFansChannelMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomAnchorFansChannelMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(RoomAnchorFansChannelMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomAnchorFansChannelMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.ANCHOR_CHANNEL_SYNC;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this._fansGroupChannelMap == null) {
            this._fansGroupChannelMap = new LinkedHashMap();
        }
    }
}
