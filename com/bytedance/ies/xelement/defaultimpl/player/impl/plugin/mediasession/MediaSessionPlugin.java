package com.bytedance.ies.xelement.defaultimpl.player.impl.plugin.mediasession;

import X.AbstractC2200471AxW;
import X.C11H9;
import X.C2200411AxQ;
import X.C2200481AxX;
import X.C2200491AxY;
import X.C2200531Axc;
import X.C2200611Axk;
import X.InterfaceC2200331AxI;
import X.InterfaceC2200501AxZ;
import X.InterfaceC2200551Axe;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.SeekState;
import com.bytedance.ies.xelement.defaultimpl.player.impl.plugin.mediasession.notification.NotificationController;
import com.bytedance.ies.xelement.defaultimpl.player.impl.plugin.mediasession.session.AndroidSessionController;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MediaSessionPlugin extends AbstractC2200471AxW {
    public final Context b;
    public final C11H9 c;
    public final InterfaceC2200551Axe d;
    public final int e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public NotificationController i;
    public AndroidSessionController j;
    public boolean k;

    @Override // X.InterfaceC2349911Gry
    public final void onDetach() {
        LJIIZILJ();
    }

    @Override // X.AbstractC2200471AxW, X.InterfaceC2349921Grz
    public final void onPrepared() {
        long duration;
        AndroidSessionController androidSessionController = this.j;
        if (androidSessionController != null) {
            MediaMetadataCompat.Builder builderLIZ = androidSessionController.LIZ();
            InterfaceC2200501AxZ current = androidSessionController.LIZIZ.getCurrent();
            if (current != null) {
                duration = current.getDuration();
            } else {
                duration = 0;
            }
            long duration2 = androidSessionController.LIZ.getDuration();
            if (duration2 > 0) {
                duration = duration2;
            }
            builderLIZ.putLong("android.media.metadata.DURATION", duration);
            androidSessionController.LIZLLL.setMetadata(androidSessionController.LIZ().build());
        }
    }

    public final void LJIIZILJ() {
        C11H9 c11h9 = this.c;
        if (c11h9 != null) {
            c11h9.cancel();
        }
        try {
            LocalBroadcastManager.getInstance(this.b).unregisterReceiver((C2200491AxY) this.f.getValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.b, (C2200411AxQ) this.g.getValue());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.im.plu.med25.MediaSessionPlugin", "rel", "java/lang/Throwable", ProfileManager.VERSION);
        }
        NotificationController notificationController = this.i;
        if (notificationController != null) {
            notificationController.LJ();
        }
        this.i = null;
        AndroidSessionController androidSessionController = this.j;
        if (androidSessionController != null) {
            androidSessionController.LIZIZ();
        }
        this.j = null;
        this.k = false;
    }

    public final void LJIJ() {
        PlaybackState currentPlaybackState;
        InterfaceC2200331AxI interfaceC2200331AxI;
        AndroidSessionController androidSessionController = this.j;
        if (androidSessionController != null) {
            androidSessionController.LIZJ();
        }
        NotificationController notificationController = this.i;
        if (notificationController != null) {
            C2200481AxX c2200481AxX = this.a;
            if (c2200481AxX == null || (interfaceC2200331AxI = c2200481AxX.LJ) == null || (currentPlaybackState = interfaceC2200331AxI.LIZ()) == null) {
                currentPlaybackState = PlaybackState.PLAYBACK_STATE_STOPPED;
            }
            Intrinsics.checkNotNullParameter(currentPlaybackState, "currentPlaybackState");
            if (C2200611Axk.LIZ[currentPlaybackState.ordinal()] == 1) {
                if (notificationController.LIZJ().LIZIZ) {
                    QmiHandler.removeMessages2(notificationController.LIZIZ(), 1);
                    QmiHandler.removeMessages2(notificationController.LIZIZ(), 2);
                    notificationController.LIZIZ().sendMessageDelayed(Message.obtain(notificationController.LIZIZ(), 2), 300L);
                    return;
                }
                return;
            }
            C2200531Axc c2200531Axc = notificationController.LJII;
            if (c2200531Axc == null) {
                return;
            }
            c2200531Axc.LIZ = Boolean.valueOf(currentPlaybackState.isPlayingState());
            c2200531Axc.LIZIZ = Boolean.valueOf(notificationController.LIZIZ.LJIILJJIL());
            c2200531Axc.LIZJ = Boolean.valueOf(notificationController.LIZIZ.LJIILL());
            notificationController.LJFF(c2200531Axc);
        }
    }

    @Override // X.AbstractC2200471AxW, X.InterfaceC2349921Grz
    public final void onPlaybackTimeChanged(long j) {
        AndroidSessionController androidSessionController = this.j;
        if (androidSessionController != null) {
            androidSessionController.LIZJ();
        }
    }

    @Override // X.AbstractC2200471AxW, X.InterfaceC2349921Grz
    public final void LJIIL(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
        LJIJ();
    }

    @Override // X.AbstractC2200471AxW, X.InterfaceC2349921Grz
    public final void LJIIJJI(PlaybackState currentState) {
        boolean z;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (currentState != PlaybackState.PLAYBACK_STATE_STOPPED) {
            z = true;
        } else {
            z = false;
        }
        AndroidSessionController androidSessionController = this.j;
        if (androidSessionController != null) {
            androidSessionController.LIZLLL.setActive(z);
        }
        NotificationController notificationController = this.i;
        if (notificationController != null) {
            notificationController.LIZJ().LIZ = z;
        }
        LJIJ();
    }

    @Override // X.AbstractC2200471AxW, X.InterfaceC2349861Grt
    public final void LJI(InterfaceC2200501AxZ interfaceC2200501AxZ) {
        if (interfaceC2200501AxZ == null) {
            LJIIZILJ();
            return;
        }
        if (!this.k) {
            C2200481AxX c2200481AxX = this.a;
            if (c2200481AxX != null) {
                AndroidSessionController androidSessionController = new AndroidSessionController(this.b, c2200481AxX.LJ, c2200481AxX.LJFF, c2200481AxX.LJI, (ComponentName) this.h.getValue());
                Context context = this.b;
                MediaSessionCompat.Token sessionToken = androidSessionController.LIZLLL.getSessionToken();
                Intrinsics.checkNotNullExpressionValue(sessionToken, "mMediaSessionCompat.sessionToken");
                this.i = new NotificationController(context, sessionToken, c2200481AxX.LJFF, (ComponentName) this.h.getValue(), this.d, this.e);
                this.j = androidSessionController;
            }
            LocalBroadcastManager.getInstance(this.b).registerReceiver((BroadcastReceiver) this.f.getValue(), new IntentFilter("intent.filter.X_ELEMENT_X_AUDIO_MEDIA_SESSION_BROADCAST"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.b, (BroadcastReceiver) this.g.getValue(), new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.k = true;
        }
        AndroidSessionController androidSessionController2 = this.j;
        if (androidSessionController2 != null) {
            MediaMetadataCompat.Builder builderLIZ = androidSessionController2.LIZ();
            builderLIZ.putString("android.media.metadata.TITLE", interfaceC2200501AxZ.getSongName());
            builderLIZ.putString("android.media.metadata.ALBUM", interfaceC2200501AxZ.getAlbumName());
            builderLIZ.putString("android.media.metadata.ARTIST", interfaceC2200501AxZ.getArtistName());
            long duration = interfaceC2200501AxZ.getDuration();
            long duration2 = androidSessionController2.LIZ.getDuration();
            if (duration2 > 0) {
                duration = duration2;
            }
            builderLIZ.putLong("android.media.metadata.DURATION", duration);
            builderLIZ.putBitmap("android.media.metadata.ART", null);
            androidSessionController2.LIZLLL.setActive(true);
            androidSessionController2.LIZLLL.setMetadata(androidSessionController2.LIZ().build());
        }
        NotificationController notificationController = this.i;
        if (notificationController != null) {
            C2200531Axc c2200531Axc = new C2200531Axc(0);
            c2200531Axc.LIZ = Boolean.FALSE;
            c2200531Axc.LIZIZ = Boolean.valueOf(notificationController.LIZIZ.LJIILJJIL());
            c2200531Axc.LIZJ = Boolean.valueOf(notificationController.LIZIZ.LJIILL());
            c2200531Axc.LIZLLL = interfaceC2200501AxZ.getSongName();
            c2200531Axc.LJ = interfaceC2200501AxZ.getArtistName();
            c2200531Axc.LJFF = interfaceC2200501AxZ.getAlbumName();
            c2200531Axc.LJI = null;
            notificationController.LJFF(c2200531Axc);
            notificationController.LJII = c2200531Axc;
        }
        C11H9 c11h9 = this.c;
        if (c11h9 != null) {
            c11h9.LIZ(interfaceC2200501AxZ.getCoverUrl(), new ALambdaS930S0100000_46(this, 70));
        }
        LJIJ();
    }

    public MediaSessionPlugin(Context mContext, C11H9 c11h9, InterfaceC2200551Axe interfaceC2200551Axe, int i) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.b = mContext;
        this.c = c11h9;
        this.d = interfaceC2200551Axe;
        this.e = i;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 141));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 139));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 140));
    }
}
