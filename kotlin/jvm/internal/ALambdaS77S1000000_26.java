package kotlin.jvm.internal;

import X.C1193150h2s;
import X.C1193190h2w;
import X.C894870Yws;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes20.dex */
public class ALambdaS77S1000000_26 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
    public ALambdaS77S1000000_26(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS77S1000000_26 aLambdaS77S1000000_26, Object obj) {
        C894870Yws c894870Yws = (C894870Yws) obj;
        C1193190h2w c1193190h2w = C1193150h2s.LIZ;
        String str = aLambdaS77S1000000_26.s0;
        Intrinsics.checkNotNull(c894870Yws);
        C1193150h2s.LIZIZ(str, c894870Yws);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS77S1000000_26 aLambdaS77S1000000_26, Object obj) {
        TabFeedModel it = (TabFeedModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.tabType, aLambdaS77S1000000_26.s0));
    }
}
