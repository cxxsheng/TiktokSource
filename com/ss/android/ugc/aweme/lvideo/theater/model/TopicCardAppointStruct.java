package com.ss.android.ugc.aweme.lvideo.theater.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.longvideo.LVideoMetaAppointmentInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes45.dex */
public final class TopicCardAppointStruct {

    @SerializedName("appoint_info")
    public LVideoMetaAppointmentInfo appointmentInfo;

    @SerializedName("horizontal_cover")
    public UrlModel horizontalCover;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("vertical_cover")
    public UrlModel verticalCover;

    public final LVideoMetaAppointmentInfo getAppointmentInfo() {
        return this.appointmentInfo;
    }

    public final UrlModel getHorizontalCover() {
        return this.horizontalCover;
    }

    public final String getTitle() {
        return this.title;
    }

    public final UrlModel getVerticalCover() {
        return this.verticalCover;
    }

    public final void setAppointmentInfo(LVideoMetaAppointmentInfo lVideoMetaAppointmentInfo) {
        this.appointmentInfo = lVideoMetaAppointmentInfo;
    }

    public final void setHorizontalCover(UrlModel urlModel) {
        this.horizontalCover = urlModel;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVerticalCover(UrlModel urlModel) {
        this.verticalCover = urlModel;
    }
}
