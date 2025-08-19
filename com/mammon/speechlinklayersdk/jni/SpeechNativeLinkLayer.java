package com.mammon.speechlinklayersdk.jni;

import com.GlobalProxyLancet;
import com.mammon.audiosdk.SAMICore;
import com.mammon.speechaudiosdk.jni.structures.SpeechNativeBlock;
import com.mammon.speechaudiosdk.jni.structures.SpeechNativeProperty;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes47.dex */
public class SpeechNativeLinkLayer {
    private native long Native_SpeechCreateHandle(int i, Object obj, int[] iArr);

    private native int Native_SpeechDestroyHandle(long j);

    private native int Native_SpeechGetProperty(long j, int i, SpeechNativeProperty speechNativeProperty);

    private native int Native_SpeechProcess(long j, SpeechNativeBlock speechNativeBlock, SpeechNativeBlock speechNativeBlock2);

    private native int Native_SpeechSetProperty(long j, SpeechNativeProperty speechNativeProperty);

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("audioeffect");
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public SpeechNativeLinkLayer() {
        new SAMICore();
        new ReentrantReadWriteLock();
    }
}
