package com.ss.android.ugc.aweme.feed.model.longvideo;

import com.ss.android.ugc.aweme.exp.LongVideoHighLightIdsExp;
import com.ss.android.ugc.aweme.exp.PlayletVideoHighLightIdsExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoHighLight;
import com.ss.ugc.aweme.SeriesHighlight;

/* loaded from: classes40.dex */
public final class VideoHighLightIdsKt {
    public static final VideoHighLightIds LIZ(Aweme aweme) {
        boolean z;
        SeriesHighlight seriesHighlight;
        String str;
        String aid;
        String str2;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str3;
        LVideoBriefStruct lVideoBriefStruct;
        LVideoHighLight lVideoHighLight;
        String str4;
        long j;
        EpisodeInfoStructNew episodeInfoStructNew2;
        LVideoHighLight lVideoHighLight2;
        String str5;
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            z = true;
        } else {
            z = false;
        }
        String str6 = "";
        long j2 = 0;
        if (z && ((Boolean) LongVideoHighLightIdsExp.LIZ.getValue()).booleanValue()) {
            LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
            if (lVideoBriefStruct2 != null && (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) != null && ((int) episodeInfoStructNew.episodeType) == 6) {
                EpisodeInfoStructNew episodeInfoStructNew3 = lVideoBriefStruct2.episodeInfo;
                if (episodeInfoStructNew3 == null || (str3 = episodeInfoStructNew3.awemeId) == null || str3.length() <= 0 || (lVideoBriefStruct = aweme.lvideoBrief) == null || (lVideoHighLight = lVideoBriefStruct.highLightInfo) == null || (str4 = lVideoHighLight.highlightItemId) == null || str4.length() <= 0) {
                    return null;
                }
                LVideoBriefStruct lVideoBriefStruct3 = aweme.lvideoBrief;
                if (lVideoBriefStruct3 != null && (lVideoHighLight2 = lVideoBriefStruct3.highLightInfo) != null && (str5 = lVideoHighLight2.authToken) != null) {
                    str6 = str5;
                }
                LVideoBriefStruct lVideoBriefStruct4 = aweme.lvideoBrief;
                if (lVideoBriefStruct4 != null && (episodeInfoStructNew2 = lVideoBriefStruct4.episodeInfo) != null) {
                    j = episodeInfoStructNew2.parentEpisodeType;
                } else {
                    j = 0;
                    if (lVideoBriefStruct4 != null) {
                    }
                    return new VideoHighLightIds(str3, str4, str6, j, j2, VideoHighLightIds.HighlightType.UNDEFINE.getValue());
                }
                EpisodeInfoStructNew episodeInfoStructNew4 = lVideoBriefStruct4.episodeInfo;
                if (episodeInfoStructNew4 != null) {
                    j2 = episodeInfoStructNew4.parentItemCreateTime;
                }
                return new VideoHighLightIds(str3, str4, str6, j, j2, VideoHighLightIds.HighlightType.UNDEFINE.getValue());
            }
        } else {
            if (aweme != null) {
            }
            return null;
        }
        if (aweme.isSeriesAweme() && aweme.seriesHighlight != null && ((Boolean) PlayletVideoHighLightIdsExp.LIZ.getValue()).booleanValue() && (seriesHighlight = aweme.seriesHighlight) != null && (str = seriesHighlight.parentItemId) != null && str.length() > 0 && (aid = aweme.getAid()) != null && aid.length() > 0) {
            SeriesHighlight seriesHighlight2 = aweme.seriesHighlight;
            if (seriesHighlight2 != null && (str2 = seriesHighlight2.authToken) != null) {
                str6 = str2;
            }
            SeriesHighlight seriesHighlight3 = aweme.seriesHighlight;
            if (seriesHighlight3 != null) {
                j2 = seriesHighlight3.parentItemCreateTime;
            }
            return new VideoHighLightIds(str, aid, str6, 0L, j2, VideoHighLightIds.HighlightType.PLAYLET.getValue());
        }
        return null;
    }
}
