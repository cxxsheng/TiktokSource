package com.bytedance.android.livesdkapi.roomplayer;

/* loaded from: classes16.dex */
public interface IVideoEffectControl {
    void appendComposerNodes(String[] strArr, String[] strArr2, ComposerResult composerResult);

    String[] getComposerNodePaths();

    String getEffectTrackData(int i);

    boolean isEffectInited();

    boolean isEffectUsed(int i);

    void releaseEffect();

    void removeComposerNodes(String[] strArr, ComposerResult composerResult);

    void sendMessage(int i, int i2, int i3, String str);

    void setComposerNodes(String[] strArr, String[] strArr2, ComposerResult composerResult);

    void setRenderCacheStringValue(String str, String str2);

    void setupWithConfig(VideoEffectInitConfig videoEffectInitConfig);
}
