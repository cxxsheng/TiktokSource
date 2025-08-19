package kotlin.jvm.internal;

import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfig;
import com.bytedance.interaction.game.api.container.IGameContainer;
import com.bytedance.interaction.game.container.InteractiveActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.init.runnable.BCMForestLoader;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes26.dex */
public class ALambdaS82S0100100_31 extends Lambda implements Function0 {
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
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS82S0100100_31 aLambdaS82S0100100_31) {
        IGameContainer iGameContainer = ((InteractiveActivity) aLambdaS82S0100100_31.l0).a;
        if (iGameContainer != null) {
            iGameContainer.onInteractionGameSucceed(aLambdaS82S0100100_31.j1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS82S0100100_31 aLambdaS82S0100100_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("配置获取成功:\n");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(((PrefetchConfig) aLambdaS82S0100100_31.l0).LIZ);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "json.toString()");
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        sb.append("，from: ");
        sb.append(((PrefetchConfig) aLambdaS82S0100100_31.l0).LIZIZ);
        sb.append(", 配置缓存耗时 ");
        sb.append(aLambdaS82S0100100_31.j1);
        sb.append(" ms");
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$2(ALambdaS82S0100100_31 aLambdaS82S0100100_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive update, channel: ");
        sb.append(((BCMForestLoader) aLambdaS82S0100100_31.l0).LIZ);
        sb.append(", version: ");
        sb.append(aLambdaS82S0100100_31.j1);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0100100_31(PrefetchConfig prefetchConfig, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = prefetchConfig;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0100100_31(InteractiveActivity interactiveActivity, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactiveActivity;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0100100_31(BCMForestLoader bCMForestLoader, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = bCMForestLoader;
        this.j1 = j;
    }
}
