package com.bytedance.velivepusher.app;

import android.content.res.AssetManager;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface VeLiveVideoEffectManagerExt {

    /* loaded from: classes49.dex */
    public interface VeLiveEffectListener {
        void LIZ();

        void LIZIZ();

        void LIZJ();

        void LIZLLL();
    }

    void appendComposeNodesWithTags(String[] strArr, int i, String[] strArr2);

    void configEffect(JSONObject jSONObject, String str, int i, int i2, String str2, String str3, String str4, AssetManager assetManager, Object obj);

    void enableMockFace(boolean z);

    void processDoubleClickEvent(float f, float f2);

    void processLongPressEvent(float f, float f2);

    void processPanEvent(float f, float f2, float f3, float f4, float f5);

    void processRotationEvent(float f, float f2);

    void processScaleEvent(float f, float f2);

    void processTouchDownEvent(float f, float f2, int i);

    void processTouchEvent(float f, float f2);

    void processTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2);

    void processTouchUpEvent(float f, float f2, int i);

    void release();

    /* synthetic */ int removeComposeNodes(String[] strArr);

    int replaceComposeNodesWithTags(String[] strArr, int i, String[] strArr2, int i2, String[] strArr3);

    int sendEffectMsg(int i, int i2, int i3, String str);

    void setComposeNodesWithTags(String[] strArr, int i, String[] strArr2);

    void setCustomEffect(String str, String str2);

    /* synthetic */ void setEnable(boolean z, VeLivePusherDef$VeLiveVideoEffectCallback veLivePusherDef$VeLiveVideoEffectCallback);

    void setVeLiveEffectListener(VeLiveEffectListener veLiveEffectListener);

    /* synthetic */ int updateComposerNodeIntensity(String str, String str2, float f);
}
