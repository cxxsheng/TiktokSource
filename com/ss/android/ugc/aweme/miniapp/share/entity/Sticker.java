package com.ss.android.ugc.aweme.miniapp.share.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public abstract class Sticker {

    @SerializedName("rotate")
    public float LIZIZ;

    @SerializedName("scale")
    public float LIZ = 1.0f;

    @SerializedName("x")
    public float LIZJ = 0.5f;

    @SerializedName("y")
    public float LIZLLL = 0.5f;

    public boolean LIZ() {
        if (this.LIZ < 0.0f) {
            this.LIZ = 1.0f;
        }
        float f = this.LIZJ;
        if (f <= 0.0f || f >= 1.0f) {
            this.LIZJ = 0.5f;
        }
        float f2 = this.LIZLLL;
        if (f2 <= 0.0f || f2 >= 1.0f) {
            this.LIZLLL = 0.5f;
            return true;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Sticker{scale=");
        sb.append(this.LIZ);
        sb.append(", rotate=");
        sb.append(this.LIZIZ);
        sb.append(", x=");
        sb.append(this.LIZJ);
        sb.append(", y=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
