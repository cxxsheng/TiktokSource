package com.ss.videoarch.liveplayer.config;

import X.C434440Gtz;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.videoarch.liveplayer.config.PlayerConfigParams;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes3.dex */
public class PlayerConfig {
    public C434440Gtz<Integer> VeLivePlayerKeySetHWAsyncMode = new C434440Gtz<>(0);
    public C434440Gtz<Integer> VeLivePlayerKeySetMaxCacheSeconds = new C434440Gtz<>(10);
    public C434440Gtz<Integer> VeLivePlayerKeySetDefaultBufferingEndMs = new C434440Gtz<>(-1);
    public C434440Gtz<Integer> VeLivePlayerKeySetBufferingEndIgnoreVideo = new C434440Gtz<>(0);
    public C434440Gtz<Integer> VeLivePlayerKeySetStartPlayAudioBufferThresholdMs = new C434440Gtz<>(0);
    public C434440Gtz<Integer> VeLivePlayerKeySetKernelOpenFailRetry = new C434440Gtz<>(-1);
    public C434440Gtz<Integer> VeLivePlayerKeySetABRAlgorithm = new C434440Gtz<>(0);
    public C434440Gtz<Integer> VeLivePlayerKeySetOpenTextureRender = new C434440Gtz<>(-1);
    public C434440Gtz<Integer> VeLivePlayerKeySetNTPEnable = new C434440Gtz<>(1);
    public C434440Gtz<Integer> VeLivePlayerKeySetHardwareDecode = new C434440Gtz<>(0);
    public C434440Gtz<Integer> VeLivePlayerKeySetSoftwareDecodeForidden = new C434440Gtz<>(1);
    public C434440Gtz<Integer> VeLivePlayerKeySetHurryEnable = new C434440Gtz<>(0);
    public C434440Gtz<Integer> VeLivePlayerKeySetHurryTime = new C434440Gtz<>(Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
    public C434440Gtz<Float> VeLivePlayerKeySetHurrySpeed = new C434440Gtz<>(Float.valueOf(1.2f));
    public C434440Gtz<Integer> VeLivePlayerKeySetSlowTime = new C434440Gtz<>(Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT));
    public C434440Gtz<Float> VeLivePlayerKeySetSlowSpeed = new C434440Gtz<>(Float.valueOf(0.9f));
    public C434440Gtz<Integer> VeLivePlayerKeySetReportApplogEnable = new C434440Gtz<>(1);
    public C434440Gtz<Integer> VeLivePlayerKeySetReportKernelLogEnable = new C434440Gtz<>(0);
    public PlayerConfigParams.NNSRParams SRConfig = new PlayerConfigParams.NNSRParams();
    public C434440Gtz<Integer> VeLivePlayerKeySetOptimizeLivePtsRollback = new C434440Gtz<>(0);
}
