package com.ss.android.ugc.aweme.shortvideo.model;

import X.C404380Fmb;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.model.ClimaxClip;
import com.ss.android.ugc.aweme.music.model.KtvMusic;
import com.ss.android.ugc.aweme.music.model.LunaSong;
import com.ss.android.ugc.aweme.music.model.MatchedPGCSoundInfo;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.ugc.aweme.ChorusStructV3;
import com.ss.ugc.aweme.SongStruct;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes44.dex */
public class MusicModel implements Serializable, Cloneable {
    public static final long serialVersionUID = -8201137807648519242L;
    public String alaSrc;
    public int aladdinRank;
    public String album;
    public String allRate;
    public int auditionDuration;
    public String awemeId;
    public List<Aweme> awemeList;
    public int billboardRank;
    public String bindChallengeId;
    public int cardType = -1;
    public String categoryID;
    public int challengeUserCount;
    public List<ChorusStructV3> chorus;
    public ClimaxClip climaxClip;
    public CollectionType collectionType;
    public int comeFromForMod;
    public int dataType;
    public boolean dmvAutoShow;
    public String docId;
    public int duration;
    public DynamicPatch dynamicPatch;
    public String extra;
    public long id;
    public int isAladdin;
    public boolean isArtist;
    public boolean isChallengeMusic;
    public boolean isCommerceMusic;
    public boolean isForceUseDownloader;
    public boolean isMvThemeMusic;
    public boolean isOriginal;
    public boolean isOriginalSound;
    public boolean isPgc;
    public KtvMusic ktvMusic;
    public String listen;
    public long localAlbumID;
    public long localMusicDuration;
    public int localMusicId;
    public String localPath;
    public LogPbBean logPb;
    public String logPbStr;
    public int lrcType;
    public String lrcUrl;
    public Map<String, String> lunaColor;
    public LunaSong lunaSong;
    public String lyricShort;
    public List<Position> lyricShortPosition;
    public int maskCover;
    public MatchedPGCSoundInfo matchedPGCSoundInfo;
    public Music music;
    public String musicEffectsUrl;
    public String musicId;
    public List<Music> musicList;
    public int musicStatus;
    public MusicType musicType;
    public MusicWaveBean musicWaveBean;
    public String name;
    public boolean needSetCookie;
    public String offlineDesc;
    public String picBig;
    public String picHuge;
    public String picPremium;
    public String picSmall;
    public UrlModel playUrl;
    public int position;
    public boolean preventDownload;
    public double previewStartTime;
    public boolean redirect;
    public String searchKeyWords;
    public int shootDuration;
    public boolean showDetail;
    public String singer;
    public String songId;
    public int sourcePlatform;
    public UrlModel strongBeatUrl;
    public String title;
    public String use;
    public int userCount;
    public int videoDuration;

    /* loaded from: classes22.dex */
    public enum CollectionType {
        NOT_COLLECTED,
        COLLECTED
    }

    public enum MusicType {
        LOCAL,
        ONLINE,
        BAIDU
    }

    public String getAlaSrc() {
        return this.alaSrc;
    }

    public int getAladdinRank() {
        return this.aladdinRank;
    }

    public String getAlbum() {
        return this.album;
    }

    public String getAllRate() {
        return this.allRate;
    }

    public String getAwemeId() {
        return this.awemeId;
    }

    public List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public int getBillboardRank() {
        return this.billboardRank;
    }

    public String getBindChallengeId() {
        return this.bindChallengeId;
    }

    public int getCardType() {
        return this.cardType;
    }

    public String getCategoryID() {
        return this.categoryID;
    }

    public int getChallengeUserCount() {
        return this.challengeUserCount;
    }

    public List<ChorusStructV3> getChorus() {
        return this.chorus;
    }

    public ClimaxClip getClimaxClip() {
        return this.climaxClip;
    }

    public int getComeFromForMod() {
        return this.comeFromForMod;
    }

    public int getDataType() {
        return this.dataType;
    }

    public boolean getDmvAutoShow() {
        return this.dmvAutoShow;
    }

    public String getDocId() {
        return this.docId;
    }

    public int getDuration() {
        return this.duration;
    }

    public DynamicPatch getDynamicPatch() {
        return this.dynamicPatch;
    }

    public String getExtra() {
        return this.extra;
    }

    public long getId() {
        return this.id;
    }

    public int getIsAladdin() {
        return this.isAladdin;
    }

    public KtvMusic getKtvMusic() {
        return this.ktvMusic;
    }

    public String getListen() {
        return this.listen;
    }

    public long getLocalAlbumID() {
        return this.localAlbumID;
    }

    public long getLocalMusicDuration() {
        return this.localMusicDuration;
    }

