package com.minigame.merge.miniapp.ad.model;

import com.bytedance.ugc.glue.monitor.UGCMonitor;

/* loaded from: classes40.dex */
public enum AdType {
    APP_BANNER("banner"),
    APP_FEED("banner"),
    APP_EXCITING_VIDEO(UGCMonitor.TYPE_VIDEO),
    APP_VIDEO_PATCH_AD_PRE("preRollAd"),
    APP_VIDEO_PATCH_AD_POST("postRollAd"),
    APP_INTERSTITIAL("interstitial"),
    GAME_BANNER("banner"),
    GAME_EXCITING_VIDEO(UGCMonitor.TYPE_VIDEO),
    GAME_INTERSTITIAL("interstitial"),
    GAME_ECOMMERCE("emall");

    public String strType;

    public String getStrType() {
        return this.strType;
    }

    AdType(String str) {
        this.strType = str;
    }
}
