package com.ss.android.ugc.playerkit.simapicommon.model;

import X.C13NO;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes36.dex */
public class SimBitRate implements Serializable, C13NO {
    public static final long serialVersionUID = 1609388073496567510L;

    @SerializedName("bit_rate")
    public int bitRate;
    public String bitrateFormat;
    public int codecType;
    public long fps;

    @SerializedName("gear_name")
    public String gearName;

    @SerializedName("HDR_bit")
    public String hdrBit;

    @SerializedName("HDR_type")
    public String hdrType;
    public Object origin;

    @SerializedName("play_addr")
    public SimUrlModel playAddr;

    @SerializedName("play_addr_bytevc1")
    public SimUrlModel playAddrBytevc1;
    public float qualityScore;
    public float qualityScoreSr1d5;
    public float qualityScoreSr2;

    @SerializedName("quality_type")
    public int qualityType;
    public SimVideoExtra simVideoExtra;

    @SerializedName("video_extra")
    public String videoExtra;
    public SimQualityEnhancement videoQualityEnhancement;

    @Override // X.C13NO
    public int getBitRate() {
        return this.bitRate;
    }

    public String getBitrateFormat() {
        return this.bitrateFormat;
    }

    public int getCodecType() {
        return this.codecType;
    }

    @Override // X.C13NO
    public long getFps() {
        return this.fps;
    }

    @Override // X.C13NO
    public String getGearName() {
        return this.gearName;
    }

    public SimUrlModel getPlayAddr() {
        return this.playAddr;
    }

    public float getQualityScore() {
        return this.qualityScore;
    }

    public float getQualityScoreSr1d5() {
        return this.qualityScoreSr1d5;
    }

    public float getQualityScoreSr2() {
        return this.qualityScoreSr2;
    }

    @Override // X.C13NO
    public int getQualityType() {
        return this.qualityType;
    }

    public String getVideoExtra() {
        return this.videoExtra;
    }

    public SimQualityEnhancement getVideoQualityEnhancement() {
        return this.videoQualityEnhancement;
    }

    @Override // X.C13NO
    public int isBytevc1() {
        return this.codecType;
    }

    public int getIsBytevc1() {
        return isBytevc1();
    }

    public SimVideoExtra getSimVideoExtra() {
        if (this.simVideoExtra == null) {
            this.simVideoExtra = SimVideoExtra.from(this.videoExtra);
        }
        return this.simVideoExtra;
    }

    @Override // X.C13NO
    public long getSize() {
        SimUrlModel simUrlModel = this.playAddr;
        if (simUrlModel != null) {
            return simUrlModel.getSize();
        }
        return 0L;
    }

    @Override // X.C13NO
    public int getVideoHeight() {
        SimUrlModel simUrlModel = this.playAddr;
        if (simUrlModel == null) {
            return -1;
        }
        return simUrlModel.getHeight();
    }

    @Override // X.C13NO
    public int getVideoWidth() {
        SimUrlModel simUrlModel = this.playAddr;
        if (simUrlModel == null) {
            return -1;
        }
        return simUrlModel.getWidth();
    }

    @Override // X.C13NO
    public String getChecksum() {
        SimUrlModel simUrlModel = this.playAddr;
        if (simUrlModel != null && !TextUtils.isEmpty(simUrlModel.getFileCheckSum())) {
            return this.playAddr.getFileCheckSum();
        }
        return null;
    }

    public String getFileHash() {
        if (getPlayAddr() != null) {
            return getPlayAddr().getFileHash();
        }
        return null;
    }

