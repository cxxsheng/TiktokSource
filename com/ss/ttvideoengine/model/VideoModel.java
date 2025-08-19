package com.ss.ttvideoengine.model;

import X.C02HV;
import X.C0IP2;
import X.C0IP3;
import X.C0IP6;
import X.C13RF;
import X.C20081113aw;
import X.C434580GuD;
import X.C469740INl;
import X.C470100IOv;
import X.C470110IOw;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class VideoModel implements IVideoModel {
    public C470110IOw liveVideoRef;
    public int mFlagForMark;
    public JSONObject mJsonInfo;
    public String mKeyseed;
    public HashMap<String, Resolution> mResolutionMap;
    public boolean mURLEncrypted;
    public List<C02HV> videoAdRefList;
    public VideoRef videoRef;
    public VideoRef vodVideoRef;
    public int mSourceType = 1;
    public int mVersion = 1;
    public Map<String, Object> mExtraInfo = new HashMap();

    public int fromMediaInfoJsonObject(JSONObject jSONObject) {
        return -1;
    }

    public int fromMediaInfoJsonString(String str) {
        return -1;
    }

    public JSONObject getJsonInfo() {
        return this.mJsonInfo;
    }

    public int getSourceType() {
        return this.mSourceType;
    }

    public VideoRef getVideoRef() {
        return this.vodVideoRef;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String[] getCodecs() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getCodecs();
        }
        return new String[0];
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public JSONObject getDnsInfo() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getDnsInfo();
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String getDynamicType() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getValueStr(215);
        }
        return "";
    }

    public IVideoModel.Source getSource() {
        IVideoModel.Source source = IVideoModel.Source.None;
        int i = this.mSourceType;
        if (i != 0) {
            if (i == 1) {
                return IVideoModel.Source.VOD;
            }
            return source;
        }
        return IVideoModel.Source.LIVE;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public List<C469740INl> getSubInfoList() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.mSubInfoList;
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String[] getSupportQualityInfos() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getSupportQualityInfos();
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public Resolution[] getSupportResolutions() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getSupportResolutions();
        }
        return new Resolution[0];
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public int[] getSupportSubtitleLangs() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getSupportSubtitleLangs();
        }
        return null;
    }

    public List<C20081113aw> getThumbInfoList() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.mThumbInfoList;
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String getVType() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getValueStr(211);
        }
        return "mp4";
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public List<VideoInfo> getVideoInfoList() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef == null) {
            return Collections.emptyList();
        }
        return videoRef.getVideoInfoList();
    }

    public C0IP2 getVideoSeekTS() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.mSeekTs;
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public C0IP6 getVideoStyle() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.mVideoStyle;
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public boolean hasData() {
        if (this.vodVideoRef == null && this.liveVideoRef == null) {
            return false;
        }
        return true;
    }

    public boolean isLiveSource() {
        if (getSource() == IVideoModel.Source.LIVE) {
            return true;
        }
        return false;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String toMediaInfoJsonString() {
        JSONObject mediaInfo = getMediaInfo();
        if (mediaInfo != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(mediaInfo);
        }
        return null;
    }

    public String toSelectMediaInfoJsonString() {
        JSONObject selectMediaInfo = getSelectMediaInfo();
        if (selectMediaInfo != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(selectMediaInfo);
        }
        return null;
    }

    public boolean isDashSource() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null && videoRef.getValueBool(205).booleanValue()) {
            return true;
        }
        return false;
    }

    public boolean isHlsSource() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null && videoRef.getValueBool(208).booleanValue()) {
            return true;
        }
        return false;
    }

    public boolean isMp4Source() {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null && videoRef.getValueBool(206).booleanValue()) {
            return true;
        }
        return false;
    }

    public List<Integer> getOriginalAudioInfo() {
        VideoRef videoRef = this.vodVideoRef;
        ArrayList arrayList = null;
        if (videoRef == null) {
            return null;
        }
        List<VideoInfo> valueList = videoRef.getValueList(234);
        if (valueList != null && valueList.size() != 0) {
            arrayList = new ArrayList();
            Iterator<VideoInfo> it = valueList.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().getValueInt(42)));
            }
        }
        return arrayList;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String getSpadea() {
        List<VideoInfo> videoInfoList;
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null && (videoInfoList = videoRef.getVideoInfoList()) != null && videoInfoList.size() != 0) {
            Iterator<VideoInfo> it = videoInfoList.iterator();
            while (it.hasNext()) {
                String valueStr = it.next().getValueStr(5);
                if (!TextUtils.isEmpty(valueStr)) {
                    return valueStr;
                }
            }
            return null;
        }
        return null;
    }

    public List<Integer> getSupportedTTSAudioInfo() {
        VideoRef videoRef = this.vodVideoRef;
        ArrayList arrayList = null;
        if (videoRef == null) {
            return null;
        }
        List<VideoInfo> valueList = videoRef.getValueList(231);
        if (valueList != null && valueList.size() != 0) {
            arrayList = new ArrayList();
            Iterator<VideoInfo> it = valueList.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().getValueInt(42)));
            }
        }
        return arrayList;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public boolean isSupportHLSSeamlessSwitch() {
        if (TextUtils.isEmpty(getVideoRefStr(8)) || !hasFormat(IVideoModel.Format.HLS) || !getVideoRefBool(222)) {
            return false;
        }
        return true;
    }

    public String getCodec() {
        VideoInfo videoInfo;
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            if (this.mVersion == 2) {
                boolean z = false;
                for (String str : videoRef.getCodecs()) {
                    if (str.equals("bytevc2")) {
                        return "bytevc2";
                    }
                    if (str.equals("bytevc1")) {
                        z = true;
                    }
                }
                if (!z) {
                    return "h264";
                }
                return "bytevc1";
            }
            List<VideoInfo> videoInfoList = videoRef.getVideoInfoList();
            if (videoInfoList != null && videoInfoList.size() != 0 && (videoInfo = videoInfoList.get(0)) != null) {
                String str2 = videoInfo.mCodecType;
                if (!TextUtils.isEmpty(str2)) {
                    return str2;
                }
            }
        }
        return "h264";
    }

    public Set<IVideoModel.Format> getFormats() {
        HashSet hashSet = new HashSet();
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            if (videoRef.getValueBool(206).booleanValue()) {
                hashSet.add(IVideoModel.Format.MP4);
            } else {
                if (this.vodVideoRef.getValueBool(208).booleanValue()) {
                    hashSet.add(IVideoModel.Format.HLS);
                    return hashSet;
                }
                if (this.vodVideoRef.getValueBool(205).booleanValue() || this.vodVideoRef.getValueBool(207).booleanValue()) {
                    hashSet.add(IVideoModel.Format.DASH);
                    return hashSet;
                }
            }
        }
        return hashSet;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public boolean isSupportBash() {
        if (TextUtils.isEmpty(getVideoRefStr(8))) {
            return false;
        }
        if (hasFormat(IVideoModel.Format.DASH)) {
            String dynamicType = getDynamicType();
            if (!TextUtils.isEmpty(dynamicType) && dynamicType.equals("segment_base")) {
                return true;
            }
        } else if (hasFormat(IVideoModel.Format.MP4) && getVideoRefBool(222) && TextUtils.isEmpty(getSpadea())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public JSONObject getMediaInfo() {
        C0IP3 c0ip3;
        String videoRefStr = getVideoRefStr(211);
        String videoRefStr2 = getVideoRefStr(2);
        int videoRefInt = getVideoRefInt(3);
        List<VideoInfo> videoInfoList = getVideoInfoList();
        if (videoInfoList != null) {
            try {
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                Iterator<VideoInfo> it = videoInfoList.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toMediaInfo());
                }
                VideoRef videoRef = this.vodVideoRef;
                if (videoRef != null && (c0ip3 = videoRef.mMaskInfo) != null) {
                    arrayList.add(c0ip3.LIZIZ());
                }
                map.put("format", videoRefStr);
                map.put("vid", videoRefStr2);
                map.put("bid", getVideoRefStr(246));
                map.put("category", Integer.valueOf(getVideoRefInt(232)));
                if (getVideoRefFloat(261) > 0.0f) {
                    map.put("sr_potential", Float.valueOf(getVideoRefFloat(261)));
                }
                map.put("duration", Integer.valueOf(videoRefInt));
                int i = this.mFlagForMark;
                if (i > 0) {
                    map.put("mark_flags", Integer.valueOf(i));
                }
                Map<String, Object> map2 = this.mExtraInfo;
                if (map2 != null && !map2.isEmpty()) {
                    for (Map.Entry<String, Object> entry : this.mExtraInfo.entrySet()) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
                map.put("infos", arrayList);
                VideoRef videoRef2 = this.vodVideoRef;
                if (videoRef2 != null) {
                    map.put("pallas_vid_labels", videoRef2.getValueStr(237));
                }
                return new JSONObject(map);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.tt.mo.VideoModel", "gmedi", "java/lang/Throwable", ProfileManager.VERSION);
                TTVideoEngineLog.d(th);
                return null;
            }
        }
        return null;
    }

    public JSONObject getSelectMediaInfo() {
        String videoRefStr = getVideoRefStr(211);
        String videoRefStr2 = getVideoRefStr(2);
        int videoRefInt = getVideoRefInt(3);
        List<VideoInfo> videoInfoList = getVideoInfoList();
        if (videoInfoList != null) {
            try {
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                Iterator<VideoInfo> it = videoInfoList.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toSelectMediaInfo());
                }
                Map<String, Object> map2 = this.mExtraInfo;
                if (map2 != null && !map2.isEmpty()) {
                    for (Map.Entry<String, Object> entry : this.mExtraInfo.entrySet()) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
                map.put("format", videoRefStr);
                map.put("vid", videoRefStr2);
                map.put("duration", Integer.valueOf(videoRefInt));
                map.put("infos", arrayList);
                return new JSONObject(map);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.tt.mo.VideoModel", "gselmedi", "java/lang/Throwable", ProfileManager.VERSION);
                TTVideoEngineLog.d(th);
                return null;
            }
        }
        return null;
    }

    public String[] allVideoURLs(Resolution resolution) {
        return allVideoURLs(resolution, null);
    }

    public void setVideoRef(VideoRef videoRef) {
        this.vodVideoRef = videoRef;
        setUpResolution(this.mResolutionMap);
    }

    public void updateMarkFlag(int i) {
        this.mFlagForMark = i | this.mFlagForMark;
    }

    public VideoInfo getVideoInfo(Map<Integer, String> map) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getVideoInfo(map);
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public boolean getVideoRefBool(int i) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getValueBool(i).booleanValue();
        }
        return false;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public float getVideoRefFloat(int i) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getValueFloat(i);
        }
        return 0.0f;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public int getVideoRefInt(int i) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getValueInt(i);
        }
        return -1;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public long getVideoRefLong(int i) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getValueLong(i);
        }
        return 0L;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String getVideoRefStr(int i) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getValueStr(i);
        }
        return "";
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String resolutionToString(Resolution resolution) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.resolutionToString(resolution);
        }
        return resolution.toString(VideoRef.TYPE_VIDEO);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public void setUpResolution(HashMap<String, Resolution> map) {
        this.mResolutionMap = map;
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            videoRef.setUpResolution(map);
        }
    }

    public String toMediaInfoJsonStringWithTargetVideoInfos(List<VideoInfo> list) {
        JSONObject mediaInfoWithTargetVideoInfos = getMediaInfoWithTargetVideoInfos(list);
        if (mediaInfoWithTargetVideoInfos != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(mediaInfoWithTargetVideoInfos);
        }
        return null;
    }

    public int getPreloadInterval(Resolution resolution) {
        VideoInfo videoInfo;
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null && (videoInfo = videoRef.getVideoInfo(resolution, null)) != null) {
            return videoInfo.getValueInt(13);
        }
        return 0;
    }

    public List<Integer> getSupportInfoId(int i) {
        VideoRef videoRef = this.vodVideoRef;
        ArrayList arrayList = null;
        if (videoRef == null) {
            return null;
        }
        List<VideoInfo> videoInfoList = videoRef.getVideoInfoList();
        if (videoInfoList != null && videoInfoList.size() != 0) {
            arrayList = new ArrayList();
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo.getMediatype() == i) {
                    arrayList.add(Integer.valueOf(videoInfo.mInfoId));
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public VideoInfo getVideoInfoByInfoId(int i) {
        VideoRef videoRef;
        List<VideoInfo> videoInfoList;
        if (i >= 0 && (videoRef = this.vodVideoRef) != null && (videoInfoList = videoRef.getVideoInfoList()) != null && videoInfoList.size() != 0) {
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo.mInfoId == i) {
                    return videoInfo;
                }
            }
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public boolean hasFormat(IVideoModel.Format format) {
        if (this.vodVideoRef == null) {
            return false;
        }
        int i = C470100IOv.LIZ[format.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                return this.vodVideoRef.getValueBool(205).booleanValue();
            }
            return this.vodVideoRef.getValueBool(206).booleanValue();
        }
        return this.vodVideoRef.getValueBool(208).booleanValue();
    }

    public void initWithJson(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        jSONObject.put("mb_refactor", true);
        extractFields(new JSONObject().put("video_info", new JSONObject().put("data", jSONObject)));
    }

    public void initWithVideoModelParamForVer1(C13RF c13rf) throws JSONException {
        if (c13rf == null) {
            return;
        }
        if (PlayerSettingCenter.getDashJsonExtraConversionOptimize()) {
            this.mJsonInfo = c13rf.LIZ();
        } else {
            this.mJsonInfo = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c13rf.LIZ()));
        }
        this.mVersion = 1;
        VideoRef videoRef = new VideoRef();
        videoRef.setVersion(this.mVersion);
        videoRef.setValue(219, this.mURLEncrypted);
        videoRef.setValueStr(218, this.mKeyseed);
        videoRef.initWithVideoModelParamForVer1(c13rf);
        this.videoRef = videoRef;
        this.vodVideoRef = videoRef;
        setUpResolution(this.mResolutionMap);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public JSONObject getMediaInfoWithTargetVideoInfos(List<VideoInfo> list) {
        C0IP3 c0ip3;
        String videoRefStr = getVideoRefStr(211);
        String videoRefStr2 = getVideoRefStr(2);
        int videoRefInt = getVideoRefInt(3);
        if (list != null) {
            try {
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                Iterator<VideoInfo> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toMediaInfo());
                }
                VideoRef videoRef = this.vodVideoRef;
                if (videoRef != null && (c0ip3 = videoRef.mMaskInfo) != null) {
                    arrayList.add(c0ip3.LIZIZ());
                }
                map.put("format", videoRefStr);
                map.put("vid", videoRefStr2);
                map.put("bid", getVideoRefStr(246));
                map.put("category", Integer.valueOf(getVideoRefInt(232)));
                map.put("duration", Integer.valueOf(videoRefInt));
                map.put("mark_flags", Integer.valueOf(this.mFlagForMark));
                map.put("infos", arrayList);
                VideoRef videoRef2 = this.vodVideoRef;
                if (videoRef2 != null) {
                    map.put("pallas_vid_labels", videoRef2.getValueStr(237));
                }
                return new JSONObject(map);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.tt.mo.VideoModel", "gmediwtarviinf1", "java/lang/Throwable", ProfileManager.VERSION);
                TTVideoEngineLog.d(th);
                return null;
            }
        }
        return null;
    }

    public VideoInfo getVideoInfo(Resolution resolution) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef == null) {
            return null;
        }
        return videoRef.getVideoInfo(resolution, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.02HV, java.lang.Object] */
    public void extractFields(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            this.mJsonInfo = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.mo.VideoModel", "extfie1", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.e("VideoModel", "generate mJsonInfo error");
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("video_info");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
            this.mVersion = 1;
            VideoRef videoRef = new VideoRef();
            videoRef.setVersion(this.mVersion);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("data");
            videoRef.setValue(219, this.mURLEncrypted);
            videoRef.setValueStr(218, this.mKeyseed);
            videoRef.extractFields(jSONObjectOptJSONObject2);
            this.videoRef = videoRef;
            this.vodVideoRef = videoRef;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("video_ad_list");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            this.videoAdRefList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    ?? r1 = new Object() { // from class: X.02HV
                        public List<String> LIZ;
                        public List<String> LIZIZ;
                        public List<String> LIZJ;

                        public final void LIZ(JSONObject jSONObject2) {
                            jSONObject2.optLong("id");
                            jSONObject2.optString("log_extra");
                            jSONObject2.optInt("skip_time");
                            jSONObject2.optInt("patch_position");
                            jSONObject2.optInt("duration");
                            jSONObject2.optString("external_url");
                            try {
                                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "play_track_url_list");
                                if (jSONArray != null) {
                                    this.LIZ = LIZIZ(jSONArray, new String[1]);
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.tt.mo.vid24", "extfie1", "org/json/JSONException", ProfileManager.VERSION);
                            }
                            try {
                                JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "playover_track_url_list");
                                if (jSONArray2 != null) {
                                    this.LIZIZ = LIZIZ(jSONArray2, new String[1]);
                                }
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.tt.mo.vid24", "extfie1", "org/json/JSONException", ProfileManager.VERSION);
                            }
                            try {
                                JSONArray jSONArray3 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "action_track_url_list");
                                if (jSONArray3 != null) {
                                    this.LIZJ = LIZIZ(jSONArray3, new String[1]);
                                }
                            } catch (JSONException e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.tt.mo.vid24", "extfie1", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }

                        public static List<String> LIZIZ(Object obj, String[] strArr) {
                            if (strArr.length > 0) {
                                strArr[0] = null;
                            }
                            try {
                                if (obj instanceof String) {
                                    ArrayList arrayList = new ArrayList();
                                    String str = (String) obj;
                                    arrayList.add(str);
                                    if (strArr.length > 0) {
                                        strArr[0] = str;
                                    }
                                    return arrayList;
                                }
                                JSONArray jSONArray = (JSONArray) obj;
                                int length = jSONArray.length();
                                if (length == 0) {
                                    return null;
                                }
                                ArrayList arrayList2 = new ArrayList();
                                for (int i2 = 0; i2 < length; i2++) {
                                    String string = JSONArrayProtectorUtils.getString(jSONArray, i2);
                                    if (!TextUtils.isEmpty(string)) {
                                        arrayList2.add(string);
                                    }
                                }
                                if (arrayList2.isEmpty()) {
                                    return null;
                                }
                                if (strArr.length > 0) {
                                    strArr[0] = jSONArray.toString();
                                }
                                return arrayList2;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.tt.mo.vid24", "patraur", "java/lang/Exception", ProfileManager.VERSION);
                                return null;
                            }
                        }
                    };
                    r1.LIZ(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i));
                    this.videoAdRefList.add(r1);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.mo.VideoModel", "extfie1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("live_info");
        if (jSONObjectOptJSONObject3 != null) {
            this.mSourceType = 0;
            this.liveVideoRef = new C470110IOw();
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("data");
            C470110IOw c470110IOw = this.liveVideoRef;
            c470110IOw.getClass();
            if (jSONObjectOptJSONObject4 != null) {
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("live_info");
                try {
                    if (jSONObjectOptJSONObject5.has("live_0")) {
                        C434580GuD c434580GuD = new C434580GuD();
                        c470110IOw.LIZ = c434580GuD;
                        c434580GuD.LIZ(JSONObjectProtectorUtils.getJSONObject(jSONObjectOptJSONObject5, "live_0"));
                    }
                    if (jSONObjectOptJSONObject5.has("live_1")) {
                        C434580GuD c434580GuD2 = new C434580GuD();
                        c470110IOw.LIZIZ = c434580GuD2;
                        c434580GuD2.LIZ(JSONObjectProtectorUtils.getJSONObject(jSONObjectOptJSONObject5, "live_1"));
                    }
                    jSONObjectOptJSONObject5.optInt("backup_status");
                    jSONObjectOptJSONObject5.optInt("live_status");
                    jSONObjectOptJSONObject5.optInt("status");
                    jSONObjectOptJSONObject5.optLong("start_time");
                    jSONObjectOptJSONObject5.optLong("end_time");
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.tt.mo.liv359", "extfie1", "org/json/JSONException", ProfileManager.VERSION);
                    TTVideoEngineLog.d(e2);
                }
                jSONObjectOptJSONObject4.optString("user_id");
                jSONObjectOptJSONObject4.optString("live_id");
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("PlayInfoList");
        if ((jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) || !TextUtils.isEmpty(jSONObject.optString("VideoID")) || !TextUtils.isEmpty(jSONObject.optString("Vid"))) {
            if (jSONObject.optInt("Version") == 4) {
                this.mVersion = 4;
            } else {
                this.mVersion = 2;
            }
            VideoRef videoRef2 = new VideoRef();
            this.vodVideoRef = videoRef2;
            videoRef2.setVersion(this.mVersion);
            this.vodVideoRef.extractFields(jSONObject);
        }
        setUpResolution(this.mResolutionMap);
    }

    public void setVideoRefBool(int i, boolean z) {
        if (i == 219) {
            this.mURLEncrypted = z;
        }
    }

    public void addExtraInfo(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.mExtraInfo.put(str, obj);
        }
    }

    public void setVideoRefStr(int i, String str) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            videoRef.setValueStr(i, str);
        }
        if (i == 218) {
            this.mKeyseed = str;
        }
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public String[] allVideoURLs(Resolution resolution, Map<Integer, String> map) {
        C434580GuD c434580GuD;
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.allVideoURLs(resolution, map);
        }
        C470110IOw c470110IOw = this.liveVideoRef;
        if (c470110IOw != null && ((c434580GuD = c470110IOw.LIZ) != null || (c434580GuD = c470110IOw.LIZIZ) != null)) {
            return c434580GuD.LIZJ;
        }
        return new String[0];
    }

    public int getPreloadInterval(Resolution resolution, Map<Integer, String> map) {
        VideoInfo videoInfo;
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null && (videoInfo = videoRef.getVideoInfo(resolution, map)) != null) {
            videoInfo.getValueInt(13);
            return 0;
        }
        return 0;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public VideoInfo getVideoInfo(Resolution resolution, Map<Integer, String> map) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getVideoInfo(resolution, map);
        }
        return null;
    }

    public VideoInfo getVideoInfo(Resolution resolution, boolean z) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef == null) {
            return null;
        }
        return getVideoInfo(resolution, videoRef.getValueInt(7), null, z);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public VideoInfo getVideoInfo(Resolution resolution, int i, Map<Integer, String> map) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return videoRef.getVideoInfo(resolution, i, map);
        }
        return null;
    }

    public VideoInfo getVideoInfo(Resolution resolution, int i, boolean z) {
        if (this.vodVideoRef == null) {
            return null;
        }
        return getVideoInfo(resolution, i, null, z);
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public VideoInfo getVideoInfo(Resolution resolution, Map<Integer, String> map, boolean z) {
        VideoRef videoRef = this.vodVideoRef;
        if (videoRef != null) {
            return getVideoInfo(resolution, videoRef.getValueInt(7), map, z);
        }
        return null;
    }

    @Override // com.ss.ttvideoengine.model.IVideoModel
    public VideoInfo getVideoInfo(Resolution resolution, int i, Map<Integer, String> map, boolean z) {
        String str;
        VideoInfo videoInfo = getVideoInfo(resolution, i, map);
        if (!z) {
            return videoInfo;
        }
        String[] allQualityInfos = TTVideoEngine.getAllQualityInfos();
        int i2 = 0;
        if (allQualityInfos.length > 0 && map != null && map.containsKey(32)) {
            int length = allQualityInfos.length - 1;
            if (videoInfo == null && (str = map.get(32)) != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= allQualityInfos.length) {
                        break;
                    }
                    if (allQualityInfos[i3].equals(str)) {
                        length = i3;
                        break;
                    }
                    i3++;
                }
                int length2 = length;
                do {
                    map.put(32, allQualityInfos[length2]);
                    videoInfo = getVideoInfo(resolution, i, map);
                    if (videoInfo != null) {
                        return videoInfo;
                    }
                    length2 = ((length2 + allQualityInfos.length) - 1) % allQualityInfos.length;
                } while (length2 != length);
            }
        }
        Resolution[] allResolutions = Resolution.getAllResolutions();
        if (allResolutions.length <= 0) {
            return videoInfo;
        }
        int length3 = allResolutions.length - 1;
        if (resolution != null) {
            while (true) {
                if (i2 >= allResolutions.length) {
                    break;
                }
                if (allResolutions[i2].getIndex() == resolution.getIndex()) {
                    length3 = i2;
                    break;
                }
                i2++;
            }
        }
        int length4 = length3;
        if (videoInfo == null) {
            do {
                videoInfo = getVideoInfo(allResolutions[length4], i, (Map<Integer, String>) null);
                if (videoInfo != null) {
                    break;
                }
                length4 = ((length4 + allResolutions.length) - 1) % allResolutions.length;
            } while (length4 != length3);
        }
        return videoInfo;
    }
}
