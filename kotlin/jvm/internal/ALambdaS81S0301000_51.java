package kotlin.jvm.internal;

import X.C2345431Gkk;
import X.C2345441Gkl;
import X.C2345451Gkm;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.LivePromotionListRefreshRepository;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes48.dex */
public class ALambdaS81S0301000_51 extends Lambda implements Function2 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS81S0301000_51 aLambdaS81S0301000_51, Object obj, Object obj2) {
        ((Number) obj).intValue();
        C2345451Gkm response = (C2345451Gkm) obj2;
        Intrinsics.checkNotNullParameter(response, "response");
        ((LivePromotionListRefreshRepository) aLambdaS81S0301000_51.l2).LIZJ.LIZJ((C2345431Gkk) aLambdaS81S0301000_51.l0, C2345441Gkl.LIZIZ(response), aLambdaS81S0301000_51.i3, null);
        Function0 function0 = (Function0) aLambdaS81S0301000_51.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS81S0301000_51 aLambdaS81S0301000_51, Object obj, Object obj2) {
        ((Number) obj).intValue();
        C2345451Gkm response = (C2345451Gkm) obj2;
        Intrinsics.checkNotNullParameter(response, "response");
        ((LivePromotionListRepository) aLambdaS81S0301000_51.l2).LJIIIIZZ((C2345431Gkk) aLambdaS81S0301000_51.l0, C2345441Gkl.LIZIZ(response), aLambdaS81S0301000_51.i3, true, null);
        Function0 function0 = (Function0) aLambdaS81S0301000_51.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS81S0301000_51(LivePromotionListRefreshRepository livePromotionListRefreshRepository, LivePromotionListRefreshRepository livePromotionListRefreshRepository2, C2345431Gkk c2345431Gkk, int i, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l2 = livePromotionListRefreshRepository;
        this.l0 = livePromotionListRefreshRepository2;
        this.i3 = c2345431Gkk;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS81S0301000_51(LivePromotionListRepository livePromotionListRepository, LivePromotionListRepository livePromotionListRepository2, C2345431Gkk c2345431Gkk, int i, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l2 = livePromotionListRepository;
        this.l0 = livePromotionListRepository2;
        this.i3 = c2345431Gkk;
        this.l1 = i;
    }
}
