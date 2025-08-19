package com.ss.android.ugc.aweme.im.sdk.chat.input.live.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes44.dex */
public final class ImAdvancedNoticeStatusResponse extends BaseResponse {
    public static final /* synthetic */ int d = 0;

    @SerializedName("subscribe_info")
    public SubscribeInfo a;

    @SerializedName("status")
    public Integer b = Integer.valueOf(LiveAnnouncementStatus.StatusNormal.getStatus());

    @SerializedName("room_id")
    public Long c = 0L;

    public final Long LJJLIIIJLJLI() {
        return this.c;
    }

    public final SubscribeInfo LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final Integer getStatus() {
        return this.b;
    }

    public final boolean LJJLIIJ() {
        Integer num = this.b;
        int status = LiveAnnouncementStatus.StatusFinish.getStatus();
        if (num == null || num.intValue() != status) {
            Integer num2 = this.b;
            int status2 = LiveAnnouncementStatus.StatusBreak.getStatus();
            if (num2 == null || num2.intValue() != status2) {
                Integer num3 = this.b;
                int status3 = LiveAnnouncementStatus.StatusInvalid.getStatus();
                if (num3 != null && num3.intValue() == status3) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public final LiveAnnouncementStatus LJJZ() {
        Integer num = this.b;
        LiveAnnouncementStatus liveAnnouncementStatus = LiveAnnouncementStatus.StatusLiving;
        int status = liveAnnouncementStatus.getStatus();
        if (num != null && num.intValue() == status) {
            return liveAnnouncementStatus;
        }
        LiveAnnouncementStatus liveAnnouncementStatus2 = LiveAnnouncementStatus.StatusFinish;
        int status2 = liveAnnouncementStatus2.getStatus();
        if (num != null && num.intValue() == status2) {
            return liveAnnouncementStatus2;
        }
        LiveAnnouncementStatus liveAnnouncementStatus3 = LiveAnnouncementStatus.StatusBreak;
        int status3 = liveAnnouncementStatus3.getStatus();
        if (num != null && num.intValue() == status3) {
            return liveAnnouncementStatus3;
        }
        LiveAnnouncementStatus liveAnnouncementStatus4 = LiveAnnouncementStatus.StatusInvalid;
        int status4 = liveAnnouncementStatus4.getStatus();
        if (num != null && num.intValue() == status4) {
            return liveAnnouncementStatus4;
        }
        return LiveAnnouncementStatus.StatusNormal;
    }

    public final void LJJLJ(Long l) {
        this.c = l;
    }

    public final void LJJLJLI(Integer num) {
        this.b = num;
    }

    public final void LJJLL(SubscribeInfo subscribeInfo) {
        this.a = subscribeInfo;
    }
}
