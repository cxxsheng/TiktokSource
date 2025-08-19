package com.ss.android.ugc.aweme.music.pagedata;

import X.C1074700dxp;
import com.bytedance.android.page_params.base.BasePageData;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;

/* loaded from: classes22.dex */
public final class MusicDetailActivityData extends BasePageData {
    public static final C1074700dxp Companion = new Object() { // from class: X.0dxp
    };
    public String awemeId;
    public Music candidateMusic;
    public ChooseMusicRequest chooseMusicRequest;
    public String enterMethod;
    public Long enterTimestamp;
    public MusicModel mergedMusicModel;
    public String metaSongId;
    public String musicId;
    public String partnerMusicId;
    public String previousPage;
    public String searchParams;
    public String tickerIconType;
    public String ugId;
    public boolean useMergeMusic;

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final Music getCandidateMusic() {
        return this.candidateMusic;
    }

    public final ChooseMusicRequest getChooseMusicRequest() {
        return this.chooseMusicRequest;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Long getEnterTimestamp() {
        return this.enterTimestamp;
    }

    public final MusicModel getMergedMusicModel() {
        return this.mergedMusicModel;
    }

    public final String getMetaSongId() {
        return this.metaSongId;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getPartnerMusicId() {
        return this.partnerMusicId;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final String getTickerIconType() {
        return this.tickerIconType;
    }

    public final String getUgId() {
        return this.ugId;
    }

    public final boolean getUseMergeMusic() {
        return this.useMergeMusic;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setCandidateMusic(Music music) {
        this.candidateMusic = music;
    }

    public final void setChooseMusicRequest(ChooseMusicRequest chooseMusicRequest) {
        this.chooseMusicRequest = chooseMusicRequest;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setEnterTimestamp(Long l) {
        this.enterTimestamp = l;
    }

    public final void setMergedMusicModel(MusicModel musicModel) {
        this.mergedMusicModel = musicModel;
    }

    public final void setMetaSongId(String str) {
        this.metaSongId = str;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setPartnerMusicId(String str) {
        this.partnerMusicId = str;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public final void setSearchParams(String str) {
        this.searchParams = str;
    }

    public final void setTickerIconType(String str) {
        this.tickerIconType = str;
    }

    public final void setUgId(String str) {
        this.ugId = str;
    }

    public final void setUseMergeMusic(boolean z) {
        this.useMergeMusic = z;
    }
}
