package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C09OQ;
import X.C09OR;
import X.C09OS;
import X.C09OT;
import X.C09OU;
import X.C09OV;
import X.C09OW;
import X.C09OX;
import X.C09OY;
import X.C09OZ;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2405709Oa;
import X.C2405809Ob;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.IChannelLinkerApplyContent;
import com.bytedance.android.live.base.model.message.IChannelLinkerCloseContent;
import com.bytedance.android.live.base.model.message.IChannelLinkerCreateContent;
import com.bytedance.android.live.base.model.message.IChannelLinkerEnterContent;
import com.bytedance.android.live.base.model.message.IChannelLinkerInviteContent;
import com.bytedance.android.live.base.model.message.IChannelLinkerKickOutContent;
import com.bytedance.android.live.base.model.message.IChannelLinkerLeaveContent;
import com.bytedance.android.live.base.model.message.IChannelLinkerLinkedListChangeContent;
import com.bytedance.android.live.base.model.message.IChannelLinkerPermitContent;
import com.bytedance.android.live.base.model.message.IChannelLinkerReplyContent;
import com.bytedance.android.live.base.model.message.IChannelLinkerSilenceContent;
import com.bytedance.android.live.base.model.message.ILinkChannelMessage;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.liveinteract.plantform.model.ChannelLinkUser;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.RoomChannelLinkMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkChannelMessage extends BaseLiveMessage implements ILinkChannelMessage, FlexModel.Delegated<ILinkChannelMessage> {
    public static final C2405809Ob Companion = new C2405809Ob();
    public static final InterfaceC21248117ym<LinkChannelMessage> META;
    public static final InterfaceC21252217zR meta_apply_content;
    public static final InterfaceC21252217zR meta_close_content;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_create_content;
    public static final InterfaceC21252217zR meta_enter_content;
    public static final InterfaceC21252217zR meta_invite_content;
    public static final InterfaceC21252217zR meta_kick_out_content;
    public static final InterfaceC21252217zR meta_leave_content;
    public static final InterfaceC21252217zR meta_linked_list_change_content;
    public static final InterfaceC21252217zR meta_linker_id;
    public static final InterfaceC21252217zR meta_message_type;
    public static final InterfaceC21252217zR meta_permit_content;
    public static final InterfaceC21252217zR meta_reply_content;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_silence_status_content;

    @SerializedName("apply_content")
    public ChannelLinkerApplyContent _applyContent;

    @SerializedName("close_content")
    public ChannelLinkerCloseContent _closeContent;

    @SerializedName("create_content")
    public ChannelLinkerCreateContent _createContent;

    @SerializedName("enter_content")
    public ChannelLinkerEnterContent _enterContent;

    @SerializedName("invite_content")
    public ChannelLinkerInviteContent _inviteContent;

    @SerializedName("kick_out_content")
    public ChannelLinkerKickOutContent _kickOutContent;

    @SerializedName("leave_content")
    public ChannelLinkerLeaveContent _leaveContent;

    @SerializedName("linked_list_change_content")
    public ChannelLinkerLinkedListChangeContent _linkedListChangeContent;

    @SerializedName("linker_id")
    public long _linkerId;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public long _messageType;

    @SerializedName("permit_content")
    public ChannelLinkerPermitContent _permitContent;

    @SerializedName("reply_content")
    public ChannelLinkerReplyContent _replyContent;

    @SerializedName(Scene.SCENE_SERVICE)
    public long _scene;

    @SerializedName("silence_status_content")
    public ChannelLinkerSilenceContent _silenceContent;
    public final transient FlexModelDelegate<ILinkChannelMessage> delegate;

    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage
    public ChannelLinkerApplyContent getApplyContent() {
        return this._applyContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage
    public ChannelLinkerCloseContent getCloseContent() {
        return this._closeContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage
    public ChannelLinkerCreateContent getCreateContent() {
        return this._createContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage
    public ChannelLinkerEnterContent getEnterContent() {
        return this._enterContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage
    public ChannelLinkerInviteContent getInviteContent() {
        return this._inviteContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage
    public ChannelLinkerKickOutContent getKickOutContent() {
        return this._kickOutContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage
    public ChannelLinkerLeaveContent getLeaveContent() {
        return this._leaveContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage
    public ChannelLinkerLinkedListChangeContent getLinkedListChangeContent() {
        return this._linkedListChangeContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage
    public long getLinkerId() {
        return this._linkerId;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage
    public long getMessageType() {
        return this._messageType;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage
    public ChannelLinkerPermitContent getPermitContent() {
        return this._permitContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage
    public ChannelLinkerReplyContent getReplyContent() {
        return this._replyContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage
    public long getScene() {
        return this._scene;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage
    public ChannelLinkerSilenceContent getSilenceContent() {
        return this._silenceContent;
    }

    public final ChannelLinkerApplyContent get_applyContent() {
        return this._applyContent;
    }

    public final ChannelLinkerCloseContent get_closeContent() {
        return this._closeContent;
    }

    public final ChannelLinkerCreateContent get_createContent() {
        return this._createContent;
    }

    public final ChannelLinkerEnterContent get_enterContent() {
        return this._enterContent;
    }

    public final ChannelLinkerInviteContent get_inviteContent() {
        return this._inviteContent;
    }

    public final ChannelLinkerKickOutContent get_kickOutContent() {
        return this._kickOutContent;
    }

    public final ChannelLinkerLeaveContent get_leaveContent() {
        return this._leaveContent;
    }

    public final ChannelLinkerLinkedListChangeContent get_linkedListChangeContent() {
        return this._linkedListChangeContent;
    }

    public final long get_linkerId() {
        return this._linkerId;
    }

    public final long get_messageType() {
        return this._messageType;
    }

    public final ChannelLinkerPermitContent get_permitContent() {
        return this._permitContent;
    }

    public final ChannelLinkerReplyContent get_replyContent() {
        return this._replyContent;
    }

    public final long get_scene() {
        return this._scene;
    }

    public final ChannelLinkerSilenceContent get_silenceContent() {
        return this._silenceContent;
    }

    public void setApplyContent(ChannelLinkerApplyContent channelLinkerApplyContent) {
        this._applyContent = channelLinkerApplyContent;
    }

    public void setCloseContent(ChannelLinkerCloseContent channelLinkerCloseContent) {
        this._closeContent = channelLinkerCloseContent;
    }

    public void setCreateContent(ChannelLinkerCreateContent channelLinkerCreateContent) {
        this._createContent = channelLinkerCreateContent;
    }

    public void setEnterContent(ChannelLinkerEnterContent channelLinkerEnterContent) {
        this._enterContent = channelLinkerEnterContent;
    }

    public void setInviteContent(ChannelLinkerInviteContent channelLinkerInviteContent) {
        this._inviteContent = channelLinkerInviteContent;
    }

    public void setKickOutContent(ChannelLinkerKickOutContent channelLinkerKickOutContent) {
        this._kickOutContent = channelLinkerKickOutContent;
    }

    public void setLeaveContent(ChannelLinkerLeaveContent channelLinkerLeaveContent) {
        this._leaveContent = channelLinkerLeaveContent;
    }

    public void setLinkedListChangeContent(ChannelLinkerLinkedListChangeContent channelLinkerLinkedListChangeContent) {
        this._linkedListChangeContent = channelLinkerLinkedListChangeContent;
    }

    public void setLinkerId(long j) {
        this._linkerId = j;
    }

    public void setMessageType(long j) {
        this._messageType = j;
    }

    public void setPermitContent(ChannelLinkerPermitContent channelLinkerPermitContent) {
        this._permitContent = channelLinkerPermitContent;
    }

    public void setReplyContent(ChannelLinkerReplyContent channelLinkerReplyContent) {
        this._replyContent = channelLinkerReplyContent;
    }

    public void setScene(long j) {
        this._scene = j;
    }

    public void setSilenceContent(ChannelLinkerSilenceContent channelLinkerSilenceContent) {
        this._silenceContent = channelLinkerSilenceContent;
    }

    public final void set_applyContent(ChannelLinkerApplyContent channelLinkerApplyContent) {
        this._applyContent = channelLinkerApplyContent;
    }

    public final void set_closeContent(ChannelLinkerCloseContent channelLinkerCloseContent) {
        this._closeContent = channelLinkerCloseContent;
    }

    public final void set_createContent(ChannelLinkerCreateContent channelLinkerCreateContent) {
        this._createContent = channelLinkerCreateContent;
    }

    public final void set_enterContent(ChannelLinkerEnterContent channelLinkerEnterContent) {
        this._enterContent = channelLinkerEnterContent;
    }

    public final void set_inviteContent(ChannelLinkerInviteContent channelLinkerInviteContent) {
        this._inviteContent = channelLinkerInviteContent;
    }

    public final void set_kickOutContent(ChannelLinkerKickOutContent channelLinkerKickOutContent) {
        this._kickOutContent = channelLinkerKickOutContent;
    }

    public final void set_leaveContent(ChannelLinkerLeaveContent channelLinkerLeaveContent) {
        this._leaveContent = channelLinkerLeaveContent;
    }

    public final void set_linkedListChangeContent(ChannelLinkerLinkedListChangeContent channelLinkerLinkedListChangeContent) {
        this._linkedListChangeContent = channelLinkerLinkedListChangeContent;
    }

    public final void set_linkerId(long j) {
        this._linkerId = j;
    }

    public final void set_messageType(long j) {
        this._messageType = j;
    }

    public final void set_permitContent(ChannelLinkerPermitContent channelLinkerPermitContent) {
        this._permitContent = channelLinkerPermitContent;
    }

    public final void set_replyContent(ChannelLinkerReplyContent channelLinkerReplyContent) {
        this._replyContent = channelLinkerReplyContent;
    }

    public final void set_scene(long j) {
        this._scene = j;
    }

    public final void set_silenceContent(ChannelLinkerSilenceContent channelLinkerSilenceContent) {
        this._silenceContent = channelLinkerSilenceContent;
    }

    @ProtoMessage("webcast.im.ChannelLinkerCloseContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class ChannelLinkerCloseContent extends FlexModelBase<IChannelLinkerCloseContent> implements IChannelLinkerCloseContent, InterfaceC2508409lX, C07WH {
        public static final C09OR Companion = new C09OR();
        public static final InterfaceC21248117ym<ChannelLinkerCloseContent> META;
        public static final InterfaceC21252217zR meta_source;
        public final int ChannelLinkerCloseSource_Normal;
        public final int ChannelLinkerCloseSource_SystemForbidden;
        public final int ChannelLinkerCloseSource_Unknown;

        @SerializedName("source")
        public int closeSource;

        public void setCloseSource(int i) {
            getDataNode().set(meta_source, Integer.valueOf(i));
        }

        public final int getChannelLinkerCloseSource_Normal() {
            return this.ChannelLinkerCloseSource_Normal;
        }

        public final int getChannelLinkerCloseSource_SystemForbidden() {
            return this.ChannelLinkerCloseSource_SystemForbidden;
        }

        public final int getChannelLinkerCloseSource_Unknown() {
            return this.ChannelLinkerCloseSource_Unknown;
        }

        public ChannelLinkerCloseContent() {
            super(IChannelLinkerCloseContent.class);
            this.ChannelLinkerCloseSource_Normal = 1;
            this.ChannelLinkerCloseSource_SystemForbidden = 2;
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerCloseContent
        public int getCloseSource() {
            return ((Integer) getDataNode().get(meta_source, Integer.valueOf(this.ChannelLinkerCloseSource_Unknown))).intValue();
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("source", 1, C260330A2a.LIZJ, null);
            meta_source = c21247917yk;
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChannelLinkerCloseContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.ChannelLinkerCloseContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            META = new C21247817yj(ChannelLinkerCloseContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChannelLinkerCloseContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.ChannelLinkerCloseSource_Normal = 1;
            this.ChannelLinkerCloseSource_SystemForbidden = 2;
            getDataNode().initWith(reader, META);
        }
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkChannelMessage> getDelegate() {
        return this.delegate;
    }

    @ProtoMessage("webcast.im.ChannelLinkerCreateContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class ChannelLinkerCreateContent extends FlexModelBase<IChannelLinkerCreateContent> implements IChannelLinkerCreateContent, InterfaceC2508409lX, C07WH {
        public static final C09OS Companion = new C09OS();
        public static final InterfaceC21248117ym<ChannelLinkerCreateContent> META;
        public static final InterfaceC21252217zR meta_link_type;
        public static final InterfaceC21252217zR meta_owner_id;
        public static final InterfaceC21252217zR meta_owner_open_id;
        public static final InterfaceC21252217zR meta_room_id;

        @SerializedName("link_type")
        public long linkType;

        @SerializedName("owner_id")
        public long ownerId;

        @SerializedName("owner_open_id")
        public final String ownerOpenId;

        @SerializedName("room_id")
        public long roomId;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChannelLinkerCreateContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerCreateContent
        public long getLinkType() {
            return ((Long) getDataNode().get(meta_link_type, 0L)).longValue();
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerCreateContent
        public long getOwnerId() {
            return ((Long) getDataNode().get(meta_owner_id, 0L)).longValue();
        }

        public final String getOwnerOpenId() {
            return (String) getDataNode().get(meta_owner_open_id, "");
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerCreateContent
        public long getRoomId() {
            return ((Long) getDataNode().get(meta_room_id, 0L)).longValue();
        }

        public void setLinkType(long j) {
            getDataNode().set(meta_link_type, Long.valueOf(j));
        }

        public void setOwnerId(long j) {
            getDataNode().set(meta_owner_id, Long.valueOf(j));
        }

        public void setRoomId(long j) {
            getDataNode().set(meta_room_id, Long.valueOf(j));
        }

        public ChannelLinkerCreateContent() {
            super(IChannelLinkerCreateContent.class);
        }

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("owner_id", 1, c0a2z, null);
            meta_owner_id = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("room_id", 2, c0a2z, null);
            meta_room_id = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("link_type", 3, c0a2z, null);
            meta_link_type = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("owner_open_id", 5000, C260390A2g.LIZJ, null);
            meta_owner_open_id = c21247917yk4;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChannelLinkerCreateContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.ChannelLinkerCreateContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            META = new C21247817yj(ChannelLinkerCreateContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.ChannelLinkerEnterContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class ChannelLinkerEnterContent extends FlexModelBase<IChannelLinkerEnterContent> implements IChannelLinkerEnterContent, InterfaceC2508409lX, C07WH {
        public static final C09OT Companion = new C09OT();
        public static final InterfaceC21248117ym<ChannelLinkerEnterContent> META;
        public static final InterfaceC21252217zR meta_user_id;

        @SerializedName("user_id")
        public long userId;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChannelLinkerEnterContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerEnterContent
        public long getUserId() {
            return ((Long) getDataNode().get(meta_user_id, 0L)).longValue();
        }

        public void setUserId(long j) {
            getDataNode().set(meta_user_id, Long.valueOf(j));
        }

        public ChannelLinkerEnterContent() {
            super(IChannelLinkerEnterContent.class);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
            meta_user_id = c21247917yk;
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChannelLinkerEnterContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.ChannelLinkerEnterContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            META = new C21247817yj(ChannelLinkerEnterContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.ChannelLinkerInviteContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class ChannelLinkerInviteContent extends FlexModelBase<IChannelLinkerInviteContent> implements IChannelLinkerInviteContent, InterfaceC2508409lX, C07WH {
        public static final C09OU Companion = new C09OU();
        public static final InterfaceC21248117ym<ChannelLinkerInviteContent> META;
        public static final InterfaceC21252217zR meta_invitee_open_id;
        public static final InterfaceC21252217zR meta_invitee_user_id;
        public static final InterfaceC21252217zR meta_inviter_open_id;
        public static final InterfaceC21252217zR meta_inviter_user_id;
        public static final InterfaceC21252217zR meta_prompt;

        @SerializedName("invitee_open_id")
        public final String inviteeOpenId;

        @SerializedName("invitee_user_id")
        public long inviteeUserId;

        @SerializedName("inviter_open_id")
        public final String inviterOpenId;

        @SerializedName("inviter_user_id")
        public long inviterUserId;

        @SerializedName("prompt")
        public String prompt;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChannelLinkerInviteContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        public final String getInviteeOpenId() {
            return (String) getDataNode().get(meta_invitee_open_id, "");
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerInviteContent
        public long getInviteeUserId() {
            return ((Long) getDataNode().get(meta_invitee_user_id, 0L)).longValue();
        }

        public final String getInviterOpenId() {
            return (String) getDataNode().get(meta_inviter_open_id, "");
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerInviteContent
        public long getInviterUserId() {
            return ((Long) getDataNode().get(meta_inviter_user_id, 0L)).longValue();
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerInviteContent
        public String getPrompt() {
            return (String) getDataNode().get(meta_prompt, null);
        }

        public void setInviteeUserId(long j) {
            getDataNode().set(meta_invitee_user_id, Long.valueOf(j));
        }

        public void setInviterUserId(long j) {
            getDataNode().set(meta_inviter_user_id, Long.valueOf(j));
        }

        public void setPrompt(String str) {
            getDataNode().set(meta_prompt, str);
        }

        public ChannelLinkerInviteContent() {
            super(IChannelLinkerInviteContent.class);
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerInviteContent
        public String getInviteeUserIdStr() {
            return UserIdCompat.Companion.userId(Long.valueOf(getInviterUserId()), getInviterOpenId());
        }

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("inviter_user_id", 1, c0a2z, null);
            meta_inviter_user_id = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("invitee_user_id", 2, c0a2z, null);
            meta_invitee_user_id = c21247917yk2;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk3 = new C21247917yk("prompt", 3, c260390A2g, null);
            meta_prompt = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("inviter_open_id", 5000, c260390A2g, null);
            meta_inviter_open_id = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("invitee_open_id", 5001, c260390A2g, null);
            meta_invitee_open_id = c21247917yk5;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChannelLinkerInviteContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.ChannelLinkerInviteContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            META = new C21247817yj(ChannelLinkerInviteContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.ChannelLinkerKickOutContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class ChannelLinkerKickOutContent extends FlexModelBase<IChannelLinkerKickOutContent> implements IChannelLinkerKickOutContent, InterfaceC2508409lX, C07WH {
        public static final C09OV Companion = new C09OV();
        public static final InterfaceC21248117ym<ChannelLinkerKickOutContent> META;
        public static final InterfaceC21252217zR meta_from_user_id;
        public static final InterfaceC21252217zR meta_prompt;

        @SerializedName("from_user_id")
        public long fromUserId;

        @SerializedName("prompt")
        public String prompt;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChannelLinkerKickOutContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerKickOutContent
        public long getFromUserId() {
            return ((Long) getDataNode().get(meta_from_user_id, 0L)).longValue();
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerKickOutContent
        public String getPrompt() {
            return (String) getDataNode().get(meta_prompt, null);
        }

        public void setFromUserId(long j) {
            getDataNode().set(meta_from_user_id, Long.valueOf(j));
        }

        public void setPrompt(String str) {
            getDataNode().set(meta_prompt, str);
        }

        public ChannelLinkerKickOutContent() {
            super(IChannelLinkerKickOutContent.class);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("from_user_id", 1, C0A2Z.LIZJ, null);
            meta_from_user_id = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("prompt", 2, C260390A2g.LIZJ, null);
            meta_prompt = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChannelLinkerKickOutContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.ChannelLinkerKickOutContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247817yj(ChannelLinkerKickOutContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.ChannelLinkerLeaveContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class ChannelLinkerLeaveContent extends FlexModelBase<IChannelLinkerLeaveContent> implements IChannelLinkerLeaveContent, InterfaceC2508409lX, C07WH {
        public static final C09OW Companion = new C09OW();
        public static final InterfaceC21248117ym<ChannelLinkerLeaveContent> META;
        public static final InterfaceC21252217zR meta_user_id;

        @SerializedName("user_id")
        public long userId;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChannelLinkerLeaveContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerLeaveContent
        public long getUserId() {
            return ((Long) getDataNode().get(meta_user_id, 0L)).longValue();
        }

        public void setUserId(long j) {
            getDataNode().set(meta_user_id, Long.valueOf(j));
        }

        public ChannelLinkerLeaveContent() {
            super(IChannelLinkerLeaveContent.class);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
            meta_user_id = c21247917yk;
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChannelLinkerLeaveContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.ChannelLinkerLeaveContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            META = new C21247817yj(ChannelLinkerLeaveContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.ChannelLinkerLinkedListChangeContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class ChannelLinkerLinkedListChangeContent extends FlexModelBase<IChannelLinkerLinkedListChangeContent> implements IChannelLinkerLinkedListChangeContent, InterfaceC2508409lX, C07WH {
        public static final C09OX Companion = new C09OX();
        public static final InterfaceC21248117ym<ChannelLinkerLinkedListChangeContent> META;
        public static final InterfaceC21252217zR meta_channel_linkmic_users;
        public static final InterfaceC21252217zR meta_rtc_room_id_str;
        public static final InterfaceC21252217zR meta_version;

        @SerializedName("channel_linkmic_users")
        public List<ChannelLinkUser> channelLinkmicUserList;

        @SerializedName("rtc_room_id_str")
        public String rtcRoomIdStr;

        @SerializedName("version")
        public long version;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChannelLinkerLinkedListChangeContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerLinkedListChangeContent
        public List<ChannelLinkUser> getChannelLinkmicUserList() {
            return (List) getDataNode().get(meta_channel_linkmic_users, new ArrayList());
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerLinkedListChangeContent
        public String getRtcRoomIdStr() {
            return (String) getDataNode().get(meta_rtc_room_id_str, null);
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerLinkedListChangeContent
        public long getVersion() {
            return ((Long) getDataNode().get(meta_version, 0L)).longValue();
        }

        public void setChannelLinkmicUserList(List<ChannelLinkUser> list) {
            getDataNode().set(meta_channel_linkmic_users, list);
        }

        public void setRtcRoomIdStr(String str) {
            getDataNode().set(meta_rtc_room_id_str, str);
        }

        public void setVersion(long j) {
            getDataNode().set(meta_version, Long.valueOf(j));
        }

        public ChannelLinkerLinkedListChangeContent() {
            super(IChannelLinkerLinkedListChangeContent.class);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("channel_linkmic_users", 1, new C1607280rop(new C21247617yh("webcast.data.ChannelListUser")), AFLambdaS301S0000000_5.get$arr$(1654));
            meta_channel_linkmic_users = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("rtc_room_id_str", 3, C260390A2g.LIZJ, null);
            meta_rtc_room_id_str = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("version", 2, C0A2Z.LIZJ, null);
            meta_version = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChannelLinkerLinkedListChangeContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.ChannelLinkerLinkedListChangeContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            META = new C21247817yj(ChannelLinkerLinkedListChangeContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.ChannelLinkerPermitContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class ChannelLinkerPermitContent extends FlexModelBase<IChannelLinkerPermitContent> implements IChannelLinkerPermitContent, InterfaceC2508409lX, C07WH {
        public static final C09OY Companion = new C09OY();
        public static final InterfaceC21248117ym<ChannelLinkerPermitContent> META;
        public static final InterfaceC21252217zR meta_applicant_open_id;
        public static final InterfaceC21252217zR meta_applicant_user_id;
        public static final InterfaceC21252217zR meta_approver_open_id;
        public static final InterfaceC21252217zR meta_approver_user_id;
        public static final InterfaceC21252217zR meta_permit_result;
        public static final InterfaceC21252217zR meta_prompt;

        @SerializedName("applicant_open_id")
        public final String applicantOpenId;

        @SerializedName("applicant_user_id")
        public long applicantUserId;

        @SerializedName("approver_open_id")
        public final String approverOpenId;

        @SerializedName("approver_user_id")
        public long approverUserId;

        @SerializedName("permit_result")
        public int permitResult;

        @SerializedName("prompt")
        public String prompt;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChannelLinkerPermitContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        public final String getApplicantOpenId() {
            return (String) getDataNode().get(meta_applicant_open_id, "");
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerPermitContent
        public long getApplicantUserId() {
            return ((Long) getDataNode().get(meta_applicant_user_id, 0L)).longValue();
        }

        public final String getApproverOpenId() {
            return (String) getDataNode().get(meta_approver_open_id, "");
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerPermitContent
        public long getApproverUserId() {
            return ((Long) getDataNode().get(meta_approver_user_id, 0L)).longValue();
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerPermitContent
        public int getPermitResult() {
            return ((Integer) getDataNode().get(meta_permit_result, 0)).intValue();
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerPermitContent
        public String getPrompt() {
            return (String) getDataNode().get(meta_prompt, null);
        }

        public void setApplicantUserId(long j) {
            getDataNode().set(meta_applicant_user_id, Long.valueOf(j));
        }

        public void setApproverUserId(long j) {
            getDataNode().set(meta_approver_user_id, Long.valueOf(j));
        }

        public void setPermitResult(int i) {
            getDataNode().set(meta_permit_result, Integer.valueOf(i));
        }

        public void setPrompt(String str) {
            getDataNode().set(meta_prompt, str);
        }

        public ChannelLinkerPermitContent() {
            super(IChannelLinkerPermitContent.class);
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerPermitContent
        public String getApplicantUserIdString() {
            return UserIdCompat.Companion.userId(Long.valueOf(getApplicantUserId()), getApplicantOpenId());
        }

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("applicant_user_id", 1, c0a2z, null);
            meta_applicant_user_id = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("approver_user_id", 2, c0a2z, null);
            meta_approver_user_id = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("permit_result", 3, C260330A2a.LIZJ, null);
            meta_permit_result = c21247917yk3;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk("prompt", 4, c260390A2g, null);
            meta_prompt = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("applicant_open_id", 5000, c260390A2g, null);
            meta_applicant_open_id = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("approver_open_id", 5001, c260390A2g, null);
            meta_approver_open_id = c21247917yk6;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk5, c21247917yk6, c21247917yk3, c21247917yk4};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChannelLinkerPermitContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.ChannelLinkerPermitContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 6);
            META = new C21247817yj(ChannelLinkerPermitContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.ChannelLinkerReplyContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class ChannelLinkerReplyContent extends FlexModelBase<IChannelLinkerReplyContent> implements IChannelLinkerReplyContent, InterfaceC2508409lX, C07WH {
        public static final C09OZ Companion = new C09OZ();
        public static final InterfaceC21248117ym<ChannelLinkerReplyContent> META;
        public static final InterfaceC21252217zR meta_invitee_open_id;
        public static final InterfaceC21252217zR meta_invitee_user_id;
        public static final InterfaceC21252217zR meta_inviter_open_id;
        public static final InterfaceC21252217zR meta_inviter_user_id;
        public static final InterfaceC21252217zR meta_prompt;
        public static final InterfaceC21252217zR meta_reply_result;

        @SerializedName("invitee_open_id")
        public final String inviteeOpenId;

        @SerializedName("invitee_user_id")
        public long inviteeUserId;

        @SerializedName("inviter_open_id")
        public final String inviterOpenId;

        @SerializedName("inviter_user_id")
        public long inviterUserId;

        @SerializedName("prompt")
        public String prompt;

        @SerializedName("reply_result")
        public int replyResult;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChannelLinkerReplyContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        public final String getInviteeOpenId() {
            return (String) getDataNode().get(meta_invitee_open_id, "");
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerReplyContent
        public long getInviteeUserId() {
            return ((Long) getDataNode().get(meta_invitee_user_id, 0L)).longValue();
        }

        public final String getInviterOpenId() {
            return (String) getDataNode().get(meta_inviter_open_id, "");
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerReplyContent
        public long getInviterUserId() {
            return ((Long) getDataNode().get(meta_inviter_user_id, 0L)).longValue();
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerReplyContent
        public String getPrompt() {
            return (String) getDataNode().get(meta_prompt, null);
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerReplyContent
        public int getReplyResult() {
            return ((Integer) getDataNode().get(meta_reply_result, 0)).intValue();
        }

        public void setInviteeUserId(long j) {
            getDataNode().set(meta_invitee_user_id, Long.valueOf(j));
        }

        public void setInviterUserId(long j) {
            getDataNode().set(meta_inviter_user_id, Long.valueOf(j));
        }

        public void setPrompt(String str) {
            getDataNode().set(meta_prompt, str);
        }

        public void setReplyResult(int i) {
            getDataNode().set(meta_reply_result, Integer.valueOf(i));
        }

        public ChannelLinkerReplyContent() {
            super(IChannelLinkerReplyContent.class);
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerReplyContent
        public String getInviteeUserIdString() {
            return UserIdCompat.Companion.userId(Long.valueOf(getInviteeUserId()), getInviteeOpenId());
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerReplyContent
        public String getInviterUserIdString() {
            return UserIdCompat.Companion.userId(Long.valueOf(getInviterUserId()), getInviterOpenId());
        }

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("inviter_user_id", 1, c0a2z, null);
            meta_inviter_user_id = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("invitee_user_id", 2, c0a2z, null);
            meta_invitee_user_id = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("reply_result", 3, C260330A2a.LIZJ, null);
            meta_reply_result = c21247917yk3;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk("prompt", 4, c260390A2g, null);
            meta_prompt = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("inviter_open_id", 5000, c260390A2g, null);
            meta_inviter_open_id = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("invitee_open_id", 5001, c260390A2g, null);
            meta_invitee_open_id = c21247917yk6;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk, c21247917yk4, c21247917yk2, c21247917yk5};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChannelLinkerReplyContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.ChannelLinkerReplyContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 6);
            META = new C21247817yj(ChannelLinkerReplyContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.ChannelLinkerSilenceContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class ChannelLinkerSilenceContent extends FlexModelBase<IChannelLinkerSilenceContent> implements IChannelLinkerSilenceContent, InterfaceC2508409lX, C07WH {
        public static final C2405709Oa Companion = new C2405709Oa();
        public static final InterfaceC21248117ym<ChannelLinkerSilenceContent> META;
        public static final InterfaceC21252217zR meta_ack_message;
        public static final InterfaceC21252217zR meta_from_open_id;
        public static final InterfaceC21252217zR meta_from_user_id;
        public static final InterfaceC21252217zR meta_silence_source;
        public static final InterfaceC21252217zR meta_silence_status;
        public static final InterfaceC21252217zR meta_to_open_id;
        public static final InterfaceC21252217zR meta_to_user_id;
        public static final InterfaceC21252217zR meta_version;

        @SerializedName("ack_message")
        public String ackMessage;

        @SerializedName("from_open_id")
        public final String fromOpenId;

        @SerializedName("from_user_id")
        public long fromUserId;

        @SerializedName("silence_source")
        public int silenceSource;

        @SerializedName("silence_status")
        public int silenceStatus;

        @SerializedName("to_open_id")
        public final String toOpenId;

        @SerializedName("to_user_id")
        public long toUserId;

        @SerializedName("version")
        public long version;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChannelLinkerSilenceContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getSilenceSource$annotations() {
        }

        public static /* synthetic */ void getSilenceStatus$annotations() {
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerSilenceContent
        public String getAckMessage() {
            return (String) getDataNode().get(meta_ack_message, "");
        }

        public final String getFromOpenId() {
            return (String) getDataNode().get(meta_from_open_id, "");
        }

        public final long getFromUserId() {
            return ((Long) getDataNode().get(meta_from_user_id, 0L)).longValue();
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerSilenceContent
        public int getSilenceSource() {
            return ((Integer) getDataNode().get(meta_silence_source, 0)).intValue();
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerSilenceContent
        public int getSilenceStatus() {
            return ((Integer) getDataNode().get(meta_silence_status, 0)).intValue();
        }

        public final String getToOpenId() {
            return (String) getDataNode().get(meta_to_open_id, "");
        }

        public final long getToUserId() {
            return ((Long) getDataNode().get(meta_to_user_id, 0L)).longValue();
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerSilenceContent
        public long getVersion() {
            return ((Long) getDataNode().get(meta_version, 0L)).longValue();
        }

        public void setAckMessage(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            getDataNode().set(meta_ack_message, str);
        }

        public final void setFromUserId(long j) {
            getDataNode().set(meta_from_user_id, Long.valueOf(j));
        }

        public void setSilenceSource(int i) {
            getDataNode().set(meta_silence_source, Integer.valueOf(i));
        }

        public void setSilenceStatus(int i) {
            getDataNode().set(meta_silence_status, Integer.valueOf(i));
        }

        public final void setToUserId(long j) {
            getDataNode().set(meta_to_user_id, Long.valueOf(j));
        }

        public void setVersion(long j) {
            getDataNode().set(meta_version, Long.valueOf(j));
        }

        public ChannelLinkerSilenceContent() {
            super(IChannelLinkerSilenceContent.class);
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerSilenceContent
        public String getFromUserIdString() {
            return UserIdCompat.Companion.userId(Long.valueOf(getFromUserId()), getFromOpenId());
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerSilenceContent
        public String getToUserIdString() {
            return UserIdCompat.Companion.userId(Long.valueOf(getToUserId()), getToOpenId());
        }

        static {
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("silence_status", 1, c260330A2a, null);
            meta_silence_status = c21247917yk;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("from_user_id", 2, c0a2z, null);
            meta_from_user_id = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("to_user_id", 3, c0a2z, null);
            meta_to_user_id = c21247917yk3;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk("ack_message", 4, c260390A2g, null);
            meta_ack_message = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("version", 5, c0a2z, null);
            meta_version = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("silence_source", 8, c260330A2a, null);
            meta_silence_source = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("from_open_id", 5000, c260390A2g, null);
            meta_from_open_id = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("to_open_id", 5001, c260390A2g, null);
            meta_to_open_id = c21247917yk8;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk4, c21247917yk7, c21247917yk8, c21247917yk, c21247917yk3, c21247917yk5, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChannelLinkerSilenceContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.ChannelLinkerSilenceContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 8);
            META = new C21247817yj(ChannelLinkerSilenceContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("webcast.im.ChannelLinkerApplyContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class ChannelLinkerApplyContent extends FlexModelBase<IChannelLinkerApplyContent> implements IChannelLinkerApplyContent, InterfaceC2508409lX, C07WH {
        public static final C09OQ Companion = new C09OQ();
        public static final InterfaceC21248117ym<ChannelLinkerApplyContent> META;
        public static final InterfaceC21252217zR meta_applicant_open_id;
        public static final InterfaceC21252217zR meta_applicant_sec_user_id;
        public static final InterfaceC21252217zR meta_applicant_user;
        public static final InterfaceC21252217zR meta_applicant_user_id;

        @SerializedName("applicant_open_id")
        public final String applicantOpenId;

        @SerializedName("applicant_sec_user_id")
        public String applicantSecUserId;

        @SerializedName("applicant_user")
        public User applicantUser;
        public NullableCachedModelProperty<User> applicantUserDelegate;

        @SerializedName("applicant_user_id")
        public long applicantUserId;

        public final String getApplicantOpenId() {
            return (String) getDataNode().get(meta_applicant_open_id, "");
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerApplyContent
        public String getApplicantSecUserId() {
            return (String) getDataNode().get(meta_applicant_sec_user_id, null);
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerApplyContent
        public User getApplicantUser() {
            return this.applicantUserDelegate.getValue();
        }

        @Override // com.bytedance.android.live.base.model.message.IChannelLinkerApplyContent
        public long getApplicantUserId() {
            return ((Long) getDataNode().get(meta_applicant_user_id, 0L)).longValue();
        }

        public void setApplicantSecUserId(String str) {
            getDataNode().set(meta_applicant_sec_user_id, str);
        }

        public void setApplicantUser(User user) {
            this.applicantUserDelegate.setValue(user);
        }

        public void setApplicantUserId(long j) {
            getDataNode().set(meta_applicant_user_id, Long.valueOf(j));
        }

        public ChannelLinkerApplyContent() {
            super(IChannelLinkerApplyContent.class);
            this.applicantUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_applicant_user, null);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("applicant_user_id", 1, C0A2Z.LIZJ, null);
            meta_applicant_user_id = c21247917yk;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("applicant_sec_user_id", 2, c260390A2g, null);
            meta_applicant_sec_user_id = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("applicant_user", 3, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1653));
            meta_applicant_user = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("applicant_open_id", 5000, c260390A2g, null);
            meta_applicant_open_id = c21247917yk4;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2, c21247917yk4};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChannelLinkerApplyContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.ChannelLinkerApplyContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            META = new C21247817yj(ChannelLinkerApplyContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ChannelLinkerApplyContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.applicantUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_applicant_user, null);
            getDataNode().initWith(reader, META);
        }
    }

    public LinkChannelMessage() {
        this.type = MessageType.CHANNEL_LINKER;
        this.delegate = new FlexModelDelegate<>(ILinkChannelMessage.class, this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 2, c0a2z, null);
        meta_message_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("linker_id", 3, c0a2z, null);
        meta_linker_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(Scene.SCENE_SERVICE, 4, c0a2z, null);
        meta_scene = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("create_content", 5, new C21247617yh("webcast.im.ChannelLinkerCreateContent"), AFLambdaS301S0000000_5.get$arr$(1658));
        meta_create_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("close_content", 6, new C21247617yh("webcast.im.ChannelLinkerCloseContent"), AFLambdaS301S0000000_5.get$arr$(1656));
        meta_close_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("invite_content", 7, new C21247617yh("webcast.im.ChannelLinkerInviteContent"), AFLambdaS301S0000000_5.get$arr$(1660));
        meta_invite_content = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("apply_content", 15, new C21247617yh("webcast.im.ChannelLinkerApplyContent"), AFLambdaS301S0000000_5.get$arr$(1655));
        meta_apply_content = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("reply_content", 8, new C21247617yh("webcast.im.ChannelLinkerReplyContent"), AFLambdaS301S0000000_5.get$arr$(1665));
        meta_reply_content = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("permit_content", 9, new C21247617yh("webcast.im.ChannelLinkerPermitContent"), AFLambdaS301S0000000_5.get$arr$(1664));
        meta_permit_content = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("enter_content", 10, new C21247617yh("webcast.im.ChannelLinkerEnterContent"), AFLambdaS301S0000000_5.get$arr$(1659));
        meta_enter_content = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("leave_content", 11, new C21247617yh("webcast.im.ChannelLinkerLeaveContent"), AFLambdaS301S0000000_5.get$arr$(1662));
        meta_leave_content = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("kick_out_content", 12, new C21247617yh("webcast.im.ChannelLinkerKickOutContent"), AFLambdaS301S0000000_5.get$arr$(1661));
        meta_kick_out_content = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("linked_list_change_content", 13, new C21247617yh("webcast.im.ChannelLinkerLinkedListChangeContent"), AFLambdaS301S0000000_5.get$arr$(1663));
        meta_linked_list_change_content = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("silence_status_content", 14, new C21247617yh("webcast.im.ChannelLinkerSilenceContent"), AFLambdaS301S0000000_5.get$arr$(1666));
        meta_silence_status_content = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1657));
        meta_common = c21247917yk15;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk12, c21247917yk6, c21247917yk14, c21247917yk, c21247917yk9, c21247917yk13, c21247917yk3, c21247917yk7, c21247917yk2, c21247917yk10, c21247917yk11, c21247917yk15, c21247917yk5, c21247917yk8, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkChannelMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomChannelLinkMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 15);
        META = new C21247817yj(LinkChannelMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkChannelMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.ILinkChannelMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkChannelMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkChannelMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.CHANNEL_LINKER;
        this.delegate = new FlexModelDelegate<>(ILinkChannelMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
