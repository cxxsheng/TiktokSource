package com.ss.avframework.codec;

import android.os.Handler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.engine.VideoEncoder;
import com.ss.avframework.engine.VideoEncoderFactory;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes8.dex */
public class HardwareVideoEncoderFactory extends VideoEncoderFactory {
    public Handler glEncodeHandler;
    public GLThread glEncodeThread;

    @Override // com.ss.avframework.engine.VideoEncoderFactory
    public String GetSupportedFormats() {
        return "video_type=video/avc,video_enable_accelera=true,oes_texture_frame=true:video_type=video/bytevc1,video_enable_accelera=true,oes_texture_frame=true";
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public void finalize() {
        release();
        super.finalize();
    }

    @Override // com.ss.avframework.engine.VideoEncoderFactory, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        GLThread gLThread = this.glEncodeThread;
        this.glEncodeThread = null;
        SafeHandlerThreadPoolExecutor.unlockThread(gLThread);
        super.release();
    }

    private synchronized Handler getSharedEncodeHandler() {
        if (this.glEncodeThread == null) {
            GLThread gLThreadLockGLThread = SafeHandlerThreadPoolExecutor.lockGLThread("LSHwEncodeThread");
            this.glEncodeThread = gLThreadLockGLThread;
            ThreadMethodProxy.start(gLThreadLockGLThread);
        }
        if (this.glEncodeHandler == null) {
            this.glEncodeHandler = this.glEncodeThread.getHandler();
        }
        return this.glEncodeHandler;
    }

    @Override // com.ss.avframework.engine.VideoEncoderFactory
    public VideoEncoder CreateVideoEncoder(String str, boolean z) {
        HardwareVideoEncoder byteVC1HWVideoEncoder;
        if (!z) {
            return null;
        }
        String str2 = "";
        boolean zEqualsIgnoreCase = false;
        for (String str3 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            String[] strArrSplit = str3.split("=");
            if (strArrSplit.length > 1) {
                if (strArrSplit[0].equalsIgnoreCase("video_type")) {
                    str2 = strArrSplit[1];
                } else if (strArrSplit[0].equalsIgnoreCase("oes_texture_frame")) {
                    zEqualsIgnoreCase = strArrSplit[1].equalsIgnoreCase("true");
                }
            }
        }
        if (str2.equalsIgnoreCase("video/avc")) {
            if (zEqualsIgnoreCase) {
                byteVC1HWVideoEncoder = new OesTextureHWEncoder(false);
            } else {
                byteVC1HWVideoEncoder = new H264HWVideoEncoder(getSharedEncodeHandler());
            }
            if (!byteVC1HWVideoEncoder.setupCodecType()) {
                byteVC1HWVideoEncoder.release();
                return null;
            }
            return byteVC1HWVideoEncoder;
        }
        if (str2.equalsIgnoreCase("video/bytevc1")) {
            if (zEqualsIgnoreCase) {
                byteVC1HWVideoEncoder = new OesTextureHWEncoder(true);
            } else {
                byteVC1HWVideoEncoder = new ByteVC1HWVideoEncoder(getSharedEncodeHandler());
            }
            if (!byteVC1HWVideoEncoder.setupCodecType()) {
                byteVC1HWVideoEncoder.release();
                return null;
            }
            return byteVC1HWVideoEncoder;
        }
        return null;
    }
}
