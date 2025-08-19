package com.bytedance.minigame.merge.app.minigame.basic.volume;

import com.bytedance.bdp.appbase.context.BdpAppContext;

/* loaded from: classes4.dex */
public interface IVolController {
    void adjustCallVolume(byte b);

    void adjustMusicVolume(byte b);

    int getCallVolume();

    int getCallVolumeMax();

    int getCallVolumeMin();

    BdpAppContext getContext();

    int getMusicVolume();

    int getMusicVolumeMax();

    int getMusicVolumeMin();

    void onAppReady();

    void onWindowFocusChanged(boolean z);

    void setCallVolume(int i);

    void setMusicVolume(int i);
}
