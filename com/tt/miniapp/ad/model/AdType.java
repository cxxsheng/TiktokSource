package com.tt.miniapp.ad.model;

import com.bytedance.ugc.glue.monitor.UGCMonitor;

/* loaded from: classes40.dex */
public enum AdType {
    APP_BANNER("banner"),
    APP_FEED("feed"),
    APP_PANGLE_BANNER("pangleBanner"),
    APP_DRAW_AD("draw"),
    APP_EXCITING_VIDEO(UGCMonitor.TYPE_VIDEO),
    APP_VIDEO_PATCH_AD_PRE("preRollAd"),
    APP_VIDEO_PATCH_AD_POST("postRollAd"),
    APP_INTERSTITIAL("interstitial"),
    APP_OPEN_SCREEN("openScreen"),
    APP_FLOW_AD("readStream"),
    APP_FLOW_AD_FORCE("readStreamForce");

    public String strType;

    public String getStrType() {
        return this.strType;
    }

    AdType(String str) {
        this.strType = str;
    }
}
