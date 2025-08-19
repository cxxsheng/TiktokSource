package com.ss.android.ugc.aweme.shortvideo.countdown;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.tools.countdown.CountdownShootMode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CountdownState implements State {
    public final CountdownShootMode defaultShootMode;
    public final boolean enableSwitchShootMode;
    public final long maxDuration;
    public final String musicPath;
    public final long sdkRecordTime;
    public final long startTime;
    public final UrlModel taps;
    public final long totalTime;
    public final MutableLiveData<AVMusicWaveBean> waveInfo;

    public final CountdownState copy(String str, UrlModel urlModel, long j, long j2, long j3, long j4, MutableLiveData<AVMusicWaveBean> waveInfo, boolean z, CountdownShootMode defaultShootMode) {
        Intrinsics.checkNotNullParameter(waveInfo, "waveInfo");
        Intrinsics.checkNotNullParameter(defaultShootMode, "defaultShootMode");
        return new CountdownState(str, urlModel, j, j2, j3, j4, waveInfo, z, defaultShootMode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CountdownState)) {
            return false;
        }
        CountdownState countdownState = (CountdownState) obj;
        return Intrinsics.areEqual(this.musicPath, countdownState.musicPath) && Intrinsics.areEqual(this.taps, countdownState.taps) && this.sdkRecordTime == countdownState.sdkRecordTime && this.startTime == countdownState.startTime && this.totalTime == countdownState.totalTime && this.maxDuration == countdownState.maxDuration && Intrinsics.areEqual(this.waveInfo, countdownState.waveInfo) && this.enableSwitchShootMode == countdownState.enableSwitchShootMode && this.defaultShootMode == countdownState.defaultShootMode;
    }

    public int hashCode() {
        String str = this.musicPath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.taps;
        int iHashCode2 = (iHashCode + (urlModel != null ? urlModel.hashCode() : 0)) * 31;
        long j = this.sdkRecordTime;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.startTime;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.totalTime;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.maxDuration;
        return ((((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.waveInfo.hashCode()) * 31) + (this.enableSwitchShootMode ? 1231 : 1237)) * 31) + this.defaultShootMode.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CountdownState(musicPath=");
        sb.append(this.musicPath);
        sb.append(", taps=");
        sb.append(this.taps);
        sb.append(", sdkRecordTime=");
        sb.append(this.sdkRecordTime);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", totalTime=");
        sb.append(this.totalTime);
        sb.append(", maxDuration=");
        sb.append(this.maxDuration);
        sb.append(", waveInfo=");
        sb.append(this.waveInfo);
        sb.append(", enableSwitchShootMode=");
        sb.append(this.enableSwitchShootMode);
        sb.append(", defaultShootMode=");
        sb.append(this.defaultShootMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CountdownShootMode getDefaultShootMode() {
        return this.defaultShootMode;
    }

    public final boolean getEnableSwitchShootMode() {
        return this.enableSwitchShootMode;
    }

    public final long getMaxDuration() {
        return this.maxDuration;
    }

    public final String getMusicPath() {
        return this.musicPath;
    }

    public final long getSdkRecordTime() {
        return this.sdkRecordTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final UrlModel getTaps() {
        return this.taps;
    }

    public final long getTotalTime() {
        return this.totalTime;
    }

    public final MutableLiveData<AVMusicWaveBean> getWaveInfo() {
        return this.waveInfo;
    }

    public CountdownState(String str, UrlModel urlModel, long j, long j2, long j3, long j4, MutableLiveData<AVMusicWaveBean> waveInfo, boolean z, CountdownShootMode defaultShootMode) {
        Intrinsics.checkNotNullParameter(waveInfo, "waveInfo");
        Intrinsics.checkNotNullParameter(defaultShootMode, "defaultShootMode");
        this.musicPath = str;
        this.taps = urlModel;
        this.sdkRecordTime = j;
        this.startTime = j2;
        this.totalTime = j3;
        this.maxDuration = j4;
        this.waveInfo = waveInfo;
        this.enableSwitchShootMode = z;
        this.defaultShootMode = defaultShootMode;
    }
}
