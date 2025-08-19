package com.ss.android.ugc.aweme.ktv;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.Serializable;

/* loaded from: classes10.dex */
public final class LyricsLineInfo implements Serializable {
    public int endTime;
    public String lineLyrics;
    public String lineOriginLyrics;
    public String[] lyricsWords;
    public int startTime;
    public int[] wordsDisInterval;

    public final int getEndTime() {
        return this.endTime;
    }

    public final String getLineLyrics() {
        return this.lineLyrics;
    }

    public final String getLineOriginLyrics() {
        return this.lineOriginLyrics;
    }

    public final String[] getLyricsWords() {
        return this.lyricsWords;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final int[] getWordsDisInterval() {
        return this.wordsDisInterval;
    }

    public final LyricsLineInfo getDefault() {
        LyricsLineInfo lyricsLineInfo = new LyricsLineInfo();
        lyricsLineInfo.lineLyrics = "";
        lyricsLineInfo.startTime = UserPublishActiveness.INVALID_VALUE;
        return lyricsLineInfo;
    }

    public final void setEndTime(int i) {
        this.endTime = i;
    }

    public final void setLineLyrics(String str) {
        this.lineLyrics = str;
    }

    public final void setLineOriginLyrics(String str) {
        this.lineOriginLyrics = str;
    }

    public final void setLyricsWords(String[] strArr) {
        this.lyricsWords = strArr;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setWordsDisInterval(int[] iArr) {
        this.wordsDisInterval = iArr;
    }

    public final void copy(LyricsLineInfo lyricsLineInfo, LyricsLineInfo lyricsLineInfo2) {
        int[] iArr;
        int i;
        String[] strArr;
        if (lyricsLineInfo != null) {
            String str = null;
            if (lyricsLineInfo2 != null) {
                iArr = lyricsLineInfo2.wordsDisInterval;
            } else {
                iArr = null;
            }
            lyricsLineInfo.wordsDisInterval = iArr;
            int i2 = 0;
            if (lyricsLineInfo2 != null) {
                i = lyricsLineInfo2.startTime;
            } else {
                i = 0;
            }
            lyricsLineInfo.startTime = i;
            if (lyricsLineInfo2 != null) {
                i2 = lyricsLineInfo2.endTime;
            }
            lyricsLineInfo.endTime = i2;
            if (lyricsLineInfo2 != null) {
                strArr = lyricsLineInfo2.lyricsWords;
            } else {
                strArr = null;
            }
            lyricsLineInfo.lyricsWords = strArr;
            if (lyricsLineInfo2 != null) {
                str = lyricsLineInfo2.lineLyrics;
            }
            lyricsLineInfo.lineLyrics = str;
        }
    }
}
