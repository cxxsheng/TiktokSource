package com.bytedance.ies.xelement.defaultimpl.player.impl.plugin.mediasession.session;

import X.C2200591Axi;
import X.InterfaceC2200311AxG;
import X.InterfaceC2200331AxI;
import X.InterfaceC2200461AxV;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.KeyEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class AndroidSessionController {
    public final InterfaceC2200331AxI LIZ;
    public final InterfaceC2200461AxV LIZIZ;
    public final InterfaceC2200311AxG LIZJ;
    public final MediaSessionCompat LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final MediaMetadataCompat.Builder LIZ() {
        return (MediaMetadataCompat.Builder) this.LJFF.getValue();
    }

    public final void LIZIZ() {
        try {
            MediaSessionCompat mediaSessionCompat = this.LIZLLL;
            mediaSessionCompat.setActive(false);
            mediaSessionCompat.setCallback(null);
            mediaSessionCompat.release();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.im.plu.med25.ses.and3", "rel", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZJ() {
        PlaybackState playbackStateLIZ = this.LIZ.LIZ();
        int i = C2200591Axi.LIZ[playbackStateLIZ.ordinal()];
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
        ((PlaybackStateCompat.Builder) this.LJ.getValue()).setActions(822L);
        ((PlaybackStateCompat.Builder) this.LJ.getValue()).setState(i2, this.LIZ.getCurrentPlaybackTime(), 1.0f);
        this.LIZLLL.setPlaybackState(((PlaybackStateCompat.Builder) this.LJ.getValue()).build());
        MediaSessionCompat mediaSessionCompat = this.LIZLLL;
        if (playbackStateLIZ == PlaybackState.PLAYBACK_STATE_STOPPED) {
            z = false;
        }
        mediaSessionCompat.setActive(z);
    }

    public AndroidSessionController(Context context, InterfaceC2200331AxI musicPlayer, InterfaceC2200461AxV musicQueue, InterfaceC2200311AxG musicPlayerQueueController, ComponentName mediaButtonReceiverComponentName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicPlayer, "musicPlayer");
        Intrinsics.checkNotNullParameter(musicQueue, "musicQueue");
        Intrinsics.checkNotNullParameter(musicPlayerQueueController, "musicPlayerQueueController");
        Intrinsics.checkNotNullParameter(mediaButtonReceiverComponentName, "mediaButtonReceiverComponentName");
        this.LIZ = musicPlayer;
        this.LIZIZ = musicQueue;
        this.LIZJ = musicPlayerQueueController;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(44));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(83));
        final MediaSessionCompat mediaSessionCompat = new MediaSessionCompat(context, "MediaSessionController", null, null);
        mediaSessionCompat.setMediaButtonReceiver(PendingIntent.getBroadcast(context, 0, new Intent("android.intent.action.MEDIA_BUTTON").setComponent(mediaButtonReceiverComponentName), 67108864));
        mediaSessionCompat.setCallback(new MediaSessionCompat.Callback() { // from class: X.1AxF
            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onPause() {
                super.onPause();
                if (mediaSessionCompat.isActive()) {
                    this.LIZ.LIZJ(new C2200371AxM("PAUSE_FROM_MEDIA_SESSION_CALLBACK"));
                }
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onPlay() {
                super.onPlay();
                if (mediaSessionCompat.isActive()) {
                    this.LIZ.LJFF(null);
                }
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onStop() {
                super.onStop();
                if (mediaSessionCompat.isActive()) {
                    this.LIZ.LIZIZ(new C2200371AxM("STOP_FROM_MEDIA_SESSION_CALLBACK"));
                }
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onSkipToNext() {
                super.onSkipToNext();
                if (mediaSessionCompat.isActive() && this.LIZIZ.LJIILL()) {
                    this.LIZJ.LJII(new C2200371AxM("operation_from_media_session_skip_to_next"));
                }
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onSkipToPrevious() {
                super.onSkipToPrevious();
                if (mediaSessionCompat.isActive() && this.LIZIZ.LJIILJJIL()) {
                    this.LIZJ.LJIL(new C2200371AxM("operation_from_media_session_skip_to_prev"));
                }
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final void onSeekTo(long j) {
                super.onSeekTo(j);
                if (mediaSessionCompat.isActive()) {
                    this.LIZ.LJI(j, null);
                }
            }

            @Override // android.support.v4.media.session.MediaSessionCompat.Callback
            public final boolean onMediaButtonEvent(Intent mediaButtonEvent) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(mediaButtonEvent, "mediaButtonEvent");
                KeyEvent keyEvent = (KeyEvent) mediaButtonEvent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    numValueOf = Integer.valueOf(keyEvent.getKeyCode());
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 86) {
                        C2349701Grd.LIZ.LIZJ("MediaSessionController", "KEYCODE_MEDIA_STOP");
                    } else if (numValueOf.intValue() == 79) {
                        C2349701Grd.LIZ.LIZJ("MediaSessionController", "KEYCODE_HEADSETHOOK");
                    } else if (numValueOf.intValue() == 85) {
                        C2349701Grd.LIZ.LIZJ("MediaSessionController", "KEYCODE_MEDIA_PLAY_PAUSE");
                    } else if (numValueOf.intValue() == 87) {
                        C2349701Grd.LIZ.LIZJ("MediaSessionController", "KEYCODE_MEDIA_NEXT");
                    } else if (numValueOf.intValue() == 88) {
                        C2349701Grd.LIZ.LIZJ("MediaSessionController", "KEYCODE_MEDIA_PREVIOUS");
                    } else if (numValueOf.intValue() == 127) {
                        C2349701Grd.LIZ.LIZJ("MediaSessionController", "KEYCODE_MEDIA_PAUSE");
                    } else if (numValueOf.intValue() == 126) {
                        C2349701Grd.LIZ.LIZJ("MediaSessionController", "KEYCODE_MEDIA_PLAY");
                    }
                }
                return super.onMediaButtonEvent(mediaButtonEvent);
            }
        });
        mediaSessionCompat.setFlags(3);
        this.LIZLLL = mediaSessionCompat;
    }
}
