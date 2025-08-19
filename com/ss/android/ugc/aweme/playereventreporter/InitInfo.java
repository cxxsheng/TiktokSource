package com.ss.android.ugc.aweme.playereventreporter;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class InitInfo {
    public String uid = "";
    public String playerName = "tiktok-ttplayer";
    public String playerVersion = "";

    public final String getPlayerName() {
        return this.playerName;
    }

    public final String getPlayerVersion() {
        return this.playerVersion;
    }

    public final String getUid() {
        return this.uid;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InitInfo(uid='");
        sb.append(this.uid);
        sb.append("', playerName='");
        sb.append(this.playerName);
        sb.append("', playerVersion='");
        sb.append(this.playerVersion);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final void setPlayerName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.playerName = str;
    }

    public final void setPlayerVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.playerVersion = str;
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }
}
