package com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GameInfo {
    public long accessTime;
    public int engine = 1001;
    public String appid = "";
    public String versionType = "";
    public String version = "";

    public final long getAccessTime() {
        return this.accessTime;
    }

    public final String getAppid() {
        return this.appid;
    }

    public final int getEngine() {
        return this.engine;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getVersionType() {
        return this.versionType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.appid);
        sb.append(':');
        sb.append(this.versionType);
        sb.append(':');
        sb.append(this.engine);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void setAccessTime(long j) {
        this.accessTime = j;
    }

    public final void setEngine(int i) {
        this.engine = i;
    }

    public final void setAppid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appid = str;
    }

    public final void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public final void setVersionType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.versionType = str;
    }
}
