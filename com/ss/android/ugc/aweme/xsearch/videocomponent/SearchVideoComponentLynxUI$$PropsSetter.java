package com.ss.android.ugc.aweme.xsearch.videocomponent;

import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI$$PropsSetter;

/* loaded from: classes15.dex */
public class SearchVideoComponentLynxUI$$PropsSetter extends PreloadedLynxUI$$PropsSetter {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public final void setProperty(LynxBaseUI lynxBaseUI, String str, StylesDiffMap stylesDiffMap) throws NumberFormatException {
        SearchVideoComponentLynxUI searchVideoComponentLynxUI = (SearchVideoComponentLynxUI) lynxBaseUI;
        str.getClass();
        switch (str.hashCode()) {
            case -1895909857:
                if (str.equals("showguide")) {
                    searchVideoComponentLynxUI.setGuide(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -1489589134:
                if (str.equals("objectfit")) {
                    searchVideoComponentLynxUI.setObjectFit(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -1344928661:
                if (str.equals("awemeindex")) {
                    searchVideoComponentLynxUI.setAwemeIndex(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case -982450867:
                if (str.equals("poster")) {
                    searchVideoComponentLynxUI.setPoster(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -934531685:
                if (str.equals("repeat")) {
                    searchVideoComponentLynxUI.setRepeat(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case -894681731:
                if (str.equals("__control")) {
                    searchVideoComponentLynxUI.setControl(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case -433477731:
                if (str.equals("cachekey")) {
                    searchVideoComponentLynxUI.setCacheKey(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 93227207:
                if (str.equals("aweme")) {
                    searchVideoComponentLynxUI.setAweme(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 104264043:
                if (str.equals("muted")) {
                    searchVideoComponentLynxUI.setMuted(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 153764844:
                if (str.equals("watchedmonitor")) {
                    searchVideoComponentLynxUI.setWatchedMonitor(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 607797809:
                if (str.equals("sessionid")) {
                    searchVideoComponentLynxUI.setSessionId(stylesDiffMap.getString(str));
                    return;
                }
                break;
            case 1355420059:
                if (str.equals("playbackRate")) {
                    searchVideoComponentLynxUI.setPlaybackRate(stylesDiffMap.getFloat(str, 0.0f));
                    return;
                }
                break;
            case 1439562083:
                if (str.equals("autoplay")) {
                    searchVideoComponentLynxUI.setAutoPlay(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1635795881:
                if (str.equals("showprogressbar")) {
                    searchVideoComponentLynxUI.setProgressBar(stylesDiffMap.getBoolean(str, false));
                    return;
                }
                break;
            case 1706903079:
                if (str.equals("componentdata")) {
                    searchVideoComponentLynxUI.setComponentData(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 2019384140:
                if (str.equals("logextra")) {
                    searchVideoComponentLynxUI.setLogExtra(stylesDiffMap.getMap(str));
                    return;
                }
                break;
            case 2079481874:
                if (str.equals("btm_info")) {
                    searchVideoComponentLynxUI.setBtmInfo(stylesDiffMap.getMap(str));
                    return;
                }
                break;
        }
        super.setProperty(lynxBaseUI, str, stylesDiffMap);
    }
}
