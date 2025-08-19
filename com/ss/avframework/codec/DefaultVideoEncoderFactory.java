package com.ss.avframework.codec;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.engine.VideoEncoder;
import com.ss.avframework.engine.VideoEncoderFactory;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes8.dex */
public class DefaultVideoEncoderFactory extends VideoEncoderFactory {
    public VideoEncoderFactory mHWFacotry = new HardwareVideoEncoderFactory();

    private native VideoEncoder nativeDefaultCreateVideoEncoder(String str, boolean z);

    private native String nativeDefaultGetSupportedFormats();

    @Override // com.ss.avframework.engine.VideoEncoderFactory, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        super.release();
        this.mHWFacotry.release();
    }

    @Override // com.ss.avframework.engine.VideoEncoderFactory
    public String GetSupportedFormats() {
        String strGetSupportedFormats = this.mHWFacotry.GetSupportedFormats();
        String strNativeDefaultGetSupportedFormats = nativeDefaultGetSupportedFormats();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strGetSupportedFormats);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(strNativeDefaultGetSupportedFormats);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.avframework.engine.VideoEncoderFactory
    public VideoEncoder CreateVideoEncoder(String str, boolean z) {
        VideoEncoder videoEncoderCreateVideoEncoder = this.mHWFacotry.CreateVideoEncoder(str, z);
        if (videoEncoderCreateVideoEncoder == null) {
            return nativeDefaultCreateVideoEncoder(str, z);
        }
        return videoEncoderCreateVideoEncoder;
    }
}
