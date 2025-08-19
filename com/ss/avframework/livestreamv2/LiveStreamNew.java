package com.ss.avframework.livestreamv2;

import android.os.Handler;
import com.bytedance.avframework.live.VeLivePusher;
import com.bytedance.avframework.live.VeLivePusherConfiguration;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.MediaEncodeStream;

/* loaded from: classes8.dex */
public class LiveStreamNew extends LiveStream {
    public AsyncContext _async_context;
    public VeLivePusher pusher;

    @Override // com.ss.avframework.livestreamv2.LiveStream
    public long getNativeVeLivePusher() {
        VeLivePusher veLivePusher = this.pusher;
        if (veLivePusher != null) {
            return veLivePusher.getNativeHandler();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseVeLivePusher() {
        VeLivePusher veLivePusher = this.pusher;
        if (veLivePusher != null) {
            veLivePusher.setNativeVeLivePusherStatus(2, "unknown");
            this.pusher.release();
            this.pusher = null;
        }
    }

    @Override // com.ss.avframework.livestreamv2.LiveStream, com.ss.avframework.livestreamv2.ILiveStream
    public synchronized void release() {
        super.release();
        this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OZb
            @Override // java.lang.Runnable
            public final void run() {
                this.a.releaseVeLivePusher();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: createVeLivePusher, reason: merged with bridge method [inline-methods] */
    public void lambda$new$0(String str) {
        VeLivePusherConfiguration veLivePusherConfiguration = new VeLivePusherConfiguration();
        veLivePusherConfiguration.setExtraParameters(this.mLiveStreamBuilder.mSdkParamsStr);
        this.pusher = veLivePusherConfiguration.build();
        long jCreateNativeVeLivePusherObserver = MediaEncodeStream.createNativeVeLivePusherObserver();
        if (jCreateNativeVeLivePusherObserver != 0) {
            this.pusher.setNativeVeLivePusherObserver(jCreateNativeVeLivePusherObserver);
        }
        long jCreateNativeVeLivePusherStatisticsObserver = MediaEncodeStream.createNativeVeLivePusherStatisticsObserver();
        if (jCreateNativeVeLivePusherStatisticsObserver != 0) {
            this.pusher.setNativeVeLivePusherStatisticsObserver(jCreateNativeVeLivePusherStatisticsObserver, 5);
        }
        setNativeVeLivePusherStatus(1, str);
    }

    @Override // com.ss.avframework.livestreamv2.LiveStream
    public void setNativeVeLivePusherStatus(int i, String str) {
        VeLivePusher veLivePusher = this.pusher;
        if (veLivePusher != null) {
            veLivePusher.setNativeVeLivePusherStatus(i, str);
        }
    }

    public LiveStreamNew(LiveStreamBuilder liveStreamBuilder, Handler handler, Handler handler2, AudioDeviceModule audioDeviceModule, IVideoEffectProcessor iVideoEffectProcessor, final String str) {
        super(liveStreamBuilder, handler, handler2, audioDeviceModule, iVideoEffectProcessor);
        this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OZa
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0(str);
            }
        });
    }
}
