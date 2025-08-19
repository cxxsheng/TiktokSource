package com.bytedance.android.livesdkapi.feed.manager;

import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.livesdkapi.model.SeiAppData;

/* loaded from: classes16.dex */
public interface IInteractFeedViewListener {
    void onKtvVideoStateChange(VideoStateSeiData videoStateSeiData);

    void onSeiUpdateRaw(String str);

    void updateSceneByVer(SeiAppData seiAppData);
}
