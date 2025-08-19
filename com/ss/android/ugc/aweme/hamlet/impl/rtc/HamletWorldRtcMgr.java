package com.ss.android.ugc.aweme.hamlet.impl.rtc;

import X.C12U8;
import X.C12UB;
import X.C12UP;
import X.C405550FoU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.bytertc.engine.data.EngineConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class HamletWorldRtcMgr {
    public static final HamletWorldRtcMgr LIZ = new HamletWorldRtcMgr();
    public static Boolean LIZIZ;

    public static boolean LJIIJ() {
        if (LJIIIZ()) {
            return true;
        }
        Hive.INSTANCE.getClass();
        if (Hive.LIZIZ(IHamletRtcWrapper.class) != null) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        if (LJIIIZ()) {
            return C12U8.LIZ.disableLocalAudio();
        }
        Hive.INSTANCE.getClass();
        IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
        if (iHamletRtcWrapper != null) {
            return iHamletRtcWrapper.disableLocalAudio();
        }
        LogUtil.LIZIZ("HamletWorldRtcImpl", "disableLocalAudio rtcWrapper is null");
        return false;
    }

    public static boolean LJFF() {
        if (LJIIIZ()) {
            return C12U8.LIZ.enableLocalAudio();
        }
        Hive.INSTANCE.getClass();
        IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
        if (iHamletRtcWrapper != null) {
            return iHamletRtcWrapper.enableLocalAudio();
        }
        LogUtil.LIZIZ("HamletWorldRtcImpl", "enableLocalAudio rtcWrapper is null");
        return false;
    }

    public static boolean LJI() {
        if (LJIIIZ()) {
            return C12U8.LJIILIIL;
        }
        Hive.INSTANCE.getClass();
        IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
        if (iHamletRtcWrapper != null) {
            return iHamletRtcWrapper.hasJoinedRoom();
        }
        LogUtil.LIZIZ("HamletWorldRtcImpl", "hasJoinedRoom rtcWrapper is null");
        return false;
    }

    public static boolean LJII() {
        if (LJIIIZ()) {
            return C12U8.LJIILL;
        }
        Hive.INSTANCE.getClass();
        IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
        if (iHamletRtcWrapper != null) {
            return iHamletRtcWrapper.isEnableLocalAudio();
        }
        LogUtil.LIZIZ("HamletWorldRtcImpl", "isEnableLocalAudio rtcWrapper is null");
        return false;
    }

    public static boolean LJIIIIZZ() {
        if (LJIIIZ()) {
            return C12U8.LJIILJJIL;
        }
        Hive.INSTANCE.getClass();
        IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
        if (iHamletRtcWrapper != null) {
            return iHamletRtcWrapper.isMuteAllRemoteAudio();
        }
        LogUtil.LIZIZ("HamletWorldRtcImpl", "isMuteAllRemoteAudio rtcWrapper is null");
        return false;
    }

    public static boolean LJIIIZ() {
        Boolean bool;
        if (LIZIZ == null) {
            try {
                new EngineConfig();
                bool = Boolean.TRUE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.rt.HamletWorldRtcMgr", "isRtcInner", "java/lang/Throwable", ProfileManager.VERSION);
                bool = Boolean.FALSE;
            }
            LIZIZ = bool;
        }
        return Intrinsics.areEqual(LIZIZ, Boolean.TRUE);
    }

    public static boolean LJIIL() {
        if (LJIIIZ()) {
            return C12U8.LIZ.leaveChannel();
        }
        Hive.INSTANCE.getClass();
        IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
        if (iHamletRtcWrapper != null) {
            return iHamletRtcWrapper.leaveChannel();
        }
        LogUtil.LIZIZ("HamletWorldRtcImpl", "leaveChannel rtcWrapper is null");
        return false;
    }

    public static boolean LJIILJJIL() {
        if (LJIIIZ()) {
            return C12U8.LIZ.muteAllRemoteAudioStream();
        }
        Hive.INSTANCE.getClass();
        IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
        if (iHamletRtcWrapper != null) {
            return iHamletRtcWrapper.muteAllRemoteAudioStream();
        }
        LogUtil.LIZIZ("HamletWorldRtcImpl", "muteAllRemoteAudioStream rtcWrapper is null");
        return false;
    }

    public static boolean LJIILL() {
        if (LJIIIZ()) {
            return C12U8.LIZ.muteLocalAudioStream();
        }
        Hive.INSTANCE.getClass();
        IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
        if (iHamletRtcWrapper != null) {
            return iHamletRtcWrapper.muteLocalAudioStream();
        }
        LogUtil.LIZIZ("HamletWorldRtcImpl", "muteLocalAudioStream rtcWrapper is null");
        return false;
    }

    public static boolean LJIILLIIL() {
        if (LJIIIZ()) {
            return C12U8.LIZ.unmuteAllRemoteAudioStream();
        }
        Hive.INSTANCE.getClass();
        IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
        if (iHamletRtcWrapper != null) {
            return iHamletRtcWrapper.unmuteAllRemoteAudioStream();
        }
        LogUtil.LIZIZ("HamletWorldRtcImpl", "unmuteAllRemoteAudioStream rtcWrapper is null");
        return false;
    }

    public final synchronized boolean LIZLLL() {
        if (LJIIIZ()) {
            return C12U8.LIZ.destroyEngine();
        }
        Hive.INSTANCE.getClass();
        IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
        if (iHamletRtcWrapper != null) {
            return iHamletRtcWrapper.destroyEngine();
        }
        LogUtil.LIZIZ("HamletWorldRtcImpl", "destroyEngine rtcWrapper is null");
        return false;
    }

    public static void LIZ(C12UB callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LJIIIZ()) {
            C12U8.LIZ.addEngineEventCallback(callback);
            return;
        }
        Hive.INSTANCE.getClass();
        IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
        if (iHamletRtcWrapper != null) {
            iHamletRtcWrapper.addEngineEventCallback(callback);
        } else {
            LogUtil.LIZIZ("HamletWorldRtcImpl", "addEngineEventCallback rtcWrapper is null");
        }
    }

    public static void LIZIZ(C12UP callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LJIIIZ()) {
            C12U8.LIZ.addRtcRoomEventCallback(callback);
            return;
        }
        Hive.INSTANCE.getClass();
        IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
        if (iHamletRtcWrapper != null) {
            iHamletRtcWrapper.addRtcRoomEventCallback(callback);
        } else {
            LogUtil.LIZIZ("HamletWorldRtcImpl", "addRtcRoomEventCallback rtcWrapper is null");
        }
    }

    public static boolean LIZJ(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (LJIIIZ()) {
            return C12U8.LIZ.createEngine(appId);
        }
        Hive.INSTANCE.getClass();
        IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
        if (iHamletRtcWrapper != null) {
            return iHamletRtcWrapper.createEngine(appId);
        }
        LogUtil.LIZIZ("HamletWorldRtcImpl", "createEngine rtcWrapper is null");
        return false;
    }

    public static void LJIILIIL(Function0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LogUtil.LIZ("HamletWorldRtcImpl", "start loadRtcPlugin");
        C405550FoU.LJ("hamlet_plugin_load", null);
        Hive.INSTANCE.loadServiceByUser(IHamletRtcWrapper.class, "user_load", new ALambdaS976S0100000_39(callback, (Function0<Unit>) 48));
    }

    public static boolean LJIIJJI(String channelId, String userId, String token) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(token, "token");
        if (LJIIIZ()) {
            return C12U8.LIZ.joinChannel(channelId, userId, token);
        }
        Hive.INSTANCE.getClass();
        IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
        if (iHamletRtcWrapper != null) {
            return iHamletRtcWrapper.joinChannel(channelId, userId, token);
        }
        LogUtil.LIZIZ("HamletWorldRtcImpl", "joinChannel rtcWrapper is null");
        return false;
    }
}
