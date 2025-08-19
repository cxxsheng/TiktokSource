package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C0A2Z;
import X.C0A6I;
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
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkerUILayoutChangeContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkerUILayoutChangeContent extends FlexModelBase<ILinkerUILayoutChangeContent> implements ILinkerUILayoutChangeContent, InterfaceC2508409lX, C07WH {
    public static final C0A6I Companion = new C0A6I();
    public static final InterfaceC21248117ym<LinkerUILayoutChangeContent> META;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_linked_list_users;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_live_core_ext_info;
    public static final InterfaceC21252217zR meta_multi_live_core_info;
    public static final InterfaceC21252217zR meta_multi_rtc_info;
    public static final InterfaceC21252217zR meta_rtc_ext_info;
    public static final InterfaceC21252217zR meta_ui_layout;
    public static final InterfaceC21252217zR meta_version;

    @SerializedName("client_ui_info")
    public final ClientUIInfo clientUiInfo;
    public NullableCachedModelProperty<ClientUIInfo> clientUiInfoDelegate;

    @SerializedName("linked_list_users")
    public List<? extends AnchorLinkUser> linkedListUsers;

    @SerializedName("linker_content_map")
    public Map<Long, ? extends RoomLinkerContent> linkerContentMap;

    @SerializedName("live_core_ext_info")
    public String liveCoreExtInfo;

    @SerializedName("multi_live_core_info")
    public MultiLiveCoreInfo multiLiveCoreInfo;
    public NullableCachedModelProperty<MultiLiveCoreInfo> multiLiveCoreInfoDelegate;

    @SerializedName("multi_rtc_info")
    public MultiRtcInfo multiRtcInfo;
    public NullableCachedModelProperty<MultiRtcInfo> multiRtcInfoDelegate;

    @SerializedName("rtc_ext_info")
    public String rtcExtInfo;

    @SerializedName("ui_layout")
    public long uiLayout;

    @SerializedName("version")
    public long version;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUILayoutChangeContent
    public ClientUIInfo getClientUiInfo() {
        return this.clientUiInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUILayoutChangeContent
    public List<AnchorLinkUser> getLinkedListUsers() {
        return (List) getDataNode().get(meta_linked_list_users, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUILayoutChangeContent
    public Map<Long, RoomLinkerContent> getLinkerContentMap() {
        return (Map) getDataNode().get(meta_linker_content_map, new LinkedHashMap());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUILayoutChangeContent
    public String getLiveCoreExtInfo() {
        return (String) getDataNode().get(meta_live_core_ext_info, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUILayoutChangeContent
    public MultiLiveCoreInfo getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUILayoutChangeContent
    public MultiRtcInfo getMultiRtcInfo() {
        return this.multiRtcInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUILayoutChangeContent
    public String getRtcExtInfo() {
        return (String) getDataNode().get(meta_rtc_ext_info, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUILayoutChangeContent
    public long getUiLayout() {
        return ((Long) getDataNode().get(meta_ui_layout, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUILayoutChangeContent
    public long getVersion() {
        return ((Long) getDataNode().get(meta_version, 0L)).longValue();
    }

    public void setLinkedListUsers(List<? extends AnchorLinkUser> list) {
        getDataNode().set(meta_linked_list_users, list);
    }

    public void setLinkerContentMap(Map<Long, ? extends RoomLinkerContent> map) {
        getDataNode().set(meta_linker_content_map, map);
    }

    public void setLiveCoreExtInfo(String str) {
        getDataNode().set(meta_live_core_ext_info, str);
    }

    public void setMultiLiveCoreInfo(MultiLiveCoreInfo multiLiveCoreInfo) {
        this.multiLiveCoreInfoDelegate.setValue(multiLiveCoreInfo);
    }

    public void setMultiRtcInfo(MultiRtcInfo multiRtcInfo) {
        this.multiRtcInfoDelegate.setValue(multiRtcInfo);
    }

    public void setRtcExtInfo(String str) {
        getDataNode().set(meta_rtc_ext_info, str);
    }

    public void setUiLayout(long j) {
        getDataNode().set(meta_ui_layout, Long.valueOf(j));
    }

    public void setVersion(long j) {
        getDataNode().set(meta_version, Long.valueOf(j));
    }

    public LinkerUILayoutChangeContent() {
        super(ILinkerUILayoutChangeContent.class);
        this.multiRtcInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_multi_rtc_info, null);
        this.multiLiveCoreInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_multi_live_core_info, null);
        this.clientUiInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_client_ui_info, null);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("ui_layout", 1, c0a2z, null);
        meta_ui_layout = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("rtc_ext_info", 2, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("live_core_ext_info", 3, c260390A2g, null);
        meta_live_core_ext_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("multi_rtc_info", 4, new C21247617yh("webcast.data.MultiRtcInfo"), AFLambdaS301S0000000_5.get$arr$(3070));
        meta_multi_rtc_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("multi_live_core_info", 5, new C21247617yh("webcast.data.MultiLiveCoreInfo"), AFLambdaS301S0000000_5.get$arr$(3069));
        meta_multi_live_core_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("version", 6, c0a2z, null);
        meta_version = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("linked_list_users", 7, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(3067));
        meta_linked_list_users = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("linker_content_map", 8, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(3068));
        meta_linker_content_map = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("client_ui_info", 9, new C21247617yh("webcast.data.ClientUIInfo"), AFLambdaS301S0000000_5.get$arr$(3066));
        meta_client_ui_info = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk3, c21247917yk2, c21247917yk, c21247917yk7, c21247917yk5, c21247917yk6, c21247917yk8, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkerUILayoutChangeContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerUILayoutChangeContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(LinkerUILayoutChangeContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerUILayoutChangeContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.multiRtcInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_multi_rtc_info, null);
        this.multiLiveCoreInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_multi_live_core_info, null);
        this.clientUiInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_client_ui_info, null);
        getDataNode().initWith(reader, META);
    }
}
