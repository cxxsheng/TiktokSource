package com.bytedance.ott.cast.entity.play;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes43.dex */
public final class PlayMediaInfo {
    public int LIZ;
    public int curLoopMode;
    public String curResolution;
    public String curShowResolution;
    public int curShuffle;
    public int curStretch;
    public String dramaId;
    public int featureConfig;
    public int inheritConfig;
    public int skip;
    public List<Float> speeds;
    public String vid;
    public List<Integer> loopModes = CollectionsKt__CollectionsKt.mutableListOf(0, 1);
    public float curSpeed = 1.0f;
    public List<Integer> stretches = CollectionsKt__CollectionsKt.mutableListOf(0, 2);

    public final int getCurLoopMode() {
        return this.curLoopMode;
    }

    public final String getCurResolution() {
        return this.curResolution;
    }

    public final String getCurShowResolution() {
        return this.curShowResolution;
    }

    public final int getCurShuffle() {
        return this.curShuffle;
    }

    public final float getCurSpeed() {
        return this.curSpeed;
    }

    public final int getCurStretch() {
        return this.curStretch;
    }

    public final int getFeatureConfig() {
        return this.featureConfig;
    }

    public final int getInheritConfig() {
        return this.inheritConfig;
    }

    public final int getResolutionMode() {
        return this.LIZ;
    }

    public final int getSkip() {
        return this.skip;
    }

    public final List<Float> getSpeeds() {
        return this.speeds;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaInfo{vid=");
        sb.append(this.vid);
        sb.append(", dramaId='");
        sb.append(this.dramaId);
        sb.append('\'');
        sb.append(", loopMode='");
        sb.append(this.curLoopMode);
        sb.append('\'');
        sb.append(", shuffle='");
        sb.append(this.curShuffle);
        sb.append('\'');
        sb.append(", curSpeed='");
        sb.append(this.curSpeed);
        sb.append('\'');
        sb.append(", curResolution='");
        sb.append(this.curResolution);
        sb.append('\'');
        sb.append(", curShowResolution='");
        sb.append(this.curShowResolution);
        sb.append('\'');
        sb.append(", stretch='");
        sb.append(this.curStretch);
        sb.append('\'');
        sb.append(", loopModes=");
        sb.append(this.loopModes);
        sb.append('\'');
        sb.append(", speeds=");
        sb.append(this.speeds);
        sb.append('\'');
        sb.append(", stretch=");
        sb.append(this.stretches);
        sb.append('\'');
        sb.append(", skip=");
        sb.append(this.skip);
        sb.append('\'');
        sb.append(", inheritConfig=");
        sb.append(this.inheritConfig);
        sb.append('\'');
        sb.append(", featureConfig=");
        sb.append(this.featureConfig);
        sb.append(", resolutionMode=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setCurLoopMode(int i) {
        this.curLoopMode = i;
    }

    public final void setCurResolution(String str) {
        this.curResolution = str;
    }

    public final void setCurShowResolution(String str) {
        this.curShowResolution = str;
    }

    public final void setCurSpeed(float f) {
        this.curSpeed = f;
    }

    public final void setCurStretch(int i) {
        this.curStretch = i;
    }

    public final void setDramaId(String str) {
        this.dramaId = str;
    }

    public final void setFeatureConfig(int i) {
        this.featureConfig = i;
    }

    public final void setInheritConfig(int i) {
        this.inheritConfig = i;
    }

    public final void setResolutionMode(int i) {
        this.LIZ = i;
    }

    public final void setSkip(int i) {
        this.skip = i;
    }

    public final void setSpeeds(List<Float> list) {
        this.speeds = list;
    }

    public final void setVid(String str) {
        this.vid = str;
    }
}
