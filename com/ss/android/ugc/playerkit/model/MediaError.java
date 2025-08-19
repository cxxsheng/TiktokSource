package com.ss.android.ugc.playerkit.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* loaded from: classes36.dex */
public class MediaError {
    public int LIZ = -1;
    public int LIZIZ;
    public int LIZJ;
    public Map LIZLLL;
    public int codecType;
    public int errorCode;
    public int errorExtra;
    public Object extraInfo;
    public boolean isDash;
    public boolean isSurfaceDiff;
    public String playUrl;
    public String sourceId;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaError{sourceId='");
        sb.append(this.sourceId);
        sb.append('\'');
        sb.append(", codecType=");
        sb.append(this.codecType);
        sb.append(", isDash=");
        sb.append(this.isDash);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", errorExtra=");
        sb.append(this.errorExtra);
        sb.append(", extraInfo=");
        sb.append(this.extraInfo);
        sb.append(", playUrl='");
        sb.append(this.playUrl);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public MediaError(int i, int i2, int i3, String str, Object obj) {
        this.sourceId = str;
        this.codecType = i;
        this.errorCode = i2;
        this.errorExtra = i3;
        this.extraInfo = obj;
    }
}
