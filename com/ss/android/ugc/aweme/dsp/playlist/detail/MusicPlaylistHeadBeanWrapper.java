package com.ss.android.ugc.aweme.dsp.playlist.detail;

import com.ss.android.ugc.aweme.apibean.BannerStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicPlaylistHeadBeanWrapper extends MusicPlaylistWrapper {
    public BannerStruct bannerData;
    public boolean isShowCreatePlaylistVideoEntrance;
    public String itemId;
    public String playlistId;
    public boolean shootingButtonShownLogged;
    public Long userPlaylistNum;

    public final BannerStruct getBannerData() {
        return this.bannerData;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getPlaylistId() {
        return this.playlistId;
    }

    public final boolean getShootingButtonShownLogged() {
        return this.shootingButtonShownLogged;
    }

    public final Long getUserPlaylistNum() {
        return this.userPlaylistNum;
    }

    public final boolean isShowCreatePlaylistVideoEntrance() {
        return this.isShowCreatePlaylistVideoEntrance;
    }

    public MusicPlaylistHeadBeanWrapper() {
        setItemType(MusicPlaylistDetailItemType.ITEM_HEAD);
        this.itemId = "";
        this.playlistId = "";
    }

    public final void setBannerData(BannerStruct bannerStruct) {
        this.bannerData = bannerStruct;
    }

    public final void setShootingButtonShownLogged(boolean z) {
        this.shootingButtonShownLogged = z;
    }

    public final void setShowCreatePlaylistVideoEntrance(boolean z) {
        this.isShowCreatePlaylistVideoEntrance = z;
    }

    public final void setUserPlaylistNum(Long l) {
        this.userPlaylistNum = l;
    }

    public final void setItemId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemId = str;
    }

    public final void setPlaylistId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.playlistId = str;
    }
}
