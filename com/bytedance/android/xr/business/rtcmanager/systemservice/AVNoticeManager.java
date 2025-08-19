package com.bytedance.android.xr.business.rtcmanager.systemservice;

import X.AbstractC1814050xCK;
import X.C1812620xA1;
import X.C1814570xDA;
import X.C1818040xIl;
import X.C1819650xLM;
import X.C1819830xLe;
import X.C1819920xLn;
import X.C1820090xM4;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1824720xTX;
import X.InterfaceC1819080xKR;
import X.InterfaceC1824020xSP;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.ab.XrBackgroundPushOpt;
import com.bytedance.android.xr.business.ab.XrEnableToneRingExp;
import com.bytedance.android.xr.business.ab.XrEnableToneRingLocalPlayExp;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager;
import com.bytedance.android.xr.business.rtcmanager.systemservice.AudioVolumeManager;
import com.bytedance.android.xr.business.rtcmanager.systemservice.RingMode;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.ringtone.XrRingToneLocalCenter;
import com.bytedance.android.xr.ringtone.XrRingToneManager;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.android.xr.xrsdk_api.business.IXrAudioPlayerAbility;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.RingToneInfoData;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS9S1310000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class AVNoticeManager {
    public static int LIZ = 1005;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static String LIZLLL;
    public static final String LJ;
    public static boolean LJFF;
    public static RingMode LJI;
    public static boolean LJII;
    public static boolean LJIIIIZZ;
    public static boolean LJIIIZ;
    public static final Lazy LJIIJ;
    public static final Lazy LJIIJJI;
    public static final C1818040xIl LJIIL;

    public static RingPlayer LIZJ() {
        return (RingPlayer) LJIIJ.getValue();
    }

    public static C1819830xLe LIZLLL() {
        return (C1819830xLe) LJIIJJI.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.0xIl] */
    static {
        StringBuilder sb = StringBuilderCache.get();
        XQContext xQContext = XQContext.INSTANCE;
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(xQContext.getContextSecurity()).getPath());
        sb.append("/XrRinging/incomingRing");
        String strRelease = StringBuilderCache.release(sb);
        LIZIZ = strRelease;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(xQContext.getContextSecurity()).getPath());
        sb2.append("/XrRinging/onTheCallRing");
        LIZJ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(xQContext.getContextSecurity()).getPath());
        sb3.append("/XrRinging/hungUpRing");
        StringBuilderCache.release(sb3);
        LIZLLL = strRelease;
        LJ = "AVNoticeManager";
        LJI = RingMode.IDLE;
        LJIIJ = LazyKt__LazyJVMKt.lazy((AVNoticeManager$ringPlayer$2) new Function0<RingPlayer>() { // from class: com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager$ringPlayer$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ RingPlayer invoke() {
                return new RingPlayer();
            }
        });
        LJIIJJI = LazyKt__LazyJVMKt.lazy((AVNoticeManager$vibrator$2) new Function0<C1819830xLe>() { // from class: com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager$vibrator$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C1819830xLe invoke() {
                return new C1819830xLe();
            }
        });
        LJIIL = new InterfaceC1819080xKR() { // from class: X.0xIl
            @Override // X.InterfaceC1819080xKR
            public final void LIZ() {
                Integer numValueOf;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("xr/vibrate, onRingModeChange current = ");
                AudioVolumeManager.LIZ.getClass();
                AudioManager audioManager = (AudioManager) AudioVolumeManager.LIZIZ.getValue();
                if (audioManager != null) {
                    numValueOf = Integer.valueOf(audioManager.getRingerMode());
                } else {
                    numValueOf = null;
                }
                sb4.append(numValueOf);
                IMLog.i(StringBuilderCache.release(sb4));
                if (AVNoticeManager.LJI == RingMode.INCOMING) {
                    if (AudioVolumeManager.LIZIZ()) {
                        AVNoticeManager.LJFF("onRingModeChange");
                    } else {
                        AVNoticeManager.LJII("onRingModeChange");
                    }
                }
            }
        };
    }

    public static void LIZ(AbstractC1814050xCK device) {
        Intrinsics.checkNotNullParameter(device, "device");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkToOutputDevice, handleSwitchAudioOutput, device=");
        sb.append(device);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
        Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
        C1812620xA1.LIZ().getClass();
        XRLiveCoreController.a.getClass();
        IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
        if (iXRLiveCore != null) {
            iXRLiveCore.switchOutputDevice(device);
        }
    }

    public static void LIZIZ(boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkToSpeakerMode, handleHeadsetStatusChange, speakerEnable=");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, str, StringBuilderCache.release(sb), 1);
        Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
        C1812620xA1.LIZ().LIZJ(z);
    }

    public static void LJFF(String from) {
        MediaPlayer mediaPlayer;
        IXrAudioPlayerAbility audioPlayerAbility;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pauseIncomingRing, currentMode=");
        sb.append(LJI);
        sb.append(", needVibrator=");
        sb.append(LJII);
        C1814570xDA.LIZJ("AVNoticeManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("xr/ring, pauseIncomingRing from = ");
        sb2.append(from);
        IMLog.i(StringBuilderCache.release(sb2));
        if (!LJIIIZ) {
            IMLog.i("xr/ring, pauseIncomingRing1");
            return;
        }
        if (LJI == RingMode.INCOMING) {
            if (LJIIIIZZ) {
                IMLog.i("xr/ring, pauseIncomingRing2");
                XRLiveCoreController.a.getClass();
                IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
                if (iXRLiveCore != null && (audioPlayerAbility = iXRLiveCore.getAudioPlayerAbility()) != null) {
                    audioPlayerAbility.pauseEffect(LIZ);
                }
            } else {
                IMLog.i("xr/ring, pauseIncomingRing3");
                RingPlayer ringPlayerLIZJ = LIZJ();
                synchronized (ringPlayerLIZJ) {
                    if (ringPlayerLIZJ.LIZIZ && (mediaPlayer = ringPlayerLIZJ.LIZ) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer);
                    }
                }
            }
            if (!XrBackgroundPushOpt.LIZ() && LJII) {
                LIZLLL().getClass();
                C1819830xLe.LIZIZ(from);
            }
        }
    }

    public static void LJII(String from) {
        MediaPlayer mediaPlayer;
        IXrAudioPlayerAbility audioPlayerAbility;
        Intrinsics.checkNotNullParameter(from, "from");
        int i = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumeIncomingRing, currentMode=");
        sb.append(LJI);
        sb.append(", needVibrator=");
        sb.append(LJII);
        C1814570xDA.LIZJ("AVNoticeManager", StringBuilderCache.release(sb));
        if (!LJIIIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("xr/ring, resumeIncomingRing1 from = ");
            sb2.append(from);
            IMLog.i(StringBuilderCache.release(sb2));
            LJ(i, null, LIZLLL);
            return;
        }
        if (LJI != RingMode.INCOMING) {
            return;
        }
        if (LJIIIIZZ) {
            IMLog.i("xr/ring, resumeIncomingRing2");
            XRLiveCoreController.a.getClass();
            IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
            if (iXRLiveCore != null && (audioPlayerAbility = iXRLiveCore.getAudioPlayerAbility()) != null) {
                audioPlayerAbility.resumeEffect(i);
            }
        } else {
            IMLog.i("xr/ring, resumeIncomingRing3");
            RingPlayer ringPlayerLIZJ = LIZJ();
            synchronized (ringPlayerLIZJ) {
                if (ringPlayerLIZJ.LIZIZ && (mediaPlayer = ringPlayerLIZJ.LIZ) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
                }
            }
        }
        if (XrBackgroundPushOpt.LIZ() || !LJII) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("xr/vibrate, resumeIncomingRing from = ");
        sb3.append(from);
        IMLog.i(StringBuilderCache.release(sb3));
        LIZLLL().getClass();
        C1819830xLe.LIZ(from);
    }

    public static void LJIIIIZZ(String from) {
        MediaPlayer mediaPlayer;
        MediaPlayer mediaPlayer2;
        IXrAudioPlayerAbility audioPlayerAbility;
        Intrinsics.checkNotNullParameter(from, "from");
        LJFF = false;
        LIZLLL = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVNoticeManager stopIncomingNotice ring and vibrate, useByteRtcRingPlayer=");
        sb.append(LJIIIIZZ);
        C1814570xDA.LIZJ("AVNoticeManager", StringBuilderCache.release(sb));
        C1819920xLn c1819920xLn = C1819920xLn.LIZ;
        C1818040xIl c1818040xIl = LJIIL;
        c1819920xLn.getClass();
        C1819920xLn.LIZ(c1818040xIl);
        if (LJIIIIZZ) {
            XRLiveCoreController.a.getClass();
            IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
            if (iXRLiveCore != null && (audioPlayerAbility = iXRLiveCore.getAudioPlayerAbility()) != null) {
                audioPlayerAbility.stopEffect(LIZ);
            }
            XrRingToneManager.LIZ.getClass();
            EventBusWrapper.post(new C1820090xM4(false));
        }
        RingPlayer ringPlayerLIZJ = LIZJ();
        synchronized (ringPlayerLIZJ) {
            try {
                mediaPlayer = ringPlayerLIZJ.LIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.rtc1.sys7.rin", "stoinc7rin", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("stopIncomingRing, caught exception=");
                sb2.append(Log.getStackTraceString(e));
                XrRtcLogger.LIZ.LJFF("RingPlayer", StringBuilderCache.release(sb2), null);
            }
            if (mediaPlayer != null && mediaPlayer.isPlaying() && (mediaPlayer2 = ringPlayerLIZJ.LIZ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer2);
            }
        }
        LIZLLL().getClass();
        C1819830xLe.LIZIZ(from);
        LJII = false;
    }

    public static void LJ(int i, IXRLiveCore iXRLiveCore, String str) {
        InterfaceC1824020xSP interfaceC1824020xSP;
        IXrAudioPlayerAbility audioPlayerAbility;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("noticeIncomingRingisIncomingRinging=");
        sb.append(LJFF);
        sb.append(", ThreadName = ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AVNoticeManager", StringBuilderCache.release(sb), 1);
        C1819920xLn c1819920xLn = C1819920xLn.LIZ;
        C1818040xIl listener = LJIIL;
        c1819920xLn.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1824720xTX<InterfaceC1819080xKR> c1824720xTX = C1819920xLn.LIZIZ;
        if (!c1824720xTX.contains(listener)) {
            c1824720xTX.add(listener);
            try {
                if (c1824720xTX.size() == 1 && !C1819920xLn.LIZJ) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.media.RINGER_MODE_CHANGED");
                    if (Build.VERSION.SDK_INT >= 26) {
                        Context context = XQContext.INSTANCE.getContext();
                        if (context != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, C1819920xLn.LIZLLL, intentFilter, 2);
                        }
                    } else {
                        Context context2 = XQContext.INSTANCE.getContext();
                        if (context2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context2, C1819920xLn.LIZLLL, intentFilter);
                        }
                    }
                    C1819920xLn.LIZJ = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.rtc1.sys7.rin1", "regrec4", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (XrBackgroundPushOpt.LIZ()) {
            AudioVolumeManager.LIZ.getClass();
            if (AudioVolumeManager.LIZIZ()) {
                IMLog.i("xr/ring, noticeIncomingRing return");
                return;
            }
        }
        LJIIIZ = true;
        RingMode ringMode = RingMode.INCOMING;
        LJI = ringMode;
        IMLog.i("xr/ring, noticeIncomingRing");
        if (LJIIIIZZ) {
            IMLog.i("xr/ring, noticeIncomingRing1");
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("# copyFile tempFile incomingRingFilePath=");
            sb2.append(str);
            sb2.append("， joinroom=");
            XRLiveCoreController.a.getClass();
            sb2.append(XRLiveCoreController.LIZLLL());
            sb2.append(" threadName = ");
            sb2.append(ThreadMethodProxy.currentThread().getName());
            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "AVNoticeManager", StringBuilderCache.release(sb2), 1);
            if ((iXRLiveCore != null || (iXRLiveCore = XRLiveCoreController.d) != null) && (audioPlayerAbility = iXRLiveCore.getAudioPlayerAbility()) != null) {
                audioPlayerAbility.playEffect(i, str, true, -1, 60);
            }
            XrRingToneManager.LIZ.getClass();
            EventBusWrapper.post(new C1820090xM4(true));
            return;
        }
        IMLog.i("xr/ring, noticeIncomingRing2");
        XRLiveCoreController.a.getClass();
        IXRLiveCore iXRLiveCore2 = XRLiveCoreController.d;
        if ((iXRLiveCore2 instanceof InterfaceC1824020xSP) && (interfaceC1824020xSP = (InterfaceC1824020xSP) iXRLiveCore2) != null) {
            interfaceC1824020xSP.LJIIL();
        }
        RingPlayer ringPlayerLIZJ = LIZJ();
        Context context3 = XQContext.INSTANCE.getContextSecurity();
        ringPlayerLIZJ.getClass();
        Intrinsics.checkNotNullParameter(context3, "context");
        ringPlayerLIZJ.LIZIZ(context3, ringMode);
    }

    public static void LJI(String from, boolean z, boolean z2, final RingToneInfoData data) {
        String playUrl;
        long musicId;
        final boolean z3;
        final String str;
        boolean z4;
        String str2;
        Pair pair;
        int i;
        Intrinsics.checkNotNullParameter(from, "from");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preNoticeRingAndNoticeIncomingRing start， isIncomingRinging=");
        sb.append(LJFF);
        sb.append(", useRingPlayer=");
        sb.append(z2);
        sb.append(", ThreadName = ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AVNoticeManager", StringBuilderCache.release(sb), 1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("xr/vibrate, preNoticeRingAndNoticeIncomingRing from = ");
        sb2.append(from);
        sb2.append(", needVibrate = ");
        sb2.append(z);
        sb2.append(", isIncomingRinging = ");
        sb2.append(LJFF);
        IMLog.i(StringBuilderCache.release(sb2));
        if (LJFF) {
            return;
        }
        LJFF = true;
        if (z) {
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "AVNoticeManager", "noticeIncomingRing startVibrate", 1);
            LJII = true;
            if (!XQContextImpl.LJIIIIZZ().isAppForeground()) {
                if (LJFF) {
                    LIZLLL().getClass();
                    C1819830xLe.LIZ("preNoticeRingAndNoticeIncomingRing");
                }
            } else {
                C1822620xQ9.LJFF(500L, AFLambdaS334S0000000_36.get$arr$(101));
            }
        }
        String str3 = "";
        if (data == null || (playUrl = data.getPlayUrl()) == null) {
            playUrl = "";
        }
        if (data != null) {
            musicId = data.getMusicId();
        } else {
            musicId = 0;
        }
        if (XrEnableToneRingExp.LIZ() && data != null && playUrl.length() > 0 && musicId > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        if (z3) {
            int i2 = XrRingToneLocalCenter.LIZ;
            Intrinsics.checkNotNull(data);
            Intrinsics.checkNotNullParameter(data, "data");
            long musicId2 = data.getMusicId();
            String playUrl2 = data.getPlayUrl();
            if (playUrl2 != null) {
                str3 = playUrl2;
            }
            if (((Number) XrEnableToneRingLocalPlayExp.LIZ.getValue()).intValue() > 0) {
                Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{XrRingToneLocalCenter.LIZ(musicId2, true), XrRingToneLocalCenter.LIZ(musicId2, false)}).iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str4 = (String) it.next();
                        File file = new File(str4);
                        if (file.exists() && file.length() > 0) {
                            pair = new Pair(Boolean.TRUE, str4);
                            break;
                        }
                    } else {
                        pair = new Pair(Boolean.FALSE, str3);
                        break;
                    }
                }
            } else {
                pair = new Pair(Boolean.FALSE, str3);
            }
            boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
            booleanRef.element = zBooleanValue;
            if (zBooleanValue) {
                i = 1003;
            } else {
                i = 1004;
            }
            LIZ = i;
            str = (String) pair.getSecond();
        } else {
            LIZ = 1005;
            str = LIZIZ;
        }
        File file2 = new File(LIZIZ);
        File file3 = new File(LIZJ);
        if ((!file2.exists() || file2.length() <= 0 || !file3.exists() || file3.length() <= 0 || z2) && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        LJIIIIZZ = z4;
        LIZLLL = str;
        int i3 = LIZ;
        if (i3 != 1003) {
            if (i3 != 1004) {
                str2 = "default";
            } else {
                str2 = "ringtone_remote";
            }
        } else {
            str2 = "ringtone_local";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", str2);
        eventMapBuilderNewBuilder.appendParam("state", "play");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("xr_ringtone_monitor_event", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager", "com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager", "logRingingPlayEvent", "(I)V", "0");
        if (LJIIIIZZ) {
            XRLiveCoreController.a.getClass();
            IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
            if (iXRLiveCore == null) {
                C1819650xLM.LIZ("noticeIncomingRing", "liveCore is null.", true);
            } else if (iXRLiveCore.isRtcEngineReady()) {
                C1822620xQ9.LIZJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager$preNoticeRingAndNoticeIncomingRing$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        IXrAudioPlayerAbility audioPlayerAbility;
                        if (!z3) {
                            XRLiveCoreController.a.getClass();
                            IXRLiveCore iXRLiveCore2 = XRLiveCoreController.d;
                            if (iXRLiveCore2 != null && (audioPlayerAbility = iXRLiveCore2.getAudioPlayerAbility()) != null) {
                                audioPlayerAbility.preloadEffect(AVNoticeManager.LIZ, AVNoticeManager.LIZIZ);
                            }
                        } else if (!booleanRef.element) {
                            int i4 = XrRingToneLocalCenter.LIZ;
                            XrRingToneLocalCenter.LJ(data);
                        }
                        AVNoticeManager.LJ(AVNoticeManager.LIZ, null, str);
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            XRLiveCoreController.LJIIIZ("initInNoticeManagerOld", new Function1<IXRLiveCore, Unit>() { // from class: com.bytedance.android.xr.business.rtcmanager.systemservice.AVNoticeManager$preNoticeRingAndNoticeIncomingRing$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IXRLiveCore iXRLiveCore2) {
                    IXRLiveCore iXRLiveCore3 = iXRLiveCore2;
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("preNoticeRingAndNoticeIncomingRing, initRtcEngineSuccess,liveCore=");
                    sb3.append(iXRLiveCore3);
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "AVNoticeManager", StringBuilderCache.release(sb3), 1);
                    C1822620xQ9.LIZJ(new ALambdaS9S1310000_36(z3, iXRLiveCore3, booleanRef, data, str, 0));
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        LJ(LIZ, null, str);
    }
}
