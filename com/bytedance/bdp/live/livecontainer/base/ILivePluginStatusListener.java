package com.bytedance.bdp.live.livecontainer.base;

/* loaded from: classes48.dex */
public interface ILivePluginStatusListener {
    void onDownLoadSuccess(String str);

    void onDownloadingProgress(String str, int i);

    void onFail(String str, String str2);

    void onFirstFrame();

    void onFloatViewFirstFrame();

    void onLoadSuccess(String str, ILivePluginInstance iLivePluginInstance);

    void onScreenStateChange(int i);
}
