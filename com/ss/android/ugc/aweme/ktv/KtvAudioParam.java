package com.ss.android.ugc.aweme.ktv;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class KtvAudioParam implements Serializable {

    @SerializedName("play_url_duration")
    public int duration;

    @SerializedName("volume_loudness")
    public double loudness;

    @SerializedName("volume_peak")
    public double peak;

    @SerializedName("play_url_start")
    public int playStart;

    @SerializedName("play_url")
    public UrlModel playUrl;

    @SerializedName("play_time_list")
    public List<AudioInterval> timeList = new ArrayList();

    @SerializedName("audio_track_index")
    public int audioTrackIndex = -1;

    @SerializedName("audio_uuid")
    public String audioTrackUuid = "";

    @SerializedName("volume_filter_index_list")
    public List<Pair<Integer, Boolean>> volumeFilters = new ArrayList();

    @SerializedName("volume_filter_uuid_list")
    public List<Pair<String, Boolean>> volumeFiltersNLE = new ArrayList();

    @SerializedName("balance_filter_index")
    public int balanceFilter = -1;

    @SerializedName("enable_audio_track")
    public boolean enableAudioTrack = true;

    @SerializedName("volume")
    public float volume = 0.5f;

    public final int getAudioTrackIndex() {
        return this.audioTrackIndex;
    }

    public final String getAudioTrackUuid() {
        return this.audioTrackUuid;
    }

    public final int getBalanceFilter() {
        return this.balanceFilter;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final boolean getEnableAudioTrack() {
        return this.enableAudioTrack;
    }

    public final double getLoudness() {
        return this.loudness;
    }

    public final double getPeak() {
        return this.peak;
    }

    public final int getPlayStart() {
        return this.playStart;
    }

    public final UrlModel getPlayUrl() {
        return this.playUrl;
    }

    public final List<AudioInterval> getTimeList() {
        return this.timeList;
    }

    public final float getVolume() {
        return this.volume;
    }

    public final List<Pair<Integer, Boolean>> getVolumeFilters() {
        return this.volumeFilters;
    }

    public final List<Pair<String, Boolean>> getVolumeFiltersNLE() {
        return this.volumeFiltersNLE;
    }

    public final void setAudioTrackIndex(int i) {
        this.audioTrackIndex = i;
    }

    public final void setBalanceFilter(int i) {
        this.balanceFilter = i;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setEnableAudioTrack(boolean z) {
        this.enableAudioTrack = z;
    }

    public final void setLoudness(double d) {
        this.loudness = d;
    }

    public final void setPeak(double d) {
        this.peak = d;
    }

    public final void setPlayStart(int i) {
        this.playStart = i;
    }

    public final void setPlayUrl(UrlModel urlModel) {
        this.playUrl = urlModel;
    }

    public final void setVolume(float f) {
        this.volume = f;
    }

    public final void setAudioTrackUuid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.audioTrackUuid = str;
    }

    public final void setTimeList(List<AudioInterval> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.timeList = list;
    }

    public final void setVolumeFilters(List<Pair<Integer, Boolean>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.volumeFilters = list;
    }

    public final void setVolumeFiltersNLE(List<Pair<String, Boolean>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.volumeFiltersNLE = list;
    }
}
