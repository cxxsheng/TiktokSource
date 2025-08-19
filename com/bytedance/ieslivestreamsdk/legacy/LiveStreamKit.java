package com.bytedance.ieslivestreamsdk.legacy;

import X.AbstractC626450Oau;
import X.AbstractC627160Oc3;
import X.C0OZI;
import X.C627040Obr;
import X.C627050Obs;
import X.C627060Obt;
import X.C627090Obw;
import X.C627110Oby;
import X.C627120Obz;
import X.C627130Oc0;
import X.C627140Oc1;
import X.C627180Oc5;
import X.C627360OcN;
import X.C627450OcW;
import X.C627660Ocr;
import X.InterfaceC627320OcJ;
import X.InterfaceC627350OcM;
import X.InterfaceC627430OcU;
import X.InterfaceC627460OcX;
import X.RunnableC625720OZj;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ieslivestreamsdk.legacy.sdkparams.SdkParamsManager;
import com.bytedance.ieslivestreamsdk.log.LiveStreamLogService;
import com.bytedance.ieslivestreamsdk.manager.IESScene;
import com.bytedance.live.pipenode.VeLivePipeNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.SurfaceWithExtData;
import com.ss.avframework.capture.audio.AudioRecordThread;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.MediaSource;
import com.ss.avframework.engine.MediaTrack;
import com.ss.avframework.engine.SITICalculator;
import com.ss.avframework.engine.VeLivePusherNode;
import com.ss.avframework.engine.VsyncModule;
import com.ss.avframework.livestreamv2.IInputAudioStream;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.IPreMixControl;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.LiveStreamOption;
import com.ss.avframework.livestreamv2.LiveStreamReport;
import com.ss.avframework.livestreamv2.capture.IExternalCameraControl;
import com.ss.avframework.livestreamv2.control.IVideoCapturerControl;
import com.ss.avframework.livestreamv2.core.IAudioDeviceControl;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.IPushFrameAfterCapture;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.core.audiorecord.IAudioRecordManager;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.livestreamv2.recorder.IRecorderManager;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.player.IAVPlayer;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.NodeShare;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TEBundle;
import com.ss.optimizer.live.sdk.dns.IDns;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.push.BuildConfig;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class LiveStreamKit extends LiveCore {
    public IAudioDeviceControl audioDeviceControl;
    public IAudioRecordManager audioRecorderMgr;
    public IExternalCameraControl externalCameraControl;
    public IFilterManager filterManager;
    public ILayerControl layerControl;
    public final C627060Obt listenerManager;
    public final LiveCore liveCore;
    public C0OZI liveCoreAdaption;
    public final LiveStreamBuilder liveSteamBuilder;
    public LiveStreamLogService liveStreamLogService;
    public SafeHandlerThread logUploadThread;
    public Handler logUploadThreadHandler;
    public IInputAudioStream originInputAudioStream;
    public IInputVideoStream originInputVideoStream;
    public C627110Oby pipelineManager;
    public IPreMixControl preMixControl;
    public IRecorderManager recorderManager;
    public IRenderFilter renderFilter;
    public final String sdkParams;
    public SdkParamsManager sdkParamsManager;
    public final boolean useLiveCore;
    public IVideoCapturerControl videoCapturerControl;
    public SafeHandlerThread workThread;
    public Handler workThreadHandler;

    /* renamed from: com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_-1079041407_com_ss_avframework_livestreamv2_core_LiveCore_stop, reason: not valid java name */
    public static void m571x1a288ece(LiveCore liveCore) {
        if (HeliosOptimize.shouldSkip(9200027, liveCore)) {
            liveCore.stop();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200027, liveCore, objArr)) {
            liveCore.stop();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1079041407);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200027, "com/ss/avframework/livestreamv2/core/LiveCore", "stop", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.stop();
    }

    /* renamed from: com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_-1303144815_com_ss_avframework_livestreamv2_core_LiveCore_startAudioCapture, reason: not valid java name */
    public static void m572xe461cd07(LiveCore liveCore) {
        if (HeliosOptimize.shouldSkip(9200023, liveCore)) {
            liveCore.startAudioCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200023, liveCore, objArr)) {
            liveCore.startAudioCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1303144815);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200023, "com/ss/avframework/livestreamv2/core/LiveCore", "startAudioCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.startAudioCapture();
    }

    /* renamed from: com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_-1825523064_com_ss_avframework_livestreamv2_core_LiveCore_stopVideoCapture, reason: not valid java name */
    public static void m573x7dfc8ca6(LiveCore liveCore, Object obj) {
        if (HeliosOptimize.shouldSkip(9200019, liveCore)) {
            liveCore.stopVideoCapture(obj);
            return;
        }
        Object[] objArr = {obj};
        if (HeliosOptimize.shouldSkip(9200019, liveCore, objArr)) {
            liveCore.stopVideoCapture(obj);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/Object;)V");
        extraInfo.setHashTokenValue(-1825523064);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200019, "com/ss/avframework/livestreamv2/core/LiveCore", "stopVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.stopVideoCapture(obj);
    }

    /* renamed from: com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_-2017008980_com_ss_avframework_livestreamv2_core_LiveCore_resume, reason: not valid java name */
    public static void m574x25c9ab0b(LiveCore liveCore) {
        if (HeliosOptimize.shouldSkip(9200026, liveCore)) {
            liveCore.resume();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200026, liveCore, objArr)) {
            liveCore.resume();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-2017008980);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200026, "com/ss/avframework/livestreamv2/core/LiveCore", "resume", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.resume();
    }

    /* renamed from: com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_-24785934_com_ss_avframework_livestreamv2_core_LiveCore_setAudioMute, reason: not valid java name */
    public static void m575x448816c0(LiveCore liveCore, boolean z, Object obj) {
        if (HeliosOptimize.shouldSkip(9200025, liveCore)) {
            liveCore.setAudioMute(z, obj);
            return;
        }
        Object[] objArr = {Boolean.valueOf(z), obj};
        if (HeliosOptimize.shouldSkip(9200025, liveCore, objArr)) {
            liveCore.setAudioMute(z, obj);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/Object;)V");
        extraInfo.setHashTokenValue(-24785934);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200025, "com/ss/avframework/livestreamv2/core/LiveCore", "setAudioMute", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.setAudioMute(z, obj);
    }

    /* renamed from: com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_-451363000_com_ss_avframework_livestreamv2_core_LiveCore_resume, reason: not valid java name */
    public static void m576xca1edf68(LiveCore liveCore, Object obj) {
        if (HeliosOptimize.shouldSkip(9200026, liveCore)) {
            liveCore.resume(obj);
            return;
        }
        Object[] objArr = {obj};
        if (HeliosOptimize.shouldSkip(9200026, liveCore, objArr)) {
            liveCore.resume(obj);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/Object;)V");
        extraInfo.setHashTokenValue(-451363000);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200026, "com/ss/avframework/livestreamv2/core/LiveCore", "resume", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.resume(obj);
    }

    /* renamed from: com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_-535401935_com_ss_avframework_livestreamv2_core_LiveCore_stopAudioCapture, reason: not valid java name */
    public static void m577xf9719c40(LiveCore liveCore) {
        if (HeliosOptimize.shouldSkip(9200024, liveCore)) {
            liveCore.stopAudioCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200024, liveCore, objArr)) {
            liveCore.stopAudioCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-535401935);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200024, "com/ss/avframework/livestreamv2/core/LiveCore", "stopAudioCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.stopAudioCapture();
    }

    /* renamed from: com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_-976142219_com_ss_avframework_livestreamv2_core_LiveCore_pause, reason: not valid java name */
    public static void m578x523647ee(LiveCore liveCore) {
        if (HeliosOptimize.shouldSkip(9200020, liveCore)) {
            liveCore.pause();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200020, liveCore, objArr)) {
            liveCore.pause();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-976142219);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200020, "com/ss/avframework/livestreamv2/core/LiveCore", "pause", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.pause();
    }

    public static void com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_1030244045_com_ss_avframework_livestreamv2_core_LiveCore_stopAudioCapture(LiveCore liveCore, Object obj) {
        if (HeliosOptimize.shouldSkip(9200024, liveCore)) {
            liveCore.stopAudioCapture(obj);
            return;
        }
        Object[] objArr = {obj};
        if (HeliosOptimize.shouldSkip(9200024, liveCore, objArr)) {
            liveCore.stopAudioCapture(obj);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/Object;)V");
        extraInfo.setHashTokenValue(1030244045);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200024, "com/ss/avframework/livestreamv2/core/LiveCore", "stopAudioCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.stopAudioCapture(obj);
    }

    public static void com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_1275528672_com_ss_avframework_livestreamv2_core_LiveCore_setAudioMute(LiveCore liveCore, boolean z, String str) {
        if (HeliosOptimize.shouldSkip(9200025, liveCore)) {
            liveCore.setAudioMute(z, str);
            return;
        }
        Object[] objArr = {Boolean.valueOf(z), str};
        if (HeliosOptimize.shouldSkip(9200025, liveCore, objArr)) {
            liveCore.setAudioMute(z, str);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
        extraInfo.setHashTokenValue(1275528672);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200025, "com/ss/avframework/livestreamv2/core/LiveCore", "setAudioMute", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.setAudioMute(z, str);
    }

    public static void com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_136055372_com_ss_avframework_livestreamv2_core_LiveCore_startVideoCapture(LiveCore liveCore) {
        if (HeliosOptimize.shouldSkip(9200018, liveCore)) {
            liveCore.startVideoCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200018, liveCore, objArr)) {
            liveCore.startVideoCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(136055372);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200018, "com/ss/avframework/livestreamv2/core/LiveCore", "startVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.startVideoCapture();
    }

    public static void com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_1573658402_com_ss_avframework_livestreamv2_core_LiveCore_release(LiveCore liveCore, Object obj) {
        if (HeliosOptimize.shouldSkip(9200022, liveCore)) {
            liveCore.release(obj);
            return;
        }
        Object[] objArr = {obj};
        if (HeliosOptimize.shouldSkip(9200022, liveCore, objArr)) {
            liveCore.release(obj);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/Object;)V");
        extraInfo.setHashTokenValue(1573658402);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200022, "com/ss/avframework/livestreamv2/core/LiveCore", BuildConfig.BUILD_TYPE, liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.release(obj);
    }

    public static void com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_1701701352_com_ss_avframework_livestreamv2_core_LiveCore_startVideoCapture(LiveCore liveCore, Object obj) {
        if (HeliosOptimize.shouldSkip(9200018, liveCore)) {
            liveCore.startVideoCapture(obj);
            return;
        }
        Object[] objArr = {obj};
        if (HeliosOptimize.shouldSkip(9200018, liveCore, objArr)) {
            liveCore.startVideoCapture(obj);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/Object;)V");
        extraInfo.setHashTokenValue(1701701352);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200018, "com/ss/avframework/livestreamv2/core/LiveCore", "startVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.startVideoCapture(obj);
    }

    public static void com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_2064008444_com_ss_avframework_livestreamv2_core_LiveCore_setAudioMute(LiveCore liveCore, boolean z, Object obj, String str) {
        if (HeliosOptimize.shouldSkip(9200025, liveCore)) {
            liveCore.setAudioMute(z, obj, str);
            return;
        }
        Object[] objArr = {Boolean.valueOf(z), obj, str};
        if (HeliosOptimize.shouldSkip(9200025, liveCore, objArr)) {
            liveCore.setAudioMute(z, obj, str);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/Object;Ljava/lang/String;)V");
        extraInfo.setHashTokenValue(2064008444);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200025, "com/ss/avframework/livestreamv2/core/LiveCore", "setAudioMute", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.setAudioMute(z, obj, str);
    }

    public static void com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_262501165_com_ss_avframework_livestreamv2_core_LiveCore_startAudioCapture(LiveCore liveCore, Object obj) {
        if (HeliosOptimize.shouldSkip(9200023, liveCore)) {
            liveCore.startAudioCapture(obj);
            return;
        }
        Object[] objArr = {obj};
        if (HeliosOptimize.shouldSkip(9200023, liveCore, objArr)) {
            liveCore.startAudioCapture(obj);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/Object;)V");
        extraInfo.setHashTokenValue(262501165);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200023, "com/ss/avframework/livestreamv2/core/LiveCore", "startAudioCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.startAudioCapture(obj);
    }

    public static void com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_589503761_com_ss_avframework_livestreamv2_core_LiveCore_pause(LiveCore liveCore, Object obj) {
        if (HeliosOptimize.shouldSkip(9200020, liveCore)) {
            liveCore.pause(obj);
            return;
        }
        Object[] objArr = {obj};
        if (HeliosOptimize.shouldSkip(9200020, liveCore, objArr)) {
            liveCore.pause(obj);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/Object;)V");
        extraInfo.setHashTokenValue(589503761);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200020, "com/ss/avframework/livestreamv2/core/LiveCore", "pause", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.pause(obj);
    }

    public static void com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_646036950_com_ss_avframework_livestreamv2_core_LiveCore_setAudioMute(LiveCore liveCore, boolean z) {
        if (HeliosOptimize.shouldSkip(9200025, liveCore)) {
            liveCore.setAudioMute(z);
            return;
        }
        Object[] objArr = {Boolean.valueOf(z)};
        if (HeliosOptimize.shouldSkip(9200025, liveCore, objArr)) {
            liveCore.setAudioMute(z);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Z)V");
        extraInfo.setHashTokenValue(646036950);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200025, "com/ss/avframework/livestreamv2/core/LiveCore", "setAudioMute", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.setAudioMute(z);
    }

    public static void com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_671015378_com_ss_avframework_livestreamv2_core_LiveCore_start(LiveCore liveCore, List list) {
        if (HeliosOptimize.shouldSkip(9200017, liveCore)) {
            liveCore.start((List<String>) list);
            return;
        }
        Object[] objArr = {list};
        if (HeliosOptimize.shouldSkip(9200017, liveCore, objArr)) {
            liveCore.start((List<String>) list);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/util/List;)V");
        extraInfo.setHashTokenValue(671015378);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200017, "com/ss/avframework/livestreamv2/core/LiveCore", "start", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.start((List<String>) list);
    }

    public static void com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_675282135_com_ss_avframework_livestreamv2_core_LiveCore_switchVideoCapture(LiveCore liveCore, int i) {
        if (HeliosOptimize.shouldSkip(9200021, liveCore)) {
            liveCore.switchVideoCapture(i);
            return;
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(9200021, liveCore, objArr)) {
            liveCore.switchVideoCapture(i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
        extraInfo.setHashTokenValue(675282135);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200021, "com/ss/avframework/livestreamv2/core/LiveCore", "switchVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.switchVideoCapture(i);
    }

    public static void com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_706477363_com_ss_avframework_livestreamv2_core_LiveCore_switchVideoCapture(LiveCore liveCore, int i, Object obj) {
        if (HeliosOptimize.shouldSkip(9200021, liveCore)) {
            liveCore.switchVideoCapture(i, obj);
            return;
        }
        Object[] objArr = {Integer.valueOf(i), obj};
        if (HeliosOptimize.shouldSkip(9200021, liveCore, objArr)) {
            liveCore.switchVideoCapture(i, obj);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(ILjava/lang/Object;)V");
        extraInfo.setHashTokenValue(706477363);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200021, "com/ss/avframework/livestreamv2/core/LiveCore", "switchVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.switchVideoCapture(i, obj);
    }

    public static void com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_8012422_com_ss_avframework_livestreamv2_core_LiveCore_release(LiveCore liveCore) {
        if (HeliosOptimize.shouldSkip(9200022, liveCore)) {
            liveCore.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200022, liveCore, objArr)) {
            liveCore.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(8012422);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200022, "com/ss/avframework/livestreamv2/core/LiveCore", BuildConfig.BUILD_TYPE, liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.release();
    }

    public static void com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_903798252_com_ss_avframework_livestreamv2_core_LiveCore_stopVideoCapture(LiveCore liveCore) {
        if (HeliosOptimize.shouldSkip(9200019, liveCore)) {
            liveCore.stopVideoCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200019, liveCore, objArr)) {
            liveCore.stopVideoCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(903798252);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200019, "com/ss/avframework/livestreamv2/core/LiveCore", "stopVideoCapture", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.stopVideoCapture();
    }

    public final C627110Oby getPipelineManager() {
        return this.pipelineManager;
    }

    private final C627130Oc0 getLinkNode() {
        return (C627130Oc0) this.pipelineManager.LIZIZ(C627130Oc0.class);
    }

    private final C627660Ocr getScreenCaptureNode() {
        VeLivePipeNode veLivePipeNodeLIZIZ = this.pipelineManager.LIZIZ(InterfaceC627320OcJ.class);
        if (!(veLivePipeNodeLIZIZ instanceof C627660Ocr)) {
            veLivePipeNodeLIZIZ = null;
        }
        return (C627660Ocr) veLivePipeNodeLIZIZ;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public IAudioDeviceControl getAudioDeviceControl() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getAudioDeviceControl()");
        return this.audioDeviceControl;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IExternalCameraControl getExternalCameraController() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getExternalCameraController()");
        return this.externalCameraControl;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public ILayerControl getLayerControl() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getLayerControl()");
        return this.layerControl;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputAudioStream getOriginInputAudioStream() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getOriginInputAudioStream()");
        return this.originInputAudioStream;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputVideoStream getOriginInputVideoStream() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getOriginInputVideoStream()");
        return this.originInputVideoStream;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IPreMixControl getPreMixControl() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getPreMixControl()");
        return this.preMixControl;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IRecorderManager getRecorderMgr() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getRecorderMgr()");
        return this.recorderManager;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IVideoCapturerControl getVideoCapturerControl() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getVideoCapturerControl()");
        return this.videoCapturerControl;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IFilterManager getVideoFilterMgr() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getVideoFilterMgr()");
        return this.filterManager;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean audioMute() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.audioMute()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return false;
        }
        return liveCore.audioMute();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputAudioStream createInputAudioStream() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.createInputAudioStream()");
        return new InputAudioStreamImpl(this.liveCore, this.useLiveCore, false, null);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputVideoStream createInputVideoStream() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.createInputVideoStream()");
        return new InputVideoStreamImpl(this.liveCore, this.useLiveCore, false, this.pipelineManager, null);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public IAVPlayer createPlayer() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.createPlayer()");
        return new AVPlayerImpl(this.liveCore, this.useLiveCore);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public int getAudioBitrate() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getAudioBitrate()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return -1;
        }
        return liveCore.getAudioBitrate();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IAudioRecordManager getAudioRecorderMgr() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getAudioRecorderMgr()");
        if (this.audioRecorderMgr == null) {
            this.audioRecorderMgr = new AudioRecordManagerImpl(this.liveCore, this.useLiveCore);
        }
        return this.audioRecorderMgr;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public View getCurrentDisplay() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getCurrentDisplay()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return null;
        }
        return liveCore.getCurrentDisplay();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public String getLocalRenderName() {
        LiveCore liveCore;
        String localRenderName;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getLocalRenderName()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null || (localRenderName = liveCore.getLocalRenderName()) == null) {
            return "";
        }
        return localRenderName;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public LiveStreamOption getOption() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getOption()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return null;
        }
        return liveCore.getOption();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public boolean getPreviewFitMode() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getPreviewFitMode()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return false;
        }
        return liveCore.getPreviewFitMode();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public IRenderFilter getRenderFilter() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getRenderFilter()");
        if (this.renderFilter == null) {
            this.renderFilter = new RenderFilterImpl(this.liveCore, this.useLiveCore);
        }
        return this.renderFilter;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public SITICalculator getSITICalculator() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getSITICalculator()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return null;
        }
        return liveCore.getSITICalculator();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public int getScreenAudioLevel() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getScreenAudioLevel()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return -1;
        }
        return liveCore.getScreenAudioLevel();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int getVideoCaptureDevice() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getVideoCaptureDevice()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return -1;
        }
        return liveCore.getVideoCaptureDevice();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public VsyncModule getVsyncModule() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getVsyncModule()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return null;
        }
        return liveCore.getVsyncModule();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public boolean isCameraRunning() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.isCameraRunning()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return false;
        }
        return liveCore.isCameraRunning();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public boolean isMicRunning() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.isMicRunning()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return false;
        }
        return liveCore.isMicRunning();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public boolean isPushingBlackFrame() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.isPushingBlackFrame()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return false;
        }
        return liveCore.isPushingBlackFrame();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public boolean isScreenCaptureRunning() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.isScreenCaptureRunning()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return false;
        }
        return liveCore.isScreenCaptureRunning();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean isStreaming() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.isStreaming()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return false;
        }
        return liveCore.isStreaming();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void requestKeyFrame() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.requestKeyFrame()");
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.requestKeyFrame();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public int startAudioPlayer() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.startAudioPlayer()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return -1;
        }
        return liveCore.startAudioPlayer();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public int stopAudioPlayer() {
        LiveCore liveCore;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.stopAudioPlayer()");
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return -1;
        }
        return liveCore.stopAudioPlayer();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public AudioDeviceModule getADM() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getADM()");
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore == null) {
                return null;
            }
            return liveCore.getADM();
        }
        VeLivePipeNode veLivePipeNodeLIZIZ = this.pipelineManager.LIZIZ(InterfaceC627350OcM.class);
        if (!(veLivePipeNodeLIZIZ instanceof C627050Obs)) {
            veLivePipeNodeLIZIZ = null;
        }
        C627050Obs c627050Obs = (C627050Obs) veLivePipeNodeLIZIZ;
        if (c627050Obs == null) {
            return null;
        }
        return c627050Obs.c;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IAudioFilterManager getAudioFilterMgr() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getAudioFilterMgr()");
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore == null) {
                return null;
            }
            return liveCore.getAudioFilterMgr();
        }
        VeLivePipeNode veLivePipeNodeLIZIZ = this.pipelineManager.LIZIZ(InterfaceC627350OcM.class);
        if (!(veLivePipeNodeLIZIZ instanceof C627050Obs)) {
            veLivePipeNodeLIZIZ = null;
        }
        C627050Obs c627050Obs = (C627050Obs) veLivePipeNodeLIZIZ;
        if (c627050Obs == null) {
            return null;
        }
        return c627050Obs.g;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public JSONObject getDebugInfo() {
        JSONObject debugInfo;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getDebugInfo()");
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null && (debugInfo = liveCore.getDebugInfo()) != null) {
                return debugInfo;
            }
            return new JSONObject();
        }
        return new JSONObject();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public LiveCore.Builder getInternalBuilder() {
        LiveCore.Builder builder;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getInternalBuilder()");
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null && (builder = liveCore.getBuilder()) != null) {
                return builder;
            }
            return new LiveCore.Builder();
        }
        LiveStreamBuilder liveStreamBuilder = this.pipelineManager.LIZIZ;
        if (!(liveStreamBuilder instanceof LiveCore.Builder)) {
            liveStreamBuilder = null;
        }
        LiveCore.Builder builder2 = (LiveCore.Builder) liveStreamBuilder;
        if (builder2 == null) {
            return new LiveCore.Builder();
        }
        return builder2;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public List<String> getUrls() {
        List<String> urls;
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.getUrls()");
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null && (urls = liveCore.getUrls()) != null) {
                return urls;
            }
            return new ArrayList();
        }
        return new ArrayList();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void resetSdkParams() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.resetSdkParams()");
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.resetSdkParams();
                return;
            }
            return;
        }
        LiveCore liveCore2 = this.liveCore;
        if (liveCore2 != null) {
            liveCore2.resetSdkParams();
        }
        C627140Oc1 c627140Oc1 = this.pipelineManager.LIZ;
        if (c627140Oc1 == null) {
            return;
        }
        c627140Oc1.nativeResetSdkParams(c627140Oc1.LIZIZ);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void startAudioCapture() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.startAudioCapture()");
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                m572xe461cd07(liveCore);
                return;
            }
            return;
        }
        InterfaceC627430OcU interfaceC627430OcU = (InterfaceC627430OcU) this.pipelineManager.LIZIZ(InterfaceC627350OcM.class);
        if (interfaceC627430OcU != null) {
            interfaceC627430OcU.setStatus(VeLivePipeNode.VeLiveStatusPlaying);
        }
        apiPrint("startAudioCapture", "");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void stop() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.stop()");
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                m571x1a288ece(liveCore);
                return;
            }
            return;
        }
        C0OZI c0ozi = this.liveCoreAdaption;
        if (c0ozi != null) {
            c0ozi.LJFF();
        }
        VeLivePusherNode veLivePusherNode = (VeLivePusherNode) this.pipelineManager.LIZIZ(VeLivePusherNode.class);
        if (veLivePusherNode == null) {
            return;
        }
        veLivePusherNode.setStatus(VeLivePipeNode.VeLiveStatusNull);
        veLivePusherNode.stopPush();
        veLivePusherNode.stopAudioCapture();
        veLivePusherNode.stopVideoCapture();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void unregisterScreenAudioPlayBack() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.unregisterScreenAudioPlayBack()");
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.unregisterScreenAudioPlayBack();
                return;
            }
            return;
        }
        C627660Ocr screenCaptureNode = getScreenCaptureNode();
        if (screenCaptureNode == null) {
            return;
        }
        C627450OcW c627450OcW = screenCaptureNode.y;
        if (c627450OcW != null) {
            com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = c627450OcW.LIZIZ;
            Intrinsics.checkNotNull(audioDeviceModule);
            audioDeviceModule.enableOuterAudioFarend(false);
        }
        screenCaptureNode.y = null;
        screenCaptureNode.LJIIIZ(null);
        screenCaptureNode.LJII();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void pause() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.pause()");
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                m578x523647ee(liveCore);
                return;
            }
            return;
        }
        C627660Ocr screenCaptureNode = getScreenCaptureNode();
        if (screenCaptureNode != null) {
            screenCaptureNode.LJIILL(2);
        }
        apiPrint("pause", "");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void resume() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.resume()");
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                m574x25c9ab0b(liveCore);
                return;
            }
            return;
        }
        C627660Ocr screenCaptureNode = getScreenCaptureNode();
        if (screenCaptureNode != null) {
            screenCaptureNode.LJIILL(1);
        }
        apiPrint("resume", "");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void startVideoCapture() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.startVideoCapture()");
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_136055372_com_ss_avframework_livestreamv2_core_LiveCore_startVideoCapture(liveCore);
                return;
            }
            return;
        }
        InterfaceC627430OcU interfaceC627430OcU = (InterfaceC627430OcU) this.pipelineManager.LIZIZ(InterfaceC627320OcJ.class);
        if (interfaceC627430OcU == null) {
            return;
        }
        interfaceC627430OcU.setStatus(VeLivePipeNode.VeLiveStatusPlaying);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void stopAudioCapture() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.stopAudioCapture()");
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                m577xf9719c40(liveCore);
                return;
            }
            return;
        }
        InterfaceC627430OcU interfaceC627430OcU = (InterfaceC627430OcU) this.pipelineManager.LIZIZ(InterfaceC627350OcM.class);
        if (interfaceC627430OcU != null) {
            interfaceC627430OcU.setStatus(VeLivePipeNode.VeLiveStatusNull);
        }
        apiPrint("stopAudioCapture", "");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void stopVideoCapture() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.stopVideoCapture()");
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_903798252_com_ss_avframework_livestreamv2_core_LiveCore_stopVideoCapture(liveCore);
                return;
            }
            return;
        }
        InterfaceC627430OcU interfaceC627430OcU = (InterfaceC627430OcU) this.pipelineManager.LIZIZ(InterfaceC627320OcJ.class);
        if (interfaceC627430OcU == null) {
            return;
        }
        interfaceC627430OcU.setStatus(VeLivePipeNode.VeLiveStatusNull);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void release() {
        LiveStreamPrinter.INSTANCE.println("LiveStreamKit.release()");
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_8012422_com_ss_avframework_livestreamv2_core_LiveCore_release(liveCore);
                return;
            }
            return;
        }
        SafeHandlerThread safeHandlerThread = this.workThread;
        VeLivePipeNode veLivePipeNode = null;
        if (safeHandlerThread != null) {
            SafeHandlerThreadPoolExecutor.unlockThread(safeHandlerThread);
            this.workThread = null;
        }
        SafeHandlerThread safeHandlerThread2 = this.logUploadThread;
        if (safeHandlerThread2 != null) {
            SafeHandlerThreadPoolExecutor.unlockThread(safeHandlerThread2);
            this.logUploadThread = null;
        }
        C0OZI c0ozi = this.liveCoreAdaption;
        if (c0ozi != null) {
            c0ozi.LJFF();
            LiveStreamLogService liveStreamLogService = c0ozi.LJ;
            if (liveStreamLogService != null) {
                liveStreamLogService.c = 0;
                try {
                    QmiHandler.removeMessages2(liveStreamLogService.a, 101);
                    QmiHandler.removeMessages2(liveStreamLogService.a, 102);
                    QmiHandler.removeMessages2(liveStreamLogService.a, 103);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.log.liv17", "rel", "java/lang/Throwable", ProfileManager.VERSION);
                }
                liveStreamLogService.p = 0;
                liveStreamLogService.w = 0L;
                liveStreamLogService.x = CameraPositionSearchWaitTime.DEFAULT;
                liveStreamLogService.y = 0;
                QmiHandler.removeMessages2(liveStreamLogService.e, 104);
            }
            c0ozi.LJFF.set(7);
        }
        apiPrint(BuildConfig.BUILD_TYPE, "");
        C627140Oc1 c627140Oc1 = this.pipelineManager.LIZ;
        if (c627140Oc1 == null) {
            return;
        }
        for (VeLivePipeNode veLivePipeNode2 : ((LinkedHashMap) c627140Oc1.LIZ).values()) {
            if (!(veLivePipeNode2 instanceof VeLivePusherNode)) {
                veLivePipeNode2.setStatus(VeLivePipeNode.VeLiveStatusNull);
                veLivePipeNode2.release();
            } else {
                veLivePipeNode = veLivePipeNode2;
            }
        }
        if (veLivePipeNode != null) {
            veLivePipeNode.setStatus(VeLivePipeNode.VeLiveStatusNull);
            veLivePipeNode.release();
        }
        ((LinkedHashMap) c627140Oc1.LIZ).clear();
        c627140Oc1.nativeReleaseDefaultPipeline(c627140Oc1.LIZIZ);
    }

    public final void setPipelineManager(C627110Oby c627110Oby) {
        Intrinsics.checkNotNullParameter(c627110Oby, "<set-?>");
        this.pipelineManager = c627110Oby;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public void setCaptureListener(ILiveStream.ILiveStreamCaptureListener iLiveStreamCaptureListener) {
        LiveCore liveCore;
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setCaptureListener(iLiveStreamCaptureListener);
        }
    }

    private final void notifyInteractEventForAdm(boolean z) {
        AudioDeviceModule adm;
        if (getInternalBuilder().getPushBase().mDelayEnableAec && (adm = getADM()) != null) {
            adm.onInteractEvent(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public void addAudioFrameAvailableListener(ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.addAudioFrameAvailableListener(listener=");
        sb.append(iAudioFrameAvailableListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.addAudioFrameAvailableListener(iAudioFrameAvailableListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void addCaptureAdaptedSizeChangedCallback(ILiveStream.CaptureAdaptedSizeChangedCallback captureAdaptedSizeChangedCallback) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.addCaptureAdaptedSizeChangedCallback(callback=");
        sb.append(captureAdaptedSizeChangedCallback);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.addCaptureAdaptedSizeChangedCallback(captureAdaptedSizeChangedCallback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void addSurfaceAvailableListener(SurfaceWithExtData surfaceWithExtData) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.addSurfaceAvailableListener(surface=");
        sb.append(surfaceWithExtData);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.addSurfaceAvailableListener(surfaceWithExtData);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.engine.AudioDeviceModule.AudioDeviceStatusObserver
    public void audioDeviceStatus(String str) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.audioDeviceStatus(message=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.audioDeviceStatus(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputAudioStream createInputAudioStream(String str) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.createInputAudioStream(name=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        return new InputAudioStreamImpl(this.liveCore, this.useLiveCore, false, str);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputVideoStream createInputVideoStream(String str) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.createInputVideoStream(name=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        return new InputVideoStreamImpl(this.liveCore, this.useLiveCore, false, this.pipelineManager, str);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void enableFpsFallback(boolean z) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.enableFpsFallback(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.enableFpsFallback(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void enableScreenAudioCaptureEchoCancellation(boolean z) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.enableScreenAudioCaptureEchoCancellation(enableAec=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.enableScreenAudioCaptureEchoCancellation(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void enableScreenAudioCaptureStereo(boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.enableScreenAudioCaptureStereo(enableStereo=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.enableScreenAudioCaptureStereo(z);
                return;
            }
            return;
        }
        C627660Ocr screenCaptureNode = getScreenCaptureNode();
        if (screenCaptureNode == null) {
            return;
        }
        screenCaptureNode.x = z;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void enableVideoMixDirectDisplay(boolean z) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.enableVideoMixDirectDisplay(videoMixDirectDisplay=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.enableVideoMixDirectDisplay(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean getAdaptedVideoResolution(int[] iArr) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.getAdaptedVideoResolution(size=");
        sb.append(iArr);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return false;
        }
        return liveCore.getAdaptedVideoResolution(iArr);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public long getAudioEncodeTimeStamp(long j) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.getAudioEncodeTimeStamp(captureMs=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return -1L;
        }
        return liveCore.getAudioEncodeTimeStamp(j);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean getLiveStreamInfo(LiveStreamReport liveStreamReport) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.getLiveStreamInfo(report=");
        sb.append(liveStreamReport);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return false;
        }
        return liveCore.getLiveStreamInfo(liveStreamReport);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public boolean getPreviewMirror(boolean z) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.getPreviewMirror(isHorizontal=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return false;
        }
        return liveCore.getPreviewMirror(z);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public double getStaticsInfoWithKey(String str) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.getStaticsInfoWithKey(key=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return 0.0d;
        }
        return liveCore.getStaticsInfoWithKey(str);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public long getTimestampForKey(int i) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.getTimestampForKey(key=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return -1L;
        }
        return liveCore.getTimestampForKey(i);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean isEnableMixer(boolean z) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.isEnableMixer(audio=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return false;
        }
        return liveCore.isEnableMixer(z);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean isMirror(boolean z) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.isMirror(horizontal=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return false;
        }
        return liveCore.isMirror(z);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.engine.AudioDeviceModule.AudioDeviceStatusObserver
    public void onAudioDeviceStatus(JSONArray jSONArray) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.onAudioDeviceStatus(json=");
        sb.append(jSONArray);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.onAudioDeviceStatus(jSONArray);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void pause(Object obj) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.pause(privacyCert=");
        sb.append(obj);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_589503761_com_ss_avframework_livestreamv2_core_LiveCore_pause(liveCore, obj);
                return;
            }
            return;
        }
        C627660Ocr screenCaptureNode = getScreenCaptureNode();
        if (screenCaptureNode == null) {
            return;
        }
        screenCaptureNode.LJIILL(2);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void registerCameraResolutionListener(ILiveStream.CameraResolutionListener cameraResolutionListener) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.registerCameraResolutionListener(cb=");
        sb.append(cameraResolutionListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.registerCameraResolutionListener(cameraResolutionListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void registerInteractListener(LiveCore.ILiveForInteractListener iLiveForInteractListener) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.registerInteractListener(listener=");
        sb.append(iLiveForInteractListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.registerInteractListener(iLiveForInteractListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void release(Object obj) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.release(privacyCert=");
        sb.append(obj);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_1573658402_com_ss_avframework_livestreamv2_core_LiveCore_release(liveCore, obj);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public void removeAudioFrameAvailableListener(ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.removeAudioFrameAvailableListener(listener=");
        sb.append(iAudioFrameAvailableListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.removeAudioFrameAvailableListener(iAudioFrameAvailableListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void removeCaptureAdaptedSizeChangedCallback(ILiveStream.CaptureAdaptedSizeChangedCallback captureAdaptedSizeChangedCallback) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.removeCaptureAdaptedSizeChangedCallback(callback=");
        sb.append(captureAdaptedSizeChangedCallback);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.removeCaptureAdaptedSizeChangedCallback(captureAdaptedSizeChangedCallback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void removeSurfaceAvailableListener(SurfaceWithExtData surfaceWithExtData) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.removeSurfaceAvailableListener(surface=");
        sb.append(surfaceWithExtData);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.removeSurfaceAvailableListener(surfaceWithExtData);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void resume(Object obj) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.resume(privacyCert=");
        sb.append(obj);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                m576xca1edf68(liveCore, obj);
                return;
            }
            return;
        }
        C627660Ocr screenCaptureNode = getScreenCaptureNode();
        if (screenCaptureNode == null) {
            return;
        }
        screenCaptureNode.LJIILL(1);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public void setAddSeiListener(ILiveStream.ILiveStreamAddSeiListener iLiveStreamAddSeiListener) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setAddSeiListener(listener=");
        sb.append(iLiveStreamAddSeiListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.setAddSeiListener(iLiveStreamAddSeiListener);
                return;
            }
            return;
        }
        this.listenerManager.LIZ = iLiveStreamAddSeiListener;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public int setAudioBitrate(int i) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setAudioBitrate(audiobitrate=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return -1;
        }
        return liveCore.setAudioBitrate(i);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioDecodedDataListener(ILiveStream.IAudioDecodedDataListener iAudioDecodedDataListener) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setAudioDecodedDataListener(listener=");
        sb.append(iAudioDecodedDataListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setAudioDecodedDataListener(iAudioDecodedDataListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioFrameAvailableListener(ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setAudioFrameAvailableListener(listener=");
        sb.append(iAudioFrameAvailableListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setAudioFrameAvailableListener(iAudioFrameAvailableListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioInterruptMode(ILiveStream.AudioInterruptMode audioInterruptMode) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setAudioInterruptMode(mode=");
        sb.append(audioInterruptMode);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setAudioInterruptMode(audioInterruptMode);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioMute(boolean z) throws JSONException {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setAudioMute(mute=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_646036950_com_ss_avframework_livestreamv2_core_LiveCore_setAudioMute(liveCore, z);
                return;
            }
            return;
        }
        AudioDeviceModule adm = getADM();
        if (adm == null) {
            return;
        }
        adm.setMicMute(z);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setBackGroundPhotoPath(String str) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setBackGroundPhotoPath(photoPath=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.setBackGroundPhotoPath(str);
                return;
            }
            return;
        }
        C627660Ocr screenCaptureNode = getScreenCaptureNode();
        if (screenCaptureNode == null) {
            return;
        }
        screenCaptureNode.LJIIJ(str);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setDataListener(ILiveStream.ILiveStreamDataListener iLiveStreamDataListener) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setDataListener(listener=");
        sb.append(iLiveStreamDataListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.setDataListener(iLiveStreamDataListener);
                return;
            }
            return;
        }
        this.listenerManager.LIZLLL = iLiveStreamDataListener;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setDisplayMixBgColor(int i) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setDisplayMixBgColor(bgColor=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setDisplayMixBgColor(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setDisplayPlanarRender(boolean z) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setDisplayPlanarRender(planarRender=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setDisplayPlanarRender(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setDns(IDns iDns) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setDns(dns=");
        sb.append(iDns);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setDns(iDns);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setEnableServerMix(boolean z) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setEnableServerMix(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setEnableServerMix(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setErrorListener(ILiveStream.ILiveStreamErrorListener iLiveStreamErrorListener) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setErrorListener(listener=");
        sb.append(iLiveStreamErrorListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.setErrorListener(iLiveStreamErrorListener);
                return;
            }
            return;
        }
        this.listenerManager.LIZJ = iLiveStreamErrorListener;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setInfoListener(ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setInfoListener(listener=");
        sb.append(iLiveStreamInfoListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.setInfoListener(iLiveStreamInfoListener);
                return;
            }
            return;
        }
        this.listenerManager.LJ = iLiveStreamInfoListener;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setLowPowerLevel(int i) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setLowPowerLevel(level=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setLowPowerLevel(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setOption(LiveStreamOption liveStreamOption) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setOption(bundle=");
        sb.append(liveStreamOption);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setOption(liveStreamOption);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setOriginAudioTrack(String str) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setOriginAudioTrack(track=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setOriginAudioTrack(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setPreviewFitMode(boolean z) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setPreviewFitMode(fitMode=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setPreviewFitMode(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setPublishMixBgColor(int i) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setPublishMixBgColor(bgColor=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setPublishMixBgColor(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setPublishPlanarRender(boolean z) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setPublishPlanarRender(planarRender=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setPublishPlanarRender(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setPushStreamAfterServerMix(boolean z) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setPushStreamAfterServerMix(b=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setPushStreamAfterServerMix(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setRadioModeBgBitmap(Bitmap bitmap) {
        LiveCore liveCore;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setRadioModeBgBitmap(bitmap=");
        sb.append(bitmap);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setRadioModeBgBitmap(bitmap);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setScreenInteralAudioVolume(float f) {
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModuleLJ;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setScreenInteralAudioVolume(volume=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.setScreenInteralAudioVolume(f);
                return;
            }
            return;
        }
        C627660Ocr screenCaptureNode = getScreenCaptureNode();
        if (screenCaptureNode == null || (audioDeviceModuleLJ = screenCaptureNode.LJ()) == null) {
            return;
        }
        audioDeviceModuleLJ.setInnerRecordAudioRecord(f);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setScreenMicAudioVolume(float f) {
        com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setScreenMicAudioVolume(volume=");
        sb.append(f);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.setScreenMicAudioVolume(f);
                return;
            }
            return;
        }
        VeLivePipeNode veLivePipeNodeLIZIZ = this.pipelineManager.LIZIZ(InterfaceC627350OcM.class);
        if (!(veLivePipeNodeLIZIZ instanceof C627050Obs)) {
            veLivePipeNodeLIZIZ = null;
        }
        C627050Obs c627050Obs = (C627050Obs) veLivePipeNodeLIZIZ;
        if (c627050Obs == null || (audioDeviceModule = c627050Obs.a) == null) {
            return;
        }
        audioDeviceModule.setMicVolume(f);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setSeiCurrentShiftDiffTime(long j) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setSeiCurrentShiftDiffTime(diff=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.setSeiCurrentShiftDiffTime(j);
                return;
            }
            return;
        }
        VeLivePusherNode veLivePusherNode = (VeLivePusherNode) this.pipelineManager.LIZIZ(VeLivePusherNode.class);
        if (veLivePusherNode == null) {
            return;
        }
        TEBundle tEBundle = new TEBundle();
        tEBundle.setLong("sei_current_shift_diff_time", j);
        veLivePusherNode.setProperty(tEBundle);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setShouldAutoReconnect(boolean z) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setShouldAutoReconnect(enable=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setShouldAutoReconnect(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setTextureFrameAvailableListener(ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setTextureFrameAvailableListener(listener=");
        sb.append(iTextureFrameAvailableListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setTextureFrameAvailableListener(iTextureFrameAvailableListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setWarningListener(LiveCore.ILiveCoreWarningListener iLiveCoreWarningListener) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setWarningListener(listener=");
        sb.append(iLiveCoreWarningListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setWarningListener(iLiveCoreWarningListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void startVideoCapture(Object obj) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.startVideoCapture(privacyCert=");
        sb.append(obj);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_1701701352_com_ss_avframework_livestreamv2_core_LiveCore_startVideoCapture(liveCore, obj);
                return;
            }
            return;
        }
        reportLiveCoreInfo(4, 0, 0);
        InterfaceC627430OcU interfaceC627430OcU = (InterfaceC627430OcU) this.pipelineManager.LIZIZ(InterfaceC627320OcJ.class);
        if (interfaceC627430OcU == null) {
            return;
        }
        interfaceC627430OcU.setStatus(VeLivePipeNode.VeLiveStatusPlaying);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void stopAudioCapture(Object obj) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.stopAudioCapture(privacyCert=");
        sb.append(obj);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_1030244045_com_ss_avframework_livestreamv2_core_LiveCore_stopAudioCapture(liveCore, obj);
                return;
            }
            return;
        }
        InterfaceC627430OcU interfaceC627430OcU = (InterfaceC627430OcU) this.pipelineManager.LIZIZ(InterfaceC627350OcM.class);
        if (interfaceC627430OcU == null) {
            return;
        }
        interfaceC627430OcU.setStatus(VeLivePipeNode.VeLiveStatusNull);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void stopVideoCapture(Object obj) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.stopVideoCapture(privacyCert=");
        sb.append(obj);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                m573x7dfc8ca6(liveCore, obj);
                return;
            }
            return;
        }
        InterfaceC627430OcU interfaceC627430OcU = (InterfaceC627430OcU) this.pipelineManager.LIZIZ(InterfaceC627320OcJ.class);
        if (interfaceC627430OcU == null) {
            return;
        }
        interfaceC627430OcU.setStatus(VeLivePipeNode.VeLiveStatusNull);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void switchAudioMode(int i) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.switchAudioMode(modeVoiceCommunication=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.switchAudioMode(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void unRegisterAudioRecordingCallback(AudioManager.AudioRecordingCallback audioRecordingCallback) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.unRegisterAudioRecordingCallback(cb=");
        sb.append(audioRecordingCallback);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.unRegisterAudioRecordingCallback(audioRecordingCallback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateSdkParams(String str) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.updateSdkParams(sdkParamsNew=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.updateSdkParams(str);
                return;
            }
            return;
        }
        SdkParamsManager sdkParamsManager = this.sdkParamsManager;
        if (sdkParamsManager != null) {
            sdkParamsManager.updateSdkParams(str);
        }
        C627140Oc1 c627140Oc1 = this.pipelineManager.LIZ;
        if (c627140Oc1 == null || str == null) {
            return;
        }
        c627140Oc1.nativeUpdateSdkparams(c627140Oc1.LIZIZ, str);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void addTextureFrameAvailableListener(ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener) {
        IFilterManager iFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.addTextureFrameAvailableListener(listener=");
        sb.append(iTextureFrameAvailableListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.addTextureFrameAvailableListener(iTextureFrameAvailableListener);
                return;
            }
            return;
        }
        C627060Obt c627060Obt = this.listenerManager;
        synchronized (c627060Obt.LJII) {
            if (iTextureFrameAvailableListener != null) {
                if (!((ArrayList) c627060Obt.LJI).contains(iTextureFrameAvailableListener)) {
                    if (((ArrayList) c627060Obt.LJI).isEmpty() && (iFilterManager = c627060Obt.LJFF) != null) {
                        iFilterManager.forceOutput2DTex(true);
                    }
                    ((ArrayList) c627060Obt.LJI).add(iTextureFrameAvailableListener);
                }
            }
        }
        this.pipelineManager.LIZ(IESScene.SCREEN_PK);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void removeTextureFrameAvailableListener(ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener) {
        IFilterManager iFilterManager;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.removeTextureFrameAvailableListener(listener=");
        sb.append(iTextureFrameAvailableListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.removeTextureFrameAvailableListener(iTextureFrameAvailableListener);
                return;
            }
            return;
        }
        C627060Obt c627060Obt = this.listenerManager;
        synchronized (c627060Obt.LJII) {
            if (iTextureFrameAvailableListener != null) {
                ((ArrayList) c627060Obt.LJI).remove(iTextureFrameAvailableListener);
                if (((ArrayList) c627060Obt.LJI).isEmpty() && (iFilterManager = c627060Obt.LJFF) != null) {
                    iFilterManager.forceOutput2DTex(false);
                }
            }
        }
        this.pipelineManager.LIZ(IESScene.SCREEN_NORMAL);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void sendSdkControlMsg(String str) {
        C627090Obw c627090Obw;
        Handler handler;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.sendSdkControlMsg(sdkParams=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.sendSdkControlMsg(str);
                return;
            }
            return;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.isNull("type") || !Intrinsics.areEqual("push", JSONObjectProtectorUtils.getString(jSONObject, "type"))) {
                    return;
                }
                final String string = JSONObjectProtectorUtils.getString(jSONObject, MiPushCommandMessage.KEY_COMMAND);
                final JSONObject jSONObject2 = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject, "params"));
                C627140Oc1 c627140Oc1 = this.pipelineManager.LIZ;
                if (c627140Oc1 == null || (c627090Obw = c627140Oc1.LIZJ) == null || (handler = c627090Obw.LIZLLL) == null) {
                    return;
                }
                handler.post(new Runnable() { // from class: com.bytedance.ieslivestreamsdk.legacy.LiveStreamKit.sendSdkControlMsg.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            LiveStreamKit liveStreamKit = LiveStreamKit.this;
                            String command = string;
                            Intrinsics.checkNotNullExpressionValue(command, "command");
                            liveStreamKit.sendSdkControlMsgInternal(command, jSONObject2);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.leg.LiveStreamKit$sendSdkControlMsg$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.leg.LiveStreamKit", "sensdcon10ms", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioDeviceInfoListener(ILiveStream.ILiveStreamAudioDeviceInfoListener iLiveStreamAudioDeviceInfoListener) throws JSONException {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setAudioDeviceInfoListener(listener=");
        sb.append(iLiveStreamAudioDeviceInfoListener);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.setAudioDeviceInfoListener(iLiveStreamAudioDeviceInfoListener);
                return;
            }
            return;
        }
        this.listenerManager.LIZIZ = iLiveStreamAudioDeviceInfoListener;
        try {
            JSONObject jSONObject = new JSONObject();
            Object obj = iLiveStreamAudioDeviceInfoListener;
            if (iLiveStreamAudioDeviceInfoListener == null) {
                obj = "";
            }
            jSONObject.put("listener", obj);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
            apiPrint("setAudioDeviceInfoListener", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.leg.LiveStreamKit", "seaudevilis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioScenario(int i) throws JSONException {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setAudioScenario(scenario=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.setAudioScenario(i);
                return;
            }
            return;
        }
        AudioDeviceModule adm = getADM();
        if (adm != null) {
            adm.setAudioScenario(i);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scenario", i);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
            apiPrint("setAudioScenario", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.leg.LiveStreamKit", "seausce3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setBackGroundPhotoPath(Bitmap bitmap) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setBackGroundPhotoPath(bitmap=");
        sb.append(bitmap);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.setBackGroundPhotoPath(bitmap);
                return;
            }
            return;
        }
        C627660Ocr screenCaptureNode = getScreenCaptureNode();
        if (screenCaptureNode == null) {
            return;
        }
        screenCaptureNode.LJIIJ(bitmap);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setDisplay(View view) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setDisplay(view=");
        sb.append(view);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setDisplay(view);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setOriginVideoTrack(String str) {
        String strName;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setOriginVideoTrack(track=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.setOriginVideoTrack(str);
                return;
            }
            return;
        }
        IInputVideoStream iInputVideoStream = this.originInputVideoStream;
        if (iInputVideoStream != null) {
            strName = iInputVideoStream.name();
        } else {
            strName = null;
        }
        if (Intrinsics.areEqual(str, strName)) {
            C627130Oc0 c627130Oc0 = (C627130Oc0) this.pipelineManager.LIZIZ(C627130Oc0.class);
            if (c627130Oc0 == null) {
                return;
            }
            c627130Oc0.c = true;
            return;
        }
        C627130Oc0 c627130Oc02 = (C627130Oc0) this.pipelineManager.LIZIZ(C627130Oc0.class);
        if (c627130Oc02 == null) {
            return;
        }
        c627130Oc02.c = false;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void start(List<String> list) {
        String str;
        String str2;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.start(urls=");
        sb.append(list);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_671015378_com_ss_avframework_livestreamv2_core_LiveCore_start(liveCore, list);
                return;
            }
            return;
        }
        C0OZI c0ozi = this.liveCoreAdaption;
        String str3 = "";
        if (c0ozi != null) {
            if (list == null || (str2 = list.get(0)) == null) {
                str2 = "";
            }
            c0ozi.LJ(str2);
        }
        VeLivePusherNode veLivePusherNode = (VeLivePusherNode) this.pipelineManager.LIZIZ(VeLivePusherNode.class);
        if (veLivePusherNode == null) {
            return;
        }
        veLivePusherNode.startVideoCapture();
        veLivePusherNode.startAudioCapture();
        if (list != null && (str = list.get(0)) != null) {
            str3 = str;
        }
        veLivePusherNode.startPush(str3);
        veLivePusherNode.setStatus(VeLivePipeNode.VeLiveStatusPlaying);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void startAudioCapture(Object obj) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.startAudioCapture(privacyCert=");
        sb.append(obj);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_262501165_com_ss_avframework_livestreamv2_core_LiveCore_startAudioCapture(liveCore, obj);
                return;
            }
            return;
        }
        reportLiveCoreInfo(7, 0, 0);
        InterfaceC627430OcU interfaceC627430OcU = (InterfaceC627430OcU) this.pipelineManager.LIZIZ(InterfaceC627350OcM.class);
        if (interfaceC627430OcU != null) {
            interfaceC627430OcU.setStatus(VeLivePipeNode.VeLiveStatusPlaying);
        }
        apiPrint("startAudioCapture", "");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void switchAudioCapture(int i) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.switchAudioCapture(audioSourceType=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.switchAudioCapture(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void switchVideoCapture(int i) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.switchVideoCapture(videoCaptureDevice=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_675282135_com_ss_avframework_livestreamv2_core_LiveCore_switchVideoCapture(liveCore, i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateSdkParams(TEBundle tEBundle) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.updateSdkParams(optBundle=");
        sb.append(tEBundle);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.updateSdkParams(tEBundle);
                return;
            }
            return;
        }
        SdkParamsManager sdkParamsManager = this.sdkParamsManager;
        if (sdkParamsManager != null) {
            sdkParamsManager.updateSdkParams(tEBundle);
        }
        C627140Oc1 c627140Oc1 = this.pipelineManager.LIZ;
        if (c627140Oc1 == null || tEBundle == null) {
            return;
        }
        long j = c627140Oc1.LIZIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("params", tEBundle));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().put(\"params\", it).toString()");
        c627140Oc1.nativeUpdateSdkparamsByBundle(j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void start(String str) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.start(url=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.start(str);
                return;
            }
            return;
        }
        C0OZI c0ozi = this.liveCoreAdaption;
        if (c0ozi != null) {
            c0ozi.LJ(str);
        }
        VeLivePusherNode veLivePusherNode = (VeLivePusherNode) this.pipelineManager.LIZIZ(VeLivePusherNode.class);
        if (veLivePusherNode == null) {
            return;
        }
        veLivePusherNode.startVideoCapture();
        veLivePusherNode.startAudioCapture();
        veLivePusherNode.startPush(str);
        veLivePusherNode.setStatus(VeLivePipeNode.VeLiveStatusPlaying);
    }

    private final void apiPrint(String str, String str2) {
        LiveStreamLogService liveStreamLogService = this.liveStreamLogService;
        if (liveStreamLogService != null) {
            liveStreamLogService.a.post(new RunnableC625720OZj(liveStreamLogService, System.currentTimeMillis(), str, str2, "new_live_core_api"));
        }
    }

    private final void enableVideoDenoise(boolean z, int i) {
        C627360OcN c627360OcN;
        AbstractC627160Oc3 abstractC627160Oc3;
        int i2;
        C627120Obz c627120Obz = (C627120Obz) this.pipelineManager.LIZIZ(C627120Obz.class);
        if (c627120Obz != null && (c627360OcN = c627120Obz.a) != null && (abstractC627160Oc3 = c627360OcN.LIZ) != null) {
            if (z) {
                i2 = abstractC627160Oc3.LIZ & (~i);
            } else {
                i2 = abstractC627160Oc3.LIZ | i;
            }
            abstractC627160Oc3.LIZ = i2;
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void adaptedVideoResolution(int i, int i2) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.adaptedVideoResolution(width=");
        sb.append(i);
        sb.append(", height=");
        sb.append(i2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.adaptedVideoResolution(i, i2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void catchMediaData(Bundle bundle, ILiveStream.CatchPicCallback catchPicCallback) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.catchMediaData(param=");
        sb.append(bundle);
        sb.append(", callback=");
        sb.append(catchPicCallback);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.catchMediaData(bundle, catchPicCallback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void catchVideo(Bundle bundle, ILiveStream.CatchVideoCallback catchVideoCallback) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.catchVideo(param=");
        sb.append(bundle);
        sb.append(", callback=");
        sb.append(catchVideoCallback);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.catchVideo(bundle, catchVideoCallback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public IPushFrameAfterCapture createPushFrameAfterCapture(int i, int i2) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.createPushFrameAfterCapture(w=");
        sb.append(i);
        sb.append(", h=");
        sb.append(i2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        return new PushFrameAfterCaptureImpl(this.liveCore, this.useLiveCore, i, i2);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public MediaTrack createTrack(MediaSource mediaSource, String str) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.createTrack(source=");
        sb.append(mediaSource);
        sb.append(", name=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return null;
        }
        return liveCore.createTrack(mediaSource, str);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public void enableAudioDeviceInputMonitor(boolean z, int i) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.enableAudioDeviceInputMonitor(enable=");
        sb.append(z);
        sb.append(", time_durantion_in_ms=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.enableAudioDeviceInputMonitor(z, i);
                return;
            }
            return;
        }
        AudioDeviceModule adm = getADM();
        if (adm == null) {
            return;
        }
        adm.enableAudioDeviceInputMonitor(z, i);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void enableMirror(boolean z, boolean z2) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.enableMirror(mirror=");
        sb.append(z);
        sb.append(", isHorizontal=");
        sb.append(z2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.enableMirror(z, z2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void enableMixer(boolean z, boolean z2) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.enableMixer(audio=");
        sb.append(z);
        sb.append(", enable=");
        sb.append(z2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.enableMixer(z, z2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void registerAudioRecordingCallback(Executor executor, AudioManager.AudioRecordingCallback audioRecordingCallback) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.registerAudioRecordingCallback(executor=");
        sb.append(executor);
        sb.append(", cb=");
        sb.append(audioRecordingCallback);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.registerAudioRecordingCallback(executor, audioRecordingCallback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setDisplay(View view, long j) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setDisplay(view=");
        sb.append(view);
        sb.append(", flags=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setDisplay(view, j);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setDisplayArea(RectF rectF, RectF rectF2) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setDisplayArea(crop=");
        sb.append(rectF);
        sb.append(", display=");
        sb.append(rectF2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setDisplayArea(rectF, rectF2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setPreviewMirror(boolean z, boolean z2) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setPreviewMirror(mirror=");
        sb.append(z);
        sb.append(", isHorizontal=");
        sb.append(z2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.setPreviewMirror(z, z2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void switchAudioCapture(int i, Object obj) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.switchAudioCapture(audioSourceType=");
        sb.append(i);
        sb.append(", privacyCert=");
        sb.append(obj);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.switchAudioCapture(i, obj);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void switchVideoCapture(int i, Object obj) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.switchVideoCapture(videoCaptureDevice=");
        sb.append(i);
        sb.append(", privacyCert=");
        sb.append(obj);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_706477363_com_ss_avframework_livestreamv2_core_LiveCore_switchVideoCapture(liveCore, i, obj);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void catchMediaData(Bundle bundle, ILiveStream.CatchMediaDataCallback catchMediaDataCallback) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.catchMediaData(param=");
        sb.append(bundle);
        sb.append(", callback=");
        sb.append(catchMediaDataCallback);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.catchMediaData(bundle, catchMediaDataCallback);
        }
    }

    public final void sendSdkControlMsgInternal(String str, JSONObject jSONObject) {
        String string;
        if (Intrinsics.areEqual("push_restart", str)) {
            if (!jSONObject.isNull("sdk_params")) {
                string = JSONObjectProtectorUtils.getString(jSONObject, "sdk_params");
            } else {
                string = null;
            }
            if (!jSONObject.isNull("force_switch_node")) {
                JSONObjectProtectorUtils.getBoolean(jSONObject, "force_switch_node");
            }
            if (!jSONObject.isNull("url")) {
                JSONObjectProtectorUtils.getString(jSONObject, "url");
            }
            if (!TextUtils.isEmpty(string)) {
                LiveStreamBuilder liveStreamBuilder = this.liveSteamBuilder;
                if (liveStreamBuilder != null) {
                    liveStreamBuilder.setupSdkParams(string);
                }
                C0OZI c0ozi = this.liveCoreAdaption;
                if (c0ozi != null) {
                    c0ozi.LIZ();
                }
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setAudioMute(boolean z, String str) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setAudioMute(mute=");
        sb.append(z);
        sb.append(", eventFrom=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_1275528672_com_ss_avframework_livestreamv2_core_LiveCore_setAudioMute(liveCore, z, str);
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.bytedance.ieslivestreamsdk.legacy.LiveStreamKit$registerScreenAudioPlayBack$1] */
    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void registerScreenAudioPlayBack(final AudioRecordThread.IAudioRecordThreadObserver iAudioRecordThreadObserver, int i) throws JSONException {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.registerScreenAudioPlayBack(observer=");
        sb.append(iAudioRecordThreadObserver);
        sb.append(", flag=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.registerScreenAudioPlayBack(iAudioRecordThreadObserver, i);
                return;
            }
            return;
        }
        C627660Ocr screenCaptureNode = getScreenCaptureNode();
        if (screenCaptureNode != null) {
            ?? r2 = new InterfaceC627460OcX() { // from class: com.bytedance.ieslivestreamsdk.legacy.LiveStreamKit.registerScreenAudioPlayBack.1
                @Override // X.InterfaceC627460OcX
                public void onAudioDataIsSilence() {
                    AudioRecordThread.IAudioRecordThreadObserver iAudioRecordThreadObserver2 = iAudioRecordThreadObserver;
                    if (iAudioRecordThreadObserver2 != null) {
                        iAudioRecordThreadObserver2.onAudioDataIsSilence();
                    }
                }

                @Override // X.InterfaceC627460OcX
                public void onError(int i2, Exception exc) {
                    AudioRecordThread.IAudioRecordThreadObserver iAudioRecordThreadObserver2 = iAudioRecordThreadObserver;
                    if (iAudioRecordThreadObserver2 != null) {
                        iAudioRecordThreadObserver2.onError(i2, exc);
                    }
                }

                @Override // X.InterfaceC627460OcX
                public void onData(ByteBuffer byteBuffer, int i2, int i3, int i4, long j) {
                    AudioRecordThread.IAudioRecordThreadObserver iAudioRecordThreadObserver2 = iAudioRecordThreadObserver;
                    if (iAudioRecordThreadObserver2 != null) {
                        iAudioRecordThreadObserver2.onData(byteBuffer, i2, i3, i4, j);
                    }
                }
            };
            C627450OcW c627450OcW = screenCaptureNode.y;
            if (c627450OcW != null) {
                com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModule = c627450OcW.LIZIZ;
                Intrinsics.checkNotNull(audioDeviceModule);
                audioDeviceModule.enableOuterAudioFarend(false);
            }
            screenCaptureNode.y = null;
            if (i == 1 && screenCaptureNode.LJ() != null) {
                com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule audioDeviceModuleLJ = screenCaptureNode.LJ();
                Intrinsics.checkNotNull(audioDeviceModuleLJ);
                C627450OcW c627450OcW2 = new C627450OcW(r2, audioDeviceModuleLJ);
                screenCaptureNode.y = c627450OcW2;
                Intrinsics.checkNotNull(c627450OcW2);
                Intrinsics.checkNotNull(screenCaptureNode.A);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mEnableScreenAudioCaptureEchoCancellation, value: ");
                C627180Oc5 c627180Oc5 = screenCaptureNode.A;
                Intrinsics.checkNotNull(c627180Oc5);
                sb2.append(c627180Oc5.LJIIIIZZ);
                AVLog.logKibana(4, "ScreenCaptureNode", StringBuilderCache.release(sb2), null);
                screenCaptureNode.LJIIIZ(screenCaptureNode.y);
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            Object obj = iAudioRecordThreadObserver;
            if (iAudioRecordThreadObserver == null) {
                obj = "";
            }
            jSONObject.put("observer", obj);
            jSONObject.put("flag", i);
            AVLog.onLiveCoreAPI("registerScreenAudioPlayBack", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            apiPrint("registerScreenAudioPlayBack", "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.leg.LiveStreamKit", "regscrauplbac", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setAudioMute(boolean z, Object obj) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setAudioMute(mute=");
        sb.append(z);
        sb.append(", privacyCert=");
        sb.append(obj);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            m575x448816c0(liveCore, z, obj);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateSdkParams(String str, ILiveStream.ISdkParamsUpdateCallback iSdkParamsUpdateCallback) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.updateSdkParams(sdkParamsNew=");
        sb.append(str);
        sb.append(", callback=");
        sb.append(iSdkParamsUpdateCallback);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.updateSdkParams(str, iSdkParamsUpdateCallback);
                return;
            }
            return;
        }
        SdkParamsManager sdkParamsManager = this.sdkParamsManager;
        if (sdkParamsManager != null) {
            sdkParamsManager.updateSdkParams(str, iSdkParamsUpdateCallback);
        }
        C627140Oc1 c627140Oc1 = this.pipelineManager.LIZ;
        if (c627140Oc1 == null || str == null) {
            return;
        }
        c627140Oc1.nativeUpdateSdkparams(c627140Oc1.LIZIZ, str);
    }

    private final void reportLiveCoreInfo(int i, int i2, int i3) {
        this.listenerManager.LIZIZ(i, i2, i3);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void addUserMetaData(String str, String str2, int i) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.addUserMetaData(key=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", flag=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.addUserMetaData(str, str2, i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public RenderVideoSink createRenderVideoSink(String str, int i, int i2) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.createRenderVideoSink(name=");
        sb.append(str);
        sb.append(", width=");
        sb.append(i);
        sb.append(", height=");
        sb.append(i2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        return new RenderVideoSinkImpl(str, i, i2, this.liveCore, this.useLiveCore);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void adaptedVideoResolution(int i, int i2, int i3) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.adaptedVideoResolution(width=");
        sb.append(i);
        sb.append(", height=");
        sb.append(i2);
        sb.append(", fps=");
        sb.append(i3);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.adaptedVideoResolution(i, i2, i3);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int addSeiField(String str, Object obj, int i) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.addSeiField(key=");
        sb.append(str);
        sb.append(", value=");
        sb.append(obj);
        sb.append(", sendTimes=");
        sb.append(i);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                return liveCore.addSeiField(str, obj, i);
            }
            return -1;
        }
        VeLivePusherNode veLivePusherNode = (VeLivePusherNode) this.pipelineManager.LIZIZ(VeLivePusherNode.class);
        if (veLivePusherNode != null) {
            return veLivePusherNode.addSeiField(str, obj, i, true, true, 0);
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void onInteractEvent(int i, int i2, Object... args) {
        ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener;
        Intrinsics.checkNotNullParameter(args, "args");
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.onInteractEvent(code1=");
        sb.append(i);
        sb.append(", code2=");
        sb.append(i2);
        sb.append(", args=");
        String string = Arrays.toString(args);
        Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
        sb.append(string);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        boolean z = false;
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                liveCore.onInteractEvent(i, i2, args);
                return;
            }
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 7 || (iLiveStreamInfoListener = this.listenerManager.LJ) == null || args.length < 2) {
                    return;
                }
                Object obj = args[0];
                if (obj != null) {
                    int iIntValue = ((Integer) obj).intValue();
                    Object obj2 = args[1];
                    if (obj2 != null) {
                        iLiveStreamInfoListener.onInfo(101, iIntValue, ((Integer) obj2).intValue());
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else {
            z = true;
        }
        enableVideoDenoise(!z, 4);
        notifyInteractEventForAdm(z);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setAudioMute(boolean z, Object obj, String str) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setAudioMute(mute=");
        sb.append(z);
        sb.append(", privacyCert=");
        sb.append(obj);
        sb.append(", eventFrom=");
        sb.append(str);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            com_bytedance_ieslivestreamsdk_legacy_LiveStreamKit_2064008444_com_ss_avframework_livestreamv2_core_LiveCore_setAudioMute(liveCore, z, obj, str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public int setAudioBitrateAndProfile(int i, int i2, boolean z, boolean z2) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.setAudioBitrateAndProfile(bitrate=");
        sb.append(i);
        sb.append(", profile=");
        sb.append(i2);
        sb.append(", enableChangeAudioProfile=");
        sb.append(z);
        sb.append(", enableVbr=");
        sb.append(z2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return -1;
        }
        return liveCore.setAudioBitrateAndProfile(i, i2, z, z2);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public RenderVideoSink createRenderVideoSink(String str, View view, Handler handler, boolean z) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.createRenderVideoSink(name=");
        sb.append(str);
        sb.append(", view=");
        sb.append(view);
        sb.append(", handler=");
        sb.append(handler);
        sb.append(", enableFixedSize=");
        sb.append(z);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        return new RenderVideoSinkImpl(str, view, handler, z, this.liveCore, this.useLiveCore);
    }

    public LiveStreamKit(LiveCore liveCore, LiveStreamBuilder liveStreamBuilder, boolean z, String sdkParams) {
        SdkParamsManager sdkParamsManager;
        Handler handler;
        Handler handler2;
        C627090Obw c627090Obw;
        C627050Obs c627050Obs;
        NodeShare nodeShare;
        LiveStreamLogService liveStreamLogService;
        LiveStreamLogService liveStreamLogService2;
        Intrinsics.checkNotNullParameter(sdkParams, "sdkParams");
        this.liveCore = liveCore;
        this.liveSteamBuilder = liveStreamBuilder;
        this.useLiveCore = z;
        this.sdkParams = sdkParams;
        this.pipelineManager = new C627110Oby();
        C627060Obt c627060Obt = new C627060Obt();
        this.listenerManager = c627060Obt;
        if (liveStreamBuilder != null && !z) {
            SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread("PipelineWorkThread");
            this.workThread = safeHandlerThreadLockThread;
            if (safeHandlerThreadLockThread != null) {
                ThreadMethodProxy.start(safeHandlerThreadLockThread);
            }
            SafeHandlerThread safeHandlerThread = this.workThread;
            if (safeHandlerThread != null) {
                handler = safeHandlerThread.getHandler();
            } else {
                handler = null;
            }
            this.workThreadHandler = handler;
            SafeHandlerThread safeHandlerThreadLockThread2 = SafeHandlerThreadPoolExecutor.lockThread("PipelineLogUploadThread");
            this.logUploadThread = safeHandlerThreadLockThread2;
            if (safeHandlerThreadLockThread2 != null) {
                ThreadMethodProxy.start(safeHandlerThreadLockThread2);
            }
            SafeHandlerThread safeHandlerThread2 = this.logUploadThread;
            if (safeHandlerThread2 != null) {
                handler2 = safeHandlerThread2.getHandler();
            } else {
                handler2 = null;
            }
            this.logUploadThreadHandler = handler2;
            C0OZI c0ozi = new C0OZI();
            c0ozi.LIZ = liveStreamBuilder;
            this.liveCoreAdaption = c0ozi;
            LiveCore.Builder builder = (LiveCore.Builder) liveStreamBuilder;
            LiveStreamLogService liveStreamLogService3 = new LiveStreamLogService(this, builder, c0ozi, builder.getLogUploader(), this.workThread, this.logUploadThread);
            this.liveStreamLogService = liveStreamLogService3;
            C627110Oby c627110Oby = this.pipelineManager;
            c627110Oby.getClass();
            c627110Oby.LIZIZ = liveStreamBuilder;
            if (liveStreamBuilder.getVideoCaptureDevice() == 3) {
                final C627140Oc1 c627140Oc1 = new C627140Oc1(liveStreamBuilder, c627060Obt, sdkParams, liveStreamLogService3);
                c627110Oby.LIZ = c627140Oc1;
                LiveStreamLogService liveStreamLogService4 = c627140Oc1.LJFF;
                if (liveStreamLogService4 != null) {
                    liveStreamLogService4.onEvent("livesdk_pipeline_init", MapsKt__MapsKt.emptyMap());
                }
                C627090Obw c627090Obw2 = c627140Oc1.LIZJ;
                if (c627090Obw2 != null) {
                    C627040Obr c627040Obr = new C627040Obr(c627090Obw2);
                    c627050Obs = new C627050Obs(c627040Obr);
                    C627090Obw c627090Obw3 = c627040Obr.LJIIIZ;
                    c627050Obs.f = c627090Obw3;
                    if (c627090Obw3 != null) {
                        c627090Obw3.LIZ = c627050Obs.a;
                    }
                } else {
                    c627050Obs = null;
                }
                c627140Oc1.LJII = c627050Obs;
                C627180Oc5 c627180Oc5 = new C627180Oc5(c627140Oc1.LIZJ);
                C627660Ocr c627660Ocr = new C627660Ocr("ScreenCaptureNode");
                c627660Ocr.A = c627180Oc5;
                c627140Oc1.LJI = c627660Ocr;
                c627140Oc1.LIZIZ(c627660Ocr);
                C627120Obz c627120Obz = new C627120Obz(c627140Oc1.LIZJ);
                c627140Oc1.LJIIIIZZ = c627120Obz;
                c627140Oc1.LIZIZ(c627120Obz);
                C627090Obw c627090Obw4 = c627140Oc1.LIZJ;
                if (c627090Obw4 != null) {
                    nodeShare = c627090Obw4.LJI;
                } else {
                    nodeShare = null;
                }
                final VeLivePusherNode veLivePusherNode = new VeLivePusherNode(nodeShare, c627140Oc1.LJ);
                c627140Oc1.LJIIIZ = veLivePusherNode;
                final C627090Obw c627090Obw5 = c627140Oc1.LIZJ;
                veLivePusherNode.setObserver(new AbstractC626450Oau(veLivePusherNode, c627090Obw5) { // from class: X.0Oc6
                    @Override // X.AbstractC626450Oau
                    public final void LIZ(int i, Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        c627140Oc1.LIZLLL.LIZ(4, i, e);
                    }

                    @Override // X.AbstractC626450Oau
                    public final void LIZIZ(int i, int i2) {
                        c627140Oc1.LIZLLL.LIZIZ(i, i2, 0);
                    }
                });
                c627140Oc1.LIZIZ(veLivePusherNode);
                C627050Obs c627050Obs2 = c627140Oc1.LJII;
                if (c627050Obs2 != null) {
                    c627140Oc1.LIZJ(c627050Obs2);
                    VeLivePusherNode descNode = c627140Oc1.LJIIIZ;
                    Intrinsics.checkNotNull(descNode);
                    Intrinsics.checkNotNullParameter(descNode, "descNode");
                    c627140Oc1.nativeInsertNodeBefore(c627140Oc1.LIZIZ, c627050Obs2.getNativeNode(), descNode.getNativeNode(), "audio");
                }
                C627120Obz c627120Obz2 = c627140Oc1.LJIIIIZZ;
                if (c627120Obz2 != null && (liveStreamLogService2 = c627140Oc1.LJIIL) != null) {
                    ((HashMap) liveStreamLogService2.d).put("bmf_denoise_node_watch", c627120Obz2);
                }
                C627660Ocr c627660Ocr2 = c627140Oc1.LJI;
                if (c627660Ocr2 != null && (liveStreamLogService = c627140Oc1.LJIIL) != null) {
                    ((HashMap) liveStreamLogService.d).put("video_capture_node_watch", c627660Ocr2);
                }
            }
            C627140Oc1 c627140Oc12 = this.pipelineManager.LIZ;
            if (c627140Oc12 != null && (c627090Obw = c627140Oc12.LIZJ) != null) {
                c627090Obw.LIZLLL = this.workThreadHandler;
            }
            C0OZI c0ozi2 = this.liveCoreAdaption;
            if (c0ozi2 != null) {
                c0ozi2.LIZ();
            }
            c627060Obt.LJIIIIZZ = this.liveCoreAdaption;
        }
        this.filterManager = new FilterManagerImpl(liveCore, this.pipelineManager, z);
        this.recorderManager = new RecorderManagerImpl(liveCore, z);
        this.videoCapturerControl = new VideoCapturerControlImpl(liveCore, z, this);
        this.preMixControl = new PremixControlImpl(liveCore, z);
        this.audioDeviceControl = new AudioDeviceControlImpl(liveCore, z);
        if (liveStreamBuilder != null) {
            sdkParamsManager = new SdkParamsManager(this.pipelineManager, liveStreamBuilder, c627060Obt);
        } else {
            sdkParamsManager = null;
        }
        this.sdkParamsManager = sdkParamsManager;
        this.externalCameraControl = new ExternalCameraControlImpl(liveCore, z);
        this.originInputVideoStream = new InputVideoStreamImpl(liveCore, z, true, this.pipelineManager, null);
        this.originInputAudioStream = new InputAudioStreamImpl(liveCore, z, true, null);
        this.layerControl = new LayerControlImpl(liveCore, z);
        c627060Obt.LJFF = this.filterManager;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateRtcResolutionStats(int i, int i2, int i3, int i4, int i5) {
        LiveCore liveCore;
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.updateRtcResolutionStats(i, i2, i3, i4, i5);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int addSeiField(String str, Object obj, int i, boolean z, boolean z2) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.addSeiField(key=");
        sb.append(str);
        sb.append(", value=");
        sb.append(obj);
        sb.append(", sendTimes=");
        sb.append(i);
        sb.append(", keyFrameOnly=");
        sb.append(z);
        sb.append(", canBeCovered=");
        sb.append(z2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                return liveCore.addSeiField(str, obj, i, z, z2);
            }
            return -1;
        }
        VeLivePusherNode veLivePusherNode = (VeLivePusherNode) this.pipelineManager.LIZIZ(VeLivePusherNode.class);
        if (veLivePusherNode != null) {
            return veLivePusherNode.addSeiField(str, obj, i, z, z2, 0);
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.pushVideoFrame(buffer=");
        sb.append(byteBuffer);
        sb.append(", width=");
        sb.append(i);
        sb.append(", height=");
        sb.append(i2);
        sb.append(", colorFormat=");
        sb.append(i3);
        sb.append(", timestamp_us=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return -1;
        }
        return liveCore.pushVideoFrame(byteBuffer, i, i2, i3, j);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateLiveResolutionStats(int i, int i2, int i3, int i4, int i5, int i6) {
        LiveCore liveCore;
        if (this.useLiveCore && (liveCore = this.liveCore) != null) {
            liveCore.updateLiveResolutionStats(i, i2, i3, i4, i5, i6);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int addSeiField(String str, Object obj, int i, boolean z, boolean z2, int i2) {
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.addSeiField(key=");
        sb.append(str);
        sb.append(", value=");
        sb.append(obj);
        sb.append(", sendTimes=");
        sb.append(i);
        sb.append(", keyFrameOnly=");
        sb.append(z);
        sb.append(", canBeCovered=");
        sb.append(z2);
        sb.append(", seiFlag=");
        sb.append(i2);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (this.useLiveCore) {
            LiveCore liveCore = this.liveCore;
            if (liveCore != null) {
                return liveCore.addSeiField(str, obj, i, z, z2, i2);
            }
            return -1;
        }
        VeLivePusherNode veLivePusherNode = (VeLivePusherNode) this.pipelineManager.LIZIZ(VeLivePusherNode.class);
        if (veLivePusherNode != null) {
            return veLivePusherNode.addSeiField(str, obj, i, z, z2, i2);
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.pushAudioFrame(buffer=");
        sb.append(byteBuffer);
        sb.append(", sampleHZ=");
        sb.append(i);
        sb.append(", channel=");
        sb.append(i2);
        sb.append(", bitWidth=");
        sb.append(i3);
        sb.append(", sampleCounts=");
        sb.append(i4);
        sb.append(", timestamp_us=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return -1;
        }
        return liveCore.pushAudioFrame(byteBuffer, i, i2, i3, i4, j);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2, int i3, long j) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.pushVideoFrame(bufferY=");
        sb.append(byteBuffer);
        sb.append(", bufferU=");
        sb.append(byteBuffer2);
        sb.append(", bufferV=");
        sb.append(byteBuffer3);
        sb.append(", width=");
        sb.append(i);
        sb.append(", height=");
        sb.append(i2);
        sb.append(", rotation=");
        sb.append(i3);
        sb.append(", timestamp_us=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return -1;
        }
        return liveCore.pushVideoFrame(byteBuffer, byteBuffer2, byteBuffer3, i, i2, i3, j);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.pushVideoFrame(tex=");
        sb.append(i);
        sb.append(", is_oes=");
        sb.append(z);
        sb.append(", texWidth=");
        sb.append(i2);
        sb.append(", texHeight=");
        sb.append(i3);
        sb.append(", rotation=");
        sb.append(i4);
        sb.append(", texMatrix=");
        sb.append(fArr);
        sb.append(", timestamp_us=");
        sb.append(j);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return -1;
        }
        return liveCore.pushVideoFrame(i, z, i2, i3, i4, fArr, j);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Bundle bundle) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.pushVideoFrame(tex=");
        sb.append(i);
        sb.append(", is_oes=");
        sb.append(z);
        sb.append(", texWidth=");
        sb.append(i2);
        sb.append(", texHeight=");
        sb.append(i3);
        sb.append(", rotation=");
        sb.append(i4);
        sb.append(", texMatrix=");
        sb.append(fArr);
        sb.append(", timestamp_us=");
        sb.append(j);
        sb.append(", extraInfo=");
        sb.append(bundle);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return -1;
        }
        return liveCore.pushVideoFrame(i, z, i2, i3, i4, fArr, j, bundle);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Bundle bundle, Map<String, Object> map) {
        LiveCore liveCore;
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamKit.pushVideoFrame(tex=");
        sb.append(i);
        sb.append(", isOes=");
        sb.append(z);
        sb.append(", texWidth=");
        sb.append(i2);
        sb.append(", texHeight=");
        sb.append(i3);
        sb.append(", rotation=");
        sb.append(i4);
        sb.append(", texMatrix=");
        sb.append(fArr);
        sb.append(", timestampUs=");
        sb.append(j);
        sb.append(", extraInfo=");
        sb.append(bundle);
        sb.append(", cameraInfo=");
        sb.append(map);
        sb.append(')');
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (!this.useLiveCore || (liveCore = this.liveCore) == null) {
            return -1;
        }
        return liveCore.pushVideoFrame(i, z, i2, i3, i4, fArr, j, bundle, map);
    }
}
