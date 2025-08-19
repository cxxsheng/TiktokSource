package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes33.dex */
public final class FeedAdPreloadData implements Serializable, Parcelable {
    public static final Parcelable.Creator<FeedAdPreloadData> CREATOR = new C445510HSg(FeedAdPreloadData.class);

    @SerializedName("alpha_video_resources")
    public List<AlphaVideoPlayable> alphaVideoResource;

    @SerializedName("aweme_channel_names")
    public List<String> awemeChannelNames;

    @SerializedName("channel_names")
    public List<String> channelNames;

    @SerializedName("alpha_video_real_fullscreen")
    public boolean isRealFullScreen;

    @SerializedName("preload_webp_resource")
    public List<String> preloadWebpResource;

    @SerializedName("transition_egg_info")
    public TransitionEggInfo transitionEggInfo;

    @SerializedName("transition_eggs")
    public List<TransitionEggMore> transitionEggMore;

    @SerializedName("video_model_map")
    public Map<String, String> videoModelMap;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.channelNames);
        parcel.writeStringList(this.preloadWebpResource);
        parcel.writeStringList(this.awemeChannelNames);
        parcel.writeParcelable(this.transitionEggInfo, i);
        parcel.writeTypedList(this.transitionEggMore);
        parcel.writeTypedList(this.alphaVideoResource);
        parcel.writeByte(this.isRealFullScreen ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.videoModelMap);
    }

    public FeedAdPreloadData() {
    }

    public final List<AlphaVideoPlayable> getAlphaVideoResource() {
        return this.alphaVideoResource;
    }

    public final List<String> getAwemeChannelNames() {
        return this.awemeChannelNames;
    }

    public final List<String> getChannelNames() {
        return this.channelNames;
    }

    public final List<String> getPreloadWebpResource() {
        return this.preloadWebpResource;
    }

    public final TransitionEggInfo getTransitionEggInfo() {
        return this.transitionEggInfo;
    }

    public final List<TransitionEggMore> getTransitionEggMore() {
        return this.transitionEggMore;
    }

    public final Map<String, String> getVideoModelMap() {
        return this.videoModelMap;
    }

    public final boolean isRealFullScreen() {
        return this.isRealFullScreen;
    }

    public final void setAlphaVideoResource(List<AlphaVideoPlayable> list) {
        this.alphaVideoResource = list;
    }

    public final void setAwemeChannelNames(List<String> list) {
        this.awemeChannelNames = list;
    }

    public final void setChannelNames(List<String> list) {
        this.channelNames = list;
    }

    public final void setPreloadWebpResource(List<String> list) {
        this.preloadWebpResource = list;
    }

    public final void setRealFullScreen(boolean z) {
        this.isRealFullScreen = z;
    }

    public final void setTransitionEggInfo(TransitionEggInfo transitionEggInfo) {
        this.transitionEggInfo = transitionEggInfo;
    }

    public final void setTransitionEggMore(List<TransitionEggMore> list) {
        this.transitionEggMore = list;
    }

    public final void setVideoModelMap(Map<String, String> map) {
        this.videoModelMap = map;
    }

    public FeedAdPreloadData(Parcel parcel) {
        boolean z;
        this.channelNames = parcel.createStringArrayList();
        this.preloadWebpResource = parcel.createStringArrayList();
        this.awemeChannelNames = parcel.createStringArrayList();
        this.transitionEggInfo = (TransitionEggInfo) parcel.readParcelable(TransitionEggInfo.class.getClassLoader());
        this.transitionEggMore = parcel.createTypedArrayList(TransitionEggMore.CREATOR);
        this.alphaVideoResource = parcel.createTypedArrayList(AlphaVideoPlayable.CREATOR);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isRealFullScreen = z;
        this.videoModelMap = parcel.readHashMap(FeedAdPreloadData.class.getClassLoader());
    }
}
