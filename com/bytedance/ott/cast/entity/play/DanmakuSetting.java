package com.bytedance.ott.cast.entity.play;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;

/* loaded from: classes27.dex */
public final class DanmakuSetting {

    @SerializedName("danmaku_area")
    public int LIZ;

    @SerializedName("font_size")
    public int LIZIZ;

    @SerializedName("alpha")
    public float LIZJ = 100.0f;

    @SerializedName("extras")
    public HashMap<String, Object> LIZLLL = new HashMap<>();

    static {
        new Companion(0);
    }

    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(int i) {
            this();
        }
    }

    public final int getDanmakuArea() {
        return this.LIZ;
    }

    public final HashMap<String, Object> getExtras() {
        return this.LIZLLL;
    }

    public final float getFontAlpha() {
        return this.LIZJ;
    }

    public final int getFontSize() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmakuSetting(danmakuArea=");
        sb.append(this.LIZ);
        sb.append(", fontSize=");
        sb.append(this.LIZIZ);
        sb.append(", fontAlpha=");
        sb.append(this.LIZJ);
        sb.append(", extras=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setDanmakuArea(int i) {
        this.LIZ = i;
    }

    public final void setExtras(HashMap<String, Object> map) {
        this.LIZLLL = map;
    }

    public final void setFontAlpha(float f) {
        this.LIZJ = f;
    }

    public final void setFontSize(int i) {
        this.LIZIZ = i;
    }
}
