package kotlin.jvm.internal;

import com.bytedance.timon.log.trace.TMBloomFilter;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes21.dex */
public class AFLambdaS485S0000000_27 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(2);
    public final int $t;

    public static AFLambdaS485S0000000_27 get$arr$(int i) {
        AFLambdaS485S0000000_27 aFLambdaS485S0000000_27 = (AFLambdaS485S0000000_27) arr$.get(i);
        if (aFLambdaS485S0000000_27 != null) {
            return aFLambdaS485S0000000_27;
        }
        arr$.compareAndSet(i, null, new AFLambdaS485S0000000_27(i));
        return (AFLambdaS485S0000000_27) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS485S0000000_27(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS485S0000000_27 aFLambdaS485S0000000_27, Object obj, Object obj2, Object obj3) {
        return new TMBloomFilter.PersistBitArray(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Number) obj3).longValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS485S0000000_27 aFLambdaS485S0000000_27, Object obj, Object obj2, Object obj3) {
        String str = (String) obj3;
        IMergeMiniGameService service = MiniGameServiceProxy.inst().getService();
        if (service != null) {
            service.preloadMiniApp(str);
        }
        return Unit.INSTANCE;
    }
}
