package kotlin.jvm.internal;

import X.C1689520txT;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes50.dex */
public class AFLambdaS467S0000000_53 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(4);
    public final int $t;

    public static AFLambdaS467S0000000_53 get$arr$(int i) {
        AFLambdaS467S0000000_53 aFLambdaS467S0000000_53 = (AFLambdaS467S0000000_53) arr$.get(i);
        if (aFLambdaS467S0000000_53 != null) {
            return aFLambdaS467S0000000_53;
        }
        arr$.compareAndSet(i, null, new AFLambdaS467S0000000_53(i));
        return (AFLambdaS467S0000000_53) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS467S0000000_53(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS467S0000000_53 aFLambdaS467S0000000_53, Object obj, Object obj2) {
        C1689520txT providerConfig = (C1689520txT) obj;
        DClientConfig it = (DClientConfig) obj2;
        Intrinsics.checkNotNullParameter(providerConfig, "$this$providerConfig");
        Intrinsics.checkNotNullParameter(it, "it");
        providerConfig.LIZ(AFLambdaS413S0000000_53.get$arr$(288));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS467S0000000_53 aFLambdaS467S0000000_53, Object obj, Object obj2) {
        C1689520txT providerConfig = (C1689520txT) obj;
        DClientConfig it = (DClientConfig) obj2;
        Intrinsics.checkNotNullParameter(providerConfig, "$this$providerConfig");
        Intrinsics.checkNotNullParameter(it, "it");
        providerConfig.LIZ(AFLambdaS413S0000000_53.get$arr$(290));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS467S0000000_53 aFLambdaS467S0000000_53, Object obj, Object obj2) {
        C1689520txT providerConfig = (C1689520txT) obj;
        DClientConfig it = (DClientConfig) obj2;
        Intrinsics.checkNotNullParameter(providerConfig, "$this$providerConfig");
        Intrinsics.checkNotNullParameter(it, "it");
        providerConfig.LIZ(AFLambdaS413S0000000_53.get$arr$(292));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS467S0000000_53 aFLambdaS467S0000000_53, Object obj, Object obj2) {
        C1689520txT providerConfig = (C1689520txT) obj;
        DClientConfig it = (DClientConfig) obj2;
        Intrinsics.checkNotNullParameter(providerConfig, "$this$providerConfig");
        Intrinsics.checkNotNullParameter(it, "it");
        providerConfig.LIZ(AFLambdaS413S0000000_53.get$arr$(299));
        return Unit.INSTANCE;
    }
}