    @Override // X.C13NO
    public int getHdrBit() {
        int i = 0;
        try {
            if (!TextUtils.isEmpty(this.hdrBit)) {
                i = Integer.parseInt(this.hdrBit);
                return i;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.sim5.mo.sim35", "ghdrbit2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return i;
    }

    @Override // X.C13NO
    public int getHdrType() {
        int i = 0;
        try {
            if (!TextUtils.isEmpty(this.hdrType)) {
                i = Integer.parseInt(this.hdrType);
                return i;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.sim5.mo.sim35", "ghdrty", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return i;
    }

    @Override // X.C13NO
    public String getUrlKey() {
        SimUrlModel simUrlModel = this.playAddr;
        if (simUrlModel != null && !TextUtils.isEmpty(simUrlModel.getUrlKey())) {
            return this.playAddr.getUrlKey();
        }
        return null;
    }

    @Override // X.C13NO
    public List<String> urlList() {
        if (getPlayAddr() != null) {
            return getPlayAddr().getUrlList();
        }
        return Collections.emptyList();
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.bitRate * 31;
        String str = this.gearName;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (((i + iHashCode) * 31) + this.qualityType) * 31;
        SimUrlModel simUrlModel = this.playAddr;
        if (simUrlModel != null) {
            iHashCode2 = simUrlModel.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i3 = (((i2 + iHashCode2) * 31) + this.codecType) * 31;
        SimUrlModel simUrlModel2 = this.playAddrBytevc1;
        if (simUrlModel2 != null) {
            iHashCode3 = simUrlModel2.hashCode();
        }
        return i3 + iHashCode3;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{bitRate=");
        sb.append(this.bitRate);
        sb.append(", gearName='");
        sb.append(this.gearName);
        sb.append('\'');
        sb.append(", qualityType=");
        sb.append(this.qualityType);
        sb.append(", codecType=");
        sb.append(this.codecType);
        sb.append(", hdrType='");
        sb.append(this.hdrType);
        sb.append('\'');
        sb.append(", bitrateFormat='");
        sb.append(this.bitrateFormat);
        sb.append('\'');
        sb.append(", playAddr=");
        sb.append(this.playAddr);
        sb.append(", videoQualityEnhancement=");
        sb.append(this.videoQualityEnhancement);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBitRate(int i) {
        this.bitRate = i;
    }

    public void setBitrateFormat(String str) {
        this.bitrateFormat = str;
    }

    public void setBytevc1(int i) {
        setCodecType(i);
    }

    public void setCodecType(int i) {
        this.codecType = i;
    }

    public void setFps(long j) {
        this.fps = j;
    }

    public void setGearName(String str) {
        this.gearName = str;
    }

    public void setPlayAddr(SimUrlModel simUrlModel) {
        this.playAddr = simUrlModel;
    }

    public void setQualityScore(float f) {
        this.qualityScore = f;
    }

    public void setQualityScoreSr1d5(float f) {
        this.qualityScoreSr1d5 = f;
    }

    public void setQualityScoreSr2(float f) {
        this.qualityScoreSr2 = f;
    }

    public void setQualityType(int i) {
        this.qualityType = i;
    }

    public void setVideoExtra(String str) {
        this.videoExtra = str;
    }

    public void setVideoQualityEnhancement(SimQualityEnhancement simQualityEnhancement) {
        this.videoQualityEnhancement = simQualityEnhancement;
    }

    public void setHdrBit(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("");
        this.hdrBit = StringBuilderCache.release(sb);
    }

    public void setHdrType(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("");
        this.hdrType = StringBuilderCache.release(sb);
    }

    public static List<SimBitRate> shallowCopyList(List<SimBitRate> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<SimBitRate> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(shallowCopy(it.next()));
        }
        return arrayList;
    }

    public static SimBitRate shallowCopy(SimBitRate simBitRate) {
        if (simBitRate == null) {
            return null;
        }
        SimBitRate simBitRate2 = new SimBitRate();
        simBitRate2.origin = simBitRate.origin;
        simBitRate2.bitRate = simBitRate.bitRate;
        simBitRate2.gearName = simBitRate.gearName;
        simBitRate2.qualityType = simBitRate.qualityType;
        simBitRate2.playAddr = simBitRate.playAddr;
        simBitRate2.videoExtra = simBitRate.videoExtra;
        simBitRate2.codecType = simBitRate.codecType;
        simBitRate2.fps = simBitRate.fps;
        simBitRate2.hdrType = simBitRate.hdrType;
        simBitRate2.hdrBit = simBitRate.hdrBit;
        simBitRate2.qualityScore = simBitRate.qualityScore;
        simBitRate2.qualityScoreSr1d5 = simBitRate.qualityScoreSr1d5;
        simBitRate2.qualityScoreSr2 = simBitRate.qualityScoreSr2;
        simBitRate2.bitrateFormat = simBitRate.bitrateFormat;
        simBitRate2.simVideoExtra = simBitRate.simVideoExtra;
        simBitRate2.playAddrBytevc1 = simBitRate.playAddrBytevc1;
        return simBitRate2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SimBitRate simBitRate = (SimBitRate) obj;
        if (this.bitRate != simBitRate.bitRate || this.qualityType != simBitRate.qualityType || this.codecType != simBitRate.codecType) {
            return false;
        }
        String str = this.gearName;
        if (str != null) {
            if (!str.equals(simBitRate.gearName)) {
                return false;
            }
        } else if (simBitRate.gearName != null) {
            return false;
        }
        SimUrlModel simUrlModel = this.playAddr;
        if (simUrlModel != null) {
            if (!simUrlModel.equals(simBitRate.playAddr)) {
                return false;
            }
        } else if (simBitRate.playAddr != null) {
            return false;
        }
        SimUrlModel simUrlModel2 = this.playAddrBytevc1;
        SimUrlModel simUrlModel3 = simBitRate.playAddrBytevc1;
        if (simUrlModel2 != null) {
            return simUrlModel2.equals(simUrlModel3);
        }
        if (simUrlModel3 == null) {
            return true;
        }
        return false;
    }
}
