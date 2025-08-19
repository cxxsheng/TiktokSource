package com.bytedance.android.livesdk.notification;

import O.O;
import X.C04OK;
import X.C07NN;
import X.C0C7G;
import X.C1124504Lg;
import X.C16027069e;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C18567078w;
import X.C2359291HGy;
import X.C2388441IVb;
import X.C270180Abd;
import X.C274780Aj3;
import X.C311730C3s;
import X.C442650HHg;
import X.C907760ZcZ;
import X.C914540ZnV;
import X.C940140aSn;
import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Build;
import android.os.SystemClock;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LIVE_AUDIO_BACKGROUND_NOTIFICATION_ENABLE;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowManager;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.notification.AudioLiveNotificationManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS92S0110000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AudioLiveNotificationManager {
    public static final Lazy<AudioLiveNotificationManager> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
    public boolean LIZ;
    public long LIZIZ;
    public final Context LIZJ;
    public Disposable LIZLLL;
    public Disposable LJ;

    public final void LIZ() {
        ALogger.i("AudioLiveService#NotifyManager", "hideBackgroundNotification call");
        Intent intent = new Intent(this.LIZJ, (Class<?>) AudioLiveService.class);
        intent.setAction("com.bytedance.android.livesdk.audio_action.CANCEL");
        LJIIIIZZ(this.LIZJ, intent);
    }

    public AudioLiveNotificationManager() {
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        this.LIZJ = applicationLIZ;
        C18567078w c18567078w = new C18567078w() { // from class: X.0ZmZ
            @Override // X.C18567078w, X.InterfaceC1269100j1N
            public final void LJ(boolean z, boolean z2) throws NumberFormatException {
                boolean z3;
                this.a.LIZ = z;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appEnterBackground; background: ");
                sb.append(z);
                sb.append(", isRegister: ");
                sb.append(z2);
                ALogger.i("AudioLiveService#NotifyManager", StringBuilderCache.release(sb));
                if (z2) {
                    return;
                }
                boolean zLIZLLL = AudioLiveNotificationManager.LIZLLL(this.a.LIZJ);
                this.a.getClass();
                boolean zAreNotificationsEnabled = NotificationManagerCompat.from(C442650HHg.LIZ()).areNotificationsEnabled();
                if (((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom() == null) {
                    if (!z && !zLIZLLL) {
                        ALogger.i("AudioLiveService#NotifyManager", "stop service since room doesn't exist.");
                        this.a.LJFF("live_end", zAreNotificationsEnabled);
                        C914540ZnV.LIZ();
                        return;
                    }
                    return;
                }
                this.a.LJ(z, zLIZLLL, zAreNotificationsEnabled);
                this.a.getClass();
                if (!AudioLiveNotificationManager.LIZJ()) {
                    if (z && zLIZLLL) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getControlServiceExternal().LJFF(z3);
                }
                if (zAreNotificationsEnabled) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("tryShowBackgroundNotification lifecycle call isBackground=");
                    sb2.append(this.a.LIZ);
                    ALogger.i("AudioLiveService#NotifyManager", StringBuilderCache.release(sb2));
                    this.a.LJIIIZ(z, zLIZLLL, false, false);
                    return;
                }
                ALogger.i("AudioLiveService#NotifyManager", "tryShowBackgroundNotification failed; notification is disabled");
            }
        };
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (iHostApp != null) {
            iHostApp.registerLiveLifeCycleListener(c18567078w);
        }
    }

    public static boolean LIZJ() {
        String ownerUserIdString;
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        if (currentRoom == null || (ownerUserIdString = currentRoom.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        return UserIdCompat.Companion.compareEqual(ownerUserIdString, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
    }

    public final void LJI() {
        if (((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom() == null) {
            return;
        }
        ALogger.i("AudioLiveService#NotifyManager", "showBackgroundNotification call");
        boolean zLIZLLL = LIZLLL(this.LIZJ);
        boolean zAreNotificationsEnabled = NotificationManagerCompat.from(C442650HHg.LIZ()).areNotificationsEnabled();
        LJ(this.LIZ, zLIZLLL, zAreNotificationsEnabled);
        if (zAreNotificationsEnabled) {
            LJIIIZ(this.LIZ, zLIZLLL, false, false);
        }
    }

    public static void LIZIZ() {
        boolean z;
        Boolean boolValueOf;
        if (Build.VERSION.SDK_INT >= 34) {
            z = true;
        } else {
            z = false;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            boolValueOf = Boolean.valueOf(liveService.isLiveTalkRoomFloatWindowShowing());
        } else {
            boolValueOf = null;
        }
        boolean z2 = AudioLiveService.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideForegroundNotification call versionLinkMicBgLimit=");
        sb.append(z);
        sb.append(" windowShowing=");
        sb.append(boolValueOf);
        sb.append(" isServiceStarted=");
        sb.append(z2);
        ALogger.i("AudioLiveService#NotifyManager", StringBuilderCache.release(sb));
        if (z && z2) {
            ALogger.i("AudioLiveService#NotifyManager", "hideForegroundNotification and stopService");
            C914540ZnV.LIZ();
        }
    }

    public final void LJII() {
        boolean z;
        Boolean boolValueOf;
        if (Build.VERSION.SDK_INT >= 34) {
            z = true;
        } else {
            z = false;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            boolValueOf = Boolean.valueOf(liveService.isLiveTalkRoomFloatWindowShowing());
        } else {
            boolValueOf = null;
        }
        boolean z2 = AudioLiveService.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showForegroundNotification call versionLinkMicBgLimit=");
        sb.append(z);
        sb.append(" windowShowing=");
        sb.append(boolValueOf);
        sb.append(" isServiceStarted=");
        sb.append(z2);
        ALogger.i("AudioLiveService#NotifyManager", StringBuilderCache.release(sb));
        if (z) {
            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && !z2) {
                if (((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom() == null) {
                    return;
                }
                boolean zLIZLLL = LIZLLL(this.LIZJ);
                if (NotificationManagerCompat.from(C442650HHg.LIZ()).areNotificationsEnabled()) {
                    ALogger.i("AudioLiveService#NotifyManager", "showForegroundNotification try call");
                    LJIIIZ(false, zLIZLLL, false, true);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && z2) {
                ALogger.i("AudioLiveService#NotifyManager", "showForegroundNotification but stopService");
                C914540ZnV.LIZ();
            }
        }
    }

    public static boolean LIZLLL(Context context) {
        Class<?> cls;
        List<Class> allLiveActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getAllLiveActivity();
        if (allLiveActivity == null || allLiveActivity.isEmpty()) {
            return false;
        }
        if (!(context instanceof Activity)) {
            context = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTopActivity();
        }
        for (Object obj : allLiveActivity) {
            if (context != null) {
                cls = context.getClass();
            } else {
                cls = null;
            }
            if (Intrinsics.areEqual(cls, obj)) {
                return true;
            }
        }
        return false;
    }

    public static void LJIIIIZZ(Context context, Intent intent) {
        if (context == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intent);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.no.aud41", "stsersaf1", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("AudioLiveService#NotifyManager", O.C("startServiceSafely error: ", th.getMessage()));
        }
    }

    public final void LJFF(String endType, boolean z) {
        boolean z2;
        Object obj;
        String currentResolution;
        ILivePlayerClient currentClient;
        Object obj2;
        if (this.LIZIZ > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZIZ;
            if (!LIZJ()) {
                AudienceVideoResolutionManager.LIZ(false);
                C907760ZcZ.LIZ();
                Intrinsics.checkNotNullParameter(endType, "endType");
                HashMap map = new HashMap();
                map.put("duration", String.valueOf(jElapsedRealtime));
                String str = ProfileManager.VERSION;
                if (!z) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map.put("is_allowed", obj);
                int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
                if (C270180Abd.LIZ(linkMode, 8) || C270180Abd.LIZ(linkMode, 32)) {
                    map.put("interact_function", "chat_room");
                    if (C311730C3s.LIZ()) {
                        map.put("user_type", "connection_user");
                    } else {
                        map.put("user_type", "live_user");
                    }
                }
                map.put("end_type", endType);
                boolean z3 = C940140aSn.LIZ;
                if (C940140aSn.LIZJ(C442650HHg.LIZ())) {
                    map.put("switch_type", "mini_window");
                } else {
                    map.put("switch_type", LiveAudienceAvatarConfig.DEFAULT);
                }
                if (C311730C3s.LIZ()) {
                    if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).enableCaptureAudioOnBackground(true)) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    map.put("is_voice", obj2);
                }
                map.put("network_type", C2359291HGy.LIZJ());
                Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
                if (currentRoom != null) {
                    map.putAll(C0C7G.LIZIZ(currentRoom));
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume((AudioManager) C1621630sBy.LJI().getSystemService("audio"), 1) <= 0) {
                    str = "0";
                }
                map.put("system_volume", str);
                if (LivePlatformPlayerManager.INSTANCE == null || (currentClient = LivePlatformPlayerManager.getCurrentClient()) == null || (currentResolution = currentClient.getCurrentResolution()) == null) {
                    currentResolution = "";
                }
                map.put("resolution_sdkkey", currentResolution);
                C16027069e.LIZIZ(map);
                C16027069e.LIZ(map);
                C2359291HGy.LIZLLL().sendLog("livesdk_live_backstage_watch_duration", map, Room.class, C274780Aj3.class);
            }
            this.LIZIZ = 0L;
        }
        ALogger.i("AudioLiveService#NotifyManager", "onBackgroundObEnd call");
        Disposable disposable = this.LIZLLL;
        if (disposable != null && !disposable.isDisposed()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            Disposable disposable2 = this.LIZLLL;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.LIZLLL = null;
        }
        Disposable disposable3 = this.LJ;
        if (disposable3 != null && !disposable3.isDisposed()) {
            Disposable disposable4 = this.LJ;
            if (disposable4 != null) {
                disposable4.dispose();
            }
            this.LJ = null;
        }
    }

    public final void LJ(boolean z, boolean z2, boolean z3) throws NumberFormatException {
        boolean z4;
        Object obj;
        String currentResolution;
        ILivePlayerClient currentClient;
        if (z) {
            if (z2) {
                this.LIZIZ = SystemClock.elapsedRealtime();
                if (!LIZJ()) {
                    AudienceVideoResolutionManager.LIZ(true);
                    HashMap map = new HashMap();
                    String str = ProfileManager.VERSION;
                    if (!z3) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    map.put("is_allowed", obj);
                    int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
                    if (C270180Abd.LIZ(linkMode, 8) || C270180Abd.LIZ(linkMode, 32)) {
                        map.put("interact_function", "chat_room");
                        if (C311730C3s.LIZ()) {
                            map.put("user_type", "connection_user");
                        } else {
                            map.put("user_type", "live_user");
                        }
                    }
                    boolean z5 = C940140aSn.LIZ;
                    if (C940140aSn.LIZJ(C442650HHg.LIZ())) {
                        map.put("switch_type", "mini_window");
                    } else {
                        map.put("switch_type", LiveAudienceAvatarConfig.DEFAULT);
                    }
                    if (C311730C3s.LIZ()) {
                        if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).enableCaptureAudioOnBackground(true)) {
                            str = "0";
                        }
                        map.put("is_voice", str);
                    }
                    String linkAnchorCount = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getLinkAnchorCount();
                    if (C270180Abd.LIZ(linkMode, 4)) {
                        map.put("room_link_status", "pk");
                        map.put("anchor_connect_status", linkAnchorCount);
                    }
                    if (C270180Abd.LIZ(linkMode, 64)) {
                        map.put("room_link_status", "connection");
                        map.put("anchor_connect_status", linkAnchorCount);
                    }
                    if (LivePlatformPlayerManager.INSTANCE == null || (currentClient = LivePlatformPlayerManager.getCurrentClient()) == null || (currentResolution = currentClient.getCurrentResolution()) == null) {
                        currentResolution = "";
                    }
                    map.put("resolution_sdkkey", currentResolution);
                    C16027069e.LIZ(map);
                    C16027069e.LIZIZ(map);
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_backstage_watch_start", map, Room.class, C274780Aj3.class);
                }
                ALogger.i("AudioLiveService#NotifyManager", "onBackgroundObStart call");
                Disposable disposable = this.LIZLLL;
                if (disposable != null && !disposable.isDisposed()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    Disposable disposable2 = this.LIZLLL;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    this.LIZLLL = null;
                }
                this.LIZLLL = C1631590sS2.LIZLLL(30L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS92S0110000_22(this, z3, 3), 110));
                Disposable disposable3 = this.LJ;
                if (disposable3 != null && !disposable3.isDisposed()) {
                    Disposable disposable4 = this.LJ;
                    if (disposable4 != null) {
                        disposable4.dispose();
                    }
                    this.LJ = null;
                }
                this.LJ = RxBus.LIZJ().LIZIZ(LiveEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS92S0110000_22(this, z3, 4), 110));
                return;
            }
            return;
        }
        LJFF("back_app", z3);
    }

    public final void LJIIIZ(boolean z, boolean z2, boolean z3, boolean z4) {
        Room currentRoom;
        if (!LIVE_AUDIO_BACKGROUND_NOTIFICATION_ENABLE.INSTANCE.getValue().booleanValue()) {
            ALogger.i("AudioLiveService#NotifyManager", "tryShowBackgroundNotification failed;  LIVE_AUDIO_BACKGROUND_NOTIFICATION_ENABLE is false");
            return;
        }
        boolean z5 = true;
        if (LIZJ() && !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).enableCaptureAudioOnBackground(z3)) {
            ALogger.i("AudioLiveService#NotifyManager", "tryShowBackgroundNotification failed;  anchorTalkRoomShowNotificationEnabled is false");
            return;
        }
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        if (iLiveRoomService != null && (currentRoom = iLiveRoomService.getCurrentRoom()) != null) {
            if (!C07NN.LIZJ(currentRoom).Dg(PaidSceneEnum.PAID_ROOM, null)) {
                ALogger.i("AudioLiveService#NotifyManager", "tryShowBackgroundNotification failed; paidManagerService returned");
                return;
            }
            if (currentRoom.getStreamType() != LiveMode.AUDIO && new SSettingKey<Boolean>() { // from class: X.0Zma
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                ALogger.i("AudioLiveService#NotifyManager", "tryShowBackgroundNotification failed; room.streamType != LiveMode.AUDIO && LIVE_JUST_AUDIO_NOTIFICATION_ENABLE.value");
                return;
            }
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null && liveService.isLiveTalkRoomFloatWindowShowing()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isStarted=");
                sb.append(AudioLiveService.j);
                sb.append(" isBackground=");
                sb.append(z);
                sb.append(" tryShowBackgroundNotification failed; isLiveTalkRoomFloatWindowShowing = true");
                ALogger.i("AudioLiveService#NotifyManager", StringBuilderCache.release(sb));
                if (AudioLiveService.j) {
                    C914540ZnV.LIZ();
                    return;
                }
                return;
            }
            if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).enableCaptureAudioOnBackground(z3)) {
                boolean z6 = C940140aSn.LIZ;
                if (C940140aSn.LIZJ(this.LIZJ)) {
                    if (C1124504Lg.LIZ.getValue().booleanValue() && AudioLiveService.j) {
                        C914540ZnV.LIZ();
                    }
                    ALogger.i("AudioLiveService#NotifyManager", "tryShowBackgroundNotification failed; isFloatWindowOpen=true");
                    return;
                }
            } else if (!LIZJ()) {
                C2388441IVb c2388441IVb = VideoFloatWindowManager.f;
                LiveFloatWindow liveFloatWindowLIZJ = C04OK.LIZ().LIZJ();
                if (liveFloatWindowLIZJ != null && liveFloatWindowLIZJ.isShowing()) {
                    if (C1124504Lg.LIZ.getValue().booleanValue() && AudioLiveService.j) {
                        C914540ZnV.LIZ();
                    }
                    ALogger.i("AudioLiveService#NotifyManager", "tryShowBackgroundNotification failed; VideoFloatWindowManager isShowing");
                    return;
                }
            }
            if (!z4 && (Build.VERSION.SDK_INT < 34 || !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkerUser(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser()) || !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkerUserUnSilence(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser()))) {
                z5 = false;
            }
            if (z || z5) {
                if (z2) {
                    if (z && z5) {
                        ALogger.i("AudioLiveService#NotifyManager", "background start but version 34+");
                        return;
                    }
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.notification.AudioLiveService");
                        Intent intent = new Intent(this.LIZJ, (Class<?>) AudioLiveService.class);
                        intent.setAction("com.bytedance.android.livesdk.audio_action.SHOW");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("tryShowBackgroundNotification call show isBackground=");
                        sb2.append(z);
                        sb2.append(" versionLinkMicBgLimit=");
                        sb2.append(z5);
                        ALogger.i("AudioLiveService#NotifyManager", StringBuilderCache.release(sb2));
                        LJIIIIZZ(this.LIZJ, intent);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.no.aud41", "trsbanot2", "java/lang/Exception", ProfileManager.VERSION);
                        C2359291HGy.LIZLLL().sendLog("livesdk_not_find_AudioLiveService", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString())), new Object[0]);
                        return;
                    }
                }
                if (z) {
                    return;
                }
            }
            ALogger.i("AudioLiveService#NotifyManager", "tryShowBackgroundNotification try stop");
            if (!z5) {
                C914540ZnV.LIZ();
                ALogger.i("AudioLiveService#NotifyManager", "tryShowBackgroundNotification stop call");
            }
        }
    }
}
