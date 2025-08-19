package com.bytedance.android.shopping.store.home.api;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StoreUIParam implements Serializable {
    public boolean hasHeaderLive;
    public boolean hasHeaderVideo;
    public boolean isTopMode;
    public Integer liveStyle;
    public Integer volume;
    public String materialTitle = "";
    public boolean liveDefaultMute = true;

    public final boolean getHasHeaderLive() {
        return this.hasHeaderLive;
    }

    public final boolean getHasHeaderVideo() {
        return this.hasHeaderVideo;
    }

    public final boolean getLiveDefaultMute() {
        return this.liveDefaultMute;
    }

    public final Integer getLiveStyle() {
        return this.liveStyle;
    }

    public final String getMaterialTitle() {
        return this.materialTitle;
    }

    public final Integer getVolume() {
        return this.volume;
    }

    public final boolean isTopMode() {
        return this.isTopMode;
    }

    public final void setHasHeaderLive(boolean z) {
        this.hasHeaderLive = z;
    }

    public final void setHasHeaderVideo(boolean z) {
        this.hasHeaderVideo = z;
    }

    public final void setLiveDefaultMute(boolean z) {
        this.liveDefaultMute = z;
    }

    public final void setLiveStyle(Integer num) {
        this.liveStyle = num;
    }

    public final void setTopMode(boolean z) {
        this.isTopMode = z;
    }

    public final void setVolume(Integer num) {
        this.volume = num;
    }

    public final void setMaterialTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.materialTitle = str;
    }
}
