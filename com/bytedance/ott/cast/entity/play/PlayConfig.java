package com.bytedance.ott.cast.entity.play;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes44.dex */
public final class PlayConfig {

    @SerializedName("player_type")
    public int LIZ = -1;

    @SerializedName("ui_type")
    public int LIZIZ = 1;

    @SerializedName("danmaku_setting")
    public DanmakuSetting LIZJ = new DanmakuSetting();

    @SerializedName("continuous_play")
    public Integer LIZLLL;

    @SerializedName("keep_play_list")
    public int keepPlayList;

    static {
        new Companion(0);
    }

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final DanmakuSetting getDanmakuSetting() {
        return this.LIZJ;
    }

    public final int getKeepPlayList() {
        return this.keepPlayList;
    }

    public final int getUiType() {
        return this.LIZIZ;
    }

    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(int i) {
            this();
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{");
        sb.append("playerType: ");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append("uiType: ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append("continuousPlay: ");
        sb.append(this.LIZLLL);
        sb.append(',');
        return StringBuilderCache.release(sb);
    }

    public final void LIZJ(int i) {
        this.keepPlayList = i;
    }

    public final void setContinuousPlay(Integer num) {
        this.LIZLLL = num;
    }

    public final void setDanmakuSetting(DanmakuSetting danmakuSetting) {
        this.LIZJ = danmakuSetting;
    }

    public final void setPlayerType(int i) {
        this.LIZ = i;
    }

    public final void setUiType(int i) {
        this.LIZIZ = i;
    }
}
