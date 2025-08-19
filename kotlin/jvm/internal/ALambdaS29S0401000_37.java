package kotlin.jvm.internal;

import X.InterfaceC20812516Po;
import X.InterfaceC20812616Pp;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.LoadType;
import com.bytedance.locallife.pdp.container.impl.DefaultPreloadManagerProvider;
import com.bytedance.locallife.pdp.opt.GoodsDetailOptManager;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes32.dex */
public class ALambdaS29S0401000_37 extends Lambda implements Function2 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S0401000_37 aLambdaS29S0401000_37, Object obj, Object obj2) {
        CubeConfig cubeConfig = (CubeConfig) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(cubeConfig, "cubeConfig");
        ((DefaultPreloadManagerProvider) aLambdaS29S0401000_37.l3).LIZIZ.getClass();
        if (GoodsDetailOptManager.LJI()) {
            ((DefaultPreloadManagerProvider) aLambdaS29S0401000_37.l3).LJI.add(cubeConfig);
        }
        DefaultPreloadManagerProvider defaultPreloadManagerProvider = (DefaultPreloadManagerProvider) aLambdaS29S0401000_37.l3;
        InterfaceC20812516Po interfaceC20812516Po = (InterfaceC20812516Po) aLambdaS29S0401000_37.l1;
        int i = aLambdaS29S0401000_37.i4;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS29S0401000_37.l0;
        LoadType loadType = (LoadType) aLambdaS29S0401000_37.l2;
        defaultPreloadManagerProvider.getClass();
        if (th != null) {
            interfaceC20812516Po.LJFF("lynx_precreate_failed", Log.getStackTraceString(th), MapsKt__MapsKt.mapOf(TuplesKt.to("message", th.getMessage()), TuplesKt.to("count", String.valueOf(i)), TuplesKt.to("activity", fragmentActivity.getClass().getName()), TuplesKt.to("loadType", String.valueOf(loadType.ordinal()))));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S0401000_37 aLambdaS29S0401000_37, Object obj, Object obj2) {
        com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig cubeConfig = (com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig) obj;
        Throwable th = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(cubeConfig, "cubeConfig");
        ((com.ss.android.ugc.aweme.trade.goods.container.impl.DefaultPreloadManagerProvider) aLambdaS29S0401000_37.l3).LIZIZ.getClass();
        if (com.ss.android.ugc.aweme.trade.goods.opt.GoodsDetailOptManager.LJII()) {
            ((com.ss.android.ugc.aweme.trade.goods.container.impl.DefaultPreloadManagerProvider) aLambdaS29S0401000_37.l3).LJI.add(cubeConfig);
        }
        com.ss.android.ugc.aweme.trade.goods.container.impl.DefaultPreloadManagerProvider defaultPreloadManagerProvider = (com.ss.android.ugc.aweme.trade.goods.container.impl.DefaultPreloadManagerProvider) aLambdaS29S0401000_37.l3;
        InterfaceC20812616Pp interfaceC20812616Pp = (InterfaceC20812616Pp) aLambdaS29S0401000_37.l1;
        int i = aLambdaS29S0401000_37.i4;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS29S0401000_37.l0;
        com.bytedance.ies.ugc.aweme.cube.api.config.LoadType loadType = (com.bytedance.ies.ugc.aweme.cube.api.config.LoadType) aLambdaS29S0401000_37.l2;
        defaultPreloadManagerProvider.getClass();
        if (th != null) {
            interfaceC20812616Pp.LJFF("lynx_precreate_failed", Log.getStackTraceString(th), MapsKt__MapsKt.mapOf(TuplesKt.to("message", th.getMessage()), TuplesKt.to("count", String.valueOf(i)), TuplesKt.to("activity", fragmentActivity.getClass().getName()), TuplesKt.to("loadType", String.valueOf(loadType.ordinal()))));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0401000_37(DefaultPreloadManagerProvider defaultPreloadManagerProvider, InterfaceC20812516Po interfaceC20812516Po, int i, FragmentActivity fragmentActivity, LoadType loadType, int i2) {
        super(2);
        this.$t = i2;
        this.l3 = defaultPreloadManagerProvider;
        this.l1 = interfaceC20812516Po;
        this.i4 = i;
        this.l0 = fragmentActivity;
        this.l2 = loadType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0401000_37(com.ss.android.ugc.aweme.trade.goods.container.impl.DefaultPreloadManagerProvider defaultPreloadManagerProvider, InterfaceC20812616Pp interfaceC20812616Pp, int i, FragmentActivity fragmentActivity, com.bytedance.ies.ugc.aweme.cube.api.config.LoadType loadType, int i2) {
        super(2);
        this.$t = i2;
        this.l3 = defaultPreloadManagerProvider;
        this.l1 = interfaceC20812616Pp;
        this.i4 = i;
        this.l0 = fragmentActivity;
        this.l2 = loadType;
    }
}
