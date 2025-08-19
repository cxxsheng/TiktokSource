package kotlin.jvm.internal;

import X.C1463260o4X;
import X.C1463270o4Y;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bytedance.android.live.broadcastgame.effectgame.base.SafeThreadEffectFetchCallBackDelegate;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes25.dex */
public class ALambdaS120S0201000_30 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS120S0201000_30 aLambdaS120S0201000_30) {
        ((C1463260o4X) aLambdaS120S0201000_30.l1).vV(aLambdaS120S0201000_30.i2, (LinearLayoutManager) aLambdaS120S0201000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS120S0201000_30 aLambdaS120S0201000_30) {
        ((C1463270o4Y) aLambdaS120S0201000_30.l1).xV(aLambdaS120S0201000_30.i2, (LinearLayoutManager) aLambdaS120S0201000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS120S0201000_30 aLambdaS120S0201000_30) {
        ((SafeThreadEffectFetchCallBackDelegate) aLambdaS120S0201000_30.l1).LIZ.LIZ(aLambdaS120S0201000_30.i2, (Sticker) aLambdaS120S0201000_30.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS120S0201000_30 aLambdaS120S0201000_30) {
        C1463260o4X c1463260o4X = (C1463260o4X) aLambdaS120S0201000_30.l1;
        int i = c1463260o4X.n;
        int i2 = aLambdaS120S0201000_30.i2;
        if (i != i2) {
            c1463260o4X.vV(i2, (LinearLayoutManager) aLambdaS120S0201000_30.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS120S0201000_30 aLambdaS120S0201000_30) {
        C1463270o4Y c1463270o4Y = (C1463270o4Y) aLambdaS120S0201000_30.l1;
        int i = c1463270o4Y.C;
        int i2 = aLambdaS120S0201000_30.i2;
        if (i != i2) {
            c1463270o4Y.xV(i2, (LinearLayoutManager) aLambdaS120S0201000_30.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0201000_30(C1463260o4X c1463260o4X, LinearLayoutManager linearLayoutManager, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c1463260o4X;
        this.l0 = linearLayoutManager;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0201000_30(C1463270o4Y c1463270o4Y, LinearLayoutManager linearLayoutManager, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c1463270o4Y;
        this.l0 = linearLayoutManager;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0201000_30(SafeThreadEffectFetchCallBackDelegate safeThreadEffectFetchCallBackDelegate, int i, Sticker sticker, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = safeThreadEffectFetchCallBackDelegate;
        this.i2 = i;
        this.l0 = sticker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0201000_30(C1463270o4Y c1463270o4Y, int i, LinearLayoutManager linearLayoutManager, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c1463270o4Y;
        this.i2 = i;
        this.l0 = linearLayoutManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S0201000_30(C1463260o4X c1463260o4X, int i, LinearLayoutManager linearLayoutManager, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c1463260o4X;
        this.i2 = i;
        this.l0 = linearLayoutManager;
    }
}
