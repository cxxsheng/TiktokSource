package com.ss.android.ugc.aweme.back_ground_play.service;

import X.BinderC20211113vu;
import X.C03B7;
import X.C1349460l6z;
import X.C1671290tU4;
import X.C21629519e6;
import X.C2201481Az9;
import X.InterfaceC1067450dm8;
import X.InterfaceC1671250tU0;
import X.InterfaceC20207113vG;
import X.ServiceConnectionC20207013vF;
import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.AudioManager;
import android.os.Build;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.helper.AudioManagerHelper;
import com.ss.android.ugc.aweme.back_ground_play.model.BgPlayAbilityConfig;
import com.ss.android.ugc.aweme.back_ground_play.model.KeepBgPlayModel;
import com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayConnection;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BugFixConfig;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class KeepBgPlayConnection implements InterfaceC1671250tU0, InterfaceC1067450dm8 {
    public final Context a;
    public boolean b;
    public BinderC20211113vu c;
    public InterfaceC20207113vG d;
    public int e;
    public long f;
    public final AudioManagerHelper g;
    public BgPlayAbilityConfig h;
    public InterfaceC1067450dm8 i;
    public Aweme j;
    public final Lazy k;
    public final ServiceConnectionC20207013vF l;

    @Override // X.InterfaceC1067450dm8
    public final ITrackContext mh() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 referrerTrackNode() {
        return null;
    }

    @Override // X.InterfaceC1671250tU0
    public final boolean LIZLLL() {
        return this.b;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 parentTrackNode() {
        return this.i;
    }

    @Override // X.InterfaceC1671250tU0
    public final void LIZJ() {
        AudioManager.AudioPlaybackCallback audioPlaybackCallback;
        AudioManager audioManager;
        KeepBgPlayService keepBgPlayService;
        C2201481Az9 c2201481Az9;
        BinderC20211113vu binderC20211113vu = this.c;
        if (binderC20211113vu != null && (c2201481Az9 = (keepBgPlayService = binderC20211113vu.a).c) != null) {
            keepBgPlayService.b = true;
            if (!c2201481Az9.LJI) {
                Notification notificationLIZ = c2201481Az9.LIZ();
                c2201481Az9.LIZJ = notificationLIZ;
                try {
                    if (Build.VERSION.SDK_INT >= 34) {
                        if (notificationLIZ != null) {
                            c2201481Az9.LIZ.startForeground(R.id.nwk, notificationLIZ, 2);
                        }
                    } else {
                        c2201481Az9.LIZ.startForeground(R.id.nwk, notificationLIZ);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac7.no.kee2", "sfor3ser", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("KeepBgNotificationController", "创建前台服务异常", th);
                }
            }
            CrashlyticsWrapper.log(6, "KeepBgPlayService", "startForeground");
        }
        if (BugFixConfig.LIZ()) {
            if (!((Boolean) this.k.getValue()).booleanValue() && !C1671290tU4.LJIILJJIL() && C1671290tU4.LJFF()) {
                this.g.LIZJ();
            }
        } else if (!((Boolean) this.k.getValue()).booleanValue() && !BgPIPPlayOptConfig.LIZ()) {
            this.g.LIZJ();
        }
        AudioManagerHelper audioManagerHelper = this.g;
        if (Build.VERSION.SDK_INT >= 26 && (audioPlaybackCallback = (AudioManager.AudioPlaybackCallback) audioManagerHelper.e.getValue()) != null && (audioManager = audioManagerHelper.b) != null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AudioManagerHelper_registerAudioPlaybackCallback");
            audioManager.registerAudioPlaybackCallback(audioPlaybackCallback, transmitHandler);
        }
        audioManagerHelper.c = true;
    }

    @Override // X.InterfaceC1671250tU0
    public final void LJII() {
        AudioManager.AudioPlaybackCallback audioPlaybackCallback;
        AudioManager audioManager;
        AudioManager.AudioPlaybackCallback audioPlaybackCallback2;
        AudioManager audioManager2;
        AudioManager.AudioPlaybackCallback audioPlaybackCallback3;
        AudioManager audioManager3;
        try {
            BinderC20211113vu binderC20211113vu = this.c;
            if (binderC20211113vu != null) {
                binderC20211113vu.a.LIZLLL();
            }
            this.g.LIZ();
            AudioManagerHelper audioManagerHelper = this.g;
            int i = Build.VERSION.SDK_INT;
            if (i >= 26 && (audioPlaybackCallback3 = (AudioManager.AudioPlaybackCallback) audioManagerHelper.e.getValue()) != null && (audioManager3 = audioManagerHelper.b) != null) {
                audioManager3.unregisterAudioPlaybackCallback(audioPlaybackCallback3);
            }
            audioManagerHelper.c = false;
            this.a.unbindService(this.l);
            this.a.stopService(new Intent(this.a, (Class<?>) KeepBgPlayService.class));
            this.b = false;
            AudioManagerHelper audioManagerHelper2 = this.g;
            if (i >= 26 && (audioPlaybackCallback2 = (AudioManager.AudioPlaybackCallback) audioManagerHelper2.e.getValue()) != null && (audioManager2 = audioManagerHelper2.b) != null) {
                audioManager2.unregisterAudioPlaybackCallback(audioPlaybackCallback2);
            }
            audioManagerHelper2.c = false;
            audioManagerHelper2.LIZ();
            audioManagerHelper2.b = null;
            audioManagerHelper2.d = null;
            if (i >= 26 && (audioPlaybackCallback = (AudioManager.AudioPlaybackCallback) audioManagerHelper2.e.getValue()) != null && (audioManager = audioManagerHelper2.b) != null) {
                audioManager.unregisterAudioPlaybackCallback(audioPlaybackCallback);
            }
            CrashlyticsWrapper.log(6, "KeepBgPlayConnection", " unbindService");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac7.se.kee4", "unbser", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("KeepBgPlayConnection", "error unbinding service", th);
        }
    }

    @Override // X.InterfaceC1671250tU0
    public final void LJI(InterfaceC1067450dm8 interfaceC1067450dm8) {
        this.i = interfaceC1067450dm8;
    }

    @Override // X.InterfaceC1671250tU0
    public final void LIZIZ(BgPlayAbilityConfig bgPlayAbilityConfig) {
        Intrinsics.checkNotNullParameter(bgPlayAbilityConfig, "bgPlayAbilityConfig");
        this.h = bgPlayAbilityConfig;
    }

    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
    public final void w9(C03B7 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.13vF] */
    public KeepBgPlayConnection(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.e = 1;
        this.g = new AudioManagerHelper(context);
        this.h = new BgPlayAbilityConfig(false, false, false, false, false, 31);
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(181));
        this.l = new ServiceConnection() { // from class: X.13vF
            public AsyncContext _async_context;

            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(iBinder);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
            }

            public final void LIZ(IBinder iBinder) {
                BinderC20211113vu binderC20211113vu;
                KeepBgPlayConnection keepBgPlayConnection = this.a;
                if (iBinder instanceof BinderC20211113vu) {
                    binderC20211113vu = (BinderC20211113vu) iBinder;
                } else {
                    binderC20211113vu = null;
                }
                keepBgPlayConnection.c = binderC20211113vu;
                keepBgPlayConnection.LIZJ();
                KeepBgPlayConnection keepBgPlayConnection2 = this.a;
                BinderC20211113vu binderC20211113vu2 = keepBgPlayConnection2.c;
                if (binderC20211113vu2 != null) {
                    binderC20211113vu2.LIZ(keepBgPlayConnection2.e);
                }
                KeepBgPlayConnection keepBgPlayConnection3 = this.a;
                BinderC20211113vu binderC20211113vu3 = keepBgPlayConnection3.c;
                if (binderC20211113vu3 != null) {
                    binderC20211113vu3.LIZIZ(keepBgPlayConnection3.e, keepBgPlayConnection3.f);
                }
                KeepBgPlayConnection keepBgPlayConnection4 = this.a;
                BinderC20211113vu binderC20211113vu4 = keepBgPlayConnection4.c;
                if (binderC20211113vu4 != null) {
                    binderC20211113vu4.a.i = keepBgPlayConnection4;
                    binderC20211113vu4.a.f = keepBgPlayConnection4.d;
                }
            }
        };
    }

    public static int LJIIJ(Aweme aweme) {
        int i;
        int duration = 0;
        if (C21629519e6.LJJJIL(aweme)) {
            ImageAlbumMusicInfo imageAlbumMusicInfo = aweme.imageAlbumMusicInfo;
            if (imageAlbumMusicInfo != null && imageAlbumMusicInfo.endTime > imageAlbumMusicInfo.beginTime) {
                if (imageAlbumMusicInfo != null) {
                    i = imageAlbumMusicInfo.endTime;
                    duration = imageAlbumMusicInfo.beginTime;
                } else {
                    i = 0;
                }
                return i - duration;
            }
            Music music = aweme.getMusic();
            if (music != null) {
                duration = music.getDuration();
            }
            return duration * 1000;
        }
        Video video = aweme.getVideo();
        if (video == null) {
            return 0;
        }
        return video.getDuration();
    }

    @Override // X.InterfaceC1671250tU0
    public final void LIZ(InterfaceC20207113vG proxy) {
        AudioManager audioManager;
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.d = proxy;
        AudioManagerHelper audioManagerHelper = this.g;
        audioManagerHelper.getClass();
        audioManagerHelper.d = proxy;
        Object systemService = audioManagerHelper.a.getApplicationContext().getSystemService("audio");
        if (systemService instanceof AudioManager) {
            audioManager = (AudioManager) systemService;
        } else {
            audioManager = null;
        }
        audioManagerHelper.b = audioManager;
        if (audioManager == null) {
            ALog.e("AudioManagerHelper", "获取audio manager失败");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00bd  */
    @Override // X.InterfaceC1671250tU0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int r12) {
        /*
            r11 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r11.j
            if (r2 != 0) goto L5
            return
        L5:
            X.13vu r0 = r11.c
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayService r0 = r0.a
            int r0 = r0.k
            r8 = r12
            if (r8 <= 0) goto L91
            if (r0 == r8) goto L91
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateDuration: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "KeepBgPlayConnection"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            boolean r0 = com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig.LIZIZ()
            r1 = 0
            r9 = 0
            if (r0 == 0) goto La4
            com.ss.android.ugc.aweme.feed.model.Video r0 = r2.getVideo()
            if (r0 == 0) goto Lbd
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getCover()
            if (r0 == 0) goto Lbd
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto Lbd
            java.lang.Object r7 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            java.lang.String r7 = (java.lang.String) r7
        L47:
            X.13vu r1 = r11.c
            if (r1 == 0) goto L91
            com.ss.android.ugc.aweme.back_ground_play.model.KeepBgPlayModel r3 = new com.ss.android.ugc.aweme.back_ground_play.model.KeepBgPlayModel
            java.lang.String r0 = r2.getAid()
            java.lang.String r4 = X.C1349460l6z.LIZ(r0)
            java.lang.String r0 = r2.getTitle()
            if (r0 == 0) goto L9f
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto L9f
            java.lang.String r0 = r2.getTitle()
        L65:
            java.lang.String r5 = X.C1349460l6z.LIZ(r0)
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.getAuthor()
            if (r0 == 0) goto L9d
            java.lang.String r0 = r0.getNickname()
        L73:
            java.lang.String r6 = X.C1349460l6z.LIZ(r0)
            boolean r0 = com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig.LIZIZ()
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.feed.model.Video r0 = r2.getVideo()
            if (r0 == 0) goto L87
            com.ss.android.ugc.aweme.base.model.UrlModel r9 = r0.getCover()
        L87:
            com.ss.android.ugc.aweme.back_ground_play.model.BgPlayAbilityConfig r10 = r11.h
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayService r0 = r1.a
            r0.LJ(r3)
        L91:
            return
        L92:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r2.getVideo()
            if (r0 == 0) goto L87
            com.ss.android.ugc.aweme.base.model.UrlModel r9 = r0.getOriginCover()
            goto L87
        L9d:
            r0 = r9
            goto L73
        L9f:
            java.lang.String r0 = r2.getDesc()
            goto L65
        La4:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r2.getVideo()
            if (r0 == 0) goto Lbd
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getOriginCover()
            if (r0 == 0) goto Lbd
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto Lbd
            java.lang.Object r7 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            java.lang.String r7 = (java.lang.String) r7
            goto L47
        Lbd:
            r7 = r9
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayConnection.LJ(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
    @Override // X.InterfaceC1671250tU0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            r10 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r10.j = r11
            boolean r0 = com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig.LIZIZ()
            r1 = 0
            r8 = 0
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.feed.model.Video r0 = r11.getVideo()
            if (r0 == 0) goto La1
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getCover()
            if (r0 == 0) goto La1
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto La1
            java.lang.Object r6 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            java.lang.String r6 = (java.lang.String) r6
        L27:
            X.13vu r1 = r10.c
            if (r1 == 0) goto L75
            com.ss.android.ugc.aweme.back_ground_play.model.KeepBgPlayModel r2 = new com.ss.android.ugc.aweme.back_ground_play.model.KeepBgPlayModel
            java.lang.String r0 = r11.getAid()
            java.lang.String r3 = X.C1349460l6z.LIZ(r0)
            java.lang.String r0 = r11.getTitle()
            if (r0 == 0) goto L83
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto L83
            java.lang.String r0 = r11.getTitle()
        L45:
            java.lang.String r4 = X.C1349460l6z.LIZ(r0)
            com.ss.android.ugc.aweme.profile.model.User r0 = r11.getAuthor()
            if (r0 == 0) goto L81
            java.lang.String r0 = r0.getNickname()
        L53:
            java.lang.String r5 = X.C1349460l6z.LIZ(r0)
            int r7 = LJIIJ(r11)
            boolean r0 = com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig.LIZIZ()
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.feed.model.Video r0 = r11.getVideo()
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.base.model.UrlModel r8 = r0.getCover()
        L6b:
            com.ss.android.ugc.aweme.back_ground_play.model.BgPlayAbilityConfig r9 = r10.h
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayService r0 = r1.a
            r0.LJ(r2)
        L75:
            return
        L76:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r11.getVideo()
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.base.model.UrlModel r8 = r0.getOriginCover()
            goto L6b
        L81:
            r0 = r8
            goto L53
        L83:
            java.lang.String r0 = r11.getDesc()
            goto L45
        L88:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r11.getVideo()
            if (r0 == 0) goto La1
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getOriginCover()
            if (r0 == 0) goto La1
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto La1
            java.lang.Object r6 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            java.lang.String r6 = (java.lang.String) r6
            goto L27
        La1:
            r6 = r8
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayConnection.LJFF(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.InterfaceC1671250tU0
    public final void LJIIIIZZ(Aweme aweme) {
        String str;
        String desc;
        String nickname;
        UrlModel originCover;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        try {
            this.j = aweme;
            Intent intent = new Intent(this.a, (Class<?>) KeepBgPlayService.class);
            Video video = aweme.getVideo();
            UrlModel originCover2 = null;
            if (video != null && (originCover = video.getOriginCover()) != null && (urlList = originCover.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
            } else {
                str = null;
            }
            String strLIZ = C1349460l6z.LIZ(aweme.getAid());
            String title = aweme.getTitle();
            if (title != null && !StringsKt__StringsKt.isBlank(title)) {
                desc = aweme.getTitle();
            } else {
                desc = aweme.getDesc();
            }
            String strLIZ2 = C1349460l6z.LIZ(desc);
            User author = aweme.getAuthor();
            if (author != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            String strLIZ3 = C1349460l6z.LIZ(nickname);
            int iLJIIJ = LJIIJ(aweme);
            if (BgAudioPlayAutoPlayConfig.LIZIZ()) {
                Video video2 = aweme.getVideo();
                if (video2 != null) {
                    originCover2 = video2.getCover();
                }
            } else {
                Video video3 = aweme.getVideo();
                if (video3 != null) {
                    originCover2 = video3.getOriginCover();
                }
            }
            intent.putExtra("bg_play_info", new KeepBgPlayModel(strLIZ, strLIZ2, strLIZ3, str, iLJIIJ, originCover2, this.h));
            if (Build.VERSION.SDK_INT >= 34) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.a, intent, this.l, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.a, intent, this.l, 1);
            }
            this.b = true;
            CrashlyticsWrapper.log(6, "KeepBgPlayConnection", " bindService");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac7.se.kee4", "biser", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("KeepBgPlayConnection", "error binding service", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    @Override // X.InterfaceC1671250tU0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(int r3, long r4) {
        /*
            r2 = this;
            int r0 = r2.e
            if (r0 == r3) goto L29
            r2.e = r3
            kotlin.Lazy r0 = r2.k
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L55
            boolean r0 = com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig.LIZ()
            if (r0 != 0) goto L55
            r0 = 3
            if (r3 != r0) goto L50
            com.ss.android.ugc.aweme.back_ground_play.helper.AudioManagerHelper r0 = r2.g
            r0.LIZJ()
        L22:
            X.13vu r0 = r2.c
            if (r0 == 0) goto L29
            r0.LIZ(r3)
        L29:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updatePlayState state = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", progress = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "KeepBgPlayConnection"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            r2.f = r4
            X.13vu r0 = r2.c
            if (r0 == 0) goto L4f
            r0.LIZIZ(r3, r4)
        L4f:
            return
        L50:
            com.ss.android.ugc.aweme.back_ground_play.helper.AudioManagerHelper r0 = r2.g
            r0.LIZ()
        L55:
            r0 = 6
            if (r3 == r0) goto L29
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayConnection.LJIIIZ(int, long):void");
    }
}
