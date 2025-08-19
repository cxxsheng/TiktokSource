package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes48.dex */
public class ALambdaS144S1000000_51 extends Lambda implements Function2 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS144S1000000_51(String str, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS144S1000000_51 aLambdaS144S1000000_51, Object obj, Object obj2) {
        IMergeMiniGameService service = (IMergeMiniGameService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        service.initMiniApp(aLambdaS144S1000000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS144S1000000_51 aLambdaS144S1000000_51, Object obj, Object obj2) {
        IMergeMiniGameService service = (IMergeMiniGameService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        service.preloadMiniApp(aLambdaS144S1000000_51.s0);
        return Unit.INSTANCE;
    }
}
