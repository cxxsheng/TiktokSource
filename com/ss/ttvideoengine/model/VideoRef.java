package com.ss.ttvideoengine.model;

import X.C0IP2;
import X.C0IP3;
import X.C0IP4;
import X.C0IP5;
import X.C0IP6;
import X.C0IP7;
import X.C13RE;
import X.C13RF;
import X.C20081113aw;
import X.C469740INl;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class VideoRef {
    public static int TYPE_AUDIO = 1;
    public static int TYPE_VIDEO;
    public String mAIBarrageUrl;
    public C0IP4 mAdaptiveInfo;
    public C0IP4 mAdaptiveInfoVer2;
    public String[] mAllQualityInfos;
    public Resolution[] mAllResolutions;
    public String mAutoDefinition;
    public String mBackupURL;
    public String mBarrageMaskUrl;
    public String mBid;
    public int mCategory;
    public String mDecodingMode;
    public JSONObject mDnsInfo;
    public Map<String, Object> mDnsInfoVer3;
    public long mDnsTime;
    public List<VideoInfo> mDubbedAudioInfo;
    public List<VideoInfo> mDynamicVideoList;
    public boolean mEnableAdaptive;
    public boolean mEnableSSL;
    public String mFallbackApi;
    public String mFirstSubVid;
    public String mFullScreen;
    public String mKeyseed;
    public String mLabelUsage;
    public float mLoudness;
    public float mLuEnd;
    public float mLuRange;
    public float mLuStart;
    public String mMainURL;
    public String mMaskFileHash;
    public long mMaskFileSize;
    public int mMaskHeadLen;
    public C0IP3 mMaskInfo;
    public float mMaxMomLu;
    public float mMaxShortermLu;
    public String mMediaType;
    public int mMediaTypeInt;
    public int mMediaTypeIntVer2;
    public String mMediaTypeVer2;
    public List<VideoInfo> mOriginalAudioInfo;
    public String mPallasDidLabels;
    public String mPallasVidLabels;
    public float mPeak;
    public int mPopularityLevel;
    public String mPosterUrl;
    public String mPosterUrlVer2;
    public float mSRPotential;
    public C0IP2 mSeekTs;
    public C0IP2 mSeekTsVer2;
    public int mStatus;
    public int mStatusVer2;
    public List<C469740INl> mSubInfoList;
    public int[] mSubLangs;
    public List<C20081113aw> mThumbInfoList;
    public List<C20081113aw> mThumbInfoListVer2;
    public int mTotalCount;
    public int mTotalCountVer2;
    public String[] mURLs;
    public long mUrlExpire;
    public String mUserId;
    public String mValidate;
    public int mVideoDuration;
    public int mVideoDurationVer2;
    public String mVideoId;
    public String mVideoIdVer2;
    public List<VideoInfo> mVideoList;
    public List<VideoInfo> mVideoListVer2;
    public String mVideoName;
    public C0IP6 mVideoStyle;
    public int mVolumInfoVer;
    public String mVolumeInfoJson;
    public int mVersion = 1;
    public ArrayList<Resolution> mAllResolutionsArray = new ArrayList<>();
    public ArrayList<String> mAllQualityArray = new ArrayList<>();
    public String[] mCodecArray = null;
    public String mDynamicType = "";
    public String mFormat = "mp4";
    public String mBashString = "";
    public boolean mCodecHasByteVC1 = false;
    public boolean mCodecHasByteVC2 = false;
    public boolean mCodecHasH264 = false;
    public boolean mFormatHasDASH = false;
    public boolean mFormatHasMPD = false;
    public boolean mFormatHasMP4 = false;
    public boolean mFormatHasHls = false;
    public boolean mHasEmbeddedSubtitle = false;
    public int[] mDefaultInfoId = {-1, -1};
    public boolean mMBRefactor = false;
    public float mConstDepth = 0.0f;
    public float mSubtitlePositionX = 0.0f;
    public float mSubtitlePositionY = 0.0f;
    public boolean mURLEncrypted = false;
    public HashMap<String, Resolution> mVideoResolutionMap = TTHelper.LJFF();
    public HashMap<String, Resolution> mAudioResolutionMap = TTHelper.LJ();

    public void parseFromPb(C0IP7 c0ip7) {
    }

    public JSONObject getDnsInfo() {
        return this.mDnsInfo;
    }

    public List<C469740INl> getSubInfoList() {
        return this.mSubInfoList;
    }

    public String[] getSupportQualityInfos() {
        return this.mAllQualityInfos;
    }

    public Resolution[] getSupportResolutions() {
        return this.mAllResolutions;
    }

    public int[] getSupportSubtitleLangs() {
        return this.mSubLangs;
    }

    public int getVersion() {
        return this.mVersion;
    }

    /* JADX WARN: Removed duplicated region for block: B:216:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x07d6 A[LOOP:13: B:305:0x07d0->B:307:0x07d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0802  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x080b  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x08b1  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x08ec  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x08fc  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0906  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void extractFields(org.json.JSONObject r22) {
        /*
            Method dump skipped, instructions count: 2548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.model.VideoRef.extractFields(org.json.JSONObject):void");
    }

    public C0IP2 getSeekTs() {
        if (this.mVersion == 2) {
            return this.mSeekTsVer2;
        }
        return this.mSeekTs;
    }

    public List<C20081113aw> getThumbInfoList() {
        if (this.mVersion == 2) {
            return this.mThumbInfoListVer2;
        }
        return this.mThumbInfoList;
    }

    public JSONObject toBashJsonObject() {
        return VideoListToJsonObject(getVideoInfoList());
    }

    public String toBashString() {
        return VideoListToBashString(getVideoInfoList());
    }

    public List<VideoInfo> getVideoInfoList() {
        List<VideoInfo> list;
        if (this.mVersion == 2) {
            return this.mVideoListVer2;
        }
        List<VideoInfo> list2 = this.mVideoList;
        if (list2 != null && list2.size() > 0) {
            list = this.mVideoList;
        } else {
            list = null;
        }
        List<VideoInfo> list3 = this.mDynamicVideoList;
        if (list3 != null && list3.size() > 0) {
            return this.mDynamicVideoList;
        }
        return list;
    }

    public String[] getCodecs() {
        if (this.mCodecArray == null) {
            List<VideoInfo> videoInfoList = getVideoInfoList();
            ArrayList arrayList = new ArrayList();
            if (videoInfoList != null && videoInfoList.size() > 0) {
                for (VideoInfo videoInfo : videoInfoList) {
                    if (videoInfo != null) {
                        String valueStr = videoInfo.getValueStr(8);
                        if (!TextUtils.isEmpty(valueStr) && !arrayList.contains(valueStr)) {
                            arrayList.add(valueStr);
                        }
                    }
                }
            }
            String[] strArr = new String[arrayList.size()];
            this.mCodecArray = strArr;
            arrayList.toArray(strArr);
        }
        return this.mCodecArray;
    }

    public VideoRef() {
        int i = TYPE_VIDEO;
        this.mMediaTypeInt = i;
        this.mLoudness = 0.0f;
        this.mPeak = 0.0f;
        this.mLuRange = 0.0f;
        this.mLuStart = 0.0f;
        this.mLuEnd = 0.0f;
        this.mMaxMomLu = 0.0f;
        this.mMaxShortermLu = 0.0f;
        this.mVolumInfoVer = 0;
        this.mVolumeInfoJson = "";
        this.mFirstSubVid = null;
        this.mPallasVidLabels = "";
        this.mPallasDidLabels = "";
        this.mBid = "";
        this.mCategory = 0;
        this.mSRPotential = 0.0f;
        this.mVideoListVer2 = null;
        this.mMediaTypeIntVer2 = i;
        this.mUrlExpire = 0L;
        this.mMaskFileSize = 0L;
    }

    public void setVersion(int i) {
        this.mVersion = i;
    }

    public static String VideoListToBashString(List<VideoInfo> list) throws JSONException {
        JSONObject jSONObjectVideoListToJsonObject = VideoListToJsonObject(list);
        if (jSONObjectVideoListToJsonObject != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectVideoListToJsonObject);
        }
        return "";
    }

    public String resolutionToString(Resolution resolution) {
        return resolutionToString(resolution, getValueInt(7));
    }

    public long getValueLong(int i) {
        if (i != 216) {
            if (i != 220) {
                if (i != 243) {
                    return 0L;
                }
                return this.mMaskFileSize;
            }
            return this.mUrlExpire;
        }
        return this.mDnsTime;
    }

    public String getResolutionStr(VideoInfo videoInfo) {
        if (videoInfo == null) {
            return resolutionToString(Resolution.Standard);
        }
        int mediatype = videoInfo.getMediatype();
        if (mediatype == TYPE_AUDIO) {
            String valueStr = videoInfo.getValueStr(18);
            if (valueStr == null) {
                return resolutionToString(Resolution.Standard, mediatype);
            }
            return valueStr;
        }
        if (mediatype == TYPE_VIDEO) {
            String valueStr2 = videoInfo.getValueStr(7);
            if (valueStr2 == null) {
                return resolutionToString(Resolution.Standard, mediatype);
            }
            return valueStr2;
        }
        return resolutionToString(Resolution.Standard);
    }

    public List<VideoInfo> getValueList(int i) {
        if (this.mVersion == 2) {
            if (i != 5) {
                return null;
            }
            return this.mVideoListVer2;
        }
        if (i != 5) {
            if (i != 210) {
                if (i != 231) {
                    if (i != 234) {
                        return null;
                    }
                    return this.mOriginalAudioInfo;
                }
                return this.mDubbedAudioInfo;
            }
            return this.mDynamicVideoList;
        }
        return this.mVideoList;
    }

    public static JSONObject VideoListToJsonObject(List<VideoInfo> list) throws JSONException {
        JSONObject bashJsonObject;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    JSONArray jSONArray2 = new JSONArray();
                    for (VideoInfo videoInfo : list) {
                        if (videoInfo != null && (bashJsonObject = videoInfo.toBashJsonObject()) != null) {
                            if (videoInfo.getMediatype() == TYPE_VIDEO) {
                                jSONArray.put(bashJsonObject);
                            } else if (videoInfo.getMediatype() == TYPE_AUDIO) {
                                jSONArray2.put(bashJsonObject);
                            }
                        }
                    }
                    if (jSONArray.length() > 0 || jSONArray2.length() > 0) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("dynamic_video_list", jSONArray);
                        jSONObject.put("dynamic_audio_list", jSONArray2);
                        return jSONObject;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.mo.vid47", "vid5litjob", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    public Boolean getValueBool(int i) {
        if (i != 106) {
            if (i != 222) {
                if (i != 253) {
                    if (i != 228) {
                        if (i != 229) {
                            switch (i) {
                                case 203:
                                    return Boolean.valueOf(this.mCodecHasH264);
                                case 204:
                                    return Boolean.valueOf(this.mCodecHasByteVC1);
                                case 205:
                                    return Boolean.valueOf(this.mFormatHasDASH);
                                case 206:
                                    return Boolean.valueOf(this.mFormatHasMP4);
                                case 207:
                                    return Boolean.valueOf(this.mFormatHasMPD);
                                case 208:
                                    return Boolean.valueOf(this.mFormatHasHls);
                                default:
                                    return Boolean.FALSE;
                            }
                        }
                        return Boolean.valueOf(this.mHasEmbeddedSubtitle);
                    }
                    return Boolean.valueOf(this.mCodecHasByteVC2);
                }
                return Boolean.valueOf(this.mMBRefactor);
            }
            return Boolean.valueOf(this.mEnableAdaptive);
        }
        return Boolean.valueOf(this.mEnableSSL);
    }

    public float getValueFloat(int i) {
        if (i != 224) {
            if (i != 225) {
                if (i != 236) {
                    if (i != 252) {
                        if (i != 261) {
                            if (i != 239) {
                                if (i != 240) {
                                    switch (i) {
                                        case 247:
                                            return this.mLuStart;
                                        case 248:
                                            return this.mLuEnd;
                                        case 249:
                                            return this.mMaxMomLu;
                                        case 250:
                                            return this.mMaxShortermLu;
                                        default:
                                            return 0.0f;
                                    }
                                }
                                return this.mSubtitlePositionY;
                            }
                            return this.mSubtitlePositionX;
                        }
                        return this.mSRPotential;
                    }
                    return this.mLuRange;
                }
                return this.mConstDepth;
            }
            return this.mPeak;
        }
        return this.mLoudness;
    }

    public int getValueInt(int i) {
        int i2 = this.mVersion;
        if (i2 == 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 7) {
                        if (i != 209) {
                            if (i != 230) {
                                if (i != 232) {
                                    if (i != 242) {
                                        if (i != 251) {
                                            return 0;
                                        }
                                        return this.mVolumInfoVer;
                                    }
                                    return this.mMaskHeadLen;
                                }
                                return this.mCategory;
                            }
                            return this.mDefaultInfoId[TYPE_AUDIO];
                        }
                        return this.mTotalCountVer2;
                    }
                    return this.mMediaTypeIntVer2;
                }
                return this.mStatusVer2;
            }
            return this.mVideoDurationVer2;
        }
        if (i != 3) {
            if (i != 4) {
                if (i != 7) {
                    if (i != 9) {
                        if (i != 209) {
                            if (i != 227) {
                                if (i != 230) {
                                    if (i != 232) {
                                        if (i != 242) {
                                            if (i != 251) {
                                                return 0;
                                            }
                                            return this.mVolumInfoVer;
                                        }
                                        return this.mMaskHeadLen;
                                    }
                                    return this.mCategory;
                                }
                                return this.mDefaultInfoId[TYPE_AUDIO];
                            }
                            return this.mPopularityLevel;
                        }
                        return this.mTotalCount;
                    }
                    return i2;
                }
                return this.mMediaTypeInt;
            }
            return this.mStatus;
        }
        return this.mVideoDuration;
    }

    public VideoInfo getVideoInfo(Map<Integer, String> map) {
        List<VideoInfo> videoInfoList = getVideoInfoList();
        if (videoInfoList != null && videoInfoList.size() != 0) {
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null) {
                    if (map != null && map.size() != 0) {
                        for (Map.Entry<Integer, String> entry : map.entrySet()) {
                            int iIntValue = entry.getKey().intValue();
                            String value = entry.getValue();
                            if (TextUtils.isEmpty(value) || value.equals(videoInfo.getValueStr(iIntValue))) {
                            }
                        }
                    }
                    return videoInfo;
                }
            }
        }
        return null;
    }

    public VideoInfo getVideoInfoWithClarity(String str) {
        List<VideoInfo> videoInfoList;
        if (TextUtils.isEmpty(str) || (videoInfoList = getVideoInfoList()) == null || videoInfoList.size() == 0) {
            return null;
        }
        for (int i = 0; i < videoInfoList.size(); i++) {
            if (videoInfoList.get(i) != null && getResolutionStr(videoInfoList.get(i)).equals(str)) {
                return videoInfoList.get(i);
            }
        }
        return videoInfoList.get(0);
    }

    public String getValueStr(int i) {
        if (i != 8) {
            if (i != 211) {
                if (i != 215) {
                    if (i != 233) {
                        if (i != 237) {
                            if (i != 260) {
                                if (i != 244) {
                                    if (i != 245) {
                                        if (this.mVersion == 2) {
                                            if (i != 2) {
                                                if (i != 7) {
                                                    if (i != 201) {
                                                        return "";
                                                    }
                                                    return this.mPosterUrlVer2;
                                                }
                                                return this.mMediaTypeVer2;
                                            }
                                            return this.mVideoIdVer2;
                                        }
                                        if (i != 1) {
                                            if (i != 2) {
                                                if (i != 7) {
                                                    if (i != 201) {
                                                        if (i != 221) {
                                                            if (i != 223) {
                                                                if (i != 226) {
                                                                    if (i != 235) {
                                                                        if (i != 241) {
                                                                            if (i != 246) {
                                                                                if (i != 104) {
                                                                                    if (i != 105) {
                                                                                        if (i != 217) {
                                                                                            if (i != 218) {
                                                                                                switch (i) {
                                                                                                    case 107:
                                                                                                        return this.mAutoDefinition;
                                                                                                    case 108:
                                                                                                        return this.mMainURL;
                                                                                                    case 109:
                                                                                                        return this.mBackupURL;
                                                                                                    default:
                                                                                                        return "";
                                                                                                }
                                                                                            }
                                                                                            return this.mKeyseed;
                                                                                        }
                                                                                        return this.mFallbackApi;
                                                                                    }
                                                                                    return this.mValidate;
                                                                                }
                                                                                return this.mVideoName;
                                                                            }
                                                                            return this.mBid;
                                                                        }
                                                                        return this.mMaskFileHash;
                                                                    }
                                                                    return this.mAIBarrageUrl;
                                                                }
                                                                return this.mFullScreen;
                                                            }
                                                            return this.mDecodingMode;
                                                        }
                                                        return this.mBarrageMaskUrl;
                                                    }
                                                    return this.mPosterUrl;
                                                }
                                                return this.mMediaType;
                                            }
                                            return this.mVideoId;
                                        }
                                        return this.mUserId;
                                    }
                                    return this.mLabelUsage;
                                }
                                return this.mPallasDidLabels;
                            }
                            return this.mVolumeInfoJson;
                        }
                        return this.mPallasVidLabels;
                    }
                    return this.mFirstSubVid;
                }
                return this.mDynamicType;
            }
            return this.mFormat;
        }
        return this.mBashString;
    }

    public void setUpResolution(HashMap<String, Resolution> map) {
        int valueInt = getValueInt(7);
        if (map != null && map.size() > 0) {
            if (valueInt == TYPE_AUDIO) {
                this.mAudioResolutionMap = map;
            } else {
                this.mVideoResolutionMap = map;
            }
        } else if (valueInt == TYPE_AUDIO) {
            map = this.mAudioResolutionMap;
        } else {
            map = this.mVideoResolutionMap;
        }
        List<VideoInfo> videoInfoList = getVideoInfoList();
        if (videoInfoList != null) {
            for (int i = 0; i < videoInfoList.size(); i++) {
                VideoInfo videoInfo = videoInfoList.get(i);
                if (videoInfo != null && videoInfo.getMediatype() == valueInt) {
                    videoInfo.setResolutionBaseMap(map);
                    Resolution resolution = videoInfo.getResolution();
                    String valueStr = videoInfo.getValueStr(32);
                    if (!this.mAllQualityArray.contains(valueStr)) {
                        this.mAllQualityArray.add(valueStr);
                    }
                    if (!this.mAllResolutionsArray.contains(resolution)) {
                        this.mAllResolutionsArray.add(resolution);
                    }
                }
            }
        }
        Resolution[] resolutionArr = new Resolution[this.mAllResolutionsArray.size()];
        this.mAllResolutions = resolutionArr;
        this.mAllResolutionsArray.toArray(resolutionArr);
        String[] strArr = new String[this.mAllQualityArray.size()];
        this.mAllQualityInfos = strArr;
        this.mAllQualityArray.toArray(strArr);
    }

    public void initFromMeta(String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.mEnableSSL = jSONObject.optBoolean("enable_ssl");
                this.mEnableAdaptive = jSONObject.optBoolean("enable_adaptive");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("barrage_mask_info");
                if (jSONObjectOptJSONObject != null) {
                    C0IP3 c0ip3 = new C0IP3();
                    this.mMaskInfo = c0ip3;
                    c0ip3.LIZ(jSONObjectOptJSONObject);
                    if (this.mVersion == 1) {
                        String strLIZLLL = this.mMaskInfo.LIZLLL(1);
                        if (!TextUtils.isEmpty(strLIZLLL)) {
                            if (this.mURLEncrypted) {
                                str2 = this.mKeyseed;
                            } else {
                                str2 = null;
                            }
                            this.mBarrageMaskUrl = TTHelper.LIZIZ(strLIZLLL, str2);
                        }
                    } else {
                        this.mBarrageMaskUrl = this.mMaskInfo.LIZLLL(1);
                    }
                    this.mMaskHeadLen = this.mMaskInfo.LIZJ(7);
                    this.mMaskFileHash = this.mMaskInfo.LIZLLL(3);
                    this.mMaskFileSize = this.mMaskInfo.LJ;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("volume_info");
                if (jSONObjectOptJSONObject2 != null || (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("volume")) != null) {
                    if (jSONObjectOptJSONObject2.has("loudness") || jSONObjectOptJSONObject2.has("peak")) {
                        this.mLoudness = (float) jSONObjectOptJSONObject2.optDouble("loudness");
                        this.mPeak = (float) jSONObjectOptJSONObject2.optDouble("peak");
                    }
                    if (jSONObjectOptJSONObject2.has("version")) {
                        this.mVolumInfoVer = jSONObjectOptJSONObject2.optInt("version");
                    }
                    if (jSONObjectOptJSONObject2.has("loudness_range")) {
                        this.mLuRange = (float) jSONObjectOptJSONObject2.optDouble("loudness_range");
                    }
                    if (jSONObjectOptJSONObject2.has("loudness_range_start")) {
                        this.mLuStart = (float) jSONObjectOptJSONObject2.optDouble("loudness_range_start");
                    }
                    if (jSONObjectOptJSONObject2.has("loudness_range_end")) {
                        this.mLuEnd = (float) jSONObjectOptJSONObject2.optDouble("loudness_range_end");
                    }
                    if (jSONObjectOptJSONObject2.has("maximum_momentary_loudness")) {
                        this.mMaxMomLu = (float) jSONObjectOptJSONObject2.optDouble("maximum_momentary_loudness");
                    }
                    if (jSONObjectOptJSONObject2.has("maximum_short_term_loudness")) {
                        this.mMaxShortermLu = (float) jSONObjectOptJSONObject2.optDouble("maximum_short_term_loudness");
                    }
                    if (jSONObjectOptJSONObject2.has("volume_info_json")) {
                        this.mVolumeInfoJson = jSONObjectOptJSONObject2.optString("volume_info_json");
                    }
                }
                if (jSONObject.has("seek_ts")) {
                    C0IP2 c0ip2 = new C0IP2();
                    this.mSeekTs = c0ip2;
                    c0ip2.LIZ(JSONObjectProtectorUtils.getJSONObject(jSONObject, "seek_ts"));
                }
                if (jSONObject.has("extra_info")) {
                    String strOptString = jSONObject.optString("extra_info");
                    if (!TextUtils.isEmpty(strOptString)) {
                        JSONObject jSONObject2 = new JSONObject(strOptString);
                        if (jSONObject2.has("seek_ts")) {
                            C0IP2 c0ip22 = new C0IP2();
                            this.mSeekTs = c0ip22;
                            c0ip22.LIZ(JSONObjectProtectorUtils.getJSONObject(jSONObject2, "seek_ts"));
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.tt.mo.vid47", "infmet1", "java/lang/Throwable", ProfileManager.VERSION);
                TTVideoEngineLog.e("VideoRef", "parse video meta error");
            }
        }
    }

    public void initWithVideoModelParamForVer1(C13RF c13rf) throws JSONException {
        int i;
        String str;
        String str2;
        if (c13rf == null) {
            return;
        }
        this.mVersion = 1;
        this.mVideoDuration = (int) (c13rf.LIZLLL / 1000);
        this.mVideoId = c13rf.LIZJ;
        this.mMediaType = c13rf.LJ;
        this.mMBRefactor = c13rf.LIZ;
        initFromMeta(c13rf.LIZIZ);
        if (this.mMediaType.equals(UGCMonitor.TYPE_VIDEO)) {
            this.mMediaTypeInt = TYPE_VIDEO;
        } else if (this.mMediaType.equals("audio")) {
            this.mMediaTypeInt = TYPE_AUDIO;
        }
        C0IP5 c0ip5 = c13rf.LJFF;
        if (c0ip5 != null) {
            this.mDynamicType = c0ip5.LIZ;
            this.mDynamicVideoList = new ArrayList();
            List<C13RE> list = c13rf.LJFF.LIZJ;
            int i2 = 0;
            if (list != null && list.size() > 0) {
                int i3 = 0;
                i = 0;
                while (i3 < c13rf.LJFF.LIZJ.size()) {
                    C13RE c13re = c13rf.LJFF.LIZJ.get(i3);
                    int i4 = TYPE_VIDEO;
                    if (this.mURLEncrypted) {
                        str2 = this.mKeyseed;
                    } else {
                        str2 = null;
                    }
                    VideoInfo videoInfo_generateVideoInfo = _generateVideoInfo(c13re, i4, str2);
                    videoInfo_generateVideoInfo.mInfoId = i;
                    this.mDynamicVideoList.add(videoInfo_generateVideoInfo);
                    i3++;
                    i++;
                }
            } else {
                i = 0;
            }
            List<C13RE> list2 = c13rf.LJFF.LIZIZ;
            if (list2 != null && list2.size() > 0) {
                this.mOriginalAudioInfo = new ArrayList();
                while (i2 < c13rf.LJFF.LIZIZ.size()) {
                    C13RE c13re2 = c13rf.LJFF.LIZIZ.get(i2);
                    int i5 = TYPE_AUDIO;
                    if (this.mURLEncrypted) {
                        str = this.mKeyseed;
                    } else {
                        str = null;
                    }
                    VideoInfo videoInfo_generateVideoInfo2 = _generateVideoInfo(c13re2, i5, str);
                    videoInfo_generateVideoInfo2.mInfoId = i;
                    this.mDynamicVideoList.add(videoInfo_generateVideoInfo2);
                    this.mOriginalAudioInfo.add(videoInfo_generateVideoInfo2);
                    i2++;
                    i++;
                }
            }
            if (this.mDynamicVideoList.size() > 0) {
                ArrayList arrayList = new ArrayList();
                if (!TextUtils.isEmpty(this.mMainURL)) {
                    arrayList.add(this.mMainURL);
                }
                if (!TextUtils.isEmpty(this.mBackupURL)) {
                    arrayList.add(this.mBackupURL);
                }
                String[] strArr = new String[arrayList.size()];
                this.mURLs = strArr;
                arrayList.toArray(strArr);
            }
        }
        List<VideoInfo> videoInfoList = getVideoInfoList();
        if (videoInfoList != null && videoInfoList.size() > 0) {
            Iterator<VideoInfo> it = videoInfoList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                VideoInfo next = it.next();
                int mediatype = next.getMediatype();
                int i6 = TYPE_VIDEO;
                if (mediatype == i6) {
                    this.mMediaTypeIntVer2 = i6;
                    this.mMediaTypeInt = i6;
                    break;
                } else {
                    int mediatype2 = next.getMediatype();
                    int i7 = TYPE_AUDIO;
                    if (mediatype2 == i7) {
                        this.mMediaTypeIntVer2 = i7;
                        this.mMediaTypeInt = i7;
                    }
                }
            }
        }
        this.mBashString = toBashString();
        Resolution[] resolutionArr = new Resolution[this.mAllResolutionsArray.size()];
        this.mAllResolutions = resolutionArr;
        this.mAllResolutionsArray.toArray(resolutionArr);
        String[] strArr2 = new String[this.mAllQualityArray.size()];
        this.mAllQualityInfos = strArr2;
        this.mAllQualityArray.toArray(strArr2);
        if (TextUtils.isEmpty(this.mBid)) {
            this.mBid = getValueStr(2);
        }
    }

    public void setValue(int i, String[] strArr) {
        if (i != 213) {
            return;
        }
        this.mURLs = strArr;
    }

    public VideoInfo getVideoInfo(Resolution resolution, Map<Integer, String> map) {
        return getVideoInfo(resolution, getValueInt(7), map);
    }

    public void setValue(int i, boolean z) {
        if (i != 106) {
            if (i != 219) {
                return;
            }
            this.mURLEncrypted = z;
            return;
        }
        this.mEnableSSL = z;
    }

    public String[] allVideoURLs(Resolution resolution, Map<Integer, String> map) {
        String[] strArr = this.mURLs;
        if (strArr != null && strArr.length > 0) {
            return strArr;
        }
        VideoInfo videoInfo = getVideoInfo(resolution, map);
        if (videoInfo == null) {
            return new String[0];
        }
        return videoInfo.getValueStrArr(16);
    }

    public void setValue(int i, C0IP2 c0ip2) {
        if (i != 214) {
            return;
        }
        this.mSeekTs = c0ip2;
        this.mSeekTsVer2 = c0ip2;
    }

    public void setValueStr(int i, String str) {
        if (i != 218) {
            if (i != 245) {
                if (i == 246) {
                    this.mBid = str;
                    return;
                }
                return;
            } else {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                this.mLabelUsage = str;
                return;
            }
        }
        this.mKeyseed = str;
    }

    public String resolutionToString(Resolution resolution, int i) {
        HashMap<String, Resolution> map;
        String key;
        if (i == TYPE_AUDIO) {
            map = this.mAudioResolutionMap;
        } else {
            map = this.mVideoResolutionMap;
        }
        Iterator<Map.Entry<String, Resolution>> it = map.entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                Map.Entry<String, Resolution> next = it.next();
                if (next.getValue().getIndex() == resolution.getIndex()) {
                    key = next.getKey();
                    break;
                }
            } else {
                key = null;
                break;
            }
        }
        if (TextUtils.isEmpty(key)) {
            return resolution.toString(i);
        }
        return key;
    }

    public void setValue(int i, int i2) {
        if (i != 3) {
            if (i != 4) {
                if (i != 7) {
                    if (i != 209) {
                        if (i != 232) {
                            return;
                        }
                        this.mCategory = i2;
                        return;
                    }
                    this.mTotalCountVer2 = i2;
                    return;
                }
                this.mMediaTypeInt = i2;
                this.mMediaTypeIntVer2 = i2;
                return;
            }
            this.mStatus = i2;
            return;
        }
        this.mVideoDuration = i2;
        this.mVideoDurationVer2 = i2;
    }

    public void setValue(int i, float f) {
        if (i == 261) {
            this.mSRPotential = f;
        }
    }

    public void setValue(int i, List list) {
        if (i != 5) {
            if (i != 210) {
                if (i != 212) {
                    return;
                }
                this.mThumbInfoListVer2 = list;
                this.mThumbInfoList = list;
                return;
            }
            this.mDynamicVideoList = list;
            return;
        }
        this.mVideoList = list;
        this.mVideoListVer2 = list;
    }

    public void setValue(int i, String str) {
        if (i != 1) {
            if (i != 2) {
                if (i != 7) {
                    if (i != 201) {
                        if (i != 233) {
                            if (i != 104) {
                                if (i != 105) {
                                    switch (i) {
                                        case 107:
                                            this.mAutoDefinition = str;
                                            break;
                                        case 108:
                                            this.mMainURL = str;
                                            break;
                                        case 109:
                                            this.mBackupURL = str;
                                            break;
                                    }
                                    return;
                                }
                                this.mValidate = str;
                                return;
                            }
                            this.mVideoName = str;
                            return;
                        }
                        this.mFirstSubVid = str;
                        return;
                    }
                    this.mPosterUrlVer2 = str;
                    return;
                }
                this.mMediaTypeVer2 = str;
                this.mMediaType = str;
                return;
            }
            this.mVideoId = str;
            this.mVideoIdVer2 = str;
            if (TextUtils.isEmpty(this.mBid)) {
                this.mBid = str;
                return;
            }
            return;
        }
        this.mUserId = str;
    }

    public VideoInfo getVideoInfo(Resolution resolution, int i, Map<Integer, String> map) {
        List<VideoInfo> videoInfoList = getVideoInfoList();
        if (videoInfoList != null && videoInfoList.size() != 0) {
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null && i == videoInfo.getMediatype()) {
                    if (map != null && map.containsKey(42)) {
                        String str = map.get(42);
                        if (!TextUtils.isEmpty(videoInfo.getValueStr(42)) && videoInfo.getValueStr(42).equals(str)) {
                            return videoInfo;
                        }
                    }
                    if (map != null && map.containsKey(53)) {
                        String str2 = map.get(53);
                        if (!TextUtils.isEmpty(videoInfo.getValueStr(53)) && videoInfo.getValueStr(53).equals(str2)) {
                            return videoInfo;
                        }
                    }
                    if (resolution == videoInfo.getResolution()) {
                        if (map != null && map.size() != 0) {
                            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                                int iIntValue = entry.getKey().intValue();
                                String value = entry.getValue();
                                if (53 == iIntValue || TextUtils.isEmpty(value) || value.equals(videoInfo.getValueStr(iIntValue))) {
                                }
                            }
                        }
                        return videoInfo;
                    }
                    continue;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01a0 A[PHI: r2
      0x01a0: PHI (r2v11 com.ss.ttvideoengine.Resolution) = 
      (r2v10 com.ss.ttvideoengine.Resolution)
      (r2v12 com.ss.ttvideoengine.Resolution)
      (r2v13 com.ss.ttvideoengine.Resolution)
      (r2v14 com.ss.ttvideoengine.Resolution)
      (r2v15 com.ss.ttvideoengine.Resolution)
      (r2v16 com.ss.ttvideoengine.Resolution)
      (r2v17 com.ss.ttvideoengine.Resolution)
      (r2v18 com.ss.ttvideoengine.Resolution)
      (r2v19 com.ss.ttvideoengine.Resolution)
      (r2v20 com.ss.ttvideoengine.Resolution)
      (r2v21 com.ss.ttvideoengine.Resolution)
      (r2v22 com.ss.ttvideoengine.Resolution)
      (r2v23 com.ss.ttvideoengine.Resolution)
      (r2v24 com.ss.ttvideoengine.Resolution)
      (r2v25 com.ss.ttvideoengine.Resolution)
      (r2v26 com.ss.ttvideoengine.Resolution)
      (r2v27 com.ss.ttvideoengine.Resolution)
      (r2v28 com.ss.ttvideoengine.Resolution)
      (r2v29 com.ss.ttvideoengine.Resolution)
      (r2v30 com.ss.ttvideoengine.Resolution)
      (r2v31 com.ss.ttvideoengine.Resolution)
      (r2v32 com.ss.ttvideoengine.Resolution)
      (r2v33 com.ss.ttvideoengine.Resolution)
      (r2v34 com.ss.ttvideoengine.Resolution)
      (r2v35 com.ss.ttvideoengine.Resolution)
      (r2v36 com.ss.ttvideoengine.Resolution)
      (r2v37 com.ss.ttvideoengine.Resolution)
      (r2v38 com.ss.ttvideoengine.Resolution)
      (r2v39 com.ss.ttvideoengine.Resolution)
     binds: [B:11:0x0044, B:15:0x005a, B:17:0x0066, B:19:0x0072, B:21:0x007e, B:23:0x008a, B:25:0x0096, B:27:0x00a2, B:29:0x00ae, B:31:0x00ba, B:33:0x00c6, B:35:0x00d2, B:37:0x00de, B:39:0x00ea, B:41:0x00f6, B:43:0x0102, B:45:0x010e, B:47:0x011a, B:49:0x0126, B:51:0x0132, B:53:0x013e, B:55:0x014a, B:57:0x0156, B:59:0x0162, B:61:0x016e, B:63:0x017a, B:65:0x0186, B:67:0x0192, B:69:0x019e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ss.ttvideoengine.model.VideoInfo _generateVideoInfo(java.lang.Object r7, int r8, java.lang.String r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.model.VideoRef._generateVideoInfo(java.lang.Object, int, java.lang.String):com.ss.ttvideoengine.model.VideoInfo");
    }
}
