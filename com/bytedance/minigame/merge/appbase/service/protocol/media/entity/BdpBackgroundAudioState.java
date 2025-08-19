package com.bytedance.minigame.merge.appbase.service.protocol.media.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class BdpBackgroundAudioState {
    public int buffered;
    public int currentTime;
    public int duration;
    public boolean paused;
    public int volume;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.paused), Integer.valueOf(this.currentTime), Integer.valueOf(this.duration), Integer.valueOf(this.buffered), Integer.valueOf(this.volume)};
    }

    public final BdpBackgroundAudioState copy(boolean z, int i, int i2, int i3, int i4) {
        return new BdpBackgroundAudioState(z, i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BdpBackgroundAudioState) {
            return CheckNpe.checkEqual(((BdpBackgroundAudioState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BdpBackgroundAudioState:%s,%s,%s,%s,%s", getObjects());
    }

    public final int getBuffered() {
        return this.buffered;
    }

    public final int getCurrentTime() {
        return this.currentTime;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final boolean getPaused() {
        return this.paused;
    }

    public final int getVolume() {
        return this.volume;
    }

    public BdpBackgroundAudioState() {
        this(false, 0, 0, 0, 0);
    }

    public final void setBuffered(int i) {
        this.buffered = i;
    }

    public final void setCurrentTime(int i) {
        this.currentTime = i;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setPaused(boolean z) {
        this.paused = z;
    }

    public final void setVolume(int i) {
        this.volume = i;
    }

    public BdpBackgroundAudioState(boolean z, int i, int i2, int i3, int i4) {
        this.paused = z;
        this.currentTime = i;
        this.duration = i2;
        this.buffered = i3;
        this.volume = i4;
    }
}
