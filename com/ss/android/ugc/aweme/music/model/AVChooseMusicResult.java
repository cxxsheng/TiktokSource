package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.ugc.aweme.creative.SearchParams;
import java.io.Serializable;

/* loaded from: classes9.dex */
public final class AVChooseMusicResult implements Serializable {
    public static final Companion Companion = new Companion();
    public boolean autoPlayMusic;
    public boolean isApplyWholeMusic;
    public boolean isCancelCurrentMusic;
    public boolean isFromAutoMusic;
    public boolean isFromCutMusic;
    public boolean isFromMusicPanel;
    public boolean isLoopSwitchOn;
    public boolean isPreload;
    public boolean isRecommendClip;
    public AVMusic music;
    public String musicEditedFrom;
    public String musicLocalPath;
    public String musicOrigin;
    public Integer musicPlayDuration;
    public int musicPlayInPoint;
    public int musicStart;
    public SearchParams searchParams;
    public long musicDuration = -1;
    public boolean isShowTips = true;
    public boolean addLyricSticker = true;

    public final boolean getAddLyricSticker() {
        return this.addLyricSticker;
    }

    public final boolean getAutoPlayMusic() {
        return this.autoPlayMusic;
    }

    public final AVMusic getMusic() {
        return this.music;
    }

    public final long getMusicDuration() {
        return this.musicDuration;
    }

    public final String getMusicEditedFrom() {
        return this.musicEditedFrom;
    }

    public final String getMusicLocalPath() {
        return this.musicLocalPath;
    }

    public final String getMusicOrigin() {
        return this.musicOrigin;
    }

    public final Integer getMusicPlayDuration() {
        return this.musicPlayDuration;
    }

    public final int getMusicPlayInPoint() {
        return this.musicPlayInPoint;
    }

    public final int getMusicStart() {
        return this.musicStart;
    }

    public final SearchParams getSearchParams() {
        return this.searchParams;
    }

    public final boolean isApplyWholeMusic() {
        return this.isApplyWholeMusic;
    }

    public final boolean isCancelCurrentMusic() {
        return this.isCancelCurrentMusic;
    }

    public final boolean isFromAutoMusic() {
        return this.isFromAutoMusic;
    }

    public final boolean isFromCutMusic() {
        return this.isFromCutMusic;
    }

    public final boolean isFromMusicPanel() {
        return this.isFromMusicPanel;
    }

    public final boolean isLoopSwitchOn() {
        return this.isLoopSwitchOn;
    }

    public final boolean isPreload() {
        return this.isPreload;
    }

    public final boolean isRecommendClip() {
        return this.isRecommendClip;
    }

    public final boolean isShowTips() {
        return this.isShowTips;
    }

    public static final class Companion {
        public static AVChooseMusicResult LIZ() {
            return LIZJ(Boolean.TRUE, "", null, null, 0, null, false);
        }

        public static AVChooseMusicResult LIZJ(Boolean bool, String str, AVMusic aVMusic, String str2, int i, String str3, boolean z) {
            return LIZIZ(bool, str, aVMusic, str2, i, null, -1L, str3, z);
        }

        public static AVChooseMusicResult LIZIZ(Boolean bool, String str, AVMusic aVMusic, String str2, int i, Integer num, long j, String str3, boolean z) {
            boolean zBooleanValue;
            AVChooseMusicResult aVChooseMusicResult = new AVChooseMusicResult();
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            aVChooseMusicResult.setCancelCurrentMusic(zBooleanValue);
            aVChooseMusicResult.setMusicOrigin(str);
            aVChooseMusicResult.setMusic(aVMusic);
            aVChooseMusicResult.setMusicLocalPath(str2);
            aVChooseMusicResult.setMusicStart(i);
            aVChooseMusicResult.setMusicPlayDuration(num);
            aVChooseMusicResult.setMusicDuration(j);
            aVChooseMusicResult.setFromCutMusic(false);
            aVChooseMusicResult.setRecommendClip(false);
            aVChooseMusicResult.setMusicEditedFrom(str3);
            aVChooseMusicResult.setShowTips(z);
            aVChooseMusicResult.setLoopSwitchOn(false);
            return aVChooseMusicResult;
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVChooseMusicResult {\n\tisCancelCurrentMusic = ");
        sb.append(this.isCancelCurrentMusic);
        sb.append("\n\tmusicId = ");
        AVMusic aVMusic = this.music;
        String name = null;
        if (aVMusic != null) {
            str = aVMusic.mid;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("\n\tmusicName = ");
        AVMusic aVMusic2 = this.music;
        if (aVMusic2 != null) {
            name = aVMusic2.getName();
        }
        sb.append(name);
        sb.append("\n\tmusicStart = ");
        sb.append(this.musicStart);
        sb.append("\n\tmusicDuration = ");
        sb.append(this.musicPlayDuration);
        sb.append("\n\tmusicDuration = ");
        sb.append(this.musicDuration);
        sb.append("\n\tisLoopSwitchOn = ");
        sb.append(this.isLoopSwitchOn);
        sb.append("\n\tautoPlayMusic = ");
        sb.append(this.autoPlayMusic);
        sb.append("\n\tmusicPlayInPoint = ");
        sb.append(this.musicPlayInPoint);
        sb.append("\n}");
        return StringBuilderCache.release(sb);
    }

    public final void setAddLyricSticker(boolean z) {
        this.addLyricSticker = z;
    }

    public final void setApplyWholeMusic(boolean z) {
        this.isApplyWholeMusic = z;
    }

    public final void setAutoPlayMusic(boolean z) {
        this.autoPlayMusic = z;
    }

    public final void setCancelCurrentMusic(boolean z) {
        this.isCancelCurrentMusic = z;
    }

    public final void setFromAutoMusic(boolean z) {
        this.isFromAutoMusic = z;
    }

    public final void setFromCutMusic(boolean z) {
        this.isFromCutMusic = z;
    }

    public final void setFromMusicPanel(boolean z) {
        this.isFromMusicPanel = z;
    }

    public final void setLoopSwitchOn(boolean z) {
        this.isLoopSwitchOn = z;
    }

    public final void setMusic(AVMusic aVMusic) {
        this.music = aVMusic;
    }

    public final void setMusicDuration(long j) {
        this.musicDuration = j;
    }

    public final void setMusicEditedFrom(String str) {
        this.musicEditedFrom = str;
    }

    public final void setMusicLocalPath(String str) {
        this.musicLocalPath = str;
    }

    public final void setMusicOrigin(String str) {
        this.musicOrigin = str;
    }

    public final void setMusicPlayDuration(Integer num) {
        this.musicPlayDuration = num;
    }

    public final void setMusicPlayInPoint(int i) {
        this.musicPlayInPoint = i;
    }

    public final void setMusicStart(int i) {
        this.musicStart = i;
    }

    public final void setPreload(boolean z) {
        this.isPreload = z;
    }

    public final void setRecommendClip(boolean z) {
        this.isRecommendClip = z;
    }

    public final void setSearchParams(SearchParams searchParams) {
        this.searchParams = searchParams;
    }

    public final void setShowTips(boolean z) {
        this.isShowTips = z;
    }
}
