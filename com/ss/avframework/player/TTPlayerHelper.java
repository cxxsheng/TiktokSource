package com.ss.avframework.player;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.engine.AudioSink;
import com.ss.avframework.utils.AVLog;
import java.lang.reflect.Method;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class TTPlayerHelper {
    public static final String TAG = "TTPlayerHelper";

    public static native void nativeCloseAudio(long j, boolean z);

    public static native long nativeCreateTTAudioSink(Object obj, int i, int i2);

    public static native int nativeReadTTAudioBuffer(long j, ByteBuffer byteBuffer, int i, int i2, int i3);

    public static class NativeAudioSink extends AudioSink {
        public AudioSink mSink;

        @Override // com.ss.avframework.engine.AudioSink
        public void onNoData() {
        }

        @Override // com.bytedance.velivepusher.engine.NativeObject
        public synchronized void release() {
        }

        @Override // com.bytedance.velivepusher.engine.NativeObject
        public void finalize() {
            release();
        }

        public long getNativeObject() {
            long j = this.mNativeObj;
            if (j < 0) {
                return j & 4294967295L;
            }
            return j;
        }

        public void setAudioSink(AudioSink audioSink) {
            this.mSink = audioSink;
        }

        public void closeAudio(boolean z) {
            long j = this.mNativeObj;
            if (j != 0) {
                TTPlayerHelper.nativeCloseAudio(j, z);
            }
        }

        public NativeAudioSink(int i, int i2) {
            setNativeObj(TTPlayerHelper.nativeCreateTTAudioSink(this, i, i2));
        }

        public int readAudioBuffer(ByteBuffer byteBuffer, int i, int i2, int i3) {
            if (byteBuffer != null) {
                long j = this.mNativeObj;
                if (j != 0) {
                    return TTPlayerHelper.nativeReadTTAudioBuffer(j, byteBuffer, i, i2, i3);
                }
                return -1;
            }
            return -1;
        }

        @Override // com.ss.avframework.engine.AudioSink
        public void onData(Buffer buffer, int i, int i2, int i3, long j) {
            AudioSink audioSink = this.mSink;
            if (audioSink != null) {
                audioSink.onData(buffer, i, i2, i3, j);
            }
        }
    }

    public static String getTTVideoEngineVersion() {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Method method;
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttvideoengine.TTVideoEngine");
        } catch (Throwable th) {
            th = th;
            CatcherTrace.reportThrowable(th, "c.s.av.pl.TTPlayerHelper", "getTTVideoEngineVersion", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null && (method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getEngineVersion", new Class[0])) != null) {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
        }
        th = null;
        AVLog.ioe(TAG, "probe TTVideoEngine failed", th);
        return null;
    }

    public static NativeAudioSink createAudioPlayer(int i, int i2) {
        String tTVideoEngineVersion = getTTVideoEngineVersion();
        if (tTVideoEngineVersion != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Create TTAudioPlayer with engine version ");
            sb.append(tTVideoEngineVersion);
            sb.append(" sampleHZ ");
            sb.append(i);
            sb.append(" channel ");
            sb.append(i2);
            AVLog.iow(str, StringBuilderCache.release(sb));
            return new NativeAudioSink(i, i2);
        }
        return null;
    }
}
