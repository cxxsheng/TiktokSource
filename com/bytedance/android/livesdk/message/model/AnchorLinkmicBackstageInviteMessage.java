package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2405409Nx;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.AnchorLinkmicBackstageInviteMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class AnchorLinkmicBackstageInviteMessage extends BaseLiveMessage implements FlexModel.Delegated<IAnchorLinkmicBackstageInviteMessageBridge>, IAnchorLinkmicBackstageInviteMessageBridge {
    public static final C2405409Nx Companion = new C2405409Nx();
    public static final InterfaceC21248117ym<AnchorLinkmicBackstageInviteMessage> META;
    public static final InterfaceC21252217zR meta_biz_type;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_invite_source;
    public static final InterfaceC21252217zR meta_invite_type;
    public static final InterfaceC21252217zR meta_invitee_followed_user_ids;
    public static final InterfaceC21252217zR meta_invitee_followed_user_open_ids;
    public static final InterfaceC21252217zR meta_match_type;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_to_open_id;
    public static final InterfaceC21252217zR meta_to_room_id;
    public static final InterfaceC21252217zR meta_to_user_id;

    @SerializedName("biz_type")
    public int _bizType;

    @SerializedName("invite_source")
    public int _inviteSource;

    @SerializedName("invite_type")
    public int _inviteType;

    @SerializedName("invitee_followed_user_ids")
    public String _inviteeFollowedUserIds;

    @SerializedName("invitee_followed_user_open_ids")
    public String _inviteeFollowedUserOpenIds;

    @SerializedName("match_type")
    public int _matchType;

    @SerializedName(Scene.SCENE_SERVICE)
    public int _scene;

    @SerializedName("to_open_id")
    public String _toOpenId;

    @SerializedName("to_room_id")
    public String _toRoomId;

    @SerializedName("to_user_id")
    public String _toUserId;
    public final transient FlexModelDelegate<IAnchorLinkmicBackstageInviteMessageBridge> delegate;

    private final String getInviteeFollowedUserIds() {
        return this._inviteeFollowedUserIds;
    }

    private final String getInviteeFollowedUserOpenIds() {
        return this._inviteeFollowedUserOpenIds;
    }

    private final String getToOpenId() {
        return this._toOpenId;
    }

    private final String getToUserId() {
        return this._toUserId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge
    public int getBizType() {
        return this._bizType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    public int getInviteSource() {
        return this._inviteSource;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    public int getInviteType() {
        return this._inviteType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    public int getMatchType() {
        return this._matchType;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    public int getScene() {
        return this._scene;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    public String getToRoomId() {
        return this._toRoomId;
    }

    public final int get_bizType() {
        return this._bizType;
    }

    public final int get_inviteSource() {
        return this._inviteSource;
    }

    public final int get_inviteType() {
        return this._inviteType;
    }

    public final String get_inviteeFollowedUserIds() {
        return this._inviteeFollowedUserIds;
    }

    public final String get_inviteeFollowedUserOpenIds() {
        return this._inviteeFollowedUserOpenIds;
    }

    public final int get_matchType() {
        return this._matchType;
    }

    public final int get_scene() {
        return this._scene;
    }

    public final String get_toOpenId() {
        return this._toOpenId;
    }

    public final String get_toRoomId() {
        return this._toRoomId;
    }

    public final String get_toUserId() {
        return this._toUserId;
    }

    public final void set_bizType(int i) {
        this._bizType = i;
    }

    public final void set_inviteSource(int i) {
        this._inviteSource = i;
    }

    public final void set_inviteType(int i) {
        this._inviteType = i;
    }

    public final void set_inviteeFollowedUserIds(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._inviteeFollowedUserIds = value;
    }

    public final void set_inviteeFollowedUserOpenIds(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._inviteeFollowedUserOpenIds = value;
    }

    public final void set_matchType(int i) {
        this._matchType = i;
    }

    public final void set_scene(int i) {
        this._scene = i;
    }

    public final void set_toOpenId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._toOpenId = value;
    }

    public final void set_toRoomId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._toRoomId = value;
    }

    public final void set_toUserId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._toUserId = value;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IAnchorLinkmicBackstageInviteMessageBridge> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge, X.InterfaceC21052617Jx
    public String getToRevUid() {
        return UserIdCompat.Companion.userId(getToUserId(), getToOpenId());
    }

    public AnchorLinkmicBackstageInviteMessage() {
        this.type = MessageType.ANCHOR_LINK_MIC_BACKSTAGE_INVITE_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IAnchorLinkmicBackstageInviteMessageBridge.class, this);
        this._toRoomId = "";
        this._toUserId = "";
        this._toOpenId = "";
        this._inviteeFollowedUserIds = "";
        this._inviteeFollowedUserOpenIds = "";
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkmicBackstageInviteMessageBridge
    public String getToRevInviteeFollowedUserIds() {
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        String inviteeFollowedUserIds = getInviteeFollowedUserIds();
        companion.userIdObjects(inviteeFollowedUserIds, getInviteeFollowedUserOpenIds());
        String str = inviteeFollowedUserIds;
        if (str == null) {
            return "";
        }
        return str;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("to_room_id", 3, c260390A2g, null);
        meta_to_room_id = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("match_type", 4, c260330A2a, null);
        meta_match_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("invite_type", 5, c260330A2a, null);
        meta_invite_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(Scene.SCENE_SERVICE, 6, c260330A2a, null);
        meta_scene = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("biz_type", 7, c260330A2a, null);
        meta_biz_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("invite_source", 8, c260330A2a, null);
        meta_invite_source = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("to_user_id", 2, c260390A2g, null);
        meta_to_user_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("to_open_id", 5000, c260390A2g, null);
        meta_to_open_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("invitee_followed_user_ids", 9, c260390A2g, null);
        meta_invitee_followed_user_ids = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("invitee_followed_user_open_ids", 5001, c260390A2g, null);
        meta_invitee_followed_user_open_ids = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1288));
        meta_common = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk10, c21247917yk6, c21247917yk8, c21247917yk11, c21247917yk7, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk9, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorLinkmicBackstageInviteMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AnchorLinkmicBackstageInviteMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247817yj(AnchorLinkmicBackstageInviteMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAnchorLinkmicBackstageInviteMessageBridge>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAnchorLinkmicBackstageInviteMessageBridge>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorLinkmicBackstageInviteMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.ANCHOR_LINK_MIC_BACKSTAGE_INVITE_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IAnchorLinkmicBackstageInviteMessageBridge.class, this);
        this._toRoomId = "";
        this._toUserId = "";
        this._toOpenId = "";
        this._inviteeFollowedUserIds = "";
        this._inviteeFollowedUserOpenIds = "";
        getDelegate().getDataNode().initWith(reader, META);
    }
}
