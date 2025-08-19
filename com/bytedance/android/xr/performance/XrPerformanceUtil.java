package com.bytedance.android.xr.performance;

import X.C0H0R;
import X.C1820820xNF;
import X.C1823480xRX;
import X.C404700Fn7;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.user.XrUserImpl;
import com.bytedance.android.xr.performance.XrPerformanceUtil;
import com.bytedance.android.xr.xrsdk_api.base.monitor.XrPerformanceCallback;
import com.bytedance.android.xr.xrsdk_api.base.setting.XRPerformanceMonitorConfig;
import com.bytedance.android.xr.xrsdk_api.base.user.IXrUserApi;
import com.bytedance.android.xrsdk.api.host.context.IXQContextApi;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrPerformanceUtil implements ByteXGenericLifecycleObserver {
    public static final XrPerformanceUtil a = new XrPerformanceUtil();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(171));
    public static final Lazy c;
    public static final long d;
    public static final long e;
    public static final Lazy f;
    public static final Lazy g;
    public static C1820820xNF h;
    public static Float i;
    public static Integer j;
    public static Integer k;
    public static Boolean l;

    /* renamed from: m, reason: collision with root package name */
    public static Float f7405m;
    public static final ConcurrentHashMap<String, Integer> n;
    public static C404700Fn7 o;
    public static final C0H0R p;
    public static final C1823480xRX q;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public static boolean LIZ() {
        return ((Boolean) b.getValue()).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.0H0R] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0xRX] */
    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(173));
        c = lazy;
        d = ((XRPerformanceMonitorConfig) lazy.getValue()).pollingInterval;
        e = ((XRPerformanceMonitorConfig) lazy.getValue()).fpsMeasureDuration;
        f = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(174));
        g = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(172));
        n = new ConcurrentHashMap<>();
        p = new BroadcastReceiver() { // from class: X.0H0R
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    XrPerformanceUtil.a.getClass();
                    XrPerformanceUtil.LIZIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        q = new XrPerformanceCallback() { // from class: X.0xRX
            @Override // com.bytedance.android.xr.xrsdk_api.base.monitor.XrPerformanceCallback
            public final void onMonitorFps(double d2) throws JSONException {
                String str;
                XrFeedShareSceneManager.a.getClass();
                if (XrFeedShareSceneManager.LJJI()) {
                    str = "feedshare";
                } else {
                    str = "call";
                }
                IXQContextApi iXQContextApiLJIIIIZZ = XQContextImpl.LJIIIIZZ();
                if (iXQContextApiLJIIIIZZ != null) {
                    iXQContextApiLJIIIIZZ.isDebugMode();
                }
                XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                float f2 = (float) d2;
                XrPerformanceUtil.a.getClass();
                if (f2 <= 0.0f) {
                    f2 = 0.0f;
                } else if (f2 >= 60.0f) {
                    f2 = 60.0f;
                }
                Float fValueOf = Float.valueOf(f2);
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                if (fValueOf != null) {
                    try {
                        if (fValueOf.floatValue() >= 0.0f) {
                            jSONObject.put("average_fps", fValueOf);
                            jSONObject2.put("average_fps", fValueOf);
                        }
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.ev.xrr", "lvicaldev1permofp", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                jSONObject.put("room_service_type", str);
                jSONObject2.put("room_service_type", str);
                jSONObject.put("is_debug_mode", "0");
                jSONObject2.put("is_debug_mode", "0");
                XrRtcMonitorHelper.LJJJI("video_call_dev_performance_monitor_fps", jSONObject, jSONObject2, jSONObject3);
            }

            @Override // com.bytedance.android.xr.xrsdk_api.base.monitor.XrPerformanceCallback
            public final void onMonitorCpuRate(double d2, double d3) throws JSONException {
                Float fValueOf;
                Float fValueOf2;
                Float fValueOf3;
                Float fValueOf4;
                Float fValueOf5;
                Float fValueOf6;
                Float fValueOf7;
                Integer numValueOf;
                Integer numValueOf2;
                Integer numValueOf3;
                Integer numValueOf4;
                Float fValueOf8;
                Integer numValueOf5;
                Integer numValueOf6;
                Integer numValueOf7;
                Integer numValueOf8;
                Integer numValueOf9;
                Integer numValueOf10;
                Integer numValueOf11;
                XrEvnModel xrEvnModel;
                XrEvnModel xrEvnModel2;
                XrEvnModel xrEvnModel3;
                XrEvnModel xrEvnModel4;
                XrPerformanceUtil.a.getClass();
                C1823510xRa c1823510xRa = (C1823510xRa) ((ConcurrentLinkedQueue) XrPerformanceUtil.f.getValue()).poll();
                if (c1823510xRa != null) {
                    IXQContextApi iXQContextApiLJIIIIZZ = XQContextImpl.LJIIIIZZ();
                    if (iXQContextApiLJIIIIZZ != null) {
                        iXQContextApiLJIIIIZZ.isDebugMode();
                    }
                    XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                    C1823500xRZ c1823500xRZ = c1823510xRa.LIZ;
                    String str = c1823500xRZ.LIZ;
                    String str2 = c1823500xRZ.LIZIZ;
                    String str3 = c1823500xRZ.LJ;
                    String str4 = c1823500xRZ.LJFF;
                    String str5 = c1823500xRZ.LIZJ;
                    String str6 = c1823500xRZ.LJI;
                    String str7 = c1823500xRZ.LJII;
                    String str8 = c1823500xRZ.LJIIIIZZ;
                    String str9 = c1823500xRZ.LJIIIZ;
                    String str10 = c1823500xRZ.LIZLLL;
                    Integer num = c1823500xRZ.LJIIJ;
                    Float fValueOf9 = Float.valueOf((float) d2);
                    Float fValueOf10 = Float.valueOf((float) d3);
                    C1759070vle c1759070vle = c1823510xRa.LIZIZ;
                    Integer numValueOf12 = null;
                    if (c1759070vle != null) {
                        fValueOf = Float.valueOf(c1759070vle.LIZ);
                    } else {
                        fValueOf = null;
                    }
                    C1759070vle c1759070vle2 = c1823510xRa.LIZIZ;
                    if (c1759070vle2 != null) {
                        fValueOf2 = Float.valueOf(c1759070vle2.LIZIZ);
                    } else {
                        fValueOf2 = null;
                    }
                    C1759070vle c1759070vle3 = c1823510xRa.LIZIZ;
                    if (c1759070vle3 != null) {
                        fValueOf3 = Float.valueOf(c1759070vle3.LIZJ);
                    } else {
                        fValueOf3 = null;
                    }
                    C1823530xRc c1823530xRc = c1823510xRa.LIZJ;
                    if (c1823530xRc != null) {
                        fValueOf4 = Float.valueOf(c1823530xRc.LIZ);
                    } else {
                        fValueOf4 = null;
                    }
                    C1823530xRc c1823530xRc2 = c1823510xRa.LIZJ;
                    if (c1823530xRc2 != null) {
                        fValueOf5 = Float.valueOf(c1823530xRc2.LIZIZ);
                    } else {
                        fValueOf5 = null;
                    }
                    C1823530xRc c1823530xRc3 = c1823510xRa.LIZJ;
                    if (c1823530xRc3 != null) {
                        fValueOf6 = Float.valueOf(c1823530xRc3.LIZJ);
                    } else {
                        fValueOf6 = null;
                    }
                    C1823530xRc c1823530xRc4 = c1823510xRa.LIZJ;
                    if (c1823530xRc4 != null) {
                        fValueOf7 = Float.valueOf(c1823530xRc4.LIZLLL);
                    } else {
                        fValueOf7 = null;
                    }
                    C958740awn c958740awn = c1823510xRa.LJFF;
                    if (c958740awn != null) {
                        numValueOf = Integer.valueOf(c958740awn.LIZIZ);
                    } else {
                        numValueOf = null;
                    }
                    C958740awn c958740awn2 = c1823510xRa.LJFF;
                    if (c958740awn2 != null) {
                        numValueOf2 = Integer.valueOf((int) c958740awn2.LIZ);
                    } else {
                        numValueOf2 = null;
                    }
                    C958740awn c958740awn3 = c1823510xRa.LJ;
                    if (c958740awn3 != null) {
                        numValueOf3 = Integer.valueOf(c958740awn3.LIZIZ);
                    } else {
                        numValueOf3 = null;
                    }
                    C958740awn c958740awn4 = c1823510xRa.LJ;
                    if (c958740awn4 != null) {
                        numValueOf4 = Integer.valueOf((int) c958740awn4.LIZ);
                    } else {
                        numValueOf4 = null;
                    }
                    C1823520xRb c1823520xRb = c1823510xRa.LIZLLL;
                    if (c1823520xRb != null) {
                        fValueOf8 = Float.valueOf(c1823520xRb.LIZ);
                    } else {
                        fValueOf8 = null;
                    }
                    C1823520xRb c1823520xRb2 = c1823510xRa.LIZLLL;
                    if (c1823520xRb2 != null) {
                        numValueOf5 = Integer.valueOf(c1823520xRb2.LIZIZ);
                    } else {
                        numValueOf5 = null;
                    }
                    C1823520xRb c1823520xRb3 = c1823510xRa.LIZLLL;
                    if (c1823520xRb3 != null) {
                        numValueOf6 = Integer.valueOf(c1823520xRb3.LIZJ);
                    } else {
                        numValueOf6 = null;
                    }
                    C1823520xRb c1823520xRb4 = c1823510xRa.LIZLLL;
                    if (c1823520xRb4 != null) {
                        numValueOf7 = Integer.valueOf((int) c1823520xRb4.LIZLLL);
                    } else {
                        numValueOf7 = null;
                    }
                    C1823520xRb c1823520xRb5 = c1823510xRa.LIZLLL;
                    if (c1823520xRb5 != null) {
                        numValueOf8 = Integer.valueOf(c1823520xRb5.LJ);
                    } else {
                        numValueOf8 = null;
                    }
                    C1823500xRZ c1823500xRZ2 = c1823510xRa.LIZ;
                    Integer num2 = c1823500xRZ2.LJIIJJI;
                    Boolean bool = c1823500xRZ2.LJIIL;
                    String str11 = c1823500xRZ2.LJIILIIL;
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    if (str != null) {
                        try {
                            jSONObject.put("role_type", str);
                            jSONObject2.put("role_type", str);
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.ev.xrr", "lvicaldev1permoove4", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                    if (str2 != null) {
                        jSONObject.put("scene_type", str2);
                        jSONObject2.put("scene_type", str2);
                    }
                    if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                        jSONObject.put("room_id", str3);
                        jSONObject2.put("room_id", str3);
                    }
                    if (str4 != null) {
                        jSONObject.put("effect_detail", str4);
                    }
                    if (str5 != null) {
                        jSONObject.put("chat_type", str5);
                        jSONObject2.put("chat_type", str5);
                    }
                    if (str6 != null) {
                        jSONObject.put("local_camera_on", str6);
                        jSONObject2.put("local_camera_on", str6);
                    }
                    if (str8 != null) {
                        jSONObject.put("local_audio_on", str8);
                        jSONObject2.put("local_audio_on", str8);
                    }
                    if (str7 != null) {
                        jSONObject.put("remote_camera_on", str7);
                        jSONObject2.put("remote_camera_on", str7);
                    }
                    if (str9 != null) {
                        jSONObject.put("remote_audio_on", str9);
                        jSONObject2.put("remote_audio_on", str9);
                    }
                    if (str10 != null) {
                        jSONObject.put("rtc_media_type", str10);
                        jSONObject2.put("rtc_media_type", str10);
                    }
                    if (num != null) {
                        jSONObject.put("chat_duration", num.intValue());
                        jSONObject2.put("chat_duration", num.intValue());
                    }
                    if (fValueOf9 != null && fValueOf9.floatValue() > 0.0f) {
                        jSONObject.put("xr_cpu_rate", fValueOf9);
                        jSONObject2.put("xr_cpu_rate", fValueOf9);
                    }
                    if (fValueOf10 != null && fValueOf10.floatValue() > 0.0f) {
                        jSONObject.put("xr_cpu_speed", fValueOf10);
                        jSONObject2.put("xr_cpu_speed", fValueOf10);
                    }
                    if (fValueOf != null && fValueOf.floatValue() > 0.0f) {
                        jSONObject.put("memory_java_total", fValueOf);
                        jSONObject2.put("memory_java_total", fValueOf);
                    }
                    if (fValueOf2 != null && fValueOf2.floatValue() >= 0.0f) {
                        jSONObject.put("memory_java_free", fValueOf2);
                        jSONObject2.put("memory_java_free", fValueOf2);
                    }
                    if (fValueOf3 != null && fValueOf3.floatValue() > 0.0f) {
                        jSONObject.put("memory_java_used", fValueOf3);
                        jSONObject2.put("memory_java_used", fValueOf3);
                    }
                    if (fValueOf4 != null && fValueOf4.floatValue() > 0.0f) {
                        jSONObject.put("memory_pss_dalvik", fValueOf4);
                        jSONObject2.put("memory_pss_dalvik", fValueOf4);
                    }
                    if (fValueOf5 != null && fValueOf5.floatValue() > 0.0f) {
                        jSONObject.put("memory_pss_native", fValueOf5);
                        jSONObject2.put("memory_pss_native", fValueOf5);
                    }
                    if (fValueOf6 != null && fValueOf6.floatValue() > 0.0f) {
                        jSONObject.put("memory_pss_total", fValueOf6);
                        jSONObject2.put("memory_pss_total", fValueOf6);
                    }
                    if (fValueOf7 != null && fValueOf7.floatValue() > 0.0f) {
                        jSONObject.put("memory_graphics", fValueOf7);
                        jSONObject2.put("memory_graphics", fValueOf7);
                    }
                    if (numValueOf != null && numValueOf.intValue() > 0) {
                        jSONObject.put("remote_video_fps", numValueOf.intValue());
                        jSONObject2.put("remote_video_fps", numValueOf.intValue());
                    }
                    if (numValueOf2 != null && numValueOf2.intValue() > 0) {
                        jSONObject.put("remote_video_bitrate", numValueOf2.intValue());
                        jSONObject2.put("remote_video_bitrate", numValueOf2.intValue());
                    }
                    if (numValueOf3 != null && numValueOf3.intValue() > 0) {
                        jSONObject.put("push_video_fps", numValueOf3.intValue());
                        jSONObject2.put("push_video_fps", numValueOf3.intValue());
                    }
                    if (numValueOf4 != null && numValueOf4.intValue() > 0) {
                        jSONObject.put("push_video_bitrate", numValueOf4.intValue());
                        jSONObject2.put("push_video_bitrate", numValueOf4.intValue());
                    }
                    if (fValueOf8 != null && fValueOf8.floatValue() >= 0.0f) {
                        jSONObject.put("xr_battery_temperature", fValueOf8);
                        jSONObject2.put("xr_battery_temperature", fValueOf8);
                    }
                    if (numValueOf5 != null && numValueOf5.intValue() >= 0) {
                        jSONObject.put("xr_battery_level", numValueOf5.intValue());
                        jSONObject2.put("xr_battery_level", numValueOf5.intValue());
                    }
                    if (numValueOf6 != null && numValueOf6.intValue() >= 0) {
                        jSONObject.put("xr_battery_scale", numValueOf6.intValue());
                        jSONObject2.put("xr_battery_scale", numValueOf6.intValue());
                    }
                    if (numValueOf7 != null && numValueOf7.intValue() >= 0) {
                        jSONObject.put("xr_battery_remaining_portion", numValueOf7.intValue());
                        jSONObject2.put("xr_battery_remaining_portion", numValueOf7.intValue());
                    }
                    if (numValueOf8 != null) {
                        jSONObject.put("xr_battery_is_charging", numValueOf8.intValue());
                        jSONObject2.put("xr_battery_is_charging", numValueOf8.intValue());
                    }
                    if (num2 != null) {
                        jSONObject.put("sticker_count", num2.intValue());
                        jSONObject2.put("sticker_count", num2.intValue());
                    }
                    if (bool != null) {
                        jSONObject.put("float_window", bool.booleanValue());
                        jSONObject2.put("float_window", bool.booleanValue());
                    }
                    C1817510xHu c1817510xHu = C1817510xHu.LIZ;
                    XrRoomInfo xrRoomInfoLIZJ = C1817510xHu.LIZJ();
                    if (xrRoomInfoLIZJ != null && xrRoomInfoLIZJ.LJI != null) {
                        XrRoomInfo xrRoomInfoLIZJ2 = C1817510xHu.LIZJ();
                        if (xrRoomInfoLIZJ2 != null && (xrEvnModel4 = xrRoomInfoLIZJ2.LJI) != null) {
                            numValueOf9 = Integer.valueOf(xrEvnModel4.getSelfUp());
                        } else {
                            numValueOf9 = null;
                        }
                        jSONObject.put("self_up", numValueOf9);
                        XrRoomInfo xrRoomInfoLIZJ3 = C1817510xHu.LIZJ();
                        if (xrRoomInfoLIZJ3 != null && (xrEvnModel3 = xrRoomInfoLIZJ3.LJI) != null) {
                            numValueOf10 = Integer.valueOf(xrEvnModel3.getSelfUp());
                        } else {
                            numValueOf10 = null;
                        }
                        jSONObject.put("self_down", numValueOf10);
                        XrRoomInfo xrRoomInfoLIZJ4 = C1817510xHu.LIZJ();
                        if (xrRoomInfoLIZJ4 != null && (xrEvnModel2 = xrRoomInfoLIZJ4.LJI) != null) {
                            numValueOf11 = Integer.valueOf(xrEvnModel2.getOtherUp());
                        } else {
                            numValueOf11 = null;
                        }
                        jSONObject.put("other_up", numValueOf11);
                        XrRoomInfo xrRoomInfoLIZJ5 = C1817510xHu.LIZJ();
                        if (xrRoomInfoLIZJ5 != null && (xrEvnModel = xrRoomInfoLIZJ5.LJI) != null) {
                            numValueOf12 = Integer.valueOf(xrEvnModel.getOtherDown());
                        }
                        jSONObject.put("other_down", numValueOf12);
                    }
                    if (str11 != null) {
                        jSONObject.put("room_service_type", str11);
                        jSONObject2.put("room_service_type", str11);
                    }
                    jSONObject.put("is_debug_mode", "0");
                    jSONObject2.put("is_debug_mode", "0");
                    xrRtcMonitorHelper.getClass();
                    XrRtcMonitorHelper.LJJJI("video_call_dev_performance_monitor_overall", jSONObject, jSONObject2, null);
                }
            }
        };
    }

    public static void LIZIZ(Context context, Intent intent) {
        IXrUserApi iXrUserApiLIZ;
        Float fValueOf;
        if (context == null || intent == null) {
            return;
        }
        boolean z = false;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrUserApi.class, false);
        if (serviceFromMap != null) {
            iXrUserApiLIZ = (IXrUserApi) serviceFromMap;
        } else {
            iXrUserApiLIZ = XrUserImpl.LIZ();
        }
        if (iXrUserApiLIZ != null && iXrUserApiLIZ.isLogin()) {
            int intExtra = intent.getIntExtra("level", -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            int intExtra3 = intent.getIntExtra("status", -1);
            float intExtra4 = intent.getIntExtra("temperature", -1) / 10.0f;
            if (intExtra3 == 2 || intExtra3 == 5) {
                z = true;
            }
            float f2 = (intExtra * 100.0f) / intExtra2;
            i = Float.valueOf(intExtra4);
            j = Integer.valueOf(intExtra);
            k = Integer.valueOf(intExtra2);
            l = Boolean.valueOf(z);
            if (f2 <= 0.0f) {
                fValueOf = Float.valueOf(0.0f);
            } else if (f2 >= 100.0f) {
                fValueOf = Float.valueOf(100.0f);
            } else {
                fValueOf = Float.valueOf(f2);
            }
            f7405m = fValueOf;
        }
    }
}
