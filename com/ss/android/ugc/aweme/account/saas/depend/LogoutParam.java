package com.ss.android.ugc.aweme.account.saas.depend;

import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LogoutParam implements Serializable {
    public Dialog dialog;
    public String from;
    public ArrayList<Pair<String, String>> headers;
    public boolean isKickLogout;
    public String logoutType;
    public int protocolType;
    public String reason;
    public String url;
    public final String userId;

    public static /* synthetic */ void getLogoutType$annotations() {
    }

    public final Dialog getDialog() {
        return this.dialog;
    }

    public final String getFrom() {
        return this.from;
    }

    public final ArrayList<Pair<String, String>> getHeaders() {
        return this.headers;
    }

    public final String getLogoutType() {
        return this.logoutType;
    }

    public final int getProtocolType() {
        return this.protocolType;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final boolean isKickLogout() {
        return this.isKickLogout;
    }

    public final void setDialog(Dialog dialog) {
        this.dialog = dialog;
    }

    public final void setFrom(String str) {
        this.from = str;
    }

    public final void setHeaders(ArrayList<Pair<String, String>> arrayList) {
        this.headers = arrayList;
    }

    public final void setKickLogout(boolean z) {
        this.isKickLogout = z;
    }

    public final void setLogoutType(String str) {
        this.logoutType = str;
    }

    public final void setProtocolType(int i) {
        this.protocolType = i;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setReason(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reason = str;
    }

    public LogoutParam(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.userId = userId;
        this.reason = "";
    }
}
