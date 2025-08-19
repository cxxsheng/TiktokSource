package com.ss.android.ugc.aweme.pinch.bgplay.service.notification;

import X.C1664550tJC;
import X.C1664560tJD;
import X.C1671290tU4;
import X.InterfaceC1658440t9L;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlaybackModeHelper;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MediaSessionController {
    public final Context LIZ;
    public MediaSessionCompat LIZIZ;
    public final Lazy LIZJ;
    public int LIZLLL;
    public int LJ;
    public final TransmitHandler LJFF;
    public InterfaceC1659530tB6 LJI;
    public final Lazy LJII;

    public final class BackgroundAudioSessionCallback extends MediaSessionCompat.Callback {
        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onFastForward() {
            super.onFastForward();
            MediaSessionController mediaSessionController = MediaSessionController.this;
            mediaSessionController.LIZJ(new ALambdaS864S0100000_33(mediaSessionController, 860));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onRewind() {
            super.onRewind();
            MediaSessionController mediaSessionController = MediaSessionController.this;
            mediaSessionController.LIZJ(new ALambdaS864S0100000_33(mediaSessionController, 861));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onPause() {
            super.onPause();
            MediaSessionController.this.LIZJ(AFLambdaS331S0000000_33.get$arr$(677));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onPlay() {
            super.onPlay();
            MediaSessionController.this.LIZJ(AFLambdaS331S0000000_33.get$arr$(678));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onStop() {
            super.onStop();
            MediaSessionController.this.LIZJ(AFLambdaS331S0000000_33.get$arr$(681));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onSkipToNext() {
            super.onSkipToNext();
            if (MediaSessionController.this.LIZ()) {
                MediaSessionController.this.LIZJ(AFLambdaS331S0000000_33.get$arr$(679));
            } else {
                C1664560tJD.LIZ.LJIIL(MediaSessionController.this.LIZIZ());
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onSkipToPrevious() {
            super.onSkipToPrevious();
            if (MediaSessionController.this.LIZ()) {
                MediaSessionController.this.LIZJ(AFLambdaS331S0000000_33.get$arr$(680));
            } else {
                C1664560tJD.LIZ.LJIIL(-MediaSessionController.this.LIZIZ());
            }
        }

        public BackgroundAudioSessionCallback() {
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final void onSeekTo(final long j) {
            super.onSeekTo(j);
            final MediaSessionController mediaSessionController = MediaSessionController.this;
            mediaSessionController.LIZJ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.pinch.bgplay.service.notification.MediaSessionController$BackgroundAudioSessionCallback$onSeekTo$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x00cf  */
                /* JADX WARN: Removed duplicated region for block: B:49:0x0113  */
                @Override // kotlin.jvm.functions.Function0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                    /*
                        Method dump skipped, instructions count: 299
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.bgplay.service.notification.MediaSessionController$BackgroundAudioSessionCallback$onSeekTo$1.invoke():java.lang.Object");
                }
            });
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.Callback
        public final boolean onMediaButtonEvent(Intent mediaButtonIntent) {
            Intrinsics.checkNotNullParameter(mediaButtonIntent, "mediaButtonIntent");
            MediaSessionCompat mediaSessionCompat = MediaSessionController.this.LIZIZ;
            Integer numValueOf = null;
            if (mediaSessionCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
                mediaSessionCompat = null;
            }
            if (mediaSessionCompat.isActive()) {
                KeyEvent keyEvent = (KeyEvent) mediaButtonIntent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMediaButtonEvent ");
                if (keyEvent != null) {
                    numValueOf = Integer.valueOf(keyEvent.getKeyCode());
                }
                sb.append(numValueOf);
                ALog.d("MediaSessionController", StringBuilderCache.release(sb));
                return super.onMediaButtonEvent(mediaButtonIntent);
            }
            return false;
        }
    }

    public final int LIZIZ() {
        return ((Number) this.LJII.getValue()).intValue();
    }

    public final boolean LIZ() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        InterfaceC1658440t9L interfaceC1658440t9LFeedStoryContext;
        if (((!BgAudioPlaybackModeConfig.LIZLLL() || !BgPlaybackModeHelper.LIZ()) && !BgAudioPlaybackModeConfig.LIZJ()) || (interfaceC1659530tB6 = this.LJI) == null || (interfaceC1658440t9LFeedStoryContext = interfaceC1659530tB6.feedStoryContext()) == null || !interfaceC1658440t9LFeedStoryContext.LJII() || !C1671290tU4.LJFF() || C1671290tU4.LJIILJJIL()) {
            return false;
        }
        return true;
    }

    public final void LIZJ(final Function0<Unit> function0) {
        this.LJFF.post(new Runnable() { // from class: X.0JbJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }

    public MediaSessionController(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(682));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MediaSessionController_<init>_handler");
        this.LJFF = transmitHandler;
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(445));
    }

    public final void LJ(Bitmap bitmap) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            return;
        }
        try {
            ((MediaMetadataCompat.Builder) this.LIZJ.getValue()).putBitmap("android.media.metadata.ART", bitmap);
            MediaSessionCompat mediaSessionCompat = this.LIZIZ;
            if (mediaSessionCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
                mediaSessionCompat = null;
            }
            mediaSessionCompat.setMetadata(((MediaMetadataCompat.Builder) this.LIZJ.getValue()).build());
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pin.bgp.se.no.med38", "ucovim", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            CrashlyticsWrapper.log("releaseRunCatching", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl));
        }
        Result.m1873isSuccessimpl(objCreateFailure);
    }

    public final void LJFF(Aweme aweme) {
        String title;
        String strLIZIZ;
        if (aweme == null) {
            return;
        }
        this.LIZLLL = C1664550tJC.LIZ(aweme, C1664560tJD.LIZ.LIZIZ);
        User author = aweme.getAuthor();
        String str = "";
        MediaSessionCompat mediaSessionCompat = null;
        if (author != null && (strLIZIZ = UserNameUtils.LIZIZ(author, "")) != null) {
            str = strLIZIZ;
        }
        if (TextUtils.isEmpty(aweme.getTitle())) {
            title = aweme.getDesc();
        } else {
            title = aweme.getTitle();
        }
        MediaMetadataCompat.Builder builder = (MediaMetadataCompat.Builder) this.LIZJ.getValue();
        builder.putString("android.media.metadata.MEDIA_ID", aweme.getAid());
        builder.putString("android.media.metadata.TITLE", title);
        builder.putString("android.media.metadata.DISPLAY_SUBTITLE", aweme.getDesc());
        builder.putString("android.media.metadata.ARTIST", str);
        builder.putLong("android.media.metadata.DURATION", this.LIZLLL);
        builder.putBitmap("android.media.metadata.ART", null);
        MediaSessionCompat mediaSessionCompat2 = this.LIZIZ;
        if (mediaSessionCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
        } else {
            mediaSessionCompat = mediaSessionCompat2;
        }
        mediaSessionCompat.setMetadata(((MediaMetadataCompat.Builder) this.LIZJ.getValue()).build());
        aweme.getAid();
    }

    public final void LIZLLL(float f, int i) {
        long j;
        long j2;
        boolean z;
        PlaybackStateCompat.Builder builder = new PlaybackStateCompat.Builder();
        long jLIZIZ = C1664560tJD.LIZ.LIZIZ();
        this.LJ = (int) jLIZIZ;
        if (Build.VERSION.SDK_INT >= 33) {
            j = 304;
        } else {
            j = 328;
        }
        boolean z2 = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    j2 = 519;
                } else {
                    j2 = 259;
                }
            } else {
                j2 = 5;
            }
        } else {
            j2 = 6;
        }
        builder.setActions(j | j2);
        builder.setState(i, jLIZIZ, f, SystemClock.elapsedRealtime());
        MediaSessionCompat mediaSessionCompat = this.LIZIZ;
        MediaSessionCompat mediaSessionCompat2 = null;
        if (mediaSessionCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
            mediaSessionCompat = null;
        }
        mediaSessionCompat.setPlaybackState(builder.build());
        MediaSessionCompat mediaSessionCompat3 = this.LIZIZ;
        if (mediaSessionCompat3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
        } else {
            mediaSessionCompat2 = mediaSessionCompat3;
        }
        if (i != 7) {
            z = true;
            if (i == 1) {
                z2 = false;
            }
        } else {
            z = false;
        }
        mediaSessionCompat2.setActive(z & z2);
    }
}
