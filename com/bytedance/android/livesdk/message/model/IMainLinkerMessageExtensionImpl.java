package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C0A1S;
import X.C21248617yr;
import X.C2496209jZ;
import com.bytedance.android.live.base.model.data.ILinkRoomFightCancelInviteContent;
import com.bytedance.android.live.base.model.data.ILinkRoomFightInviteContent;
import com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent;
import com.bytedance.android.live.base.model.data.LinkerGuestInviteContent;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkerBaseInfo;
import com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent;
import com.bytedance.android.livesdk.link.model.ILinkerAnchorStreamSwitchContent;
import com.bytedance.android.livesdk.link.model.ILinkerResumeAudienceContent;
import com.bytedance.android.livesdk.link.model.ILinkerUpdateLinkTypeApplyContent;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.linker.ILinkerChangePlayModeContent;
import com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestApplyContent;
import com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestReplyContent;
import com.bytedance.android.livesdk.message.linker.LinkerApplyStrongReminderContent;
import com.bytedance.android.livesdk.message.linker.LinkerDegradeAlertContent;
import com.bytedance.android.livesdk.message.linker.LinkerEnlargeGuestInviteContent;
import com.bytedance.android.livesdk.message.linker.LinkerLockPositionContent;
import com.bytedance.android.livesdk.message.model.IMainLinkerMessage;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerFollowStrongGuideContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerInvitePrepareContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLinkedListChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLowBalanceForPaidLinkmicContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUILayoutChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeForceOpenCameraContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeReplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateUserContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerAudienceWaitingListChangeContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerAvatarAuditContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerRemoveWaitingUserContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerSysKickOutContent;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainLinkerMessageExtensionImpl extends ModelExtensionBase<ILinkerMessageBridge, IMainLinkerMessage> implements IMainLinkerMessage, C07WH {
    public LinkerConfirmUnsilenceContent linkerConfirmUnsilenceContent;
    public NullableCachedModelProperty<LinkerConfirmUnsilenceContent> linkerConfirmUnsilenceContentDelegate;
    public LinkerPrepareInviteContent linkerPrepareInviteContent;
    public NullableCachedModelProperty<LinkerPrepareInviteContent> linkerPrepareInviteContentDelegate;
    public LinkerPrepareReplyContent linkerPrepareReplyContent;
    public NullableCachedModelProperty<LinkerPrepareReplyContent> linkerPrepareReplyContentDelegate;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerAnchorStreamSwitchContent getAnchorStreamSwitchContent() {
        return getFlexInstance().getAnchorStreamSwitchContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerApplyStrongReminderContent getApplyStrongReminderContent() {
        return getFlexInstance().getApplyStrongReminderContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerAudienceWaitingListChangeContent getAudienceWaitingListChangeContent() {
        return getFlexInstance().getAudienceWaitingListChangeContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerAvatarAuditContent getAvatarAuditContent() {
        return getFlexInstance().getAvatarAuditContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerEnterContentBridge getEnter() {
        return getFlexInstance().getEnter();
    }

    @Override // com.bytedance.android.livesdk.message.model.IMainLinkerMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final String getExtraStr() {
        return getFlexInstance().getExtraStr();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final int getFromChannelFlex() {
        return getFlexInstance().getFromChannelFlex();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerGuestInviteContent getGuestInviteContent() {
        return getFlexInstance().getGuestInviteContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerLeaveContentBridge getLeave() {
        return getFlexInstance().getLeave();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkRoomFightCancelInviteContent getLinkRoomFightCancelInviteContent() {
        return getFlexInstance().getLinkRoomFightCancelInviteContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkRoomFightInviteContent getLinkRoomFightInviteContent() {
        return getFlexInstance().getLinkRoomFightInviteContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkRoomFightReplyContent getLinkRoomFightReplyContent() {
        return getFlexInstance().getLinkRoomFightReplyContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerBaseInfo getLinkerBaseInfo() {
        return getFlexInstance().getLinkerBaseInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerBattleConnectContent getLinkerBattleConnectContent() {
        return getFlexInstance().getLinkerBattleConnectContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerChangeMediaInfoContent getLinkerChangeMediaInfoContent() {
        return getFlexInstance().getLinkerChangeMediaInfoContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerClientUIInfoChangeContent getLinkerClientUIInfoChangeContent() {
        return getFlexInstance().getLinkerClientUIInfoChangeContent();
    }

    @Override // com.bytedance.android.livesdk.message.model.IMainLinkerMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerConfirmUnsilenceContent getLinkerConfirmUnsilenceContent() {
        return this.linkerConfirmUnsilenceContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkRoomFightUpdateContent getLinkerCrossRoomUpdateContentExt() {
        return getFlexInstance().getLinkerCrossRoomUpdateContentExt();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerDegradeAlertContent getLinkerDegradeAlertContent() {
        return getFlexInstance().getLinkerDegradeAlertContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerEnlargeGuestApplyContent getLinkerEnlargeGuestApplyContent() {
        return getFlexInstance().getLinkerEnlargeGuestApplyContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerEnlargeGuestInviteContent getLinkerEnlargeGuestInviteContent() {
        return getFlexInstance().getLinkerEnlargeGuestInviteContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerEnlargeGuestReplyContent getLinkerEnlargeGuestReplyContent() {
        return getFlexInstance().getLinkerEnlargeGuestReplyContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final C2496209jZ getLinkerEnlargeUpdateContent() {
        return getFlexInstance().getLinkerEnlargeUpdateContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final long getLinkerId() {
        return getFlexInstance().getLinkerId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final C0A1S getLinkerInitChatRoomContent() {
        return getFlexInstance().getLinkerInitChatRoomContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerInvitePrepareContent getLinkerInvitePrepareContent() {
        return getFlexInstance().getLinkerInvitePrepareContent();
    }

    @Override // com.bytedance.android.livesdk.message.model.IMainLinkerMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerPrepareInviteContent getLinkerPrepareInviteContent() {
        return this.linkerPrepareInviteContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.IMainLinkerMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public LinkerPrepareReplyContent getLinkerPrepareReplyContent() {
        return this.linkerPrepareReplyContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerRemoveWaitingUserContent getLinkerRemoveWaitingUserContent() {
        return getFlexInstance().getLinkerRemoveWaitingUserContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerResumeAudienceContent getLinkerResumeAudienceContent() {
        return getFlexInstance().getLinkerResumeAudienceContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerUILayoutChangeContent getLinkerUILayoutChangeContent() {
        return getFlexInstance().getLinkerUILayoutChangeContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerLockPositionContent getLockPositionContent() {
        return getFlexInstance().getLockPositionContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerChangePlayModeContent getMChangePlayModeContent() {
        return getFlexInstance().getMChangePlayModeContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerFollowStrongGuideContent getMFollowStrongGuideContent() {
        return getFlexInstance().getMFollowStrongGuideContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerKickOutContent getMKickOut() {
        return getFlexInstance().getMKickOut();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerLinkedListChangeContent getMLinkedListChange() {
        return getFlexInstance().getMLinkedListChange();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final LinkerSysKickOutContent getMLinkerSysKickOutContent() {
        return getFlexInstance().getMLinkerSysKickOutContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerLowBalanceForPaidLinkmicContent getMLowBalanceForPaidLinkContent() {
        return getFlexInstance().getMLowBalanceForPaidLinkContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final int getMType() {
        return getFlexInstance().getMType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerUpdateUserContent getMUpdateUser() {
        return getFlexInstance().getMUpdateUser();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final long getMessageId() {
        return getFlexInstance().getMessageId();
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IPublicAreaCommon getOrInitPublicAreaCommon() {
        return getFlexInstance().getOrInitPublicAreaCommon();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final IPublicAreaCommon getPublicAreaCommon() {
        return getFlexInstance().getPublicAreaCommon();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final long getReceiveNtpTimeFlex(long j) {
        return getFlexInstance().getReceiveNtpTimeFlex(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerRTCActionContent getRtcActionContent() {
        return getFlexInstance().getRtcActionContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final long getScene() {
        return getFlexInstance().getScene();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final long getTimestampFlex() {
        return getFlexInstance().getTimestampFlex();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final long getType() {
        return getFlexInstance().getType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerUpdateLinkTypeApplyContent getUpdateLinkTypeApplyContent() {
        return getFlexInstance().getUpdateLinkTypeApplyContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerUpdateLinkTypeForceOpenCameraContent getUpdateLinkTypeForceOpenCameraContent() {
        return getFlexInstance().getUpdateLinkTypeForceOpenCameraContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final ILinkerUpdateLinkTypeReplyContent getUpdateLinkTypeReplyContent() {
        return getFlexInstance().getUpdateLinkTypeReplyContent();
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public final IBaseUser getUserInMessage() {
        return getFlexInstance().getUserInMessage();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final void setLinkRoomFightCancelInviteContent(ILinkRoomFightCancelInviteContent iLinkRoomFightCancelInviteContent) {
        getFlexInstance().setLinkRoomFightCancelInviteContent(iLinkRoomFightCancelInviteContent);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final void setLinkRoomFightInviteContent(ILinkRoomFightInviteContent iLinkRoomFightInviteContent) {
        getFlexInstance().setLinkRoomFightInviteContent(iLinkRoomFightInviteContent);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final void setLinkRoomFightReplyContent(ILinkRoomFightReplyContent iLinkRoomFightReplyContent) {
        getFlexInstance().setLinkRoomFightReplyContent(iLinkRoomFightReplyContent);
    }

    @Override // com.bytedance.android.livesdk.message.model.IMainLinkerMessage
    public void setLinkerConfirmUnsilenceContent(LinkerConfirmUnsilenceContent linkerConfirmUnsilenceContent) {
        this.linkerConfirmUnsilenceContentDelegate.setValue(linkerConfirmUnsilenceContent);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    public final void setLinkerCrossRoomUpdateContentExt(ILinkRoomFightUpdateContent iLinkRoomFightUpdateContent) {
        getFlexInstance().setLinkerCrossRoomUpdateContentExt(iLinkRoomFightUpdateContent);
    }

    @Override // com.bytedance.android.livesdk.message.model.IMainLinkerMessage
    public void setLinkerPrepareInviteContent(LinkerPrepareInviteContent linkerPrepareInviteContent) {
        this.linkerPrepareInviteContentDelegate.setValue(linkerPrepareInviteContent);
    }

    @Override // com.bytedance.android.livesdk.message.model.IMainLinkerMessage
    public void setLinkerPrepareReplyContent(LinkerPrepareReplyContent linkerPrepareReplyContent) {
        this.linkerPrepareReplyContentDelegate.setValue(linkerPrepareReplyContent);
    }

    public IMainLinkerMessageExtensionImpl() {
        this((ILinkerMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkerMessageBridge.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainLinkerMessageExtensionImpl(ILinkerMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainLinkerMessage.Companion.getClass();
        this.linkerConfirmUnsilenceContentDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMainLinkerMessage.Companion.LIZIZ, null);
        this.linkerPrepareInviteContentDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMainLinkerMessage.Companion.LIZJ, null);
        this.linkerPrepareReplyContentDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMainLinkerMessage.Companion.LIZLLL, null);
    }
}
