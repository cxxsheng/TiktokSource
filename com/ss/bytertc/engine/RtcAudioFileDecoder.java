package com.ss.bytertc.engine;

import O.O;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.webkit.URLUtil;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.realx.base.RXLogging;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.util.Vector;

/* loaded from: classes49.dex */
public class RtcAudioFileDecoder {
    public boolean eoInputStream;
    public boolean eoOutputStream;
    public int mChannels;
    public byte[] mDecodedData;
    public MediaExtractor mExtractor;
    public long mFileLength;
    public ByteBuffer[] mInputBuffers;
    public MediaCodec mMediaCodec;
    public ByteBuffer[] mOutputBuffers;
    public int mRetryCount;
    public int mSampleRate;
    public Vector<Integer> mTrackIds;
    public MediaFormat mUsedTrackFormat;
    public int mUsedTrackIdx;
    public HttpURLConnection oc;

    public int getChannelCount() {
        return this.mChannels;
    }

    public byte[] getDecodedData() {
        return this.mDecodedData;
    }

    public int getSampleRate() {
        return this.mSampleRate;
    }

    public int getUsedTrackIdx() {
        return this.mUsedTrackIdx;
    }

    public long getFileLength() {
        return this.mFileLength / 1000;
    }

    public RtcAudioFileDecoder() {
        RXLogging.e("RtcAudioFileDecoder", "AudioMix RtcAudioFileDecoder");
    }

