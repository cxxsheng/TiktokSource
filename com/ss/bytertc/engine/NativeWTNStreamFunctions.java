package com.ss.bytertc.engine;

import android.view.Surface;
import android.view.View;
import com.ss.bytertc.engine.handler.NativeWTNStreamEventHandler;
import com.ss.bytertc.engine.video.IVideoSink;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class NativeWTNStreamFunctions {
    public static native void nativeDestroy(long j);

    public static native void nativeEnableWTNRemoteAudioFrameCallback(long j, boolean z);

    public static native int nativeMuteWTNLocalAudio(long j, String str, boolean z);

    public static native int nativeMuteWTNLocalVideo(long j, String str, boolean z);

    public static native int nativeMuteWTNRemoteAudio(long j, String str, boolean z);

    public static native int nativeMuteWTNRemoteVideo(long j, String str, boolean z);

    public static native int nativeRegisterWTNAudioFrameObserver(long j, IWTNAudioFrameObserver iWTNAudioFrameObserver);

    public static native void nativeReleaseWTNStreamEventHandler(long j);

    public static native int nativeSendPublicStreamSEIMessage(long j, String str, int i, byte[] bArr, int i2);

    public static native int nativeSetWTNRemoteAudioPlaybackVolume(long j, String str, int i);

    public static native int nativeSetWTNRemoteVideoCanvas(long j, String str, View view, Surface surface, int i, int i2, int i3);

    public static native int nativeSetWTNRemoteVideoRenderColorFilter(long j, String str, ByteBuffer byteBuffer, int i, int i2, float f);

    public static native int nativeSetWTNRemoteVideoSink(long j, String str, IVideoSink iVideoSink, int i, int i2, int i3, int i4);

    public static native long nativeSetWTNStreamEventHandler(long j, NativeWTNStreamEventHandler nativeWTNStreamEventHandler);

    public static native int nativeStartPlayWTN(long j, String str, String str2, boolean z, boolean z2);

    public static native int nativeStartPushWTN(long j, String str, String str2, boolean z, boolean z2);

    public static native int nativeStopPlayWTN(long j, String str);

    public static native int nativeStopPushWTN(long j, String str);
}
