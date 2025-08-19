package com.ss.ugc.effectplatform.model.net;

import java.io.Serializable;

/* loaded from: classes53.dex */
public final class VideoControlStruct implements Serializable {
    public Boolean AllowDownload;
    public Boolean AllowDuet;
    public Boolean AllowDynamicWallpaper;
    public Boolean AllowReact;
    public Boolean AllowStitch;
    public Boolean AllowUseMusic;
    public Integer DownloadSetting;
    public Integer DraftProgressBar;
    public Boolean HideDouplus;
    public Boolean HideDownload;
    public Integer PreventDownloadType;
    public Integer ShareType;
    public Integer ShowProgressBar;
    public Integer TimerStatus;

    public VideoControlStruct() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public VideoControlStruct(Boolean bool, Boolean bool2, Boolean bool3, Integer num, Integer num2, Integer num3, Integer num4, Boolean bool4, Integer num5, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Integer num6) {
        this.AllowDownload = bool;
        this.AllowDuet = bool2;
        this.AllowReact = bool3;
        this.DraftProgressBar = num;
        this.ShareType = num2;
        this.ShowProgressBar = num3;
        this.PreventDownloadType = num4;
        this.AllowDynamicWallpaper = bool4;
        this.TimerStatus = num5;
        this.AllowUseMusic = bool5;
        this.HideDownload = bool6;
        this.HideDouplus = bool7;
        this.AllowStitch = bool8;
        this.DownloadSetting = num6;
    }
}
