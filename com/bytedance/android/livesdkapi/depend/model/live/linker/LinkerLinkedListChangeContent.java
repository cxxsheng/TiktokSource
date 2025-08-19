package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C0A2Z;
import X.C0A6G;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkerLinkedListChangeContent extends FlexModelBase<ILinkerLinkedListChangeContent> implements ILinkerLinkedListChangeContent, InterfaceC2508409lX, C07WH {
    public static final C0A6G Companion = new C0A6G();
    public static final InterfaceC21248117ym<LinkerLinkedListChangeContent> META;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_pre_link_users;
    public static final InterfaceC21252217zR meta_push_type;
    public static final InterfaceC21252217zR meta_update_mode;
    public static final InterfaceC21252217zR meta_version;

    @SerializedName("client_ui_info")
    public final ClientUIInfo clientUiInfo;
    public NullableCachedModelProperty<ClientUIInfo> clientUiInfoDelegate;

    @SerializedName("linked_users")
    public List<? extends AnchorLinkUser> linkUsers;

    @IgnoreProtoFieldCheck
    @SerializedName("linker_content_map")
    public Map<Long, ? extends RoomLinkerContent> linkerContentMap;

    @IgnoreProtoFieldCheck
    @SerializedName("pre_link_users")
    public List<? extends AnchorLinkUser> preOnlineUsers;

    @SerializedName("push_type")
    public int pushType;

    @IgnoreProtoFieldCheck
    @SerializedName("update_mode")
    public int updateMode;

    @SerializedName("version")
    public long version;

    public final ClientUIInfo getClientUiInfo() {
        return this.clientUiInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLinkedListChangeContent
    public List<AnchorLinkUser> getLinkUsers() {
        return (List) getDataNode().get(meta_linked_users, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLinkedListChangeContent
    public Map<Long, RoomLinkerContent> getLinkerContentMap() {
        return (Map) getDataNode().get(meta_linker_content_map, new LinkedHashMap());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLinkedListChangeContent
    public List<AnchorLinkUser> getPreOnlineUsers() {
        return (List) getDataNode().get(meta_pre_link_users, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLinkedListChangeContent
    public int getPushType() {
        return ((Integer) getDataNode().get(meta_push_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLinkedListChangeContent
    public int getUpdateMode() {
        return ((Integer) getDataNode().get(meta_update_mode, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLinkedListChangeContent
    public long getVersion() {
        return ((Long) getDataNode().get(meta_version, 0L)).longValue();
    }

    public void setLinkUsers(List<? extends AnchorLinkUser> list) {
        getDataNode().set(meta_linked_users, list);
    }

    public void setLinkerContentMap(Map<Long, ? extends RoomLinkerContent> map) {
        getDataNode().set(meta_linker_content_map, map);
    }

    public void setPreOnlineUsers(List<? extends AnchorLinkUser> list) {
        getDataNode().set(meta_pre_link_users, list);
    }

    public void setPushType(int i) {
        getDataNode().set(meta_push_type, Integer.valueOf(i));
    }

    public void setUpdateMode(int i) {
        getDataNode().set(meta_update_mode, Integer.valueOf(i));
    }

    public void setVersion(long j) {
        getDataNode().set(meta_version, Long.valueOf(j));
    }

    public final List<AnchorLinkUser> getMLinkUsers() {
        return getLinkUsers();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLinkedListChangeContent
    public boolean isTimerPush() {
        if (getPushType() == 1) {
            return true;
        }
        return false;
    }

    public LinkerLinkedListChangeContent() {
        super(ILinkerLinkedListChangeContent.class);
        this.clientUiInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_client_ui_info, null);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("version", 3, c0a2z, null);
        meta_version = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("push_type", 4, c260330A2a, null);
        meta_push_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("update_mode", 6, c260330A2a, null);
        meta_update_mode = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("linked_users", 1, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(3057));
        meta_linked_users = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("pre_link_users", 2, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(3059));
        meta_pre_link_users = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("linker_content_map", 5, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(3058));
        meta_linker_content_map = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("client_ui_info", 7, new C21247617yh("webcast.data.ClientUIInfo"), AFLambdaS301S0000000_5.get$arr$(3056));
        meta_client_ui_info = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk7, c21247917yk4, c21247917yk3, c21247917yk, c21247917yk6, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkerLinkedListChangeContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerLinkedListChangeContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(LinkerLinkedListChangeContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public String toString() {
        Integer numValueOf;
        Integer numValueOf2;
        Map<Long, RoomLinkerContent> linkerContentMap;
        if (getLinkUsers() == null) {
            return "LinkedListChangeContent{mLinkUsers=null}";
        }
        StringBuilder sb = new StringBuilder("LinkedListChangeContent{size=");
        List<AnchorLinkUser> linkUsers = getLinkUsers();
        Integer numValueOf3 = null;
        if (linkUsers != null) {
            numValueOf = Integer.valueOf(linkUsers.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",version=");
        sb.append(getVersion());
        sb.append(",updateMode=");
        sb.append(getUpdateMode());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        List<AnchorLinkUser> linkUsers2 = getLinkUsers();
        Intrinsics.checkNotNull(linkUsers2);
        for (AnchorLinkUser anchorLinkUser : linkUsers2) {
            sb.append("[");
            if (anchorLinkUser.mUser != null) {
                sb.append("uid=");
                sb.append(anchorLinkUser.mUser.getIdStr());
                sb.append(",name=");
                sb.append(anchorLinkUser.mUser.getRealNickName());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append("pos=");
            sb.append(anchorLinkUser.mUserPosition);
            sb.append(",role=");
            sb.append(anchorLinkUser.mRoleType);
            sb.append(",silence=");
            sb.append(anchorLinkUser.mSilenceStatus);
            sb.append(",linkId=");
            sb.append(anchorLinkUser.mLinkmicIdStr);
            sb.append(",linkType=");
            sb.append(anchorLinkUser.mLinkType);
            sb.append(",isBg=");
            sb.append(anchorLinkUser.isBackground);
            sb.append(",isCPos=");
            sb.append(CPositionModeUtil.isCPositionUser(anchorLinkUser));
            sb.append(",mc=");
            sb.append(anchorLinkUser.mcStatus);
            sb.append(",extra=");
            sb.append(anchorLinkUser.extra);
            sb.append("]");
        }
        sb.append(" preOnlineList.size=");
        if (getPreOnlineUsers() == null) {
            numValueOf2 = 0;
        } else {
            List<AnchorLinkUser> preOnlineUsers = getPreOnlineUsers();
            if (preOnlineUsers != null) {
                numValueOf2 = Integer.valueOf(preOnlineUsers.size());
            } else {
                numValueOf2 = null;
            }
        }
        sb.append(numValueOf2);
        sb.append(" linkerContentMap.size= ");
        if (getLinkerContentMap() == null) {
            numValueOf3 = 0;
        } else {
            Map<Long, RoomLinkerContent> linkerContentMap2 = getLinkerContentMap();
            if (linkerContentMap2 != null) {
                numValueOf3 = Integer.valueOf(linkerContentMap2.size());
            }
        }
        sb.append(numValueOf3);
        sb.append(" ");
        if (getLinkerContentMap() != null && (linkerContentMap = getLinkerContentMap()) != null && (!linkerContentMap.isEmpty())) {
            sb.append("linkerContentMap=");
            sb.append(String.valueOf(getLinkerContentMap()));
            sb.append(" ");
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerLinkedListChangeContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.clientUiInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_client_ui_info, null);
        getDataNode().initWith(reader, META);
    }
}
