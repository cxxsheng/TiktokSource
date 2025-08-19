package kotlin.jvm.internal;

import X.InterfaceC20207113vG;
import android.support.v4.media.session.MediaSessionCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.notification.MediaSessionController;
import com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public class ALambdaS88S0100100_40 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS88S0100100_40 aLambdaS88S0100100_40) {
        MediaSessionCompat mediaSessionCompat;
        String str;
        MediaSessionController mediaSessionController = ((KeepBgPlayService) aLambdaS88S0100100_40.l0).d;
        if (mediaSessionController != null && (mediaSessionCompat = mediaSessionController.LIZIZ) != null && mediaSessionCompat.isActive()) {
            EventMapBuilder eventMapBuilderLIZIZ = ((KeepBgPlayService) aLambdaS88S0100100_40.l0).LIZIZ();
            if (aLambdaS88S0100100_40.j1 > ((KeepBgPlayService) aLambdaS88S0100100_40.l0).j) {
                str = "front";
            } else {
                str = "back";
            }
            eventMapBuilderLIZIZ.appendParam("action_type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_progress_bar", eventMapBuilderLIZIZ.builder(), "com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayService", "com.ss.android.ugc.aweme.back_ground_play.service.KeepBgPlayService$BackgroundAudioSessionCallback$onSeekTo$1", "invoke", "()V", "0");
            KeepBgPlayService keepBgPlayService = (KeepBgPlayService) aLambdaS88S0100100_40.l0;
            long j = aLambdaS88S0100100_40.j1;
            keepBgPlayService.j = j;
            InterfaceC20207113vG interfaceC20207113vG = keepBgPlayService.f;
            if (interfaceC20207113vG != null) {
                interfaceC20207113vG.seekTo(j);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS88S0100100_40 aLambdaS88S0100100_40) {
        MediaSessionCompat mediaSessionCompat = ((com.ss.android.ugc.aweme.listen.service.MediaSessionController) aLambdaS88S0100100_40.l0).LIZJ;
        if (mediaSessionCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSession");
            mediaSessionCompat = null;
        }
        if (mediaSessionCompat.isActive()) {
            float f = aLambdaS88S0100100_40.j1;
            float f2 = (f / r1.LJII) * 100;
            ListenAwemeNewPlayer listenAwemeNewPlayer = ((com.ss.android.ugc.aweme.listen.service.MediaSessionController) aLambdaS88S0100100_40.l0).LIZIZ;
            if (listenAwemeNewPlayer != null) {
                listenAwemeNewPlayer.LJIILIIL(f2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSeekTo ");
            sb.append(aLambdaS88S0100100_40.j1);
            sb.append(' ');
            sb.append(f2);
            ALog.d("MediaSessionController", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0100100_40(com.ss.android.ugc.aweme.listen.service.MediaSessionController mediaSessionController, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = mediaSessionController;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0100100_40(KeepBgPlayService keepBgPlayService, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = keepBgPlayService;
        this.j1 = j;
    }
}
