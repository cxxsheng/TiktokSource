package kotlin.jvm.internal;

import X.C1DQ2;
import X.C2237941Cbl;
import com.ss.android.ugc.aweme.music.player.StaticMusicPlayerV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS13S0000001_48 extends Lambda implements Function1 {
    public final int $t;
    public float f0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0000001_48(float f, int i) {
        super(1);
        this.$t = i;
        this.f0 = f;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S0000001_48 aLambdaS13S0000001_48, Object obj) {
        float f = aLambdaS13S0000001_48.f0;
        Intrinsics.checkNotNull((Long) obj);
        float fLongValue = 1 - (f * r6.longValue());
        C1DQ2 c1dq2 = StaticMusicPlayerV2.LJ.LIZJ;
        if (c1dq2 != null) {
            c1dq2.setVolume(fLongValue, fLongValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S0000001_48 aLambdaS13S0000001_48, Object obj) {
        C2237941Cbl setState = (C2237941Cbl) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237941Cbl.LIZ(setState, false, false, false, null, 0, aLambdaS13S0000001_48.f0, 31);
    }
}
