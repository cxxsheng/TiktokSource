package com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed;

import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAlbumDetailFeedParam extends DetailFeedParam {
    public int fakeAlbumType;
    public String minorAlbumId;
    public String minorAlbumTitle;
    public String teenAlbumAnchorId;
    public int teenAlbumAnchorIndex;
    public long teenAlbumAnchorProgress;
    public String teenAlbumChannelId;
    public String teenAlbumChannelName;
    public int teenAlbumCount;
    public String teenAlbumIndexId;
    public String teenAlbumIndexName;
    public String teenModePartner = "";

    public final int getFakeAlbumType() {
        return this.fakeAlbumType;
    }

    public final String getMinorAlbumId() {
        return this.minorAlbumId;
    }

    public final String getMinorAlbumTitle() {
        return this.minorAlbumTitle;
    }

    public final String getTeenAlbumAnchorId() {
        return this.teenAlbumAnchorId;
    }

    public final int getTeenAlbumAnchorIndex() {
        return this.teenAlbumAnchorIndex;
    }

    public final long getTeenAlbumAnchorProgress() {
        return this.teenAlbumAnchorProgress;
    }

    public final String getTeenAlbumChannelId() {
        return this.teenAlbumChannelId;
    }

    public final String getTeenAlbumChannelName() {
        return this.teenAlbumChannelName;
    }

    public final int getTeenAlbumCount() {
        return this.teenAlbumCount;
    }

    public final String getTeenAlbumIndexId() {
        return this.teenAlbumIndexId;
    }

    public final String getTeenAlbumIndexName() {
        return this.teenAlbumIndexName;
    }

    public final String getTeenModePartner() {
        return this.teenModePartner;
    }

    public final void setFakeAlbumType(int i) {
        this.fakeAlbumType = i;
    }

    public final void setMinorAlbumId(String str) {
        this.minorAlbumId = str;
    }

    public final void setMinorAlbumTitle(String str) {
        this.minorAlbumTitle = str;
    }

    public final void setTeenAlbumAnchorId(String str) {
        this.teenAlbumAnchorId = str;
    }

    public final void setTeenAlbumAnchorIndex(int i) {
        this.teenAlbumAnchorIndex = i;
    }

    public final void setTeenAlbumAnchorProgress(long j) {
        this.teenAlbumAnchorProgress = j;
    }

    public final void setTeenAlbumChannelId(String str) {
        this.teenAlbumChannelId = str;
    }

    public final void setTeenAlbumChannelName(String str) {
        this.teenAlbumChannelName = str;
    }

    public final void setTeenAlbumCount(int i) {
        this.teenAlbumCount = i;
    }

    public final void setTeenAlbumIndexId(String str) {
        this.teenAlbumIndexId = str;
    }

    public final void setTeenAlbumIndexName(String str) {
        this.teenAlbumIndexName = str;
    }

    public final void setTeenModePartner(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.teenModePartner = str;
    }
}
