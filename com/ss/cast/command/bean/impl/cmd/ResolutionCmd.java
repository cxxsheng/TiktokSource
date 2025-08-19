package com.ss.cast.command.bean.impl.cmd;

import com.byted.cast.common.bean.Resolution;
import com.ss.cast.command.bean.api.Cmd;

/* loaded from: classes43.dex */
public class ResolutionCmd extends Cmd {
    public String resolution;
    public int resolutionMode;
    public String url;
    public String urlType;

    public ResolutionCmd(Resolution resolution) {
        super("SetResolution");
        this.urlType = resolution.getUrlType();
        this.resolution = resolution.getResolution();
        this.url = resolution.getUrl();
        this.resolutionMode = resolution.getResolutionMode();
    }
}
