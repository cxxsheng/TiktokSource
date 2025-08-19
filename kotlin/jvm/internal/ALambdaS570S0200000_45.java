package kotlin.jvm.internal;

import X.C1A1E;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.Projection;
import com.amap.api.maps2d.model.LatLng;
import com.bytedance.bpea.basics.CheckResult;
import com.ss.android.ugc.aweme.map.impl.compat.GDMap2DStrategyImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes41.dex */
public class ALambdaS570S0200000_45 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function0
    public final T invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(ALambdaS570S0200000_45 aLambdaS570S0200000_45) {
        return ((Function1) aLambdaS570S0200000_45.l0).invoke((CheckResult) aLambdaS570S0200000_45.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS570S0200000_45 aLambdaS570S0200000_45) {
        Projection projection;
        AMap aMap = ((GDMap2DStrategyImpl) aLambdaS570S0200000_45.l1).b;
        if (aMap != null && (projection = aMap.getProjection()) != null) {
            return projection.toScreenLocation(new LatLng(((C1A1E) aLambdaS570S0200000_45.l0).getLat(), ((C1A1E) aLambdaS570S0200000_45.l0).getLng()));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS570S0200000_45 aLambdaS570S0200000_45) {
        Projection projection;
        AMap aMap = ((GDMap2DStrategyImpl) aLambdaS570S0200000_45.l1).b;
        if (aMap != null && (projection = aMap.getProjection()) != null) {
            return projection.toScreenLocation(new LatLng(((C1A1E) aLambdaS570S0200000_45.l0).getLat(), ((C1A1E) aLambdaS570S0200000_45.l0).getLng()));
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS570S0200000_45 aLambdaS570S0200000_45) {
        Projection projection;
        AMap aMap = ((GDMap2DStrategyImpl) aLambdaS570S0200000_45.l1).b;
        if (aMap != null && (projection = aMap.getProjection()) != null) {
            return projection.toScreenLocation(new LatLng(((C1A1E) aLambdaS570S0200000_45.l0).getLat(), ((C1A1E) aLambdaS570S0200000_45.l0).getLng()));
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS570S0200000_45(Function1 function1, CheckResult checkResult, int i) {
        super(0);
        this.$t = i;
        this.l0 = function1;
        this.l1 = checkResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS570S0200000_45(GDMap2DStrategyImpl gDMap2DStrategyImpl, C1A1E c1a1e, int i) {
        super(0);
        this.$t = i;
        this.l1 = gDMap2DStrategyImpl;
        this.l0 = c1a1e;
    }
}
