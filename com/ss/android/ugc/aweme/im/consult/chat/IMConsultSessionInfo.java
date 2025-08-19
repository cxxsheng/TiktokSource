package com.ss.android.ugc.aweme.im.consult.chat;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMConsultSessionInfo extends SessionInfo {
    public boolean showBackIcon;
    public String source = "msg_center";
    public String bizInfo = "";
    public long consultRole = -1;
    public String spUid = "";
    public String token = "";
    public String consultScene = "";
    public String spSecUid = "";
    public String entranceFrom = "";

    public final String getBizInfo() {
        return this.bizInfo;
    }

    public final long getConsultRole() {
        return this.consultRole;
    }

    public final String getConsultScene() {
        return this.consultScene;
    }

    public final String getEntranceFrom() {
        return this.entranceFrom;
    }

    public final boolean getShowBackIcon() {
        return this.showBackIcon;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getSpSecUid() {
        return this.spSecUid;
    }

    public final String getSpUid() {
        return this.spUid;
    }

    public final String getToken() {
        return this.token;
    }

    public final void setConsultRole(long j) {
        this.consultRole = j;
    }

    public final void setConsultScene(String str) {
        this.consultScene = str;
    }

    public final void setEntranceFrom(String str) {
        this.entranceFrom = str;
    }

    public final void setShowBackIcon(boolean z) {
        this.showBackIcon = z;
    }

    public final void setSpSecUid(String str) {
        this.spSecUid = str;
    }

    public final void setSpUid(String str) {
        this.spUid = str;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    public final void setBizInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bizInfo = str;
    }

    public final void setSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.source = str;
    }
}
