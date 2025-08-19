package com.ss.android.ugc.aweme.ktv;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class KtvRecordParam implements Serializable {
    public boolean adjustedStickerPosition;
    public List<Integer> audioDurations;
    public List<String> audioPaths;
    public int auditionDuration;
    public String author;
    public SimpleEffect authorEffect;
    public UrlModel coverLarge;
    public UrlModel coverMedium;
    public CustomSegmentInfo customSegmentInfo;
    public int duration;
    public String enterMethod;
    public SimpleEffect fontEffect;
    public int fullSongShootDuration;
    public String id;
    public boolean isFollowSing;
    public boolean isFull;
    public boolean isPgc;
    public boolean isQuickShoot;
    public SimpleEffect lyricEffect;
    public TreeMap<Integer, LyricsLineInfo> lyricLines;
    public String lyricPath;
    public int lyricStartTime;
    public int lyricType;
    public UrlModel lyricUrl;
    public String musicId;
    public String musicSelectedFrom;
    public ArrayList<Integer> mvFileDurations;
    public ArrayList<String> mvFilePaths;
    public ArrayList<String> mvFileTypes;
    public String mvImageEffectPath;
    public int mvMode;
    public String mvVideoEffectPath;
    public SimpleEffect mvVideoResEffect;
    public boolean needFetchMusic;
    public KtvAudioParam originTrack;
    public String originTrackPath;
    public int recordMode;
    public int shootDuration;
    public String shootPageEnterMethod;
    public String shootWay;
    public boolean showAuthor;
    public KtvAudioParam subTrack;
    public String subTrackPath;
    public String title;
    public TuningData tuningData;
    public int videoDuration;
    public KtvAudioParam voiceTrack;

    public final KtvRecordParam copy(String str, String str2, boolean z, String str3, String str4, String str5, int i, KtvAudioParam ktvAudioParam, List<String> audioPaths, List<Integer> audioDurations, KtvAudioParam ktvAudioParam2, String str6, KtvAudioParam ktvAudioParam3, String str7, int i2, int i3, int i4, int i5, UrlModel urlModel, TreeMap<Integer, LyricsLineInfo> treeMap, String str8, int i6, int i7, UrlModel urlModel2, UrlModel urlModel3, boolean z2, SimpleEffect simpleEffect, SimpleEffect simpleEffect2, SimpleEffect simpleEffect3, String str9, String str10, int i8, SimpleEffect simpleEffect4, ArrayList<String> mvFilePaths, ArrayList<String> mvFileTypes, ArrayList<Integer> mvFileDurations, int i9, boolean z3, String str11, String str12, String str13, boolean z4, CustomSegmentInfo customSegmentInfo, boolean z5, boolean z6, boolean z7, TuningData tuningData) {
        Intrinsics.checkNotNullParameter(audioPaths, "audioPaths");
        Intrinsics.checkNotNullParameter(audioDurations, "audioDurations");
        Intrinsics.checkNotNullParameter(mvFilePaths, "mvFilePaths");
        Intrinsics.checkNotNullParameter(mvFileTypes, "mvFileTypes");
        Intrinsics.checkNotNullParameter(mvFileDurations, "mvFileDurations");
        Intrinsics.checkNotNullParameter(tuningData, "tuningData");
        return new KtvRecordParam(str, str2, z, str3, str4, str5, i, ktvAudioParam, audioPaths, audioDurations, ktvAudioParam2, str6, ktvAudioParam3, str7, i2, i3, i4, i5, urlModel, treeMap, str8, i6, i7, urlModel2, urlModel3, z2, simpleEffect, simpleEffect2, simpleEffect3, str9, str10, i8, simpleEffect4, mvFilePaths, mvFileTypes, mvFileDurations, i9, z3, str11, str12, str13, z4, customSegmentInfo, z5, z6, z7, tuningData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KtvRecordParam)) {
            return false;
        }
        KtvRecordParam ktvRecordParam = (KtvRecordParam) obj;
        return Intrinsics.areEqual(this.id, ktvRecordParam.id) && Intrinsics.areEqual(this.musicId, ktvRecordParam.musicId) && this.needFetchMusic == ktvRecordParam.needFetchMusic && Intrinsics.areEqual(this.musicSelectedFrom, ktvRecordParam.musicSelectedFrom) && Intrinsics.areEqual(this.title, ktvRecordParam.title) && Intrinsics.areEqual(this.author, ktvRecordParam.author) && this.recordMode == ktvRecordParam.recordMode && Intrinsics.areEqual(this.voiceTrack, ktvRecordParam.voiceTrack) && Intrinsics.areEqual(this.audioPaths, ktvRecordParam.audioPaths) && Intrinsics.areEqual(this.audioDurations, ktvRecordParam.audioDurations) && Intrinsics.areEqual(this.originTrack, ktvRecordParam.originTrack) && Intrinsics.areEqual(this.originTrackPath, ktvRecordParam.originTrackPath) && Intrinsics.areEqual(this.subTrack, ktvRecordParam.subTrack) && Intrinsics.areEqual(this.subTrackPath, ktvRecordParam.subTrackPath) && this.duration == ktvRecordParam.duration && this.shootDuration == ktvRecordParam.shootDuration && this.auditionDuration == ktvRecordParam.auditionDuration && this.fullSongShootDuration == ktvRecordParam.fullSongShootDuration && Intrinsics.areEqual(this.lyricUrl, ktvRecordParam.lyricUrl) && Intrinsics.areEqual(this.lyricLines, ktvRecordParam.lyricLines) && Intrinsics.areEqual(this.lyricPath, ktvRecordParam.lyricPath) && this.lyricType == ktvRecordParam.lyricType && this.lyricStartTime == ktvRecordParam.lyricStartTime && Intrinsics.areEqual(this.coverMedium, ktvRecordParam.coverMedium) && Intrinsics.areEqual(this.coverLarge, ktvRecordParam.coverLarge) && this.showAuthor == ktvRecordParam.showAuthor && Intrinsics.areEqual(this.lyricEffect, ktvRecordParam.lyricEffect) && Intrinsics.areEqual(this.fontEffect, ktvRecordParam.fontEffect) && Intrinsics.areEqual(this.authorEffect, ktvRecordParam.authorEffect) && Intrinsics.areEqual(this.mvVideoEffectPath, ktvRecordParam.mvVideoEffectPath) && Intrinsics.areEqual(this.mvImageEffectPath, ktvRecordParam.mvImageEffectPath) && this.mvMode == ktvRecordParam.mvMode && Intrinsics.areEqual(this.mvVideoResEffect, ktvRecordParam.mvVideoResEffect) && Intrinsics.areEqual(this.mvFilePaths, ktvRecordParam.mvFilePaths) && Intrinsics.areEqual(this.mvFileTypes, ktvRecordParam.mvFileTypes) && Intrinsics.areEqual(this.mvFileDurations, ktvRecordParam.mvFileDurations) && this.videoDuration == ktvRecordParam.videoDuration && this.adjustedStickerPosition == ktvRecordParam.adjustedStickerPosition && Intrinsics.areEqual(this.enterMethod, ktvRecordParam.enterMethod) && Intrinsics.areEqual(this.shootWay, ktvRecordParam.shootWay) && Intrinsics.areEqual(this.shootPageEnterMethod, ktvRecordParam.shootPageEnterMethod) && this.isPgc == ktvRecordParam.isPgc && Intrinsics.areEqual(this.customSegmentInfo, ktvRecordParam.customSegmentInfo) && this.isFull == ktvRecordParam.isFull && this.isFollowSing == ktvRecordParam.isFollowSing && this.isQuickShoot == ktvRecordParam.isQuickShoot && Intrinsics.areEqual(this.tuningData, ktvRecordParam.tuningData);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.musicId;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.needFetchMusic ? 1231 : 1237)) * 31;
        String str3 = this.musicSelectedFrom;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.author;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.recordMode) * 31;
        KtvAudioParam ktvAudioParam = this.voiceTrack;
        int iHashCode6 = (((((iHashCode5 + (ktvAudioParam == null ? 0 : ktvAudioParam.hashCode())) * 31) + this.audioPaths.hashCode()) * 31) + this.audioDurations.hashCode()) * 31;
        KtvAudioParam ktvAudioParam2 = this.originTrack;
        int iHashCode7 = (iHashCode6 + (ktvAudioParam2 == null ? 0 : ktvAudioParam2.hashCode())) * 31;
        String str6 = this.originTrackPath;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        KtvAudioParam ktvAudioParam3 = this.subTrack;
        int iHashCode9 = (iHashCode8 + (ktvAudioParam3 == null ? 0 : ktvAudioParam3.hashCode())) * 31;
        String str7 = this.subTrackPath;
        int iHashCode10 = (((((((((iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.duration) * 31) + this.shootDuration) * 31) + this.auditionDuration) * 31) + this.fullSongShootDuration) * 31;
        UrlModel urlModel = this.lyricUrl;
        int iHashCode11 = (iHashCode10 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        TreeMap<Integer, LyricsLineInfo> treeMap = this.lyricLines;
        int iHashCode12 = (iHashCode11 + (treeMap == null ? 0 : treeMap.hashCode())) * 31;
        String str8 = this.lyricPath;
        int iHashCode13 = (((((iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.lyricType) * 31) + this.lyricStartTime) * 31;
        UrlModel urlModel2 = this.coverMedium;
        int iHashCode14 = (iHashCode13 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        UrlModel urlModel3 = this.coverLarge;
        int iHashCode15 = (((iHashCode14 + (urlModel3 == null ? 0 : urlModel3.hashCode())) * 31) + (this.showAuthor ? 1231 : 1237)) * 31;
        SimpleEffect simpleEffect = this.lyricEffect;
        int iHashCode16 = (iHashCode15 + (simpleEffect == null ? 0 : simpleEffect.hashCode())) * 31;
        SimpleEffect simpleEffect2 = this.fontEffect;
        int iHashCode17 = (iHashCode16 + (simpleEffect2 == null ? 0 : simpleEffect2.hashCode())) * 31;
        SimpleEffect simpleEffect3 = this.authorEffect;
        int iHashCode18 = (iHashCode17 + (simpleEffect3 == null ? 0 : simpleEffect3.hashCode())) * 31;
        String str9 = this.mvVideoEffectPath;
        int iHashCode19 = (iHashCode18 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.mvImageEffectPath;
        int iHashCode20 = (((iHashCode19 + (str10 == null ? 0 : str10.hashCode())) * 31) + this.mvMode) * 31;
        SimpleEffect simpleEffect4 = this.mvVideoResEffect;
        int iHashCode21 = (((((((((((iHashCode20 + (simpleEffect4 == null ? 0 : simpleEffect4.hashCode())) * 31) + this.mvFilePaths.hashCode()) * 31) + this.mvFileTypes.hashCode()) * 31) + this.mvFileDurations.hashCode()) * 31) + this.videoDuration) * 31) + (this.adjustedStickerPosition ? 1231 : 1237)) * 31;
        String str11 = this.enterMethod;
        int iHashCode22 = (iHashCode21 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.shootWay;
        int iHashCode23 = (iHashCode22 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.shootPageEnterMethod;
        int iHashCode24 = (((iHashCode23 + (str13 == null ? 0 : str13.hashCode())) * 31) + (this.isPgc ? 1231 : 1237)) * 31;
        CustomSegmentInfo customSegmentInfo = this.customSegmentInfo;
        return ((((((((iHashCode24 + (customSegmentInfo != null ? customSegmentInfo.hashCode() : 0)) * 31) + (this.isFull ? 1231 : 1237)) * 31) + (this.isFollowSing ? 1231 : 1237)) * 31) + (this.isQuickShoot ? 1231 : 1237)) * 31) + this.tuningData.hashCode();
    }

    public String toString() {
        return "KtvRecordParam(id=" + this.id + ", musicId=" + this.musicId + ", needFetchMusic=" + this.needFetchMusic + ", musicSelectedFrom=" + this.musicSelectedFrom + ", title=" + this.title + ", author=" + this.author + ", recordMode=" + this.recordMode + ", voiceTrack=" + this.voiceTrack + ", audioPaths=" + this.audioPaths + ", audioDurations=" + this.audioDurations + ", originTrack=" + this.originTrack + ", originTrackPath=" + this.originTrackPath + ", subTrack=" + this.subTrack + ", subTrackPath=" + this.subTrackPath + ", duration=" + this.duration + ", shootDuration=" + this.shootDuration + ", auditionDuration=" + this.auditionDuration + ", fullSongShootDuration=" + this.fullSongShootDuration + ", lyricUrl=" + this.lyricUrl + ", lyricLines=" + this.lyricLines + ", lyricPath=" + this.lyricPath + ", lyricType=" + this.lyricType + ", lyricStartTime=" + this.lyricStartTime + ", coverMedium=" + this.coverMedium + ", coverLarge=" + this.coverLarge + ", showAuthor=" + this.showAuthor + ", lyricEffect=" + this.lyricEffect + ", fontEffect=" + this.fontEffect + ", authorEffect=" + this.authorEffect + ", mvVideoEffectPath=" + this.mvVideoEffectPath + ", mvImageEffectPath=" + this.mvImageEffectPath + ", mvMode=" + this.mvMode + ", mvVideoResEffect=" + this.mvVideoResEffect + ", mvFilePaths=" + this.mvFilePaths + ", mvFileTypes=" + this.mvFileTypes + ", mvFileDurations=" + this.mvFileDurations + ", videoDuration=" + this.videoDuration + ", adjustedStickerPosition=" + this.adjustedStickerPosition + ", enterMethod=" + this.enterMethod + ", shootWay=" + this.shootWay + ", shootPageEnterMethod=" + this.shootPageEnterMethod + ", isPgc=" + this.isPgc + ", customSegmentInfo=" + this.customSegmentInfo + ", isFull=" + this.isFull + ", isFollowSing=" + this.isFollowSing + ", isQuickShoot=" + this.isQuickShoot + ", tuningData=" + this.tuningData + ')';
    }

    public final boolean getAdjustedStickerPosition() {
        return this.adjustedStickerPosition;
    }

    public final List<Integer> getAudioDurations() {
        return this.audioDurations;
    }

    public final List<String> getAudioPaths() {
        return this.audioPaths;
    }

    public final int getAuditionDuration() {
        return this.auditionDuration;
    }

    public final String getAuthor() {
        return this.author;
    }

    public final SimpleEffect getAuthorEffect() {
        return this.authorEffect;
    }

    public final UrlModel getCoverLarge() {
        return this.coverLarge;
    }

    public final UrlModel getCoverMedium() {
        return this.coverMedium;
    }

    public final CustomSegmentInfo getCustomSegmentInfo() {
        return this.customSegmentInfo;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final SimpleEffect getFontEffect() {
        return this.fontEffect;
    }

    public final int getFullSongShootDuration() {
        return this.fullSongShootDuration;
    }

    public final String getId() {
        return this.id;
    }

    public final SimpleEffect getLyricEffect() {
        return this.lyricEffect;
    }

    public final TreeMap<Integer, LyricsLineInfo> getLyricLines() {
        return this.lyricLines;
    }

    public final String getLyricPath() {
        return this.lyricPath;
    }

    public final int getLyricStartTime() {
        return this.lyricStartTime;
    }

    public final int getLyricType() {
        return this.lyricType;
    }

    public final UrlModel getLyricUrl() {
        return this.lyricUrl;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getMusicSelectedFrom() {
        return this.musicSelectedFrom;
    }

    public final ArrayList<Integer> getMvFileDurations() {
        return this.mvFileDurations;
    }

    public final ArrayList<String> getMvFilePaths() {
        return this.mvFilePaths;
    }

    public final ArrayList<String> getMvFileTypes() {
        return this.mvFileTypes;
    }

    public final String getMvImageEffectPath() {
        return this.mvImageEffectPath;
    }

    public final int getMvMode() {
        return this.mvMode;
    }

    public final String getMvVideoEffectPath() {
        return this.mvVideoEffectPath;
    }

    public final SimpleEffect getMvVideoResEffect() {
        return this.mvVideoResEffect;
    }

    public final boolean getNeedFetchMusic() {
        return this.needFetchMusic;
    }

    public final KtvAudioParam getOriginTrack() {
        return this.originTrack;
    }

    public final String getOriginTrackPath() {
        return this.originTrackPath;
    }

    public final int getRecordMode() {
        return this.recordMode;
    }

    public final int getShootDuration() {
        return this.shootDuration;
    }

    public final String getShootPageEnterMethod() {
        return this.shootPageEnterMethod;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final boolean getShowAuthor() {
        return this.showAuthor;
    }

    public final KtvAudioParam getSubTrack() {
        return this.subTrack;
    }

    public final String getSubTrackPath() {
        return this.subTrackPath;
    }

    public final String getTitle() {
        return this.title;
    }

    public final TuningData getTuningData() {
        return this.tuningData;
    }

    public final int getVideoDuration() {
        return this.videoDuration;
    }

    public final KtvAudioParam getVoiceTrack() {
        return this.voiceTrack;
    }

    public final boolean isFollowSing() {
        return this.isFollowSing;
    }

    public final boolean isFull() {
        return this.isFull;
    }

    public final boolean isPgc() {
        return this.isPgc;
    }

    public final boolean isQuickShoot() {
        return this.isQuickShoot;
    }

    public final ReverberationData getReverberation() {
        return this.tuningData.getReverberation();
    }

    public final String getTuningAudioOutputPath() {
        return this.tuningData.getTuningAudioOutputPath();
    }

    public final KtvAudioParam getTuningAudioTrack() {
        return this.tuningData.getTuningAudioTrack();
    }

    public final String getTuningMidiPath() {
        return this.tuningData.getTuningMidiPath();
    }

    public final ReverberationData getTuningReverberation() {
        return this.tuningData.getTuningReverberation();
    }

    public final List<AudioInterval> accompanimentTimeIntervals() {
        KtvAudioParam ktvAudioParam = this.subTrack;
        if (ktvAudioParam != null) {
            return ktvAudioParam.getTimeList();
        }
        return null;
    }

    public final int getAudioStartTimeOffset() {
        CustomSegmentInfo customSegmentInfo = this.customSegmentInfo;
        if (customSegmentInfo != null) {
            Intrinsics.checkNotNull(customSegmentInfo);
            return customSegmentInfo.getStartTimeOffset();
        }
        return 0;
    }

    public final int getShootSegmentDuration() {
        CustomSegmentInfo customSegmentInfo = this.customSegmentInfo;
        if (customSegmentInfo != null) {
            Intrinsics.checkNotNull(customSegmentInfo);
            return customSegmentInfo.getShootDuration();
        }
        return this.shootDuration;
    }

    public final List<AudioInterval> originalTimeIntervals() {
        KtvAudioParam ktvAudioParam = this.originTrack;
        if (ktvAudioParam != null) {
            return ktvAudioParam.getTimeList();
        }
        return null;
    }

    private final boolean checkTuningMidiFile() {
        if (this.tuningData.getTuningAudioTrack() != null) {
            if (this.tuningData.getTuningAudioTrack() != null && FileUtils.LIZJ(this.tuningData.getTuningMidiPath())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean checkFiles() {
        if (FileUtils.LIZJ(this.originTrackPath) && FileUtils.LIZJ(this.subTrackPath) && FileUtils.LIZJ(this.lyricPath) && checkTuningMidiFile()) {
            return true;
        }
        return false;
    }

    public KtvRecordParam() {
        this(null, null, false, null, null, null, -1, null, new ArrayList(), new ArrayList(), null, null, null, null, 0, 0, 0, 0, null, null, null, 0, 0, null, null, false, null, null, null, null, null, 0, null, new ArrayList(), new ArrayList(), new ArrayList(), 0, false, null, null, null, true, null, false, false, false, new TuningData(null, false, null, new ArrayList(), new ArrayList(), null, null, null, null, 0, null, true, 0, false, null, new ArrayList(), false, null, null, null, 0));
    }

    public final void setAdjustedStickerPosition(boolean z) {
        this.adjustedStickerPosition = z;
    }

    public final void setAuditionDuration(int i) {
        this.auditionDuration = i;
    }

    public final void setAuthor(String str) {
        this.author = str;
    }

    public final void setAuthorEffect(SimpleEffect simpleEffect) {
        this.authorEffect = simpleEffect;
    }

    public final void setCoverLarge(UrlModel urlModel) {
        this.coverLarge = urlModel;
    }

    public final void setCoverMedium(UrlModel urlModel) {
        this.coverMedium = urlModel;
    }

    public final void setCustomSegmentInfo(CustomSegmentInfo customSegmentInfo) {
        this.customSegmentInfo = customSegmentInfo;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setFollowSing(boolean z) {
        this.isFollowSing = z;
    }

    public final void setFontEffect(SimpleEffect simpleEffect) {
        this.fontEffect = simpleEffect;
    }

    public final void setFull(boolean z) {
        this.isFull = z;
    }

    public final void setFullSongShootDuration(int i) {
        this.fullSongShootDuration = i;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLyricEffect(SimpleEffect simpleEffect) {
        this.lyricEffect = simpleEffect;
    }

    public final void setLyricLines(TreeMap<Integer, LyricsLineInfo> treeMap) {
        this.lyricLines = treeMap;
    }

    public final void setLyricPath(String str) {
        this.lyricPath = str;
    }

    public final void setLyricStartTime(int i) {
        this.lyricStartTime = i;
    }

    public final void setLyricType(int i) {
        this.lyricType = i;
    }

    public final void setLyricUrl(UrlModel urlModel) {
        this.lyricUrl = urlModel;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setMusicSelectedFrom(String str) {
        this.musicSelectedFrom = str;
    }

    public final void setMvImageEffectPath(String str) {
        this.mvImageEffectPath = str;
    }

    public final void setMvMode(int i) {
        this.mvMode = i;
    }

    public final void setMvVideoEffectPath(String str) {
        this.mvVideoEffectPath = str;
    }

    public final void setMvVideoResEffect(SimpleEffect simpleEffect) {
        this.mvVideoResEffect = simpleEffect;
    }

    public final void setNeedFetchMusic(boolean z) {
        this.needFetchMusic = z;
    }

    public final void setOriginTrack(KtvAudioParam ktvAudioParam) {
        this.originTrack = ktvAudioParam;
    }

    public final void setOriginTrackPath(String str) {
        this.originTrackPath = str;
    }

    public final void setPgc(boolean z) {
        this.isPgc = z;
    }

    public final void setQuickShoot(boolean z) {
        this.isQuickShoot = z;
    }

    public final void setRecordMode(int i) {
        this.recordMode = i;
    }

    public final void setShootDuration(int i) {
        this.shootDuration = i;
    }

    public final void setShootPageEnterMethod(String str) {
        this.shootPageEnterMethod = str;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public final void setShowAuthor(boolean z) {
        this.showAuthor = z;
    }

    public final void setSubTrack(KtvAudioParam ktvAudioParam) {
        this.subTrack = ktvAudioParam;
    }

    public final void setSubTrackPath(String str) {
        this.subTrackPath = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVideoDuration(int i) {
        this.videoDuration = i;
    }

    public final void setVoiceTrack(KtvAudioParam ktvAudioParam) {
        this.voiceTrack = ktvAudioParam;
    }

    public final void setAudioDurations(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.audioDurations = list;
    }

    public final void setAudioPaths(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.audioPaths = list;
    }

    public final void setMvFileDurations(ArrayList<Integer> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.mvFileDurations = arrayList;
    }

    public final void setMvFilePaths(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.mvFilePaths = arrayList;
    }

    public final void setMvFileTypes(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.mvFileTypes = arrayList;
    }

    public final void setReverberation(ReverberationData reverberationData) {
        this.tuningData.setReverberation(reverberationData);
    }

    public final void setTuningAudioOutputPath(String str) {
        this.tuningData.setTuningAudioOutputPath(str);
    }

    public final void setTuningAudioTrack(KtvAudioParam ktvAudioParam) {
        this.tuningData.setTuningAudioTrack(ktvAudioParam);
    }

    public final void setTuningData(TuningData tuningData) {
        Intrinsics.checkNotNullParameter(tuningData, "<set-?>");
        this.tuningData = tuningData;
    }

    public final void setTuningMidiPath(String str) {
        this.tuningData.setTuningMidiPath(str);
    }

    public final void setTuningReverberation(ReverberationData reverberationData) {
        this.tuningData.setTuningReverberation(reverberationData);
    }

    public KtvRecordParam(String str, String str2, boolean z, String str3, String str4, String str5, int i, KtvAudioParam ktvAudioParam, List<String> audioPaths, List<Integer> audioDurations, KtvAudioParam ktvAudioParam2, String str6, KtvAudioParam ktvAudioParam3, String str7, int i2, int i3, int i4, int i5, UrlModel urlModel, TreeMap<Integer, LyricsLineInfo> treeMap, String str8, int i6, int i7, UrlModel urlModel2, UrlModel urlModel3, boolean z2, SimpleEffect simpleEffect, SimpleEffect simpleEffect2, SimpleEffect simpleEffect3, String str9, String str10, int i8, SimpleEffect simpleEffect4, ArrayList<String> mvFilePaths, ArrayList<String> mvFileTypes, ArrayList<Integer> mvFileDurations, int i9, boolean z3, String str11, String str12, String str13, boolean z4, CustomSegmentInfo customSegmentInfo, boolean z5, boolean z6, boolean z7, TuningData tuningData) {
        Intrinsics.checkNotNullParameter(audioPaths, "audioPaths");
        Intrinsics.checkNotNullParameter(audioDurations, "audioDurations");
        Intrinsics.checkNotNullParameter(mvFilePaths, "mvFilePaths");
        Intrinsics.checkNotNullParameter(mvFileTypes, "mvFileTypes");
        Intrinsics.checkNotNullParameter(mvFileDurations, "mvFileDurations");
        Intrinsics.checkNotNullParameter(tuningData, "tuningData");
        this.id = str;
        this.musicId = str2;
        this.needFetchMusic = z;
        this.musicSelectedFrom = str3;
        this.title = str4;
        this.author = str5;
        this.recordMode = i;
        this.voiceTrack = ktvAudioParam;
        this.audioPaths = audioPaths;
        this.audioDurations = audioDurations;
        this.originTrack = ktvAudioParam2;
        this.originTrackPath = str6;
        this.subTrack = ktvAudioParam3;
        this.subTrackPath = str7;
        this.duration = i2;
        this.shootDuration = i3;
        this.auditionDuration = i4;
        this.fullSongShootDuration = i5;
        this.lyricUrl = urlModel;
        this.lyricLines = treeMap;
        this.lyricPath = str8;
        this.lyricType = i6;
        this.lyricStartTime = i7;
        this.coverMedium = urlModel2;
        this.coverLarge = urlModel3;
        this.showAuthor = z2;
        this.lyricEffect = simpleEffect;
        this.fontEffect = simpleEffect2;
        this.authorEffect = simpleEffect3;
        this.mvVideoEffectPath = str9;
        this.mvImageEffectPath = str10;
        this.mvMode = i8;
        this.mvVideoResEffect = simpleEffect4;
        this.mvFilePaths = mvFilePaths;
        this.mvFileTypes = mvFileTypes;
        this.mvFileDurations = mvFileDurations;
        this.videoDuration = i9;
        this.adjustedStickerPosition = z3;
        this.enterMethod = str11;
        this.shootWay = str12;
        this.shootPageEnterMethod = str13;
        this.isPgc = z4;
        this.customSegmentInfo = customSegmentInfo;
        this.isFull = z5;
        this.isFollowSing = z6;
        this.isQuickShoot = z7;
        this.tuningData = tuningData;
    }
}
