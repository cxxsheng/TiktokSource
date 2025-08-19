package kotlin.jvm.internal;

import X.C1652190szG;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftListPagingService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes50.dex */
public class ALambdaS96S0201000_53 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS96S0201000_53 aLambdaS96S0201000_53, Object obj) {
        C1652190szG it = (C1652190szG) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((GiftListPagingService) aLambdaS96S0201000_53.l1).LJFF(it, (ReceiverType) aLambdaS96S0201000_53.l0, aLambdaS96S0201000_53.i2, -1L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS96S0201000_53 aLambdaS96S0201000_53, Object obj) {
        C1652190szG it = (C1652190szG) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((GiftListPagingService) aLambdaS96S0201000_53.l1).LJFF(it, (ReceiverType) aLambdaS96S0201000_53.l0, aLambdaS96S0201000_53.i2, -1L);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS96S0201000_53(GiftListPagingService giftListPagingService, ReceiverType receiverType, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = giftListPagingService;
        this.l0 = receiverType;
        this.i2 = i;
    }
}
