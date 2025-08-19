package com.ss.android.ugc.aweme.dsp.common.api.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.dsp.collect.MixCollectionInfo;
import java.util.ArrayList;

/* loaded from: classes42.dex */
public final class MusicMixedCollectionsResponse extends BaseResponse {

    @SerializedName("ai_cursor")
    public Long aiCursor;

    @SerializedName("ai_has_more")
    public Boolean aiHasMore;

    @SerializedName("ai_playlists")
    public ArrayList<MixCollectionInfo> aiList;

    @SerializedName("ai_total_count")
    public Long aiTotalCount;

    @SerializedName("cursor")
    public Long collectedCursor;

    @SerializedName("has_more")
    public Boolean collectedHasMore;

    @SerializedName("mixed_collections")
    public ArrayList<MixCollectionInfo> collectedList;

    @SerializedName("total_count")
    public Long collectedTotalCount;

    @SerializedName("my_cursor")
    public Long createdCursor;

    @SerializedName("my_has_more")
    public Boolean createdHasMore;

    @SerializedName("my_playlists")
    public ArrayList<MixCollectionInfo> createdList;

    @SerializedName("my_total_count")
    public Long createdTotalCount;

    @SerializedName("mix_has_more")
    public Boolean mixedHasMore;

    @SerializedName("mixed_playlist")
    public ArrayList<MixCollectionInfo> mixedPlaylist;

    @SerializedName("mix_total_count")
    public Integer mixedTotalCount;

    public final Long getAiCursor() {
        return this.aiCursor;
    }

    public final Boolean getAiHasMore() {
        return this.aiHasMore;
    }

    public final ArrayList<MixCollectionInfo> getAiList() {
        return this.aiList;
    }

    public final Long getAiTotalCount() {
        return this.aiTotalCount;
    }

    public final Long getCollectedCursor() {
        return this.collectedCursor;
    }

    public final Boolean getCollectedHasMore() {
        return this.collectedHasMore;
    }

    public final ArrayList<MixCollectionInfo> getCollectedList() {
        return this.collectedList;
    }

    public final Long getCollectedTotalCount() {
        return this.collectedTotalCount;
    }

    public final Long getCreatedCursor() {
        return this.createdCursor;
    }

    public final Boolean getCreatedHasMore() {
        return this.createdHasMore;
    }

    public final ArrayList<MixCollectionInfo> getCreatedList() {
        return this.createdList;
    }

    public final Long getCreatedTotalCount() {
        return this.createdTotalCount;
    }

    public final Boolean getMixedHasMore() {
        return this.mixedHasMore;
    }

    public final ArrayList<MixCollectionInfo> getMixedPlaylist() {
        return this.mixedPlaylist;
    }

    public final Integer getMixedTotalCount() {
        return this.mixedTotalCount;
    }

    public final void setAiCursor(Long l) {
        this.aiCursor = l;
    }

    public final void setAiHasMore(Boolean bool) {
        this.aiHasMore = bool;
    }

    public final void setAiList(ArrayList<MixCollectionInfo> arrayList) {
        this.aiList = arrayList;
    }

    public final void setAiTotalCount(Long l) {
        this.aiTotalCount = l;
    }

    public final void setCollectedCursor(Long l) {
        this.collectedCursor = l;
    }

    public final void setCollectedHasMore(Boolean bool) {
        this.collectedHasMore = bool;
    }

    public final void setCollectedList(ArrayList<MixCollectionInfo> arrayList) {
        this.collectedList = arrayList;
    }

    public final void setCollectedTotalCount(Long l) {
        this.collectedTotalCount = l;
    }

    public final void setCreatedCursor(Long l) {
        this.createdCursor = l;
    }

    public final void setCreatedHasMore(Boolean bool) {
        this.createdHasMore = bool;
    }

    public final void setCreatedList(ArrayList<MixCollectionInfo> arrayList) {
        this.createdList = arrayList;
    }

    public final void setCreatedTotalCount(Long l) {
        this.createdTotalCount = l;
    }

    public final void setMixedHasMore(Boolean bool) {
        this.mixedHasMore = bool;
    }

    public final void setMixedPlaylist(ArrayList<MixCollectionInfo> arrayList) {
        this.mixedPlaylist = arrayList;
    }

    public final void setMixedTotalCount(Integer num) {
        this.mixedTotalCount = num;
    }
}
