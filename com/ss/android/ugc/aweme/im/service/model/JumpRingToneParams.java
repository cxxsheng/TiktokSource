package com.ss.android.ugc.aweme.im.service.model;

import X.InterfaceC1825850xVM;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class JumpRingToneParams implements Serializable, InterfaceC1825850xVM {
    public final String enterFrom;
    public final String enterMethod;
    public final String mediaType;
    public final String musicId;
    public final String noticeType;
    public String ringtoneSetPanelEnterFrom;
    public String ringtoneSetPanelEnterMethod;
    public final String toUserId;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getNoticeType() {
        return this.noticeType;
    }

    public final String getRingtoneSetPanelEnterFrom() {
        return this.ringtoneSetPanelEnterFrom;
    }

    public final String getRingtoneSetPanelEnterMethod() {
        return this.ringtoneSetPanelEnterMethod;
    }

    public final String getToUserId() {
        return this.toUserId;
    }

    public final void setRingtoneSetPanelEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ringtoneSetPanelEnterFrom = str;
    }

    public final void setRingtoneSetPanelEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ringtoneSetPanelEnterMethod = str;
    }

    public JumpRingToneParams(String str, String enterFrom, String enterMethod, String noticeType, String mediaType, String toUserId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        this.musicId = str;
        this.enterFrom = enterFrom;
        this.enterMethod = enterMethod;
        this.noticeType = noticeType;
        this.mediaType = mediaType;
        this.toUserId = toUserId;
        this.ringtoneSetPanelEnterFrom = "";
        this.ringtoneSetPanelEnterMethod = "";
    }
}