    public int getLocalMusicId() {
        return this.localMusicId;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public LogPbBean getLogPb() {
        return this.logPb;
    }

    public String getLogPbStr() {
        return this.logPbStr;
    }

    public int getLrcType() {
        return this.lrcType;
    }

    public String getLrcUrl() {
        return this.lrcUrl;
    }

    public Map<String, String> getLunaColor() {
        return this.lunaColor;
    }

    public LunaSong getLunaSong() {
        return this.lunaSong;
    }

    public String getLyricShort() {
        return this.lyricShort;
    }

    public List<Position> getLyricShortPosition() {
        return this.lyricShortPosition;
    }

    public int getMaskCover() {
        return this.maskCover;
    }

    public MatchedPGCSoundInfo getMatchedPGCSoundInfo() {
        return this.matchedPGCSoundInfo;
    }

    public Music getMusic() {
        return this.music;
    }

    public String getMusicEffects() {
        return this.musicEffectsUrl;
    }

    public String getMusicId() {
        return this.musicId;
    }

    public List<Music> getMusicList() {
        return this.musicList;
    }

    public int getMusicStatus() {
        return this.musicStatus;
    }

    public MusicType getMusicType() {
        return this.musicType;
    }

    public MusicWaveBean getMusicWaveBean() {
        return this.musicWaveBean;
    }

    public String getName() {
        return this.name;
    }

    public String getOfflineDesc() {
        return this.offlineDesc;
    }

    public String getPicBig() {
        return this.picBig;
    }

    public String getPicHuge() {
        return this.picHuge;
    }

    public String getPicPremium() {
        return this.picPremium;
    }

    public String getPicSmall() {
        return this.picSmall;
    }

    public int getPosition() {
        return this.position;
    }

    public double getPreviewStartTime() {
        return this.previewStartTime;
    }

    public String getSearchKeyWords() {
        return this.searchKeyWords;
    }

    public String getSinger() {
        return this.singer;
    }

    public String getSongId() {
        return this.songId;
    }

    public int getSourcePlatform() {
        return this.sourcePlatform;
    }

    public UrlModel getStrongBeatUrl() {
        return this.strongBeatUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public UrlModel getUrl() {
        return this.playUrl;
    }

    public String getUse() {
        return this.use;
    }

    public int getUserCount() {
        return this.userCount;
    }

    public int getVideoDuration() {
        return this.videoDuration;
    }

    public boolean isArtist() {
        return this.isArtist;
    }

    public boolean isChallengeMusic() {
        return this.isChallengeMusic;
    }

    public boolean isCommerceMusic() {
        return this.isCommerceMusic;
    }

    public boolean isForceUseDownloader() {
        return this.isForceUseDownloader;
    }

    public boolean isMvThemeMusic() {
        return this.isMvThemeMusic;
    }

    public boolean isNeedSetCookie() {
        return this.needSetCookie;
    }

    public boolean isOriginal() {
        return this.isOriginal;
    }

    public boolean isOriginalSound() {
        return this.isOriginalSound;
    }

    public boolean isPgc() {
        return this.isPgc;
    }

    public boolean isPreventDownload() {
        return this.preventDownload;
    }

    public boolean isRedirect() {
        return this.redirect;
    }

    public Integer getAuditionDuration() {
        return Integer.valueOf(this.auditionDuration);
    }

    public int getPresenterDuration() {
        int i = this.shootDuration;
        if (i > 0) {
            return i;
        }
        return this.duration;
    }

    public Integer getShootDuration() {
        return Integer.valueOf(this.shootDuration);
    }

    public int getRealAuditionDuration() {
        int i = this.auditionDuration;
        if (i > 0) {
            return i;
        }
        return getPresenterDuration();
    }

    public String getUri() {
        UrlModel urlModel = this.playUrl;
        if (urlModel == null) {
            return "";
        }
        return urlModel.getUri();
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public MusicModel m972clone() {
        try {
            return (MusicModel) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mo.MusicModel", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public CollectionType getCollectionType() {
        Music music = this.music;
        if (music != null) {
            if (music.getCollectStatus() != 1) {
                return CollectionType.NOT_COLLECTED;
            }
            return CollectionType.COLLECTED;
        }
        return this.collectionType;
    }

    public boolean isPlayUrlValid() {
        UrlModel urlModel = this.playUrl;
        if (urlModel == null || TextUtils.isEmpty(urlModel.getUri()) || C404380Fmb.LIZLLL(this.playUrl.getUrlList())) {
            return false;
        }
        return true;
    }

    public Music convertToMusic() {
        int i;
        Music music = new Music();
        music.setMid(this.musicId);
        music.setId(this.id);
        if (this.collectionType == CollectionType.COLLECTED) {
            i = 1;
        } else {
            i = 0;
        }
        music.setCollectStatus(i);
        music.setAlbum(this.album);
        music.setAuthorName(this.singer);
        Music music2 = this.music;
        if (music2 != null) {
            music.maskCover = music2.maskCover;
        } else {
            music.maskCover = this.maskCover;
        }
        if (getMusic() != null) {
            music.setChallenge(getMusic().getChallenge());
        }
        if (this.chorus != null) {
            SongStruct songStruct = new SongStruct();
            music.song = songStruct;
            songStruct.chorusV3 = this.chorus;
        }
        LunaSong lunaSong = this.lunaSong;
        if (lunaSong != null) {
            music.setLunaSong(lunaSong);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.picBig);
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(arrayList);
        urlModel.setUri(Uri.decode(this.picBig));
        music.setCoverLarge(urlModel);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.picPremium);
        UrlModel urlModel2 = new UrlModel();
        urlModel2.setUrlList(arrayList2);
        urlModel2.setUri(Uri.decode(this.picPremium));
        music.setCoverMedium(urlModel2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(this.picSmall);
        UrlModel urlModel3 = new UrlModel();
        urlModel3.setUrlList(arrayList3);
        urlModel3.setUri(Uri.decode(this.picSmall));
        music.setCoverThumb(urlModel3);
        music.setDuration(this.duration / 1000);
        music.setShootDuration(Integer.valueOf(this.shootDuration / 1000));
        music.setAuditionDuration(Integer.valueOf(this.auditionDuration / 1000));
        music.setVideoDuration(this.videoDuration);
        music.setMusicName(this.name);
        music.setBillboardRank(this.billboardRank);
        music.setCommercialMusic(this.isCommerceMusic);
        music.setOriginalSound(this.isOriginalSound);
        if (this.musicType == MusicType.ONLINE) {
            music.setPlayUrl(this.playUrl);
        }
        if (this.musicType == MusicType.LOCAL) {
            music.setPath(this.localPath);
        }
        music.setOfflineDesc(this.offlineDesc);
        music.setMusicStatus(this.musicStatus);
        if (this.musicType == MusicType.BAIDU) {
            music.setSource(4);
            if (getExtra() != null) {
                music.setExtra(this.extra);
            } else {
                music.setPath(this.localPath);
            }
        }
        music.setPath(this.localPath);
        music.setRedirect(isRedirect());
        music.setStrongBeatUrl(this.strongBeatUrl);
        music.setLrcType(this.lrcType);
        music.setPreviewStartTime(this.previewStartTime);
        music.setLrcUrl(this.lrcUrl);
        music.setPreventDownload(isPreventDownload());
        music.setLyricShort(this.lyricShort);
        music.setLyricShortPosition(this.lyricShortPosition);
        music.setNeedSetCookie(isNeedSetCookie());
        music.setIsForceUseDownloader(this.isForceUseDownloader);
        music.setClimaxClip(this.climaxClip);
        music.setPgc(this.isPgc);
        music.setLocalMusicId(this.localMusicId);
        music.setKtvMusic(this.ktvMusic);
        music.lunaColor = this.lunaColor;
        music.setExtra(this.extra);
        Music music3 = this.music;
        if (music3 != null) {
            music.maskCover = music3.maskCover;
        }
        return music;
    }

    public void setAlaSrc(String str) {
        this.alaSrc = str;
    }

    public void setAladdinRank(int i) {
        this.aladdinRank = i;
    }

    public void setAlbum(String str) {
        this.album = str;
    }

    public void setAllRate(String str) {
        this.allRate = str;
    }

    public void setArtist(boolean z) {
        this.isArtist = z;
    }

    public void setAwemeId(String str) {
        this.awemeId = str;
    }

    public void setAwemeList(List<Aweme> list) {
        this.awemeList = list;
    }

    public void setBillboardRank(int i) {
        this.billboardRank = i;
    }

    public void setBindChallengeId(String str) {
        this.bindChallengeId = str;
    }

    public void setCardType(int i) {
        this.cardType = i;
    }

    public void setCategoryID(String str) {
        this.categoryID = str;
    }

    public void setChallengeMusic(boolean z) {
        this.isChallengeMusic = z;
    }

    public void setChallengeUserCount(int i) {
        this.challengeUserCount = i;
    }

    public void setChorus(List<ChorusStructV3> list) {
        this.chorus = list;
    }

    public void setClimaxClip(ClimaxClip climaxClip) {
        this.climaxClip = climaxClip;
    }

    public void setComeFromForMod(int i) {
        this.comeFromForMod = i;
    }

    public void setCommerceMusic(boolean z) {
        this.isCommerceMusic = z;
    }

    public void setDataType(int i) {
        this.dataType = i;
    }

    public void setDmvAutoShow(boolean z) {
        this.dmvAutoShow = z;
    }

    public void setDocId(String str) {
        this.docId = str;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public void setDynamicPatch(DynamicPatch dynamicPatch) {
        this.dynamicPatch = dynamicPatch;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setForceUseDownloader(boolean z) {
        this.isForceUseDownloader = z;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setIsAladdin(int i) {
        this.isAladdin = i;
    }

    public void setKtvMusic(KtvMusic ktvMusic) {
        this.ktvMusic = ktvMusic;
    }

    public void setListen(String str) {
        this.listen = str;
    }

    public void setLocalAlbumID(long j) {
        this.localAlbumID = j;
    }

    public void setLocalMusicDuration(long j) {
        this.localMusicDuration = j;
    }

    public void setLocalMusicId(int i) {
        this.localMusicId = i;
    }

    public void setLocalPath(String str) {
        this.localPath = str;
    }

    public void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public void setLogPbStr(String str) {
        this.logPbStr = str;
    }

    public void setLrcType(int i) {
        this.lrcType = i;
    }

    public void setLrcUrl(String str) {
        this.lrcUrl = str;
    }

    public void setLunaColor(Map<String, String> map) {
        this.lunaColor = map;
    }

    public void setLunaSong(LunaSong lunaSong) {
        this.lunaSong = lunaSong;
    }

    public void setLyricShort(String str) {
        this.lyricShort = str;
    }

    public void setLyricShortPosition(List<Position> list) {
        this.lyricShortPosition = list;
    }

    public void setMaskCover(int i) {
        this.maskCover = i;
    }

    public void setMatchedPGCSoundInfo(MatchedPGCSoundInfo matchedPGCSoundInfo) {
        this.matchedPGCSoundInfo = matchedPGCSoundInfo;
    }

    public void setMusic(Music music) {
        this.music = music;
    }

    public MusicModel setMusicEffects(String str) {
        this.musicEffectsUrl = str;
        return this;
    }

    public void setMusicId(String str) {
        this.musicId = str;
    }

    public void setMusicList(List<Music> list) {
        this.musicList = list;
    }

    public void setMusicStatus(int i) {
        this.musicStatus = i;
    }

    public void setMusicType(MusicType musicType) {
        this.musicType = musicType;
    }

    public void setMusicWaveBean(MusicWaveBean musicWaveBean) {
        this.musicWaveBean = musicWaveBean;
    }

    public void setMvThemeMusic(boolean z) {
        this.isMvThemeMusic = z;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNeedSetCookie(boolean z) {
        this.needSetCookie = z;
    }

    public void setOfflineDesc(String str) {
        this.offlineDesc = str;
    }

    public void setOriginal(boolean z) {
        this.isOriginal = z;
    }

    public void setOriginalSound(boolean z) {
        this.isOriginalSound = z;
    }

    public void setPgc(boolean z) {
        this.isPgc = z;
    }

    public void setPicBig(String str) {
        this.picBig = str;
    }

    public void setPicHuge(String str) {
        this.picHuge = str;
    }

    public void setPicPremium(String str) {
        this.picPremium = str;
    }

    public void setPicSmall(String str) {
        this.picSmall = str;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public void setPreventDownload(boolean z) {
        this.preventDownload = z;
    }

    public void setPreviewStartTime(double d) {
        this.previewStartTime = d;
    }

    public void setRedirect(boolean z) {
        this.redirect = z;
    }

    public void setSearchKeyWords(String str) {
        this.searchKeyWords = str;
    }

    public void setSinger(String str) {
        this.singer = str;
    }

    public void setSongId(String str) {
        this.songId = str;
    }

    public void setSourcePlatform(int i) {
        this.sourcePlatform = i;
    }

    public void setStrongBeatUrl(UrlModel urlModel) {
        this.strongBeatUrl = urlModel;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(UrlModel urlModel) {
        this.playUrl = urlModel;
    }

    public void setUse(String str) {
        this.use = str;
    }

    public void setUserCount(int i) {
        this.userCount = i;
    }

    public void setVideoDuration(int i) {
        this.videoDuration = i;
    }

    public void setAuditionDuration(Integer num) {
        this.auditionDuration = num.intValue();
    }

    public void setShootDuration(Integer num) {
        this.shootDuration = num.intValue();
    }

    public void setCollectionType(CollectionType collectionType) {
        int i;
        this.collectionType = collectionType;
        Music music = this.music;
        if (music != null) {
            if (collectionType == CollectionType.NOT_COLLECTED) {
                i = 0;
            } else {
                i = 1;
            }
            music.setCollectStatus(i);
        }
    }
}
