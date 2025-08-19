package kotlin.jvm.internal;

import X.C503690JiO;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import io.reactivex.disposables.Disposable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes23.dex */
public class ALambdaS53S1000000_2 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S1000000_2(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS53S1000000_2 aLambdaS53S1000000_2, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ALogger.e(aLambdaS53S1000000_2.s0, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS53S1000000_2 aLambdaS53S1000000_2, Object obj) {
        C503690JiO it = (C503690JiO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LIZ, aLambdaS53S1000000_2.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS53S1000000_2 aLambdaS53S1000000_2, Object obj) {
        C503690JiO it = (C503690JiO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LIZ, aLambdaS53S1000000_2.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS53S1000000_2 aLambdaS53S1000000_2, Object obj) {
        EventMapBuilder onEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(onEvent, "$this$onEvent");
        onEvent.appendParam("activity_id", aLambdaS53S1000000_2.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS53S1000000_2 aLambdaS53S1000000_2, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("notice_type", aLambdaS53S1000000_2.s0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS53S1000000_2 aLambdaS53S1000000_2, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("notice_type", aLambdaS53S1000000_2.s0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS53S1000000_2 aLambdaS53S1000000_2, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("action_type", aLambdaS53S1000000_2.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS53S1000000_2 aLambdaS53S1000000_2, Object obj) {
        String currentResolution;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            currentResolution = currentClient.getCurrentResolution();
        } else {
            currentResolution = null;
        }
        if (!Intrinsics.areEqual(currentResolution, aLambdaS53S1000000_2.s0)) {
            AudienceVideoResolutionManager.LIZ.getClass();
            if (((Number) AudienceVideoResolutionManager.LJIILIIL.getValue()).intValue() == 0) {
                ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
                if (currentClient2 != null) {
                    currentClient2.switchResolution(aLambdaS53S1000000_2.s0, "share_player_resume", null);
                }
            } else {
                ILivePlayerClient currentClient3 = LivePlatformPlayerManager.getCurrentClient();
                if (currentClient3 != null) {
                    currentClient3.smoothSwitchResolution(aLambdaS53S1000000_2.s0, 2, true);
                }
            }
        } else {
            AudienceVideoResolutionManager.LIZ.getClass();
            Disposable disposable = AudienceVideoResolutionManager.LJIILJJIL;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }
}
