package com.bytedance.bae.codec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class MediaCodecAACEncoder {
    public MediaCodec mAACEncoder;
    public MediaCodec.BufferInfo mBufferInfo;
    public byte[] mEncodedData;
    public ByteBuffer[] mInputBuffers;
    public ByteBuffer[] mOutputBuffers;
    public String mMimeType = "audio/mp4a-latm";
    public int mSampleRate = 44100;
    public int mChannels = 1;
    public int mProfile = 2;
    public int mBitrate = 64000;
    public int mFrameSize = 1024;

    public byte[] getEncodedData() {
        return this.mEncodedData;
    }

    public int getFrameSize() {
        return this.mFrameSize;
    }

    public MediaCodecAACEncoder() {
        RXLogging.e("MediaCodecAACEncoder", "MediaCodecAAC Encoder Created");
    }

    public void closeEncoder() {
        try {
            MediaCodec mediaCodec = this.mAACEncoder;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.mAACEncoder.release();
                this.mAACEncoder = null;
                RXLogging.e("MediaCodecAACEncoder", "close AAC encoder success");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bae.cod1.MediaCodecAACEncoder", "closeEncoder", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            RXLogging.e("MediaCodecAACEncoder", "close AAC encoder failed");
        }
    }

    public boolean openEncoder() {
        try {
            this.mAACEncoder = MediaCodec.createEncoderByType(this.mMimeType);
            RXLogging.e("MediaCodecAACEncoder", "open AAC encoder success");
            if (this.mAACEncoder == null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bae.cod1.MediaCodecAACEncoder", "openEncoder", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            this.mAACEncoder = null;
            RXLogging.e("MediaCodecAACEncoder", "Open AAC encoder failed");
            return false;
        }
    }

    public boolean configAndStartEncoder() {
        try {
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(this.mMimeType, this.mSampleRate, this.mChannels);
            mediaFormatCreateAudioFormat.setInteger("bitrate", this.mBitrate);
            mediaFormatCreateAudioFormat.setInteger("aac-profile", this.mProfile);
            mediaFormatCreateAudioFormat.setInteger("profile", this.mProfile);
            mediaFormatCreateAudioFormat.setInteger("max-input-size", this.mChannels * this.mFrameSize * 100);
            this.mAACEncoder.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            this.mAACEncoder.start();
            this.mBufferInfo = new MediaCodec.BufferInfo();
            RXLogging.e("MediaCodecAACEncoder", "config AAC encoder success");
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bae.cod1.MediaCodecAACEncoder", "configAndStartEncoder", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            RXLogging.e("MediaCodecAACEncoder", "Config and Start Encoder Error");
            return false;
        }
    }

    public void setBitRateValue(int i) {
        this.mBitrate = i;
    }

    public void setChannelsValue(int i) {
        this.mChannels = i;
    }

    public void setSampeRateValue(int i) {
        this.mSampleRate = i;
    }

    public void setProfileValue(String str) {
        if (str.equals("he_aac")) {
            this.mProfile = 5;
            this.mFrameSize = 2048;
        } else if (str.equals("he_aac_v2")) {
            this.mProfile = 29;
            this.mFrameSize = 2048;
        } else {
            this.mProfile = 2;
            this.mFrameSize = 1024;
        }
    }

    public boolean encodeProcess(byte[] bArr) throws MediaCodec.CryptoException {
        try {
            MediaCodec mediaCodec = this.mAACEncoder;
            if (mediaCodec == null) {
                return false;
            }
            this.mEncodedData = null;
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(300L);
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer inputBuffer = this.mAACEncoder.getInputBuffer(iDequeueInputBuffer);
                inputBuffer.clear();
                inputBuffer.put(bArr);
                this.mAACEncoder.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length, 0L, 0);
            }
            int iDequeueOutputBuffer = this.mAACEncoder.dequeueOutputBuffer(this.mBufferInfo, 0L);
            MediaCodec.BufferInfo bufferInfo = this.mBufferInfo;
            int i = bufferInfo.size;
            int i2 = bufferInfo.flags & 2;
            if (i > 0 && iDequeueOutputBuffer >= 0) {
                if (i2 == 2) {
                    this.mAACEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    return true;
                }
                ByteBuffer outputBuffer = this.mAACEncoder.getOutputBuffer(iDequeueOutputBuffer);
                byte[] bArr2 = new byte[i];
                this.mEncodedData = bArr2;
                outputBuffer.get(bArr2, this.mBufferInfo.offset, i);
                outputBuffer.clear();
                this.mAACEncoder.releaseOutputBuffer(iDequeueOutputBuffer, false);
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bae.cod1.MediaCodecAACEncoder", "encodeProcess", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            RXLogging.e("MediaCodecAACEncoder", "AAC Encoder Encode failed");
            return false;
        }
    }

    public boolean setBitrate(int i) {
        try {
            MediaCodec mediaCodec = this.mAACEncoder;
            if (mediaCodec == null) {
                return false;
            }
            mediaCodec.stop();
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(this.mMimeType, this.mSampleRate, this.mChannels);
            mediaFormatCreateAudioFormat.setInteger("bitrate", i);
            mediaFormatCreateAudioFormat.setInteger("aac-profile", this.mProfile);
            this.mAACEncoder.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            this.mAACEncoder.start();
            this.mBitrate = i;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bae.cod1.MediaCodecAACEncoder", "setBitrate", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            RXLogging.e("MediaCodecAACEncoder", "Config and Start Encoder Error");
            return false;
        }
    }
}
