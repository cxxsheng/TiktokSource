package com.ss.android.ugc.playerkit.model;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.meta.BarrageMaskInfo;
import com.ss.android.ugc.playerkit.model.meta.BrightInfo;
import com.ss.android.ugc.playerkit.model.meta.GearVQMInfo;
import com.ss.android.ugc.playerkit.model.meta.PlayTimeInfo;
import com.ss.android.ugc.playerkit.model.meta.VidToken;
import com.ss.android.ugc.playerkit.model.meta.VideoTagInfo;
import com.ss.android.ugc.playerkit.model.meta.VolumeInfo;
import com.ss.android.ugc.playerkit.model.meta.WatchTimeInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class MetaInfo implements Serializable {
    public static final MetaInfo EMPTY = new MetaInfo();
    public static final Map<String, MetaInfo> store = new LimitSizeLinkedHashMap(100);
    public transient VidToken a;
    public transient BarrageMaskInfo b;
    public volatile transient PlayTimeInfo c;
    public volatile transient GearVQMInfo d;
    public volatile transient WatchTimeInfo e;
    public transient VolumeInfo f;
    public transient BrightInfo g;
    public transient VideoTagInfo h;
    public transient Double i;
    public transient Boolean j;
    public transient String k;
    public transient JSONObject l;

    /* renamed from: m, reason: collision with root package name */
    public transient JSONObject f14079m;
    public final String metaStr;
    public transient String n;

    public MetaInfo() {
    }

    public String getMetaStr() {
        return this.metaStr;
    }

    public String toString() {
        return this.metaStr;
    }

    public BarrageMaskInfo getBarrageMaskInfo() {
        if (this.b == null) {
            this.b = LIZ(getJson());
        }
        return this.b;
    }

    public BrightInfo getBrightInfo() {
        if (this.g == null) {
            this.g = LIZIZ(getJson());
        }
        return this.g;
    }

    public GearVQMInfo getGearVQMInfo() {
        if (this.d == null) {
            this.d = LIZJ(getJson());
        }
        return this.d;
    }

    public JSONObject getNetInfo() {
        if (this.f14079m == null) {
            this.f14079m = LIZLLL(getJson());
        }
        return this.f14079m;
    }

    public PlayTimeInfo getPlayTimeInfo() {
        if (this.c == null) {
            this.c = LJ(getJson());
        }
        return this.c;
    }

    public String getStrategyTokens() {
        if (this.k == null) {
            this.k = getJson().optString("strategy_tokens", "");
        }
        return this.k;
    }

    public VidToken getVidToken() {
        if (PlayerSettingCenter.getEnableMetaVidPlay().booleanValue()) {
            if (this.a == null) {
                this.a = LJFF(getJson());
            }
            return this.a;
        }
        return null;
    }

    public VolumeInfo getVolumeInfo() {
        if (this.f == null) {
            this.f = LJI(getJson());
        }
        return this.f;
    }

    public double getVqsOrigin() {
        if (this.i == null) {
            this.i = Double.valueOf(LJII(getJson()));
        }
        return this.i.doubleValue();
    }

    public WatchTimeInfo getWatchTimeInfo() {
        if (this.e == null) {
            this.e = LJIIIIZZ(getJson());
        }
        return this.e;
    }

    public String getBusinessInfo() {
        if (this.n == null) {
            String strOptString = "";
            try {
                strOptString = getJson().optString("business_info", "");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.mo.MetaInfo", "optBusinessInfo", "java/lang/Throwable", ProfileManager.VERSION);
            }
            this.n = strOptString;
        }
        return this.n;
    }

    public JSONObject getJson() {
        JSONObject jSONObject;
        if (this.l == null) {
            try {
                jSONObject = new JSONObject(this.metaStr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.mo.MetaInfo", "optMetaJSON", "java/lang/Throwable", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            this.l = jSONObject;
        }
        return this.l;
    }

    public VideoTagInfo getVideoTagInfo() {
        VideoTagInfo videoTagInfo;
        if (this.h == null) {
            JSONObject json = getJson();
            if (json == null) {
                videoTagInfo = null;
            } else {
                videoTagInfo = new VideoTagInfo(json.optString("item_info_video_tag_v2_level_1"), json.optString("item_info_video_tag_v2_level_2"));
            }
            this.h = videoTagInfo;
        }
        return this.h;
    }

    public boolean isNakedEye3D() {
        if (this.j == null) {
            JSONObject json = getJson();
            boolean z = false;
            if (json != null && 1 == json.optInt("is_naked_eye_3d", 0)) {
                z = true;
            }
            this.j = Boolean.valueOf(z);
        }
        return this.j.booleanValue();
    }

    public static BrightInfo LIZIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new BrightInfo(jSONObject.optDouble("brightness_mean"), jSONObject.optDouble("bright_ratio_mean"), jSONObject.optDouble("diff_overexposure_ratio"), jSONObject.optDouble("overexposure_ratio_mean"), jSONObject.optDouble("std_brightness"));
    }

    public static GearVQMInfo LIZJ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("gear_vqm");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString);
            return new GearVQMInfo(jSONObject2.optInt("1080p_720p"), jSONObject2.optInt("720p_540p"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.mo.MetaInfo", "optGearVQMInfo", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static JSONObject LIZLLL(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("net_info", "");
            if (!TextUtils.isEmpty(strOptString)) {
                return new JSONObject(strOptString);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.mo.MetaInfo", "optNetInfo", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static PlayTimeInfo LJ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("play_time_prob_dist");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(strOptString);
            if (jSONArray.length() >= 3) {
                return new PlayTimeInfo(JSONArrayProtectorUtils.getString(jSONArray, 0), JSONArrayProtectorUtils.getString(jSONArray, 1), JSONArrayProtectorUtils.getString(jSONArray, 2));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.mo.MetaInfo", "optPlayTimeInfo", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return null;
    }

    public static double LJII(JSONObject jSONObject) {
        double d = -1.0d;
        if (jSONObject == null) {
            return -1.0d;
        }
        String strOptString = jSONObject.optString("vqs_origin", "");
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                d = Double.parseDouble(strOptString);
                return d;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.mo.MetaInfo", "optVqsOrigin", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return d;
    }

    public static BarrageMaskInfo LIZ(JSONObject jSONObject) {
        BarrageMaskInfo barrageMaskInfo;
        String strOptString = jSONObject.optString("barrage_mask_info");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString);
            String strOptString2 = jSONObject2.optString("FileId");
            String strOptString3 = jSONObject2.optString("FileHash");
            String strOptString4 = jSONObject2.optString("BarrageMaskUrl");
            int iOptInt = jSONObject2.optInt("FileSize");
            int iOptInt2 = jSONObject2.optInt("Bitrate");
            barrageMaskInfo = new BarrageMaskInfo(strOptString2, strOptString4, jSONObject2.optInt("HeadLen"));
            barrageMaskInfo.setBitrate(iOptInt2);
            barrageMaskInfo.setFileHash(strOptString3);
            barrageMaskInfo.setFileSize(iOptInt);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.mo.MetaInfo", "optBarrageMaskInfo", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!barrageMaskInfo.isValid()) {
            return null;
        }
        return barrageMaskInfo;
    }

    public static VidToken LJFF(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("token_auth", "{}"));
            String strOptString = jSONObject2.optString("vid");
            String strOptString2 = jSONObject2.optString("token");
            int iOptInt = jSONObject2.optInt("version", 2);
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("hosts");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i));
                }
            }
            VidToken vidToken = new VidToken(strOptString, strOptString2, arrayList, iOptInt);
            if (vidToken.isValid()) {
                return vidToken;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.mo.MetaInfo", "optTokenAuth", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static WatchTimeInfo LJIIIIZZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("estimate_posterior_watch_time");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString);
            return new WatchTimeInfo(jSONObject2.optString("param_a"), jSONObject2.optString("param_b"), jSONObject2.optString("param_c"), jSONObject2.optString("param_d"), jSONObject2.optInt("threshold"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.mo.MetaInfo", "optWatchTimeInfo", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static MetaInfo from(String str) {
        if (!PlayerSettingCenter.isEnableMetaAndExtraCache().booleanValue()) {
            if (TextUtils.isEmpty(str)) {
                return new MetaInfo();
            }
            return new MetaInfo(str);
        }
        if (TextUtils.isEmpty(str)) {
            return EMPTY;
        }
        Map<String, MetaInfo> map = store;
        MetaInfo metaInfo = map.get(str);
        if (metaInfo == null) {
            if (TextUtils.isEmpty(str)) {
                metaInfo = new MetaInfo();
            } else {
                metaInfo = new MetaInfo(str);
            }
            map.put(str, metaInfo);
        }
        return metaInfo;
    }

    public MetaInfo(String str) {
        JSONObject jSONObject;
        this.metaStr = str;
        if (!PlayerSettingCenter.isEnableMetaOnDemand().booleanValue()) {
            try {
                jSONObject = new JSONObject(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.mo.MetaInfo", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            this.l = jSONObject;
            if (TextUtils.isEmpty(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))) {
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.k = null;
                this.h = null;
                return;
            }
            this.a = LJFF(jSONObject);
            this.b = LIZ(jSONObject);
            this.c = LJ(jSONObject);
            this.d = LIZJ(jSONObject);
            this.e = LJIIIIZZ(jSONObject);
            this.f = LJI(jSONObject);
            this.g = LIZIZ(jSONObject);
            this.i = Double.valueOf(LJII(jSONObject));
            this.k = jSONObject.optString("strategy_tokens", "");
            this.j = Boolean.valueOf(1 == jSONObject.optInt("is_naked_eye_3d", 0));
            this.h = new VideoTagInfo(jSONObject.optString("item_info_video_tag_v2_level_1"), jSONObject.optString("item_info_video_tag_v2_level_2"));
            this.f14079m = LIZLLL(jSONObject);
        }
    }

    public static VolumeInfo LJI(JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        float f;
        int i;
        String strOptString4;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (!PlayerSettingCenter.isEnableVolumeBalanceInitOpt().booleanValue() && TextUtils.isEmpty(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)))) {
            return null;
        }
        try {
            String strOptString5 = jSONObject.optString("volume_info", "");
            VolumeInfo volumeInfo = new VolumeInfo();
            if (TextUtils.isEmpty(strOptString5)) {
                strOptString = "";
                strOptString2 = "";
                strOptString3 = "";
            } else {
                JSONObject jSONObject2 = new JSONObject(strOptString5);
                strOptString3 = jSONObject2.optString("Loudness");
                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("Metrics");
                if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("Loudness")) == null) {
                    strOptString4 = "";
                } else {
                    strOptString4 = jSONObjectOptJSONObject.optString("Integrated");
                }
                if (PlayerSettingCenter.getAudioLoudnessFix() && !TextUtils.isEmpty(strOptString4)) {
                    jSONObject2.put("Loudness", Float.parseFloat(strOptString4));
                    volumeInfo.setVolumeInfoJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    strOptString3 = strOptString4;
                } else {
                    volumeInfo.setVolumeInfoJson(strOptString5);
                }
                strOptString = jSONObject2.optString("Peak");
                strOptString2 = jSONObject2.optString("Version");
                float f2 = Float.parseFloat(jSONObject2.optString("LoudnessRange", "0"));
                float f3 = Float.parseFloat(jSONObject2.optString("LoudnessRangeStart", "0"));
                float f4 = Float.parseFloat(jSONObject2.optString("LoudnessRangeEnd", "0"));
                float f5 = Float.parseFloat(jSONObject2.optString("MaximumMomentaryLoudness", "0"));
                float f6 = Float.parseFloat(jSONObject2.optString("MaximumShortTermLoudness", "0"));
                volumeInfo.setLoudnessRange(f2);
                volumeInfo.setLoudnessRangeStart(f3);
                volumeInfo.setLoudnessRangeEnd(f4);
                volumeInfo.setMaximumShortTermLoudness(f6);
                volumeInfo.setMaximumMomentaryLoudness(f5);
            }
            if (TextUtils.isEmpty(strOptString3)) {
                strOptString3 = jSONObject.optString("loudness", "");
            }
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = jSONObject.optString("peak", "");
            }
            float f7 = Float.MIN_VALUE;
            if (!TextUtils.isEmpty(strOptString3)) {
                f = Float.parseFloat(strOptString3);
            } else {
                f = Float.MIN_VALUE;
            }
            if (!TextUtils.isEmpty(strOptString)) {
                f7 = Float.parseFloat(strOptString);
            }
            if (!TextUtils.isEmpty(strOptString2)) {
                i = Integer.parseInt(strOptString2);
            } else {
                i = 0;
            }
            volumeInfo.setLoudness(f);
            volumeInfo.setPeak(f7);
            volumeInfo.setVersion(i);
            return volumeInfo;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.mo.MetaInfo", "optvoi", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
