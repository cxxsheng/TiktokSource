package kotlin.jvm.internal;

import X.C1907370zcq;
import X.C605302Ho;
import android.app.Activity;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.LoadType;
import com.bytedance.locallife.pdp.opt.GoodsDetailOptManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes17.dex */
public class ALambdaS79S0301000_23 extends Lambda implements Function2 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS79S0301000_23 aLambdaS79S0301000_23, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((CubeConfig) obj, "<anonymous parameter 0>");
        GoodsDetailOptManager goodsDetailOptManager = GoodsDetailOptManager.LIZ;
        C1907370zcq c1907370zcq = (C1907370zcq) aLambdaS79S0301000_23.l0;
        Activity activity = (Activity) aLambdaS79S0301000_23.l1;
        new ALambdaS42S0301000_23(c1907370zcq, (LoadType) aLambdaS79S0301000_23.l2, aLambdaS79S0301000_23.i3, activity, 2).invoke((Throwable) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS79S0301000_23 aLambdaS79S0301000_23, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig) obj, "<unused var>");
        com.ss.android.ugc.aweme.trade.goods.opt.GoodsDetailOptManager goodsDetailOptManager = com.ss.android.ugc.aweme.trade.goods.opt.GoodsDetailOptManager.LIZ;
        C605302Ho c605302Ho = (C605302Ho) aLambdaS79S0301000_23.l0;
        Activity activity = (Activity) aLambdaS79S0301000_23.l1;
        new ALambdaS42S0301000_23(c605302Ho, (com.bytedance.ies.ugc.aweme.cube.api.config.LoadType) aLambdaS79S0301000_23.l2, aLambdaS79S0301000_23.i3, activity, 4).invoke((Throwable) obj2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0301000_23(C1907370zcq c1907370zcq, Activity activity, int i, LoadType loadType, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c1907370zcq;
        this.l1 = activity;
        this.i3 = i;
        this.l2 = loadType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S0301000_23(C605302Ho c605302Ho, Activity activity, int i, com.bytedance.ies.ugc.aweme.cube.api.config.LoadType loadType, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c605302Ho;
        this.l1 = activity;
        this.i3 = i;
        this.l2 = loadType;
    }
}
