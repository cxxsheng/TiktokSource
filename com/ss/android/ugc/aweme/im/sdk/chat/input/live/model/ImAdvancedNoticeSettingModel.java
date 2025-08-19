package com.ss.android.ugc.aweme.im.sdk.chat.input.live.model;

import X.C20841916aM;
import com.bytedance.keva.Keva;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes38.dex */
public final class ImAdvancedNoticeSettingModel extends BaseResponse {

    @SerializedName("announcement_status")
    public int a;

    @SerializedName("webcast_announcement_info")
    public WebcastAnnouncementInfo b;

    @SerializedName("remind_info")
    public RemindInfo c;

    @SerializedName("can_send")
    public Integer d = 0;

    @SerializedName("send_desc")
    public final String e;

    @SerializedName("introduce")
    public final C20841916aM f;

    @SerializedName("webcast_announcement_info_list")
    public List<WebcastAnnouncementInfo> g;

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final C20841916aM LJJLIIJ() {
        return this.f;
    }

    public final RemindInfo LJJLJ() {
        return this.c;
    }

    public final String LJJLJLI() {
        return this.e;
    }

    public final WebcastAnnouncementInfo LJJLL() {
        return this.b;
    }

    public final boolean LJJZ() {
        if (this.a == AnnouncementSettingStatus.Verify.getValue()) {
            return true;
        }
        return false;
    }

    public final AnnouncementSettingStatus LJJLIIIJLJLI() {
        int i = this.a;
        AnnouncementSettingStatus announcementSettingStatus = AnnouncementSettingStatus.Verify;
        if (i != announcementSettingStatus.getValue()) {
            AnnouncementSettingStatus announcementSettingStatus2 = AnnouncementSettingStatus.Close;
            if (i != announcementSettingStatus2.getValue()) {
                return AnnouncementSettingStatus.Valid;
            }
            return announcementSettingStatus2;
        }
        return announcementSettingStatus;
    }

    public final void LJJZZI() {
        Object next;
        long j = ((Keva) LiveAnnouncementRecordHelper.LIZ.getValue()).getLong("last_appointment_id", 0L);
        List<WebcastAnnouncementInfo> list = this.g;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Long announcementId = ((WebcastAnnouncementInfo) next).getAnnouncementId();
                    if (announcementId != null && announcementId.longValue() == j) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            WebcastAnnouncementInfo webcastAnnouncementInfo = (WebcastAnnouncementInfo) next;
            if (webcastAnnouncementInfo != null) {
                this.b = webcastAnnouncementInfo;
                this.c = webcastAnnouncementInfo.getRemindInfo();
                this.d = webcastAnnouncementInfo.getCanSend();
                return;
            }
        }
        this.a = AnnouncementSettingStatus.Close.getValue();
    }
}
