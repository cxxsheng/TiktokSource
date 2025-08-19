package kotlin.jvm.internal;

import X.C0FHG;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic$ticklePetWidgetByManual$1$1;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public class ALambdaS71S0100100_8 extends Lambda implements Function0 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS71S0100100_8 aLambdaS71S0100100_8) {
        C0FHG c0fhgLJLJJL = ((LayoutNodeLayoutDelegate) aLambdaS71S0100100_8.l0).LIZ().LJLJJL();
        Intrinsics.checkNotNull(c0fhgLJLJJL);
        c0fhgLJLJJL.LJJI(aLambdaS71S0100100_8.j1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS71S0100100_8 aLambdaS71S0100100_8) {
        BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ((TickleServiceLogic) aLambdaS71S0100100_8.l0), null, null, new TickleServiceLogic$ticklePetWidgetByManual$1$1((TickleServiceLogic) aLambdaS71S0100100_8.l0, aLambdaS71S0100100_8.j1, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0100100_8(TickleServiceLogic tickleServiceLogic, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = tickleServiceLogic;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS71S0100100_8(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = layoutNodeLayoutDelegate;
        this.j1 = j;
    }
}
