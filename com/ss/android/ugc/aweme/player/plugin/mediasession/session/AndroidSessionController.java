package com.ss.android.ugc.aweme.player.plugin.mediasession.session;

import X.C1216570hee;
import X.C21712719rW;
import X.C2200021Awn;
import X.C442330HGa;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2199971Awi;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Looper;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.plugin.mediasession.common.MediaSessionService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class AndroidSessionController implements InterfaceC2199971Awi {
    public final Context a;
    public final String b;
    public final Lazy c;
    public final MediaSessionCompat d;
    public final Lazy e;
    public final Lazy f;

    public final MediaMetadataCompat.Builder LJ() {
        return (MediaMetadataCompat.Builder) this.f.getValue();
    }

    public final void LJIIIIZZ() {
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = this.b;
        serviceCenter.getClass();
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
        if (interfaceC2194661Ao9 != null) {
            PlaybackState playbackStateLIZ = interfaceC2194661Ao9.LIZ();
            int i = C1216570hee.LIZ[playbackStateLIZ.ordinal()];
            boolean z = true;
            int i2 = 3;
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i2 = 1;
                } else {
                    i2 = 2;
                }
            }
            ((PlaybackStateCompat.Builder) this.e.getValue()).setActions(822L);
            ((PlaybackStateCompat.Builder) this.e.getValue()).setState(i2, interfaceC2194661Ao9.getCurrentPlaybackTime(), 1.0f);
            this.d.setPlaybackState(((PlaybackStateCompat.Builder) this.e.getValue()).build());
            MediaSessionCompat mediaSessionCompat = this.d;
            if (playbackStateLIZ == PlaybackState.PLAYBACK_STATE_STOPPED) {
                z = false;
            }
            mediaSessionCompat.setActive(z);
        }
    }

    @Override // X.InterfaceC2199971Awi
    public final void release() {
        Object objCreateFailure;
        try {
            MediaSessionCompat mediaSessionCompat = this.d;
            mediaSessionCompat.setActive(false);
            mediaSessionCompat.setCallback(null);
            mediaSessionCompat.release();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.a, (C2200021Awn) this.c.getValue());
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.plu.med25.ses.and3", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C21712719rW c21712719rW = new C21712719rW("MediaSessionController");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Dsp.");
            sb.append("MediaSessionController");
            c21712719rW.LIZIZ(StringBuilderCache.release(sb), null, thM1869exceptionOrNullimpl);
        }
    }

    public AndroidSessionController(Context mContext, String mNameSpace, ComponentName serviceComponentName) {
        int i;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mNameSpace, "mNameSpace");
        Intrinsics.checkNotNullParameter(serviceComponentName, "serviceComponentName");
        this.a = mContext;
        this.b = mNameSpace;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 959));
        this.c = lazy;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(519));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(750));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AndroidSessionController_<init>_mMainHandler");
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
        }
        final MediaSessionCompat mediaSessionCompat = new MediaSessionCompat(mContext, "MediaSessionController", null, null);
        if (ABManager.getInstance().getIntValue(true, "music_harmony_use_media_session_receiver", 31744, 0) != 0 && !(true ^ C442330HGa.LJII())) {
            mediaSessionCompat.setMediaButtonReceiver(null);
        } else {
            Intent component = new Intent("android.intent.action.MEDIA_BUTTON").setComponent(serviceComponentName);
            if (Build.VERSION.SDK_INT >= 31) {
                i = 67108864;
            } else {
                i = 0;
            }
            mediaSessionCompat.setMediaButtonReceiver(PendingIntent.getService(mContext, 0, component, i));
        }
        mediaSessionCompat.setCallback(new MediaSessionCompat.Callback() { // from class: X.1Awo
            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onPause() throws JSONException {
                boolean z;
                super.onPause();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPause() invoke, isActive = ");
                sb.append(mediaSessionCompat.isActive());
                sb.append(", ID is ");
                sb.append(MediaSessionService.g);
                sb.append(", --- notification is null ? = ");
                if (MediaSessionService.h == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                C2198431AuE.LIZJ("MediaSessionController", StringBuilderCache.release(sb));
                if (mediaSessionCompat.isActive()) {
                    ServiceCenter serviceCenter = ServiceCenter.LIZ;
                    String str = this.b;
                    serviceCenter.getClass();
                    InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
                    if (interfaceC2194661Ao9 != null) {
                        interfaceC2194661Ao9.pause(new C18RH("PAUSE_FROM_MEDIA_SESSION_CALLBACK"));
                    }
                }
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onPlay() throws JSONException {
                boolean z;
                super.onPlay();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlay() invoke, isActive = ");
                sb.append(mediaSessionCompat.isActive());
                sb.append(", ID is ");
                sb.append(MediaSessionService.g);
                sb.append(", --- notification is null ? = ");
                if (MediaSessionService.h == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                C2198431AuE.LIZJ("MediaSessionController", StringBuilderCache.release(sb));
                if (mediaSessionCompat.isActive()) {
                    ServiceCenter serviceCenter = ServiceCenter.LIZ;
                    String str = this.b;
                    serviceCenter.getClass();
                    InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
                    if (interfaceC2194661Ao9 != null) {
                        interfaceC2194661Ao9.play(null);
                    }
                }
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onSkipToNext() throws JSONException {
                boolean z;
                super.onSkipToNext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSkipToNext() invoke, isActive = ");
                sb.append(mediaSessionCompat.isActive());
                sb.append(", ID is ");
                sb.append(MediaSessionService.g);
                sb.append(", --- notification is null ? = ");
                if (MediaSessionService.h == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                C2198431AuE.LIZJ("MediaSessionController", StringBuilderCache.release(sb));
                ServiceCenter serviceCenter = ServiceCenter.LIZ;
                String str = this.b;
                serviceCenter.getClass();
                InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
                if (interfaceC2194751AoI != null && mediaSessionCompat.isActive() && interfaceC2194751AoI.LJI(-1)) {
                    interfaceC2194751AoI.LJJJI(new C18RH("operation_from_media_session_skip_to_next"));
                }
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onSkipToPrevious() throws JSONException {
                boolean z;
                super.onSkipToPrevious();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSkipToPrevious() invoke, isActive = ");
                sb.append(mediaSessionCompat.isActive());
                sb.append(", ID is ");
                sb.append(MediaSessionService.g);
                sb.append(", --- notification is null ? = ");
                if (MediaSessionService.h == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                C2198431AuE.LIZJ("MediaSessionController", StringBuilderCache.release(sb));
                ServiceCenter serviceCenter = ServiceCenter.LIZ;
                String str = this.b;
                serviceCenter.getClass();
                InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
                if (interfaceC2194751AoI != null && mediaSessionCompat.isActive() && interfaceC2194751AoI.LJJI(-1)) {
                    interfaceC2194751AoI.LJJII(new C18RH("operation_from_media_session_skip_to_prev"));
                }
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onStop() throws JSONException {
                boolean z;
                super.onStop();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStop() invoke, isActive = ");
                sb.append(mediaSessionCompat.isActive());
                sb.append(", ID is ");
                sb.append(MediaSessionService.g);
                sb.append(", --- notification is null ? = ");
                if (MediaSessionService.h == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                C2198431AuE.LIZJ("MediaSessionController", StringBuilderCache.release(sb));
                if (mediaSessionCompat.isActive()) {
                    ServiceCenter serviceCenter = ServiceCenter.LIZ;
                    String str = this.b;
                    serviceCenter.getClass();
                    InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
                    if (interfaceC2194661Ao9 != null) {
                        interfaceC2194661Ao9.stop(new C18RH("STOP_FROM_MEDIA_SESSION_CALLBACK"));
                    }
                }
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onSeekTo(long j) throws JSONException {
                boolean z;
                super.onSeekTo(j);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSeekTo() invoke, isActive = ");
                sb.append(mediaSessionCompat.isActive());
                sb.append(", ID is ");
                sb.append(MediaSessionService.g);
                sb.append(", --- notification is null ? = ");
                if (MediaSessionService.h == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                C2198431AuE.LIZJ("MediaSessionController", StringBuilderCache.release(sb));
                if (mediaSessionCompat.isActive()) {
                    ServiceCenter serviceCenter = ServiceCenter.LIZ;
                    String str = this.b;
                    serviceCenter.getClass();
                    InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
                    if (interfaceC2194661Ao9 != null) {
                        interfaceC2194661Ao9.LIZIZ(j, null);
                    }
                }
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final boolean onMediaButtonEvent(Intent mediaButtonEvent) throws JSONException {
                boolean z;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(mediaButtonEvent, "mediaButtonEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMediaButtonEvent() invoke, isActive = ");
                sb.append(mediaSessionCompat.isActive());
                sb.append(", ID is ");
                sb.append(MediaSessionService.g);
                sb.append(", --- notification is null ? = ");
                if (MediaSessionService.h == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                C2198431AuE.LIZJ("MediaSessionController", StringBuilderCache.release(sb));
                if (!mediaSessionCompat.isActive()) {
                    return false;
                }
                KeyEvent keyEvent = (KeyEvent) mediaButtonEvent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null && (numValueOf = Integer.valueOf(keyEvent.getKeyCode())) != null) {
                    if (numValueOf.intValue() == 86) {
                        C2198431AuE.LIZJ("MediaSessionController", "KEYCODE_MEDIA_STOP");
                    } else if (numValueOf.intValue() == 79) {
                        C2198431AuE.LIZJ("MediaSessionController", "KEYCODE_HEADSETHOOK");
                    } else if (numValueOf.intValue() == 85) {
                        C2198431AuE.LIZJ("MediaSessionController", "KEYCODE_MEDIA_PLAY_PAUSE");
                    } else if (numValueOf.intValue() == 87) {
                        C2198431AuE.LIZJ("MediaSessionController", "KEYCODE_MEDIA_NEXT");
                    } else if (numValueOf.intValue() == 88) {
                        C2198431AuE.LIZJ("MediaSessionController", "KEYCODE_MEDIA_PREVIOUS");
                    } else if (numValueOf.intValue() == 127) {
                        C2198431AuE.LIZJ("MediaSessionController", "KEYCODE_MEDIA_PAUSE");
                    } else if (numValueOf.intValue() == 126) {
                        C2198431AuE.LIZJ("MediaSessionController", "KEYCODE_MEDIA_PLAY");
                    }
                }
                return super.onMediaButtonEvent(mediaButtonEvent);
            }
        }, transmitHandler);
        mediaSessionCompat.setFlags(3);
        this.d = mediaSessionCompat;
        if (Build.VERSION.SDK_INT >= 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(mContext, (BroadcastReceiver) lazy.getValue(), new IntentFilter("android.media.AUDIO_BECOMING_NOISY"), 4);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(mContext, (BroadcastReceiver) lazy.getValue(), new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
        }
    }
}
