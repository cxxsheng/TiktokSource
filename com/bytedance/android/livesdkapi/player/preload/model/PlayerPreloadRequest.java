package com.bytedance.android.livesdkapi.player.preload.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes52.dex */
public final class PlayerPreloadRequest {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static final class Builder {
        public long LIZ;
        public int LIZIZ = -1;
        public String LIZJ = "";
        public String LIZLLL;

        public final PlayerPreloadRequest LIZ() {
            return new PlayerPreloadRequest(this.LIZJ, this.LIZ, this.LIZLLL, this.LIZIZ);
        }

        public final Builder resolution(String str) {
            this.LIZLLL = str;
            return this;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerPreloadRequest@");
        sb.append(hashCode());
        sb.append(": {delayedTime, preloadType, parallelWithOtherRequests,resolution} = { ");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(false);
        sb.append(',');
        sb.append(this.LIZLLL);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public PlayerPreloadRequest(String str, long j, String str2, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
