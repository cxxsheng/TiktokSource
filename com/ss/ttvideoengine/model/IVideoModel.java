package com.ss.ttvideoengine.model;

import X.C0IP6;
import X.C469740INl;
import com.ss.ttvideoengine.Resolution;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface IVideoModel {

    public enum Format {
        NONE,
        MP4,
        DASH,
        HLS,
        MP3
    }

    public enum Source {
        None,
        LIVE,
        VOD,
        BARE
    }

    String[] allVideoURLs(Resolution resolution, Map<Integer, String> map);

    String[] getCodecs();

    JSONObject getDnsInfo();

    String getDynamicType();

    JSONObject getMediaInfo();

    JSONObject getMediaInfoWithTargetVideoInfos(List<VideoInfo> list);

    String getSpadea();

    List<C469740INl> getSubInfoList();

    String[] getSupportQualityInfos();

    Resolution[] getSupportResolutions();

    int[] getSupportSubtitleLangs();

    String getVType();

    VideoInfo getVideoInfo(Resolution resolution, int i, Map<Integer, String> map);

    VideoInfo getVideoInfo(Resolution resolution, int i, Map<Integer, String> map, boolean z);

    VideoInfo getVideoInfo(Resolution resolution, Map<Integer, String> map);

    VideoInfo getVideoInfo(Resolution resolution, Map<Integer, String> map, boolean z);

    VideoInfo getVideoInfoByInfoId(int i);

    List<VideoInfo> getVideoInfoList();

    boolean getVideoRefBool(int i);

    float getVideoRefFloat(int i);

    int getVideoRefInt(int i);

    long getVideoRefLong(int i);

    String getVideoRefStr(int i);

    C0IP6 getVideoStyle();

    boolean hasData();

    boolean hasFormat(Format format);

    boolean isSupportBash();

    boolean isSupportHLSSeamlessSwitch();

    String resolutionToString(Resolution resolution);

    void setUpResolution(HashMap<String, Resolution> map);

    String toMediaInfoJsonString();
}
