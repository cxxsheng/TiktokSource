package com.ss.avframework.livestreamv2.utils;

import android.os.Handler;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.xiaomi.push.BuildConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class VideoDumpProxy {
    public static Class<?> classRawVideoDumper = null;
    public static Constructor<?> constructorLiveCoreVideoDump = null;
    public static Constructor<?> constructorLiveStreamVideoDump = null;
    public static Constructor<?> constructorRawVideoDumper = null;
    public static String currentVideoSourceName = null;
    public static int isLiveCoreVideoDumpAvailable = -1;
    public static int isLiveStreamVideoDumpAvailable = -1;
    public static int isRawVideoDumperAvailable = -1;
    public static Method methodCheckFrameCount;
    public static Method methodOnTextureFrame;
    public static Method methodOnYuvFrame;
    public static Method methodRelease;
    public static Method methodUpdateDumpFile;
    public static final List<RawVideoDumperProxy> rawVideoDumperList = new ArrayList();

    public interface VideoDumpEventListener {
        void onInfo(int i, Object... objArr);
    }

    public static class VideoDumpEventListenerImpl implements VideoDumpEventListener {
        public VideoDumpEventListenerImpl() {
        }

        @Override // com.ss.avframework.livestreamv2.utils.VideoDumpProxy.VideoDumpEventListener
        public void onInfo(int i, Object... objArr) {
            if (i == 0) {
                String strSubstring = (String) objArr[0];
                if (strSubstring != null) {
                    try {
                        strSubstring = strSubstring.substring(strSubstring.lastIndexOf(47) + 1, strSubstring.lastIndexOf(46));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.VideoDumpProxy$VideoDumpEventListenerImpl", "oi", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    try {
                        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("_*\\d+x\\d+[x_]\\d+").matcher(strSubstring);
                        if (matcher.find()) {
                            strSubstring = strSubstring.substring(0, matcher.start());
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.av.liv2.ut.VideoDumpProxy$VideoDumpEventListenerImpl", "oi", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } else {
                    strSubstring = null;
                }
                VideoDumpProxy.currentVideoSourceName = strSubstring;
                List<RawVideoDumperProxy> list = VideoDumpProxy.rawVideoDumperList;
                synchronized (list) {
                    Iterator<RawVideoDumperProxy> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().updateDumpFile(strSubstring);
                    }
                }
                return;
            }
            if (i == 1) {
                List<RawVideoDumperProxy> list2 = VideoDumpProxy.rawVideoDumperList;
                synchronized (list2) {
                    Iterator<RawVideoDumperProxy> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        it2.next().onVideoDumpParamsChange((JSONObject) objArr[0]);
                    }
                }
            }
        }
    }

    public static class RawVideoDumperProxy {
        public String mParamKey;
        public Object mRawVideoDumper;

        private boolean isValid() {
            if (VideoDumpProxy.isRawVideoDumperAvailable == 1 && this.mRawVideoDumper != null) {
                return true;
            }
            return false;
        }

        public void release() {
            List<RawVideoDumperProxy> list = VideoDumpProxy.rawVideoDumperList;
            synchronized (list) {
                list.remove(this);
            }
            releaseRawVideoDumper();
        }

        private void releaseRawVideoDumper() {
            if (!isValid()) {
                return;
            }
            Object obj = this.mRawVideoDumper;
            this.mRawVideoDumper = null;
            try {
                if (VideoDumpProxy.methodRelease == null) {
                    VideoDumpProxy.methodRelease = VideoDumpProxy.classRawVideoDumper.getMethod(BuildConfig.BUILD_TYPE, new Class[0]);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(VideoDumpProxy.methodRelease, obj, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.VideoDumpProxy$RawVideoDumperProxy", "releaseRawVideoDumper", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        public boolean checkFrameCount() {
            if (!isValid()) {
                return false;
            }
            try {
                if (VideoDumpProxy.methodCheckFrameCount == null) {
                    VideoDumpProxy.methodCheckFrameCount = VideoDumpProxy.classRawVideoDumper.getMethod("checkFrameCount", new Class[0]);
                }
                Boolean bool = (Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(VideoDumpProxy.methodCheckFrameCount, this.mRawVideoDumper, new Object[0]);
                if (bool == null) {
                    return false;
                }
                if (!bool.booleanValue()) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.VideoDumpProxy$RawVideoDumperProxy", "checkFrameCount", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }

        public void onVideoDumpParamsChange(JSONObject jSONObject) {
            releaseRawVideoDumper();
            if (jSONObject != null && !jSONObject.isNull(this.mParamKey)) {
                createRawVideoDumper(jSONObject.optJSONObject(this.mParamKey));
            }
        }

        public void updateDumpFile(String str) {
            if (!isValid()) {
                return;
            }
            try {
                if (VideoDumpProxy.methodUpdateDumpFile == null) {
                    VideoDumpProxy.methodUpdateDumpFile = VideoDumpProxy.classRawVideoDumper.getMethod("updateDumpFile", String.class);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(VideoDumpProxy.methodUpdateDumpFile, this.mRawVideoDumper, new Object[]{str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.VideoDumpProxy$RawVideoDumperProxy", "updateDumpFile", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        private void createRawVideoDumper(JSONObject jSONObject) {
            if (VideoDumpProxy.isRawVideoDumperAvailable == -1) {
                try {
                    Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.avframework.livestreamv2.utils.VideoDumpDebug.RawVideoDumper");
                    VideoDumpProxy.classRawVideoDumper = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                    Class<?> cls = Integer.TYPE;
                    VideoDumpProxy.constructorRawVideoDumper = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(cls, cls, String.class, Boolean.TYPE);
                    VideoDumpProxy.isRawVideoDumperAvailable = 1;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.VideoDumpProxy$RawVideoDumperProxy", "createRawVideoDumper", "java/lang/Exception", ProfileManager.VERSION);
                    VideoDumpProxy.isRawVideoDumperAvailable = 0;
                }
            }
            if (VideoDumpProxy.isRawVideoDumperAvailable != 1) {
                return;
            }
            try {
                int iOptInt = jSONObject.optInt("startFrameCount");
                int iOptInt2 = jSONObject.optInt("dumpFrameCount");
                String strOptString = jSONObject.optString("dumpSaveDir");
                boolean zOptBoolean = jSONObject.optBoolean("exclusiveFileName");
                if (iOptInt >= 0 && iOptInt2 > 0 && !TextUtils.isEmpty(strOptString)) {
                    this.mRawVideoDumper = VideoDumpProxy.constructorRawVideoDumper.newInstance(Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2), strOptString, Boolean.valueOf(zOptBoolean));
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.av.liv2.ut.VideoDumpProxy$RawVideoDumperProxy", "createRawVideoDumper", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            updateDumpFile(VideoDumpProxy.currentVideoSourceName);
        }

        public RawVideoDumperProxy(JSONObject jSONObject, String str) {
            List<RawVideoDumperProxy> list = VideoDumpProxy.rawVideoDumperList;
            synchronized (list) {
                list.add(this);
            }
            if (!TextUtils.isEmpty(str)) {
                this.mParamKey = str;
                createRawVideoDumper(jSONObject.optJSONObject(str));
                return;
            }
            throw new AndroidRuntimeException("param key is null");
        }

        public void onYuvFrame(ByteBuffer byteBuffer, int i, int i2, int i3, String str) {
            if (!isValid()) {
                return;
            }
            try {
                if (VideoDumpProxy.methodOnYuvFrame == null) {
                    Class<?> cls = VideoDumpProxy.classRawVideoDumper;
                    Class<?> cls2 = Integer.TYPE;
                    VideoDumpProxy.methodOnYuvFrame = cls.getMethod("onYuvFrame", ByteBuffer.class, cls2, cls2, cls2, String.class);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(VideoDumpProxy.methodOnYuvFrame, this.mRawVideoDumper, new Object[]{byteBuffer, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.VideoDumpProxy$RawVideoDumperProxy", "oyufra", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        public void onTextureFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, String str) {
            if (!isValid()) {
                return;
            }
            try {
                if (VideoDumpProxy.methodOnTextureFrame == null) {
                    Class<?> cls = VideoDumpProxy.classRawVideoDumper;
                    Class<?> cls2 = Integer.TYPE;
                    VideoDumpProxy.methodOnTextureFrame = cls.getMethod("onTextureFrame", cls2, Boolean.TYPE, cls2, cls2, cls2, float[].class, String.class);
                }
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(VideoDumpProxy.methodOnTextureFrame, this.mRawVideoDumper, new Object[]{Integer.valueOf(i), Boolean.valueOf(z), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), fArr, str});
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.VideoDumpProxy$RawVideoDumperProxy", "onTextureFrame", "java/lang/Exception", ProfileManager.VERSION);
                }
            } catch (Exception e2) {
                e = e2;
            }
        }

        public void onYuvFrame(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, int i6, String str) {
            if (!isValid()) {
                return;
            }
            try {
                if (VideoDumpProxy.methodOnYuvFrame == null) {
                    Class<?> cls = VideoDumpProxy.classRawVideoDumper;
                    Class<?> cls2 = Integer.TYPE;
                    VideoDumpProxy.methodOnYuvFrame = cls.getMethod("onYuvFrame", ByteBuffer.class, cls2, ByteBuffer.class, cls2, ByteBuffer.class, cls2, cls2, cls2, cls2, String.class);
                }
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(VideoDumpProxy.methodOnYuvFrame, this.mRawVideoDumper, new Object[]{byteBuffer, Integer.valueOf(i), byteBuffer2, Integer.valueOf(i2), byteBuffer3, Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), str});
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.VideoDumpProxy$RawVideoDumperProxy", "oyufra", "java/lang/Exception", ProfileManager.VERSION);
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
    }

    public static LiveCore createLiveCoreVideoDumpInstance(LiveCore.Builder builder) {
        if (isLiveCoreVideoDumpAvailable == -1) {
            try {
                constructorLiveCoreVideoDump = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.avframework.livestreamv2.utils.VideoDumpDebug.LiveCoreVideoDump").getConstructor(LiveCore.Builder.class);
                isLiveCoreVideoDumpAvailable = 1;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.VideoDumpProxy", "createLiveCoreVideoDumpInstance", "java/lang/Exception", ProfileManager.VERSION);
                isLiveCoreVideoDumpAvailable = 0;
            }
        }
        if (isLiveCoreVideoDumpAvailable != 1) {
            return null;
        }
        try {
            return (LiveCore) constructorLiveCoreVideoDump.newInstance(builder);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.av.liv2.ut.VideoDumpProxy", "createLiveCoreVideoDumpInstance", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public static ILiveStream createLiveStreamVideoDumpInstance(LiveStreamBuilder liveStreamBuilder, Handler handler, Handler handler2, AudioDeviceModule audioDeviceModule, IVideoEffectProcessor iVideoEffectProcessor) {
        if (isLiveStreamVideoDumpAvailable == -1) {
            try {
                constructorLiveStreamVideoDump = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.avframework.livestreamv2.utils.VideoDumpDebug.LiveStreamVideoDump").getConstructor(LiveStreamBuilder.class, Handler.class, Handler.class, AudioDeviceModule.class, IVideoEffectProcessor.class, VideoDumpEventListener.class);
                isLiveStreamVideoDumpAvailable = 1;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.ut.VideoDumpProxy", "createLiveStreamVideoDumpInstance", "java/lang/Exception", ProfileManager.VERSION);
                isLiveStreamVideoDumpAvailable = 0;
            }
        }
        if (isLiveStreamVideoDumpAvailable != 1) {
            return null;
        }
        try {
            return (ILiveStream) constructorLiveStreamVideoDump.newInstance(liveStreamBuilder, handler, handler2, audioDeviceModule, iVideoEffectProcessor, new VideoDumpEventListenerImpl());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.av.liv2.ut.VideoDumpProxy", "createLiveStreamVideoDumpInstance", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }
}
