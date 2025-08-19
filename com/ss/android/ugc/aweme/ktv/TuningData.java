package com.ss.android.ugc.aweme.ktv;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TuningData implements Serializable {
    public List<Integer> audioDurations;
    public List<String> audioPaths;
    public int audioTrackStartTimeOffset;
    public int delayByUser;
    public ArrayList<Boolean> globalWiredHeadset;
    public boolean isDuetSing;
    public KtvAudioParam originTrack;
    public String originTrackPath;
    public boolean processTuningSuccess;
    public Integer recordBGMDelay;
    public ReverberationData reverberation;
    public KtvAudioParam subTrack;
    public String subTrackPath;
    public String tuningAudioOutputPath;
    public KtvAudioParam tuningAudioTrack;
    public String tuningMidiPath;
    public ReverberationData tuningReverberation;
    public boolean useRecommendVolume;
    public int videoDuration;
    public KtvAudioParam voiceTrack;
    public boolean wiredHeadset;

    public final TuningData copy(KtvAudioParam ktvAudioParam, boolean z, Integer num, List<String> audioPaths, List<Integer> audioDurations, KtvAudioParam ktvAudioParam2, String str, KtvAudioParam ktvAudioParam3, String str2, int i, ReverberationData reverberationData, boolean z2, int i2, boolean z3, String str3, ArrayList<Boolean> globalWiredHeadset, boolean z4, KtvAudioParam ktvAudioParam4, String str4, ReverberationData reverberationData2, int i3) {
        Intrinsics.checkNotNullParameter(audioPaths, "audioPaths");
        Intrinsics.checkNotNullParameter(audioDurations, "audioDurations");
        Intrinsics.checkNotNullParameter(globalWiredHeadset, "globalWiredHeadset");
        return new TuningData(ktvAudioParam, z, num, audioPaths, audioDurations, ktvAudioParam2, str, ktvAudioParam3, str2, i, reverberationData, z2, i2, z3, str3, globalWiredHeadset, z4, ktvAudioParam4, str4, reverberationData2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TuningData)) {
            return false;
        }
        TuningData tuningData = (TuningData) obj;
        return Intrinsics.areEqual(this.voiceTrack, tuningData.voiceTrack) && this.wiredHeadset == tuningData.wiredHeadset && Intrinsics.areEqual(this.recordBGMDelay, tuningData.recordBGMDelay) && Intrinsics.areEqual(this.audioPaths, tuningData.audioPaths) && Intrinsics.areEqual(this.audioDurations, tuningData.audioDurations) && Intrinsics.areEqual(this.originTrack, tuningData.originTrack) && Intrinsics.areEqual(this.originTrackPath, tuningData.originTrackPath) && Intrinsics.areEqual(this.subTrack, tuningData.subTrack) && Intrinsics.areEqual(this.subTrackPath, tuningData.subTrackPath) && this.videoDuration == tuningData.videoDuration && Intrinsics.areEqual(this.reverberation, tuningData.reverberation) && this.useRecommendVolume == tuningData.useRecommendVolume && this.delayByUser == tuningData.delayByUser && this.isDuetSing == tuningData.isDuetSing && Intrinsics.areEqual(this.tuningMidiPath, tuningData.tuningMidiPath) && Intrinsics.areEqual(this.globalWiredHeadset, tuningData.globalWiredHeadset) && this.processTuningSuccess == tuningData.processTuningSuccess && Intrinsics.areEqual(this.tuningAudioTrack, tuningData.tuningAudioTrack) && Intrinsics.areEqual(this.tuningAudioOutputPath, tuningData.tuningAudioOutputPath) && Intrinsics.areEqual(this.tuningReverberation, tuningData.tuningReverberation) && this.audioTrackStartTimeOffset == tuningData.audioTrackStartTimeOffset;
    }

    public int hashCode() {
        KtvAudioParam ktvAudioParam = this.voiceTrack;
        int iHashCode = (((ktvAudioParam == null ? 0 : ktvAudioParam.hashCode()) * 31) + (this.wiredHeadset ? 1231 : 1237)) * 31;
        Integer num = this.recordBGMDelay;
        int iHashCode2 = (((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.audioPaths.hashCode()) * 31) + this.audioDurations.hashCode()) * 31;
        KtvAudioParam ktvAudioParam2 = this.originTrack;
        int iHashCode3 = (iHashCode2 + (ktvAudioParam2 == null ? 0 : ktvAudioParam2.hashCode())) * 31;
        String str = this.originTrackPath;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        KtvAudioParam ktvAudioParam3 = this.subTrack;
        int iHashCode5 = (iHashCode4 + (ktvAudioParam3 == null ? 0 : ktvAudioParam3.hashCode())) * 31;
        String str2 = this.subTrackPath;
        int iHashCode6 = (((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.videoDuration) * 31;
        ReverberationData reverberationData = this.reverberation;
        int iHashCode7 = (((((((iHashCode6 + (reverberationData == null ? 0 : reverberationData.hashCode())) * 31) + (this.useRecommendVolume ? 1231 : 1237)) * 31) + this.delayByUser) * 31) + (this.isDuetSing ? 1231 : 1237)) * 31;
        String str3 = this.tuningMidiPath;
        int iHashCode8 = (((((iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.globalWiredHeadset.hashCode()) * 31) + (this.processTuningSuccess ? 1231 : 1237)) * 31;
        KtvAudioParam ktvAudioParam4 = this.tuningAudioTrack;
        int iHashCode9 = (iHashCode8 + (ktvAudioParam4 == null ? 0 : ktvAudioParam4.hashCode())) * 31;
        String str4 = this.tuningAudioOutputPath;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ReverberationData reverberationData2 = this.tuningReverberation;
        return ((iHashCode10 + (reverberationData2 != null ? reverberationData2.hashCode() : 0)) * 31) + this.audioTrackStartTimeOffset;
    }

    public String toString() {
        return "TuningData(voiceTrack=" + this.voiceTrack + ", wiredHeadset=" + this.wiredHeadset + ", recordBGMDelay=" + this.recordBGMDelay + ", audioPaths=" + this.audioPaths + ", audioDurations=" + this.audioDurations + ", originTrack=" + this.originTrack + ", originTrackPath=" + this.originTrackPath + ", subTrack=" + this.subTrack + ", subTrackPath=" + this.subTrackPath + ", videoDuration=" + this.videoDuration + ", reverberation=" + this.reverberation + ", useRecommendVolume=" + this.useRecommendVolume + ", delayByUser=" + this.delayByUser + ", isDuetSing=" + this.isDuetSing + ", tuningMidiPath=" + this.tuningMidiPath + ", globalWiredHeadset=" + this.globalWiredHeadset + ", processTuningSuccess=" + this.processTuningSuccess + ", tuningAudioTrack=" + this.tuningAudioTrack + ", tuningAudioOutputPath=" + this.tuningAudioOutputPath + ", tuningReverberation=" + this.tuningReverberation + ", audioTrackStartTimeOffset=" + this.audioTrackStartTimeOffset + ')';
    }

    public final List<Integer> getAudioDurations() {
        return this.audioDurations;
    }

    public final List<String> getAudioPaths() {
        return this.audioPaths;
    }

    public final int getAudioTrackStartTimeOffset() {
        return this.audioTrackStartTimeOffset;
    }

    public final int getDelayByUser() {
        return this.delayByUser;
    }

    public final ArrayList<Boolean> getGlobalWiredHeadset() {
        return this.globalWiredHeadset;
    }

    public final KtvAudioParam getOriginTrack() {
        return this.originTrack;
    }

    public final String getOriginTrackPath() {
        return this.originTrackPath;
    }

    public final boolean getProcessTuningSuccess() {
        return this.processTuningSuccess;
    }

    public final Integer getRecordBGMDelay() {
        return this.recordBGMDelay;
    }

    public final ReverberationData getReverberation() {
        return this.reverberation;
    }

    public final KtvAudioParam getSubTrack() {
        return this.subTrack;
    }

    public final String getSubTrackPath() {
        return this.subTrackPath;
    }

    public final String getTuningAudioOutputPath() {
        return this.tuningAudioOutputPath;
    }

    public final KtvAudioParam getTuningAudioTrack() {
        return this.tuningAudioTrack;
    }

    public final String getTuningMidiPath() {
        return this.tuningMidiPath;
    }

    public final ReverberationData getTuningReverberation() {
        return this.tuningReverberation;
    }

    public final boolean getUseRecommendVolume() {
        return this.useRecommendVolume;
    }

    public final int getVideoDuration() {
        return this.videoDuration;
    }

    public final KtvAudioParam getVoiceTrack() {
        return this.voiceTrack;
    }

    public final boolean getWiredHeadset() {
        return this.wiredHeadset;
    }

    public final boolean isDuetSing() {
        return this.isDuetSing;
    }

    public TuningData() {
        this(null, false, null, new ArrayList(), new ArrayList(), null, null, null, null, 0, null, true, 0, false, null, new ArrayList(), false, null, null, null, 0);
    }

    public final void setAudioTrackStartTimeOffset(int i) {
        this.audioTrackStartTimeOffset = i;
    }

    public final void setDelayByUser(int i) {
        this.delayByUser = i;
    }

    public final void setDuetSing(boolean z) {
        this.isDuetSing = z;
    }

    public final void setOriginTrack(KtvAudioParam ktvAudioParam) {
        this.originTrack = ktvAudioParam;
    }

    public final void setOriginTrackPath(String str) {
        this.originTrackPath = str;
    }

    public final void setProcessTuningSuccess(boolean z) {
        this.processTuningSuccess = z;
    }

    public final void setRecordBGMDelay(Integer num) {
        this.recordBGMDelay = num;
    }

    public final void setReverberation(ReverberationData reverberationData) {
        this.reverberation = reverberationData;
    }

    public final void setSubTrack(KtvAudioParam ktvAudioParam) {
        this.subTrack = ktvAudioParam;
    }

    public final void setSubTrackPath(String str) {
        this.subTrackPath = str;
    }

    public final void setTuningAudioOutputPath(String str) {
        this.tuningAudioOutputPath = str;
    }

    public final void setTuningAudioTrack(KtvAudioParam ktvAudioParam) {
        this.tuningAudioTrack = ktvAudioParam;
    }

    public final void setTuningMidiPath(String str) {
        this.tuningMidiPath = str;
    }

    public final void setTuningReverberation(ReverberationData reverberationData) {
        this.tuningReverberation = reverberationData;
    }

    public final void setUseRecommendVolume(boolean z) {
        this.useRecommendVolume = z;
    }

    public final void setVideoDuration(int i) {
        this.videoDuration = i;
    }

    public final void setVoiceTrack(KtvAudioParam ktvAudioParam) {
        this.voiceTrack = ktvAudioParam;
    }

    public final void setWiredHeadset(boolean z) {
        this.wiredHeadset = z;
    }

    public final void setAudioDurations(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.audioDurations = list;
    }

    public final void setAudioPaths(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.audioPaths = list;
    }

    public final void setGlobalWiredHeadset(ArrayList<Boolean> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.globalWiredHeadset = arrayList;
    }

    public TuningData(KtvAudioParam ktvAudioParam, boolean z, Integer num, List<String> audioPaths, List<Integer> audioDurations, KtvAudioParam ktvAudioParam2, String str, KtvAudioParam ktvAudioParam3, String str2, int i, ReverberationData reverberationData, boolean z2, int i2, boolean z3, String str3, ArrayList<Boolean> globalWiredHeadset, boolean z4, KtvAudioParam ktvAudioParam4, String str4, ReverberationData reverberationData2, int i3) {
        Intrinsics.checkNotNullParameter(audioPaths, "audioPaths");
        Intrinsics.checkNotNullParameter(audioDurations, "audioDurations");
        Intrinsics.checkNotNullParameter(globalWiredHeadset, "globalWiredHeadset");
        this.voiceTrack = ktvAudioParam;
        this.wiredHeadset = z;
        this.recordBGMDelay = num;
        this.audioPaths = audioPaths;
        this.audioDurations = audioDurations;
        this.originTrack = ktvAudioParam2;
        this.originTrackPath = str;
        this.subTrack = ktvAudioParam3;
        this.subTrackPath = str2;
        this.videoDuration = i;
        this.reverberation = reverberationData;
        this.useRecommendVolume = z2;
        this.delayByUser = i2;
        this.isDuetSing = z3;
        this.tuningMidiPath = str3;
        this.globalWiredHeadset = globalWiredHeadset;
        this.processTuningSuccess = z4;
        this.tuningAudioTrack = ktvAudioParam4;
        this.tuningAudioOutputPath = str4;
        this.tuningReverberation = reverberationData2;
        this.audioTrackStartTimeOffset = i3;
    }
}
