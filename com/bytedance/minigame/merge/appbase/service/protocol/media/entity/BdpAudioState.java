package com.bytedance.minigame.merge.appbase.service.protocol.media.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpAudioState {
    public boolean autoPlay;
    public int buffered;
    public long currentTime;
    public long duration;
    public boolean loop;
    public boolean obeyMuteSwitch;
    public boolean paused;
    public String src;
    public long startTime;
    public float volume;

    public final BdpAudioState copy(String str, long j, boolean z, long j2, long j3, boolean z2, int i, boolean z3, boolean z4, float f) {
        return new BdpAudioState(str, j, z, j2, j3, z2, i, z3, z4, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BdpAudioState)) {
            return false;
        }
        BdpAudioState bdpAudioState = (BdpAudioState) obj;
        return Intrinsics.areEqual(this.src, bdpAudioState.src) && this.startTime == bdpAudioState.startTime && this.paused == bdpAudioState.paused && this.currentTime == bdpAudioState.currentTime && this.duration == bdpAudioState.duration && this.obeyMuteSwitch == bdpAudioState.obeyMuteSwitch && this.buffered == bdpAudioState.buffered && this.autoPlay == bdpAudioState.autoPlay && this.loop == bdpAudioState.loop && Float.compare(this.volume, bdpAudioState.volume) == 0;
    }

    public int hashCode() {
        String str = this.src;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.startTime;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        int i2 = this.paused ? 1231 : 1237;
        long j2 = this.currentTime;
        int i3 = (((i + i2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.duration;
        return ((((((((((i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.obeyMuteSwitch ? 1231 : 1237)) * 31) + this.buffered) * 31) + (this.autoPlay ? 1231 : 1237)) * 31) + (this.loop ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.volume);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpAudioState(src=");
        sb.append(this.src);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", paused=");
        sb.append(this.paused);
        sb.append(", currentTime=");
        sb.append(this.currentTime);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", obeyMuteSwitch=");
        sb.append(this.obeyMuteSwitch);
        sb.append(", buffered=");
        sb.append(this.buffered);
        sb.append(", autoPlay=");
        sb.append(this.autoPlay);
        sb.append(", loop=");
        sb.append(this.loop);
        sb.append(", volume=");
        sb.append(this.volume);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final int getBuffered() {
        return this.buffered;
    }

    public final long getCurrentTime() {
        return this.currentTime;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final boolean getLoop() {
        return this.loop;
    }

    public final boolean getObeyMuteSwitch() {
        return this.obeyMuteSwitch;
    }

    public final boolean getPaused() {
        return this.paused;
    }

    public final String getSrc() {
        return this.src;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final float getVolume() {
        return this.volume;
    }

    public BdpAudioState() {
        this(null, 0L, false, 0L, 0L, false, 0, false, false, 0.0f);
    }

    public final void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public final void setBuffered(int i) {
        this.buffered = i;
    }

    public final void setCurrentTime(long j) {
        this.currentTime = j;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setLoop(boolean z) {
        this.loop = z;
    }

    public final void setObeyMuteSwitch(boolean z) {
        this.obeyMuteSwitch = z;
    }

    public final void setPaused(boolean z) {
        this.paused = z;
    }

    public final void setSrc(String str) {
        this.src = str;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setVolume(float f) {
        this.volume = f;
    }

    public BdpAudioState(String str, long j, boolean z, long j2, long j3, boolean z2, int i, boolean z3, boolean z4, float f) {
        this.src = str;
        this.startTime = j;
        this.paused = z;
        this.currentTime = j2;
        this.duration = j3;
        this.obeyMuteSwitch = z2;
        this.buffered = i;
        this.autoPlay = z3;
        this.loop = z4;
        this.volume = f;
    }
}
