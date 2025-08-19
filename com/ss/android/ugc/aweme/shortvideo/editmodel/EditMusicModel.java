package com.ss.android.ugc.aweme.shortvideo.editmodel;

import com.ss.android.ugc.aweme.creative.CreativeSuppressCheck;
import com.ss.ugc.aweme.creative.MusicModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditMusicModel extends MusicModel {

    @CreativeSuppressCheck
    public String aiMusicLogPbImprId;

    @CreativeSuppressCheck
    public int comFrom;

    @CreativeSuppressCheck
    public boolean hasMusicSticker;

    @CreativeSuppressCheck
    public int hotMusicFetchType;

    @CreativeSuppressCheck
    public boolean isLazyGetStreamMusicUrl;

    @CreativeSuppressCheck
    public int mMusicIsChorus;

    @CreativeSuppressCheck
    public int mMusicRecType;

    @CreativeSuppressCheck
    public int mMusicShowRank;

    @CreativeSuppressCheck
    public double musicChorusStartProb;

    @CreativeSuppressCheck
    public int musicRecTypeAutoLoad;

    @CreativeSuppressCheck
    public String musicSelectedFrom;

    @CreativeSuppressCheck
    public int musicUsageConfirmation;

    @CreativeSuppressCheck
    public int presetMusicSource;

    public static /* synthetic */ void getPresetMusicSource$annotations() {
    }

    public final String getAiMusicLogPbImprId() {
        return this.aiMusicLogPbImprId;
    }

    public final int getComFrom() {
        return this.comFrom;
    }

    public final boolean getHasMusicSticker() {
        return this.hasMusicSticker;
    }

    public final int getHotMusicFetchType() {
        return this.hotMusicFetchType;
    }

    public final int getMMusicIsChorus() {
        return this.mMusicIsChorus;
    }

    public final int getMMusicRecType() {
        return this.mMusicRecType;
    }

    public final int getMMusicShowRank() {
        return this.mMusicShowRank;
    }

    public final double getMusicChorusStartProb() {
        return this.musicChorusStartProb;
    }

    public final int getMusicRecTypeAutoLoad() {
        return this.musicRecTypeAutoLoad;
    }

    public final String getMusicSelectedFrom() {
        return this.musicSelectedFrom;
    }

    public final int getMusicUsageConfirmation() {
        return this.musicUsageConfirmation;
    }

    public final int getPresetMusicSource() {
        return this.presetMusicSource;
    }

    public final boolean isLazyGetStreamMusicUrl() {
        return this.isLazyGetStreamMusicUrl;
    }

    public EditMusicModel() {
        super(null, null, false, null, 1.0d, false, null, null, false, null, null, 0, new ArrayList(), false, null, 0, null, null, null, false, 0, false, null, 1.0d, false, false, null, null, false, false, false, false, null, null, null, null);
        this.musicSelectedFrom = "";
        this.mMusicRecType = -1;
        this.musicRecTypeAutoLoad = -1;
        this.aiMusicLogPbImprId = "";
        this.presetMusicSource = -1;
    }

    public final void setAiMusicLogPbImprId(String str) {
        this.aiMusicLogPbImprId = str;
    }

    public final void setComFrom(int i) {
        this.comFrom = i;
    }

    public final void setHasMusicSticker(boolean z) {
        this.hasMusicSticker = z;
    }

    public final void setHotMusicFetchType(int i) {
        this.hotMusicFetchType = i;
    }

    public final void setLazyGetStreamMusicUrl(boolean z) {
        this.isLazyGetStreamMusicUrl = z;
    }

    public final void setMMusicIsChorus(int i) {
        this.mMusicIsChorus = i;
    }

    public final void setMMusicRecType(int i) {
        this.mMusicRecType = i;
    }

    public final void setMMusicShowRank(int i) {
        this.mMusicShowRank = i;
    }

    public final void setMusicChorusStartProb(double d) {
        this.musicChorusStartProb = d;
    }

    public final void setMusicRecTypeAutoLoad(int i) {
        this.musicRecTypeAutoLoad = i;
    }

    public final void setMusicUsageConfirmation(int i) {
        this.musicUsageConfirmation = i;
    }

    public final void setPresetMusicSource(int i) {
        this.presetMusicSource = i;
    }

    public final void setMusicSelectedFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.musicSelectedFrom = str;
    }
}
