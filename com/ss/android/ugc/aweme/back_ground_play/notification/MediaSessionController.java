package com.ss.android.ugc.aweme.back_ground_play.notification;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.back_ground_play.model.KeepBgPlayModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MediaSessionController {
    public final Context LIZ;
    public MediaSessionCompat LIZIZ;
    public final Lazy LIZJ;
    public int LIZLLL;
    public long LJ;
    public int LJFF;
    public boolean LJI;

    public MediaSessionController(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(146));
        this.LJFF = 2;
    }

    public final void LIZIZ(KeepBgPlayModel bgPlayInfo) {
        Intrinsics.checkNotNullParameter(bgPlayInfo, "bgPlayInfo");
        this.LIZLLL = bgPlayInfo.e;
        String str = bgPlayInfo.b;
        try {
            MediaMetadataCompat.Builder builder = (MediaMetadataCompat.Builder) this.LIZJ.getValue();
            builder.putString("android.media.metadata.MEDIA_ID", bgPlayInfo.a);
            builder.putString("android.media.metadata.TITLE", str);
            builder.putString("android.media.metadata.DISPLAY_SUBTITLE", bgPlayInfo.c);
            builder.putLong("android.media.metadata.DURATION", this.LIZLLL);
            builder.putBitmap("android.media.metadata.ART", null);
            builder.putString("android.media.metadata.ALBUM_ART_URI", bgPlayInfo.d);
            MediaSessionCompat mediaSessionCompat = this.LIZIZ;
            if (mediaSessionCompat != null) {
                mediaSessionCompat.setMetadata(((MediaMetadataCompat.Builder) this.LIZJ.getValue()).build());
            }
            CrashlyticsWrapper.log(6, "MediaSessionController", " updateSessionMeta bgPlayInfo = " + bgPlayInfo);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac7.no.med38", "updateSessionMeta", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZ(int i, long j) {
        long j2;
        long j3;
        boolean z;
        PlaybackStateCompat.Builder builder = new PlaybackStateCompat.Builder();
        this.LJFF = i;
        this.LJ = j;
        if (Build.VERSION.SDK_INT < 33 && !this.LJI) {
            j2 = 328;
        } else {
            j2 = 304;
        }
        boolean z2 = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    j3 = 519;
                } else {
                    j3 = 259;
                }
            } else {
                j3 = 5;
            }
        } else {
            j3 = 6;
        }
        builder.setActions(j2 | j3);
        builder.setState(i, j, 1.0f, SystemClock.elapsedRealtime());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayState state = ");
        sb.append(i);
        sb.append(", progress = ");
        sb.append(j);
        CrashlyticsWrapper.log(6, "MediaSessionController", StringBuilderCache.release(sb));
        MediaSessionCompat mediaSessionCompat = this.LIZIZ;
        if (mediaSessionCompat != null) {
            mediaSessionCompat.setPlaybackState(builder.build());
        }
        MediaSessionCompat mediaSessionCompat2 = this.LIZIZ;
        if (mediaSessionCompat2 != null) {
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
}
