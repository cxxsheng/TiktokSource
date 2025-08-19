package com.ss.avframework.engine;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.effect.VideoEffectUtilsWrapper;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.EarlyAVLog;
import com.ss.avframework.utils.JniCommon;
import com.ss.avframework.utils.LibraryLoader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes8.dex */
public class MediaEngineFactory {
    public static List<String> librarylist;
    public long mNativeObj;

    public static native int nativeCheckLicense(String str);

    public static native void nativeCheckSeiKey(boolean z);

    private native long nativeCreateAudioTrack(long j, AudioSource audioSource, String str);

    private native long nativeCreateMediaEditorStream(long j);

    private native long nativeCreateMediaEncodeStream(long j, VideoEncoderFactory videoEncoderFactory, AudioEncoderFactory audioEncoderFactory, long j2);

    private native long nativeCreateVideoTrack(long j, VideoSource videoSource, String str, VideoMixer videoMixer);

    public static native long nativeGetMediaEngineFactory();

    public static native String nativeGetVersion();

    private native void nativeSetStatisticsType(int i);

    public static native void nativeSetupClassLoader();

    public static List<String> getLibrarylist() {
        return librarylist;
    }

    public static void loadLibrary() {
        nativeSetupClassLoader();
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    public static String getVersion() {
        return nativeGetVersion();
    }

    public MediaEditorStream createMediaEditStream() {
        return new MediaEditorStream(nativeCreateMediaEditorStream(this.mNativeObj));
    }

    public static MediaEngineFactory create() {
        long jNativeGetMediaEngineFactory = nativeGetMediaEngineFactory();
        if (jNativeGetMediaEngineFactory != 0) {
            return new MediaEngineFactory(jNativeGetMediaEngineFactory);
        }
        return null;
    }

    public synchronized void release() {
        long j = this.mNativeObj;
        if (j != 0) {
            JniCommon.nativeReleaseRef(j);
            this.mNativeObj = 0L;
        }
    }

    static {
        Boolean bool;
        EarlyAVLog.println(5, "MediaEngineFactory", "Begin Loading libraries", new RuntimeException("Loading library"));
        List listAsList = Arrays.asList("yuv", "ttcrypto", "ttboringssl", "bytevc0", "bytevc1enc", "ttffmpeg");
        List listAsList2 = Arrays.asList("c++_shared", "vcbasekit", "ttquic");
        ArrayList arrayList = new ArrayList();
        librarylist = arrayList;
        arrayList.add("fdk-aac");
        librarylist.addAll(listAsList);
        librarylist.addAll(listAsList2);
        librarylist.add("iesapplogger");
        librarylist.add("bytenn");
        librarylist.add("lens");
        librarylist.add("audioeffect");
        List<String> effectLibs = VideoEffectUtilsWrapper.getEffectLibs();
        if (effectLibs != null && !effectLibs.isEmpty()) {
            for (String str : effectLibs) {
                if (!librarylist.contains(str)) {
                    librarylist.add(str);
                }
            }
        }
        librarylist.addAll(Arrays.asList("RealXBase", "RealXAudio", "RealX"));
        librarylist.add("byteaudio");
        librarylist.add("avframework");
        librarylist.addAll(LibraryLoader.extendsSo());
        for (String str2 : librarylist) {
            if (str2.equals("vcbasekit")) {
                try {
                    bool = (Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.vcshared.VCBaseKitLoader").getDeclaredMethod("loadLibrary", new Class[0]), null, new Object[0]);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.av.eng.MediaEngineFactory", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                    EarlyAVLog.println(5, "MediaEngineFactory", "VCBaseKitLoader.loadLibrary() failed.", th);
                }
                if (bool == null || !bool.booleanValue()) {
                }
            }
            if (!loadLibrary(str2)) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.av.eng.MediaEngineFactory", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        nativeSetupClassLoader();
    }

    public static void setLogLevel(int i) {
        AVLog.setLevel(i);
    }

    public void setStatisticsType(int i) {
        nativeSetStatisticsType(i);
    }

    public MediaEngineFactory(long j) {
        this.mNativeObj = j;
    }

    public static int checkLicense(String str) {
        return nativeCheckLicense(str);
    }

    public AudioTrack createAudioTrack(AudioSource audioSource) {
        return createAudioTrack(audioSource, null);
    }

    public VideoTrack createVideoTrack(VideoSource videoSource) {
        return createVideoTrack(videoSource, null, null);
    }

    public static boolean loadLibrary(String str) {
        if (!Hive.INSTANCE.isSoReady(str)) {
            return true;
        }
        try {
            boolean zLoadLibrary = LibraryLoader.loadLibrary(str);
            EarlyAVLog.println(5, "MediaEngineFactory", O.C("Loading library lib", str, ".so done (", Boolean.valueOf(zLoadLibrary), ")"), null);
            return zLoadLibrary;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.eng.MediaEngineFactory", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            EarlyAVLog.println(5, "MediaEngineFactory", O.C("Loading library lib", str, ".so error (", th.getMessage(), ")"), th);
            return false;
        }
    }

    public MediaEncodeStream createMediaEncodeStream(VideoEncoderFactory videoEncoderFactory, AudioEncoderFactory audioEncoderFactory) {
        return createMediaEncodeStream(videoEncoderFactory, audioEncoderFactory, 0L);
    }

    public VideoTrack createVideoTrack(VideoSource videoSource, String str) {
        return createVideoTrack(videoSource, str, null);
    }

    public VideoTrack createVideoTrack(VideoSource videoSource, VideoMixer videoMixer) {
        return createVideoTrack(videoSource, null, videoMixer);
    }

    public AudioTrack createAudioTrack(AudioSource audioSource, String str) {
        long jNativeCreateAudioTrack = nativeCreateAudioTrack(this.mNativeObj, audioSource, str);
        if (jNativeCreateAudioTrack != 0) {
            return new AudioTrack(jNativeCreateAudioTrack, audioSource);
        }
        return null;
    }

    public MediaEncodeStream createMediaEncodeStream(VideoEncoderFactory videoEncoderFactory, AudioEncoderFactory audioEncoderFactory, long j) {
        long j2 = this.mNativeObj;
        if (j2 == 0) {
            return null;
        }
        long jNativeCreateMediaEncodeStream = nativeCreateMediaEncodeStream(j2, videoEncoderFactory, audioEncoderFactory, j);
        if (jNativeCreateMediaEncodeStream == 0) {
            return null;
        }
        return new MediaEncodeStream(jNativeCreateMediaEncodeStream);
    }

    public VideoTrack createVideoTrack(VideoSource videoSource, String str, VideoMixer videoMixer) {
        long jNativeCreateVideoTrack = nativeCreateVideoTrack(this.mNativeObj, videoSource, str, videoMixer);
        if (jNativeCreateVideoTrack != 0) {
            return new VideoTrack(jNativeCreateVideoTrack, videoSource);
        }
        return null;
    }
}
