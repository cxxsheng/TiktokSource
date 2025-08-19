package kotlin.jvm.internal;

import X.C14IP;
import X.C14IW;
import com.ss.android.ugc.aweme.music.core.player.AsyncTTMusicPlayer;
import com.ss.android.ugc.aweme.music.core.player.TTMusicPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public class ALambdaS1S0212000_53 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0212000_53 aLambdaS1S0212000_53) {
        TTMusicPlayer tTMusicPlayer = ((AsyncTTMusicPlayer) aLambdaS1S0212000_53.l1).LIZ;
        if (tTMusicPlayer != null) {
            tTMusicPlayer.LJIIJ(aLambdaS1S0212000_53.i4, aLambdaS1S0212000_53.i3, (C14IP) aLambdaS1S0212000_53.l0, aLambdaS1S0212000_53.z2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0212000_53 aLambdaS1S0212000_53) {
        TTMusicPlayer tTMusicPlayer = ((AsyncTTMusicPlayer) aLambdaS1S0212000_53.l1).LIZ;
        if (tTMusicPlayer != null) {
            tTMusicPlayer.LJ(aLambdaS1S0212000_53.i4, aLambdaS1S0212000_53.i3, aLambdaS1S0212000_53.z2, (C14IW) aLambdaS1S0212000_53.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0212000_53(AsyncTTMusicPlayer asyncTTMusicPlayer, int i, int i2, boolean z, C14IW c14iw, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = asyncTTMusicPlayer;
        this.i4 = i;
        this.i3 = i2;
        this.z2 = z;
        this.l0 = c14iw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0212000_53(AsyncTTMusicPlayer asyncTTMusicPlayer, C14IP c14ip, int i, int i2, boolean z, int i3) {
        super(0);
        this.$t = i3;
        this.l1 = asyncTTMusicPlayer;
        this.l0 = c14ip;
        this.i4 = i;
        this.i3 = i2;
        this.z2 = z;
    }
}
