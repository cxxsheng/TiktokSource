package com.bytedance.android.xr.xrsdk_api.business;

/* loaded from: classes31.dex */
public interface IXrAudioPlayerAbility {
    void pauseAllEffects();

    void pauseEffect(int i);

    void playEffect(int i, String str, boolean z, int i2, int i3);

    void preloadEffect(int i, String str);

    void resumeAllEffects();

    void resumeEffect(int i);

    void setEffectVolume(int i);

    void stopAllEffects();

    void stopEffect(int i);

    void unloadEffect(int i);
}
