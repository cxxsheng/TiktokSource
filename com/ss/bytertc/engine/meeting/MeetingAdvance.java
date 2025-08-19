package com.ss.bytertc.engine.meeting;

import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.InternalVideoEncoderConfig;
import com.ss.bytertc.engine.NativeRTCVideoFunctions;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.SubscribeVideoBaseline;
import com.ss.bytertc.engine.VideoEncoderConfig;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.type.SubscribeMode;
import com.ss.bytertc.engine.utils.LogUtil;
import com.ss.bytertc.engine.video.IAmazingEffect;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes49.dex */
public abstract class MeetingAdvance {
    public static Method mGetAmazingEffectMethod;
    public static Method mGetNativeMethod;
    public static Method mGetNativeVideoMethod;

    public static int getDownlinkNetworkBandwidthEstimationStatus(RTCRoom rTCRoom) {
        long nativeRoomHandle = getNativeRoomHandle(rTCRoom);
        if (nativeRoomHandle <= 0) {
            LogUtil.e("MeetingAdvance", "room native handle is invalid, getUplinkNetworkBandwidthEstimationStatus failed.");
            return -1;
        }
        return NativeRTCVideoFunctions.nativeGetDownlinkNetworkBandwidthEstimationStatus(nativeRoomHandle);
    }

    public static int getUplinkNetworkBandwidthEstimationStatus(RTCRoom rTCRoom) {
        long nativeRoomHandle = getNativeRoomHandle(rTCRoom);
        if (nativeRoomHandle <= 0) {
            LogUtil.e("MeetingAdvance", "room native handle is invalid, getUplinkNetworkBandwidthEstimationStatus failed.");
            return -1;
        }
        return NativeRTCVideoFunctions.nativeGetUplinkNetworkBandwidthEstimationStatus(nativeRoomHandle);
    }

    public static void resetScreenVideoConfigs(RTCEngine rTCEngine) {
        long nativeVideoHandle = getNativeVideoHandle(rTCEngine);
        if (nativeVideoHandle == 0) {
            LogUtil.e("MeetingAdvance", "video native handle is invalid, resetScreenVideoConfigs failed.");
        } else {
            NativeRTCVideoFunctions.nativeResetScreenVideoConfigs(nativeVideoHandle);
        }
    }

    public static void setScreenVideoConfigs(RTCEngine rTCEngine) {
        long nativeVideoHandle = getNativeVideoHandle(rTCEngine);
        if (nativeVideoHandle == 0) {
            LogUtil.e("MeetingAdvance", "video native handle is invalid, setScreenVideoConfigs failed.");
        } else {
            NativeRTCVideoFunctions.nativeSetScreenVideoConfigs(nativeVideoHandle);
        }
    }

