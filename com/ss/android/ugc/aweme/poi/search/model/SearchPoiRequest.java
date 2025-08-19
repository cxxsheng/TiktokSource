package com.ss.android.ugc.aweme.poi.search.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SearchPoiRequest implements Serializable {
    public boolean autoRecommendation;
    public String awemeId;
    public String creationId;
    public boolean forceFinishLastRequest;
    public String hashtags;
    public boolean isTagSearchMode;
    public String keyword;
    public int poiAnchorTab;
    public int searchType;
    public String shootWay;
    public String topIdsByVideo;
    public String latitude = "";
    public String longitude = "";
    public String candidateLoc = "";
    public String lastSelectPoiId = "";

    public final boolean getAutoRecommendation() {
        return this.autoRecommendation;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getCandidateLoc() {
        return this.candidateLoc;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final boolean getForceFinishLastRequest() {
        return this.forceFinishLastRequest;
    }

    public final String getHashtags() {
        return this.hashtags;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final String getLastSelectPoiId() {
        return this.lastSelectPoiId;
    }

    public final String getLatitude() {
        return this.latitude;
    }

    public final String getLongitude() {
        return this.longitude;
    }

    public final int getPoiAnchorTab() {
        return this.poiAnchorTab;
    }

    public final int getSearchType() {
        return this.searchType;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final String getTopIdsByVideo() {
        return this.topIdsByVideo;
    }

    public final boolean isTagSearchMode() {
        return this.isTagSearchMode;
    }

    public final int getCurrentLoc() {
        if (this.searchType == 6) {
            return 0;
        }
        return 1;
    }

    public final void setAutoRecommendation(boolean z) {
        this.autoRecommendation = z;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setCandidateLoc(String str) {
        this.candidateLoc = str;
    }

    public final void setCreationId(String str) {
        this.creationId = str;
    }

    public final void setForceFinishLastRequest(boolean z) {
        this.forceFinishLastRequest = z;
    }

    public final void setHashtags(String str) {
        this.hashtags = str;
    }

    public final void setKeyword(String str) {
        this.keyword = str;
    }

    public final void setLatitude(String str) {
        this.latitude = str;
    }

    public final void setLongitude(String str) {
        this.longitude = str;
    }

    public final void setPoiAnchorTab(int i) {
        this.poiAnchorTab = i;
    }

    public final void setSearchType(int i) {
        this.searchType = i;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public final void setTagSearchMode(boolean z) {
        this.isTagSearchMode = z;
    }

    public final void setTopIdsByVideo(String str) {
        this.topIdsByVideo = str;
    }

    public final void setLastSelectPoiId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastSelectPoiId = str;
    }
}
