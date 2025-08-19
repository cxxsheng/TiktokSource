package com.bytedance.classroom.hostapi.dependency.video;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public interface IHostVideoPlayerListener {

    public static final class DefaultImpls {
        public static void onVideoRenderStart(IHostVideoPlayerListener iHostVideoPlayerListener, String str, FirstFrameEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
        }
    }

    void K1(String str);

    void L1(String str);

    void LIZ(long j, long j2, String str);

    void M1(String str);

    void N1(String str);

    void O1(String str);

    void P1(String str);

    void Q1(String str, IEPVideoResolution iEPVideoResolution, int i);

    void R1(String str);

    void S1(int i, int i2);

    void T1(Integer num, String str, String str2);

    void onBufferedPercent(String str, long j, int i);

    void onBuffering(String str, boolean z);

    void onSeekEnd(String str, boolean z);

    void onSeekStart(String str, int i, float f);

    void onVideoRenderStart(String str, FirstFrameEvent firstFrameEvent);
}
