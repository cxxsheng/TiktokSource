package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C0A2Z;
import X.C0A6D;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkerCrossRoomUpdateContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkRoomFightUpdateContent extends FlexModelBase<ILinkRoomFightUpdateContent> implements ILinkRoomFightUpdateContent, InterfaceC2508409lX, C07WH {
    public static final C0A6D Companion = new C0A6D();
    public static final InterfaceC21248117ym<LinkRoomFightUpdateContent> META;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_from_room_id;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_to_room_id;
    public static final InterfaceC21252217zR meta_update_info;
    public static final InterfaceC21252217zR meta_version;

    @SerializedName("client_ui_info")
    public ClientUIInfo clientUIInfo;
    public NullableCachedModelProperty<ClientUIInfo> clientUIInfoDelegate;

    @SerializedName("from_room_id")
    public long fromRoomId;

    @SerializedName("linked_users")
    public final List<AnchorLinkUser> linkedUsers;

    @SerializedName("linker_content_map")
    public Map<Long, ? extends RoomLinkerContent> linkerContentMap;

    @SerializedName("to_room_id")
    public long toRoomId;

    @SerializedName("update_info")
    public Map<String, String> updateInfo;

    @SerializedName("version")
    public long version;

    public final ClientUIInfo getClientUIInfo() {
        return this.clientUIInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent
    public long getFromRoomId() {
        return ((Long) getDataNode().get(meta_from_room_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent
    public long getToRoomId() {
        return ((Long) getDataNode().get(meta_to_room_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent
    public long getVersion() {
        return ((Long) getDataNode().get(meta_version, 0L)).longValue();
    }

    public final void setClientUIInfo(ClientUIInfo clientUIInfo) {
        this.clientUIInfoDelegate.setValue(clientUIInfo);
    }

    public void setFromRoomId(long j) {
        getDataNode().set(meta_from_room_id, Long.valueOf(j));
    }

    public void setLinkerContentMap(Map<Long, ? extends RoomLinkerContent> map) {
        getDataNode().set(meta_linker_content_map, map);
    }

    public void setToRoomId(long j) {
        getDataNode().set(meta_to_room_id, Long.valueOf(j));
    }

    public void setUpdateInfo(Map<String, String> map) {
        getDataNode().set(meta_update_info, map);
    }

    public void setVersion(long j) {
        getDataNode().set(meta_version, Long.valueOf(j));
    }

    public LinkRoomFightUpdateContent() {
        super(ILinkRoomFightUpdateContent.class);
        this.clientUIInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_client_ui_info, null);
    }

    @Override // com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent
    public List<AnchorLinkUser> getLinkedUsers() {
        List<AnchorLinkUser> list = (List) getDataNode().get(meta_linked_users, new ArrayList());
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent
    public Map<Long, RoomLinkerContent> getLinkerContentMap() {
        return (Map) getDataNode().get(meta_linker_content_map, MapsKt__MapsKt.emptyMap());
    }

    @Override // com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent
    public Map<String, String> getUpdateInfo() {
        return (Map) getDataNode().get(meta_update_info, new HashMap());
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("from_room_id", 1, c0a2z, null);
        meta_from_room_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("to_room_id", 2, c0a2z, null);
        meta_to_room_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("update_info", 3, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_update_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("linked_users", 4, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(3033));
        meta_linked_users = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("version", 5, c0a2z, null);
        meta_version = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("linker_content_map", 6, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(3034));
        meta_linker_content_map = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("client_ui_info", 7, new C21247617yh("webcast.data.ClientUIInfo"), AFLambdaS301S0000000_5.get$arr$(3032));
        meta_client_ui_info = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk4, c21247917yk, c21247917yk3, c21247917yk2, c21247917yk5, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkRoomFightUpdateContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerCrossRoomUpdateContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(LinkRoomFightUpdateContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkRoomFightUpdateContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.clientUIInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_client_ui_info, null);
        getDataNode().initWith(reader, META);
    }
}