    public static IAmazingEffect getAmazingEffectInterface(RTCEngine rTCEngine) {
        if (mGetAmazingEffectMethod == null) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.bytertc.engine.engineimpl.RTCEngineImpl");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                    mGetAmazingEffectMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getAmazingEffectInterface", new Class[0]);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.meeting.MeetingAdvance", "getAmazingEffectInterface", "java/lang/Exception", ProfileManager.VERSION);
                LogUtil.e("MeetingAdvance", "fail to find method getAmazingEffectInterface");
            }
        }
        Method method = mGetAmazingEffectMethod;
        if (method == null) {
            return null;
        }
        try {
            return (IAmazingEffect) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, rTCEngine, new Object[0]);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.byt.eng.meeting.MeetingAdvance", "getAmazingEffectInterface", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("MeetingAdvance", "fail to invoke method getAmazingEffectInterface");
            return null;
        }
    }

    public static long getNativeRoomHandle(RTCRoom rTCRoom) {
        if (mGetNativeMethod == null) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.bytertc.engine.RTCRoomImpl");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                    mGetNativeMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getNativeHandle", new Class[0]);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.meeting.MeetingAdvance", "getNativeRoomHandle", "java/lang/Exception", ProfileManager.VERSION);
                LogUtil.e("MeetingAdvance", "fail to find method getNativeHandle");
            }
        }
        Method method = mGetNativeMethod;
        if (method == null) {
            return 0L;
        }
        try {
            return ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, rTCRoom, new Object[0])).longValue();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.byt.eng.meeting.MeetingAdvance", "getNativeRoomHandle", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("MeetingAdvance", "fail to invoke method getNativeHandle");
            return 0L;
        }
    }

    public static long getNativeVideoHandle(RTCEngine rTCEngine) {
        if (mGetNativeVideoMethod == null) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.bytertc.engine.engineimpl.RTCEngineImpl");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                    mGetNativeVideoMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getNativeHandle", new Class[0]);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.meeting.MeetingAdvance", "getNativeVideoHandle", "java/lang/Exception", ProfileManager.VERSION);
                LogUtil.e("MeetingAdvance", "fail to find method getNativeHandle");
            }
        }
        Method method = mGetNativeVideoMethod;
        if (method == null) {
            return 0L;
        }
        try {
            return ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, rTCEngine, new Object[0])).longValue();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.byt.eng.meeting.MeetingAdvance", "getNativeVideoHandle", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("MeetingAdvance", "fail to invoke method getNativeHandle");
            return 0L;
        }
    }

    public static int enableRescaleAudioVolume(RTCRoom rTCRoom, boolean z) {
        long nativeRoomHandle = getNativeRoomHandle(rTCRoom);
        if (nativeRoomHandle == 0) {
            LogUtil.e("MeetingAdvance", "room native handle is invalid, enableRescaleAudioVolume failed.");
            return -1;
        }
        return NativeRTCVideoFunctions.nativeEenableRescaleAudioVolume(nativeRoomHandle, z);
    }

    public static int enableSimulcastMode(RTCEngine rTCEngine, boolean z) {
        long nativeVideoHandle = getNativeVideoHandle(rTCEngine);
        if (nativeVideoHandle == 0) {
            LogUtil.e("MeetingAdvance", "video native handle is invalid, enableSimulcastMode failed.");
            return -1;
        }
        return NativeRTCVideoFunctions.nativeEnableSimulcastMode(nativeVideoHandle, z);
    }

    public static boolean isStreamUnpublished(RTCRoom rTCRoom, int i) {
        long nativeRoomHandle = getNativeRoomHandle(rTCRoom);
        if (nativeRoomHandle == 0) {
            LogUtil.e("MeetingAdvance", "room native handle is invalid, isStreamUnpublished failed.");
            return false;
        }
        return NativeRTCVideoFunctions.nativeIsStreamUnpublished(nativeRoomHandle, i);
    }

    public static int setPublishChannel(RTCRoom rTCRoom, String str) {
        long nativeRoomHandle = getNativeRoomHandle(rTCRoom);
        if (nativeRoomHandle == 0) {
            LogUtil.e("MeetingAdvance", "room native handle is invalid, setPublishChannel failed.");
            return -1;
        }
        return NativeRTCVideoFunctions.nativeSetPublishChannel(nativeRoomHandle, str);
    }

    public static int setSubscribeSpecialStream(RTCRoom rTCRoom, int[] iArr) {
        long nativeRoomHandle = getNativeRoomHandle(rTCRoom);
        if (nativeRoomHandle == 0) {
            LogUtil.e("MeetingAdvance", "room native handle is invalid, setSubscribeSpecialStream failed.");
            return -1;
        }
        return NativeRTCVideoFunctions.nativeSetSubscribeSpecialStream(nativeRoomHandle, iArr);
    }

    public static int setPublishSpecialStream(RTCRoom rTCRoom, int i) {
        long nativeRoomHandle = getNativeRoomHandle(rTCRoom);
        if (nativeRoomHandle == 0) {
            LogUtil.e("MeetingAdvance", "room native handle is invalid, setPublishSpecialStream failed.");
            return -1;
        }
        return NativeRTCVideoFunctions.nativeSetPublishSpecialStream(nativeRoomHandle, i);
    }

    public static int enableAutoSubscribe(RTCRoom rTCRoom, SubscribeMode subscribeMode, SubscribeMode subscribeMode2) {
        long nativeRoomHandle = getNativeRoomHandle(rTCRoom);
        if (nativeRoomHandle <= 0) {
            LogUtil.e("MeetingAdvance", "room native handle is invalid, enableAutoSubscribe failed.");
            return -1;
        }
        return NativeRTCVideoFunctions.nativeEnableAutoSubscribe(nativeRoomHandle, subscribeMode.value(), subscribeMode2.value());
    }

    public static int setPublishSpecialStream(RTCRoom rTCRoom, StreamIndex streamIndex, int i) {
        long nativeRoomHandle = getNativeRoomHandle(rTCRoom);
        if (nativeRoomHandle == 0) {
            LogUtil.e("MeetingAdvance", "room native handle is invalid, setPublishSpecialStream failed.");
            return -1;
        }
        return NativeRTCVideoFunctions.nativeSetPublishSpecialStreamWithStreamIndex(nativeRoomHandle, streamIndex.value(), i);
    }

    public static int setSubscribeChannels(RTCRoom rTCRoom, String[] strArr, boolean z) {
        long nativeRoomHandle = getNativeRoomHandle(rTCRoom);
        if (nativeRoomHandle == 0) {
            LogUtil.e("MeetingAdvance", "room native handle is invalid, setSubscribeChannels failed.");
            return -1;
        }
        return NativeRTCVideoFunctions.nativeSetSubscribeChannels(nativeRoomHandle, strArr, z);
    }

    public static void setExternalSurface(RTCEngine rTCEngine, RemoteStreamKey remoteStreamKey, Surface surface) {
        long nativeVideoHandle = getNativeVideoHandle(rTCEngine);
        if (nativeVideoHandle == 0) {
            LogUtil.e("MeetingAdvance", "room native handle is invalid, setExternalSurface failed.");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setExternalSurface, roomId:");
        sb.append(remoteStreamKey.roomId);
        sb.append(", userId: ");
        sb.append(remoteStreamKey.userId);
        sb.append(", index: ");
        sb.append(remoteStreamKey.streamIndex);
        sb.append(", externalSurface:");
        sb.append(surface);
        LogUtil.i("MeetingAdvance", StringBuilderCache.release(sb));
        NativeRTCVideoFunctions.nativeSetExternalSurface(nativeVideoHandle, remoteStreamKey.roomId, remoteStreamKey.userId, remoteStreamKey.streamIndex.value(), surface);
    }

    public static int setVideoEncoderConfig(RTCEngine rTCEngine, List<VideoEncoderConfig> list, List<VideoEncoderConfig> list2) {
        LogUtil.d("MeetingAdvance", "setVideoEncoderConfig ");
        long nativeVideoHandle = getNativeVideoHandle(rTCEngine);
        if (nativeVideoHandle == 0) {
            LogUtil.e("MeetingAdvance", "room native handle is invalid, isMuteLocalVideo failed.");
            return -1;
        }
        if (list == null) {
            return -1;
        }
        ArrayList arrayList = new ArrayList();
        for (VideoEncoderConfig videoEncoderConfig : list) {
            if (!videoEncoderConfig.isValid()) {
                LogUtil.e("MeetingAdvance", "setVideoEncoderConfig with illegal params");
                return -1;
            }
            arrayList.add(new InternalVideoEncoderConfig(videoEncoderConfig));
        }
        if (list2 == null) {
            return NativeRTCVideoFunctions.nativeSetVideoEncoderConfigWithMain(nativeVideoHandle, arrayList, null);
        }
        ArrayList arrayList2 = new ArrayList();
        for (VideoEncoderConfig videoEncoderConfig2 : list2) {
            if (!videoEncoderConfig2.isValid()) {
                LogUtil.e("MeetingAdvance", "setVideoEncoderConfig with illegal params");
                return -1;
            }
            arrayList2.add(new InternalVideoEncoderConfig(videoEncoderConfig2));
        }
        return NativeRTCVideoFunctions.nativeSetVideoEncoderConfigWithMain(nativeVideoHandle, arrayList, arrayList2);
    }

    public static void setSubscribeBaselineData(RTCRoom rTCRoom, String str, boolean z, SubscribeVideoBaseline subscribeVideoBaseline) {
        long nativeRoomHandle = getNativeRoomHandle(rTCRoom);
        if (nativeRoomHandle == 0) {
            LogUtil.e("MeetingAdvance", "room native handle is invalid, setSubscribeBaselineData failed.");
        } else {
            NativeRTCVideoFunctions.nativeSetSubscribeBaselineData(nativeRoomHandle, str, z, subscribeVideoBaseline);
        }
    }

    public static void writeLog(String str, int i, String str2, String str3, String str4) {
        NativeRTCVideoFunctions.nativeWriteLog(str, i, str2, str3, str4);
    }
}
