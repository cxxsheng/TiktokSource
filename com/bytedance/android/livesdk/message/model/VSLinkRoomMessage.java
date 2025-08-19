package com.bytedance.android.livesdk.message.model;

import X.C09PT;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.IVSLinkRoomMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.VSLinkRoomMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class VSLinkRoomMessage extends BaseLiveMessage implements FlexModel.Delegated<IVSLinkRoomMessage>, IVSLinkRoomMessage {
    public static final C09PT Companion = new C09PT();
    public static final InterfaceC21248117ym<VSLinkRoomMessage> META;
    public static final InterfaceC21252217zR meta_all_info;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_link_info;
    public static final InterfaceC21252217zR meta_scatter_time;

    @SerializedName("all_info")
    public boolean _allInfo;

    @SerializedName("link_info")
    public VSLinkedRoomInfo _linkedRoomInfo;

    @SerializedName("scatter_time")
    public long _scatterTime;
    public final transient FlexModelDelegate<IVSLinkRoomMessage> delegate;

    public final boolean getAllInfo() {
        return this._allInfo;
    }

    public final VSLinkedRoomInfo getLinkedRoomInfo() {
        return this._linkedRoomInfo;
    }

    public final long getScatterTime() {
        return this._scatterTime;
    }

    public final boolean get_allInfo() {
        return this._allInfo;
    }

    public final VSLinkedRoomInfo get_linkedRoomInfo() {
        return this._linkedRoomInfo;
    }

    public final long get_scatterTime() {
        return this._scatterTime;
    }

    public final void setAllInfo(boolean z) {
        this._allInfo = z;
    }

    public final void setLinkedRoomInfo(VSLinkedRoomInfo vSLinkedRoomInfo) {
        this._linkedRoomInfo = vSLinkedRoomInfo;
    }

    public final void set_allInfo(boolean z) {
        this._allInfo = z;
    }

    public final void set_linkedRoomInfo(VSLinkedRoomInfo vSLinkedRoomInfo) {
        this._linkedRoomInfo = vSLinkedRoomInfo;
    }

    public final void set_scatterTime(long j) {
        this._scatterTime = j;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IVSLinkRoomMessage> getDelegate() {
        return this.delegate;
    }

    public VSLinkRoomMessage() {
        this.type = MessageType.VS_LINK_ROOM_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IVSLinkRoomMessage.class, this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("link_info", 2, new C21247617yh("webcast.data.VSLinkInfo"), AFLambdaS301S0000000_5.get$arr$(2277));
        meta_link_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("all_info", 3, C260360A2d.LIZJ, null);
        meta_all_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("scatter_time", 4, C0A2Z.LIZJ, null);
        meta_scatter_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2276));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VSLinkRoomMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.VSLinkRoomMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(VSLinkRoomMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IVSLinkRoomMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IVSLinkRoomMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VSLinkRoomMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.VS_LINK_ROOM_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IVSLinkRoomMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
