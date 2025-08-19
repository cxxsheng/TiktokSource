package com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.rifle;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class GeckoInfo implements Serializable {

    @SerializedName("canvas_type")
    public final int canvasType;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    public final GeckoInfo copy(int i, String str) {
        return new GeckoInfo(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeckoInfo)) {
            return false;
        }
        GeckoInfo geckoInfo = (GeckoInfo) obj;
        return this.canvasType == geckoInfo.canvasType && Intrinsics.areEqual(this.path, geckoInfo.path);
    }

    public int hashCode() {
        int i = this.canvasType * 31;
        String str = this.path;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeckoInfo(canvasType=");
        sb.append(this.canvasType);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCanvasType() {
        return this.canvasType;
    }

    public final String getPath() {
        return this.path;
    }

    public GeckoInfo() {
        this(-1, null);
    }

    public GeckoInfo(int i, String str) {
        this.canvasType = i;
        this.path = str;
    }
}
