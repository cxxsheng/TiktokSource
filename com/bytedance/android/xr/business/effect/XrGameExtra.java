package com.bytedance.android.xr.business.effect;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrGameExtra {
    public final String bg_url;
    public final String extra;
    public final int max_count;
    public final int min_count;
    public final boolean need_camera;

    public final String getBg_url() {
        return this.bg_url;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final int getMax_count() {
        return this.max_count;
    }

    public final int getMin_count() {
        return this.min_count;
    }

    public final boolean getNeed_camera() {
        return this.need_camera;
    }

    public XrGameExtra() {
        this(-1, -1, "", true, null);
    }

    public final boolean isAvilable() {
        if (this.min_count >= 0 && this.max_count >= 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("min_count = ");
        sb.append(this.min_count);
        sb.append(", max_count = ");
        sb.append(this.max_count);
        sb.append(", need_camera = ");
        sb.append(this.need_camera);
        sb.append(", bg_url = ");
        sb.append(this.bg_url);
        return StringBuilderCache.release(sb);
    }

    public XrGameExtra(int i, int i2, String bg_url, boolean z, String str) {
        Intrinsics.checkNotNullParameter(bg_url, "bg_url");
        this.min_count = i;
        this.max_count = i2;
        this.bg_url = bg_url;
        this.need_camera = z;
        this.extra = str;
    }
}
