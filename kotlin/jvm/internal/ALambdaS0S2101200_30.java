package kotlin.jvm.internal;

import X.C1452940nnt;
import X.C1456350ntO;
import X.C21049917Iw;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes25.dex */
public class ALambdaS0S2101200_30 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public long j4;
    public long j5;
    public Object l2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2101200_30 aLambdaS0S2101200_30) {
        C1456350ntO.LIZLLL(String.valueOf(aLambdaS0S2101200_30.s0), "refuse");
        ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).reply("entrance_game_floating_window", aLambdaS0S2101200_30.i3, 14, false, aLambdaS0S2101200_30.j4, aLambdaS0S2101200_30.j5, 2, aLambdaS0S2101200_30.s0, aLambdaS0S2101200_30.s1, (C21049917Iw) aLambdaS0S2101200_30.l2);
        C1452940nnt.LIZIZ(MessageSource.VOICE_LINK);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2101200_30 aLambdaS0S2101200_30) {
        C1456350ntO.LIZLLL(String.valueOf(aLambdaS0S2101200_30.s0), "accept");
        ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).reply("entrance_game_floating_window", aLambdaS0S2101200_30.i3, 14, false, aLambdaS0S2101200_30.j4, aLambdaS0S2101200_30.j5, 1, aLambdaS0S2101200_30.s0, aLambdaS0S2101200_30.s1, (C21049917Iw) aLambdaS0S2101200_30.l2);
        C1452940nnt.LIZIZ(MessageSource.VOICE_LINK);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S2101200_30(String str, int i, long j, long j2, String str2, C21049917Iw c21049917Iw, int i2) {
        super(0);
        this.$t = i2;
        this.s0 = str;
        this.i3 = i;
        this.j4 = j;
        this.j5 = j2;
        this.s1 = str2;
        this.l2 = c21049917Iw;
    }
}
