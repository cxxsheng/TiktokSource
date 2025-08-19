package com.ss.android.ugc.playerkit.simapicommon.model;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SimDashVideoInfo implements Serializable {
    public List<SimAudioBitrate> audioBitrates;
    public double duration;
    public String format;
    public Boolean hasDashBitrate;
    public String meta;
    public List<SimBitRate> videoBitrates;
    public String videoId;
    public String videoModelStr;

    public List<SimAudioBitrate> getAudioBitrates() {
        return this.audioBitrates;
    }

    public double getDuration() {
        return this.duration;
    }

    public String getFormat() {
        return this.format;
    }

    public String getMeta() {
        return this.meta;
    }

    public List<SimBitRate> getVideoBitrates() {
        return this.videoBitrates;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public String getVideoModelStrDirectly() {
        return this.videoModelStr;
    }

    public static SimDashVideoInfo invalidInfo() {
        return new SimDashVideoInfo();
    }

    public SimDashVideoInfo() {
        this.videoModelStr = "";
        this.videoId = "";
        this.videoBitrates = new ArrayList();
        this.audioBitrates = new ArrayList();
        this.meta = "";
        this.format = "";
    }

    public boolean isValid() {
        if (TextUtils.isEmpty(this.videoModelStr) && !hasDashBitrate()) {
            return false;
        }
        return true;
    }

    public void calculateHasDashBitrate() {
        if (PlayerSettingCenter.INSTANCE.getEnablePlayerkitDashBitrateFormat()) {
            return;
        }
        if (!TextUtils.isEmpty(this.meta)) {
            try {
                if (TextUtils.equals(new JSONObject(this.meta).optString("format"), "dash")) {
                    this.hasDashBitrate = Boolean.TRUE;
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.sim5.mo.sim59", "cal2hadasbit1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        this.hasDashBitrate = Boolean.FALSE;
    }

    public boolean hasDashBitrate() {
        Boolean bool;
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (playerSettingCenter.getEnablePlayerkitDashBitrateFormat()) {
            return TextUtils.equals("dash", this.format);
        }
        if (playerSettingCenter.getEnableDashBitrateResultCache() && (bool = this.hasDashBitrate) != null) {
            return bool.booleanValue();
        }
        calculateHasDashBitrate();
        return this.hasDashBitrate.booleanValue();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimDashVideoInfo{videoModelStr='");
        sb.append(this.videoModelStr);
        sb.append('\'');
        sb.append(", videoId='");
        sb.append(this.videoId);
        sb.append('\'');
        sb.append(", videoBitrates=");
        sb.append(this.videoBitrates);
        sb.append(", audioBitrates=");
        sb.append(this.audioBitrates);
        sb.append(", meta='");
        sb.append(this.meta);
        sb.append('\'');
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", format='");
        sb.append(this.format);
        sb.append('\'');
        sb.append(", hasDashBitrate=");
        sb.append(this.hasDashBitrate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0263 A[Catch: all -> 0x032f, TryCatch #7 {all -> 0x032f, blocks: (B:111:0x024a, B:113:0x0256, B:114:0x025a, B:115:0x025d, B:117:0x0263, B:118:0x0265, B:120:0x0271, B:121:0x0277, B:123:0x0280, B:124:0x0286, B:126:0x028f, B:127:0x0291, B:129:0x029a, B:130:0x029c, B:132:0x02a7, B:133:0x02a9, B:135:0x02b2, B:137:0x02b6, B:138:0x02b8, B:140:0x02c3, B:142:0x02c7, B:143:0x02c9, B:145:0x02d4, B:147:0x02d8, B:148:0x02da, B:150:0x02e5, B:151:0x02e7, B:164:0x030b, B:166:0x0321, B:168:0x0329), top: B:194:0x024a }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0271 A[Catch: all -> 0x032f, TryCatch #7 {all -> 0x032f, blocks: (B:111:0x024a, B:113:0x0256, B:114:0x025a, B:115:0x025d, B:117:0x0263, B:118:0x0265, B:120:0x0271, B:121:0x0277, B:123:0x0280, B:124:0x0286, B:126:0x028f, B:127:0x0291, B:129:0x029a, B:130:0x029c, B:132:0x02a7, B:133:0x02a9, B:135:0x02b2, B:137:0x02b6, B:138:0x02b8, B:140:0x02c3, B:142:0x02c7, B:143:0x02c9, B:145:0x02d4, B:147:0x02d8, B:148:0x02da, B:150:0x02e5, B:151:0x02e7, B:164:0x030b, B:166:0x0321, B:168:0x0329), top: B:194:0x024a }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0280 A[Catch: all -> 0x032f, TryCatch #7 {all -> 0x032f, blocks: (B:111:0x024a, B:113:0x0256, B:114:0x025a, B:115:0x025d, B:117:0x0263, B:118:0x0265, B:120:0x0271, B:121:0x0277, B:123:0x0280, B:124:0x0286, B:126:0x028f, B:127:0x0291, B:129:0x029a, B:130:0x029c, B:132:0x02a7, B:133:0x02a9, B:135:0x02b2, B:137:0x02b6, B:138:0x02b8, B:140:0x02c3, B:142:0x02c7, B:143:0x02c9, B:145:0x02d4, B:147:0x02d8, B:148:0x02da, B:150:0x02e5, B:151:0x02e7, B:164:0x030b, B:166:0x0321, B:168:0x0329), top: B:194:0x024a }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x028f A[Catch: all -> 0x032f, TryCatch #7 {all -> 0x032f, blocks: (B:111:0x024a, B:113:0x0256, B:114:0x025a, B:115:0x025d, B:117:0x0263, B:118:0x0265, B:120:0x0271, B:121:0x0277, B:123:0x0280, B:124:0x0286, B:126:0x028f, B:127:0x0291, B:129:0x029a, B:130:0x029c, B:132:0x02a7, B:133:0x02a9, B:135:0x02b2, B:137:0x02b6, B:138:0x02b8, B:140:0x02c3, B:142:0x02c7, B:143:0x02c9, B:145:0x02d4, B:147:0x02d8, B:148:0x02da, B:150:0x02e5, B:151:0x02e7, B:164:0x030b, B:166:0x0321, B:168:0x0329), top: B:194:0x024a }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x029a A[Catch: all -> 0x032f, TryCatch #7 {all -> 0x032f, blocks: (B:111:0x024a, B:113:0x0256, B:114:0x025a, B:115:0x025d, B:117:0x0263, B:118:0x0265, B:120:0x0271, B:121:0x0277, B:123:0x0280, B:124:0x0286, B:126:0x028f, B:127:0x0291, B:129:0x029a, B:130:0x029c, B:132:0x02a7, B:133:0x02a9, B:135:0x02b2, B:137:0x02b6, B:138:0x02b8, B:140:0x02c3, B:142:0x02c7, B:143:0x02c9, B:145:0x02d4, B:147:0x02d8, B:148:0x02da, B:150:0x02e5, B:151:0x02e7, B:164:0x030b, B:166:0x0321, B:168:0x0329), top: B:194:0x024a }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02a7 A[Catch: all -> 0x032f, TryCatch #7 {all -> 0x032f, blocks: (B:111:0x024a, B:113:0x0256, B:114:0x025a, B:115:0x025d, B:117:0x0263, B:118:0x0265, B:120:0x0271, B:121:0x0277, B:123:0x0280, B:124:0x0286, B:126:0x028f, B:127:0x0291, B:129:0x029a, B:130:0x029c, B:132:0x02a7, B:133:0x02a9, B:135:0x02b2, B:137:0x02b6, B:138:0x02b8, B:140:0x02c3, B:142:0x02c7, B:143:0x02c9, B:145:0x02d4, B:147:0x02d8, B:148:0x02da, B:150:0x02e5, B:151:0x02e7, B:164:0x030b, B:166:0x0321, B:168:0x0329), top: B:194:0x024a }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02e5 A[Catch: all -> 0x032f, TryCatch #7 {all -> 0x032f, blocks: (B:111:0x024a, B:113:0x0256, B:114:0x025a, B:115:0x025d, B:117:0x0263, B:118:0x0265, B:120:0x0271, B:121:0x0277, B:123:0x0280, B:124:0x0286, B:126:0x028f, B:127:0x0291, B:129:0x029a, B:130:0x029c, B:132:0x02a7, B:133:0x02a9, B:135:0x02b2, B:137:0x02b6, B:138:0x02b8, B:140:0x02c3, B:142:0x02c7, B:143:0x02c9, B:145:0x02d4, B:147:0x02d8, B:148:0x02da, B:150:0x02e5, B:151:0x02e7, B:164:0x030b, B:166:0x0321, B:168:0x0329), top: B:194:0x024a }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x024a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getVideoModelStr() {
        /*
            Method dump skipped, instructions count: 839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoInfo.getVideoModelStr():java.lang.String");
    }

    public void setMeta(String str) {
        this.meta = str;
        calculateHasDashBitrate();
    }

    public static SimDashVideoInfo fromStr(String str) {
        if (str == null) {
            return null;
        }
        SimDashVideoInfo simDashVideoInfo = new SimDashVideoInfo();
        simDashVideoInfo.videoModelStr = str;
        return simDashVideoInfo;
    }

    public static SimDashVideoInfo fromVideoUrlModel(SimVideoUrlModel simVideoUrlModel) {
        if (simVideoUrlModel == null) {
            return null;
        }
        SimDashVideoInfo simDashVideoInfo = new SimDashVideoInfo();
        simDashVideoInfo.videoModelStr = simVideoUrlModel.getDashVideoModelStrDirectly();
        simDashVideoInfo.videoId = simVideoUrlModel.getOriginUri();
        simDashVideoInfo.videoBitrates = simVideoUrlModel.getRawBitRate();
        simDashVideoInfo.audioBitrates = simVideoUrlModel.getAudioBitrate();
        simDashVideoInfo.meta = simVideoUrlModel.getMeta();
        simDashVideoInfo.duration = simVideoUrlModel.getDuration();
        simDashVideoInfo.format = simVideoUrlModel.getBitrateFormat();
        return simDashVideoInfo;
    }

    public static SimDashVideoInfo from(String str, SimDashVideoInfo simDashVideoInfo) {
        if (str == null) {
            if (simDashVideoInfo == null) {
                return null;
            }
            return simDashVideoInfo;
        }
        if (simDashVideoInfo == null) {
            return fromStr(str);
        }
        simDashVideoInfo.videoModelStr = str;
        return simDashVideoInfo;
    }

    public static SimDashVideoInfo fromVideo(String str, SimVideo simVideo) {
        if (simVideo == null) {
            return null;
        }
        SimDashVideoInfo simDashVideoInfo = new SimDashVideoInfo();
        simDashVideoInfo.videoId = str;
        simDashVideoInfo.videoModelStr = simVideo.dVideoModel;
        simDashVideoInfo.videoBitrates = simVideo.bitRate;
        simDashVideoInfo.audioBitrates = simVideo.audioBitrate;
        simDashVideoInfo.meta = simVideo.meta;
        simDashVideoInfo.duration = simVideo.videoLength;
        simDashVideoInfo.format = simVideo.getBitrateFormat();
        return simDashVideoInfo;
    }

    public SimDashVideoInfo(String str, String str2, List<SimBitRate> list, List<SimAudioBitrate> list2, String str3, double d, String str4) {
        this.videoModelStr = "";
        this.videoId = "";
        this.videoBitrates = new ArrayList();
        new ArrayList();
        this.videoModelStr = str;
        this.videoId = str2;
        this.videoBitrates = list;
        this.audioBitrates = list2;
        this.meta = str3;
        this.duration = d;
        this.format = str4;
    }
}
