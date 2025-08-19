package com.ss.ttvideoengine.model;

import X.C0IM3;
import X.C13RE;
import X.C13RG;
import X.C13RH;
import X.C437410Gym;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.lancet.player.DashVideoModelBitrateFixExp;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoFrameOffset;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class VideoInfo implements C0IM3 {
    public boolean isAutoDefinition;
    public boolean isOptionalGear;
    public String mAIBarrageUrl;
    public int mAdditionalFlag;
    public int mAvgBitrate;
    public String mBackupUrl1;
    public String mBackupUrl1Ver2;
    public String mBackupUrl2;
    public String mBackupUrl3;
    public String mBarrageMaskOffset;
    public String mBarrageMaskUrl;
    public int mBitrate;
    public C437410Gym mBitrateFitterInfo;
    public int mBitrateVer2;
    public String mCheckInfo;
    public String mCodecType;
    public String mCodecTypeVer2;
    public String mDecodeComplexity;
    public String mDefinition;
    public String mDefinitionVer2;
    public String mDubVersion;
    public boolean mEncrypt;
    public String mExtraInfo;
    public String mFileHash;
    public String mFileHashVer2;
    public String mFileId;
    public String mFirstMoofRange;
    public int mGbr;
    public String mIndexRange;
    public int mInfoId;
    public String mInitRange;
    public String mKeyseed;
    public String mKid;
    public String mLanguageCode;
    public int mLanguageId;
    public String mLogoType;
    public String mLogoTypeVer2;
    public float mLoudness;
    public String mMainUrl;
    public String mMainUrlVer2;
    public int mMediaType;
    public String mP2pVerifyUrl;
    public HashMap<Double, Long> mPacketOffset;
    public String mPcdnGearKey;
    public float mPeak;
    public JSONObject mPreloadGearInfo;
    public String mQuality;
    public String mQualityDesc;
    public int mQualityType;
    public String mQualityVer2;
    public int mRealBitrate;
    public Resolution mResolution;
    public String mResolutionStr;
    public String mSegmentSizeInfo;
    public long mSize;
    public long mSizeVer2;
    public int mSocketBuffer;
    public String mSpadea;
    public String mSpadeaVer2;
    public String mStorePath;
    public String[] mURLs;
    public String[] mURLsVer2;
    public long mUrlExpiredT;
    public int mVHeight;
    public int mVHeightVer2;
    public String mVType;
    public String mVTypeVer2;
    public int mVWidth;
    public int mVWidthVer2;
    public int mVersion = 1;
    public int mVideoDuration;
    public int playLoadMaxStep;
    public int playLoadMinStep;
    public int preLoadIntervalVer2;
    public int preLoadMaxStepVer2;
    public int preLoadMinStepVer2;
    public int preLoadSizeVer2;
    public int preloadInterval;
    public int preloadSize;
    public int useVideoProxy;

    public void extractFields(JSONObject jSONObject) {
        com_ss_ttvideoengine_model_VideoInfo_com_ss_android_ugc_aweme_lancet_player_AwemeLancet_extractFields(this, jSONObject);
    }

    public int fromMediaInfoJsonObject(JSONObject jSONObject) {
        return -1;
    }

    public void parseFromPb(C13RG c13rg) {
    }

    public void parseFromPb(C13RH c13rh) {
    }

    @Override // X.C0IM3
    public C437410Gym getBitrateFitterInfo() {
        return this.mBitrateFitterInfo;
    }

    @Override // X.C0IM3
    public int getMediatype() {
        return this.mMediaType;
    }

    @Override // X.C0IM3
    public Resolution getResolution() {
        return this.mResolution;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public void com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject == null) {
            return;
        }
        if (!TextUtils.isEmpty(jSONObject.optString("main_url"))) {
            if (this.mVersion != 3) {
                this.mVersion = 1;
            }
        } else if (!TextUtils.isEmpty(jSONObject.optString("MainPlayUrl")) && this.mVersion != 4) {
            this.mVersion = 2;
        }
        int i = this.mVersion;
        if (i == 1) {
            ArrayList arrayList = new ArrayList();
            this.mMainUrl = TTHelper.LIZIZ(jSONObject.optString("main_url"), this.mKeyseed);
            this.mBackupUrl1 = TTHelper.LIZIZ(jSONObject.optString("backup_url_1"), this.mKeyseed);
            this.mBackupUrl2 = TTHelper.LIZIZ(jSONObject.optString("backup_url_2"), this.mKeyseed);
            this.mBackupUrl3 = TTHelper.LIZIZ(jSONObject.optString("backup_url_3"), this.mKeyseed);
            if (!TextUtils.isEmpty(this.mMainUrl)) {
                arrayList.add(this.mMainUrl);
            }
            if (!TextUtils.isEmpty(this.mBackupUrl1)) {
                arrayList.add(this.mBackupUrl1);
            }
            if (!TextUtils.isEmpty(this.mBackupUrl2)) {
                arrayList.add(this.mBackupUrl2);
            }
            if (!TextUtils.isEmpty(this.mBackupUrl3)) {
                arrayList.add(this.mBackupUrl3);
            }
            String[] strArr = new String[arrayList.size()];
            this.mURLs = strArr;
            arrayList.toArray(strArr);
            try {
                this.mVWidth = Integer.parseInt(jSONObject.optString("vwidth"));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/NumberFormatException", ProfileManager.VERSION);
                this.mVWidth = 0;
            }
            try {
                this.mVHeight = Integer.parseInt(jSONObject.optString("vheight"));
            } catch (NumberFormatException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/NumberFormatException", ProfileManager.VERSION);
                this.mVHeight = 0;
            }
            try {
                this.mBitrate = jSONObject.optInt("bitrate");
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                this.mBitrate = 0;
            }
            try {
                this.mRealBitrate = jSONObject.optInt("real_bitrate");
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                this.mRealBitrate = 0;
            }
            try {
                this.mAvgBitrate = jSONObject.optInt("avg_bitrate");
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                this.mAvgBitrate = 0;
            }
            try {
                this.mQualityType = jSONObject.optInt("quality_type");
            } catch (Exception e6) {
                CatcherTrace.reportThrowable(e6, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                this.mQualityType = 0;
            }
            this.mEncrypt = jSONObject.optBoolean("encrypt");
            this.mSpadea = jSONObject.optString("spade_a");
            this.mGbr = jSONObject.optInt("gbr");
            this.mStorePath = jSONObject.optString("storePath");
            this.mVType = jSONObject.optString("vtype");
            this.mDefinition = jSONObject.optString("definition");
            this.mCodecType = jSONObject.optString("codec_type");
            try {
                this.mSize = jSONObject.optLong("size", 0L);
            } catch (Exception e7) {
                CatcherTrace.reportThrowable(e7, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                this.mSize = 0L;
            }
            if (jSONObject.has("volume") && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("volume")) != null && (jSONObjectOptJSONObject2.has("loudness") || jSONObjectOptJSONObject2.has("peak"))) {
                this.mLoudness = (float) jSONObjectOptJSONObject2.optDouble("loudness");
                this.mPeak = (float) jSONObjectOptJSONObject2.optDouble("peak");
            }
            this.preloadSize = jSONObject.optInt("preload_size");
            this.playLoadMinStep = jSONObject.optInt("play_load_min_step");
            this.playLoadMaxStep = jSONObject.optInt("play_load_max_step");
            this.preloadInterval = jSONObject.optInt("preload_interval", -1);
            this.useVideoProxy = jSONObject.optInt("use_video_proxy", 1);
            this.mSocketBuffer = jSONObject.optInt("socket_buffer", 0);
            this.mFileHash = jSONObject.optString("file_hash");
            this.mQuality = jSONObject.optString("quality");
            this.mQualityDesc = jSONObject.optString("quality_desc");
            this.mLogoType = jSONObject.optString("logo_type");
            String strOptString = jSONObject.optString("file_id");
            this.mFileId = strOptString;
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(this.mVType) && (this.mVType.equals("hls") || this.mVType.equals("m3u8"))) {
                this.mFileHash = "fileid" + this.mFileId;
            }
            this.mP2pVerifyUrl = TTHelper.LIZIZ(jSONObject.optString("p2p_verify_url"), null);
            this.mUrlExpiredT = jSONObject.optLong("url_expire");
            this.mCheckInfo = jSONObject.optString("check_info");
            this.mInitRange = jSONObject.optString("init_range");
            this.mIndexRange = jSONObject.optString("index_range");
            this.mFirstMoofRange = jSONObject.optString("first_moof_range");
            this.mSegmentSizeInfo = jSONObject.optString("segment_size_info");
            this.mKid = jSONObject.optString("kid");
            this.mBarrageMaskUrl = TTHelper.LIZIZ(jSONObject.optString("barrage_mask_url"), this.mKeyseed);
            this.mAIBarrageUrl = TTHelper.LIZIZ(jSONObject.optString("effect_barrage_url"), this.mKeyseed);
            if (jSONObject.has("fitter_info")) {
                C437410Gym c437410Gym = new C437410Gym();
                this.mBitrateFitterInfo = c437410Gym;
                c437410Gym.LIZJ(jSONObject.optJSONObject("fitter_info"));
            }
            if (jSONObject.has("pkt_offset")) {
                try {
                    JSONArray jSONArray = new JSONArray(jSONObject.optString("pkt_offset"));
                    if (jSONArray.length() > 0) {
                        this.mPacketOffset = new HashMap<>();
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            JSONArray jSONArrayOptJSONArray = jSONArray.optJSONArray(i2);
                            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 2) {
                                this.mPacketOffset.put(Double.valueOf(jSONArrayOptJSONArray.optDouble(0)), Long.valueOf(jSONArrayOptJSONArray.optLong(1)));
                            }
                        }
                    }
                } catch (Exception e8) {
                    CatcherTrace.reportThrowable(e8, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
                }
            }
            try {
                this.mLanguageId = jSONObject.optInt("language_id", -1);
                try {
                    this.mLanguageCode = jSONObject.optString("language_code", "");
                    this.mDubVersion = jSONObject.optString("dub_version", "");
                } catch (Exception e9) {
                    e = e9;
                    CatcherTrace.reportThrowable(e, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    this.mLanguageId = -1;
                    this.mLanguageCode = "";
                    this.mDubVersion = "";
                    initWithSubInfoForVer1(jSONObject.optString("sub_info"));
                    return;
                }
            } catch (Exception e10) {
                e = e10;
            }
            initWithSubInfoForVer1(jSONObject.optString("sub_info"));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                if (i == 4) {
                    this.mBitrate = jSONObject.optInt("Bitrate");
                    try {
                        this.mRealBitrate = jSONObject.optInt("RealBitrate");
                    } catch (Exception e11) {
                        CatcherTrace.reportThrowable(e11, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        this.mRealBitrate = 0;
                    }
                    if (this.mRealBitrate <= 0) {
                        this.mRealBitrate = this.mBitrate;
                    }
                    try {
                        this.mAvgBitrate = jSONObject.optInt("AvgBitrate");
                    } catch (Exception e12) {
                        CatcherTrace.reportThrowable(e12, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        this.mAvgBitrate = 0;
                    }
                    JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("Volume");
                    if (jSONObjectOptJSONObject3 != null) {
                        this.mLoudness = (float) jSONObjectOptJSONObject3.optDouble("Loudness");
                        this.mPeak = (float) jSONObjectOptJSONObject3.optDouble("Peak");
                    }
                    this.mFileHash = jSONObject.optString("Md5");
                    this.mSize = jSONObject.optLong("Size");
                    this.mVHeight = jSONObject.optInt("Height");
                    this.mVWidth = jSONObject.optInt("Width");
                    this.mVType = jSONObject.optString("Format");
                    this.mCodecType = jSONObject.optString("Codec");
                    this.mLogoType = jSONObject.optString("LogoType");
                    this.mDefinition = jSONObject.optString("Definition");
                    this.mQuality = jSONObject.optString("Quality");
                    this.mSpadea = jSONObject.optString("PlayAuth");
                    this.mMainUrl = jSONObject.optString("MainPlayUrl");
                    this.mBackupUrl1 = jSONObject.optString("BackupPlayUrl");
                    try {
                        this.mQualityType = jSONObject.optInt("QualityType");
                    } catch (Exception e13) {
                        CatcherTrace.reportThrowable(e13, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        this.mQualityType = 0;
                    }
                    String strOptString2 = jSONObject.optString("FileType");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        if (strOptString2.equals(UGCMonitor.TYPE_VIDEO)) {
                            this.mMediaType = VideoRef.TYPE_VIDEO;
                        } else if (strOptString2.equals("audio")) {
                            this.mMediaType = VideoRef.TYPE_AUDIO;
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (!TextUtils.isEmpty(this.mMainUrl)) {
                        arrayList2.add(this.mMainUrl);
                    }
                    if (!TextUtils.isEmpty(this.mBackupUrl1)) {
                        arrayList2.add(this.mBackupUrl1);
                    }
                    String[] strArr2 = new String[arrayList2.size()];
                    this.mURLs = strArr2;
                    arrayList2.toArray(strArr2);
                    String strOptString3 = jSONObject.optString("FileId");
                    this.mFileId = strOptString3;
                    if (!TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(this.mVType) && (this.mVType.equals("hls") || this.mVType.equals("m3u8"))) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fileid");
                        sb.append(this.mFileId);
                        this.mFileHash = StringBuilderCache.release(sb);
                    }
                    this.mCheckInfo = jSONObject.optString("CheckInfo");
                    this.mInitRange = jSONObject.optString("InitRange");
                    this.mIndexRange = jSONObject.optString("IndexRange");
                    this.mFirstMoofRange = jSONObject.optString("FirstMoofRange");
                    this.mSegmentSizeInfo = jSONObject.optString("SegmentSizeInfo");
                    this.mKid = jSONObject.optString("PlayAuthId");
                    try {
                        this.mLanguageId = jSONObject.optInt("LanguageId", -1);
                        this.mLanguageCode = jSONObject.optString("LanguageCode", "");
                        this.mDubVersion = jSONObject.optString("DubVersion", "");
                        return;
                    } catch (Exception e14) {
                        CatcherTrace.reportThrowable(e14, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        this.mLanguageId = -1;
                        this.mLanguageCode = "";
                        this.mDubVersion = "";
                        return;
                    }
                }
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            this.mMainUrl = jSONObject.optString("main_url");
            this.mBackupUrl1 = jSONObject.optString("backup_url");
            arrayList3.add(this.mMainUrl);
            arrayList3.add(this.mBackupUrl1);
            String[] strArr3 = new String[arrayList3.size()];
            this.mURLs = strArr3;
            arrayList3.toArray(strArr3);
            if (jSONObject.has("volume") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("volume")) != null && (jSONObjectOptJSONObject.has("loudness") || jSONObjectOptJSONObject.has("peak"))) {
                this.mLoudness = (float) jSONObjectOptJSONObject.optDouble("loudness");
                this.mPeak = (float) jSONObjectOptJSONObject.optDouble("peak");
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("video_meta");
            if (jSONObjectOptJSONObject4 != null) {
                this.mLogoType = jSONObjectOptJSONObject4.optString("logo_type");
                this.mQualityDesc = jSONObjectOptJSONObject4.optString("quality_desc");
                this.mVType = jSONObjectOptJSONObject4.optString("vtype");
                this.mDefinition = jSONObjectOptJSONObject4.optString("definition");
                this.mCodecType = jSONObjectOptJSONObject4.optString("codec_type");
                try {
                    this.mVWidth = Integer.parseInt(jSONObjectOptJSONObject4.optString("vwidth"));
                } catch (NumberFormatException e15) {
                    CatcherTrace.reportThrowable(e15, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    this.mVWidth = 0;
                }
                try {
                    this.mVHeight = Integer.parseInt(jSONObjectOptJSONObject4.optString("vheight"));
                } catch (NumberFormatException e16) {
                    CatcherTrace.reportThrowable(e16, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    this.mVHeight = 0;
                }
                try {
                    this.mBitrate = jSONObjectOptJSONObject4.optInt("bitrate");
                } catch (Exception e17) {
                    CatcherTrace.reportThrowable(e17, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    this.mBitrate = 0;
                }
                try {
                    this.mRealBitrate = jSONObjectOptJSONObject4.optInt("real_bitrate");
                } catch (Exception e18) {
                    CatcherTrace.reportThrowable(e18, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    this.mRealBitrate = 0;
                }
                try {
                    this.mAvgBitrate = jSONObjectOptJSONObject4.optInt("avg_bitrate");
                } catch (Exception e19) {
                    CatcherTrace.reportThrowable(e19, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    this.mAvgBitrate = 0;
                }
                try {
                    this.mQualityType = jSONObjectOptJSONObject4.optInt("quality_type");
                } catch (Exception e20) {
                    CatcherTrace.reportThrowable(e20, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    this.mQualityType = 0;
                }
                this.mQuality = jSONObjectOptJSONObject4.optString("quality");
                this.mFileId = jSONObjectOptJSONObject4.optString("file_id");
                this.mFileHash = jSONObjectOptJSONObject4.optString("file_hash");
                if (!TextUtils.isEmpty(this.mFileId) && !TextUtils.isEmpty(this.mVType) && (this.mVType.equals("hls") || this.mVType.equals("m3u8") || TextUtils.isEmpty(this.mFileHash))) {
                    this.mFileHash = "fileid" + this.mFileId;
                }
                try {
                    this.mSize = jSONObjectOptJSONObject4.optLong("size", 0L);
                } catch (Exception e21) {
                    CatcherTrace.reportThrowable(e21, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    this.mSize = 0L;
                }
            }
            if (TTVideoEngine.sFixBugGetQualityTypeInVideomodel > 0) {
                try {
                    this.mQualityType = jSONObject.optInt("quality_type");
                } catch (Exception e22) {
                    CatcherTrace.reportThrowable(e22, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    this.mQualityType = 0;
                }
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("audio_meta");
            if (jSONObjectOptJSONObject5 != null) {
                this.mQualityDesc = jSONObjectOptJSONObject5.optString("quality_desc");
                this.mVType = jSONObjectOptJSONObject5.optString("atype");
                this.mDefinition = jSONObjectOptJSONObject5.optString("definition");
                this.mQuality = jSONObjectOptJSONObject5.optString("quality");
                this.mCodecType = jSONObjectOptJSONObject5.optString("codec_type");
                try {
                    this.mBitrate = jSONObjectOptJSONObject5.optInt("bitrate");
                } catch (Exception e23) {
                    CatcherTrace.reportThrowable(e23, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    this.mBitrate = 0;
                }
                try {
                    this.mRealBitrate = jSONObjectOptJSONObject5.optInt("real_bitrate");
                } catch (Exception e24) {
                    CatcherTrace.reportThrowable(e24, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    this.mRealBitrate = 0;
                }
                try {
                    this.mAvgBitrate = jSONObjectOptJSONObject5.optInt("avg_bitrate");
                } catch (Exception e25) {
                    CatcherTrace.reportThrowable(e25, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    this.mAvgBitrate = 0;
                }
                this.mFileId = jSONObjectOptJSONObject5.optString("file_id");
                this.mFileHash = jSONObjectOptJSONObject5.optString("file_hash");
                if (!TextUtils.isEmpty(this.mFileId) && TextUtils.isEmpty(this.mFileHash)) {
                    this.mFileHash = "fileid" + this.mFileId;
                }
                try {
                    this.mSize = jSONObjectOptJSONObject5.optLong("size", 0L);
                } catch (Exception e26) {
                    CatcherTrace.reportThrowable(e26, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    this.mSize = 0L;
                }
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("encrypt_info");
            if (jSONObjectOptJSONObject6 != null) {
                this.mEncrypt = jSONObjectOptJSONObject6.optBoolean("encrypt");
                this.mSpadea = jSONObjectOptJSONObject6.optString("spade_a");
                this.mKid = jSONObjectOptJSONObject6.optString("kid");
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("p2p_info");
            if (jSONObjectOptJSONObject7 != null) {
                this.mP2pVerifyUrl = jSONObjectOptJSONObject7.optString("p2p_verify_url");
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("check_info");
            if (jSONObjectOptJSONObject8 != null) {
                this.mCheckInfo = jSONObjectOptJSONObject8.optString("check_info");
            }
            JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("base_range_info");
            if (jSONObjectOptJSONObject9 != null) {
                this.mInitRange = jSONObjectOptJSONObject9.optString("init_range");
                this.mIndexRange = jSONObjectOptJSONObject9.optString("index_range");
                this.mFirstMoofRange = jSONObjectOptJSONObject9.optString("first_moof_range");
            }
            this.mSegmentSizeInfo = jSONObject.optString("segment_size_info");
            JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("barrage_info");
            if (jSONObjectOptJSONObject10 != null) {
                this.mBarrageMaskOffset = jSONObjectOptJSONObject10.optString("barrage_mask_offset");
            }
            if (jSONObject.has("fitter_info")) {
                C437410Gym c437410Gym2 = new C437410Gym();
                this.mBitrateFitterInfo = c437410Gym2;
                c437410Gym2.LIZJ(jSONObject.optJSONObject("fitter_info"));
            }
            if (jSONObject.has("pkt_offset")) {
                try {
                    JSONArray jSONArray2 = new JSONArray(jSONObject.optString("pkt_offset"));
                    if (jSONArray2.length() > 0) {
                        this.mPacketOffset = new HashMap<>();
                        for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                            JSONArray jSONArrayOptJSONArray2 = jSONArray2.optJSONArray(i3);
                            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() == 2) {
                                this.mPacketOffset.put(Double.valueOf(jSONArrayOptJSONArray2.optDouble(0)), Long.valueOf(jSONArrayOptJSONArray2.optLong(1)));
                            }
                        }
                    }
                } catch (Exception e27) {
                    CatcherTrace.reportThrowable(e27, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e27);
                }
            }
            try {
                this.mLanguageId = jSONObject.optInt("language_id", -1);
            } catch (Exception e28) {
                e = e28;
            }
            try {
                this.mLanguageCode = jSONObject.optString("language_code", "");
                this.mDubVersion = jSONObject.optString("dub_version", "");
                return;
            } catch (Exception e29) {
                e = e29;
                CatcherTrace.reportThrowable(e, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                this.mLanguageId = -1;
                this.mLanguageCode = "";
                this.mDubVersion = "";
                return;
            }
        }
        this.mBitrateVer2 = jSONObject.optInt("Bitrate");
        try {
            this.mRealBitrate = jSONObject.optInt("RealBitrate");
        } catch (Exception e30) {
            CatcherTrace.reportThrowable(e30, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            this.mRealBitrate = 0;
        }
        try {
            this.mAvgBitrate = jSONObject.optInt("AvgBitrate");
        } catch (Exception e31) {
            CatcherTrace.reportThrowable(e31, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            this.mAvgBitrate = 0;
        }
        this.mFileHashVer2 = jSONObject.optString("FileHash");
        this.mSizeVer2 = jSONObject.optLong("Size");
        this.mVHeightVer2 = jSONObject.optInt("Height");
        this.mVWidthVer2 = jSONObject.optInt("Width");
        this.mVTypeVer2 = jSONObject.optString("Format");
        this.mCodecTypeVer2 = jSONObject.optString("Codec");
        this.mLogoTypeVer2 = jSONObject.optString("Logo");
        this.mDefinitionVer2 = jSONObject.optString("Definition");
        this.mQualityVer2 = jSONObject.optString("Quality");
        this.mSpadeaVer2 = jSONObject.optString("PlayAuth");
        this.mMainUrlVer2 = jSONObject.optString("MainPlayUrl");
        this.mBackupUrl1Ver2 = jSONObject.optString("BackupPlayUrl");
        String strOptString4 = jSONObject.optString("MediaType");
        try {
            this.mQualityType = jSONObject.optInt("QualityType");
        } catch (Exception e32) {
            CatcherTrace.reportThrowable(e32, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            this.mQualityType = 0;
        }
        if (!TextUtils.isEmpty(strOptString4)) {
            if (strOptString4.equals(UGCMonitor.TYPE_VIDEO)) {
                this.mMediaType = VideoRef.TYPE_VIDEO;
            } else if (strOptString4.equals("audio")) {
                this.mMediaType = VideoRef.TYPE_AUDIO;
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (!TextUtils.isEmpty(this.mMainUrlVer2)) {
            arrayList4.add(this.mMainUrlVer2);
        }
        if (!TextUtils.isEmpty(this.mBackupUrl1Ver2)) {
            arrayList4.add(this.mBackupUrl1Ver2);
        }
        String[] strArr4 = new String[arrayList4.size()];
        this.mURLsVer2 = strArr4;
        arrayList4.toArray(strArr4);
        this.preLoadIntervalVer2 = jSONObject.optInt("PreloadInterval", -1);
        this.preLoadMinStepVer2 = jSONObject.optInt("PreloadMinStep");
        this.preLoadMaxStepVer2 = jSONObject.optInt("PreloadMaxStep");
        this.preLoadSizeVer2 = jSONObject.optInt("PreloadSize");
        String strOptString5 = jSONObject.optString("FileID");
        this.mFileId = strOptString5;
        if (!TextUtils.isEmpty(strOptString5) && !TextUtils.isEmpty(this.mVTypeVer2) && (this.mVTypeVer2.equals("hls") || this.mVTypeVer2.equals("m3u8"))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fileid");
            sb2.append(this.mFileId);
            this.mFileHashVer2 = StringBuilderCache.release(sb2);
        }
        this.mP2pVerifyUrl = jSONObject.optString("P2pVerifyURL");
        this.mCheckInfo = jSONObject.optString("CheckInfo");
        this.mInitRange = jSONObject.optString("InitRange");
        this.mIndexRange = jSONObject.optString("IndexRange");
        this.mFirstMoofRange = jSONObject.optString("FirstMoofRange");
        this.mSegmentSizeInfo = jSONObject.optString("SegmentSizeInfo");
        this.mKid = jSONObject.optString("PlayAuthID");
        if (jSONObject.has("fitter_info")) {
            C437410Gym c437410Gym3 = new C437410Gym();
            this.mBitrateFitterInfo = c437410Gym3;
            c437410Gym3.LIZJ(jSONObject.optJSONObject("fitter_info"));
        }
        if (jSONObject.has("pkt_offset")) {
            try {
                JSONArray jSONArray3 = new JSONArray(jSONObject.optString("pkt_offset"));
                if (jSONArray3.length() > 0) {
                    this.mPacketOffset = new HashMap<>();
                    for (int i4 = 0; i4 < jSONArray3.length(); i4++) {
                        JSONArray jSONArrayOptJSONArray3 = jSONArray3.optJSONArray(i4);
                        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() == 2) {
                            this.mPacketOffset.put(Double.valueOf(jSONArrayOptJSONArray3.optDouble(0)), Long.valueOf(jSONArrayOptJSONArray3.optLong(1)));
                        }
                    }
                }
            } catch (Exception e33) {
                CatcherTrace.reportThrowable(e33, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e33);
            }
        }
        try {
            this.mLanguageId = jSONObject.optInt("LanguageId", -1);
            try {
                this.mLanguageCode = jSONObject.optString("LanguageCode", "");
                this.mDubVersion = jSONObject.optString("DubVersion", "");
            } catch (Exception e34) {
                e = e34;
                CatcherTrace.reportThrowable(e, "c.s.tt.mo.VideoInfo", "com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                this.mLanguageId = -1;
                this.mLanguageCode = "";
                this.mDubVersion = "";
            }
        } catch (Exception e35) {
            e = e35;
        }
    }

    public int getPreloadInterval() {
        int i = this.mVersion;
        if (i != 2 && i != 4) {
            return this.preloadInterval;
        }
        return this.preLoadIntervalVer2;
    }

    public int getSocketBuffer() {
        int i = this.mVersion;
        if (i != 2 && i != 4) {
            return this.mSocketBuffer;
        }
        return 0;
    }

    public boolean isUseVideoProxy() {
        int i = this.mVersion;
        if (i == 2 || i == 4 || this.useVideoProxy != 1) {
            return false;
        }
        return true;
    }

    public Map<String, Object> toSelectMediaInfo() {
        String str;
        HashMap map = new HashMap();
        if (getMediatype() == VideoRef.TYPE_VIDEO) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "audio";
        }
        map.put("media_type", str);
        map.put("file_size", Long.valueOf(getValueLong(12)));
        if (1 == EngineGlobalConfig.getInstance().LJIIIZ && getValueInt(44) > 0) {
            map.put("bitrate", Integer.valueOf(getValueInt(44)));
        } else {
            map.put("bitrate", Integer.valueOf(getValueInt(3)));
        }
        map.put("definition", getValueStr(7));
        map.put("file_hash", getValueStr(15));
        map.put("codec", getValueStr(8));
        if (getValueInt(51) > 0) {
            map.put("additional_flag", Integer.valueOf(getValueInt(51)));
        }
        return map;
    }

    public VideoInfo copyInfo() {
        VideoInfo videoInfo = new VideoInfo(this.mKeyseed);
        videoInfo.mVersion = this.mVersion;
        videoInfo.mURLs = this.mURLs;
        videoInfo.mMainUrl = this.mMainUrl;
        videoInfo.mBackupUrl1 = this.mBackupUrl1;
        videoInfo.mBackupUrl2 = this.mBackupUrl2;
        videoInfo.mBackupUrl3 = this.mBackupUrl3;
        videoInfo.mVWidth = this.mVWidth;
        videoInfo.mVHeight = this.mVHeight;
        videoInfo.mAdditionalFlag = this.mAdditionalFlag;
        videoInfo.mEncrypt = this.mEncrypt;
        videoInfo.mSpadea = this.mSpadea;
        videoInfo.mGbr = this.mGbr;
        videoInfo.mStorePath = this.mStorePath;
        videoInfo.mVType = this.mVType;
        videoInfo.mCodecType = this.mCodecType;
        videoInfo.mFileHash = this.mFileHash;
        videoInfo.mDefinition = this.mDefinition;
        videoInfo.preloadSize = this.preloadSize;
        videoInfo.playLoadMinStep = this.playLoadMinStep;
        videoInfo.playLoadMaxStep = this.playLoadMaxStep;
        videoInfo.mSize = this.mSize;
        videoInfo.mVideoDuration = this.mVideoDuration;
        videoInfo.preloadInterval = this.preloadInterval;
        videoInfo.useVideoProxy = this.useVideoProxy;
        videoInfo.mSocketBuffer = this.mSocketBuffer;
        videoInfo.isAutoDefinition = this.isAutoDefinition;
        videoInfo.mQuality = this.mQuality;
        videoInfo.mLogoType = this.mLogoType;
        videoInfo.mFileHash = this.mFileHash;
        videoInfo.mCheckInfo = this.mCheckInfo;
        videoInfo.mInitRange = this.mInitRange;
        videoInfo.mIndexRange = this.mIndexRange;
        videoInfo.mFirstMoofRange = this.mFirstMoofRange;
        videoInfo.mSegmentSizeInfo = this.mSegmentSizeInfo;
        videoInfo.mPcdnGearKey = this.mPcdnGearKey;
        videoInfo.mKid = this.mKid;
        videoInfo.mQualityType = this.mQualityType;
        videoInfo.mBitrateFitterInfo = this.mBitrateFitterInfo;
        videoInfo.mURLsVer2 = this.mURLsVer2;
        videoInfo.mMainUrlVer2 = this.mMainUrlVer2;
        videoInfo.mVWidthVer2 = this.mVWidthVer2;
        videoInfo.mVHeightVer2 = this.mVHeightVer2;
        videoInfo.mSpadeaVer2 = this.mSpadeaVer2;
        videoInfo.mVTypeVer2 = this.mVTypeVer2;
        videoInfo.mCodecTypeVer2 = this.mCodecTypeVer2;
        videoInfo.mDefinitionVer2 = this.mDefinitionVer2;
        videoInfo.preLoadSizeVer2 = this.preLoadSizeVer2;
        videoInfo.preLoadMinStepVer2 = this.preLoadMinStepVer2;
        videoInfo.preLoadMaxStepVer2 = this.preLoadMaxStepVer2;
        videoInfo.mSizeVer2 = this.mSizeVer2;
        videoInfo.preLoadIntervalVer2 = this.preLoadIntervalVer2;
        videoInfo.mLogoTypeVer2 = this.mLogoTypeVer2;
        videoInfo.mFileId = this.mFileId;
        videoInfo.mP2pVerifyUrl = this.mP2pVerifyUrl;
        videoInfo.mMediaType = this.mMediaType;
        videoInfo.mFileHashVer2 = this.mFileHashVer2;
        videoInfo.mRealBitrate = this.mRealBitrate;
        videoInfo.mInfoId = this.mInfoId;
        videoInfo.mBitrate = this.mBitrate;
        videoInfo.mQualityVer2 = this.mQualityVer2;
        videoInfo.mBackupUrl1Ver2 = this.mBackupUrl1Ver2;
        videoInfo.mBitrateVer2 = this.mBitrateVer2;
        videoInfo.mAvgBitrate = this.mAvgBitrate;
        return videoInfo;
    }

    public JSONObject toBashJsonObject() throws JSONException {
        String str;
        int valueInt;
        try {
            JSONObject jSONObject = new JSONObject();
            String[] valueStrArr = getValueStrArr(16);
            if (valueStrArr == null || valueStrArr.length <= 0) {
                return null;
            }
            String valueStr = getValueStr(34);
            String valueStr2 = getValueStr(6);
            if (!TextUtils.isEmpty(valueStr2) && valueStr2.equals("mp4") && (valueInt = getValueInt(38)) > 0) {
                valueStr = "0-" + (valueInt - 1);
            }
            jSONObject.put("main_url", valueStrArr[0]);
            if (valueStrArr.length > 1) {
                str = valueStrArr[1];
            } else {
                str = "";
            }
            jSONObject.put("backup_url_1", str);
            jSONObject.put("bitrate", getValueInt(3));
            jSONObject.put("vwidth", getValueInt(1));
            jSONObject.put("vheight", getValueInt(2));
            jSONObject.put("init_range", valueStr);
            jSONObject.put("index_range", getValueStr(35));
            jSONObject.put("first_moof_range", getValueStr(47));
            jSONObject.put("segment_size_info", getValueStr(50));
            jSONObject.put("check_info", getValueStr(31));
            jSONObject.put("kid", getValueStr(36));
            jSONObject.put("file_hash", TTHelper.LJII(getValueStr(15)));
            jSONObject.put("loudness", getValueFloat(39));
            jSONObject.put("peak", getValueFloat(40));
            jSONObject.put("info_id", getValueInt(42));
            jSONObject.put("file_size", getValueLong(12));
            jSONObject.put("pcdn_grear_key", getValueStr(51));
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.mo.VideoInfo", "tbas5job", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0158 A[PHI: r4
      0x0158: PHI (r4v6 int) = (r4v5 int), (r4v5 int), (r4v5 int), (r4v12 int) binds: [B:33:0x013d, B:35:0x0143, B:37:0x0146, B:40:0x0152] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.Object> toMediaInfo() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.model.VideoInfo.toMediaInfo():java.util.Map");
    }

    public void setMediaType(int i) {
        this.mMediaType = i;
    }

    public void setResolution(Resolution resolution) {
        this.mResolution = resolution;
    }

    public void setVersion(int i) {
        this.mVersion = i;
    }

    public boolean getValueBool(int i) {
        if (this.mVersion != 1 || i != 4) {
            return false;
        }
        return this.mEncrypt;
    }

    public float getValueFloat(int i) {
        if (i != 39) {
            if (i != 40) {
                return 0.0f;
            }
            return this.mPeak;
        }
        return this.mLoudness;
    }

    public long getValueLong(int i) {
        if (this.mVersion == 2) {
            if (i != 12) {
                return -1L;
            }
            return this.mSizeVer2;
        }
        if (i != 12) {
            if (i != 30) {
                return -1L;
            }
            return this.mUrlExpiredT;
        }
        return this.mSize;
    }

    public String[] getValueStrArr(int i) {
        if (this.mVersion == 2) {
            if (i != 16) {
                return new String[0];
            }
            return this.mURLsVer2;
        }
        if (i != 16) {
            return new String[0];
        }
        return this.mURLs;
    }

    public VideoInfo(String str) {
        Resolution resolution = Resolution.Standard;
        this.mResolution = resolution;
        this.mResolutionStr = resolution.toString(VideoRef.TYPE_VIDEO);
        this.mFileId = null;
        this.mP2pVerifyUrl = null;
        this.mUrlExpiredT = 0L;
        this.isOptionalGear = true;
        this.mDecodeComplexity = null;
        this.mExtraInfo = null;
        this.mEncrypt = false;
        this.mSpadea = null;
        this.mSize = 0L;
        this.mVideoDuration = 0;
        this.preloadInterval = 0;
        this.useVideoProxy = 1;
        this.mSocketBuffer = 0;
        this.isAutoDefinition = false;
        this.mMediaType = 0;
        this.mPreloadGearInfo = null;
        this.mLoudness = 0.0f;
        this.mPeak = 0.0f;
        this.mQualityType = 0;
        this.mInfoId = -1;
        this.mLanguageId = -1;
        this.mLanguageCode = "";
        this.mDubVersion = "";
        this.mPcdnGearKey = "";
        this.mURLsVer2 = null;
        this.mSpadeaVer2 = null;
        this.mCodecTypeVer2 = null;
        this.preLoadIntervalVer2 = 0;
        this.mSizeVer2 = 0L;
        this.mLogoTypeVer2 = null;
        this.mQualityVer2 = null;
        this.mBackupUrl1Ver2 = null;
        this.mQualityDesc = null;
        this.mBarrageMaskOffset = null;
        this.mBitrateFitterInfo = null;
        this.mKeyseed = str;
    }

    private void initPreloadGearFromDynamicItem(SimVideoFrameOffset[] simVideoFrameOffsetArr) throws JSONException {
        if (simVideoFrameOffsetArr == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (SimVideoFrameOffset simVideoFrameOffset : simVideoFrameOffsetArr) {
                if (simVideoFrameOffset != null) {
                    if (simVideoFrameOffset.getFrame() > 0 && simVideoFrameOffset.getOffset() > 0) {
                        jSONObject.put("g_" + simVideoFrameOffset.getFrame(), simVideoFrameOffset.getOffset());
                    } else if (simVideoFrameOffset.getTime() > 0 && simVideoFrameOffset.getOffset() > 0) {
                        jSONObject.put("t_" + simVideoFrameOffset.getTime(), simVideoFrameOffset.getOffset());
                    }
                }
            }
            this.mPreloadGearInfo = jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.mo.VideoInfo", "initPreloadGearFromDynamicItem", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setResolutionBaseMap(HashMap<String, Resolution> map) {
        String valueStr;
        if (map != null && map.size() > 0) {
            int i = this.mMediaType;
            if (i == VideoRef.TYPE_AUDIO) {
                valueStr = getValueStr(18);
                if (TextUtils.isEmpty(valueStr)) {
                    valueStr = Resolution.Standard.toString(this.mMediaType);
                }
            } else if (i == VideoRef.TYPE_VIDEO) {
                valueStr = getValueStr(7);
                if (TextUtils.isEmpty(valueStr)) {
                    valueStr = Resolution.Standard.toString(this.mMediaType);
                }
            } else {
                valueStr = null;
            }
            Resolution resolution = map.get(valueStr);
            this.mResolution = resolution;
            if (resolution == null) {
                this.mResolution = Resolution.Standard;
            }
        }
    }

    private void initWithSubInfoForVer1(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("encrypt_info");
                if (jSONObjectOptJSONObject != null) {
                    this.mEncrypt = jSONObjectOptJSONObject.optBoolean("encrypt");
                    this.mSpadea = jSONObjectOptJSONObject.optString("spade_a");
                    this.mKid = jSONObjectOptJSONObject.optString("kid");
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("p2p_info");
                if (jSONObjectOptJSONObject2 != null) {
                    this.mP2pVerifyUrl = jSONObjectOptJSONObject2.optString("p2p_verify_url");
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("check_info");
                if (jSONObjectOptJSONObject3 != null) {
                    this.mCheckInfo = jSONObjectOptJSONObject3.optString("check_info");
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("base_range_info");
                if (jSONObjectOptJSONObject4 != null) {
                    this.mInitRange = jSONObjectOptJSONObject4.optString("init_range");
                    this.mIndexRange = jSONObjectOptJSONObject4.optString("index_range");
                    this.mFirstMoofRange = jSONObjectOptJSONObject4.optString("first_moof_range");
                }
                this.mSegmentSizeInfo = jSONObject.optString("segment_size_info");
                this.mPcdnGearKey = jSONObject.optString("gear_des_key");
                JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("barrage_info");
                if (jSONObjectOptJSONObject5 != null) {
                    this.mBarrageMaskOffset = jSONObjectOptJSONObject5.optString("barrage_mask_offset");
                }
                if (jSONObject.has("fitter_info")) {
                    C437410Gym c437410Gym = new C437410Gym();
                    this.mBitrateFitterInfo = c437410Gym;
                    c437410Gym.LIZJ(jSONObject.optJSONObject("fitter_info"));
                }
                JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("volume");
                if (jSONObjectOptJSONObject6 != null && (jSONObjectOptJSONObject6.has("loudness") || jSONObjectOptJSONObject6.has("peak"))) {
                    this.mLoudness = (float) jSONObjectOptJSONObject6.optDouble("loudness");
                    this.mPeak = (float) jSONObjectOptJSONObject6.optDouble("peak");
                }
                this.mQualityType = jSONObject.optInt("quality_type", this.mQualityType);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.tt.mo.VideoInfo", "initWithSubInfoForVer1", "java/lang/Throwable", ProfileManager.VERSION);
                TTVideoEngineLog.e("VideoInfo", "parse sub info error");
            }
        }
    }

    @Override // X.C0IM3
    public int getValueInt(int i) {
        if (i == 38) {
            C437410Gym c437410Gym = this.mBitrateFitterInfo;
            if (c437410Gym != null) {
                return c437410Gym.LIZIZ;
            }
            return 0;
        }
        if (this.mVersion == 2) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 13) {
                            if (i != 44) {
                                if (i != 49) {
                                    if (i != 41) {
                                        if (i != 42) {
                                            switch (i) {
                                                case 9:
                                                    return this.preLoadSizeVer2;
                                                case 10:
                                                    return this.preLoadMinStepVer2;
                                                case 11:
                                                    return this.preLoadMaxStepVer2;
                                                default:
                                                    return -1;
                                            }
                                        }
                                        return this.mInfoId;
                                    }
                                    return this.mQualityType;
                                }
                                return this.mAvgBitrate;
                            }
                            return this.mRealBitrate;
                        }
                        return this.preLoadIntervalVer2;
                    }
                    return this.mBitrateVer2;
                }
                return this.mVHeightVer2;
            }
            return this.mVWidthVer2;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 13) {
                        if (i != 27) {
                            if (i != 44) {
                                if (i != 49) {
                                    if (i != 51) {
                                        if (i != 41) {
                                            if (i != 42) {
                                                switch (i) {
                                                    case 9:
                                                        return this.preloadSize;
                                                    case 10:
                                                        return this.playLoadMinStep;
                                                    case 11:
                                                        return this.playLoadMaxStep;
                                                    default:
                                                        switch (i) {
                                                            case 20:
                                                                return this.mGbr;
                                                            case 21:
                                                                return this.useVideoProxy;
                                                            case MotionEventCompat.AXIS_GAS /* 22 */:
                                                                return this.mSocketBuffer;
                                                            default:
                                                                return -1;
                                                        }
                                                }
                                            }
                                            return this.mInfoId;
                                        }
                                        return this.mQualityType;
                                    }
                                    return this.mAdditionalFlag;
                                }
                                return this.mAvgBitrate;
                            }
                            return this.mRealBitrate;
                        }
                        return this.mVideoDuration;
                    }
                    return this.preloadInterval;
                }
                return this.mBitrate;
            }
            return this.mVHeight;
        }
        return this.mVWidth;
    }

    public void initWithDynamicItemForVer1(C13RE c13re) throws JSONException {
        if (!TextUtils.isEmpty(c13re.LJIILJJIL) && this.mVersion != 3) {
            this.mVersion = 1;
        }
        ArrayList arrayList = new ArrayList();
        this.mMainUrl = TTHelper.LIZIZ(c13re.LJIILJJIL, this.mKeyseed);
        this.mBackupUrl1 = TTHelper.LIZIZ(c13re.LJIILL, this.mKeyseed);
        this.mBackupUrl2 = TTHelper.LIZIZ(c13re.LJIILLIIL, this.mKeyseed);
        this.mBackupUrl3 = TTHelper.LIZIZ(c13re.LJIIZILJ, this.mKeyseed);
        if (!TextUtils.isEmpty(this.mMainUrl)) {
            arrayList.add(this.mMainUrl);
        }
        if (!TextUtils.isEmpty(this.mBackupUrl1)) {
            arrayList.add(this.mBackupUrl1);
        }
        if (!TextUtils.isEmpty(this.mBackupUrl2)) {
            arrayList.add(this.mBackupUrl2);
        }
        if (!TextUtils.isEmpty(this.mBackupUrl3)) {
            arrayList.add(this.mBackupUrl3);
        }
        String[] strArr = new String[arrayList.size()];
        this.mURLs = strArr;
        arrayList.toArray(strArr);
        this.mVWidth = c13re.LJI;
        this.mVHeight = c13re.LJII;
        this.mAdditionalFlag = c13re.LJIIIIZZ;
        this.mBitrate = (int) c13re.LJIIIZ;
        this.mRealBitrate = (int) c13re.LIZ;
        this.mQualityType = c13re.LJ;
        this.mVType = c13re.LJFF;
        this.mDefinition = c13re.LIZJ;
        this.mCodecType = c13re.LJIIJJI;
        this.mSize = c13re.LJIIJ;
        this.mFileHash = c13re.LJIIL;
        this.mQuality = c13re.LIZLLL;
        String str = c13re.LJIILIIL;
        this.mFileId = str;
        this.mDecodeComplexity = c13re.LJIJJ;
        this.mExtraInfo = c13re.LJIJJLI;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.mVType) && (this.mVType.equals("hls") || this.mVType.equals("m3u8"))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fileid");
            sb.append(this.mFileId);
            this.mFileHash = StringBuilderCache.release(sb);
        }
        initPreloadGearFromDynamicItem(c13re.LJIJI);
        initWithSubInfoForVer1(c13re.LJIJ);
    }

    @Override // X.C0IM3
    public String getValueStr(int i) {
        if (i != 26) {
            if (i != 31) {
                if (i != 42) {
                    if (i != 28) {
                        if (i != 29) {
                            if (i != 47) {
                                if (i != 48) {
                                    if (i != 50) {
                                        if (i != 51) {
                                            switch (i) {
                                                case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                                    return this.mInitRange;
                                                case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                                                    return this.mIndexRange;
                                                case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                                                    return this.mKid;
                                                default:
                                                    switch (i) {
                                                        case 53:
                                                            break;
                                                        case 54:
                                                            return this.mDecodeComplexity;
                                                        case 55:
                                                            return this.mExtraInfo;
                                                        default:
                                                            if (this.mVersion == 2) {
                                                                if (i != 0) {
                                                                    if (i != 15) {
                                                                        if (i != 5) {
                                                                            if (i != 6) {
                                                                                if (i != 7) {
                                                                                    if (i != 8) {
                                                                                        switch (i) {
                                                                                            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                                                                                return this.mBackupUrl1Ver2;
                                                                                            case 18:
                                                                                                return this.mQualityVer2;
                                                                                            case 19:
                                                                                                return this.mLogoTypeVer2;
                                                                                            default:
                                                                                                return "";
                                                                                        }
                                                                                    }
                                                                                    return this.mCodecTypeVer2;
                                                                                }
                                                                                return this.mDefinitionVer2;
                                                                            }
                                                                            return this.mVTypeVer2;
                                                                        }
                                                                        return this.mSpadeaVer2;
                                                                    }
                                                                    return this.mFileHashVer2;
                                                                }
                                                                return this.mMainUrlVer2;
                                                            }
                                                            if (i != 0) {
                                                                if (i != 15) {
                                                                    if (i != 37) {
                                                                        if (i != 43) {
                                                                            if (i != 5) {
                                                                                if (i != 6) {
                                                                                    if (i != 7) {
                                                                                        if (i != 8) {
                                                                                            if (i != 32) {
                                                                                                if (i != 33) {
                                                                                                    switch (i) {
                                                                                                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                                                                                            return this.mBackupUrl1;
                                                                                                        case 18:
                                                                                                            return this.mQuality;
                                                                                                        case 19:
                                                                                                            return this.mLogoType;
                                                                                                        default:
                                                                                                            switch (i) {
                                                                                                                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                                                                                    return this.mBackupUrl2;
                                                                                                                case 24:
                                                                                                                    return this.mBackupUrl3;
                                                                                                                case MotionEventCompat.AXIS_TILT /* 25 */:
                                                                                                                    return this.mStorePath;
                                                                                                                default:
                                                                                                                    return "";
                                                                                                            }
                                                                                                    }
                                                                                                }
                                                                                                return this.mBarrageMaskOffset;
                                                                                            }
                                                                                            return this.mQualityDesc;
                                                                                        }
                                                                                        return this.mCodecType;
                                                                                    }
                                                                                    return this.mDefinition;
                                                                                }
                                                                                return this.mVType;
                                                                            }
                                                                            return this.mSpadea;
                                                                        }
                                                                        return this.mAIBarrageUrl;
                                                                    }
                                                                    return this.mBarrageMaskUrl;
                                                                }
                                                                return this.mFileHash;
                                                            }
                                                            return this.mMainUrl;
                                                    }
                                            }
                                        } else {
                                            return this.mPcdnGearKey;
                                        }
                                    } else {
                                        return this.mSegmentSizeInfo;
                                    }
                                } else {
                                    return this.mResolution.toString(VideoRef.TYPE_VIDEO);
                                }
                            } else {
                                return this.mFirstMoofRange;
                            }
                        } else {
                            return this.mP2pVerifyUrl;
                        }
                    }
                    return this.mFileId;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(this.mInfoId);
                return StringBuilderCache.release(sb);
            }
            return this.mCheckInfo;
        }
        return this.mResolutionStr;
    }

    public void setValue(int i, boolean z) {
        if (i != 4) {
            if (i != 100) {
                return;
            }
            this.isOptionalGear = z;
            return;
        }
        this.mEncrypt = z;
    }

    public static void com_ss_ttvideoengine_model_VideoInfo_com_ss_android_ugc_aweme_lancet_player_AwemeLancet_extractFields(VideoInfo videoInfo, JSONObject jSONObject) {
        int valueInt;
        videoInfo.com_ss_ttvideoengine_model_VideoInfo__extractFields$___twin___(jSONObject);
        if (DashVideoModelBitrateFixExp.val && (valueInt = videoInfo.getValueInt(44)) > 0) {
            videoInfo.setValue(3, valueInt);
        }
    }

    public void setValue(int i, float f) {
        if (i != 39) {
            if (i != 40) {
                return;
            }
            this.mPeak = f;
            return;
        }
        this.mLoudness = f;
    }

    public void setValue(int i, String[] strArr) {
        if (i != 16) {
            return;
        }
        this.mURLs = strArr;
        this.mURLsVer2 = strArr;
    }

    public void setValue(int i, long j) {
        if (i != 12) {
            return;
        }
        this.mSize = j;
        this.mSizeVer2 = j;
    }

    public void setValue(int i, int i2) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 13) {
                        if (i != 27) {
                            if (i != 49) {
                                if (i != 51) {
                                    switch (i) {
                                        case 9:
                                            this.preloadSize = i2;
                                            this.preLoadSizeVer2 = i2;
                                            break;
                                        case 10:
                                            this.playLoadMinStep = i2;
                                            break;
                                        case 11:
                                            this.playLoadMaxStep = i2;
                                            break;
                                        default:
                                            switch (i) {
                                                case 20:
                                                    this.mGbr = i2;
                                                    break;
                                                case 21:
                                                    this.useVideoProxy = i2;
                                                    break;
                                                case MotionEventCompat.AXIS_GAS /* 22 */:
                                                    this.mSocketBuffer = i2;
                                                    break;
                                            }
                                    }
                                    return;
                                }
                                this.mAdditionalFlag = i2;
                                return;
                            }
                            this.mAvgBitrate = i2;
                            return;
                        }
                        this.mVideoDuration = i2;
                        return;
                    }
                    this.preloadInterval = i2;
                    this.preLoadIntervalVer2 = i2;
                    return;
                }
                this.mBitrate = i2;
                this.mBitrateVer2 = i2;
                return;
            }
            this.mVHeight = i2;
            this.mVHeightVer2 = i2;
            return;
        }
        this.mVWidth = i2;
        this.mVWidthVer2 = i2;
    }

    public void setValue(int i, String str) {
        if (i != 0) {
            if (i != 15) {
                if (i != 5) {
                    if (i != 6) {
                        if (i != 7) {
                            if (i != 8) {
                                if (i != 54) {
                                    if (i != 55) {
                                        switch (i) {
                                            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                                this.mBackupUrl1Ver2 = str;
                                                this.mBackupUrl1 = str;
                                                break;
                                            case 18:
                                                this.mQualityVer2 = str;
                                                this.mQuality = str;
                                                break;
                                            case 19:
                                                this.mLogoTypeVer2 = str;
                                                this.mLogoType = str;
                                                break;
                                            default:
                                                switch (i) {
                                                    case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                        this.mBackupUrl2 = str;
                                                        break;
                                                    case 24:
                                                        this.mBackupUrl3 = str;
                                                        break;
                                                    case MotionEventCompat.AXIS_TILT /* 25 */:
                                                        this.mStorePath = str;
                                                        break;
                                                    case 26:
                                                        this.mResolutionStr = str;
                                                        break;
                                                }
                                        }
                                        return;
                                    }
                                    this.mExtraInfo = str;
                                    return;
                                }
                                this.mDecodeComplexity = str;
                                return;
                            }
                            this.mCodecTypeVer2 = str;
                            this.mCodecType = str;
                            return;
                        }
                        this.mDefinitionVer2 = str;
                        this.mDefinition = str;
                        return;
                    }
                    this.mVTypeVer2 = str;
                    this.mVType = str;
                    return;
                }
                this.mSpadeaVer2 = str;
                this.mSpadea = str;
                return;
            }
            this.mFileHashVer2 = str;
            this.mFileHash = str;
            return;
        }
        this.mMainUrlVer2 = str;
        this.mMainUrl = str;
    }
}
