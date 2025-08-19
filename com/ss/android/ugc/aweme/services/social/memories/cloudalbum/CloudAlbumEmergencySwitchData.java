package com.ss.android.ugc.aweme.services.social.memories.cloudalbum;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CloudAlbumEmergencySwitchData {

    @SerializedName("switch")
    public int status;

    @SerializedName("notice_title")
    public String noticeTitle = "";

    @SerializedName("notice_content")
    public String noticeContent = "";

    public final String getNoticeContent() {
        return this.noticeContent;
    }

    public final String getNoticeTitle() {
        return this.noticeTitle;
    }

    public final int getStatus() {
        return this.status;
    }

    public final boolean isSwitchOn() {
        if (this.status == 1) {
            return true;
        }
        return false;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setNoticeContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noticeContent = str;
    }

    public final void setNoticeTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noticeTitle = str;
    }
}
