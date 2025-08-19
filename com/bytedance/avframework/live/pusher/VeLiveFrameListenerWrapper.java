package com.bytedance.avframework.live.pusher;

import X.C2396451Ikq;
import X.InterfaceC2396421Ikn;
import X.InterfaceC2396431Iko;
import com.bytedance.avframework.live.VeLiveVideoFrame;
import com.bytedance.velivepusher.engine.NativeObject;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes50.dex */
public class VeLiveFrameListenerWrapper extends NativeObject {
    public final List<InterfaceC2396431Iko> mVideoFrameListener = new ArrayList();
    public final List<InterfaceC2396421Ikn> mAudioFrameListener = new ArrayList();

    public int addAudioFrameListener(InterfaceC2396421Ikn interfaceC2396421Ikn) {
        synchronized (this.mAudioFrameListener) {
            this.mAudioFrameListener.add(interfaceC2396421Ikn);
        }
        return 0;
    }

    public int addVideoFrameListener(InterfaceC2396431Iko interfaceC2396431Iko) {
        synchronized (this.mVideoFrameListener) {
            this.mVideoFrameListener.add(interfaceC2396431Iko);
        }
        return 0;
    }

    public int removeAudioFrameListener(InterfaceC2396421Ikn interfaceC2396421Ikn) {
        synchronized (this.mAudioFrameListener) {
            this.mAudioFrameListener.remove(interfaceC2396421Ikn);
        }
        return 0;
    }

    public int removeVideoFrameListener(InterfaceC2396431Iko interfaceC2396431Iko) {
        synchronized (this.mVideoFrameListener) {
            this.mVideoFrameListener.remove(interfaceC2396431Iko);
        }
        return 0;
    }

    public void onAudioFrame(C2396451Ikq c2396451Ikq, int i) {
        synchronized (this.mAudioFrameListener) {
            for (InterfaceC2396421Ikn interfaceC2396421Ikn : this.mAudioFrameListener) {
                interfaceC2396421Ikn.LIZIZ().getClass();
                if (0 == i) {
                    if (i != 1) {
                        if (i == 2) {
                            interfaceC2396421Ikn.LIZJ();
                        }
                    } else {
                        interfaceC2396421Ikn.LIZ();
                    }
                }
            }
        }
    }

    public void onVideoFrame(VeLiveVideoFrame veLiveVideoFrame, int i) {
        synchronized (this.mVideoFrameListener) {
            for (InterfaceC2396431Iko interfaceC2396431Iko : this.mVideoFrameListener) {
                interfaceC2396431Iko.LIZ().getClass();
                if (0 == i) {
                    if (i != 1) {
                        if (i == 2) {
                            interfaceC2396431Iko.LIZIZ();
                        }
                    } else {
                        interfaceC2396431Iko.LIZJ();
                    }
                }
            }
        }
    }
}
