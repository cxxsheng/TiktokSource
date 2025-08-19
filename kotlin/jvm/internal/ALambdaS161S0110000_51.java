package kotlin.jvm.internal;

import X.C2350161GsN;
import com.bytedance.ies.ugc.aweme.classroom.player.fullscreen.VideoFullScreenOperator;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public class ALambdaS161S0110000_51 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS161S0110000_51 aLambdaS161S0110000_51) {
        ((VideoFullScreenOperator) aLambdaS161S0110000_51.l0).LJIIL(aLambdaS161S0110000_51.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS161S0110000_51 aLambdaS161S0110000_51) {
        C2350161GsN c2350161GsN = ((TTVideoPlayerManager) aLambdaS161S0110000_51.l0).c;
        c2350161GsN.a.setIsMute(aLambdaS161S0110000_51.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS161S0110000_51 aLambdaS161S0110000_51) {
        C2350161GsN c2350161GsN = ((TTVideoPlayerManager) aLambdaS161S0110000_51.l0).c;
        c2350161GsN.a.setLooping(aLambdaS161S0110000_51.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS161S0110000_51 aLambdaS161S0110000_51) {
        ((TTVideoPlayerManager) aLambdaS161S0110000_51.l0).c.a.setIntOption(7, aLambdaS161S0110000_51.z1 ? 1 : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S0110000_51(VideoFullScreenOperator videoFullScreenOperator, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoFullScreenOperator;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS161S0110000_51(TTVideoPlayerManager tTVideoPlayerManager, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = tTVideoPlayerManager;
        this.z1 = z;
    }
}
