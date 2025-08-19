package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public class ALambdaS47S0010000_41 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;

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
    public ALambdaS47S0010000_41(boolean z, int i) {
        super(1);
        this.$t = i;
        this.z0 = z;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS47S0010000_41 aLambdaS47S0010000_41, Object obj) {
        SubscriptionMessageManager subscriptionMessageManager = SubscriptionMessageManager.a;
        boolean z = aLambdaS47S0010000_41.z0;
        subscriptionMessageManager.getClass();
        SubscriptionMessageManager.LIZ("long_click", z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS47S0010000_41 aLambdaS47S0010000_41, Object obj) {
        SubscriptionMessageManager subscriptionMessageManager = SubscriptionMessageManager.a;
        boolean z = aLambdaS47S0010000_41.z0;
        subscriptionMessageManager.getClass();
        SubscriptionMessageManager.LIZ("long_click", z);
        return Unit.INSTANCE;
    }
}
