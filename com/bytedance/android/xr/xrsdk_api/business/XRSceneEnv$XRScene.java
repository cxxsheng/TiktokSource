package com.bytedance.android.xr.xrsdk_api.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XRSceneEnv$XRScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XRSceneEnv$XRScene[] $VALUES;
    public static final XRSceneEnv$XRScene CAMERA;
    public static final XRSceneEnv$XRScene CUSTOM;
    public static final XRSceneEnv$XRScene DS_ALBUM;
    public static final XRSceneEnv$XRScene DS_SHOOT;
    public static final XRSceneEnv$XRScene DY_LIVE_ANCHOR;
    public static final XRSceneEnv$XRScene DY_LIVE_AUDIENCE;
    public static final XRSceneEnv$XRScene DY_LIVE_SHORT_VIDEO;
    public static final XRSceneEnv$XRScene DY_SHOOT;
    public static final XRSceneEnv$XRScene DY_VIDEO_DETAIL;
    public static final XRSceneEnv$XRScene DY_VIDEO_FEED;
    public static final XRSceneEnv$XRScene DY_XS;
    public static final XRSceneEnv$XRScene FORMAT;
    public static final XRSceneEnv$XRScene VIDEO;
    public final String desciption;

    public static EnumEntries<XRSceneEnv$XRScene> getEntries() {
        return $ENTRIES;
    }

    public final String getDesciption() {
        return this.desciption;
    }

    public static XRSceneEnv$XRScene[] values() {
        return (XRSceneEnv$XRScene[]) $VALUES.clone();
    }

    static {
        XRSceneEnv$XRScene xRSceneEnv$XRScene = new XRSceneEnv$XRScene("CUSTOM", 0, "普通场景");
        CUSTOM = xRSceneEnv$XRScene;
        XRSceneEnv$XRScene xRSceneEnv$XRScene2 = new XRSceneEnv$XRScene("VIDEO", 1, "通用的视频播放场景");
        VIDEO = xRSceneEnv$XRScene2;
        XRSceneEnv$XRScene xRSceneEnv$XRScene3 = new XRSceneEnv$XRScene("CAMERA", 2, "通用的拍摄场景");
        CAMERA = xRSceneEnv$XRScene3;
        XRSceneEnv$XRScene xRSceneEnv$XRScene4 = new XRSceneEnv$XRScene("DY_VIDEO_FEED", 3, "抖音feed页");
        DY_VIDEO_FEED = xRSceneEnv$XRScene4;
        XRSceneEnv$XRScene xRSceneEnv$XRScene5 = new XRSceneEnv$XRScene("DY_VIDEO_DETAIL", 4, "抖音视频详情页");
        DY_VIDEO_DETAIL = xRSceneEnv$XRScene5;
        XRSceneEnv$XRScene xRSceneEnv$XRScene6 = new XRSceneEnv$XRScene("DY_LIVE_AUDIENCE", 5, "直播观众端");
        DY_LIVE_AUDIENCE = xRSceneEnv$XRScene6;
        XRSceneEnv$XRScene xRSceneEnv$XRScene7 = new XRSceneEnv$XRScene("DY_LIVE_ANCHOR", 6, "直播主播端");
        DY_LIVE_ANCHOR = xRSceneEnv$XRScene7;
        XRSceneEnv$XRScene xRSceneEnv$XRScene8 = new XRSceneEnv$XRScene("DY_LIVE_SHORT_VIDEO", 7, "直播-一起刷feed");
        DY_LIVE_SHORT_VIDEO = xRSceneEnv$XRScene8;
        XRSceneEnv$XRScene xRSceneEnv$XRScene9 = new XRSceneEnv$XRScene("DY_XS", 8, "XS");
        DY_XS = xRSceneEnv$XRScene9;
        XRSceneEnv$XRScene xRSceneEnv$XRScene10 = new XRSceneEnv$XRScene("DY_SHOOT", 9, "抖音拍摄页");
        DY_SHOOT = xRSceneEnv$XRScene10;
        XRSceneEnv$XRScene xRSceneEnv$XRScene11 = new XRSceneEnv$XRScene("DS_SHOOT", 10, "多闪拍摄页");
        DS_SHOOT = xRSceneEnv$XRScene11;
        XRSceneEnv$XRScene xRSceneEnv$XRScene12 = new XRSceneEnv$XRScene("DS_ALBUM", 11, "多闪相册页");
        DS_ALBUM = xRSceneEnv$XRScene12;
        XRSceneEnv$XRScene xRSceneEnv$XRScene13 = new XRSceneEnv$XRScene("FORMAT", 12, "format互动空间");
        FORMAT = xRSceneEnv$XRScene13;
        XRSceneEnv$XRScene[] xRSceneEnv$XRSceneArr = {xRSceneEnv$XRScene, xRSceneEnv$XRScene2, xRSceneEnv$XRScene3, xRSceneEnv$XRScene4, xRSceneEnv$XRScene5, xRSceneEnv$XRScene6, xRSceneEnv$XRScene7, xRSceneEnv$XRScene8, xRSceneEnv$XRScene9, xRSceneEnv$XRScene10, xRSceneEnv$XRScene11, xRSceneEnv$XRScene12, xRSceneEnv$XRScene13};
        $VALUES = xRSceneEnv$XRSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xRSceneEnv$XRSceneArr);
    }

    public static XRSceneEnv$XRScene valueOf(String str) {
        return (XRSceneEnv$XRScene) Enum.valueOf(XRSceneEnv$XRScene.class, str);
    }

    public XRSceneEnv$XRScene(String str, int i, String str2) {
        this.desciption = str2;
    }
}
