package com.ss.android.vesdk.internal.jni;

import com.ss.android.medialib.presenter.VEStickerRequestCallback;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.vesdk.listener.VEOnARTextBitmapCallback;
import com.ss.android.vesdk.listener.VEOnARTextCallback;

/* loaded from: classes30.dex */
public class TERecEffectControlJNI {
    public static native int handleEffectAudio(long j, long j2);

    public static native int nativeAnimateImagesToPreview(long j, String[] strArr, VEFrame[] vEFrameArr, boolean z);

    public static native int nativeCancelPreloadNodes(long j, long j2);

    public static native int[] nativeCheckComposerNodeExclusion(long j, String str, String str2, String str3, boolean z);

    public static native int[][] nativeCheckComposerNodesExclusion(long j, String[] strArr, String[] strArr2, String[] strArr3, boolean z);

    public static native void nativeDestroy(long j);

    public static native int nativeEnable34To916Ratio(long j, boolean z);

    public static native int nativeExportResource(long j, String str);

    public static native String nativeGetETData(long j, int i);

    public static native long[] nativeGetEffectFilterTime(long j, long j2);

    public static native long nativeGetEffectHandler(long j);

    public static native float nativeGetFilterIntensity(long j, String str);

    public static native float[] nativeGetFrameCostStatistics(long j);

    public static native int nativeGetPreloadNodesResult(long j, long j2);

    public static native String nativeGetResourceMultiViewTag(long j, String str);

    public static native int[] nativeGetStickerLagInfo(long j);

    public static native int nativeProcessEffectMessage(long j, int i, int i2, int i3, String str);

    public static native int nativeProcessSensorEvent(long j, long j2);

    public static native int nativeProcessSlamAction(long j, long j2);

    public static native int nativeResetETData(long j, int i);

    public static native int nativeResetFrameCostStatistics(long j);

    public static native int nativeSetBGMStatus(long j, int i);

    public static native void nativeSetEffectSettings(long j, long j2);

    public static native int nativeSetMusicNodes(long j, String str);

    public static native int nativeSetRenderCacheString(long j, String str, String str2);

    public static native int nativeSetRenderCacheTexture(long j, String str, String str2);

    public static native int nativeSetSafeArea(long j, int i, long j2);

    public static native int nativeSetStickerRequestCallback(long j, VEStickerRequestCallback vEStickerRequestCallback);

    public static native int nativeSetText2BmpTransformer(long j, VEOnARTextBitmapCallback vEOnARTextBitmapCallback);

    public static native int nativeUpdatePreloadNodes(long j, long j2);

    public static native int nativeUpdateRotation(long j, float f, float f2, float f3);

    public static native int processTouchEvent(long j, long j2);

    public static native int sendEffectMsg(long j, int i, long j2, long j3, String str);

    public static native int sendEffectMsgWithData(long j, long j2);

    public static native int setARCoreParam(long j, boolean z);

    public static native int setAgeMakeupState(long j, boolean z);

    public static native int setClientState(long j, int i);

    public static native int setComposerAction(long j, long j2);

    public static native int slamGetTextLimitCount(long j);

    public static native void slamTextParagraphCallback(long j, VEOnARTextCallback vEOnARTextCallback);

    public static native int switchEffect(long j, long j2);
}