    public void disConnectURL() {
        RXLogging.e("RtcAudioFileDecoder", "disConnectURL");
        HttpURLConnection httpURLConnection = this.oc;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public int getAudioTrackCount() {
        Vector<Integer> vector = this.mTrackIds;
        if (vector == null) {
            return 0;
        }
        return vector.size();
    }

    private boolean checkInfoChange() {
        boolean z;
        try {
            MediaFormat outputFormat = this.mMediaCodec.getOutputFormat();
            int integer = outputFormat.getInteger("sample-rate");
            int integer2 = outputFormat.getInteger("channel-count");
            if (this.mSampleRate == integer && this.mChannels == integer2) {
                z = false;
            } else {
                z = true;
            }
            this.mSampleRate = integer;
            this.mChannels = integer2;
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.RtcAudioFileDecoder", "checkInfoChange", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            RXLogging.e("RtcAudioFileDecoder", "Error when checking file's new format");
            return false;
        }
    }

    public long getCurrentFilePosition() {
        try {
            return this.mExtractor.getSampleTime() / 1000;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.RtcAudioFileDecoder", "getCurrentFilePosition", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            RXLogging.e("RtcAudioFileDecoder", "Error when getCurrentFilePosition");
            return 0L;
        }
    }

    public void uninit() {
        try {
            MediaCodec mediaCodec = this.mMediaCodec;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.mMediaCodec.release();
                this.mMediaCodec = null;
            }
            MediaExtractor mediaExtractor = this.mExtractor;
            if (mediaExtractor != null) {
                mediaExtractor.release();
                this.mExtractor = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.RtcAudioFileDecoder", "uninit", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            RXLogging.e("RtcAudioFileDecoder", O.C("Error when releasing audio file stream", e.getMessage()));
        }
        this.eoOutputStream = false;
        this.eoInputStream = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0110 A[Catch: Exception -> 0x0156, TryCatch #0 {Exception -> 0x0156, blocks: (B:3:0x0004, B:5:0x0008, B:7:0x000c, B:9:0x0014, B:11:0x001a, B:13:0x0022, B:16:0x002d, B:18:0x003d, B:19:0x003f, B:15:0x002a, B:20:0x0049, B:22:0x004d, B:28:0x0064, B:30:0x0068, B:32:0x006f, B:33:0x0071, B:37:0x0086, B:38:0x0091, B:40:0x0096, B:41:0x00bb, B:44:0x00d3, B:43:0x00c1, B:45:0x00da, B:47:0x00e4, B:49:0x00f0, B:51:0x00fc, B:53:0x0106, B:55:0x0110, B:56:0x0144, B:57:0x014e, B:58:0x0153), top: B:64:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean readAudioData() throws android.media.MediaCodec.CryptoException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.engine.RtcAudioFileDecoder.readAudioData():boolean");
    }

    private boolean checkUrlEncoded(String str) {
        try {
            return !TextUtils.equals(str, URLDecoder.decode(str, "UTF-8"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.RtcAudioFileDecoder", "checkUrlEncoded", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            RXLogging.e("RtcAudioFileDecoder", "Error when releasing audio file stream");
            return false;
        }
    }

    public void setCurrentFilePosition(long j) {
        if (this.eoOutputStream) {
            try {
                this.mMediaCodec.flush();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.RtcAudioFileDecoder", "setCurrentFilePosition", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                RXLogging.e("RtcAudioFileDecoder", "Error when setCurrentFilePosition, mMediaCodec.flush");
            }
        }
        try {
            this.mExtractor.seekTo(j * 1000, 2);
            this.eoInputStream = false;
            this.eoOutputStream = false;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.byt.eng.RtcAudioFileDecoder", "setCurrentFilePosition", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            RXLogging.e("RtcAudioFileDecoder", "Error when setCurrentFilePosition, mExtractor.seekTo");
        }
    }

    private String encodeUrl(String str) {
        RXLogging.e("RtcAudioFileDecoder", "encodedUrl");
        try {
            URL url = new URL(str);
            return new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef()).toASCIIString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.RtcAudioFileDecoder", "encur", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return str;
        }
    }

    private boolean isAvailableOnlineURL(String str) {
        boolean z;
        RXLogging.e("RtcAudioFileDecoder", "isAvailableOnlineURL");
        this.oc = null;
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                this.oc = httpURLConnection;
                httpURLConnection.setUseCaches(false);
                this.oc.setConnectTimeout(ReportExperiment.REPORT_RANDOM_MAX);
                RXLogging.e("RtcAudioFileDecoder", "connect done....");
                int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(this.oc);
                if (200 == iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode) {
                    z = true;
                } else {
                    RXLogging.e("RtcAudioFileDecoder", "url is not available, error:" + iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode);
                    z = false;
                }
                InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(this.oc);
                if (inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream != null) {
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                }
                HttpURLConnection httpURLConnection2 = this.oc;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return z;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.RtcAudioFileDecoder", "isAvailableOnlineURL", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                RXLogging.e("RtcAudioFileDecoder", "++Error when test online url: " + e.getMessage());
                HttpURLConnection httpURLConnection3 = this.oc;
                if (httpURLConnection3 == null) {
                    return false;
                }
                httpURLConnection3.disconnect();
                return false;
            }
        } catch (Throwable th) {
            HttpURLConnection httpURLConnection4 = this.oc;
            if (httpURLConnection4 != null) {
                httpURLConnection4.disconnect();
            }
            throw th;
        }
    }

    public boolean selectTrack(int i) {
        try {
            Vector<Integer> vector = this.mTrackIds;
            if (vector == null || i + 1 > vector.size() || this.mUsedTrackIdx == i) {
                return false;
            }
            MediaExtractor mediaExtractor = this.mExtractor;
            if (mediaExtractor != null && this.mMediaCodec != null) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(this.mTrackIds.get(i).intValue());
                if (this.mSampleRate != trackFormat.getInteger("sample-rate")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mSampleRate = ");
                    sb.append(this.mSampleRate);
                    sb.append(", used_SampleRate = ");
                    sb.append(trackFormat.getInteger("sample-rate"));
                    RXLogging.e("RtcAudioFileDecoder", StringBuilderCache.release(sb));
                    return false;
                }
                long sampleTime = this.mExtractor.getSampleTime();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("++current_postion = ");
                sb2.append(sampleTime);
                RXLogging.e("RtcAudioFileDecoder", StringBuilderCache.release(sb2));
                this.mExtractor.unselectTrack(this.mTrackIds.get(this.mUsedTrackIdx).intValue());
                this.mMediaCodec.stop();
                trackFormat.getString("mime");
                this.mExtractor.selectTrack(this.mTrackIds.get(i).intValue());
                this.mExtractor.seekTo(sampleTime, 2);
                this.mMediaCodec.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                this.mMediaCodec.start();
                this.mUsedTrackFormat = trackFormat;
                this.mUsedTrackIdx = i;
                return true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mExtractor or mMediaCodec is null, mExtractor = ");
            sb3.append(this.mExtractor);
            sb3.append(", mMediaCodec = ");
            sb3.append(this.mMediaCodec);
            RXLogging.e("RtcAudioFileDecoder", StringBuilderCache.release(sb3));
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.RtcAudioFileDecoder", "selectTrack", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            RXLogging.e("RtcAudioFileDecoder", "Error when selectTrack");
            return false;
        }
    }

    public boolean init(String str, int i) throws IOException {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try to decode audio file : ");
            sb.append(str);
            RXLogging.i("RtcAudioFileDecoder", StringBuilderCache.release(sb));
            this.mTrackIds = new Vector<>();
            if (URLUtil.isNetworkUrl(str)) {
                if (!checkUrlEncoded(str)) {
                    str = encodeUrl(str);
                }
                if (str == null || !isAvailableOnlineURL(str)) {
                    return false;
                }
            }
            this.mRetryCount = 0;
            this.mExtractor = new MediaExtractor();
            Context applicationContext = ContextUtils.getApplicationContext();
            if (str.startsWith("/assets/") && applicationContext != null) {
                AssetFileDescriptor assetFileDescriptorOpenFd = applicationContext.getAssets().openFd(str.substring(8));
                this.mExtractor.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
            } else if (!str.startsWith("content://") || applicationContext == null) {
                this.mExtractor.setDataSource(str);
            } else {
                this.mExtractor.setDataSource(applicationContext.getContentResolver().openFileDescriptor(Uri.parse(str), "r").getFileDescriptor());
            }
            int trackCount = this.mExtractor.getTrackCount();
            for (int i2 = 0; i2 < trackCount; i2++) {
                this.mExtractor.unselectTrack(i2);
            }
            if (i + 1 > trackCount) {
                RXLogging.e("RtcAudioFileDecoder", "useTrack > trackCount");
                return false;
            }
            this.mChannels = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < trackCount; i4++) {
                MediaFormat trackFormat = this.mExtractor.getTrackFormat(i4);
                String string = trackFormat.getString("mime");
                if (string.contains("audio/")) {
                    if (i == i3) {
                        this.mExtractor.selectTrack(i4);
                        MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string);
                        this.mMediaCodec = mediaCodecCreateDecoderByType;
                        mediaCodecCreateDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                        this.mUsedTrackFormat = trackFormat;
                        this.mUsedTrackIdx = i3;
                    }
                    i3++;
                    this.mTrackIds.addElement(new Integer(i4));
                    int integer = trackFormat.getInteger("channel-count");
                    if (integer > this.mChannels) {
                        this.mChannels = integer;
                    }
                }
            }
            MediaCodec mediaCodec = this.mMediaCodec;
            if (mediaCodec != null) {
                mediaCodec.start();
                this.mSampleRate = this.mUsedTrackFormat.getInteger("sample-rate");
                this.mFileLength = this.mUsedTrackFormat.getLong("durationUs");
                return true;
            }
            RXLogging.e("RtcAudioFileDecoder", "mMediaCodec is null");
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.RtcAudioFileDecoder", "in", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Error when creating audio file decode, error:");
            sb2.append(e.getMessage());
            RXLogging.e("RtcAudioFileDecoder", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("stack track: ");
            sb3.append(Log.getStackTraceString(e));
            RXLogging.e("RtcAudioFileDecoder", StringBuilderCache.release(sb3));
            return false;
        }
    }
}
