package com.ss.android.ugc.playerkit.simapicommon.model;

import X.C13NO;
import X.C13RJ;
import Y.AComparatorS90S0000000_40;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SimVideoUrlModel extends SimUrlModel {
    public static final long serialVersionUID = 4566748102483196885L;
    public transient C13NO a;
    public String aid;
    public float aspectRatio;
    public List<SimAudioBitrate> audioBitrate;

    @SerializedName("bit_rate")
    public List<SimBitRate> bitRate;
    public String bitrateFormat;
    public long cdnUrlExpired;
    public int codecType;
    public boolean coldBoot;
    public int contentType;
    public SimDashVideoInfo dashVideoInfo;
    public String des;

    @SerializedName("duration")
    public double duration;
    public String fileKey;
    public String format;
    public SimAudioBitrate hitDashAudioBitrate;
    public SimBitRate hitDashVideoBitrate;
    public int infoId;
    public boolean isCopyRightLongVideo;
    public boolean isEncrypt;
    public String liveStreamData;
    public String mDashVideoId;
    public String mDashVideoModelString;
    public long mDubbedAudioPreloadSize;
    public String mFirstSubMediaId;
    public boolean mIsEnablePreloadDubbedAudio;
    public List<SimAudio> mSimAudios;
    public boolean mVr;
    public String meta;
    public long preloadMillSec;
    public String ratio;
    public String ratioUri;
    public int scCategory;
    public boolean silentPlay;
    public String sourceId;
    public long startTimestamp;
    public int mHVideoIndex = -1;
    public String subTag = "";
    public boolean useMdlAndVideoCache = true;
    public int isSupportManualResolution = -1;
    public long createTime = SystemClock.elapsedRealtime();

    public String getAid() {
        return this.aid;
    }

    public float getAspectRatio() {
        return this.aspectRatio;
    }

    public List<SimAudioBitrate> getAudioBitrate() {
        return this.audioBitrate;
    }

    public String getBitrateFormat() {
        return this.bitrateFormat;
    }

    public long getCdnUrlExpired() {
        return this.cdnUrlExpired;
    }

    public int getCodecType() {
        return this.codecType;
    }

    public int getContentType() {
        return this.contentType;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getDashVideoId() {
        return this.mDashVideoId;
    }

    public String getDashVideoModelStrDirectly() {
        return this.mDashVideoModelString;
    }

    public String getDes() {
        return this.des;
    }

    public long getDubbedAudioPreloadSize() {
        return this.mDubbedAudioPreloadSize;
    }

    public double getDuration() {
        return this.duration;
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel
    public String getFileCheckSum() {
        return this.fileCheckSum;
    }

    public String getFileKey() {
        return this.fileKey;
    }

    public String getFirstSubMediaId() {
        return this.mFirstSubMediaId;
    }

    public String getFormat() {
        return this.format;
    }

    public int getHVideoIndex() {
        return this.mHVideoIndex;
    }

    public C13NO getHitBitrate() {
        return this.a;
    }

    public SimAudioBitrate getHitDashAudioBitrate() {
        return this.hitDashAudioBitrate;
    }

    public SimBitRate getHitDashVideoBitrate() {
        return this.hitDashVideoBitrate;
    }

    public int getInfoId() {
        return this.infoId;
    }

    public String getLiveStreamData() {
        return this.liveStreamData;
    }

    public String getMeta() {
        return this.meta;
    }

    public String getOriginUri() {
        return this.uri;
    }

    public long getPreloadMillSec() {
        return this.preloadMillSec;
    }

    public String getRatio() {
        return this.ratio;
    }

    public int getScCategory() {
        return this.scCategory;
    }

    public List<SimAudio> getSimAudios() {
        return this.mSimAudios;
    }

    public String getSourceId() {
        return this.sourceId;
    }

    public long getStartTimestamp() {
        return this.startTimestamp;
    }

    public String getSubTag() {
        return this.subTag;
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel
    public String getaK() {
        return this.aK;
    }

    public boolean isColdBoot() {
        return this.coldBoot;
    }

    public boolean isCopyRightLongVideo() {
        return this.isCopyRightLongVideo;
    }

    public boolean isEncrypt() {
        return this.isEncrypt;
    }

    public boolean isIsEnablePreloadDubbedAudio() {
        return this.mIsEnablePreloadDubbedAudio;
    }

    public boolean isSilentPlay() {
        return this.silentPlay;
    }

    public boolean isUseMdlAndVideoCache() {
        return this.useMdlAndVideoCache;
    }

    public boolean isVr() {
        return this.mVr;
    }

    public boolean isBytevc1() {
        if (this.codecType == 1) {
            return true;
        }
        return false;
    }

    public SimDashVideoInfo getDashVideoInfo() {
        if (this.dashVideoInfo == null) {
            this.dashVideoInfo = SimDashVideoInfo.fromVideoUrlModel(this);
        }
        return this.dashVideoInfo;
    }

    public boolean hasDashBitrate() {
        return getDashVideoInfo().hasDashBitrate();
    }

    public List<SimBitRate> getBitRate() {
        if (hasDashBitrate()) {
            return Collections.emptyList();
        }
        if (this.bitRate == null) {
            return Collections.emptyList();
        }
        return new ArrayList(this.bitRate);
    }

    public List<SimBitRate> getDashBitRate() {
        if (hasDashBitrate()) {
            return new ArrayList(this.bitRate);
        }
        return Collections.emptyList();
    }

    public List<SimBitRate> getRawBitRate() {
        if (this.bitRate == null) {
            return Collections.emptyList();
        }
        return new ArrayList(this.bitRate);
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel
    public String getUri() {
        if (!TextUtils.isEmpty(getUrlKey())) {
            return getUrlKey();
        }
        return getRatioUri();
    }

    public boolean hasDashBitrateAndSelectAsMp4() {
        if (hasDashBitrate() && PlayerSettingCenter.enableDashNewBitrateSelectAsMp4((long) this.duration)) {
            return true;
        }
        return false;
    }

    public boolean hasValidDash() {
        if (getDashVideoInfo() != null && getDashVideoInfo().isValid()) {
            return true;
        }
        return false;
    }

    public String getRatioUri() {
        if (this.ratioUri == null) {
            String strLIZIZ = C13RJ.LIZIZ(this.codecType);
            String strRelease = "";
            if (this.codecType == 0) {
                strLIZIZ = "";
            }
            if (this.uri != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.uri);
                String str = this.ratio;
                if (str != null) {
                    strRelease = str;
                }
                sb.append(strRelease);
                sb.append(strLIZIZ);
                strRelease = StringBuilderCache.release(sb);
            }
            this.ratioUri = strRelease;
        }
        return this.ratioUri;
    }

    public boolean isHaveHdr() {
        List<SimBitRate> list = this.bitRate;
        if (list != null) {
            for (SimBitRate simBitRate : list) {
                if (simBitRate != null && (simBitRate.getHdrType() == 1 || simBitRate.getHdrType() == 2 || simBitRate.getHdrType() == 3)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean isHaveHdrDolbyVision() {
        List<SimBitRate> list = this.bitRate;
        if (list != null) {
            for (SimBitRate simBitRate : list) {
                if (simBitRate != null && simBitRate.getHdrType() == 3) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean isSupportManualResolution() {
        int i = this.isSupportManualResolution;
        if (i != -1) {
            if (i != 1) {
                return false;
            }
            return true;
        }
        if (!PlayerSettingCenter.enableDashNewBitrateSelectAsMp4((long) this.duration)) {
            this.isSupportManualResolution = 0;
            return false;
        }
        try {
            int iOptInt = new JSONObject(this.meta).optInt("enable_manual_ladder", 0);
            this.isSupportManualResolution = iOptInt;
            if (iOptInt != 1) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.sim5.mo.sim68", "issupman1res10", "java/lang/Exception", ProfileManager.VERSION);
            if (this.isSupportManualResolution != 1) {
                return false;
            }
            return true;
        }
    }

    public String getBitRatedRatioUri() {
        C13NO c13no = this.a;
        if (c13no != null) {
            String urlKey = c13no.getUrlKey();
            if (TextUtils.isEmpty(urlKey)) {
                String strLIZIZ = C13RJ.LIZIZ(c13no.isBytevc1());
                if (c13no.isBytevc1() == 0) {
                    strLIZIZ = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getUri());
                sb.append(strLIZIZ);
                sb.append("T");
                sb.append(c13no.getBitRate());
                return StringBuilderCache.release(sb);
            }
            return urlKey;
        }
        return getUri();
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel
    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5 = super.hashCode() * 31;
        String str = this.sourceId;
        int iHashCode6 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (((iHashCode5 + iHashCode) * 31) + this.codecType) * 31;
        List<SimBitRate> list = this.bitRate;
        if (list != null) {
            iHashCode2 = list.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str2 = this.ratioUri;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str3 = this.mDashVideoModelString;
        if (str3 != null) {
            iHashCode4 = str3.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str4 = this.mDashVideoId;
        if (str4 != null) {
            iHashCode6 = str4.hashCode();
        }
        return i4 + iHashCode6;
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel
    public String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimVideoUrlModel{ak=");
        sb.append(this.aK);
        sb.append("sourceId=");
        sb.append(this.sourceId);
        sb.append(", uri=");
        sb.append(this.uri);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", createTime=");
        sb.append(this.createTime);
        sb.append(", codecType=");
        sb.append(this.codecType);
        sb.append(", urlList.lastUrl=");
        List<String> list = this.urlList;
        String str2 = null;
        if (list != null) {
            try {
                str = list.get(CollectionsKt__CollectionsKt.getLastIndex(list));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.sd.uti.KotlinUtilsKt", "safeGetLastElement", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            str = null;
        }
        if (str != null) {
            str2 = str;
        }
        sb.append(str2);
        sb.append(", bitRate=");
        sb.append(this.bitRate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAid(String str) {
        this.aid = str;
    }

    public void setAspectRatio(float f) {
        this.aspectRatio = f;
    }

    public void setAudioBitRate(List<SimAudioBitrate> list) {
        this.audioBitrate = list;
    }

    public void setBitrateFormat(String str) {
        this.bitrateFormat = str;
    }

    public void setBytevc1(boolean z) {
        this.codecType = z ? 1 : 0;
    }

    public void setCdnUrlExpired(long j) {
        this.cdnUrlExpired = j;
    }

    public void setCodecType(int i) {
        this.codecType = i;
    }

    public void setColdBoot(boolean z) {
        this.coldBoot = z;
    }

    public void setContentType(int i) {
        this.contentType = i;
    }

    public void setCopyRightLongVideo(boolean z) {
        this.isCopyRightLongVideo = z;
    }

    public void setDashVideoId(String str) {
        this.mDashVideoId = str;
    }

    public void setDashVideoModelStr(String str) {
        this.mDashVideoModelString = str;
    }

    public void setDes(String str) {
        this.des = str;
    }

    public void setDubbedAudioPreloadSize(long j) {
        this.mDubbedAudioPreloadSize = j;
    }

    public void setDuration(double d) {
        this.duration = d;
    }

    public void setEncrypt(boolean z) {
        this.isEncrypt = z;
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel
    public void setFileCheckSum(String str) {
        this.fileCheckSum = str;
    }

    public void setFileKey(String str) {
        this.fileKey = str;
    }

    public void setFirstSubMediaId(String str) {
        this.mFirstSubMediaId = str;
    }

    public void setFormat(String str) {
        this.format = str;
    }

    public void setHVideoIndex(int i) {
        this.mHVideoIndex = i;
    }

    public void setHitBitrate(C13NO c13no) {
        this.a = c13no;
    }

    public void setHitDashAudioBitrate(SimAudioBitrate simAudioBitrate) {
        this.hitDashAudioBitrate = simAudioBitrate;
    }

    public void setHitDashVideoBitrate(SimBitRate simBitRate) {
        this.hitDashVideoBitrate = simBitRate;
    }

    public void setInfoId(int i) {
        this.infoId = i;
    }

    public void setIsEnablePreloadDubbedAudio(boolean z) {
        this.mIsEnablePreloadDubbedAudio = z;
    }

    public void setLiveStreamData(String str) {
        this.liveStreamData = str;
    }

    public void setMeta(String str) {
        this.meta = str;
    }

    public void setPreloadMillSec(long j) {
        this.preloadMillSec = j;
    }

    public SimVideoUrlModel setRatio(String str) {
        this.ratio = str;
        return this;
    }

    public void setScCategory(int i) {
        this.scCategory = i;
    }

    public void setSilentPlay(boolean z) {
        this.silentPlay = z;
    }

    public void setSimAudios(List<SimAudio> list) {
        this.mSimAudios = list;
    }

    public SimVideoUrlModel setSourceId(String str) {
        this.sourceId = str;
        return this;
    }

    public void setStartTimestamp(long j) {
        this.startTimestamp = j;
    }

    public void setSubTag(String str) {
        this.subTag = str;
    }

    public void setUseMdlAndVideoCache(boolean z) {
        this.useMdlAndVideoCache = z;
    }

    public void setVr(boolean z) {
        this.mVr = z;
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel
    public void setaK(String str) {
        this.aK = str;
    }

    public static SimVideoUrlModel fromUrl(String str) {
        SimVideoUrlModel simVideoUrlModel = new SimVideoUrlModel();
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        simVideoUrlModel.urlList = arrayList;
        return simVideoUrlModel;
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.model.SimUrlModel
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        SimVideoUrlModel simVideoUrlModel = (SimVideoUrlModel) obj;
        if (this.codecType != simVideoUrlModel.codecType) {
            return false;
        }
        String str = this.sourceId;
        if (str != null) {
            if (!str.equals(simVideoUrlModel.sourceId)) {
                return false;
            }
        } else if (simVideoUrlModel.sourceId != null) {
            return false;
        }
        List<SimBitRate> list = this.bitRate;
        if (list != null) {
            if (!list.equals(simVideoUrlModel.bitRate)) {
                return false;
            }
        } else if (simVideoUrlModel.bitRate != null) {
            return false;
        }
        String str2 = this.ratioUri;
        if (str2 != null) {
            if (!str2.equals(simVideoUrlModel.ratioUri)) {
                return false;
            }
        } else if (simVideoUrlModel.ratioUri != null) {
            return false;
        }
        String str3 = this.mDashVideoModelString;
        if (str3 != null) {
            if (!str3.equals(simVideoUrlModel.mDashVideoModelString)) {
                return false;
            }
        } else if (simVideoUrlModel.mDashVideoModelString != null) {
            return false;
        }
        String str4 = this.mDashVideoId;
        String str5 = simVideoUrlModel.mDashVideoId;
        if (str4 != null) {
            return str4.equals(str5);
        }
        if (str5 == null) {
            return true;
        }
        return false;
    }

    public void setBitRate(List<SimBitRate> list) {
        if (list == null) {
            this.bitRate = Collections.emptyList();
            return;
        }
        this.bitRate = list;
        CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) AFLambdaS383S0000000_25.get$arr$(471));
        if (!PlayerSettingCenter.isRemoveHighBitrateLowResolution() || this.bitRate == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.bitRate);
        Collections.sort(arrayList, new AComparatorS90S0000000_40(13));
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (i < arrayList.size() - 1) {
            SimBitRate simBitRate = (SimBitRate) arrayList.get(i);
            i++;
            SimBitRate simBitRate2 = (SimBitRate) arrayList.get(i);
            int videoWidth = simBitRate.getVideoWidth();
            int videoWidth2 = simBitRate2.getVideoWidth();
            if (videoWidth > 0 && videoWidth2 > 0 && videoWidth < videoWidth2) {
                arrayList2.add(simBitRate);
            }
        }
        if (arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.remove(it.next());
            }
        }
        this.bitRate = arrayList;
    }

    public void setDashVideoInfo(SimDashVideoInfo simDashVideoInfo) {
        if (simDashVideoInfo != null && simDashVideoInfo.isValid()) {
            this.dashVideoInfo = simDashVideoInfo;
            if (simDashVideoInfo.hasDashBitrate()) {
                this.bitRate = simDashVideoInfo.getVideoBitrates();
                this.audioBitrate = simDashVideoInfo.getAudioBitrates();
                this.meta = simDashVideoInfo.getMeta();
                this.duration = (int) simDashVideoInfo.getDuration();
                this.format = simDashVideoInfo.getFormat();
            }
            if (!TextUtils.isEmpty(simDashVideoInfo.getVideoModelStrDirectly())) {
                this.mDashVideoModelString = simDashVideoInfo.getVideoModelStrDirectly();
                return;
            }
            return;
        }
        if (!getDashVideoInfo().isValid()) {
            return;
        }
        if (getDashVideoInfo().hasDashBitrate()) {
            this.bitRate = new ArrayList();
            this.audioBitrate = new ArrayList();
            this.bitrateFormat = "mp4";
        }
        if (!TextUtils.isEmpty(getDashVideoInfo().getVideoModelStrDirectly())) {
            this.mDashVideoModelString = "";
        }
        this.dashVideoInfo = SimDashVideoInfo.invalidInfo();
    }
}
