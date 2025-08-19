package com.ss.android.ugc.playerkit.simapicommon.model;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.AudioEnhanceMetricsInfo;
import com.ss.android.ugc.playerkit.model.LoudNormInfo;
import com.ss.android.ugc.playerkit.model.meta.VolumeInfo;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SimVideoExtra implements Serializable {
    public static SimVideoExtra EMPTY = new SimVideoExtra();
    public static Map<String, SimVideoExtra> store = new LimitSizeLinkedHashMap(100);
    public final transient JSONObject a;
    public int additionalFlag;
    public Map<String, String> applogMap;
    public AudioEnhanceMetricsInfo audioEnhanceMetricsInfo;
    public String audioFileId;
    public transient VolumeInfo b;
    public String format;
    public final SimVideoFrameOffset[] frameOffsets;
    public UFQInfo mUFQInfo;
    public int manualOnly;
    public SimMvmaf mvmaf;
    public int realBitrate;
    public int srSharpenStrength;
    public VDecodeComplexity vDecodeComplexity;
    public VDecodeInfo vDecodeInfo;
    public final VGearInfo vGearInfo;
    public String videoFileId;
    public final SimVideoStyle videoStyle;

    public int getAdditionalFlag() {
        return this.additionalFlag;
    }

    public Map<String, String> getApplogMap() {
        return this.applogMap;
    }

    public String getAudioFileId() {
        return this.audioFileId;
    }

    public String getFormat() {
        return this.format;
    }

    public SimVideoFrameOffset[] getFrameOffsets() {
        return this.frameOffsets;
    }

    public JSONObject getJson() {
        return this.a;
    }

    public int getManualOnly() {
        return this.manualOnly;
    }

    public SimMvmaf getMvmaf() {
        return this.mvmaf;
    }

    public int getRealBitrate() {
        return this.realBitrate;
    }

    public int getSrSharpenStrength() {
        return this.srSharpenStrength;
    }

    public UFQInfo getUFQInfo() {
        return this.mUFQInfo;
    }

    public VDecodeComplexity getVDecodeComplexity() {
        return this.vDecodeComplexity;
    }

    public VGearInfo getVGearInfo() {
        return this.vGearInfo;
    }

    public String getVideoFileId() {
        return this.videoFileId;
    }

    public SimVideoStyle getVideoStyle() {
        return this.videoStyle;
    }

    public VDecodeInfo getvDecodeInfo() {
        return this.vDecodeInfo;
    }

    public boolean isVR() {
        if (this.videoStyle != null) {
            return true;
        }
        return false;
    }

    public SimVideoExtra() {
        this.srSharpenStrength = -1;
        this.applogMap = new HashMap();
        this.videoStyle = null;
        this.frameOffsets = null;
        this.a = null;
        this.vGearInfo = new VGearInfo();
        this.mUFQInfo = new UFQInfo();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.ugc.playerkit.model.AudioEnhanceMetricsInfo getAudioEnhanceMetricsInfo() {
        /*
            r5 = this;
            com.ss.android.ugc.playerkit.model.AudioEnhanceMetricsInfo r0 = r5.audioEnhanceMetricsInfo
            if (r0 != 0) goto L4b
            org.json.JSONObject r2 = r5.getJson()
            if (r2 == 0) goto L48
            int r0 = r2.length()
            if (r0 <= 0) goto L48
            com.ss.android.ugc.playerkit.model.AudioEnhanceMetricsInfo r3 = new com.ss.android.ugc.playerkit.model.AudioEnhanceMetricsInfo     // Catch: java.lang.Throwable -> L3c
            r3.<init>()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = "audio_enhance_metrics"
            java.lang.String r0 = ""
            java.lang.String r1 = r2.optString(r1, r0)     // Catch: java.lang.Throwable -> L3c
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L3c
            if (r0 != 0) goto L48
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L3c
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = "effect_type"
            r0 = 0
            int r0 = r2.optInt(r1, r0)     // Catch: java.lang.Throwable -> L3c
            r3.setEffectType(r0)     // Catch: java.lang.Throwable -> L3c
            com.ss.android.ugc.playerkit.model.LoudNormInfo r0 = LIZIZ(r2)     // Catch: java.lang.Throwable -> L3c
            if (r0 == 0) goto L49
            r3.setLoudNormInfo(r0)     // Catch: java.lang.Throwable -> L3c
            goto L49
        L3c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.pla3.sim5.mo.sim7"
            java.lang.String r0 = "optauenhmet2i"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L48:
            r3 = 0
        L49:
            r5.audioEnhanceMetricsInfo = r3
        L4b:
            com.ss.android.ugc.playerkit.model.AudioEnhanceMetricsInfo r0 = r5.audioEnhanceMetricsInfo
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra.getAudioEnhanceMetricsInfo():com.ss.android.ugc.playerkit.model.AudioEnhanceMetricsInfo");
    }

    public VolumeInfo getVolumeInfo() {
        float f;
        int i;
        JSONObject jSONObjectOptJSONObject;
        if (this.b == null) {
            JSONObject json = getJson();
            String strOptString = "";
            VolumeInfo volumeInfo = null;
            if (json != null && json.length() > 0) {
                try {
                    String strOptString2 = json.optString("volume_info", "");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        VolumeInfo volumeInfo2 = new VolumeInfo();
                        JSONObject jSONObject = new JSONObject(strOptString2);
                        String strOptString3 = jSONObject.optString("Loudness");
                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("Metrics");
                        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("Loudness")) != null) {
                            strOptString = jSONObjectOptJSONObject.optString("Integrated");
                        }
                        if (PlayerSettingCenter.getAudioLoudnessFix() && !TextUtils.isEmpty(strOptString)) {
                            jSONObject.put("Loudness", Float.parseFloat(strOptString));
                            volumeInfo2.setVolumeInfoJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            strOptString3 = strOptString;
                        } else {
                            volumeInfo2.setVolumeInfoJson(strOptString2);
                        }
                        String strOptString4 = jSONObject.optString("Peak");
                        String strOptString5 = jSONObject.optString("Version");
                        float f2 = Float.parseFloat(jSONObject.optString("LoudnessRange", "0"));
                        float f3 = Float.parseFloat(jSONObject.optString("LoudnessRangeStart", "0"));
                        float f4 = Float.parseFloat(jSONObject.optString("LoudnessRangeEnd", "0"));
                        float f5 = Float.parseFloat(jSONObject.optString("MaximumMomentaryLoudness", "0"));
                        float f6 = Float.parseFloat(jSONObject.optString("MaximumShortTermLoudness", "0"));
                        volumeInfo2.setLoudnessRange(f2);
                        volumeInfo2.setLoudnessRangeStart(f3);
                        volumeInfo2.setLoudnessRangeEnd(f4);
                        volumeInfo2.setMaximumShortTermLoudness(f6);
                        volumeInfo2.setMaximumMomentaryLoudness(f5);
                        float f7 = Float.MIN_VALUE;
                        if (!TextUtils.isEmpty(strOptString3)) {
                            f = Float.parseFloat(strOptString3);
                        } else {
                            f = Float.MIN_VALUE;
                        }
                        if (!TextUtils.isEmpty(strOptString4)) {
                            f7 = Float.parseFloat(strOptString4);
                        }
                        if (!TextUtils.isEmpty(strOptString5)) {
                            i = Integer.parseInt(strOptString5);
                        } else {
                            i = 0;
                        }
                        volumeInfo2.setLoudness(f);
                        volumeInfo2.setPeak(f7);
                        volumeInfo2.setVersion(i);
                        volumeInfo = volumeInfo2;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.sim5.mo.sim7", "optvoi", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            this.b = volumeInfo;
        }
        return this.b;
    }

    public static SimVideoExtra LIZ(String str) {
        try {
            return new SimVideoExtra(new JSONObject(str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.sim5.mo.sim7", "dof", "java/lang/Throwable", ProfileManager.VERSION);
            return new SimVideoExtra();
        }
    }

    public static SimVideoExtra from(String str) {
        if (!PlayerSettingCenter.isEnableMetaAndExtraCache().booleanValue()) {
            return LIZ(str);
        }
        if (TextUtils.isEmpty(str)) {
            return EMPTY;
        }
        SimVideoExtra simVideoExtra = store.get(str);
        if (simVideoExtra == null) {
            SimVideoExtra simVideoExtraLIZ = LIZ(str);
            store.put(str, simVideoExtraLIZ);
            return simVideoExtraLIZ;
        }
        return simVideoExtra;
    }

    public static LoudNormInfo LIZIZ(JSONObject jSONObject) {
        int i;
        if (jSONObject.length() > 0) {
            try {
                LoudNormInfo loudNormInfo = new LoudNormInfo();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("loud_norm");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("version", "");
                    float f = Float.parseFloat(jSONObjectOptJSONObject.optString("loudness_ori", "0"));
                    float f2 = Float.parseFloat(jSONObjectOptJSONObject.optString("loudness", "0"));
                    float f3 = Float.parseFloat(jSONObjectOptJSONObject.optString("loudness_hp", "0"));
                    String strOptString2 = jSONObjectOptJSONObject.optString("channel_num");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        i = Integer.parseInt(strOptString2);
                    } else {
                        i = 0;
                    }
                    loudNormInfo.setLoudnessOri(f);
                    loudNormInfo.setLoudness(f2);
                    loudNormInfo.setLoudnessHp(f3);
                    loudNormInfo.setChannelNum(i);
                    loudNormInfo.setVersion(strOptString);
                    return loudNormInfo;
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.sim5.mo.sim7", "optlou1nor2i", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public SimVideoExtra(JSONObject jSONObject) {
        this.srSharpenStrength = -1;
        this.applogMap = new HashMap();
        this.a = jSONObject;
        this.videoStyle = SimVideoStyle.fromJSON(jSONObject.optJSONObject("VideoStyle"));
        this.realBitrate = jSONObject.optInt("real_bitrate");
        this.format = jSONObject.optString("format");
        this.videoFileId = jSONObject.optString("file_id");
        this.audioFileId = jSONObject.optString("audio_file_id");
        this.srSharpenStrength = jSONObject.optInt("sr_sharpness_strength", -1);
        this.additionalFlag = jSONObject.optInt("additional_tags", 0);
        this.manualOnly = jSONObject.optInt("manual_only", 0);
        SimVideoFrameOffset[] simVideoFrameOffsetArrFromJSON = SimVideoFrameOffset.fromJSON(jSONObject.optString("PktOffsetMap"));
        this.frameOffsets = simVideoFrameOffsetArrFromJSON;
        if (simVideoFrameOffsetArrFromJSON != null && simVideoFrameOffsetArrFromJSON.length > 0) {
            for (int i = 0; i < this.frameOffsets.length; i++) {
            }
        }
        this.vGearInfo = new VGearInfo(jSONObject);
        HashMap map = new HashMap();
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("applog_map");
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObjectOptJSONObject.optString(next, ""));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.sim5.mo.sim7", "optapp3ma", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.applogMap = map;
        this.mvmaf = SimMvmaf.fromJson(jSONObject.optString("mvmaf", ""));
        this.mUFQInfo = UFQInfo.fromJson(jSONObject.optString("ufq", ""));
        this.vDecodeComplexity = VDecodeComplexity.fromJson(jSONObject.optString("dec_complexity"));
        String strOptString = jSONObject.optString("dec_info");
        VDecodeInfo vDecodeInfo = new VDecodeInfo();
        this.vDecodeInfo = vDecodeInfo;
        vDecodeInfo.setRawData(strOptString);
    }
}
