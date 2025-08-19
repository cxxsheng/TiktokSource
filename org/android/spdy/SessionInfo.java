package org.android.spdy;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes3.dex */
public class SessionInfo {
    public static int INVALID_PUBLIC_SEQNUM = -1;
    public String certHost;
    public String domain;
    public String host;
    public int mode;
    public int port;
    public String proxyHost;
    public int proxyPort;
    public SessionCb sessionCb;
    public Object sessionUserData;
    public int pubkey_seqnum = INVALID_PUBLIC_SEQNUM;
    public int connTimeoutMs = -1;

    public int getConnectionTimeoutMs() {
        return this.connTimeoutMs;
    }

    public String getDomain() {
        return this.domain;
    }

    public int getMode() {
        return this.mode;
    }

    public int getPubKeySeqNum() {
        return this.pubkey_seqnum;
    }

    public SessionCb getSessionCb() {
        return this.sessionCb;
    }

    public Object getSessonUserData() {
        return this.sessionUserData;
    }

    public String getCertHost() {
        if (this.pubkey_seqnum != INVALID_PUBLIC_SEQNUM) {
            return null;
        }
        return this.certHost;
    }

    public String getAuthority() {
        if (this.proxyHost != null && this.proxyPort != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.host);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(this.port);
            sb.append("/");
            sb.append(this.proxyHost);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(this.proxyPort);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.host);
        sb2.append(Constants.COLON_SEPARATOR);
        sb2.append(this.port);
        return StringBuilderCache.release(sb2);
    }

    public void setCertHost(String str) {
        this.certHost = str;
    }

    public void setConnectionTimeoutMs(int i) {
        this.connTimeoutMs = i;
    }

    public void setPubKeySeqNum(int i) {
        this.pubkey_seqnum = i;
    }

    public SessionInfo(String str, int i, String str2, String str3, int i2, Object obj, SessionCb sessionCb, int i3) {
        this.host = str;
        this.port = i;
        this.domain = str2;
        this.proxyHost = str3;
        this.proxyPort = i2;
        this.sessionUserData = obj;
        this.sessionCb = sessionCb;
        this.mode = i3;
    }
}
