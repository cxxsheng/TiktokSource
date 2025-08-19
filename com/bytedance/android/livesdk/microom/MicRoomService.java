package com.bytedance.android.livesdk.microom;

import X.C06KG;
import X.C06WC;
import X.C0C7H;
import X.C1637706Mq;
import X.C1686506cG;
import X.C1686906cK;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.INavigationService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_MIC_ROOM_ENABLE_LINK_GUEST_OPT;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.microom.enhance.MicRoomCenterCountDownWidget;
import com.bytedance.android.livesdk.microom.enhance.NormalRoomMicListWidget;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* loaded from: classes34.dex */
public class MicRoomService implements IMicRoomService {
    public boolean anchorDisable;
    public int anchorStatus;
    public boolean isLoyalAudience;
    public boolean isPseudoLiving;
    public String micRoomJumpType = "";

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomAnchorGrabMicWidget() {
        return C1637706Mq.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomAnchorTimeControlWidget() {
        return MicRoomAnchorTimeControlWidget.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomAnchorWidget() {
        return C1686506cG.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomAudienceControlWidget() {
        return MicRoomAudienceTimeControlWidget.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomBackUpRoomWidget() {
        return C06KG.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomCenterCountDownWidget() {
        return MicRoomCenterCountDownWidget.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomCountDownWidget() {
        return MicRoomCountDownWidget.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomEnterOfficialWidget() {
        return MicRoomEnterOfficialWidget.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public String getMicRoomJumpType() {
        return this.micRoomJumpType;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getNormalRoomMicListWidget() {
        return NormalRoomMicListWidget.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getNormalRoomShowListWidget() {
        return C06WC.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public boolean isPseudoLiving() {
        return this.isPseudoLiving;
    }

    @Override // com.bytedance.android.live.room.IMiddlewareMicRoomService
    public boolean isLoyalAudience() {
        if (this.isPseudoLiving) {
            this.isLoyalAudience = false;
            return false;
        }
        boolean z = this.isLoyalAudience;
        if (z) {
            return true;
        }
        return z;
    }

    public MicRoomService() {
        ServiceManager.registerService(IMicRoomService.class, this);
        ServiceManager.registerService(IMiddlewareMicRoomService.class, this);
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public boolean disableReEnterRoomForLinkGuest() {
        if (!LIVE_MIC_ROOM_ENABLE_LINK_GUEST_OPT.INSTANCE.getValue().booleanValue()) {
            return false;
        }
        if (RoomContext.vo1() != null && (RoomContext.vo1().isAnchor().getValue().booleanValue() || (RoomContext.vo1().getRoom().getValue() != null && RoomContext.vo1().getRoom().getValue().officialChannelInfo != null && RoomContext.vo1().getRoom().getValue().officialChannelInfo.hasHostPermission))) {
            return false;
        }
        return C0C7H.LJIIJ().LJIIL();
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public String getChangeTypeForLog() {
        Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        if (currentRoom == null) {
            return "";
        }
        if (!isMicRoom(currentRoom) && !"non_carousel_to_carousel_auto".equals(this.micRoomJumpType)) {
            return "";
        }
        if (isMicRoom(currentRoom) && !"carousel_anchor_change_auto".equals(this.micRoomJumpType) && !"carousel_to_non_carousel_auto".equals(this.micRoomJumpType)) {
            return "leave_carousel_room";
        }
        return this.micRoomJumpType;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public Class<? extends LiveRecyclableWidget> getMicRoomOfficialInfoWidget() {
        if (!new SSettingKey<Boolean>() { // from class: X.06G6
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && RoomContext.vo1() != null && RoomContext.vo1().Xm1() != null && RoomContext.vo1().Xm1().getValue() != null && RoomContext.vo1().Xm1().getValue().canTemplateElementLoad("anchor_avatar")) {
            return ((INavigationService) ServiceManager.getService(INavigationService.class)).getNewLiveRoomUserInfoWidgetClass();
        }
        return C1686906cK.class;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public void setAnchorDisable(boolean z) {
        this.anchorDisable = z;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public void setAnchorMicRoomStatus(int i) {
        this.anchorStatus = i;
    }

    @Override // com.bytedance.android.live.room.IMiddlewareMicRoomService
    public void setLoyalAudience(boolean z) {
        this.isLoyalAudience = z;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public void setMicRoomJumpType(String str) {
        this.micRoomJumpType = str;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public void setPseudoLiving(boolean z) {
        this.isPseudoLiving = z;
    }

    @Override // com.bytedance.android.live.room.IMiddlewareMicRoomService
    public boolean isMicRoom(IRoom iRoom) {
        Room room = (Room) iRoom;
        if ((room == null || !room.hasMicRoomField() || room.officialChannelInfo == null) && this.anchorStatus != 2) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.room.IMicRoomService
    public boolean willNext(IRoom iRoom) {
        if (this.anchorDisable) {
            return true;
        }
        Room room = (Room) iRoom;
        if (room.officialChannelInfo == null) {
            return false;
        }
        long jCurrentTimeMillis = LiveNtpUtil.currentTimeMillis() / 1000;
        OfficialChannelInfo officialChannelInfo = room.officialChannelInfo;
        if (officialChannelInfo.endTimeStamp - jCurrentTimeMillis <= officialChannelInfo.forbiddenBeforeEnd) {
            return true;
        }
        return false;
    }
}
